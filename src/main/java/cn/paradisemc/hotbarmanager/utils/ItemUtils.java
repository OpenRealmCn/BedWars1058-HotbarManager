package cn.paradisemc.hotbarmanager.utils;

import cn.paradisemc.hotbarmanager.HotbarManager;
import de.tr7zw.changeme.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ItemUtils {
    private static String[] lllIIlllI;
    private static Class[] lllIIllll;

    static {
        lIIlIlIIlll();
    }

    private static void lIIlIlIIlll() {
        lllIIlllI = new String[30];
        lllIIllll = new Class[4];
    }

    public static ItemStack getItem(Player var0, Material var1, int var2, int var3, String var4, boolean var5, int var6, String var7, String[] var8) {
        ItemStack var9 = new ItemStack(var1, var2, (byte) var3);
        ItemMeta var10 = var9.getItemMeta();
        var10.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
        var10.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_POTION_EFFECTS});
        if (var4 != null) {
            var10.setDisplayName(var4);
        }

        if (var5) {
            var10.addEnchant(Enchantment.DURABILITY, 1, true);
            var10.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
        }

        if (var6 == 1) {
            List<String> var11 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var0).getStringList("addons.hotbar-manager.Manager-gui.category-lore");
            List<String> var12 = var11.stream().map(var0x -> var0x.replace("&", "§")).collect(Collectors.toList());
            var10.setLore(var12);
        }

        if (var6 == 3) {
            List<String> var31 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var0).getStringList("addons.hotbar-manager.Manager-gui.back-button-lore");
            List<String> var37 = var31.stream().map(var0x -> var0x.replace("&", "§")).collect(Collectors.toList());
            var10.setLore(var37);
        }

        if (var6 == 5 && var8 != null) {
            var10.setLore(Arrays.asList(var8));
        }

        if (var6 == 6) {
            ArrayList<String> var32 = new ArrayList<>();
            var32.add(StringHelper.parse("&7."));
            var10.setLore(var32);
        }

        if (var6 == 7) {
            List<String> var33 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var0).getStringList("addons.hotbar-manager.Manager-gui.separator.lore");
            List<String> var38 = var33.stream().map(var0x -> var0x.replace("&", "§")).collect(Collectors.toList());
            var10.setLore(var38);
        }

        if (var6 == 8) {
            List<String> var34 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var0).getStringList("addons.hotbar-manager.Manager-gui.hotbar-reset-button-lore");
            List<String> var39 = var34.stream().map(var0x -> var0x.replace("&", "§")).collect(Collectors.toList());
            var10.setLore(var39);
        }

        if (var6 == 9) {
            List<String> var35 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var0).getStringList("addons.hotbar-manager.Manager-gui.compass-lore");
            List<String> var40 = var35.stream().map(var0x -> var0x.replace("&", "§")).collect(Collectors.toList());
            var10.setLore(var40);
        }

        var9.setItemMeta(var10);
        if (var7 != null) {
            NBTItem var36 = new NBTItem(var9);
            var36.setString("identifier", var7);
            var9 = var36.getItem();
        }

        return var9;
    }

    public static ItemStack getFromId(String var0, Player var1) {
        String var2 = FileManager.getConfig().getString("Manager-gui.blocks-category-item").replace("&", "§");
        String var3 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var1)
                .getString("addons.hotbar-manager.Manager-gui.blocks-category-name")
                .replace("&", "§");
        String var4 = FileManager.getConfig().getString("Manager-gui.melee-category-item").replace("&", "§");
        String var5 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var1)
                .getString("addons.hotbar-manager.Manager-gui.melee-category-name")
                .replace("&", "§");
        String var6 = FileManager.getConfig().getString("Manager-gui.tools-category-item").replace("&", "§");
        String var7 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var1)
                .getString("addons.hotbar-manager.Manager-gui.tools-category-name")
                .replace("&", "§");
        String var8 = FileManager.getConfig().getString("Manager-gui.ranged-category-item").replace("&", "§");
        String var9 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var1)
                .getString("addons.hotbar-manager.Manager-gui.ranged-category-name")
                .replace("&", "§");
        String var10 = FileManager.getConfig().getString("Manager-gui.potions-category-item").replace("&", "§");
        String var11 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var1)
                .getString("addons.hotbar-manager.Manager-gui.potions-category-name")
                .replace("&", "§");
        String var12 = FileManager.getConfig().getString("Manager-gui.utility-category-item").replace("&", "§");
        String var13 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var1)
                .getString("addons.hotbar-manager.Manager-gui..utility-category-name")
                .replace("&", "§");
        String var14 = FileManager.getConfig().getString("Manager-gui.compass-category-item").replace("&", "§");
        String var15 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var1)
                .getString("addons.hotbar-manager.Manager-gui.compass-category-name")
                .replace("&", "§");
        ItemStack var16 = new ItemStack(Material.AIR);
        boolean var17 = var0.contains("blocks-category");
        if (var17) {
            var16 = getItem(var1, Material.matchMaterial(var2), 1, 0, StringHelper.parse(var3), false, 2, var0, new String[0]);
        }

        boolean var18 = var0.contains("melee-category");
        if (var18) {
            var16 = getItem(var1, Material.matchMaterial(var4), 1, 0, StringHelper.parse(var5), false, 2, var0, new String[0]);
        }

        boolean var19 = var0.contains("tools-category");
        if (var19) {
            var16 = getItem(var1, Material.matchMaterial(var6), 1, 0, StringHelper.parse(var7), false, 2, var0, new String[0]);
        }

        boolean var20 = var0.contains("ranged-category");
        if (var20) {
            var16 = getItem(var1, Material.matchMaterial(var8), 1, 0, StringHelper.parse(var9), false, 2, var0, new String[0]);
        }

        boolean var21 = var0.contains("potions-category");
        if (var21) {
            var16 = getItem(var1, Material.matchMaterial(var10), 1, 0, StringHelper.parse(var11), false, 2, var0, new String[0]);
        }

        boolean var22 = var0.contains("utility-category");
        if (var22) {
            var16 = getItem(var1, Material.matchMaterial(var12), 1, 0, StringHelper.parse(var13), false, 2, var0, new String[0]);
        }

        boolean var23 = var0.contains("compass-category");
        if (var23) {
            var16 = getItem(var1, Material.matchMaterial(var14), 1, 0, StringHelper.parse(var15), false, 2, var0, new String[0]);
        }

        return var16;
    }
}
