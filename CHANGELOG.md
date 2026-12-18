# Changelog

All notable changes to this project will be documented in this file.

## [1.21.1.4]

### Added

- Added the animated orange Futura Rainbow block and included it in the Builder's Handbook.
- Added Factory Blocks 1.4.0 compatibility for Chisel block groups.

### Changed

- Futura Controllers and Purple Matrix blocks now connect their animated patterns when placed together.
- Smashing Rock uses iron tools instead of stone tools when the FTB Continuum 2 companion mod is installed.

### Fixed

- Improved world migration for legacy chisels, Ball o' Moss, Cloud in a Bottle, and Cobalt Thermal blocks.

## [1.21.1.3]

### Fixed

- Fixed Builder's Guide previews not updating when dimensions or shape change, including for newly connected players.
- Preserved Builder's Guide dye colors when saving and reloading worlds.
- Fixed Builder's Guide previews rendering as large, connected triangles.

## [1.21.1.2]

### Added

- Claim checks for block-changing tools, projectiles, connected-texture offsets, Builder's Guide edits, and Auto Chisel access, including optional FTB Chunks integration.
- Linked AE2 terminal storage for the Trowel, with permission checks and safe material refunds when placement fails.
- Sneak-right-click installation of Auto Chisel upgrades and selection highlighting in Chisel screens.
- Custom ghost skin, armor, armor trim, and enchanted glint rendering for supported player appearances, adapted to the 1.21.1 renderer.

### Changed

- Requires CTMLib 1.21.1.2 or newer for connected-block offsets.
- Removed the upper CTMLib version limit to allow newer compatible releases.
- Connected-texture offsets now apply to a connected block group rather than an entire chunk, with a bounded traversal and translated limit message.
- Auto Chisel automation respects per-slot limits and accepts a chisel from the top when its chisel slot is empty.
- Carried forward the refreshed block-family variants, textures, compatibility families, and Builder's Handbook content from the 26.1.2 line. Pale Oak and other unavailable vanilla materials remain excluded.
- Updated the Gradle wrapper to 8.14.6 and pinned the Gradle daemon to Java 21.
- Isolated development client files and version-specific server worlds from migration reference jars and saves from newer Minecraft branches.

### Fixed

- Preserve ghost glint shader imports on the 1.21.1 GLSL pipeline.
- Prevent linked-storage material loss or duplication on failed Trowel placement.
- Correct translucent rendering for glass, glass panes, and ice variants, including regenerated block and item models.
- Restore cutout rendering for torch and wall torch models.
- Fix transparency and image scaling in book-style interfaces, including Builder's Handbook pages, bookmarks, and navigation arrows.
- Respect button foreground colors and opacity in palette screens.
- Correct the starting pitch of block previews and restore opaque blue item tinting for Waterstone.

## [1.21.1.1]

- Backported to Minecraft 1.21.1, NeoForge 21.1, and Java 21.
- Adapted connected textures, GUI previews, rendering, recipes, handbook synchronization, and inventory automation to the 1.21.1 APIs.
- Updated CTM, JEI, and Jade dependencies and regenerated resources for 1.21.1.
- Omitted resin, pale oak planks, and pale oak bookshelf variants, whose vanilla materials are unavailable in this version.
- Added regression coverage for sided automation, inventory persistence, and server data loading.
