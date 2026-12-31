# Neopian Omelettes

A Minecraft mod that adds 17 powerful omelettes, each eaten in three bites, and four more made with other mods' food. By IGoByJake.
Modrinth: https://modrinth.com/mod/neopian-omelettes

## Layout

Each loader is its own separate Gradle project — open each folder on its own in IntelliJ.

| Folder      | Loader   |
|-------------|----------|
| `neoforge/` | NeoForge |
| `fabric/`   | Fabric   |

## Branches = Minecraft versions

| Branch | Minecraft (Fabric jar) | NeoForge / Forge | Fabric API | Java |
|---|---|---|---|---|
| `mc/1.19.2` | 1.19-1.19.2 | Forge 43.5.2 | 0.77.0 | 17 |
| `mc/1.19.4` | 1.19.4 | Forge 45.4.5 | 0.87.2 | 17 |
| `mc/1.20.1` | 1.20-1.20.1 | Forge 47.4.29 | 0.92.12 | 17 |
| `mc/1.20.4` | 1.20.3-1.20.4 | NeoForge 20.4.253 | 0.97.3 | 17 |
| `mc/1.20.6` | 1.20.5-1.20.6 | NeoForge 20.6.144 | 0.100.8 | 21 |
| `mc/1.21.1` | 1.21-1.21.1 | NeoForge 21.1.268 | 0.116.18 | 21 |
| `mc/1.21.3` | 1.21.2-1.21.3 | NeoForge 21.3.100 | 0.114.1 | 21 |
| `mc/1.21.4` | 1.21.4 | NeoForge 21.4.161 | 0.119.4 | 21 |
| `mc/1.21.5` | 1.21.5 | NeoForge 21.5.101 | 0.128.2 | 21 |
| `mc/1.21.8` | 1.21.6-1.21.8 | NeoForge 21.8.57 | 0.136.1 | 21 |
| `mc/1.21.10` | 1.21.9-1.21.10 | NeoForge 21.10.64 | 0.138.4 | 21 |
| `mc/1.21.11` | 1.21.11 | NeoForge 21.11.48 | 0.141.6 | 21 |
| `mc/26.1` | 26.1.2 | NeoForge 26.1.2.125 | 0.155.3 | 25 |
| `mc/26.2` | 26.2 | NeoForge 26.2.0.66 | 0.161.0 | 25 |
| `mc/26.3` | 26.3 | NeoForge 26.3.0.100 | 0.165.2 | 25 |

1.19.2-1.20.1 use Forge (NeoForge started at 1.20.2); every other version uses NeoForge. The NeoForge/Forge jar
runs on its own Minecraft version (1.19.2's Forge jar also on 1.19-1.19.1, 1.20.1's on 1.20); the Fabric jar covers the range shown.
Jar names say the loader and Minecraft versions, e.g. `neopianomelettes-fabric-mc1.20-1.20.1-1.4.1.jar`.

Build settings (Gradle, Loom, ModDevGradle, loader versions) are the same as Rose Gold Equipment's branch for that
version, which builds and passes its tests on GitHub Actions. Every branch builds and runs the eating GameTest on GitHub.

To work on a version: `git switch mc/<version>` (IntelliJ: bottom-right branch menu).

## How the omelettes work
`ModItems.omelette("bacon", ...)` registers three items: `bacon_omelette` →
`bacon_omelette_2` (Nibbled) → `bacon_omelette_3` (Partial). Eating one leaves the next; the last bite is used up.
From 1.21 that's `usingConvertsTo`; before 1.21 the `LeftoverFoodItem` class does it.
Food values/effects: `item/ModFoodProperties.java`, the same file on both loaders of a branch.

To add a new omelette: one `omelette(...)` line in `ModItems` (both loaders), its food in `ModFoodProperties` (both),
3 textures, 3 lang lines and a recipe - on every branch.

**Made with other mods' food** (`item/OtherMods.java`): cheese (any mod with a common cheese tag), moon cheese (Ad Astra),
amethyst crab and blessed amethyst crab (L_Ender's Cataclysm). They are only registered when that food is installed, so their
fields in `ModItems` can be null. Their recipes have load conditions. A cheese tag added by a datapack alone isn't seen.

## Building the jars

Each Minecraft version is its own branch (`mc/<version>`). To build every version at once, use
`update-and-build-all.ps1`, which is kept outside this repo, next to one folder per version
(the same setup as Rose Gold Equipment). It downloads each branch into its folder, builds NeoForge and Fabric,
and puts the jars in `jars\`.

To build one version by hand: `cd neoforge` (or `fabric`), then `gradlew build`; the jar is in `build/libs/`.
JDK 25 builds every version (NeoForge 1.21.11 uses Java 21, which Gradle downloads by itself).

## Testing
Every push is built and tested automatically: GitHub → **Actions** tab. See `docs/TESTING.md`.

## Docs
- `docs/TESTING.md` — what the automated tests check, and the 2-minute visual check
- `docs/CHANGES-1.4.1.md` — creative tab position
- `docs/CHANGES-1.4.0.md` — the cheese and amethyst crab omelettes
- `docs/CHANGES-1.3.0.md` — what changed from 1.2.5 (Fabric) / 1.2.1 (NeoForge)
- `docs/ports/` — one checklist per loader per version, with what changed
- `docs/port-checklist.md` — blank template for the next Minecraft version
