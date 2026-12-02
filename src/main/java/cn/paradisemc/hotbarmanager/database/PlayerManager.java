package cn.paradisemc.hotbarmanager.database;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerManager {

    private final Map<UUID, CustomPlayer> customPlayers;

    public PlayerManager() {
        this.customPlayers = new HashMap<>();
    }

    public void addCustomPlayer(UUID uuid, CustomPlayer customPlayer) {
        this.customPlayers.put(uuid, customPlayer);
    }

    public void removeCustomPlayer(UUID uuid) {
        this.customPlayers.remove(uuid);
    }

    public CustomPlayer getCustomPlayer(UUID uuid) {
        return this.customPlayers.get(uuid);
    }
}