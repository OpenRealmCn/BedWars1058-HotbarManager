package cn.paradisemc.hotbarmanager.database.SQLite;

import cn.paradisemc.hotbarmanager.HotbarManager;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLite implements DatabaseManager {
    private final String url;
    private Connection connection;

    public SQLite(HotbarManager plugin) {
        File file = new File("plugins/BedWars1058/Addons/HotbarManager/", "hbm.db");
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        this.url = "jdbc:sqlite:" + file.getAbsolutePath();

        try {
            ensureConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void ensureConnection() throws SQLException {
        if (this.connection == null || this.connection.isClosed()) {
            try {
                Class.forName("org.sqlite.JDBC");
                this.connection = DriverManager.getConnection(this.url);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void initializeTable() {
        String sql = "CREATE TABLE IF NOT EXISTS `hbm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT,`uuid` VARCHAR(80) NOT NULL, `slot0` VARCHAR(80), `slot1` VARCHAR(80), `slot2` VARCHAR(80), `slot3` VARCHAR(80), `slot4` VARCHAR(80), `slot5` VARCHAR(80), `slot6` VARCHAR(80), `slot7` VARCHAR(80), `slot8` VARCHAR(80));";

        try {
            ensureConnection();
            try (Statement statement = this.connection.createStatement()) {
                statement.executeUpdate(sql);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Connection getConnection() {
        try {
            ensureConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return this.connection;
    }

    public void isClosed() throws SQLException {
        ensureConnection();
    }

    @Override
    public void close() {
        try {
            if (this.connection != null && !this.connection.isClosed()) {
                this.connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}