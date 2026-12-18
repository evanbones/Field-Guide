# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.27.6] - 2026-12-18

### Fixed

- Atmospheric camel variants not working properly.
- Workaround for Fancy Notify crash.

## [1.27.5] - 2026-12-17

### Changed

- A composite variant's `display_name` is now optional and defaults to its `variant_id` in Title Case.

### Fixed

- Obtaining the item of a composite entry's block or item variant now unlocks that variant, not just the entry.
- A composite entry's description lang key now applies to every variant that doesn't have its own description.

## [1.27.4] - 2026-12-17

### Changed

- Improved scan overlay performance.

### Fixed

- Quark's Pink Petals on water no longer show as a separate entry from Pink Petals.
- Movement mods like InvMove no longer let you walk while typing in the Journal or an entry's name and description.

## [1.27.3] - 2026-12-13

### Fixed

- Picking up an item no longer unlocks a mob that shares its id.

## [1.27.2] - 2026-12-06

### Fixed

- Fixed Naturalist crash.

## [1.27.1] - 2026-12-02

### Fixed

- Category tab tooltips follow the mouse instead of sticking to the tab icon.

## [1.27.0] - 2026-12-02

### Added

- Uncopyable Categories config option: prevents every entry in the listed categories from being copied.
- Cobblemon Apricorn trees and Saccharine trees have proper previews.

### Fixed

- Mobs with half a heart of health (or an odd amount) no longer have it rounded down.
- Mobs made of multiple hitboxes can be scanned again.
- Lang file names and descriptions for Cobblemon species now override the Pokédex text.
  `fieldguide.cobblemon.<species>.description` and `fieldguide.name.cobblemon.<species>` also work.
- Copied pages now have their custom variant descriptions.
- Pressing Escape in a guide opened from an inventory screen returns to that screen instead of leaving the container
  open.

## [1.26.0] - 2026-11-25

### Added

- Quark Shibas show their Red, Black and Tan, Sesame and Cream coats as variants.
- Jade shows a mob's Field Guide variant under its name (Show Variants in Jade, on by default).

## [1.25.2] - 2026-11-23

### Fixed

- Blocks tinted by their biome no longer render grey in the guide.

## [1.25.1] - 2026-11-22

### Fixed

- Scan and discovery overlays no longer let particles and effects drawn after the world show through blocks.

## [1.25.0] - 2026-11-19

### Added

- Quark's cow, pig, chicken, and allay skins as variants.

## [1.24.1] - 2026-11-15

### Fixed

- Mobs in a composite entry showing every biome that any mob in the composite spawns in, instead of only their own.

## [1.24.0] - 2026-11-13

### Added

- Server config option `uncopyableEntries` to stop specific entries from being copied.

### Fixed

- Composite entries with mob variants not showing each mob's alignment, health and armor.
- `/fieldguide grant <player> variant <composite> all` not unlocking the composite's variants.
- Unlock toast not showing when a composite entry is granted by its own ID.
- "Seen" state of an entry not being cleared when it's revoked by a different form of its ID.

## [1.23.3] - 2026-11-13

### Fixed

- Neolithic cow, chicken and pig variants not showing when No Man's Land or Mixed Litter is installed with its remodels
  disabled.

## [1.23.2] - 2026-11-12

### Added

- Added support for Neolithic variants.

### Fixed

- Duplicate cow, chicken and pig variants when using Vanilla Backport.

## [1.23.1] - 2026-11-09

### Fixed

- Small performance improvements.
- Periodic lag spikes when using the Lens.

## [1.23.0] - 2026-10-29

### Added

- Added optional Jade integration: undiscovered mobs and blocks show as "???" in Jade widgets (disabled by default).
- Added per-category scan XP amounts.
    - By default, bosses grant 50 XP, monsters 7, animals 5, and plants 2; other categories use the default XP amount.

## [1.22.6] - 2026-10-29

### Added

- The Field Guide can now be placed in chiseled bookshelves.

## [1.22.5] - 2026-10-28

### Added

- The Field Guide can now be placed on lecterns.

## [1.22.4] - 2026-10-24

### Fixed

- Fixed sapling entries showing up alongside their tree entries on first world load.

## [1.22.3] - 2026-10-22

### Fixed

- Properly fixed Cobblemon rendering blank on dedicated servers.

## [1.22.2] - 2026-10-20

### Fixed

- Fixed Vanilla Backport Poplar Trees displaying blank on 1.20.1/1.21.1.
- Fixed Cobblemon Pokémon sometimes rendering blank on dedicated servers.
- Fixed Cobblemon drops and spawn biomes missing on dedicated servers.

## [1.22.1] - 2026-10-18

### Fixed

- Performance improvements.
- Fixed crash with Mob Plaques.

## [1.22.0] - 2026-10-18

### Added

- Vanilla Backport compat: Poplar Tree (all three leaf colors) and Pale Oak Tree now use their full structure previews
  on 1.20.1/1.21.1.
- Shelf Mushroom, Pale Hanging Moss, Leaf Litter, and Short/Tall Dry Grass now appear in the Plants category.
- Camel Husk now shows the hostile attribute icon.

### Fixed

- Fixed opening the Field Guide from EMI (or RRV) bypassing "Require Item to Open".

## [1.21.5] - 2026-10-15

### Fixed

- Fixed `x_offset` and `y_offset` (and their `grid_`/`page_` variants) not applying to block and item entries.

## [1.21.4] - 2026-10-10

### Fixed

- Fixed grouping by biome not working properly.
- Performance improvements.

## [1.21.3] - 2026-10-09

### Changed

- Improved text box handling.

### Fixed

- Fixed text in text boxes getting cut off.

## [1.21.2] - 2026-10-07

### Fixed

- Fixed possible crash when scanning in 26.3.

## [1.21.1] - 2026-10-05

### Added

- Added Quark tree variants.

### Fixed

- Fixed Quark Forgotten display.

## [1.21.0] - 2026-10-05

### Changed

- Improved truncation of long text.
- Added a few No Man's Land plants to the multiblock scan tag.

### Fixed

- Fixed visuals with Iris shaders.
- Fixed a crash when scanning named entities with Iris + Sodium installed.
- Fixed scan/discovery overlays breaking shader packs (underwater blur, flickering).

## [1.20.5] - 2026-10-04

### Fixed

- Fixed hardcoded mouse buttons (also fixes text inputs on 26.3.)

## [1.20.4] - 2026-10-04

### Fixed

- Fixed certain variants not loading properly.

## [1.20.3] - 2026-10-03

### Fixed

- Fixed Environmental koi variants on 1.21+.

## [1.20.2] - 2026-10-03

### Changed

- Updated variant API.

## [1.20.1] - 2026-10-01

### Added

- Added Critters and Companions variants.

### Fixed

- Fixed certain Mixed Litter variants not retaining their defaults.
- Fixed toast icons flickering when changing variants.
- Small performance improvements.

## [1.20.0] - 2026-09-28

### Added

- Parity fixes for 1.20.1.

### Fixed

- Fixed server configs not reloading after saving them in singleplayer.

## [1.19.1] - 2026-09-28

### Added

- Re-added Immersive Overlays support for NeoForge 26.3.

### Fixed

- Fixed missing Poplar tree entry on 26.3.

## [1.19.0] - 2026-09-28

### Added

- Added support for 26.3.
- Added Reliable Recipe Viewer integration on 26.x: pressing the Field Guide key over an item searches the guide for it.

### Changed

- Switched to YACL on 1.21.1.

## [1.18.0] - 2026-09-22

### Changed

- Merged Atmospheric Aspen trees (Golden & Green) and Environmental Plum trees (Plum, Cheerful, Moody) into single
  composite entries with variants.
- Added additional blocks to Atmospheric's Aspen composite components.

### Fixed

- Fixed custom datapack composites being overwritten by built-in composites.
- Fixed composites not respecting visual variants.
- Fixed discovery toast icon missing when scanning composite entries with variants.
- Fixed `auto_populate` with `tag` strategy creating entries for items removed by Reliable Remover.
- Fixed missing entries in the `fieldguide:hostile` entity tag.
- Fixed Cobblemon spawn biomes.
- Fixed scanning one variant revealing the drops for all variants.
- Long overdue backend cleanups and refactors.

## [1.17.1] - 2026-09-20

### Removed

- Removed unused textures for clarity.

## [1.17.0] - 2026-09-14

### Added

- Added better default variant loot displays for sheep, frogs, and mooshrooms.

### Fixed

- Fixed issues variant loot additions and removals.
- Fixed rare service loading crash.

## [1.16.0] - 2026-09-01

### Changed

- Immersive Overlays and Item Descriptions are now optional dependencies.
    - They're still marked as required on Modrinth and CurseForge so they're automatically downloaded.
- Right-clicking the search box now clears the search query.

### Fixed

- Fixed issues with custom descriptions not saving with "unlock all variants" enabled.

## [1.15.3] - 2026-09-01

### Changed

- Updated EMF/ETF compatibility.

### Fixed

- Fixed issues with variant textures.

## [1.15.2] - 2026-08-18

### Added

- Added an option to disable `obtain` unlocks entirely.
- Added the ability to define category-level unlock criteria.

## [1.15.1] - 2026-08-14

### Fixed

- Fixed issues with the Field Guide item scanning config option.

## [1.15.0] - 2026-08-14

### Changed

- Revamped/rewrote KubeJS integration.
- Backend rewrites for ID handling (may fix some random ID-related bugs).

## [1.14.1] - 2026-08-12

### Fixed

- Updated dependencies (may resolve Item Descriptions crash).

## [1.14.0] - 2026-08-06

### Added

- Added a "Minimum Scan Hitbox Size" config option that pads small entity hitboxes, so tiny mobs are easier to scan.

### Fixed

- Search bar text is now hidden when focused.
- Fixed scanning No Man's Land Sheep.

## [1.13.6] - 2026-07-30

### Changed

- Improved conditional loading.

## [1.13.5] - 2026-07-30

### Changed

- Improvements to resource pack override IDs.

## [1.13.4] - 2026-07-29

### Fixed

- Fixed issues with variant-specific image overrides.

## [1.13.3] - 2026-07-19

### Fixed

- Fixed rendering issues with Flevorium.

### Changed

- Lens items (e.g. the Caverns and Chasms monocle) can now scan while worn in an armor slot, not just while held.

## [1.13.2] - 2026-07-18

### Changed

- Updated API.

## [1.13.1] - 2026-07-01

### Added

- Added `/fieldguide export missing` to export missing descriptions as lang entries.

## [1.13.0] - 2026-06-25

### Added

- Added support for NBT-based entries.

## [1.12.1] - 2026-06-25

### Added

- Fixed automatic variant support for Axolotl, Mooshroom, and Pandas.
- Loot/biome modifier entries now support `entity:`, `block:`, and `item:` prefixes to disambiguate targets with the
  same registry name.

### Fixed

- Fixed `alignment_icon` configuration not applying to the entry attribute display.
- Fixed items that correspond to blocks incorrectly showing block loot tables.
- Fixed loot modifier `entry` matching failing in edge cases where the entry ID could not be resolved.

## [1.12.0] - 2026-06-24

### Added

- Added new No Man's Land Friend Moon integration (@tazer).
    - To get started, offer the Field Guide item to the moon (if it's enabled) and
      the Field Guide will have a new button to replay dialogue for entries.

## [1.11.2] - 2026-06-11

### Added

- Added Spider icon (@bucketBrian).

### Fixed

- Fixed crash with recent Mixed Litter update.

## [1.11.1] - 2026-06-09

### Fixed

- Improved discovery overlay performance.
- Fixed crash viewing the Friends & Foes Tuff Golem entry.

## [1.11.0] - 2026-06-09

### Added

- Added an optional lens item for up-close scanning (@tazer).
    - Includes support for the Caverns and Chasms Monocle by default.
- Nearby scannable objects with now gently pulse with a white overlay (@tazer).

### Fixed

- Fixed Scholar related crash.
- Fixed crash related to the open guidebook key.

## [1.10.1] - 2026-06-02

### Fixed

- Fixed No Man's Land Fox variants.

## [1.10.0] - 2026-05-31

### Added

- Added support for replacing existing variants.
- Added support for grouping entities, structures, and items as visual variants.
    - More info on this is available on the Field Guide wiki.

### Changed

- Entity scan commmands now support the legacy ID format (`minecraft:zombie`) in addition to the prefixed ID format
  (`entity:minecraft/zombie`).

### Fixed

- Fixed crash with IS&S Necromancers.
- Fixed scaling not working for entries with composites.
- Fixed Mixed Litter variants unconditionally applying.

## [1.9.3] - 2026-05-25

### Fixed

- Fixed rendering layer sorting with certain entries.

## [1.9.2] - 2026-05-21

### Fixed

- Fixed crashes when scanning certain modified mobs (When Dungeons Arise, Dungeons and Taverns).

## [1.9.1] - 2026-05-21

### Fixed

- Fixed further issues with Mixed Litter sheep.

## [1.9.0] - 2026-05-20

### Fixed

- Fixed crash with certain Cobblemon variants.
- Fixed issues with certain Spawn entities.
- Fixed possible negative index crashes with Scholar integration.
- Fixed issues loading entity names.

## [1.8.0] - 2026-05-20

### Changed

- Massive reworks to variants and variant handling.
- Improved No Man's Land and Primal variants.

### Fixed

- Fixed occasional crash when quickly scrolling through variants.

## [1.7.7] - 2026-05-19

### Fixed

- (Hopefully) final hotfix for some Mixed Litter models.

## [1.7.6] - 2026-05-19

### Fixed

- Made Blaze render look less strange.
- Fixed MORE issues with Mixed Litter models.

## [1.7.5] - 2026-05-05

### Fixed

- Simplified scan verification to fix issues with servers rejecting scans.

## [1.7.3] - 2026-05-02

### Fixed

- Fixed issues with mob loot on dedicated servers.

## [1.7.2] - 2026-04-29

### Fixed

- Hopefully fix startup crash with certain mods.

## [1.7.1] - 2026-04-29

### Fixed

- Fixed item blacklist tag.

## [1.7.0] - 2026-04-29

### Added

- Added additional variants for mobs from Environmental, Neapolitan, Quark, and Caverns and Chasms (@mc_polaris)
- Added support for biome tags and item tags in biome and loot modifications respectively.
- Composites now support a `"replace": true` field for overwriting.
- Added a config option to disable variants as a whole.

### Fixed

- Fixed variant issues with Goety.
- Fixed Field Guide biomes ignoring Immersive Overlays text files.

## [1.6.9] - 2026-04-09

### Fixed

- Fixed Curios scanning on dedicated servers.

## [1.6.8] - 2026-04-02

### Changed

- Added additional API capabilities for eventual Spawn variant integration.

## [1.6.7] - 2026-04-02

### Fixed

- Hotfix for invisible Biomes o' Plenty trees on 1.20.

## [1.6.6] - 2026-04-02

### Added

- Added config option to disable the red out of range overlay.

## [1.6.5] - 2026-04-01

### Added

- Added support for modifying the locked entry descriptions (see the Resource Packs page in the docs for information on
  this).

### Changed

- Improved the default locked entry descriptions to be smarter.

### Fixed

- Fixed alternate unlock strategies (eat, obtain) causing entities to still be scannable.
- Fixed searching by mod id not working.
- Fixed some exported items and entities sharing a description.

## [1.6.4] - 2026-03-31

### Changed

- Improved Item Descriptions integration to automatically use tag descriptions and polymer item descriptions, if
  applicable.

### Fixed

- Fixed "obtain" triggers not applying to food.
- Fixed Tide lava fish rendering sideways.

## [1.6.3] - 2026-03-31

### Added

- Added config option to restrict opening the Field Guide to players with the item in their inventory.

### Fixed

- Fixed scans rejecting when spyglasses are in the Curios slot.
- Fixed Scholar integration causing scrollbars to not show up in long descriptions.
- Fixed max Journal page length being one line too short.

## [1.6.2] - 2026-03-30

### Fixed

- Fixed duplicate rabbit variants.
- Fixed Atmospheric and Environmental variants.

## [1.6.1] - 2026-03-30

### Added

- Added `"hidden"` field for category definitions (primarily used to hide the previously unhidable `info` category).

### Fixed

- Fixed format of `/fieldguide export` to match expected format for lang entries.

## [1.6.0] - 2026-03-29

### Added

- Added integration with Scholar for text editing.
- Added a Journal tab for keeping general notes on your discoveries.
- Added better Biomes o' Plenty integration.

### Changed

- Changed default description of Chorus Plant.
- When exporting data, you'll now be able to click on the link to open the folder in your system's file browser.
- Adjusted default renders for Dark Oak Trees and Chorus Plants.

### Fixed

- Fixed killing any entities causing them to be unlocked.

## [1.5.15] - 2026-03-29

### Added

- Added a config option to disable the scanning ding sound.

### Fixed

- Fixed export format for entries with variants.

## [1.5.14] - 2026-03-29

### Changed

- Redirects are now gracefully ignored if the target mod is missing.

### Fixed

- Fixed redirects not working properly.
- Fixed `/fieldguide export` for JSONs not working properly on Fabric 1.21.

## [1.5.13] - 2026-03-29

### Added

- Added support for The Dawn Era (Legacy).

## [1.5.12] - 2026-03-28

### Added

- Added default configurations and variant support for No Man's Land.

### Fixed

- Fixed No Man's Land Deer rendering.
- Fixed overlapping tooltip on the Seasons icons.

## [1.5.11] - 2026-03-28

### Added

- Added variant support for additional vanilla variants, Vanilla Backport, Atmospheric, and Environmental (@proxillus).

### Fixed

- Fixed variants cycling while the selector is open, sometimes leading to a crash.
- Fixed biome removals for variants not working.

## [1.5.10] - 2026-03-27

### Changed

- Variants now support unique descriptions, loot, and biomes.
    - See the wiki for more information on this.

### Fixed

- Fixed variant attributes not updating when cycling variants.

## [1.5.9] - 2026-03-27

### Added

- Added support for Alex's Mobs variants.

### Changed

- Tweaked default configuration for Alex's Mobs.
- Reduced volume of discovery sound.

## [1.5.8] - 2026-03-27

### Fixed

- Fixed Cobblemon-related server crash.

## [1.5.7] - 2026-03-27

### Fixed

- Fixed issues with some modded bosses not being unlockable.

## [1.5.6] - 2026-03-27

### Added

- Added Ecliptic Seasons and Fabric Seasons integration.

### Changed

- Variants in the overview will now show their selected Exposure photograph, if they have one.

### Fixed

- Fixed entity hitboxes (F3+B) rendering in the Field Guide.

## [1.5.5] - 2026-03-26

### Fixed

- Fixed issues with Immediately Fast on 1.21.1.

## [1.5.4] - 2026-03-26

### Changed

- Changed description of the "Aha!" description to not specifically mention spyglasses.
- Renamed "content" tab in Cloth Config screen to "commands" for clarity.

### Fixed

- Removed trees from block autopopulates.
- Fixed invisible Environmental trees on 1.20.1 this time.

## [1.5.3] - 2026-03-26

### Fixed

- Fixed Environmental NBT (@Proxillus).
- Fixed recipe error in logs.
- Removed unused config option on 1.21.1.

## [1.5.2] - 2026-03-25

### Fixed

- Hotfix for Chicken, Cod, and Salmon not being scannable.

## [1.5.1] - 2026-03-25

### Fixed

- Fixed Field Guide recipe not working on 1.21.

## [1.5.0] - 2026-03-25

### Added

- Added Pokémon category for when Cobblemon is installed.
- Added support for variants.
- Added ore icon to the default icon pack.
- Added KubeJS integration.
    - Documentation is available on the Field Guide wiki.
- Added an option to enable a physical Field Guide item.
- Pages can now be copied from the Field Guide to give to your friends in Multiplayer, or stored.
    - Pages contain all the information about an entry, including custom names, descriptions, Exposure photographs, and
      unlocked variants.
- Added a display for seasons integration.
    - Only Serene Seasons is supported for now, integration with other seasons mods is planned for the near future.
- Added new Field Guide advancement tab and related advancements.
- Added increased functionality for entry unlocking criteria.
    - This includes killing, obtaining, eating, scanning, and prerequisite entries.
- Added support for virtual entries.
    - These are used to define entries without any related item, block, or entity, like for tutorial entries as an
      example.
- Added descriptions for trees (@proxillus).
- Added Environmental compatibility (@proxillus).
- Added Blooming Nature compatibility (@thoughtRock05).
- Added fallback icon for when a biome is missing a texture in Immersive Overlays.

### Changed

- Improved icon cache generation speeds.
- Outdated Exposure versions will now intentionally trigger a crash. Please update Exposure!
- Improved server join speeds.
- Moved vanilla spyglass-related advancements to the Field Guide advancement tab.
- Pressing B when hovering over an item will now open its entry in the Field Guide (if it exists).
- Pressing E while in the Field Guide will now return you to the inventory screen.
- Improved loot/biome querying speeds.

### Fixed

- Fixed certain commands causing client crashes.
- Fixed selected Exposure photographs for entries not persisting.
- Fixed issue with Iron's Spells and Spellbooks spell forging.
- Fixed issues with Fresh Animations and other EMF resource packs.

## [1.4.1] - 2026-03-14

### Changed

- Temporarily disabled LootJS integration due to lag.
    - To recreate this functionality, just create loot removal/addition datapacks for Field Guide (or better, create
      vanilla loot table datapacks instead of using LootJS).

### Fixed

- Fixed lag when joining servers and running /reload.

## [1.4.0] - 2026-03-13

### Added

- Added many more modded bosses to the default bosses category.
- Added French localization (@TheCreateMaster).
- Added many more default blacklist entries.
- Added new config options for naked eye scanning and scan distance.
- Added optional keybind to initiate scanning when bound.

### Changed

- Switched to a tag-based blacklist, which now supports blacklisting on a per-category basis.

### Fixed

- Fixed Autumnity large pumpkin render.

## [1.3.0] - 2026-03-12

### Changed

- Servers now enforce progress and validate discoveries for improved security (@pau101).

### Fixed

- Fixed Exposure discoveries not giving rewards (@pau101).
- Fixed crash on dedicated servers when taking photos with Exposure.
- Fixed LootJS changes not being reflected in the Field Guide.
- Fixed datapack loot modifications not being reflected in the Field Guide.
- Fixed `x_offset` not doing anything in resource packs.
- Fixed Autumnity red and yellow maple trees having swapped names.
- Fixed fish rendering sideways in the Field Guide (Thanks, Ninni!)

## [1.2.1] - 2026-03-08

### Fixed

- Fixed the 1.20.1 versions being slightly out of date.

## [1.2.0] - 2026-03-08

### Added

- Added Exposure integration.
    - Entities/blocks in photos will automatically be unlocked in the Field Guide (configurable).
    - Photographs can be added to any entry displays in place of their regular renders.
- Added Reliable Remover integration.
    - Blacklisted items will now be removed from entries and loot displays.
- Added default configurations for the following mods' plants:
    - Farmer's Delight
    - Atmospheric
    - Autumnity
    - Supplementaries
    - Windswept
- Added config options for changing silhouette colors.
- Added support for biome tags in biome modifiers.
- Added Simplified and Traditional Chinese localizations (@balitube).

### Changed

- Increased widget render size.
- Removed default fish texture overrides.
- The display for days in the Field Guide now starts from Day 1.
- Moved more text to translation keys.

### Fixed

- Fixed mob rendering with Mixed Litter (No Man's Land).
- Fixed spawn biomes not showing on dedicated servers.
- Fixed crash with Shades, Monster Booklet, and possibly other mods.
- Fixed issue where pressing B would sometimes erroneously open the guide.
- Improved render scaling.

## [1.1.3] - 2026-03-02

### Fixed

- Fixed crash with Lithostitched.

## [1.1.2] - 2026-03-01

### Fixed

- Improve networking performance for 1.21.1.
- Fixed crashes with scanning multipart entities.

## [1.1.1] - 2026-03-01

### Fixed

- Fixed bosses tag not populating properly.
- Fixed possible networking-related NPE.

## [1.1.0] - 2026-03-01

### Added

- Added tag for Spyglass items.
- `tag` strategies now support tags for blocks.

### Fixed

- Fixed issues with category syncing with Lithium.
- Fixed resource pack reloading failing in-game.

## [1.0.3] - 2026-03-01

### Fixed

- Fixed huge mushrooms not showing up in the Field Guide.

## [1.0.2] - 2026-03-01

### Fixed

- Fixed category syncing in heavily modded environments.

## [1.0.1] - 2026-03-01

### Fixed

- Fixed too large payloads in heavily modded environments.

## [1.0.0] - 2026-03-01

- Initial release.