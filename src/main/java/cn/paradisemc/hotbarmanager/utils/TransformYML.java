package cn.paradisemc.hotbarmanager.utils;

import cn.paradisemc.hotbarmanager.HotbarManager;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.logging.Level;

public class TransformYML {
    private static Class[] lIllIlIll;
    private static String[] lIllIlIlI;
    private static HashMap playerData = new HashMap();

    static {
        lllIlIIlIl();
    }

    private static void lllIlIIlIl() {
        lIllIlIlI = new String[24];
        lIllIlIll = new Class[3];
    }

    public static void transform(HotbarManager var0) {
        long var1 = System.currentTimeMillis();
        File var3 = new File("plugins/BedWars1058/Addons/HotbarManager/hotbars.yml");
        YamlConfiguration var4 = YamlConfiguration.loadConfiguration(var3);
        new ArrayList();
        int var7 = 0;
        boolean var15 = var3.exists();
        if (var15) {
            Iterator var8 = var4.getKeys(false).iterator();

            while (true) {
                boolean var16 = var8.hasNext();
                if (!var16) {
                    break;
                }

                String var9 = (String) var8.next();
                var7++;
                String var5 = var4.getString(var9);
                var0.getLogger().log(Level.INFO, "Conversion of : " + var9 + " from yml file to db started");

                for (String var13 : PlayerDataStore.categories) {
                    for (int var14 = 0; var14 < 9; var14++) {
                        boolean var21 = var5.contains(var13 + var14);
                        if (var21) {
                            HotbarUtils.modifyHotbar(var0, UUID.fromString(var9), getSlot(var5, var13 + var14), var13 + var14);
                        }
                    }
                }

                var0.getLogger().log(Level.INFO, "Conversion of : " + var9 + " from yml file to db Ended");
            }
        }

        File var22 = new File("plugins/BedWars1058/Addons/HotbarManager/hotbars.yml.old");
        var3.renameTo(var22);
        long var23 = System.currentTimeMillis();
        var0.getLogger().log(Level.INFO, "Completing transformation of " + var7 + " UUIDs take : " + (var23 - var1) + "ms");
    }

    public static int getSlot(String var0, String var1) {
        int var2 = -1;

        for (int var3 = 0; var3 < 9; var3++) {
            boolean var6 = var0.split(":")[var3].equals(var1);
            if (var6) {
                var2 = var3;
            }
        }

        return var2;
    }
}
