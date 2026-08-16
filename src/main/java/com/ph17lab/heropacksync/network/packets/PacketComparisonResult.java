package com.ph17lab.heropacksync.network.packets;

import cpw.mods.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

import java.util.ArrayList;
import java.util.List;

public class PacketComparisonResult implements IMessage
{
    public boolean allOk;
    public List<String> missing;
    public List<String> incompatible;

    public PacketComparisonResult() { }

    public PacketComparisonResult(boolean allOk, List<String> missing, List<String> incompatible)
    {
        this.allOk = allOk;
        this.missing = missing;
        this.incompatible = incompatible;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        allOk = buf.readBoolean();
        int m = buf.readInt();
        missing = new ArrayList<String>(m);
        for (int i = 0; i < m; i++) missing.add(ByteBufUtils.readUTF8String(buf));
        int k = buf.readInt();
        incompatible = new ArrayList<String>(k);
        for (int i = 0; i < k; i++) incompatible.add(ByteBufUtils.readUTF8String(buf));
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        if (missing == null) missing = new ArrayList<String>();
        if (incompatible == null) incompatible = new ArrayList<String>();

        buf.writeBoolean(allOk);
        buf.writeInt(missing.size());
        for (String s : missing) ByteBufUtils.writeUTF8String(buf, s);
        buf.writeInt(incompatible.size());
        for (String s : incompatible) ByteBufUtils.writeUTF8String(buf, s);
    }
}
