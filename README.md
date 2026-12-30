# I See What You Did There! (UNOFFICIAL)

Set fire to the ground under a mob or pour lava in its path and it can identify you as the attacker. How it responds depends on its normal AI.

## When two players use the same trap

If one player removes a fire or lava source and another places it again on the same block, the most recent matching placement takes priority. This fixes an attribution problem in the original lookup order. The port also respects the vanilla no-knockback damage tag.

## Setup

Minecraft 1.21.1, NeoForge 21.1.268 and Java 21. Install on the server or in your single-player instance. Cloth Config is optional for the client settings screen. Edit `config/iswydt.json` with the game stopped to adjust how long the mod remembers fire, fluids, pushes, anvils and creeper ignition. Fire and fluid placements are remembered for about ten seconds by default.

## Alpha testing

On a dedicated development server, two test players placed fire and then lava in separate trials. In both trials a Ravager took damage and the server identified the second player as its attacker. Client settings, single-player and other damage types have not been verified.

## Build

Use Java 21 and Gradle 8.14.3. Run `gradle build` and take the JAR from `build/libs`.

## Credits

An independent MIT-licensed port of [Khajiitos' original mod](https://www.curseforge.com/minecraft/mc-mods/i-see-what-you-did-there), based on [the 1.20.6 source](https://github.com/Khajiitos/ISWYDT/tree/43b534b125d5c08734a3f46b4a9b9195031207d0). [Port source and issues](https://github.com/JustHari01/ISWYDT-NeoForge-1.21.1-Port). The original MIT notice is included in the JAR.

AI tools assisted with porting, testing, icon preparation and documentation.
