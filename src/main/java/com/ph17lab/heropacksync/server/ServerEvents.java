package com.ph17lab.heropacksync.server;

import com.ph17lab.heropacksync.network.NetworkHandler;
import com.ph17lab.heropacksync.network.packets.PacketServerRequirement;
import com.ph17lab.heropacksync.network.packets.PacketComparisonResult;
import com.ph17lab.heropacksync.util.HeroPackDescriptor;
import com.ph17lab.heropacksync.util.Log;
import com.ph17lab.heropacksync.config.ConfigManager;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayerMP;

import java.util.*;

public class ServerEvents
{
    // Guarda as requisições por jogador (player -> required list)
    private static Map<String, List<HeroPackDescriptor>> requirements = new HashMap<String, List<HeroPackDescriptor>>();

    public static void register()
    {
        MinecraftForge.EVENT_BUS.register(new ServerEvents());
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event)
    {
        if (!(event.player instanceof EntityPlayerMP)) return;
        EntityPlayerMP player = (EntityPlayerMP) event.player;

        if (!ConfigManager.serverConfig.enabled) {
            Log.info("Verificação desativada no servidor. Permitindo fluxo normal.");
            return;
        }

        // Identificar hero packs no servidor:
        List<HeroPackDescriptor> required = ServerPackScanner.scanRequiredHeroPacks();
        requirements.put(player.getCommandSenderName(), required);

        Log.info("Conectando jogador " + player.getCommandSenderName() + " - Verificando HeroPacks...");
        // Enviar pacote com requisitos ao cliente
        PacketServerRequirement p = new PacketServerRequirement(required);
        NetworkHandler.network.sendTo(p, player);
    }

    // Comparar e responder quando receber PacketClientPresence (presente no handler)
    public static void compareAndRespond(EntityPlayerMP player, List<HeroPackDescriptor> present)
    {
        String name = player.getCommandSenderName();
        List<HeroPackDescriptor> required = requirements.get(name);
        if (required == null) required = Collections.emptyList();

        List<String> missing = new ArrayList<String>();
        List<String> incompatible = new ArrayList<String>();

        for (HeroPackDescriptor req : required)
        {
            boolean found = false;
            for (HeroPackDescriptor p : present)
            {
                if (req.id.equals(p.id))
                {
                    found = true;
                    if (ConfigManager.serverConfig.checkHash)
                    {
                        if (req.checksum != null && !req.checksum.isEmpty() && !req.checksum.equals(p.checksum))
                        {
                            incompatible.add(req.id + " (hash diferente)");
                        } else if (req.version != null && !req.version.equals(p.version))
                        {
                            incompatible.add(req.id + " (versão " + p.version + " != " + req.version + ")");
                        } else {
                            Log.info("HeroPack " + req.id + ": OK");
                        }
                    }
                    else
                    {
                        if (req.version != null && !req.version.equals(p.version))
                        {
                            incompatible.add(req.id + " (versão " + p.version + " != " + req.version + ")");
                        } else {
                            Log.info("HeroPack " + req.id + ": OK");
                        }
                    }
                }
            }
            if (!found) missing.add(req.id);
        }

        boolean allOk = missing.isEmpty() && incompatible.isEmpty();
        if (allOk) Log.info("Todos os HeroPacks são compatíveis para " + name + ". Enviando confirmação.");
        else
        {
            Log.warn("Sincronização necessária para " + name + ". Missing: " + missing + " Incompatible: " + incompatible);
        }

        PacketComparisonResult result = new PacketComparisonResult(allOk, missing, incompatible);
        NetworkHandler.network.sendTo(result, player);
    }
}
