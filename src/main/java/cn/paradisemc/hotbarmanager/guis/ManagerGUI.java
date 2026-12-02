package cn.paradisemc.hotbarmanager.guis;

import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.utils.FileManager;
import cn.paradisemc.hotbarmanager.utils.HotbarUtils;
import cn.paradisemc.hotbarmanager.utils.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ManagerGUI implements Listener {

    public static void openManagerGui(HotbarManager var0, Player var1, boolean var2) {
        String var3 = FileManager.getConfig().getString("Manager-gui.back-button-item").replace("&", "§");
        String var4 = FileManager.getConfig().getString("Manager-gui.back-button-item-data").replace("&", "§");
        String var5 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.back-button-name").replace("&", "§");
        String var6 = FileManager.getConfig().getString("Manager-gui.hotbar-reset-button-item").replace("&", "§");
        String var7 = FileManager.getConfig().getString("Manager-gui.hotbar-reset-button-item-data").replace("&", "§");
        String var8 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.hotbar-reset-button-name").replace("&", "§");
        String var9 = FileManager.getConfig().getString("Manager-gui.blocks-category-item").replace("&", "§");
        String var10 = FileManager.getConfig().getString("Manager-gui.blocks-category-item-data").replace("&", "§");
        String var11 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.blocks-category-name").replace("&", "§");
        String var12 = FileManager.getConfig().getString("Manager-gui.melee-category-item").replace("&", "§");
        String var13 = FileManager.getConfig().getString("Manager-gui.melee-category-item-data").replace("&", "§");
        String var14 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.melee-category-name").replace("&", "§");
        String var15 = FileManager.getConfig().getString("Manager-gui.tools-category-item").replace("&", "§");
        String var16 = FileManager.getConfig().getString("Manager-gui.tools-category-item-data").replace("&", "§");
        String var17 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.tools-category-name").replace("&", "§");
        String var18 = FileManager.getConfig().getString("Manager-gui.ranged-category-item").replace("&", "§");
        String var19 = FileManager.getConfig().getString("Manager-gui.ranged-category-item-data").replace("&", "§");
        String var20 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.ranged-category-name").replace("&", "§");
        String var21 = FileManager.getConfig().getString("Manager-gui.potions-category-item").replace("&", "§");
        String var22 = FileManager.getConfig().getString("Manager-gui.potions-category-item-data").replace("&", "§");
        String var23 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.potions-category-name").replace("&", "§");
        String var24 = FileManager.getConfig().getString("Manager-gui.utility-category-item").replace("&", "§");
        String var25 = FileManager.getConfig().getString("Manager-gui.utility-category-item-data").replace("&", "§");
        String var26 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui..utility-category-name").replace("&", "§");
        String var27 = FileManager.getConfig().getString("Manager-gui.compass-category-item").replace("&", "§");
        String var28 = FileManager.getConfig().getString("Manager-gui.compass-category-item-data").replace("&", "§");
        String var29 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.compass-category-name").replace("&", "§");
        String var30 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.inv-name").replace("&", "§");
        String var31 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.separator.name").replace("&", "§");

        Inventory var32 = Bukkit.createInventory(null, 54, var30);

        for (int var33 = 27; var33 < 36; var33++) {
            var32.setItem(var33, ItemUtils.getItem(var1, Material.STAINED_GLASS_PANE, 1, 7, var31, false, 7, null, new String[0]));
        }

        if (!var2) {
            boolean var49 = FileManager.getConfig().getBoolean("Manager-gui.enable-back-button");
            if (var49) {
                var32.setItem(3, ItemUtils.getItem(var1, Material.matchMaterial(var3), 1, Integer.parseInt(var4), var5, false, 3, null, new String[0]));
            }
        }

        boolean var50 = FileManager.getConfig().getBoolean("Manager-gui.enable-hotbar-reset-button");
        if (var50) {
            var32.setItem(5, ItemUtils.getItem(var1, Material.matchMaterial(var6), 1, Integer.parseInt(var7), var8, false, 8, null, new String[0]));
        }

        boolean var51 = FileManager.getConfig().getBoolean("Manager-gui.enable-compass-category");
        if (var51) {
            var32.setItem(
                    25, ItemUtils.getItem(var1, Material.matchMaterial(var27), 1, Integer.parseInt(var28), var29, false, 9, "compass-category", new String[0])
            );
        }

        boolean var52 = FileManager.getConfig().getBoolean("Manager-gui.enable-blocks-category");
        if (var52) {
            var32.setItem(19, ItemUtils.getItem(var1, Material.matchMaterial(var9), 1, Integer.parseInt(var10), var11, false, 1, "blocks-category", new String[0]));
        }

        boolean var53 = FileManager.getConfig().getBoolean("Manager-gui.enable-melee-category");
        if (var53) {
            var32.setItem(20, ItemUtils.getItem(var1, Material.matchMaterial(var12), 1, Integer.parseInt(var13), var14, false, 1, "melee-category", new String[0]));
        }

        boolean var54 = FileManager.getConfig().getBoolean("Manager-gui.enable-tools-category");
        if (var54) {
            var32.setItem(21, ItemUtils.getItem(var1, Material.matchMaterial(var15), 1, Integer.parseInt(var16), var17, false, 1, "tools-category", new String[0]));
        }

        boolean var55 = FileManager.getConfig().getBoolean("Manager-gui.enable-ranged-category");
        if (var55) {
            var32.setItem(
                    22, ItemUtils.getItem(var1, Material.matchMaterial(var18), 1, Integer.parseInt(var19), var20, false, 1, "ranged-category", new String[0])
            );
        }

        boolean var56 = FileManager.getConfig().getBoolean("Manager-gui.enable-potions-category");
        if (var56) {
            var32.setItem(
                    23, ItemUtils.getItem(var1, Material.matchMaterial(var21), 1, Integer.parseInt(var22), var23, false, 1, "potions-category", new String[0])
            );
        }

        boolean var57 = FileManager.getConfig().getBoolean("Manager-gui.enable-utility-category");
        if (var57) {
            var32.setItem(
                    24, ItemUtils.getItem(var1, Material.matchMaterial(var24), 1, Integer.parseInt(var25), var26, false, 1, "utility-category", new String[0])
            );
        }

        String var58 = HotbarUtils.getHotbar(var0, var1.getUniqueId());
        if (var58 != null) {
            String var34 = HotbarUtils.getHotbar(var0, var1.getUniqueId());

            for (String var38 : var34.split(":")) {
                boolean var61 = var38.equals("null");
                if (!var61) {
                    ItemStack var39 = ItemUtils.getFromId(var38, var1);
                    int var40 = HotbarUtils.getSlot(var34, var38);
                    String var41 = String.valueOf(var40 + 1);
                    ItemMeta var42 = var39.getItemMeta();
                    String var43 = var42.getDisplayName()
                            .replace("§4", "")
                            .replace("§c", "")
                            .replace("§6", "")
                            .replace("§e", "")
                            .replace("§2", "")
                            .replace("§a", "")
                            .replace("§b", "")
                            .replace("§3", "")
                            .replace("§1", "")
                            .replace("§9", "")
                            .replace("§d", "")
                            .replace("§5", "")
                            .replace("§f", "")
                            .replace("§7", "")
                            .replace("§0", "")
                            .replace("§8", "");
                    List<String> var44 = var0.getLanguageutils().getPlayerLanguage(var1).getStringList("addons.hotbar-manager.Manager-gui.hotbar-present-items-lore");
                        List<String> var45 = var44.stream()
                            .map(var2x -> var2x.replace("{slot}", var41).replace("{category}", var43).replace("&", "§"))
                            .collect(Collectors.toList());
                    var42.setLore(var45);
                    var39.setItemMeta(var42);
                    var32.setItem(HotbarUtils.getSlot(var34, var38) + 36, var39);
                }
            }
        }

        var1.openInventory(var32);
    }

    public static void openSelectionGui(HotbarManager var0, Player var1, ItemStack var2) {
        String var3 = FileManager.getConfig().getString("Manager-gui.back-button-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.back-button-item-data").replace("&", "§");
        String var5 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.back-button-name").replace("&", "§");
        String var6 = FileManager.getConfig().getString("Manager-gui.hotbar-reset-button-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.hotbar-reset-button-item-data").replace("&", "§");
        String var8 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.hotbar-reset-button-name").replace("&", "§");
        String var9 = FileManager.getConfig().getString("Manager-gui.blocks-category-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.blocks-category-item-data").replace("&", "§");
        String var11 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.blocks-category-name").replace("&", "§");
        String var12 = FileManager.getConfig().getString("Manager-gui.melee-category-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.melee-category-item-data").replace("&", "§");
        String var14 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.melee-category-name").replace("&", "§");
        String var15 = FileManager.getConfig().getString("Manager-gui.tools-category-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.tools-category-item-data").replace("&", "§");
        String var17 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.tools-category-name").replace("&", "§");
        String var18 = FileManager.getConfig().getString("Manager-gui.ranged-category-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.ranged-category-item-data").replace("&", "§");
        String var20 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.ranged-category-name").replace("&", "§");
        String var21 = FileManager.getConfig().getString("Manager-gui.potions-category-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.potions-category-item-data").replace("&", "§");
        String var23 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.potions-category-name").replace("&", "§");
        String var24 = FileManager.getConfig().getString("Manager-gui.utility-category-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.utility-category-item-data").replace("&", "§");
        String var26 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui..utility-category-name").replace("&", "§");
        String var27 = FileManager.getConfig().getString("Manager-gui.compass-category-item").replace("&", "§");
        FileManager.getConfig().getString("Manager-gui.compass-category-item-data").replace("&", "§");
        String var29 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Manager-gui.compass-category-name").replace("&", "§");
        String var30 = var0.getLanguageutils().getPlayerLanguage(var1).getString("addons.hotbar-manager.Selection-gui.inv-name").replace("&", "§");
        Inventory var31 = Bukkit.createInventory(null, 54, var30);

        int var32;
        for (var32 = 27; var32 < 36; var32++) {
            var31.setItem(var32, ItemUtils.getItem(var1, Material.STAINED_GLASS_PANE, 1, 7, ChatColor.GRAY + "↑ Categories", false, 7, null, new String[0]));
        }

        boolean var48 = FileManager.getConfig().getBoolean("Manager-gui.enable-back-button");
        if (var48) {
            var31.setItem(3, ItemUtils.getItem(var1, Material.matchMaterial(var3), 1, 0, var5, false, 3, null, new String[0]));
        }

        boolean var49 = FileManager.getConfig().getBoolean("Manager-gui.enable-hotbar-reset-button");
        if (var49) {
            var31.setItem(5, ItemUtils.getItem(var1, Material.matchMaterial(var6), 1, 0, var8, false, 3, null, new String[0]));
        }

        boolean var50 = FileManager.getConfig().getBoolean("Manager-gui.enable-blocks-category");
        if (var50) {
            var31.setItem(19, ItemUtils.getItem(var1, Material.matchMaterial(var9), 1, 0, var11, false, 1, "blocks-category", new String[0]));
        }

        boolean var51 = FileManager.getConfig().getBoolean("Manager-gui.enable-melee-category");
        if (var51) {
            var31.setItem(20, ItemUtils.getItem(var1, Material.matchMaterial(var12), 1, 0, var14, false, 1, "melee-category", new String[0]));
        }

        boolean var52 = FileManager.getConfig().getBoolean("Manager-gui.enable-tools-category");
        if (var52) {
            var31.setItem(21, ItemUtils.getItem(var1, Material.matchMaterial(var15), 1, 0, var17, false, 1, "tools-category", new String[0]));
        }

        boolean var53 = FileManager.getConfig().getBoolean("Manager-gui.enable-ranged-category");
        if (var53) {
            var31.setItem(22, ItemUtils.getItem(var1, Material.matchMaterial(var18), 1, 0, var20, false, 1, "ranged-category", new String[0]));
        }

        boolean var54 = FileManager.getConfig().getBoolean("Manager-gui.enable-potions-category");
        if (var54) {
            var31.setItem(23, ItemUtils.getItem(var1, Material.matchMaterial(var21), 1, 0, var23, false, 1, "potions-category", new String[0]));
        }

        boolean var55 = FileManager.getConfig().getBoolean("Manager-gui.enable-utility-category");
        if (var55) {
            var31.setItem(24, ItemUtils.getItem(var1, Material.matchMaterial(var24), 1, 0, var26, false, 1, "utility-category", new String[0]));
        }

        boolean var56 = FileManager.getConfig().getBoolean("Manager-gui.enable-compass-category");
        if (var56) {
            var31.setItem(25, ItemUtils.getItem(var1, Material.matchMaterial(var27), 1, 0, var29, false, 9, "compass-category", new String[0]));
        }

        boolean var57 = FileManager.getConfig().getBoolean("show-glass-for-slots");
        if (var57) {
            for (int var33 = 36; var33 < 45; var33++) {
                var31.setItem(
                        var33,
                        ItemUtils.getItem(
                                var1,
                                Material.STAINED_GLASS_PANE,
                                1,
                                5,
                                ChatColor.GREEN + "Click to select",
                                true,
                                5,
                                null,
                                new String[]{ChatColor.GRAY + "Slot " + ChatColor.WHITE + (var32 - 8)}
                        )
                );
            }
        }

        ArrayList var72 = new ArrayList();
        String var60 = HotbarUtils.getHotbar(var0, var1.getUniqueId());
        if (var60 != null) {
            String var34 = HotbarUtils.getHotbar(var0, var1.getUniqueId());

            for (String var38 : var34.split(":")) {
                boolean var63 = var38.equals("null");
                if (!var63) {
                    var72.add(HotbarUtils.getSlot(var34, var38));
                }
            }
        }

        boolean var64 = FileManager.getConfig().getBoolean("show-glass-for-slots");
        if (!var64) {
            String var65 = HotbarUtils.getHotbar(var0, var1.getUniqueId());
            if (var65 != null) {
                String var73 = HotbarUtils.getHotbar(var0, var1.getUniqueId());

                for (String var80 : var73.split(":")) {
                    boolean var68 = var80.equals("null");
                    if (!var68) {
                        ItemStack var39 = ItemUtils.getFromId(var80, var1);
                        int var40 = HotbarUtils.getSlot(var73, var80);
                        String var41 = String.valueOf(var40 + 1);
                        ItemMeta var42 = var39.getItemMeta();
                        String var43 = var42.getDisplayName()
                                .replace("§4", "")
                                .replace("§c", "")
                                .replace("§6", "")
                                .replace("§e", "")
                                .replace("§2", "")
                                .replace("§a", "")
                                .replace("§b", "")
                                .replace("§3", "")
                                .replace("§1", "")
                                .replace("§9", "")
                                .replace("§d", "")
                                .replace("§5", "")
                                .replace("§f", "")
                                .replace("§7", "")
                                .replace("§0", "")
                                .replace("§8", "");
                        List<String> var44 = var0.getLanguageutils().getPlayerLanguage(var1).getStringList("addons.hotbar-manager.Manager-gui.hotbar-present-items-lore");
                        List<String> var45 = var44.stream()
                                .map(var2x -> var2x.replace("{slot}", var41).replace("{category}", var43).replace("&", "§"))
                                .collect(Collectors.toList());
                        var42.setLore(var45);
                        var31.setItem(HotbarUtils.getSlot(var73, var80) + 36, var39);
                    }
                }
            }
        }

        boolean var69 = FileManager.getConfig().getBoolean("show-glass-for-slots");
        if (var69) {
            boolean var70 = var72.isEmpty();
            if (!var70) {
                Iterator var74 = var72.iterator();

                while (true) {
                    boolean var71 = var74.hasNext();
                    if (!var71) {
                        break;
                    }

                    Integer var76 = (Integer) var74.next();
                    int var78 = var76;
                    var31.setItem(
                            var78 + 36,
                            ItemUtils.getItem(
                                    var1,
                                    Material.STAINED_GLASS_PANE,
                                    1,
                                    14,
                                    ChatColor.RED + "In use!",
                                    false,
                                    5,
                                    null,
                                    new String[]{ChatColor.GRAY + "Slot " + ChatColor.WHITE + (var78 + 1)}
                            )
                    );
                }
            }
        }

        var1.openInventory(var31);
    }

    @EventHandler
    public void onInvClose(InventoryCloseEvent var1) {
        ItemStack var2 = new ItemStack(Material.AIR);
        Player var3 = (Player) var1.getPlayer();
        String var4 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var3).getString("addons.hotbar-manager.Manager-gui.inv-name").replace("&", "§");
        String var5 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var3).getString("addons.hotbar-manager.Selection-gui.inv-name").replace("&", "§");
        boolean var6 = Objects.equals(var1.getView().getTitle(), var4);
        if (!var6) {
            boolean var7 = Objects.equals(var1.getView().getTitle(), var5);
            if (!var7) {
                return;
            }
        }

        var3.setItemOnCursor(var2);
    }

    @EventHandler
    public void onItemDrag(InventoryDragEvent var1) {
        Player var2 = (Player) var1.getWhoClicked();
        String var3 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var2).getString("addons.hotbar-manager.Manager-gui.inv-name").replace("&", "§");
        String var4 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var2).getString("addons.hotbar-manager.Selection-gui.inv-name").replace("&", "§");
        String var5 = var1.getInventory().getName();
        if (var5 != null) {
            boolean var6 = Objects.equals(var1.getInventory().getName(), var3);
            if (!var6) {
                boolean var7 = Objects.equals(var1.getInventory().getName(), var4);
                if (!var7) {
                    return;
                }
            }

            var1.setCancelled(true);
        }
    }

    @EventHandler
    public void onItemDrop(PlayerDropItemEvent var1) {
        Player var2 = var1.getPlayer();
        String var3 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var2).getString("addons.hotbar-manager.Manager-gui.inv-name").replace("&", "§");
        String var4 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var2).getString("addons.hotbar-manager.Selection-gui.inv-name").replace("&", "§");
        String var6 = var2.getOpenInventory().getTopInventory().getName();
        if (var6 != null) {
            boolean var7 = Objects.equals(var2.getOpenInventory().getTopInventory().getName(), var3);
            if (!var7) {
                boolean var8 = Objects.equals(var2.getOpenInventory().getTopInventory().getName(), var4);
                if (!var8) {
                    return;
                }
            }

            var1.setCancelled(true);
            ItemStack var5 = new ItemStack(var1.getItemDrop().getItemStack());
            var2.setItemOnCursor(var5);
            boolean var9 = var2.getInventory().contains(var5);
            if (var9) {
                var2.getInventory().remove(var5);
            }
        }
    }
}
