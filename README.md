# InstantSleep

Right-click a bed to instantly skip to morning — no waiting, no percentage bar.

![icon](fabric/src/main/resources/assets/instantsleep/icon.png)

## What it does

In vanilla Minecraft, sleeping requires all (or a percentage of) players to sleep before the night skips. InstantSleep bypasses that: the moment you right-click a bed at night, time jumps straight to morning and all sleeping players are woken up.

- Works in singleplayer and multiplayer
- Only activates at night (time ≥ 12542) — daytime right-clicks behave normally
- No configuration needed

## Compatibility

| Loader   | Minecraft | Version |
|----------|-----------|---------|
| Fabric   | 26.1.2    | 1.0.0   |
| NeoForge | 26.1.2    | 1.0.0   |
| Forge    | 26.1.2    | 1.0.0   |

**Fabric:** requires [Fabric Loader](https://fabricmc.net/) ≥ 0.18.5 and [Fabric API](https://modrinth.com/mod/fabric-api) ≥ 0.145.4

## Building

Each loader is a self-contained Gradle project:

```bash
cd fabric   && ./gradlew build
cd neoforge && ./gradlew build
cd forge    && ./gradlew build
```

Built JARs are placed in `<loader>/build/libs/`.

## License

MIT — see [LICENSE](LICENSE)
