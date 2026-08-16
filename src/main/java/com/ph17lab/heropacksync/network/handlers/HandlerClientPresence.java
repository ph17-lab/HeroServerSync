package com.ph17lab.heropacksync.network.handlers;

import com.ph17lab.heropacksync.network.packets.PacketClientPresence;
import com.ph17lab.heropacksync.network.packets.PacketComparisonResult;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayerMP;

import java.util.ArrayList;
import java.util.List;

public class HandlerClientPresence implements IMessageHandler<PacketClientPresence, IMessage>
{
    @Override
    public IMessage onMessage(PacketClientPresence message, MessageContext ctx)
    {
        // Mensagem do cliente -> servidor informando quais packs o cliente tem
        // No servidor: comparar com os requeridos e enviar resultado ao cliente
        EntityPlayerMP player = ctx.getServerHandler().playerEntity;
        List<String> missing = new ArrayList<String>();
        List<String> incompatible = new ArrayList<String>();

        // Recupera a lista requisitada que foi enviada antes (armazenada em ServerEvents)
        com.ph17lab.heropacksync.server.ServerEvents.compareAndRespond(player, message.present);

        return null;
    }
}
