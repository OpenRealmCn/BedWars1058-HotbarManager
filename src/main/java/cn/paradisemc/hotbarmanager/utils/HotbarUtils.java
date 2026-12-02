package cn.paradisemc.hotbarmanager.utils;

import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.database.CustomPlayer;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.UUID;

public class HotbarUtils {

    public static String getHotbar(HotbarManager var0, UUID var1) {
        CustomPlayer var2 = new CustomPlayer(var0, var1);
        var0.getPlayerManager().addCustomPlayer(var1, var2);
        return var0.getPlayerManager().getCustomPlayer(var1).getSlot0()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot1()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot2()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot3()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot4()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot5()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot6()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot7()
                + ":"
                + var0.getPlayerManager().getCustomPlayer(var1).getSlot8();
    }

    public static String importhotbar(UUID var0, UUID var1) {
        String var2 = null;
        File var3 = new File("plugins/BedWars1058/Addons/HotbarManager/hotbars.yml");
        boolean var5 = var3.exists();
        if (var5) {
            YamlConfiguration var4 = YamlConfiguration.loadConfiguration(var3);
            boolean var6 = var4.isString(var0.toString());
            if (var6) {
                var2 = var4.getString(var0.toString());
            }
        }

        return var2;
    }

    public static void modifyHotbar(HotbarManager var0, UUID var1, int var2, String var3) {
        CustomPlayer var4 = new CustomPlayer(var0, var1);
        var0.getPlayerManager().addCustomPlayer(var1, var4);
        if (var2 == 0) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot0(var0, var3, var1);
        }

        if (var2 == 1) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot1(var0, var3, var1);
        }

        if (var2 == 2) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot2(var0, var3, var1);
        }

        if (var2 == 3) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot3(var0, var3, var1);
        }

        if (var2 == 4) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot4(var0, var3, var1);
        }

        if (var2 == 5) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot5(var0, var3, var1);
        }

        if (var2 == 6) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot6(var0, var3, var1);
        }

        if (var2 == 7) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot7(var0, var3, var1);
        }

        if (var2 == 8) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot8(var0, var3, var1);
        }

        PlayerDataStore.storeSort(var0, var1);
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

    public static void resetHotBar(HotbarManager var0, UUID var1) {
        CustomPlayer var2 = new CustomPlayer(var0, var1);
        var0.getPlayerManager().addCustomPlayer(var1, var2);
        var0.getPlayerManager().getCustomPlayer(var1).resetHotbar(var0, var1);
        PlayerDataStore.storeSort(var0, var1);
    }

    public static void removeFromHotbar(HotbarManager var0, UUID var1, String var2, int var3) {
        CustomPlayer var4 = new CustomPlayer(var0, var1);
        var0.getPlayerManager().addCustomPlayer(var1, var4);
        if (var3 == 0) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot0(var0, "null", var1);
        }

        if (var3 == 1) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot1(var0, "null", var1);
        }

        if (var3 == 2) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot2(var0, "null", var1);
        }

        if (var3 == 3) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot3(var0, "null", var1);
        }

        if (var3 == 4) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot4(var0, "null", var1);
        }

        if (var3 == 5) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot5(var0, "null", var1);
        }

        if (var3 == 6) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot6(var0, "null", var1);
        }

        if (var3 == 7) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot7(var0, "null", var1);
        }

        if (var3 == 8) {
            var0.getPlayerManager().getCustomPlayer(var1).setSlot8(var0, "null", var1);
        }

        PlayerDataStore.storeSort(var0, var1);
    }
}
