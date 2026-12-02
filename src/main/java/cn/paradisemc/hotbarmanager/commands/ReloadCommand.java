package cn.paradisemc.hotbarmanager.commands;

import com.andrei1058.bedwars.BedWars;
import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.database.MySQL;
import cn.paradisemc.hotbarmanager.utils.FileManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ReloadCommand implements CommandExecutor {
    private final HotbarManager main;

    public ReloadCommand(HotbarManager main) {
        this.main = main;
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("hbmreload")) {
            if (isBedWarsProxyPresent()) {
                main.reloadConfig();
            } else if (isBedWars1058Present()) {
                if (sender instanceof Player) {
                    Player player = (Player) sender;
                    if (BedWars.getAPI().getArenaUtil().isPlaying(player)) {
                        player.sendMessage("You Can Not Use This Command While Playing");
                    } else {
                        FileManager.reload();
                        player.sendMessage("reloaded");
                    }
                }
            }
            return true;
        }
        return true;
    }

    public boolean isBedWarsProxyPresent() {
        return MySQL.isBedWarsProxyPresent();
    }

    public boolean isBedWars1058Present() {
        return MySQL.isBedWars1058Present();
    }
}
