# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

See the full changelog at https://github.com/iamkaf/amber

## 11.10.1

### Fixed

- Fixed a crash when a mod checks permissions on NeoForge 26.4.1.4 and later.

### Changed

- Requires NeoForge 26.4.1.5 or later on Minecraft 26.4.1.

## 11.10.0

### Changed

- Ported to Minecraft 26.4.1.

## 11.9.3

### Fixed

- Fixed a crash on startup with Forge 26.4-67.0.6 and later when a mod adds blocks, items or other content.

## 11.9.2

### Fixed

- Fixed a crash when respawning or returning from the End on NeoForge 26.4.0.22 and later.

### Changed

- Requires NeoForge 26.4.0.31 or later on Minecraft 26.4.

## 11.9.1

### Fixed

- Fixed a crash on NeoForge 26.4.0.6 and later.

## 11.9.0

### Added

- Added Forge support for Minecraft 26.4.

## 11.8.0

### Changed

- Ported to Minecraft 26.4.

## 11.7.1

### Fixed

- `ItemFunctions.getDefaultAttributeModifiers` and `ItemFunctions.restoreDefaultAttributeModifiers` include armor's default armor and toughness on Minecraft 1.20.5 through 1.21.1.

## 11.7.0

### Added

- `Billboard.uprightTexture` shows a texture that stays upright and turns only around the vertical axis to face the player, for beams and signposts.

### Changed

- Billboards, Doctor, permission checks, client connection events, and optional networking now ship on every supported line, from Minecraft 1.17 up.
- Events, creative tabs, and helpers behave the same on every line and loader.
- Players and servers without Amber can connect to ones with it on every line.

### Fixed

- `RenderEvents.BLOCK_OUTLINE_RENDER` can cancel outlines on glass and other translucent blocks.
- `PlayerEvents.PLAYER_RESPAWN` reports `alive` and the old player correctly on Forge and NeoForge.
- `PlayerEvents.ENTITY_INTERACT` honors server-side results on Forge and NeoForge.
- Creative tab entries reach tabs that other mods register after Amber on Fabric.
- World load and unload events no longer fire for client-only worlds on NeoForge.
- `BlockEvents.BLOCK_BREAK_BEFORE` can cancel breaking on Forge.
- `EntityEvent.ENTITY_DEATH` fires once, from the server, on Forge and NeoForge.
- Client disconnect events are no longer lost on Fabric.
- Fishing on Forge and NeoForge gives experience and counts statistics again, and no longer loses catches with a full inventory.
- `EntityEvent.SHEAR` fires once for every use of shears on an entity, on every loader.

### Deprecated

- `TabBuilder.type()`, which never had an effect.

### Removed

- Minecraft 1.14.4 through 1.16.5.

## 11.6.0

### Added

- Added buttons to `/amber doctor` that open the game, logs, and crash reports folders to improve support.

  ![Amber Doctor report with folder, upload, and Discord buttons](https://i.kaf.sh/i/b558d01a-7bd7-42db-9702-7eddce4dc893.png)

- Added an `/amber doctor` button that uploads `latest.log` to mclo.gs.
- Added a Discord link to `/amber doctor`.

### Changed

- Made `/amber doctor` easier to read.

## 11.5.0

### Added

- Added client connect and disconnect events.
- Added permission checks that permission mods can override.

## 11.4.0

### Added

- Added local `/amber doctor` diagnostics that work without Amber on the server on Minecraft 1.21.11 and newer.
- Mods can contribute checks and explanations to Doctor, and use optional network channels to detect remote support before sending packets.

### Fixed

- Fixed a startup crash on newer Forge versions when registering damage events.
- Fixed client action-bar messages appearing in chat on Minecraft 26.1 and newer.

## 11.3.1

### Fixed

- Fixed a crash when displaying through-wall texture and item billboards with Improved Transparency enabled.

## 11.3.0

### Changed

- Ported to Minecraft 26.3.

## 11.2.2

### Fixed

- Fixed Forge mods using Amber failing to receive client packets on dedicated servers.

## 11.2.1

### Fixed

- Fixed `EntityEvent.AFTER_DAMAGE` skipping callbacks when damage kills the entity.
- Preserved third-party item attribute modifiers when another modifier uses the same identifier for a different attribute.

### Added

- Added `ItemFunctions.restoreDefaultAttributeModifiers` for safely reconciling stack-specific modifiers with an item's defaults.

## 11.2.0

### Added

- Added the `api.billboard.v1` API for displaying text, textures, item icons, and 3D item or block models in the world on Minecraft 1.21.11 and 26.x.
- Billboards can stay at a world position or follow an entity, render normally or through walls, and animate their movement, rotation, scale, opacity, and text color.
- Mods can show, move, resize, or hide a billboard from common code for a local or server player.

### Fixed

- Fixed NeoForge network channels created after payload registration failing to register their packets.

## 11.1.3

### Fixed

- Fixed dedicated server crashes when mods use `WorldFunctions`.
- Fixed dedicated server crashes when mods call `PlayerFunctions.respawn`.

## 11.1.2

### Fixed

- Fixed Forge startup on Minecraft 26.2 with Forge 65.0.1.

## 11.1.1

### Fixed

- Fixed `EntityEvent.AFTER_DAMAGE` on Forge and NeoForge across Minecraft 1.21.11, 26.1, 26.1.1, 26.1.2, and 26.2.

## 11.1.0

### Changed

- Ported to Minecraft 26.2.

## 11.0.1

### Fixed

- Fixed Forge world lifecycle callbacks forwarding client-only level load events without a server.

## 11.0.0

### Added

- Added `FishingEvents.MODIFY_CATCH`, which lets mods inspect and mutate fishing drops when a player reels in a catch.
- Added `WorldFunctions.isInsideStructure` on Minecraft 1.19+ for checking whether a server position is inside a generated structure piece.
- Added Forge builds to the 26.1.x line.

### Changed

- Expanded Amber's release matrix through Stonecutter-backed Minecraft version builds.

### Fixed

- Fixed event callback delivery preserving vanilla `ItemStack` identity instead of cloning stacks before consumer callbacks.
- Fixed `CompoundEventResult` being an empty public API shell by adding pass and interrupt result contracts.
- Fixed Fabric custom creative tab registration and content callbacks across legacy and modern creative tab APIs.
- Fixed Fabric `ClientCommandEvents.EVENT` registering callbacks against a throwaway dispatcher, making consumer client commands unavailable in-game.
- Fixed NeoForge `NetworkChannel.sendToAllPlayers` not broadcasting clientbound packets.
- Fixed Forge 26.1.2 loading the legacy shield-block mixin injection on modern damage methods.

## 10.0.2

### Fixed

- Fixed creative tab registration namespace on 26.1

## 10.0.1

### Fixed

- Fixed crash on Fabric's dedicated server startup on 26.1

## 10.0.0

### Removed

- Removed 14 deprecated classes

### Added

- Ported Amber to Minecraft **26.1** on Fabric and NeoForge
- Kept the shared HUD and block outline rendering hooks working on the `26.1` client rendering stack

### Changed

- Amber `26.1` now targets Java **25**
- Forge support for `26.1` is temporarily disabled while the Forge toolchain work is still in progress

## 9.0.5

### Fixed

- Fixed Forge `EntityEvent.AFTER_DAMAGE` on 1.21.11 by correcting the `LivingEntity#hurtServer` local capture used by Amber's post-damage hook
- Fixed the same Forge post-damage local capture issue in the 1.21.10 and 26.1 code lines

## 9.0.4

### Fixed

- Fixed `EntityEvent.AFTER_DAMAGE` not firing on Fabric, Forge, and NeoForge
- Fixed NeoForge dispenser shears support on 1.21.11

## 9.0.3

### Changed

- Made Fabric Loader requirement less strict

### Removed

- Removed network test commands

## 9.0.2

### Fixed

- Fixed HUD event on Forge

## 9.0.0

### Changed

- **Updated to Minecraft 1.21.11**

### Added

- Added consolidated API utility classes in `api.functions.v1` package:
  - **PlayerFunctions** - Player operations, experience, abilities, inventory, messaging
  - **ItemFunctions** - Item/inventory operations, armor management, crafting utilities
  - **WorldFunctions** - World utilities, sounds, dimension checks, distance calculations
  - **ClientFunctions** - Client-side utilities, HUD rendering, tooltips
  - **MathFunctions** - Mathematical operations, probability, random generation
- Added `ItemEvents.MODIFY_DEFAULT_COMPONENTS` - Allows mods to modify default item properties and add custom data components with cross-platform support
- Added `PlayerEvents.SHIELD_BLOCK` - Fires when players block damage with shields, providing access to shield data for combat mechanics and shield systems

### Deprecated

- Deprecated legacy utility classes in favor of consolidated `api.functions.v1` package:
  - `InventoryHelper`, `ItemHelper`, `ArmorTierHelper` → Use `ItemFunctions`
  - `LevelHelper`, `SoundHelper`, `CommonUtils`, `BoundingBoxMerger` → Use `WorldFunctions`
  - `FeedbackHelper` → Use `PlayerFunctions`
  - `CommonClientUtils`, `SmartTooltip` → Use `ClientFunctions`
  - `Chance` → Use `MathFunctions`
- Legacy utility classes will be removed in Amber 10.0
- Creative tabs moved to `registry.v1` package

### Removed

- Removed deprecated and unused classes:
  - `JsonFileReader` - Unused configuration class that was deprecated in favor of `JsonConfigManager`
  - `LiteralSetHolder` - Unused utility class that had no references in the codebase
  - `AmberMod` (deprecated v1 version) - Unused legacy initialization class, replaced by `AmberInitializer`
  - `BrewingHelper` - Never implemented brewing functionality that was planned but never developed
- Removed deprecated `SmartTooltip.into()` method in favor of the Consumer-based implementation

## 8.3.6

### Fixed

- Fixed the `LightningBoltIgnitionMixin` runtime injection on Fabric, Forge, and NeoForge

## 8.3.5

### Fixed

- Fixed Forge `EntityEvent.AFTER_DAMAGE` on 1.21.10 by correcting the `LivingEntity#hurtServer` local capture used by Amber's post-damage hook

## 8.3.4

### Fixed

- Fixed `EntityEvent.AFTER_DAMAGE` not firing on Fabric, Forge, and NeoForge
- Fixed NeoForge dispenser shears support on 1.21.10

## 8.2.0

### Added

- Added player crafting event:
  - `PlayerEvents.CRAFT_ITEM` - Fires when a player crafts an item using any crafting mechanism (informational)

## 8.1.0

### Added

- Added farming events:
  - `FarmingEvents.BONEMEAL_USE` - Fires when bonemeal is applied to blocks (cancellable)
  - `FarmingEvents.FARMLAND_TRAMPLE` - Fires when farmland is trampled by entities (cancellable)
  - `FarmingEvents.CROP_GROW` - Fires when crops attempt to grow (cancellable)
- Added animal events:
  - `AnimalEvents.ANIMAL_TAME` - Fires when animals are being tamed (cancellable)
  - `AnimalEvents.ANIMAL_BREED` - Fires when baby animals spawn from breeding (informational)


## 8.0.0

### Added

- Added debug tracking to all mixins for `/amber debug` command visibility
- Added player lifecycle events:
  - `PlayerEvents.PLAYER_JOIN` - Fires when a player joins the server
  - `PlayerEvents.PLAYER_LEAVE` - Fires when a player leaves the server
  - `PlayerEvents.PLAYER_RESPAWN` - Fires after a player respawns (from death or End portal)
- Added item events (informational only, non-cancellable):
  - `ItemEvents.ITEM_DROP` - Fires when a player drops an item (fires on both client and server)
  - `ItemEvents.ITEM_PICKUP` - Fires when a player picks up an item (fires on both client and server)

### Changed

- **Updated to Minecraft 1.21.10**

## 7.0.2

### Added

- Added comprehensive block interaction events:
  - `BlockEvents.BLOCK_BREAK_BEFORE/AFTER` - Fires before/after players break blocks (cancellable)
  - `BlockEvents.BLOCK_PLACE` - Unified block placement event (server-only, cancellable)
  - `BlockEvents.BLOCK_INTERACT` - Fires when players right-click blocks (cancellable)
  - `BlockEvents.BLOCK_CLICK` - Fires when players left-click blocks (cancellable)
- Added client-side input events:
  - `InputEvents.MOUSE_SCROLL_PRE` - Fires before mouse wheel scroll with position and delta data (cancellable)
  - `InputEvents.MOUSE_SCROLL_POST` - Fires after mouse wheel scroll with position and delta data (non-cancellable)
- Added client-side rendering events:
  - `RenderEvents.BLOCK_OUTLINE_RENDER` - Fires when block selection outlines are rendered (cancellable)
- Added Fabric Mixin support for mouse scroll events via `MouseHandlerMixin`
- Added full cross-platform event consistency across Fabric, Forge, and NeoForge
- Added EventBus 7 support for Forge 1.21.8+ with proper cancellation handling

### Changed

- **Updated to Minecraft 1.21.9** (Fabric and NeoForge)

## 6.0.10

### Added

- Added support for Forge.
- Added a DeferredRegister system to allow for registering items, blocks, and entities in a more structured way.
- Added a new AmberInitializer class to init mods.
- Added a new JSON config system.
- Added events to register commands.
- Added SimpleCommands helper to register commands easily.
- Added a KeybindHelper to register keybinds.
- Added events to render to the HUD.
- Added the `/amber doctor` command to diagnose issues with the mod.
- Added client tick events.
- Added unified networking API supporting Fabric, Forge, and NeoForge.
- Added internal networking system for connectivity testing and latency measurement.
- Added `/amber ping` command for manual network connectivity testing.
- Added `/amber reset-stats` command to reset networking statistics.
- Added networking diagnostics to `/amber doctor` command (initialization status, ping count, average latency).

### Deprecated

- AmberMod is now deprecated in favor of AmberInitializer.
- All unversioned API helper classes have been deprecated in preparation for versioned packages.
- JsonFileReader is now deprecated in favor of a new JSON system.

### Fixed

- Fixed a bug where the mod would not load properly on some platforms.
- FORGE: Fixed a bug preventing interactions with entities.

## 5.0.0

### Added

- Added support for 1.21.6

## 4.2.2

### Fixed

- NEOFORGE: Fixed a bug preventing interactions with entities.

## 4.2.1

- fix: fix a crash when using a mod that depends on the old SmartTooltip api

## 4.2.0

- feat: add PlayerEvents for player interactions

## 4.1.0

- feat: updated SmartTooltip to the new system

## 4.0.1

- feat: ported to 1.21.5

## 3.0.0

- feat: add event system
- feat: add platform helpers
- feat: add json file reader
- feat: remove architectury dependency

## 2.1.0

- add a few more inventory methods

## 2.0.0-beta.3

- port to 1.21.4

## 1.3.0-beta.2

- maintenance update
- port to 1.20.1

## 1.0.0-alpha.1

- Initial Release

## Types of changes

- `Added` for new features.
- `Changed` for changes in existing functionality.
- `Deprecated` for soon-to-be removed features.
- `Removed` for now removed features.
- `Fixed` for any bug fixes.
- `Security` in case of vulnerabilities.
