package cn.paradisemc.hotbarmanager;

import cn.paradisemc.hotbarmanager.commands.ReloadCommand;
import cn.paradisemc.hotbarmanager.commands.LobbyOpenCommand;
import cn.paradisemc.hotbarmanager.database.MySQL;
import cn.paradisemc.hotbarmanager.database.PlayerManager;
import cn.paradisemc.hotbarmanager.database.SQLite.DatabaseManager;
import cn.paradisemc.hotbarmanager.database.SQLite.SQLite;
import cn.paradisemc.hotbarmanager.guis.ManagerGUI;
import cn.paradisemc.hotbarmanager.listeners.GUIListeners;
import cn.paradisemc.hotbarmanager.listeners.JoinListener;
import cn.paradisemc.hotbarmanager.listeners.RespawnListener;
import cn.paradisemc.hotbarmanager.listeners.ShopListener;
import cn.paradisemc.hotbarmanager.utils.FileManager;
import cn.paradisemc.hotbarmanager.utils.LanguageUtils;
import cn.paradisemc.hotbarmanager.utils.LoadCategoryContents;
import cn.paradisemc.hotbarmanager.utils.TransformYML;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Server;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

public class HotbarManager extends JavaPlugin implements Listener {
    public static HotbarManager instance;
    public static boolean debug = false;

    public Server server;
    private String pluginVersion;
    private final String pluginName = "BedWars1058-HotbarManager";
    private PlayerManager playerManager;
    private DatabaseManager databaseManager;
    private MySQL mysql;
    private LanguageUtils lutils;
    private FileManager fileManager;

    public HotbarManager() {
        this.pluginVersion = this.getDescription().getVersion();
        this.server = this.getServer();
    }

    public static boolean isBedWarsProxyPresent() {
        return Bukkit.getPluginManager().getPlugin("BedWarsProxy") != null;
    }

    public static boolean isBedWars1058Present() {
        return Bukkit.getPluginManager().getPlugin("BedWars1058") != null;
    }

    public boolean isBedWars1058CompassPresent() {
        return Bukkit.getPluginManager().getPlugin("BedWars1058-Compass") != null;
    }

    @Override
    public void onDisable() {
        if (FileManager.getConfig().getBoolean("Bw-proxy-support")) {
            if (this.mysql != null) {
                this.mysql.disconnect();
            }
        }
    }

    public MySQL getMySQL() {
        return this.mysql;
    }

    public DatabaseManager getSQLite() {
        return this.databaseManager;
    }

    public PlayerManager getPlayerManager() {
        return this.playerManager;
    }

    public LanguageUtils getLanguageutils() {
        return this.lutils;
    }

    private void registerEvents() {
        this.getLogger().log(Level.INFO, "Registering Events");
        PluginManager pm = this.server.getPluginManager();

        if (isBedWars1058Present()) {
            pm.registerEvents(new ShopListener(this), this);
            pm.registerEvents(new ManagerGUI(), this);
            pm.registerEvents(new RespawnListener(this), this);
            pm.registerEvents(new GUIListeners(this), this);
            pm.registerEvents(new JoinListener(this), this);
        } else if (isBedWarsProxyPresent()) {
            pm.registerEvents(new ManagerGUI(), this);
            pm.registerEvents(new GUIListeners(this), this);
        }
    }

    public void registerCommand() {
        this.getLogger().log(Level.INFO, "Registering Commands");
        if (this.getCommand("hbm") != null) {
            this.getCommand("hbm").setExecutor(new LobbyOpenCommand(this));
        }
        if (this.getCommand("hbmreload") != null) {
            this.getCommand("hbmreload").setExecutor(new ReloadCommand(this));
        }
    }

    private void printStartupMessage(String hookMessage) {
        ConsoleCommandSender console = Bukkit.getConsoleSender();
        console.sendMessage("-------------------------------------------------");
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r "));
        console.sendMessage(this.pluginName + " v" + this.pluginVersion);
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r "));
        console.sendMessage("Successfully Loaded");
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r "));
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', hookMessage));
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r "));
        console.sendMessage("Author - jiuxian_baka");
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r "));
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&7Running Java &f" + System.getProperty("java.version")));
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&7Running &f" + Bukkit.getServer().getName() + " &7fork &fv" + Bukkit.getServer().getBukkitVersion()));
        console.sendMessage("-------------------------------------------------");
        console.sendMessage(ChatColor.translateAlternateColorCodes('&', "&r "));
    }

    private void initHooks() {
        if (isBedWars1058Present()) {
            if (this.isBedWars1058CompassPresent()) {
                LoadCategoryContents.load();
                printStartupMessage("&fBedWars1058 &7found and hooked successfully.\n&r \n&r \n&fBedWars1058-Compass &7found and hooked successfully.");
            } else {
                LoadCategoryContents.load();
                printStartupMessage("&fBedWars1058 &7found and hooked successfully.");
            }
        } else if (isBedWarsProxyPresent()) {
            printStartupMessage("&fBedWarsProxy &7found and hooked successfully.");
        } else {
            Bukkit.getLogger().severe("There is no BedWars plugin installed!");
            Bukkit.getLogger().severe("Disabling...");
            Bukkit.getPluginManager().disablePlugin(this);
            Bukkit.getScheduler().cancelTasks(this);
        }
    }

    @Override
    public void onEnable() {
        instance = this;

        this.fileManager = new FileManager(this);

        this.registerCommand();
        this.registerEvents();

        boolean proxySupport = FileManager.getConfig().getBoolean("Bw-proxy-support");

        if (proxySupport) {
            this.mysql = new MySQL();
            try {
                this.mysql.connect();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.playerManager = new PlayerManager();
            this.mysql.init();
        } else {
            this.playerManager = new PlayerManager();
            this.databaseManager = new SQLite(this);
            this.databaseManager.initializeTable();
            TransformYML.transform(this);
        }

        this.lutils = new LanguageUtils();
        try {
            this.lutils.addLanguagePaths();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if (this.getConfig().getBoolean("debug")) {
            debug = true;
        }

        this.initHooks();
    }
}