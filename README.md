# Color Me Outlines (UNOFFICIAL)

Change the color, opacity and thickness of the outline around the block you are looking at. Choose a brighter color to make the target easier to see against dark blocks.

Install on the client with Minecraft 1.21.1, Java 21, Fabric Loader 0.16.14+ and Fabric API. For an in-game settings screen, install both Cloth Config and Mod Menu. Without them, edit config/colormeoutlines.json while the game is closed. Set red, green, blue and alpha from 0 to 255 and width from 1 to 20.

The headless client check verified 6,144 vertex colors and 20 width settings. On-screen appearance, the optional settings menu and shader compatibility remain untested.

Unofficial MIT port of [Color Me Outlines by LordDeatHunter](https://www.curseforge.com/minecraft/mc-mods/color-me-outlines). Based on the public [1.19 source](https://github.com/LordDeatHunter/ColorMeOutlines/tree/591321c33da49be6cb3f1d8cb57d395bd87212bd). The original project also released a 1.20.1 build. [Fabric 1.21.1 source](https://github.com/JustHari01/Color-Me-Outlines-1.21.1-Fabric-Port).

Build with JDK 21 and Gradle 8.14.3. Run `gradle -b check.gradle clean runClient` for the headless probe, then `gradle clean build` for release. The probe uses a vertex consumer without a graphical window.

AI tools assisted with porting, testing, icon preparation and documentation.
