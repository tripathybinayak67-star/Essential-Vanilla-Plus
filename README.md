# Essential Vanilla+

A single, zero-dependency client-side Fabric mod for Minecraft 26.1 through 26.4 that bundles five everyday survival utilities into one lightweight JAR.

## Included Utilities

- **Fullbright** (`G`): Toggle full cave, Nether, and underwater visibility without modifying `options.txt` or causing night-vision flicker.
- **Zoom** (`C`): Hold to zoom smoothly with mouse-wheel zoom level adjustment (1.5x to 16x) and automatic mouse sensitivity scaling.
- **Shulker Preview**: Hover over any shulker box in your inventory or a chest to view its 27-slot grid with dye-tinted borders and item counts.
- **Saturation & Hunger Overlay**: Displays golden saturation outlines over your hunger bar, pulsing hunger/saturation restore previews while holding food, and a subtle exhaustion meter.
- **FreeCam** (`F6`): Detach your camera to fly around builds and caves while your player stands safely in place. Supports scroll-wheel speed adjustment, blocks accidental clicks/attacks, and automatically exits on damage or world change.
- **Built-in Settings Screen** (`F7`): Configure every module in-game using vanilla widgets — no Cloth Config, YACL, or Architectury needed.

## Requirements

- **Minecraft**: 26.1 – 26.4
- **Mod Loader**: Fabric Loader (any version supporting 26.x)
- **Fabric API**: Not required (fully compatible if installed)
- **Java**: 25+

## Building from Source

```bash
./gradlew build
```

The compiled mod JAR will be placed in `build/libs/essentialvanillaplus-1.0.0.jar`.

## License

MIT License. See `LICENSE` for details.
