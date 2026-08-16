package com.ph17lab.heropacksync.proxy;

import com.ph17lab.heropacksync.server.ServerEvents;
import cpw.mods.fml.common.event.FMLInitializationEvent;

public class ServerProxy extends CommonProxy
{
    @Override
    public void init(FMLInitializationEvent e)
    {
        super.init(e);
        ServerEvents.register();
    }
}
