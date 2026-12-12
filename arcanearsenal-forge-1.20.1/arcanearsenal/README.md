# Arcane Arsenal (Minecraft 1.20.1, Forge 47.x)

Six new weapons. Find them in the "Arcane Arsenal" creative tab, or craft them.

| Weapon | On hit | Right-click | Cooldown |
|---|---|---|---|
| Stormcaller | launches wet targets | lightning where you look | 8s |
| Frostfang | slows and freezes | frost nova | 10s |
| Inferno Cleaver | sets targets on fire | ring of fire | 8s |
| Soul Reaper | heals you | drain nearby souls | 15s |
| Earthshaker | heavy knockback | shockwave (stand on the ground) | 10s |
| Riftblade | Fast and light | blink forward | 3s |

## Recipes (3x3 crafting table, rows top to bottom, _ = empty)

- **Stormcaller**: `_L_ / CWC / _C_` (L = lightning rod, C = copper block, W = diamond sword)
- **Frostfang**: `_B_ / BWB / _B_` (B = blue ice, W = diamond sword)
- **Inferno Cleaver**: `_R_ / MWM / _R_` (R = blaze rod, M = magma block, W = diamond axe)
- **Soul Reaper**: `_K_ / SWS / _S_` (K = wither skeleton skull, S = soul sand, W = netherite sword)
- **Earthshaker**: `OOO / OWO / _I_` (O = obsidian, I = iron block, W = diamond sword)
- **Riftblade**: `_E_ / PWP / _P_` (E = ender eye, P = ender pearl, W = diamond sword)

## Build the mod

1. Install JDK 17 (for example from https://adoptium.net).
2. Unzip this folder and open a terminal inside it.
3. Windows: `gradlew.bat build`  |  macOS/Linux: `./gradlew build`
4. The first build downloads Minecraft and Forge, so it can take several minutes.
5. Copy `build/libs/arcanearsenal-1.0.0.jar` into your `.minecraft/mods` folder.
6. Start Minecraft with the Forge 1.20.1 profile.

To test without installing: `gradlew.bat runClient` (or `./gradlew runClient`).

No Java setup? Upload the folder's contents (including `.github`) to a GitHub
repository. The Actions tab builds the jar and offers it as a download.

## Change the balance

Damage and attack speed are in `ModItems.java`. Cooldowns are the `COOLDOWN`
line at the top of each weapon's file.
