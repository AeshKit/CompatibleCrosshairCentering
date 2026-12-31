# Compatibility Index v1.0.0+26.4.x

* These are mods tested with Compatible Crosshair Centering (CCC). CCC does **NOT** make mutually exclusive mods compatible with eachother

If there are any other incompatibilities, please report them in the [issues tracker](https://github.com/AeshKit/CompatibleCrosshairCentering/issues), or consider making a pull request. Do check that nothing is planned for that mod in the root [Compat.md](https://github.com/AeshKit/CompatibleCrosshairCentering/blob/main/Compat.md) before doing reporting an issue.

| Mod                                                                               |                                     Latest Tested Version                                     | Compatible [Y/N] |                                                                                           Notes                                                                                           |
|-----------------------------------------------------------------------------------------------|:---------------------------------------------------------------------------------------------:|:----------------:|:-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------:|
| [Better Crosshair Indicator](https://modrinth.com/mod/bettercrosshairindicator) | [1.2+FT5ZgY3d](https://modrinth.com/mod/bettercrosshairindicator/version/FT5ZgY3d) | **\*Y** |Uncenters when Texturepack Crosshair option is enabled|
| [Crosshair Indicator](https://modrinth.com/mod/crosshair-indicator) | [1.0.3+CDZIrCYb](https://modrinth.com/mod/crosshair-indicator/version/CDZIrCYb) | **Y** | |
| [Cubes Without Borders](https://modrinth.com/mod/cubes-without-borders?g=26.4.1) | [5.0.1+26.3](https://modrinth.com/mod/cubes-without-borders/version/5.0.1+26.3) | **Y** | Tested on Linux.<br/>Report if crosshair is uncentered on WindowsOS or MacOS |
| [Custom Crosshair](https://modrinth.com/mod/customcrosshairs) | [1.1.1-26.4](https://modrinth.com/mod/customcrosshairs/version/1.1.1-26.4) | **Y** | |
| [Custom Crosshair Mod](https://modrinth.com/mod/custom-crosshair-mod/versions) | [v1.6.10-mc26.4](https://modrinth.com/mod/custom-crosshair-mod/version/v1.6.10-fabric-mc26.4) | **N** | There was a mistake in this version that made it 1 pixel off. My bad gang|
| [Dynamic Crosshair](https://modrinth.com/mod/dynamiccrosshair) | [9.16+26.4](https://modrinth.com/mod/dynamiccrosshair/version/9.16+26.4-fabric) | **Y** | Don't enable mod's own "Center Crosshair" implementation. It is incompatible with many other mods|
| [Enhanced Attack Indicator Reborn](https://modrinth.com/mod/enhanced-attack-indicator-reborn) |[1.2.1+irsa3SM6](https://modrinth.com/mod/enhanced-attack-indicator-reborn/version/irsa3SM6)|**Y**||
| [OK Zoomer](https://modrinth.com/mod/ok-zoomer) | [20.0.0-beta.1](https://modrinth.com/mod/ok-zoomer/version/20.0.0-beta.1) | **\*Y** | Works with hide crosshair, but goes offcenter when keeping crosshair. Will fix soon !|
| [Precise GUI Scale](https://modrinth.com/mod/precise-gui-scale) | [1.0.5+8fuFkF1C](https://modrinth.com/mod/precise-gui-scale/version/8fuFkF1C) | **\*Y** | [Source](https://github.com/lerith2w/precise-gui-scale) last updated June 2026<br/>(I'm mad about it)<br/>Anyways, it's just *more* centered with fractional GUI scales in this version.<br/>1.0.1 will fix this !!|
| [Shield Crosshair Indicator](https://modrinth.com/mod/shield-crosshair-indicator) | [1.1.1](https://modrinth.com/mod/shield-crosshair-indicator/version/1.1.1) | **Y** | Also works with [Centered Crosshair](https://modrinth.com/mod/centered-crosshair), which has a slightly smaller footprint than CCC |
| [Shoulder Surfing Reloaded](https://modrinth.com/mod/shoulder-surfing-reloaded)|[26.4.1-5.4.1](https://modrinth.com/mod/shoulder-surfing-reloaded/version/26.4.1-5.4.1+fabric)|**Y**||
| [Simple Crosshair Editor](https://modrinth.com/mod/simple-crosshair-editor) | [4.4.4-mc26.4](https://modrinth.com/mod/simple-crosshair-editor/version/4.4.4-mc26.4-fabric) | **Y** | Crosshair only. Other elements must be moved and resized in the config |
| [Smooth GUI](https://modrinth.com/mod/smooth-gui) | [2.1.2+26.4](https://modrinth.com/mod/smooth-gui/version/2.1.2+fabric-26.4) | **Y** | |
| [Crosshair Addons Public](https://modrinth.com/mod/crosshair-addons-public) | [2.2.3+26.4](https://modrinth.com/mod/crosshair-addons-public/version/2.2.3+26.4) | **\*Y** | *This mod already has an option to center the crosshair*<br/>The option has no effect with CCC installed|
| [PolyCrosshair](https://modrinth.com/mod/crosshair) | \* | **\*Y** |*This mod already has an option to center the crosshair* |
| [Redy Crosshair](https://modrinth.com/mod/redy-crosshair) | \* | **\*Y** | *This mod already has an option to center the crosshair*<br/>Enabling this option with CCC will make the crosshair off-center |
| [Centered Crosshair](https://modrinth.com/mod/centered-crosshair) | \* | **N** | Obviously |

### About this file

* This information pertains to the *latest available release* of CCC, not the current state of the codebase. If changes are a WIP for next release, you will not see them here.