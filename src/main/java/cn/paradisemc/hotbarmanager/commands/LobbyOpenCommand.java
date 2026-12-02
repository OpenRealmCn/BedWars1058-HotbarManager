package cn.paradisemc.hotbarmanager.commands;

import com.andrei1058.bedwars.BedWars;
import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.guis.ManagerGUI;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LobbyOpenCommand implements CommandExecutor {

    private final HotbarManager main;

    public LobbyOpenCommand(HotbarManager main) {
        this.main = main;
    }

    public boolean isBedWarsProxyPresent() {
        return Bukkit.getPluginManager().getPlugin("BedWarsProxy") != null;
    }

    public boolean isBedWars1058Present() {
        return Bukkit.getPluginManager().getPlugin("BedWars1058") != null;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            Bukkit.getConsoleSender().sendMessage("You Can Not Use This Command From Console ! This is a player only command!");
            return true;
        }

        Player player = (Player) sender;

        if (command.getName().equalsIgnoreCase("hbm")) {
            if (isBedWarsProxyPresent()) {
                ManagerGUI.openManagerGui(this.main, player, false);
            } else if (isBedWars1058Present()) {
                if (BedWars.getAPI().getArenaUtil().isPlaying(player)) {
                    player.sendMessage("You Can Not Use This Command While Playing");
                } else {
                    ManagerGUI.openManagerGui(this.main, player, false);
                }
            }
        }

        return true;
    }
}
