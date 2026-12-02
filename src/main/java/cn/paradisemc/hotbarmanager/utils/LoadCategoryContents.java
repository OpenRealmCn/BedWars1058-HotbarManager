package cn.paradisemc.hotbarmanager.utils;

import com.andrei1058.bedwars.api.arena.shop.IContentTier;
import com.andrei1058.bedwars.shop.ShopManager;
import com.andrei1058.bedwars.shop.main.CategoryContent;
import com.andrei1058.bedwars.shop.main.ShopCategory;
import cn.paradisemc.hotbarmanager.HotbarManager;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LoadCategoryContents {
    public static List utility = new ArrayList();
    public static List blocks = new ArrayList();
    public static List compass = new ArrayList();
    public static List potions = new ArrayList();
    public static List tools = new ArrayList();
    public static List ranged = new ArrayList();
    public static List melee = new ArrayList();

    public static void load() {
        blocks.clear();
        Iterator var0 = ShopManager.getShop().getCategoryList().iterator();

        while (true) {
            boolean var7 = var0.hasNext();
            if (!var7) {
                compass.add(Material.COMPASS);
                return;
            }

            ShopCategory var1 = (ShopCategory) var0.next();
            Iterator var2 = var1.getCategoryContentList().iterator();

            while (true) {
                boolean var8 = var2.hasNext();
                if (!var8) {
                    break;
                }

                CategoryContent var3 = (CategoryContent) var2.next();
                Iterator var4 = var3.getContentTiers().iterator();

                while (true) {
                    boolean var9 = var4.hasNext();
                    if (!var9) {
                        break;
                    }

                    IContentTier var5 = (IContentTier) var4.next();
                    boolean var10 = HotbarManager.debug;
                    if (var10) {
                        System.out.println(var3.getIdentifier());
                        System.out.println(var5.getItemStack());
                    }

                    String var6 = var3.getIdentifier();
                    var6 = var6.replace(".", "#");
                    boolean var11 = var6.contains("blocks-category");
                    if (var11) {
                        blocks.add(var5.getItemStack().getType());
                    }

                    boolean var12 = var6.contains("melee-category");
                    if (var12) {
                        melee.add(var5.getItemStack().getType());
                    }

                    boolean var13 = var6.contains("tools-category");
                    if (var13) {
                        tools.add(var5.getItemStack().getType());
                    }

                    boolean var14 = var6.contains("ranged-category");
                    if (var14) {
                        ranged.add(var5.getItemStack().getType());
                    }

                    boolean var15 = var6.contains("potions-category");
                    if (var15) {
                        potions.add(var5.getItemStack().getType());
                    }

                    boolean var16 = var6.contains("utility-category");
                    if (var16) {
                        utility.add(var5.getItemStack().getType());
                    }
                }
            }
        }
    }
}
