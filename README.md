# Simple Minecraft Mods

Three small [Fabric](https://fabricmc.net/) mods for **Minecraft 1.21.1**. Each folder is its own mod.

| Mod | What it does |
|-----|--------------|
| [`sneak-grow`](sneak-grow) | Crouch near crops, saplings, or melon/pumpkin stems and they grow faster (green sparkles show it working). |
| [`starter-kit`](starter-kit) | The first time a player joins a world they get stone tools, bread, torches, logs and a bed. |
| [`heal-command`](heal-command) | Adds `/heal`: full health, full hunger, and puts out fire. |

## Build

You need **Java 21** and **Gradle 8.8+** (or open a mod folder in IntelliJ IDEA, which handles Gradle for you).

```sh
cd sneak-grow
gradle build
```

The mod jar ends up in `build/libs/`. Do the same in the other two folders.

## Install

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 1.21.1.
2. Put [Fabric API](https://modrinth.com/mod/fabric-api) in your `mods` folder.
3. Put the mod jar(s) from `build/libs/` in your `mods` folder.
4. Launch Minecraft with the Fabric profile.

## Try it in development

Run `gradle runClient` inside a mod folder to start Minecraft with just that mod loaded.

## License

MIT
