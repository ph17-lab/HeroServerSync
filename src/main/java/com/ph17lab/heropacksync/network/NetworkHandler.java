package com.ph17lab.heropacksync.network;

import com.ph17lab.heropacksync.network.handlers.HandlerClientPresence;
import com.ph17lab.heropacksync.network.handlers.HandlerComparisonResult;
import com.ph17lab.heropacksync.network.handlers.HandlerServerRequirement;
import com.ph17lab.heropacksync.network.packets.PacketClientPresence;
import com.ph17lab.heropacksync.network.packets.PacketComparisonResult;
import com.ph17lab.heropacksync.network.packets.PacketServerRequirement;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;

public class NetworkHandler
{
    public static final String CHANNEL = "HeroPackSync";
    public static SimpleNetworkWrapper network;

    public static void init()
    {
        network = NetworkRegistry.INSTANCE.newSimpleChannel(CHANNEL);
        // Register messages
        network.registerMessage(HandlerServerRequirement.class, PacketServerRequirement.class, 0, Side.CLIENT);
        network.registerMessage(HandlerClientPresence.class, PacketClientPresence.class, 1, Side.SERVER);
        network.registerMessage(HandlerComparisonResult.class, PacketComparisonResult.class, 2, Side.CLIENT);
    }

    public static void registerServerHandlers()
    {
        // reservado para registrar handlers que precisam ser inicializados sob demanda
    }
}
