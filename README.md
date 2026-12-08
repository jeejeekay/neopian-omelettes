# Neopian Omelettes

A Minecraft mod that adds 17 powerful omelettes, each eaten in three bites. By IGoByJake.
Modrinth: https://modrinth.com/mod/neopian-omelettes

## Layout

Each loader is its own separate Gradle project — open each folder on its own in IntelliJ.

| Folder      | Loader   |
|-------------|----------|
| `neoforge/` | NeoForge |
| `fabric/`   | Fabric   |

## Branches = Minecraft versions

| Branch       | Minecraft | NeoForge   | Fabric API | Java | Status |
|--------------|-----------|------------|------------|------|--------|
| `mc/1.21.11` | 1.21.11   | 21.11.48   | 0.141.6    | 21   | builds + tests pass on GitHub (2026-11-09) |
| `mc/26.1`    | 26.1.2    | 26.1.2.125 | 0.155.3    | 25   | builds + tests pass on GitHub (2026-11-09) |
| `mc/26.2`    | 26.2      | 26.2.0.66  | 0.161.0    | 25   | builds + tests pass on GitHub (2026-11-09) |
| `mc/26.3`    | 26.3      | 26.3.0.100 | 0.165.2    | 25   | builds + tests pass on GitHub (2026-11-09) |

Build settings (Gradle, Loom, ModDevGradle, versions) are copied from Rose Gold Equipment's branches,
which build and pass their tests on GitHub Actions. Each branch was made from the one above it.

To work on a version: `git switch mc/<version>` (IntelliJ: bottom-right branch menu).

## How the omelettes work
`ModItems.omelette("bacon", food, effect)` registers three items: `bacon_omelette` →
`bacon_omelette_2` (Nibbled) → `bacon_omelette_3` (Partial). Eating one leaves the next
(`usingConvertsTo`); the last bite is used up. Food values/effects: `item/ModFoodProperties.java`,
which is the same file on both loaders.

To add a new omelette: one `omelette(...)` line in `ModItems` (both loaders), food + effect in
`ModFoodProperties` (both), 3 textures, 3 lang lines, a recipe, then run datagen.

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
- `docs/CHANGES-1.3.0.md` — what changed from 1.2.5 (Fabric) / 1.2.1 (NeoForge)
- `docs/ports/` — one checklist per loader per version, with what changed
- `docs/port-checklist.md` — blank template for the next Minecraft version
