package com.ph17lab.heropacksync.util;

public class HeroPackDescriptor
{
    public String id;
    public String name;
    public String version;
    public String checksum;

    public HeroPackDescriptor() { }

    public HeroPackDescriptor(String id, String name, String version, String checksum)
    {
        this.id = id;
        this.name = name;
        this.version = version;
        this.checksum = checksum;
    }

    public boolean equalsByIdAndVersion(HeroPackDescriptor other)
    {
        if (other == null) return false;
        if (id == null || version == null) return false;
        return id.equals(other.id) && version.equals(other.version);
    }
}
