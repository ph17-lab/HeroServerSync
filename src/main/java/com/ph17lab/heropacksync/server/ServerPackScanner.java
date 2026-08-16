package com.ph17lab.heropacksync.server;

import com.ph17lab.heropacksync.util.HeroPackDescriptor;
import com.ph17lab.heropacksync.util.HashUtil;
import com.ph17lab.heropacksync.util.Log;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ServerPackScanner
{
    public static List<HeroPackDescriptor> scanRequiredHeroPacks()
    {
        // Tenta localizar pastas padrões do Fisk Heroes no servidor (isso é heurístico).
        // Caso não encontre, lê a lista de required definida em config (se houver).
        List<HeroPackDescriptor> out = new ArrayList<HeroPackDescriptor>();

        // Heurística: procurar pasta "config/fiskheroes" ou "mods/fiskheroes" no servidor de arquivos
        File configDir = new File("config");
        File possible = new File(configDir, "fiskheroes");
        if (possible.exists() && possible.isDirectory())
        {
            File packs = new File(possible, "heropacks");
            if (packs.exists() && packs.isDirectory())
            {
                for (File f : packs.listFiles())
                {
                    if (f.isFile())
                    {
                        String id = f.getName();
                        String version = "unknown";
                        String checksum = HashUtil.sha1OfFile(f);
                        out.add(new HeroPackDescriptor(id, id, version, checksum));
                        Log.info("Detectado HeroPack no servidor: " + id);
                    }
                }
            }
        }

        // Se vazio, tentar lista em config (implementar conforme necessário)
        if (out.isEmpty())
        {
            Log.info("Nenhum HeroPack detectado automaticamente; verifique a configuração se necessário.");
        }

        return out;
    }
}
