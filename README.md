# BedWars1058-HotbarManager

Feature-packed hotbar manager add-on for [BedWars1058](https://github.com/andrei1058/BedWars1058).
Players arrange their in-game hotbar from an in-game GUI instead of hand-editing config files.

## Features

- In-game hotbar editor GUI with categories: blocks, melee, tools, ranged, potions, utility, compass
- Drag-and-drop style slot selection with configurable glass panes in empty slots
- Per-player hotbar layouts, persisted either in SQLite (single server) or MySQL (network)
- Works on lobby servers behind BedWarsProxy as well as on regular BedWars1058 game servers
- Configurable GUI item per category, back button and hotbar reset button
- Optional BedWars1058-Compass hook
- `/hbm` opens the manager in the lobby, `/hbmreload` reloads the config

## Requirements

- Java 17
- Spigot/Paper 1.8.8+ (built against the Spigot 1.8.8 API)
- BedWars1058, or BedWarsProxy for lobby servers

## Install

1. Drop `BedWars1058-HotbarManager.jar` into your `plugins/` folder.
2. Start the server once to generate `plugins/BedWars1058-HotbarManager/config.yml`.
3. Set `Bw-proxy-support: true` and fill in the MySQL section if you run behind BedWarsProxy.
4. Restart, then edit the GUI contents in game with `/hbm`.

## Build from source

```bash
./gradlew build
```

The jar lands in `build/libs/BedWars1058-HotbarManager-<version>.jar`.

The build needs two compile-time jars in `libs/`: `bedwars-plugin-25.2.jar` and `BedWarsProxy.jar`.
They are committed to this repository, so a fresh clone builds without extra setup.

## Commands

| Command | Permission | Description |
|---|---|---|
| `/hbm` (`/hotbar`) | `hbm.lobby.open` | Open the hotbar manager in the lobby |
| `/hbmreload` (`/hotbarreload`) | `hbm.reload` | Reload the configuration |

## License

All rights reserved.
