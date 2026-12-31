## [Better Crosshair Indicator](https://modrinth.com/mod/bettercrosshairindicator)

Version [1.2+26.4.x](https://modrinth.com/mod/bettercrosshairindicator/version/FT5ZgY3d)

Source hasn't been updated since init commit. I'm mad about it.

This was compatible without any changes in v1.0.0 since I used WrapMethod to move everything instead of the current implementation [ WrapOperation ] which stacks mixins and only moves the crosshair. The whole refactor is for compat with OK Zoomer and any other mods that might depend on that method being vanilla.<br/>Many such cases of mods now incompatible. Hence the refactor

This mod doesn't actually affect how the crosshair is drawn, so it's still centered with just the WrapOp. CCC compat just changes where the corners are drawn. Users of BCI *can* just change the offset themselves, but it works better like this with resizing and not appearing broken out of the box

---

<details>
<summary>MixinInGameHud.java</summary>
<br/>

```java
package net.uokik.bettercrosshairindicator.client.mixin;

import ...

// Default priority is 1000, so CCC mixin is 1050
@Mixin(Hud.class)
public class MixinInGameHud {
   private static final Identifier CROSSHAIR_TEXTURE = Identifier.withDefaultNamespace("hud/crosshair");
   private static final int WHITE = -1;
   @Shadow @Final private Minecraft minecraft;
   
   @Inject(method = "extractCrosshair", at = @At("HEAD"), cancellable = true)
   private void bettercrosshairindicator$renderTintedCrosshair(GuiGraphicsExtractor context, CallbackInfo ci) {
      CrosshairConfig config = CrosshairConfig.getInstance();
      boolean isConfigOpen = this.minecraft.gui.screen() instanceof CrosshairConfigScreen;
      if (this.shouldHandleCrosshair(isConfigOpen)) {
         if (config.isTintTexturePackCrosshair()) {
            ci.cancel();
            this.drawTintedTexturePackCrosshair(context, !isConfigOpen && !this.isTargetingPlayer() ? -1 : config.getColorARGB());
         }
      }
   }

   // WET [Write Everything Twice] Code: Final Boss
   @Inject(method = "extractCrosshair", at = @At("TAIL"))
   private void bettercrosshairindicator$renderCornerOverlay(GuiGraphicsExtractor context, CallbackInfo ci) {
      boolean isConfigOpen = this.minecraft.gui.screen() instanceof CrosshairConfigScreen;
      if (this.shouldHandleCrosshair(isConfigOpen)) {
         CrosshairConfig config = CrosshairConfig.getInstance();
         if (!config.isTintTexturePackCrosshair()) {
            if (isConfigOpen || this.isTargetingPlayer()) {
               int size = config.getSize();
               int color = config.getColorARGB();
               int w = context.guiWidth();
               int h = context.guiHeight();
               int centerX = (w - 1) / 2;
               int centerY = (h - 1) / 2;
               int gap = size;
               int minGap = 2;
               int maxLen = 3;
               int len = Math.min(maxLen, gap - minGap + 1);
               len = Math.max(len, 1);
               this.drawCorner(
                  context,
                  centerX,
                  centerY,
                  -gap,
                  -gap,
                  len,
                  1,
                  1,
                  color,
                  config.isOffsetsEnabled() ? config.getTopLeftOffsetX() : 0,
                  config.isOffsetsEnabled() ? config.getTopLeftOffsetY() : 0
               );
               this.drawCorner(
                  context,
                  centerX,
                  centerY,
                  gap,
                  -gap,
                  len,
                  -1,
                  1,
                  color,
                  config.isOffsetsEnabled() ? config.getTopRightOffsetX() : 0,
                  config.isOffsetsEnabled() ? config.getTopRightOffsetY() : 0
               );
               this.drawCorner(
                  context,
                  centerX,
                  centerY,
                  -gap,
                  gap,
                  len,
                  1,
                  -1,
                  color,
                  config.isOffsetsEnabled() ? config.getBottomLeftOffsetX() : 0,
                  config.isOffsetsEnabled() ? config.getBottomLeftOffsetY() : 0
               );
               this.drawCorner(
                  context,
                  centerX,
                  centerY,
                  gap,
                  gap,
                  len,
                  -1,
                  -1,
                  color,
                  config.isOffsetsEnabled() ? config.getBottomRightOffsetX() : 0,
                  config.isOffsetsEnabled() ? config.getBottomRightOffsetY() : 0
               );
            }
         }
      }
   }

   private boolean shouldHandleCrosshair(boolean isConfigOpen) {
      return isConfigOpen || this.minecraft.gui.screen() == null;
   }

   private boolean isTargetingPlayer() {
      HitResult hitResult = this.minecraft.hitResult;
      if (hitResult != null && hitResult.getType() == Type.ENTITY) {
         EntityHitResult entityHit = (EntityHitResult)hitResult;
         Entity targetEntity = entityHit.getEntity();
         return targetEntity instanceof Player;
      } else {
         return false;
      }
   }

   /*
   CCC just wraps here to call its own Centering.drawCentered method
    */
   private void drawTintedTexturePackCrosshair(GuiGraphicsExtractor context, int color) {
      int size = 15;
      int x = (context.guiWidth() - size) / 2;
      int y = (context.guiHeight() - size) / 2;
      context.blitSprite(GuiPipeline.TEXTURED, CROSSHAIR_TEXTURE, x, y, size, size, color);
   }
   
   private void drawCorner(
      GuiGraphicsExtractor ctx, int cx, int cy, int offX, int offY, int len, int dirX, int dirY, int color, int cornerOffsetX, int cornerOffsetY
   ) {
      int cornerX = cx + offX + cornerOffsetX;
      int cornerY = cy + offY + cornerOffsetY;

      for (int i = 0; i < len; i++) {
         int px = cornerX + dirX * i;
         ctx.fill(px, cornerY, px + 1, cornerY + 1, color);
      }

      for (int i = 0; i < len; i++) {
         int py = cornerY + dirY * i;
         ctx.fill(cornerX, py, cornerX + 1, py + 1, color);
      }
   }
}
```
</details>

---

It's G to open the config by the way. Took me a while to figure out xP

## Legal

Better Crosshair Indicator is shared under the [MIT License](https://github.com/uokik-mods/Better-Crosshair-Indicator/blob/main/LICENSE). The MIT License and its associated copyright notice are provided below in accordance with its requirements in redistribution.

> The MIT License (MIT)
> 
> Copyright (c) 2025 szokk
> 
> Permission is hereby granted, free of charge, to any person obtaining a copy
> of this software and associated documentation files (the "Software"), to deal
> in the Software without restriction, including without limitation the rights
> to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
> copies of the Software, and to permit persons to whom the Software is
> furnished to do so, subject to the following conditions:
> 
> The above copyright notice and this permission notice shall be included in
> all copies or substantial portions of the Software.
> 
> THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
> IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
> FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
> AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
> LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
> OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
> THE SOFTWARE.

Compatible Crosshair Centering, including this file, is distributed under the GNU General Public License, version 2 of the license [ `GPL-2.0-only` ]

A verbatim copy of the GNU General Public License, version 2, is available in the [LICENSE](https://raw.githubusercontent.com/AeshKit/CompatibleCrosshairCentering/main/LICENSE) file at the root of this project.