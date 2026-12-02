package cn.paradisemc.hotbarmanager.utils;

import cn.paradisemc.hotbarmanager.HotbarManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.*;

public class PlayerDataStore {
    public static String[] categories = new String[]{
            "blocks-category", "melee-category", "tools-category", "ranged-category", "potions-category", "utility-category", "compass-category"
    };
    public static HashMap playerData = new HashMap();

    public static List getPlayerToolsCateogryList(Player var0) {
        return (List) ((List) playerData.get(var0)).get(2);
    }

    public static HashMap getPlayerData(Player var0) {
        return playerData;
    }

    public static List getPlayerBlockCateogryList(Player var0) {
        return (List) ((List) playerData.get(var0)).get(0);
    }

    public static List getPlayerCompassCateogryList(Player var0) {
        return (List) ((List) playerData.get(var0)).get(6);
    }

    public static List getPlayerPotionsCateogryList(Player var0) {
        return (List) ((List) playerData.get(var0)).get(4);
    }

    public static List getPlayerMeleeCateogryList(Player var0) {
        return (List) ((List) playerData.get(var0)).get(1);
    }



    public static List getPlayerUtilityCateogryList(Player var0) {
        return (List) ((List) playerData.get(var0)).get(5);
    }

    public static void storeSort(HotbarManager var0, UUID var1) {
        ArrayList var2 = new ArrayList();
        String var3 = HotbarUtils.getHotbar(var0, var1);
        Player var4 = Bukkit.getPlayer(var1);

        for (String var8 : categories) {
            ArrayList var9 = new ArrayList();

            for (int var10 = 0; var10 < 9; var10++) {
                int var11 = HotbarUtils.getSlot(var3, var8 + var10);
                boolean var17 = HotbarManager.debug;
                if (var17) {
                    System.out.println(var8);
                    System.out.println(var11);
                }

                if (var11 != -1) {
                    var9.add(var11);
                }
            }

            Collections.sort(var9);
            boolean var20 = HotbarManager.debug;
            if (var20) {
                System.out.println(var9.toString());
            }

            var2.add(new ArrayList(var9));
            var9.clear();
        }

        playerData.put(var4, var2);
        var2 = new ArrayList((Collection) playerData.get(var4));
        var2.clear();
        boolean var21 = HotbarManager.debug;
        if (var21) {
            System.out.println(var2.toString());
            System.out.println(getPlayerBlockCateogryList(var4).toString());
        }
    }

    public static List getPlayerCateogryList(Player var0) {
        return (List) playerData.get(var0);
    }

    public static List getPlayerRangedCateogryList(Player var0) {
        return (List) ((List) playerData.get(var0)).get(3);
    }
}
