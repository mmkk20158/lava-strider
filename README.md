# Lava Strider

Fabric mod for Minecraft Java **26.2**. Adds a **Lava Strider** boot enchantment that makes you move faster in lava, the same way Depth Strider works in water.

**Requires the mod on both client and server.**

## Requirements

- Minecraft **26.2**
- Fabric Loader **0.19.3+**
- [Fabric API](https://modrinth.com/mod/fabric-api)

## Install

1. Install Fabric for Minecraft 26.2.
2. Put **Fabric API** and **`lava_strider-1.0.0.jar`** in your `mods` folder (client and server).
3. Launch the game.

## Enchantment levels

| Level | Effect |
|-------|--------|
| **I** | Slightly less sticky lava movement (~⅓ of full strength) |
| **II** | Noticeably faster in lava (~⅔ of full strength) |
| **III** | Near land-like movement in lava (full strength) |

Applies to **boots** only. Can appear on the enchanting table. Does **not** reduce lava fire or damage — only movement.

## Quick test

```
/enchant @s lava_strider:lava_strider 3
```

## Build from source

```bash
./gradlew build
```

The jar is written to `build/libs/lava_strider-1.0.0.jar`.

## License

MIT
