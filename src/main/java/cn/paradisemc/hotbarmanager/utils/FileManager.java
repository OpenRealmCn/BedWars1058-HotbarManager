package cn.paradisemc.hotbarmanager.utils;

import cn.paradisemc.hotbarmanager.HotbarManager;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

public class FileManager {
    private static final File folder = new File("plugins/BedWars1058/Addons/HotbarManager");
    private static final File configFile = new File(FileManager.folder, "config.yml");
    private static String[] lIIIlIIlII;
    private static YamlConfiguration config;
    private static Class[] lIIIlIIlIl;

    static {
        lIllIIIIIll();
    }

    public FileManager(HotbarManager var1) {
        boolean var2 = folder.exists();
        if (!var2) {
            folder.mkdirs();
        }

        boolean var3 = configFile.exists();
        if (!var3) {
            this.saveResource(HotbarManager.instance.getResource("config.yml"), configFile);
        }

        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public static void reload() {
        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public static YamlConfiguration getConfig() {
        return config;
    }

    private static void lIllIIIIIll() {
        lIIIlIIlII = new String[12];
        lIIIlIIlIl = new Class[3];
    }

    private void saveResource(InputStream var1, File var2) {
        try {
            Files.copy(var1, var2.toPath());
        } catch (IOException var4) {
            var4.printStackTrace();
        }
    }
}
