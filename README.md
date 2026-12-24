# Iron Tide: War Against Huskweft — Compatibility Mod

**Clean project:** Minecraft 1.20.1 · Forge 47.4.32 · Java 17 · ForgeGradle 6 · Gradle 8.8  
**Mod ID:** `warcompat`

This is a fresh project intended to be uploaded as a new GitHub repository. It includes the source files together, with the event subscriber and main mod class using the same constant name: `WarCompat.MOD_ID`.

## Implemented in this version

- Separate compatibility mod; it does not edit either original mod JAR.
- Reads registered entity namespaces to classify `huskweft` and `irontide` factions.
- Ordinary `Mob` entities search a bounded 40-block area every 20 ticks for the nearest rival they can attack.
- When an ordinary mob is hurt by a living rival, it immediately targets that attacker.
- Includes `pack.mcmeta` and Forge metadata.
- GitHub Actions builds the JAR automatically on push or manual workflow run.

## Not implemented yet

This is a working first combat-integration milestone, **not the complete feature list**. It does not yet contain the flare pistol, cartridges, machine deployment from ground/sky, parachutes, deployment grace periods, or the HUD. Special entities that use their own combat AI (including the Abyssal Leviathan) need dedicated integration and are not guaranteed to obey the generic `Mob#setTarget` behavior here.

## Create the new GitHub repository

1. Create a new empty repository, for example `IronTide-Huskweft-Compat-v0.2.0`.
2. Extract this ZIP on your computer.
3. Upload **the contents inside** the extracted folder to the root of the new repository. Include the hidden `.github` folder.
4. Commit to the `main` branch.
5. Open **Actions** and wait for **Build Minecraft Mod** to finish.
6. If it succeeds, open the run and download the artifact named `IronTide-Huskweft-Compat-0.2.0`.

## Install for testing

Put the JAR from `build/libs/` (or the downloaded artifact) in the Minecraft instance's `mods` folder, alongside the original Huskweft and Iron Tide JARs. Do not put it in `resourcepacks`.

Use a copied test instance/world first. A successful Gradle build confirms compilation and packaging; it does not by itself prove that every mod entity's custom AI behaves correctly in-game.
