package cn.openrealm.hotbarmanager.database.SQLite;

import java.sql.Connection;

public interface DatabaseManager {
    void initializeTable();

    void close();

    Connection getConnection();
}
