# Spellblades & Such Tweaks

An addon that fixes bugs and performance problems in [Spellblades and Such](https://modrinth.com/mod/spellblades-and-such) 2.3.0 and 2.4.0 for Fabric 1.20.1. It does not change damage, healing, cooldowns or recipes.

This mod is not the **Spellblades Spell Tweaks** datapack, which rebalances four spells. They are separate projects.

## What it changes

Performance:

| Where                                         | Before                                                         | Now                                                          |
|-----------------------------------------------|----------------------------------------------------------------|--------------------------------------------------------------|
| Magus afterimages                             | Drawn once for every entity on screen                          | Drawn once per frame                                         |
| Spell icons, also in Invocations if installed | Each icon reads the equipped items up to three times per frame | Only the icon that can change does                           |
| Orbs, rifles, Magus armor and Magister armor  | A new item renderer on every draw                              | One renderer per item                                        |
| Hexed                                         | A new Magister every tick                                      | A new Magister only when the player has no scout             |
| Search for a Hexblade block                   | Reads up to 4,276,737 blocks and loads missing chunks          | Reads only the loaded chunk sections that can hold the block |
| Magister limit                                | Every Magister counts the others every tick                    | Every Magister counts the others once per second             |
| Magus slash                                   | 400 tasks, and 600 packets for each player                     | 5 tasks, and 5 bundles for each player                       |

Measured with Spark in Prominence II, in singleplayer: with about 100 mobs around the Magus, the afterimages went from 36% of the render thread to less than 1%. With an orb in hand and Invocations installed, choosing the spell icons went from 22% to 0.1%. Bundling the slash made no difference there.

Bug fixes:

- The game no longer crashes when the Magus loses its target in the middle of an attack.
- Hitting with an item that has no spells while under Spellstrike no longer throws an error that cuts the hit short.
- Deathchill no longer freezes a burning player, which played the extinguish sound every tick.
- Defiance no longer takes extra health on hits below 1 damage.
- A Hexblade scout follows the player it came for, instead of any Hexed player nearby.
- Hexblade scouts no longer spawn buried in rock.

## Config

The config file is `config/spellblades_tweaks.json5`. The server's value is synced to every client.

| Key                            | Default | Meaning                                                                                                                        |
|--------------------------------|---------|--------------------------------------------------------------------------------------------------------------------------------|
| `spellDamageAttractsHexblades` | `false` | `true`: damage from Spell Power spells counts toward Hexblade invasions. Spellblades and Such only counts vanilla magic damage |

## Requirements

- Minecraft 1.20.1 with Fabric Loader and [Fabric API](https://modrinth.com/mod/fabric-api)
- [Spellblades and Such](https://modrinth.com/mod/spellblades-and-such) 2.3.0 or 2.4.0. Other versions are not supported: the fixes hook into its code
- [S-Lib](https://modrinth.com/mod/s-lib) 4.2.0 or newer
- **Optional:** [YACL](https://modrinth.com/mod/yacl) and [Mod Menu](https://modrinth.com/mod/modmenu) for the in-game config screen

## Building

Building needs JDK 25.

```bash
./gradlew build
```

The jar is written to `versions/1.20.1-fabric/build/libs/`.

## License

[MIT](LICENSE). The mod adapts code from Spellblades and Such and includes MixinSquared, both under MIT: see [THIRD_PARTY_LICENSES.md](THIRD_PARTY_LICENSES.md).
