package cn.paradisemc.hotbarmanager.listeners;

import com.andrei1058.bedwars.api.events.shop.ShopBuyEvent;
import com.andrei1058.bedwars.api.language.Language;
import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.guis.ManagerGUI;
import cn.paradisemc.hotbarmanager.utils.FileManager;
import cn.paradisemc.hotbarmanager.utils.HotbarSet;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.stream.Collectors;

public class ShopListener implements Listener {
    private final HotbarManager main;

    public ShopListener(HotbarManager main) {
        this.main = main;
    }

    @EventHandler
    public void onShopOpen(InventoryOpenEvent event) {
        Player player = (Player) event.getPlayer();
        String materialName = FileManager.getConfig().getString("hotbar-manager-opener-shop-material");
        if (materialName == null) materialName = "CHEST";
        
        String name = main.getLanguageutils()
                .getPlayerLanguage(player)
                .getString("addons.hotbar-manager.hotbar-manager-opener-shop-name");
        if (name == null) name = "Hotbar Manager";
        name = name.replace("&", "§");

        String slotStr = FileManager.getConfig().getString("hotbar-manager-opener-shop-slot");
        
        String viewTitle = event.getView().getTitle();
        if (viewTitle != null && viewTitle.equalsIgnoreCase(Language.getMsg(player, "shop-items-messages.inventory-name"))) {
            Material material = Material.matchMaterial(materialName);
            if (material == null) return;
            
            ItemStack item = new ItemStack(material);
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.setDisplayName(name);
                List<String> lore = main.getLanguageutils().getPlayerLanguage(player).getStringList("addons.hotbar-manager.hotbar-manager-opener-shop-lore");
                List<String> coloredLore = lore.stream().map(line -> line.replace("&", "§")).collect(Collectors.toList());
                meta.setLore(coloredLore);
                item.setItemMeta(meta);
                
                try {
                    int slot = Integer.parseInt(slotStr);
                    event.getInventory().setItem(slot, item);
                } catch (NumberFormatException e) {
                    // Ignore invalid slot
                }
            }
        }
    }

    @EventHandler
    public void onItemClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        String name = main.getLanguageutils()
                .getPlayerLanguage(player)
                .getString("addons.hotbar-manager.hotbar-manager-opener-shop-name");
        if (name == null) name = "Hotbar Manager";
        name = name.replace("&", "§");

        String viewTitle = event.getView().getTitle();
        if (viewTitle != null && viewTitle.equalsIgnoreCase(Language.getMsg(player, "shop-items-messages.inventory-name"))) {
            ItemStack currentItem = event.getCurrentItem();
            if (currentItem != null && currentItem.getItemMeta() != null) {
                String displayName = currentItem.getItemMeta().getDisplayName();
                if (displayName != null && displayName.equals(name)) {
                    ManagerGUI.openManagerGui(this.main, player, false);
                }
            }
        }
    }

    @EventHandler
    public void onBuy(ShopBuyEvent event) {
        Player player = event.getBuyer();
        String identifier = event.getCategoryContent().getIdentifier();
        if (identifier != null) {
            identifier = identifier.replace(".", "#");
            ItemStack itemStack = event.getCategoryContent().getItemStack(player);
            if (itemStack != null) {
                Material material = itemStack.getType();
                HotbarSet.shopBuySet(player, identifier, material);
            }
        }
    }
}
