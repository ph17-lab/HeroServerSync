package com.ph17lab.heropacksync;

import com.ph17lab.heropacksync.proxy.CommonProxy;
import com.ph17lab.heropacksync.config.ConfigManager;
import com.ph17lab.heropacksync.network.NetworkHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.*;

@Mod(modid = HeroPackSync.MODID, name = HeroPackSync.NAME, version = HeroPackSync.VERSION, acceptedMinecraftVersions = "[1.7.10]")
public class HeroPackSync
{
    public static final String MODID = "heropacksync";
    public static final String NAME = "HeroPackSync";
    public static final String VERSION = "1.7.10-1.0.0";

    @SidedProxy(clientSide = "com.ph17lab.heropacksync.proxy.ClientProxy", serverSide = "com.ph17lab.heropacksync.proxy.ServerProxy")
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        ConfigManager.init(event.getSuggestedConfigurationFile());
        NetworkHandler.init();
        proxy.preInit(event);
    }

    @EventHandler
    public void init(FMLInitializationEvent event)
    {
        proxy.init(event);
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event)
    {
        proxy.postInit();
    }
}
