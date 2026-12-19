# FastMine (Fabric 1.20.1)

Mines stone (or all blocks) faster. Toggle with a key.

- **R** – FastMine on/off
- **V** – switch between "Stone only" and "All blocks"
- Change the speed in `FastMine.java` (`MULTIPLIER = 5.0f`).
- Keys can be changed in Minecraft: Options > Controls > FastMine.

## Build
Requires JDK 17+ and internet access.

Easiest: open this folder in IntelliJ IDEA (Community is fine), let it import the Gradle project,
then run the Gradle task `build`. Or, if you have Gradle 8.5+ installed: `gradle build`.

The mod jar will be in `build/libs/fastmine-1.0.0.jar` (not the `-sources` one).
Put it in your `mods` folder together with Fabric Loader 0.14.21+ and Fabric API for 1.20.1.

## Note
Works in singleplayer. On a multiplayer server the mod must be installed on the server too.
