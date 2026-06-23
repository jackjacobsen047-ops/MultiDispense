# Multi Dispense (Fabric, Minecraft 1.21.x)

Makes **dispensers and droppers eject up to 12 items per redstone pulse**
instead of 1. Works for both blocks (a dropper extends the dispenser, so a
single patch covers both). If a container has fewer than 12 items it just
ejects what's left and stops.

To change the number, edit `ITEMS_PER_PULSE` in
`src/main/java/com/example/multidispense/MultiDispenseMod.java` and rebuild.

---

## What you have
Complete mod **source**. You build it into a `.jar` yourself — it could not be
compiled where it was generated (no internet there to download the build
tools). This is normal and only takes a few minutes.

## Requirements
- **JDK 21** (required by Minecraft 1.21.x). Check with `java -version`.
- **Gradle 8.14+** (the 1.21.8 toolchain needs it; the bundled wrapper config
  already points at 8.14).
- An internet connection on your machine for the first build (Gradle downloads
  Minecraft, mappings, and the loader once, then caches them).

## Step 1 — Verify the versions (important)
Open `gradle.properties` and make sure `minecraft_version`, `yarn_mappings`,
and `loader_version` match **your exact 1.21.x version**. Get the correct
values from **https://fabricmc.net/develop** — pick your version and copy the
Yarn + Loader strings it lists. The project is **preconfigured for 1.21.8**; if
you're on a different 1.21 minor version, update them or the build will fail.

## Step 2 — Get the Gradle wrapper
This project ships without the `gradle/wrapper/gradle-wrapper.jar` binary.
Pick whichever is easiest:

- **If you have Gradle installed:** run `gradle wrapper` in this folder. Done.
- **If you don't:** grab a Fabric example template (which includes the wrapper)
  from https://github.com/FabricMC/fabric-example-mod, copy its `gradlew`,
  `gradlew.bat`, and the whole `gradle/` folder into this project. (You can
  ignore the rest of the template.)

## Step 3 — Build
From this folder:

```
./gradlew build         # macOS / Linux
gradlew.bat build       # Windows
```

The finished mod will be at:

```
build/libs/multidispense-1.0.0.jar
```

(Ignore any file ending in `-sources.jar`.)

## Step 4 — Install
Put `multidispense-1.0.0.jar` in your `mods/` folder, alongside **Fabric
Loader**. For multiplayer the mod only needs to be on the **server** (the
dispensing happens server-side); in singleplayer just add it to your client.

---

## If the build complains about the mixin
Yarn method names occasionally shift between 1.21 minor versions. If you see an
error about `scheduledTick` or `dispense` not being found, the two names to
check are in:
- `DispenserBlockMixin.java`  → method `"scheduledTick"`
- `DispenserBlockInvoker.java` → `@Invoker("dispense")`

You can look up the current names for your version with a Yarn mapping viewer
(e.g. the "linkie" Discord bot or https://linkie.shedaniel.dev/mappings).
Everything else in the code stays the same.
