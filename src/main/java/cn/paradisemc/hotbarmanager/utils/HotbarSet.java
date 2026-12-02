package cn.paradisemc.hotbarmanager.utils;

import cn.paradisemc.hotbarmanager.HotbarManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class HotbarSet {

    public static void shopBuySet(Player var0, String var1, Material var2) {
        List<Integer> var3 = new ArrayList<>();
        List<Material> var4 = new ArrayList<>();
        boolean var9 = var1.contains("blocks-category");
        if (var9) {
            var4 = LoadCategoryContents.blocks;
            var3 = PlayerDataStore.getPlayerBlockCateogryList(var0);
        }

        boolean var10 = var1.contains("melee-category");
        if (var10) {
            var4 = LoadCategoryContents.melee;
            var3 = PlayerDataStore.getPlayerMeleeCateogryList(var0);
        }

        boolean var11 = var1.contains("tools-category");
        if (var11) {
            var4 = LoadCategoryContents.tools;
            var3 = PlayerDataStore.getPlayerToolsCateogryList(var0);
        }

        boolean var12 = var1.contains("ranged-category");
        if (var12) {
            var3 = PlayerDataStore.getPlayerRangedCateogryList(var0);
            var4 = LoadCategoryContents.ranged;
        }

        boolean var13 = var1.contains("potions-category");
        if (var13) {
            var3 = PlayerDataStore.getPlayerPotionsCateogryList(var0);
            var4 = LoadCategoryContents.potions;
        }

        boolean var14 = var1.contains("utility-category");
        if (var14) {
            var3 = PlayerDataStore.getPlayerUtilityCateogryList(var0);
            var4 = LoadCategoryContents.utility;
        }

        boolean var15 = var3.isEmpty();
        if (!var15) {
            int var5 = (Integer) var3.get(0);
            boolean var6 = false;
            ItemStack var16 = var0.getInventory().getItem(var5);
            if (var16 != null) {
                var6 = var4.contains(var0.getInventory().getItem(var5).getType());
            }

            int var7 = 0;

            while (true) {
                int var18 = var3.size();
                if (var7 >= var18) {
                    break;
                }

                ItemStack var19 = var0.getInventory().getItem(var5);
                if (var19 == null) {
                    break;
                }

                var6 = var4.contains(var0.getInventory().getItem(var5).getType());
                ItemStack var20 = var0.getInventory().getItem(var5);
                label142:
                if (var20 != null && var6) {
                    int var23 = var0.getInventory().getItem(var5).getAmount();
                    int var22 = var0.getInventory().getItem(var5).getMaxStackSize();
                    if (var22 != var23) {
                        Material var25 = var0.getInventory().getItem(var5).getType();
                        if (var2 == var25) {
                            break label142;
                        }
                    }

                    int var10000 = var7 + 1;
                    int var27 = var3.size();
                    int var26 = var10000;
                    if (var26 >= var27) {
                        break;
                    }

                    var5 = (Integer) var3.get(var7 + 1);
                    boolean var28 = HotbarManager.debug;
                    if (var28) {
                        System.out.println(var5);
                    }
                }

                var7++;
            }

            var7 = var5;
            boolean var8 = var6;
            final int finalVar7 = var7;
            Bukkit.getScheduler().runTaskLater(HotbarManager.instance, () -> {
                int var4x = 0;

                while (true) {
                    byte var9x = 36;
                    if (var4x >= var9x) {
                        return;
                    }

                    ItemStack var10x = var0.getInventory().getItem(var4x);
                    if (var10x != null) {
                        Material var11x = var0.getInventory().getItem(var4x).getType();
                        if (var11x == var2) {
                            ItemStack var5x = var0.getInventory().getItem(var4x);
                            ItemStack var6x = null;
                            ItemStack var13x = var0.getInventory().getItem(finalVar7);
                            if (var13x != null) {
                                var6x = var0.getInventory().getItem(finalVar7);
                            }

                            ItemStack var14x = var0.getInventory().getItem(finalVar7);
                            if (var14x != null && var8) {
                                return;
                            }

                            var0.getInventory().setItem(var4x, null);
                            var0.getInventory().setItem(finalVar7, var5x);
                            var0.getInventory().setItem(var4x, null);
                            if (var6x != null) {
                                var0.getInventory().addItem(new ItemStack[]{var6x});
                            }

                            return;
                        }
                    }

                    var4x++;
                }
            }, 2L);
            var0.updateInventory();
        }
    }
}
