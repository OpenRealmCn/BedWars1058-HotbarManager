package cn.paradisemc.hotbarmanager.listeners;

import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.database.CustomPlayer;
import cn.paradisemc.hotbarmanager.utils.PlayerDataStore;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinListener implements Listener {
    private final HotbarManager main;

    public JoinListener(HotbarManager var1) {
        this.main = var1;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent var1) {
        Player var2 = var1.getPlayer();
        CustomPlayer var3 = new CustomPlayer(this.main, var2.getUniqueId());
        boolean var4 = HotbarManager.debug;
        if (var4) {
            System.out.println(var3);
            System.out.println(var2.getUniqueId());
            System.out.println(this.main.getPlayerManager());
        }

        this.main.getPlayerManager().addCustomPlayer(var2.getUniqueId(), var3);
        PlayerDataStore.storeSort(this.main, var2.getUniqueId());
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent var1) {
        this.main.getPlayerManager().removeCustomPlayer(var1.getPlayer().getUniqueId());
    }
}
