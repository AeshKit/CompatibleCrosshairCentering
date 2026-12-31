## [CustomCrosshair](https://modrinth.com/mod/customcrosshairs)

Version [1.1.1-26.4](https://modrinth.com/mod/customcrosshairs/version/1.1.1-26.4)

---

<details>
<summary>GuiMixin.java [ Hud.class ]</summary>
<br>

```java
package dev.ranush.customcrosshair.mixin;

import ...

// priority 1000
@Mixin(Hud.class)
public class GuiMixin {
    
    // Calls renderHud on the first blitSprite
   @WrapOperation(
      method = "extractCrosshair",
      at = @At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )
   )
   private void customcrosshair$replaceSprite(
      GuiGraphicsExtractor graphics, GuiPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original
   ) {
      if (CustomCrosshairMod.CONFIG.enabled) {
         CrosshairRenderer.renderHud(new Canvas(graphics));
      } else {
         original.call(new Object[]{graphics, pipeline, sprite, x, y, width, height});
      }
   }

   @Inject(method = "extractCrosshair", at = @At("HEAD"))
   private void customcrosshair$drawWhereVanillaDoesNot(GuiGraphicsExtractor graphics, CallbackInfo ci) {
      CrosshairConfig cfg = CustomCrosshairMod.CONFIG;
      Minecraft client = Minecraft.getInstance();
      if (cfg.enabled && client.player != null && !client.player.isSpectator()) {
         boolean wanted = client.options.getCameraType().isFirstPerson()
            ? cfg.showInF3 && client.debugEntries.isCurrentlyEnabled(DebugScreenEntries.THREE_DIMENSIONAL_CROSSHAIR)
            : cfg.showInThirdPerson;
         if (wanted) {
            CrosshairRenderer.renderHud(new Canvas(graphics));
         }
      }
   }
}
```
</details>

<details>
<summary>CrosshairRenderer.java</summary>
<br/>

```java
package dev.ranush.customcrosshair.render;

import dev.ranush.customcrosshair.CustomCrosshairMod;
import dev.ranush.customcrosshair.config.CrosshairConfig;
import dev.ranush.customcrosshair.util.AttackFlashTracker;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;

public final class CrosshairRenderer {
   private static final int CANVAS = 15;
   private static final int PAD = 17;
   private static final boolean[] SHAPE = new boolean[225];
   private static final boolean[] OUTLINE = new boolean[289];

   private CrosshairRenderer() {
   }

   // CCC just modifies the x and y going into draw()
   public static void renderHud(Canvas canvas) {
      Minecraft client = Minecraft.getInstance();
      CrosshairConfig cfg = CustomCrosshairMod.CONFIG;
      if (client.player != null) {
         if (client.gui.screen() == null || cfg.showInGuis) {
            if (!cfg.hideOnRightClick || !client.options.keyUse.isDown()) {
               boolean onTarget = isLookingAtTarget(client, cfg);
               boolean flashing = cfg.attackFlash && AttackFlashTracker.isFlashing();
               float x = (canvas.width() - 15) / 2 + 7.5F + Math.round(cfg.offsetX);
               float y = (canvas.height() - 15) / 2 + 7.5F + Math.round(cfg.offsetY);
               draw(canvas, cfg, onTarget, flashing, x, y, 1.0F);
               // INDEX                              4  5
            }
         }
      }
   }

   public static void draw(Canvas canvas, CrosshairConfig cfg, boolean onTarget, boolean flashing, float x, float y, float zoom) {
      CrosshairConfig.applyMirror(cfg.useEntityShape && onTarget ? cfg.entityPixels : cfg.pixels, cfg.mirror, SHAPE);
      canvas.push(x, y, cfg.rotation, cfg.scale * zoom);
      canvas.push(-7.5F, -7.5F, 0.0F, 1.0F);
      if (cfg.showOutline) {
         buildOutline();
         drawRuns(canvas, OUTLINE, 17, -1, cfg.getColor(CrosshairConfig.ColorSlot.OUTLINE));
      }

      drawRuns(canvas, SHAPE, 15, 0, cfg.resolveColor(cfg.dynamicColor && onTarget, flashing));
      canvas.pop();
      canvas.pop();
   }

   private static void buildOutline() {
      Arrays.fill(OUTLINE, false);

      for (int row = 0; row < 15; row++) {
         for (int col = 0; col < 15; col++) {
            if (SHAPE[row * 15 + col]) {
               for (int dr = -1; dr <= 1; dr++) {
                  for (int dc = -1; dc <= 1; dc++) {
                     if (dr != 0 || dc != 0) {
                        int nr = row + dr;
                        int nc = col + dc;
                        boolean neighborOn = nr >= 0 && nr < 15 && nc >= 0 && nc < 15 && SHAPE[nr * 15 + nc];
                        if (!neighborOn) {
                           OUTLINE[(nr + 1) * 17 + nc + 1] = true;
                        }
                     }
                  }
               }
            }
         }
      }
   } // wow

   private static void drawRuns(Canvas canvas, boolean[] grid, int size, int origin, int color) {
      for (int row = 0; row < size; row++) {
         int base = row * size;
         int col = 0;

         while (col < size) {
            if (!grid[base + col]) {
               col++;
            } else {
               int start = col;

               while (col < size && grid[base + col]) {
                  col++;
               }

               canvas.fill(origin + start, origin + row, origin + col, origin + row + 1, color);
            }
         }
      }
   }

   private static boolean isLookingAtTarget(Minecraft client, CrosshairConfig cfg) {
      if (!(client.hitResult instanceof EntityHitResult hit)) {
         return false;
      } else {
         Entity target = hit.getEntity();
         return target != client.player && (!cfg.entityTargetPlayersOnly || target instanceof Player);
      }
   }
}
```
</details>

---

## Legal

CustomCrosshair is shared under the [MIT License](https://github.com/uokik-mods/Better-Crosshair-Indicator/blob/main/LICENSE). The MIT License and its associated copyright notice are provided below in accordance with its requirements in redistribution.

> MIT License
> 
> Copyright (c) 2026 Ranush
> 
> Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
> 
> The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
> 
> THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.

In the above copyright notice, the `<year>` and `<copyright holders>` sections are left unfilled, so the year in this copy has been filled out as the year of the release pertaining to this project, and the name filled as the username of the uploader on Modrinth.

Compatible Crosshair Centering, including this file, is distributed under the GNU General Public License, version 2 of the license [ `GPL-2.0-only` ]

A verbatim copy of the GNU General Public License, version 2, is available in the [LICENSE](https://raw.githubusercontent.com/AeshKit/CompatibleCrosshairCentering/main/LICENSE) file at the root of this project.