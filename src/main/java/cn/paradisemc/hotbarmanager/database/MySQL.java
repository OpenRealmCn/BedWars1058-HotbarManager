package cn.paradisemc.hotbarmanager.database;

import com.andrei1058.bedwars.api.BedWars;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.concurrent.TimeUnit;

public class MySQL {
    private static String[] lIlIllIlll;
    private static Class[] lIlIlllIII;

    static {
        llIlllllIlI();
    }

    private int port;
    private boolean certificateVerification;
    private HikariDataSource hikari;
    private int poolSize;
    private long maxLifeTime;
    private String host = this.getBedWarsConfig().getString("database.host");
    private String username;
    private String password;
    private boolean ssl;
    private String database = this.getBedWarsConfig().getString("database.database");

    public MySQL() {
        this.username = this.getBedWarsConfig().getString("database.user");
        this.password = this.getBedWarsConfig().getString("database.pass");
        this.port = this.getBedWarsConfig().getInt("database.port");
        this.ssl = this.getBedWarsConfig().getBoolean("database.ssl");
        this.certificateVerification = this.getBedWarsConfig().getBoolean("database.verify-certificate", true);
        this.poolSize = this.getBedWarsConfig().getInt("database.pool-size", 10);
        this.maxLifeTime = this.getBedWarsConfig().getLong("database.max-lifetime", 1800000L);
    }

    private static void llIlllllIlI() {
        lIlIllIlll = new String[60];
        lIlIlllIII = new Class[6];
    }

    public static boolean isBedWarsProxyPresent() {
        Plugin var0 = Bukkit.getPluginManager().getPlugin("BedWarsProxy");
        return var0 != null;
    }

    public static boolean isBedWars1058Present() {
        Plugin var0 = Bukkit.getPluginManager().getPlugin("BedWars1058");
        return var0 != null;
    }

    public HikariDataSource getHikari() {
        return this.hikari;
    }

    public boolean isConnected() {
        HikariDataSource var2 = this.hikari;
        return var2 != null;
    }

    public void disconnect() {
        boolean var1 = this.isConnected();
        if (var1) {
            this.hikari.close();
        }
    }

    public void connect() {
        HikariConfig var1 = new HikariConfig();
        var1.setJdbcUrl("jdbc:mysql://" + this.host + ":" + this.port + "/" + this.database);
        var1.setPoolName("HBM-POOL");
        var1.setMaximumPoolSize(this.poolSize);
        var1.setMaxLifetime(this.maxLifeTime);
        var1.setUsername(this.username);
        var1.setPassword(this.password);
        var1.addDataSourceProperty("useSSL", String.valueOf(this.ssl));
        boolean var2 = this.certificateVerification;
        if (!var2) {
            var1.addDataSourceProperty("verifyServerCertificate", String.valueOf(false));
        }

        var1.addDataSourceProperty("characterEncoding", "utf8");
        var1.addDataSourceProperty("encoding", "UTF-8");
        var1.addDataSourceProperty("useUnicode", "true");
        var1.addDataSourceProperty("rewriteBatchedStatements", "true");
        var1.addDataSourceProperty("jdbcCompliantTruncation", "false");
        var1.addDataSourceProperty("cachePrepStmts", "true");
        var1.addDataSourceProperty("prepStmtCacheSize", "275");
        var1.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        var1.addDataSourceProperty("socketTimeout", String.valueOf(TimeUnit.SECONDS.toMillis(30L)));
        this.hikari = new HikariDataSource(var1);
    }

    private YamlConfiguration getBedWarsConfig() {
        boolean var3 = isBedWars1058Present();
        if (var3) {
            BedWars var6 = Bukkit.getServicesManager().getRegistration(BedWars.class).getProvider();
            return var6.getConfigs().getMainConfig().getYml();
        } else {
            boolean var4 = isBedWarsProxyPresent();
            if (var4) {
                File var5 = new File("plugins/BedWarsProxy/config.yml");
                return YamlConfiguration.loadConfiguration(var5);
            } else {
                BedWars var1 = Bukkit.getServicesManager().getRegistration(BedWars.class).getProvider();
                return var1.getConfigs().getMainConfig().getYml();
            }
        }
    }

    public void init() {
        try (Connection connection = this.hikari.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS `hbm` (ID INT NOT NULL AUTO_INCREMENT PRIMARY KEY, `UUID` VARCHAR(80) NOT NULL, `SLOT0` VARCHAR(80), `SLOT1` VARCHAR(80), `SLOT2` VARCHAR(80), `SLOT3` VARCHAR(80), `SLOT4` VARCHAR(80), `SLOT5` VARCHAR(80), `SLOT6` VARCHAR(80), `SLOT7` VARCHAR(80), `SLOT8` VARCHAR(80));"
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
