package com.ph17lab.heropacksync.proxy;

import com.ph17lab.heropacksync.client.ClientEvents;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.eventhandler.EventBus;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit(FMLPreInitializationEvent e)
    {
        // nada
    }

    @Override
    public void init(FMLInitializationEvent e)
    {
        super.init(e);
        // registrar client-side events
        ClientEvents.register();
    }

    @Override
    public void postInit()
    {
        super.postInit();
    }
}
