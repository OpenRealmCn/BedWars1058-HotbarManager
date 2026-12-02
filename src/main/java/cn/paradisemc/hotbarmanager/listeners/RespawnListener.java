package cn.paradisemc.hotbarmanager.listeners;

import com.andrei1058.bedwars.api.arena.GameState;
import com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent;
import com.andrei1058.bedwars.api.events.player.PlayerReSpawnEvent;
import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.utils.FileManager;
import cn.paradisemc.hotbarmanager.utils.HotbarUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

import java.util.function.Predicate;

public class RespawnListener implements Listener {

    private final HotbarManager main;

    public RespawnListener(HotbarManager main) {
        this.main = main;
    }

    @EventHandler
    public void onSpawn(GameStateChangeEvent event) {
        if (event.getNewState() == GameState.playing) {
            for (Player player : event.getArena().getWorld().getPlayers()) {
                this.respawnItems(player);
            }
        }
    }

    @EventHandler
    public void onRespawn(PlayerReSpawnEvent event) {
        this.respawnItems(event.getPlayer());
    }

    public void respawnItems(Player player) {
        String hotbarConfig = HotbarUtils.getHotbar(this.main, player.getUniqueId());
        if (hotbarConfig == null) return;

        if (FileManager.getConfig().getBoolean("Manager-gui.enable-compass-category")) {
             if (!hotbarConfig.contains("compass-category0")) {
                 for (int i = 0; i < 9; i++) {
                     ItemStack item = player.getInventory().getItem(i);
                     if (item != null && item.getType() == Material.COMPASS) {
                         player.getInventory().setItem(i, null);
                         player.getInventory().setItem(17, item);
                         break;
                     }
                 }
             }
        }

        scheduleItemMove(player, hotbarConfig, "tools-category0", item -> item.getType().toString().contains("_PICKAXE"));
        scheduleItemMove(player, hotbarConfig, "tools-category1", item -> item.getType().toString().contains("_AXE"));
        scheduleItemMove(player, hotbarConfig, "tools-category2", item -> item.getType() == Material.SHEARS);
        
        scheduleItemMove(player, hotbarConfig, "melee-category0", item -> item.getType() == Material.WOOD_SWORD);
        scheduleItemMove(player, hotbarConfig, "melee-category1", item -> item.getType() == Material.WOOD_SWORD);
        scheduleItemMove(player, hotbarConfig, "melee-category2", item -> item.getType() == Material.WOOD_SWORD);
        scheduleItemMove(player, hotbarConfig, "melee-category3", item -> item.getType() == Material.WOOD_SWORD);
        
        if (FileManager.getConfig().getBoolean("Manager-gui.enable-compass-category")) {
            scheduleItemMove(player, hotbarConfig, "compass-category0", item -> item.getType() == Material.COMPASS);
        }
    }

    private void scheduleItemMove(Player player, String hotbarConfig, String categoryKey, Predicate<ItemStack> matcher) {
        if (hotbarConfig.contains(categoryKey)) {
            Bukkit.getScheduler().runTaskLater(main, () -> {
                int targetSlot = HotbarUtils.getSlot(hotbarConfig, categoryKey);
                for (int i = 0; i < 36; i++) {
                    ItemStack item = player.getInventory().getItem(i);
                    if (item != null && matcher.test(item)) {
                        if (i == targetSlot) return;

                        ItemStack targetItem = player.getInventory().getItem(targetSlot);
                        
                        player.getInventory().setItem(i, null);
                        player.getInventory().setItem(targetSlot, item);
                        if (targetItem != null) {
                            player.getInventory().addItem(targetItem);
                        }
                        return;
                    }
                }
            }, 2L);
        }
    }
}
