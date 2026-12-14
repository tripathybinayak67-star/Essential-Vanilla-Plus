# Essential Vanilla+

Stop juggling a dozen tiny utility mods and three separate config libraries every time a new Minecraft drop lands. **Essential Vanilla+** packs the five client utilities most survival players install first into a single, lightweight Fabric JAR — with **zero dependencies**.

No Fabric API required (and 100% compatible with any Fabric API version). No Cloth Config. No YACL. No Architectury. Just drop the JAR into your `mods` folder and play.

---

## Features

### Fullbright Toggle
Press **G** to toggle instant full visibility in caves, deep dark biomes, the Nether, the End, and underwater. Overrides the client lightmap cleanly without overwriting your `options.txt` gamma setting or triggering night-vision potion flicker.

### Smooth Zoom
Hold **C** to zoom in on distant terrain or builds.
- Scroll the mouse wheel while zooming to adjust magnification from **1.5x to 16x** without scrolling your hotbar.
- Automatically scales mouse sensitivity while zoomed so aiming stays steady.
- Optional smooth easing or instant snap in settings.

### Shulker Box Preview
Hover over any shulker box in your inventory, hotbar, or container to see its full 9x3 inventory grid right inside the tooltip.
- Color-matched border for all 16 dyed shulker box variants.
- Displays full stack counts, durability bars, and enchantments.
- Optional setting to show or hide tooltips for empty shulker boxes.

### Saturation & Hunger Overlay
Know your real hunger economy at a glance:
- **Saturation pips**: Golden outlines over your hunger drumsticks showing exact remaining saturation.
- **Held food preview**: Holding an edible item in either hand pulses the hunger and saturation it will restore.
- **Exhaustion bar**: A subtle progress strip directly beneath the hunger bar showing how close you are to losing the next saturation/food point.

### FreeCam
Press **F6** to detach your camera and fly freely to inspect redstone, plan builds, or scout caves while your character stays safely parked in place.
- Move with **WASD**, **Space** (up), **Shift** (down), and **Sprint** (2x speed).
- Scroll the mouse wheel to fine-tune flight speed on the fly.
- Blocks accidental block breaking, placing, or attacking while active.
- Automatically exits if you take damage (configurable), change dimensions, or disconnect.

---

## Default Keybinds

All keybinds can be changed in vanilla **Options > Controls > Key Binds** under the **Essential Vanilla+** category.

| Action | Default Key | Behavior |
| :--- | :--- | :--- |
| Toggle Fullbright | `G` | Toggle on/off |
| Zoom | `C` | Hold (scroll to adjust level) |
| Toggle FreeCam | `F6` | Toggle on/off (scroll to adjust speed) |
| Open Settings | `F7` | Opens built-in config screen |

---

## Configuration

Press **F7** in-game to open the built-in settings menu (built with vanilla Minecraft widgets — no extra config library needed). All settings are stored in `.minecraft/config/essentialvanillaplus.json`:

- Toggle each module individually (Fullbright, Zoom, Shulker Preview, Saturation Overlay, Held Food Preview, Exhaustion Bar)
- Smooth Zoom on/off and default zoom multiplier (`1.5x` – `12.0x`)
- Show or hide tooltips for empty shulker boxes
- Base FreeCam flight speed and auto-exit on damage

---

## Compatibility & Installation

- **Environment**: Client-side only (safe to join vanilla, Paper, Purpur, or Fabric servers).
- **Minecraft Versions**: `26.1` up to `26.4` (built directly on Minecraft `26.4` unobfuscated classes).
- **Mod Loader**: Any Fabric Loader version supporting Minecraft 26.x.
- **Fabric API**: Not required, and works alongside any version of Fabric API.
- **Java**: Java 25 or newer.

### Install
1. Install [Fabric Loader](https://fabricmc.net/use/installer/) for your Minecraft version.
2. Download `essentialvanillaplus-1.0.0.jar`.
3. Place the JAR in your `.minecraft/mods` folder and launch the game.

---

## FAQ

**Does this work on multiplayer servers?**
Yes. Everything runs strictly on the client. Check your server's rules before using FreeCam on competitive or PvP servers.

**Do I need Fabric API, Cloth Config, or YACL?**
No. Essential Vanilla+ has zero required dependencies beyond Fabric Loader itself, and will not conflict if you already have Fabric API or other mods installed.

**Where is the config file saved?**
`.minecraft/config/essentialvanillaplus.json` — or just press `F7` in-game to edit everything from the menu.

---

## Building from Source

```bash
git clone <your-repo-url>
cd essentialvanillaplus
./gradlew build
```

Output JAR: `build/libs/essentialvanillaplus-1.0.0.jar`

## License

Licensed under the **MIT License**. Free to include in any modpack.
