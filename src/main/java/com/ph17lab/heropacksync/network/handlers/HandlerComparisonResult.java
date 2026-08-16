package com.ph17lab.heropacksync.network.handlers;

import com.ph17lab.heropacksync.network.packets.PacketComparisonResult;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;

public class HandlerComparisonResult implements IMessageHandler<PacketComparisonResult, IMessage>
{
    @Override
    public IMessage onMessage(PacketComparisonResult message, MessageContext ctx)
    {
        // Resultado do servidor ao cliente: executado no lado cliente
        com.ph17lab.heropacksync.client.ClientEvents.onComparisonResult(message);
        return null;
    }
}
