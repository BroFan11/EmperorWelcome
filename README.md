# ᴇᴍᴘᴇʀᴏʀᴡᴇʟᴄᴏᴍᴇ

A lightweight Paper plugin that lets **each player** customize their own join message with a personal prefix and suffix around their name. Supports **MiniMessage**, **hex colors**, **legacy color codes**, and all [Birdflop](https://www.birdflop.com/) gradient formats.

---

## Features

- **Per-player prefix & suffix** — Each player sets their own welcome message, stored individually
- **Automatic spacing** — A space is automatically added after the prefix and before the suffix, so `prefix` + `name` never looks like `prefixname`
- **Full color support** — Works with every color format:
  - MiniMessage tags: `<red>`, `<gradient:#FF0000:#00FF00>`, etc.
  - Hex: `&#RRGGBB`
  - Birdflop / Section hex: `§x§R§R§G§G§B§B`
  - Ampersand hex: `&x&R&R&G&G&B&B`
  - Legacy codes: `&a`, `&l`, `&o`, `&4`, etc.
- **Live preview** — See exactly what your join message looks like before anyone joins
- **Reset command** — Clear your prefix and suffix in one command
- **Config reload** — Admins can hot-reload config and player data without restarting
- **Update checker** — Automatically checks for new versions on startup (toggle in config)

---

## Commands

| Command | Description | Permission |
|---|---|---|
| `/welcome` | Show help / command list | None |
| `/welcome setprefix <text>` | Set your join message prefix (space added after automatically) | `emperorwelcome.use` |
| `/welcome setsuffix <text>` | Set your join message suffix (space added before automatically) | `emperorwelcome.use` |
| `/welcome preview` | Preview your current welcome message | `emperorwelcome.use` |
| `/welcome reset` | Reset your prefix and suffix | `emperorwelcome.use` |
| `/welcome reload` | Reload config and player data | `emperorwelcome.admin` |

**Alias:** `/emperorwelcome` works the same as `/welcome`

---

## Permissions

| Permission | Description | Default |
|---|---|---|
| `emperorwelcome.use` | Allows setprefix, setsuffix, preview, and reset | OP |
| `emperorwelcome.admin` | Allows config reload | OP |

---

## Configuration

**config.yml** — Plugin settings:
```yaml
# EmperorWelcome Configuration

# Enable or disable the update checker on startup
update-checker: true

# Your SpigotMC resource ID (set this after uploading to SpigotMC)
# Leave as 0 to disable the update checker
spigot-resource-id: 0
```

**playerdata.yml** — Automatically managed per-player data (do not edit manually):
```yaml
players:
  <uuid>:
    prefix: "&#EA1854&lWelcome "
    suffix: "&ato the server!"
```

---

## How It Works

Each player can set their own prefix and suffix. When that player joins, the plugin constructs the join message as:

```
[their prefix] [player name] [their suffix]
```

- A space is **automatically added after the prefix** before the player name
- A space is **automatically added after the player name** before the suffix
- If a player has no prefix and no suffix set, the default vanilla join message is used

---

## Examples

**Set a gradient prefix:**
```
/welcome setprefix &#EA1854&la&#D14967&ls&#B87A7A&ld
```
Result on join: `ᴀˡsᵈ PlayerName` (with colors, space between prefix and name)

**Set a suffix:**
```
/welcome setsuffix &ajoined the server!
```
Result on join: `PlayerName joined the server!` (space between name and suffix)

**Preview the result:**
```
/welcome preview
```

**Reset everything:**
```
/welcome reset
```

---

## Requirements

- **Paper 1.21+** (or any Paper fork)
- **Java 21+**

---

## Installation

1. Download the `.jar` file
2. Place it in your server's `plugins/` folder
3. Restart or reload the server
4. Use `/welcome` to get started

---

## Building from Source

```bash
./gradlew build
```

The output jar will be in `build/libs/`.

---

## Author

**BroFan11**

