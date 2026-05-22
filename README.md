# InstantSleep

Right-click a bed to instantly skip to morning — no waiting, no percentage bar.

## What it does

In vanilla Minecraft, sleeping requires all (or a percentage of) players to sleep before the night skips. InstantSleep bypasses that: the moment you right-click a bed at night, time jumps straight to morning and all sleeping players are woken up.

- Works in singleplayer and multiplayer
- Only activates at night (time ≥ 12542) — daytime right-clicks behave normally
- No configuration needed

## Compatibility

| Minecraft | Fabric | NeoForge | Forge |
|-----------|--------|----------|-------|
| 26.1.x    | ✅ | ✅ | ✅ |
| 1.21.4    | ✅ | ✅ | ✅ |
| 1.21.1    | ✅ | ✅ | ✅ |
| 1.20.1    | ✅ | —  | ✅ |
| 1.19.4    | ✅ | —  | ✅ |

## Building

Each version is a self-contained Gradle project. Example:

```bash
cd fabric          && ./gradlew build   # 26.1.x
cd fabric-1.21.4   && ./gradlew build
cd fabric-1.21.1   && ./gradlew build
cd fabric-1.20.1   && ./gradlew build
cd fabric-1.19.4   && ./gradlew build

cd neoforge        && ./gradlew build   # 26.1.x
cd neoforge-1.21.4 && ./gradlew build
cd neoforge-1.21.1 && ./gradlew build

cd forge           && ./gradlew build   # 26.1.x
cd forge-1.21.4    && ./gradlew build
cd forge-1.21.1    && ./gradlew build
cd forge-1.20.1    && ./gradlew build
cd forge-1.19.4    && ./gradlew build
```

Built JARs are placed in `<loader>/build/libs/`.

## License

MIT — see [LICENSE](LICENSE)
