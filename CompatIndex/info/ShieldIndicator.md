## [Shield Crosshair Indicator](https://modrinth.com/mod/shield-crosshair-indicator)

Version [1.1.1](https://modrinth.com/mod/shield-crosshair-indicator/version/1.1.1)

This mod is released under [ARR [ All Rights Reserved ]](https://github.com/BluebirdDevs/ShieldCrosshairIndicator?tab=License-1-ov-file). As a result, none of the source code is provided here, and no part of Shield Crosshair Indicator is incorporated in the codebase of this project. No source code of the Shield Crosshair Indicator is modified, and the compat mixin is not a derivative work of Shield Crosshair Indicator

The relevant file, however, is provided publicly on [Github](https://github.com/BluebirdDevs/ShieldCrosshairIndicator/blob/master/src/main/java/bluebird/shieldindicator/client/mixin/MixinInGameHud.java)

---

There are two mixins here, and really we only need to affect layered mode, since it's already centered if the sprite is just replaced. Both mixins are default order [ 1000 ], and happen on the first invocation of `blitSprite()`, using vanilla alignments to position the indicator.

All the compat mixin has to do is move the transformation matrix it's working with. First mixin in this project pushes the matrix and translates it, then the two Shield Crosshair Indicator mixins occur, then we pop the matrix back. This solution might work for other mods so I'll link the file here if I make it general.