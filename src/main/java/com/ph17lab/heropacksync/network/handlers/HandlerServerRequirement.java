package com.ph17lab.heropacksync.network.handlers;

import com.ph17lab.heropacksync.network.packets.PacketServerRequirement;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.client.Minecraft;

public class HandlerServerRequirement implements IMessageHandler<PacketServerRequirement, IMessage>
{
    @Override
    public IMessage onMessage(PacketServerRequirement message, MessageContext ctx)
    {
        // Recebido no cliente: servidor manda quais packs são requeridos
        // Responderá o cliente com PacketClientPresence (feito em outro handler)
        // Aqui vamos guardar localmente (ou iniciar a verificação local)
        // Para simplicidade: disparamos a verificação em ClientEvents (está registrado)
        com.ph17lab.heropacksync.client.ClientEvents.onServerRequirement(message);
        return null;
    }
}
