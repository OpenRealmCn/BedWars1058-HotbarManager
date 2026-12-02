package cn.paradisemc.hotbarmanager.database;

import cn.paradisemc.hotbarmanager.HotbarManager;
import cn.paradisemc.hotbarmanager.utils.FileManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class CustomPlayer {
    private final Object lock = new Object();
    private String slot0;
    private String slot1;
    private String slot2;
    private String slot3;
    private String slot4;
    private String slot5;
    private String slot6;
    private String slot7;
    private String slot8;
    private UUID uuid;

    public CustomPlayer(HotbarManager plugin, UUID uuid) {
        this.uuid = uuid;
        boolean proxySupport = FileManager.getConfig().getBoolean("Bw-proxy-support");

        try (Connection connection = proxySupport ? plugin.getMySQL().getHikari().getConnection() : plugin.getSQLite().getConnection()) {
            
            boolean dataFound = false;
            try (PreparedStatement selectStmt = connection.prepareStatement("SELECT SLOT0, SLOT1, SLOT2, SLOT3, SLOT4, SLOT5, SLOT6, SLOT7, SLOT8 FROM hbm WHERE UUID = ?;")) {
                selectStmt.setString(1, uuid.toString());
                try (ResultSet rs = selectStmt.executeQuery()) {
                    if (rs.next()) {
                        this.slot0 = rs.getString("SLOT0");
                        this.slot1 = rs.getString("SLOT1");
                        this.slot2 = rs.getString("SLOT2");
                        this.slot3 = rs.getString("SLOT3");
                        this.slot4 = rs.getString("SLOT4");
                        this.slot5 = rs.getString("SLOT5");
                        this.slot6 = rs.getString("SLOT6");
                        this.slot7 = rs.getString("SLOT7");
                        this.slot8 = rs.getString("SLOT8");
                        dataFound = true;
                    }
                }
            }

            if (!dataFound) {
                setDefaultSlots();
                try (PreparedStatement insertStmt = connection.prepareStatement("INSERT INTO hbm ( UUID, SLOT0, SLOT1, SLOT2, SLOT3, SLOT4, SLOT5, SLOT6, SLOT7, SLOT8) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);")) {
                    insertStmt.setString(1, uuid.toString());
                    insertStmt.setString(2, this.slot0);
                    insertStmt.setString(3, this.slot1);
                    insertStmt.setString(4, this.slot2);
                    insertStmt.setString(5, this.slot3);
                    insertStmt.setString(6, this.slot4);
                    insertStmt.setString(7, this.slot5);
                    insertStmt.setString(8, this.slot6);
                    insertStmt.setString(9, this.slot7);
                    insertStmt.setString(10, this.slot8);
                    insertStmt.executeUpdate();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void setDefaultSlots() {
        boolean melee = FileManager.getConfig().getBoolean("Manager-gui.enable-melee-category");
        boolean compass = FileManager.getConfig().getBoolean("Manager-gui.enable-compass-category");

        // Default all to null first
        this.slot0 = "null";
        this.slot1 = "null";
        this.slot2 = "null";
        this.slot3 = "null";
        this.slot4 = "null";
        this.slot5 = "null";
        this.slot6 = "null";
        this.slot7 = "null";
        this.slot8 = "null";

        if (melee && !compass) {
            this.slot0 = "melee-category0";
        } else if (compass && !melee) {
            this.slot8 = "compass-category0";
        } else if (compass && melee) {
            this.slot8 = "compass-category0";
            this.slot0 = "melee-category0";
        }
    }

    private void updateSlot(HotbarManager plugin, String column, String value) {
        boolean proxySupport = FileManager.getConfig().getBoolean("Bw-proxy-support");
        try (Connection connection = proxySupport ? plugin.getMySQL().getHikari().getConnection() : plugin.getSQLite().getConnection();
             PreparedStatement stmt = connection.prepareStatement("UPDATE hbm SET " + column + " = ? WHERE UUID = ?;")) {
            stmt.setString(1, value);
            stmt.setString(2, this.uuid.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void resetHotbar(HotbarManager plugin, UUID uuid) {
        setDefaultSlots();
        boolean proxySupport = FileManager.getConfig().getBoolean("Bw-proxy-support");
        try (Connection connection = proxySupport ? plugin.getMySQL().getHikari().getConnection() : plugin.getSQLite().getConnection();
             PreparedStatement stmt = connection.prepareStatement("UPDATE hbm SET SLOT0=?, SLOT1=?, SLOT2=?, SLOT3=?, SLOT4=?, SLOT5=?, SLOT6=?, SLOT7=?, SLOT8=? WHERE UUID=?;")) {
            stmt.setString(1, this.slot0);
            stmt.setString(2, this.slot1);
            stmt.setString(3, this.slot2);
            stmt.setString(4, this.slot3);
            stmt.setString(5, this.slot4);
            stmt.setString(6, this.slot5);
            stmt.setString(7, this.slot6);
            stmt.setString(8, this.slot7);
            stmt.setString(9, this.slot8);
            stmt.setString(10, this.uuid.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String getSlot0() { return slot0; }
    public String getSlot1() { return slot1; }
    public String getSlot2() { return slot2; }
    public String getSlot3() { return slot3; }
    public String getSlot4() { return slot4; }
    public String getSlot5() { return slot5; }
    public String getSlot6() { return slot6; }
    public String getSlot7() { return slot7; }
    public String getSlot8() { return slot8; }

    public void setSlot0(HotbarManager plugin, String value, UUID uuid) {
        this.slot0 = value;
        updateSlot(plugin, "SLOT0", value);
    }
    public void setSlot1(HotbarManager plugin, String value, UUID uuid) {
        this.slot1 = value;
        updateSlot(plugin, "SLOT1", value);
    }
    public void setSlot2(HotbarManager plugin, String value, UUID uuid) {
        this.slot2 = value;
        updateSlot(plugin, "SLOT2", value);
    }
    public void setSlot3(HotbarManager plugin, String value, UUID uuid) {
        this.slot3 = value;
        updateSlot(plugin, "SLOT3", value);
    }
    public void setSlot4(HotbarManager plugin, String value, UUID uuid) {
        this.slot4 = value;
        updateSlot(plugin, "SLOT4", value);
    }
    public void setSlot5(HotbarManager plugin, String value, UUID uuid) {
        this.slot5 = value;
        updateSlot(plugin, "SLOT5", value);
    }
    public void setSlot6(HotbarManager plugin, String value, UUID uuid) {
        this.slot6 = value;
        updateSlot(plugin, "SLOT6", value);
    }
    public void setSlot7(HotbarManager plugin, String value, UUID uuid) {
        this.slot7 = value;
        updateSlot(plugin, "SLOT7", value);
    }
    public void setSlot8(HotbarManager plugin, String value, UUID uuid) {
        this.slot8 = value;
        updateSlot(plugin, "SLOT8", value);
    }
}
