package com.ph17lab.heropacksync.proxy;

import com.ph17lab.heropacksync.network.NetworkHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy
{
    public void preInit(FMLPreInitializationEvent e)
    {
        // registro comum
    }

    public void init(FMLInitializationEvent e)
    {
        // registrar handlers de servidor
        NetworkHandler.registerServerHandlers();
    }

    public void postInit()
    {
    }
}
