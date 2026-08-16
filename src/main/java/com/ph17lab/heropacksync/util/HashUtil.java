package com.ph17lab.heropacksync.util;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

public class HashUtil
{
    public static String sha1OfFile(File f)
    {
        try
        {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            FileInputStream fis = new FileInputStream(f);
            byte[] buf = new byte[8192];
            int read;
            while ((read = fis.read(buf)) > 0) md.update(buf, 0, read);
            fis.close();
            byte[] digest = md.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) sb.append(String.format("%02x", b & 0xff));
            return sb.toString();
        }
        catch (Exception e)
        {
            return "";
        }
    }
}
