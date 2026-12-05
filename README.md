# Toggle Sprint — Minecraft 1.8.9

Forge client mod for Minecraft 1.8.9 (Forge `11.15.1.2318`). Default toggle key: **R**; it can be rebound under **Options → Controls**.

## Changes in 1.1.0
- Ignore toggle-key presses while a GUI/chat screen is open.
- Release the synthetic sprint-key state when a GUI opens or the player/world is unavailable.
- Reset toggle state after leaving a world to avoid carrying it into the next session.
- Preserve a physically held sprint key when releasing the mod's synthetic key state.
- Add a reproducible ForgeGradle build definition.

## Build requirements
- JDK 8 (ForgeGradle 2.1 is from the legacy toolchain era).
- Gradle 2.14.1.
- Internet access to resolve ForgeGradle and Minecraft/Forge dependencies.

Run from this directory:

```bash
gradle setupDecompWorkspace
gradle build
```

The reobfuscated mod JAR is produced in `build/libs/`.

> This source archive does not include a Gradle Wrapper JAR. Use an installed Gradle 2.14.1 or generate a wrapper in a compatible JDK 8 environment.
