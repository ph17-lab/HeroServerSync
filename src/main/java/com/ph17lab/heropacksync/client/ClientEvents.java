package com.ph17lab.heropacksync.client;

import com.ph17lab.heropacksync.network.NetworkHandler;
import com.ph17lab.heropacksync.network.packets.PacketClientPresence;
import com.ph17lab.heropacksync.network.packets.PacketServerRequirement;
import com.ph17lab.heropacksync.network.packets.PacketComparisonResult;
import com.ph17lab.heropacksync.util.HeroPackDescriptor;
import com.ph17lab.heropacksync.util.HashUtil;
import com.ph17lab.heropacksync.util.Log;
import com.ph17lab.heropacksync.config.ConfigManager;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ClientEvents
{
    // Flag para suprimir reloads desnecessários
    private static volatile boolean skipReload = false;
    private static PacketServerRequirement latestServerReq;

    public static void register()
    {
        MinecraftForge.EVENT_BUS.register(new ClientEvents());
    }

    public static void onServerRequirement(PacketServerRequirement msg)
    {
        latestServerReq = msg;
        Log.info("Recebido requisitos do servidor. Verificando HeroPacks no cliente...");
        // Fazer verificação local e enviar PacketClientPresence
        List<HeroPackDescriptor> present = scanLocalHeroPacks();
        PacketClientPresence p = new PacketClientPresence(present);
        NetworkHandler.network.sendToServer(p);
    }

    private static List<HeroPackDescriptor> scanLocalHeroPacks()
    {
        List<HeroPackDescriptor> out = new ArrayList<HeroPackDescriptor>();
        // Heurística: procurar pasta "config/fiskheroes/heropacks" no cliente
        File mc = Minecraft.getMinecraft().mcDataDir;
        File possible = new File(mc, "config/fiskheroes/heropacks");
        if (possible.exists() && possible.isDirectory())
        {
            for (File f : possible.listFiles())
            {
                if (f.isFile())
                {
                    String id = f.getName();
                    String version = "unknown";
                    String checksum = "";
                    if (ConfigManager.clientConfig.checkHash)
                    {
                        checksum = HashUtil.sha1OfFile(f);
                    }
                    out.add(new HeroPackDescriptor(id, id, version, checksum));
                    Log.info("HeroPack local detectado: " + id);
                }
            }
        }
        else
        {
            Log.info("Pasta de HeroPacks não encontrada no cliente (procurado: " + possible.getAbsolutePath() + ")");
        }
        return out;
    }

    public static void onComparisonResult(PacketComparisonResult result)
    {
        if (result.allOk)
        {
            Log.info("Todos os HeroPacks são compatíveis. Reload desnecessário ignorado.");
            skipReload = true;
        }
        else
        {
            Log.info("Sincronização necessária. Missing: " + result.missing + " Incompatible: " + result.incompatible);
            skipReload = false;
            // Aqui deixamos Fisk Heroes proceder com seu comportamento padrão (download/reload)
        }
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onChat(ClientChatReceivedEvent evt)
    {
        if (!ConfigManager.clientConfig.suppressReloadMessage) return;
        if (skipReload && evt.message != null && evt.message.getUnformattedText().contains("Reloading Hero Pack"))
        {
            // Cancelar a mensagem para o jogador
            evt.setCanceled(true);
            Log.info("Mensagem 'Reloading Hero Pack' suprimida pelo HeroPackSync.");
        }
    }

    // Método público para sistemas que queiram verificar a flag
    public static boolean shouldSkipReload()
    {
        return skipReload;
    }
}
