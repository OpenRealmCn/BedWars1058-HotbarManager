package cn.paradisemc.hotbarmanager.listeners;

import com.andrei1058.bedwars.BedWars;
import com.andrei1058.bedwars.shop.ShopManager;
import com.andrei1058.bedwars.shop.quickbuy.PlayerQuickBuyCache;
import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.guis.ManagerGUI;
import de.tr7zw.changeme.nbtapi.NBTItem;
import cn.paradisemc.hotbarmanager.utils.FileManager;
import cn.paradisemc.hotbarmanager.utils.HotbarUtils;
import cn.paradisemc.hotbarmanager.utils.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryType.SlotType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.Objects;

public class GUIListeners implements Listener {
    private final HotbarManager main;

    public GUIListeners(HotbarManager var1) {
        main = var1;
    }

    public boolean isBedWars1058Present() {
        Plugin var1 = Bukkit.getPluginManager().getPlugin("BedWars1058");
        return var1 != null;
    }

    public boolean isBedWarsProxyPresent() {
        Plugin var1 = Bukkit.getPluginManager().getPlugin("BedWarsProxy");
        return var1 != null;
    }

    @EventHandler
    public void onItemClick(InventoryClickEvent var1) {
        Player var2 = (Player) var1.getWhoClicked();
        String var3 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var2)
                .getString("addons.hotbar-manager.Manager-gui.back-button-name")
                .replace("&", "§");
        String var4 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var2)
                .getString("addons.hotbar-manager.Manager-gui.hotbar-reset-button-name")
                .replace("&", "§");
        String var5 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var2).getString("addons.hotbar-manager.Selection-gui.inv-name").replace("&", "§");
        String var6 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var2)
                .getString("addons.hotbar-manager.successfully-added-item-to-hotbar-slot-message")
                .replace("&", "§");
        String var7 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var2)
                .getString("addons.hotbar-manager.successfully-resetted-hotbar-message")
                .replace("&", "§");
        String var8 = HotbarManager.instance
                .getLanguageutils()
                .getPlayerLanguage(var2)
                .getString("addons.hotbar-manager.successfully-removed-item-from-hotbar-slot-message")
                .replace("&", "§");
        String var9 = HotbarManager.instance.getLanguageutils().getPlayerLanguage(var2).getString("addons.hotbar-manager.Manager-gui.inv-name").replace("&", "§");
        ItemStack var10 = new ItemStack(Material.AIR);
        String var16 = var1.getView().getTitle();
        if (var16 != null) {
            boolean var17 = Objects.equals(var1.getView().getTitle(), var9);
            if (var17) {
                var1.setCancelled(true);
                ItemStack var18 = var1.getCurrentItem();
                if (var18 != null) {
                    ItemMeta var19 = var1.getCurrentItem().getItemMeta();
                    if (var19 != null) {
                        String var20 = var1.getCurrentItem().getItemMeta().getDisplayName();
                        if (var20 != null) {
                            boolean var21 = var1.getCurrentItem().getItemMeta().getDisplayName().equals(var4);
                            if (var21) {
                                HotbarUtils.resetHotBar(main, var2.getUniqueId());
                                var2.sendMessage(var7);
                                var2.setItemOnCursor(var10);
                                ManagerGUI.openManagerGui(main, var2, false);
                            }
                        }
                    }
                }

                ItemStack var22 = var1.getCurrentItem();
                if (var22 != null) {
                    ItemMeta var23 = var1.getCurrentItem().getItemMeta();
                    if (var23 != null) {
                        String var24 = var1.getCurrentItem().getItemMeta().getDisplayName();
                        if (var24 != null) {
                            boolean var25 = var1.getCurrentItem().getItemMeta().getDisplayName().equals(var3);
                            if (var25) {
                                boolean var26 = this.isBedWarsProxyPresent();
                                if (var26) {
                                    var2.closeInventory();
                                } else {
                                    boolean var27 = this.isBedWars1058Present();
                                    if (var27) {
                                        boolean var28 = BedWars.getAPI().getArenaUtil().isPlaying(var2);
                                        if (!var28) {
                                            var2.closeInventory();
                                        } else {
                                            boolean var29 = BedWars.getAPI().getArenaUtil().isPlaying(var2);
                                            if (var29) {
                                                ShopManager.getShop().open(var2, PlayerQuickBuyCache.getQuickBuyCache(var2.getUniqueId()), true);
                                                return;
                                            }
                                        }

                                        return;
                                    }
                                }

                                return;
                            }
                        }
                    }
                }

                SlotType var203 = var1.getSlotType();
                SlotType var31 = SlotType.OUTSIDE;
                SlotType var30 = var203;
                if (var30 != var31) {
                    InventoryType var204 = var1.getClickedInventory().getType();
                    InventoryType var33 = InventoryType.PLAYER;
                    InventoryType var32 = var204;
                    if (var32 != var33) {
                        ItemStack var34 = var1.getCurrentItem();
                        if (var34 != null) {
                            ItemMeta var35 = var1.getCurrentItem().getItemMeta();
                            if (var35 != null) {
                                List var36 = var1.getCurrentItem().getItemMeta().getLore();
                                if (var36 != null) {
                                    boolean var37 = var1.getCurrentItem().getItemMeta().getDisplayName().equals(var4);
                                    if (!var37) {
                                        if (var1.getSlot() < 27 || var1.getSlot() > 44) {
                                            NBTItem var173 = new NBTItem(var1.getCurrentItem());
                                            String var176 = var173.getString("identifier");
                                            ItemStack var179 = ItemUtils.getItem(
                                                    var2,
                                                    var1.getCurrentItem().getType(),
                                                    1,
                                                    0,
                                                    ChatColor.GRAY
                                                            + "Selected: "
                                                            + var1.getCurrentItem().getItemMeta().getDisplayName(),
                                                    false,
                                                    6,
                                                    var176,
                                                    new String[]{(String) null}
                                            );
                                            ManagerGUI.openSelectionGui(main, var2, var179);
                                            var2.setItemOnCursor(var179);
                                            return;
                                        }

                                    }
                                }
                            }
                        }
                    }
                }

                var203 = var1.getSlotType();
                SlotType var75 = SlotType.OUTSIDE;
                SlotType var74 = var203;
                if (var74 != var75) {
                    InventoryType var224 = var1.getClickedInventory().getType();
                    InventoryType var77 = InventoryType.PLAYER;
                    InventoryType var76 = var224;
                    if (var76 != var77) {
                        ItemStack var78 = var1.getCurrentItem();
                        if (var78 != null) {
                            ItemMeta var79 = var1.getCurrentItem().getItemMeta();
                            if (var79 != null) {
                                List var80 = var1.getCurrentItem().getItemMeta().getLore();
                                if (var80 != null) {
                                    int var225 = var1.getSlot();
                                    byte var82 = 5;
                                    int var81 = var225;
                                    if (var81 != var82) {
                                        int var226 = var1.getSlot();
                                        byte var84 = 27;
                                        int var83 = var226;
                                        if (var83 != var84) {
                                            int var227 = var1.getSlot();
                                            byte var86 = 28;
                                            int var85 = var227;
                                            if (var85 != var86) {
                                                int var228 = var1.getSlot();
                                                byte var88 = 29;
                                                int var87 = var228;
                                                if (var87 != var88) {
                                                    int var229 = var1.getSlot();
                                                    byte var90 = 30;
                                                    int var89 = var229;
                                                    if (var89 != var90) {
                                                        int var230 = var1.getSlot();
                                                        byte var92 = 31;
                                                        int var91 = var230;
                                                        if (var91 != var92) {
                                                            int var231 = var1.getSlot();
                                                            byte var94 = 32;
                                                            int var93 = var231;
                                                            if (var93 != var94) {
                                                                int var232 = var1.getSlot();
                                                                byte var96 = 33;
                                                                int var95 = var232;
                                                                if (var95 != var96) {
                                                                    int var233 = var1.getSlot();
                                                                    byte var98 = 34;
                                                                    int var97 = var233;
                                                                    if (var97 != var98) {
                                                                        int var234 = var1.getSlot();
                                                                        byte var100 = 35;
                                                                        int var99 = var234;
                                                                        if (var99 != var100) {
                                                                            NBTItem var172 = new NBTItem(var1.getCurrentItem());
                                                                            String var175 = var172.getString("identifier");
                                                                            var1.getClickedInventory().setItem(var1.getSlot(), null);
                                                                            var2.updateInventory();
                                                                            var2.sendMessage(var8);
                                                                            int var178 = var1.getSlot() - 36;
                                                                            HotbarUtils.removeFromHotbar(main, var2.getUniqueId(), var175, var178);
                                                                            String var183 = HotbarUtils.getHotbar(main, var2.getUniqueId());
                                                                            boolean var101 = HotbarManager.debug;
                                                                            if (var101) {
                                                                                System.out.println(var183);
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                return;
            }
        }

        String var102 = var1.getView().getTitle();
        if (var102 != null) {
            boolean var103 = Objects.equals(var1.getView().getTitle(), var5);
            if (var103) {
                var1.setCancelled(true);
                SlotType var10000 = var1.getSlotType();
                SlotType var105 = SlotType.OUTSIDE;
                SlotType var104 = var10000;
                if (var104 != var105) {
                    if (var1.getSlot() < 36 || var1.getSlot() > 44) {
                        var2.setItemOnCursor(var10);
                        ManagerGUI.openManagerGui(main, var2, false);
                        boolean var124 = HotbarManager.debug;
                        if (var124) {
                            System.out.println("Slot type : " + var1.getSlotType());
                            System.out.println("ClickedInventory type : " + var1.getClickedInventory());
                        }
                    }

                }

                ItemStack var125 = var1.getCurrentItem();
                if (var125 != null) {
                    ItemMeta var126 = var1.getCurrentItem().getItemMeta();
                    if (var126 != null) {
                        String var127 = var1.getCurrentItem().getItemMeta().getDisplayName();
                        if (var127 != null) {
                            boolean var128 = var1.getCurrentItem().getItemMeta().getDisplayName().equals(var3);
                            if (var128) {
                                var2.setItemOnCursor(var10);
                                ManagerGUI.openManagerGui(main, var2, false);
                            }
                        }
                    }
                }

                boolean var129 = FileManager.getConfig().getBoolean("show-glass-for-slots");
                label742:
                if (!var129) {
                    if (var1.getSlot() < 36 || var1.getSlot() > 44) {
                        break label742;
                    }


                    int var11 = var1.getSlot() - 36;
                    NBTItem var12 = new NBTItem(var2.getItemOnCursor());
                    String var13 = var12.getString("identifier");
                    var2.setItemOnCursor(var10);
                    ManagerGUI.openManagerGui(main, var2, false);
                    boolean var148 = HotbarUtils.getHotbar(main, var2.getUniqueId()).contains("compass-category0");
                    if (var148) {
                        boolean var149 = var13.equals("compass-category");
                        if (var149) {
                            String var180 = HotbarUtils.getHotbar(main, var2.getUniqueId());
                            int var15 = HotbarUtils.getSlot(var180, "compass-category0");
                            HotbarUtils.removeFromHotbar(main, var2.getUniqueId(), "compass-category0", var15);
                            HotbarUtils.modifyHotbar(main, var2.getUniqueId(), var11, "compass-category0");
                            var2.setItemOnCursor(var10);
                            ManagerGUI.openManagerGui(main, var2, false);
                            return;
                        }
                    }

                    int var14 = 0;

                    while (true) {
                        byte var151 = 9;
                        if (var14 > var151) {
                            ItemStack var153 = var1.getCurrentItem();
                            if (var153 != null) {
                                ItemMeta var154 = var1.getCurrentItem().getItemMeta();
                                if (var154 != null) {
                                    String var155 = var1.getCurrentItem().getItemMeta().getDisplayName();
                                    if (var155 != null) {
                                        boolean var156 = var1.getCurrentItem().getItemMeta().getDisplayName().equals(ChatColor.RED + "In use!");
                                        if (var156) {
                                            var2.sendMessage(ChatColor.RED + "This slot is already in use!");
                                            var2.playSound(var2.getLocation(), Sound.NOTE_BASS, 1.0F, 1.0F);
                                            return;
                                        }
                                    }
                                }
                            }
                            break;
                        }

                        boolean var152 = HotbarUtils.getHotbar(main, var2.getUniqueId()).contains(var13 + var14);
                        if (!var152) {
                            var2.getOpenInventory().getTopInventory().setItem(var11 + 45, ItemUtils.getFromId(var13, var2));
                            var2.sendMessage(var6);
                            HotbarUtils.modifyHotbar(main, var2.getUniqueId(), var11, var13 + var14);
                            var2.setItemOnCursor(var10);
                            ManagerGUI.openManagerGui(main, var2, false);
                            return;
                        }

                        var14++;
                    }
                }

                boolean var157 = FileManager.getConfig().getBoolean("show-glass-for-slots");
                if (var157) {
                    ItemStack var158 = var1.getCurrentItem();
                    if (var158 != null) {
                        ItemMeta var159 = var1.getCurrentItem().getItemMeta();
                        if (var159 != null) {
                            String var160 = var1.getCurrentItem().getItemMeta().getDisplayName();
                            if (var160 != null) {
                                boolean var161 = var1.getCurrentItem().getItemMeta().getDisplayName().equals(ChatColor.GREEN + "Click to select");
                                if (var161) {
                                    int var171 = var1.getSlot() - 36;
                                    NBTItem var174 = new NBTItem(var2.getItemOnCursor());
                                    String var177 = var174.getString("identifier");
                                    var2.setItemOnCursor(var10);
                                    ManagerGUI.openManagerGui(main, var2, false);
                                    boolean var162 = HotbarUtils.getHotbar(main, var2.getUniqueId()).contains("compass-category0");
                                    if (var162) {
                                        boolean var163 = var177.equals("compass-category");
                                        if (var163) {
                                            String var182 = HotbarUtils.getHotbar(main, var2.getUniqueId());
                                            int var184 = HotbarUtils.getSlot(var182, "compass-category0");
                                            HotbarUtils.removeFromHotbar(main, var2.getUniqueId(), "compass-category0", var184);
                                            HotbarUtils.modifyHotbar(main, var2.getUniqueId(), var171, "compass-category0");
                                            var2.setItemOnCursor(var10);
                                            ManagerGUI.openManagerGui(main, var2, false);
                                            return;
                                        }
                                    }

                                    int var181 = 0;

                                    while (true) {
                                        byte var165 = 9;
                                        if (var181 > var165) {
                                            ItemStack var167 = var1.getCurrentItem();
                                            if (var167 != null) {
                                                ItemMeta var168 = var1.getCurrentItem().getItemMeta();
                                                if (var168 != null) {
                                                    String var169 = var1.getCurrentItem().getItemMeta().getDisplayName();
                                                    if (var169 != null) {
                                                        boolean var170 = var1.getCurrentItem().getItemMeta().getDisplayName().equals(ChatColor.RED + "In use!");
                                                        if (var170) {
                                                            var2.sendMessage(ChatColor.RED + "This slot is already in use!");
                                                            var2.playSound(var2.getLocation(), Sound.NOTE_BASS, 1.0F, 1.0F);
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        }

                                        boolean var166 = HotbarUtils.getHotbar(main, var2.getUniqueId()).contains(var177 + var181);
                                        if (!var166) {
                                            var2.getOpenInventory().getTopInventory().setItem(var171 + 45, ItemUtils.getFromId(var177, var2));
                                            var2.sendMessage(var6);
                                            HotbarUtils.modifyHotbar(main, var2.getUniqueId(), var171, var177 + var181);
                                            var2.setItemOnCursor(var10);
                                            ManagerGUI.openManagerGui(main, var2, false);
                                            return;
                                        }

                                        var181++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
