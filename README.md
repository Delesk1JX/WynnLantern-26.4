License: Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International (CC BY-NC-SA 4.0)

# WynnLantern [Unofficial Port]

Unofficial port of [WynnLantern](https://modrinth.com/mod/wynnlantern) by [Amicia-Dev](https://github.com/Amicia-Dev) for Minecraft **26.4** and **26.4.1** on Fabric.

This project is not affiliated with or endorsed by Amicia-Dev. Please do not report issues with this port to the original author.

## Changes in this port

- Updated for Minecraft 26.4 and 26.4.1 using official Mojang mappings.
- Added a standard Gradle and Fabric Loom build.
- Removed unused datagen, mixin, and ModMenu entrypoint configuration.
- Updated metadata and documentation for this unofficial port.
- Added Russian localization for keybind names.
- Gameplay logic is unchanged from WynnLantern 1.6.

## Requirements

- Minecraft 26.4 or 26.4.1
- Fabric Loader 0.20.1 or newer
- Fabric API 0.170.1+26.4.1 or compatible
- Java 25

For dynamic lighting, use [LambDynamicLights](https://modrinth.com/mod/lambdynamiclights), or Sodium + Iris with a shader pack that supports dynamic lighting (for example, Rethinking Voxels or Sildurs Vibrant Shaders Extreme VL).

## Build

The build requires JDK 25 (`JAVA_HOME` must point to a JDK 25 installation):

```bash
./gradlew clean build
```

The mod jar is written to `build/libs/wynnlantern-1.6.0+26.4.jar`. The same jar supports Minecraft 26.4 and 26.4.1.

## License and attribution

This port, like the original WynnLantern, is licensed under the [Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International License](LICENSE).

- Original author: Amicia-Dev
- Original project: https://modrinth.com/mod/wynnlantern
- Unofficial port maintained by: Delesk1JX
- Changes are listed in [NOTICE](NOTICE).

The source directories `src_1.4_1.21-1.21.8`, `src_1.5_1.21-1.21.1`, `src_1.5_1.21.2-1.21.8`, and `src_1.6_1.21.11` are retained from the upstream repository as historical source snapshots. The active 26.4 port lives in `src/main`.
