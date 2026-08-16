package com.ph17lab.heropacksync.config;

import com.ph17lab.heropacksync.util.Log;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class ConfigManager
{
    public static ServerConfig serverConfig = new ServerConfig();
    public static ClientConfig clientConfig = new ClientConfig();

    private static Configuration cfg;

    public static void init(File suggested)
    {
        try
        {
            cfg = new Configuration(new File(suggested.getParentFile(), "HeroPackSync.cfg"));
            cfg.load();

            serverConfig.enabled = cfg.getBoolean("enabled", "server", true, "Ativar verificação no servidor");
            serverConfig.checkHash = cfg.getBoolean("checkHash", "server", true, "Verificar checksum/sha1 dos HeroPacks");
            serverConfig.forceReload = cfg.getBoolean("forceReload", "server", false, "Forçar reload mesmo quando compatível");
            serverConfig.handshakeTimeout = cfg.getInt("handshakeTimeout", "server", 10, 1, 60, "Timeout do handshake em segundos");
            serverConfig.debug = cfg.getBoolean("debug", "server", false, "Modo debug servidor");

            clientConfig.enabled = cfg.getBoolean("enabled", "client", true, "Ativar verificação no cliente");
            clientConfig.checkHash = cfg.getBoolean("checkHash", "client", true, "Cliente verifica checksum local");
            clientConfig.suppressReloadMessage = cfg.getBoolean("suppressReloadMessage", "client", true, "Suprimir mensagem 'Reloading Hero Pack' quando adequado");
            clientConfig.debug = cfg.getBoolean("debug", "client", false, "Modo debug cliente");

            cfg.save();
            Log.info("Configuração HeroPackSync carregada.");
        }
        catch (Exception e)
        {
            Log.error("Erro ao carregar configuração: " + e.getMessage());
        }
    }

    public static class ServerConfig
    {
        public boolean enabled = true;
        public boolean checkHash = true;
        public boolean forceReload = false;
        public int handshakeTimeout = 10;
        public boolean debug = false;
    }

    public static class ClientConfig
    {
        public boolean enabled = true;
        public boolean checkHash = true;
        public boolean suppressReloadMessage = true;
        public boolean debug = false;
    }
}
