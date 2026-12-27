# Spellblades & Such Tweaks

An addon that fixes bugs and performance problems in [Spellblades and Such](https://modrinth.com/mod/spellblades-and-such) 2.3.0 and 2.4.0 for Fabric 1.20.1. It does not change damage, healing, cooldowns or recipes.

This mod is not the **Spellblades Spell Tweaks** datapack, which rebalances four spells. They are separate projects.

## Performance

- The afterimages of the Magus are drawn once per frame, instead of once for every entity on screen. In a test in Prominence II with about 100 mobs around, they went from 36% of the render thread to less than 1%
- Spell icons no longer read your equipped items several times per icon and per frame: only the icon that can change does. With [Invocations](https://modrinth.com/mod/invocations) installed, its spell icons get the same fix. In the same modpack, with an orb in hand, this went from 22% of the render thread to 0.1%
- Orbs, rifles and the Magus and Magister armor keep their item renderer, instead of creating a new one every time they are drawn
- A Hexed player no longer creates a new Magister every tick
- The search for a nearby Hexblade block skips the chunk sections that cannot hold one, and no longer loads chunks
- Each Magister counts the others once per second, instead of every tick
- Each Magus slash is sent to a player as 5 bundles of particles, instead of 600 separate packets. This makes no difference in singleplayer

## Bug fixes

- The game no longer crashes when the Magus loses its target in the middle of an attack, for example when you switch to creative
- Hitting with an item that has no spells while under Spellstrike no longer throws an error that cuts the hit short
- Deathchill no longer freezes a burning player, which played the extinguish sound every tick
- Defiance no longer takes extra health on hits below 1 damage
- A Hexblade scout follows the player it came for, instead of any Hexed player nearby
- Hexblade scouts no longer spawn buried in rock

## Settings

There is one option, `spellDamageAttractsHexblades`, and it is off by default.

Spellblades and Such only counts vanilla magic damage when it decides if the Hexblades invade, so damage from Spell Power spells never brings them. Turn the option on to count that damage too. If invasions come too often, lower `spawnmodifier` in the config of Spellblades and Such.

The config file is `config/spellblades_tweaks.json5`. The server's value is synced to every client, and on a server only OPs can change it.

## Dependencies

Install the mod on both the client and the server.

- [Spellblades and Such](https://modrinth.com/mod/spellblades-and-such) 2.3.0 or 2.4.0. Other versions are not supported
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [S-Lib](https://modrinth.com/mod/s-lib) 4.2.0 or newer
- **Optional:** [YACL](https://modrinth.com/mod/yacl) for the in-game config screen
- **Optional:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button

Source code is on [GitHub](https://github.com/Stalemated/spellblades-tweaks).
