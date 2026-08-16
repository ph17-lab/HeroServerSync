package com.ph17lab.heropacksync.util;

import cpw.mods.fml.common.FMLLog;

public class Log
{
    private static final String PREFIX = "[HeroPackSync] ";

    public static void info(String msg)
    {
        FMLLog.info(PREFIX + msg);
    }

    public static void warn(String msg)
    {
        FMLLog.warning(PREFIX + msg);
    }

    public static void error(String msg)
    {
        FMLLog.severe(PREFIX + msg);
    }
}
