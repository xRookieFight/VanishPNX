# VanishPNX
Advanced vanish plugin for PowerNukkitX written with Kotlin.

---
> [!IMPORTANT]
> This plugin is on a beta version, bugs may occur. If you find an issue please report it from issues page.

---

## Features
- Removes vanished player from the player list.
- Customisable configuration
- Custom events for developers

---

## Getting Started

### Installation
1. Download the latest release from [VanishPNX](https://github.com/xRookieFight/VanishPNX/releases).
2. Place the JAR file into the `plugins` folder of your PowerNukkitX server.
3. Start or reload your server.

---

## Commands
| Command            | Description              | Permission       | Alias |
|--------------------|--------------------------|------------------|-------|
| `/vanish `         | Vanishes yourself        | vanish.use       | `/v`  |
| `/vanish <player>` | Vanishes selected target | vanish.use.other | `/v`  |

---

## For developers
You can use `PlayerVanishedEvent` and `PlayerUnvanishedEvent` for event listening.

---

## License
[LICENSE](./LICENSE)

---