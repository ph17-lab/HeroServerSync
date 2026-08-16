package com.ph17lab.heropacksync.network.packets;

import com.ph17lab.heropacksync.util.HeroPackDescriptor;
import cpw.mods.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

import java.util.ArrayList;
import java.util.List;

public class PacketClientPresence implements IMessage
{
    public List<HeroPackDescriptor> present;

    public PacketClientPresence() { }

    public PacketClientPresence(List<HeroPackDescriptor> present)
    {
        this.present = present;
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        int n = buf.readInt();
        present = new ArrayList<HeroPackDescriptor>(n);
        for (int i = 0; i < n; i++)
        {
            String id = ByteBufUtils.readUTF8String(buf);
            String name = ByteBufUtils.readUTF8String(buf);
            String version = ByteBufUtils.readUTF8String(buf);
            String checksum = ByteBufUtils.readUTF8String(buf);
            HeroPackDescriptor d = new HeroPackDescriptor(id, name, version, checksum);
            present.add(d);
        }
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        if (present == null) present = new ArrayList<HeroPackDescriptor>();
        buf.writeInt(present.size());
        for (HeroPackDescriptor d : present)
        {
            ByteBufUtils.writeUTF8String(buf, safe(d.id));
            ByteBufUtils.writeUTF8String(buf, safe(d.name));
            ByteBufUtils.writeUTF8String(buf, safe(d.version));
            ByteBufUtils.writeUTF8String(buf, safe(d.checksum));
        }
    }

    private String safe(String s) { return s == null ? "" : s; }
}
