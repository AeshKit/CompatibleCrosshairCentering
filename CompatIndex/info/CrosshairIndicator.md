## [Crosshair Indicator](https://modrinth.com/mod/crosshair-indicator/versions)

Version [1.0.3+26.4.x](https://modrinth.com/mod/crosshair-indicator/version/CDZIrCYb)

No source. Creative Commons License though so we chillin'

---

<details>
<summary>MixinInGameHud.java</summary>
<br/>

```java
// dog :3
package dog.crosshairindicator.mixin;

import ...

@Mixin(Hud.class)
public class MixinInGameHud {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Unique
   Identifier CUSTOM_CROSSHAIR = Identifier.fromNamespaceAndPath("crosshairindicator", "crosshair");

   /*
   To my utter dismay, they call blitSprite directly in the mixin
   
   The compat mixin therefore goes to GuiGraphicsExtractor to change blitSprite directly
   [ Just checks if it's from this mod and if so, calls drawCentered ]
   Might be a better way to do it, but if there is then that's a way I don't know about yet
    */
   @Inject(method = "extractCrosshair", at = @At("TAIL"))
   private void drawCrosshair(GuiGraphicsExtractor context, CallbackInfo ci) {
      if (this.minecraft.crosshairPickEntity instanceof Player) {
         int scaledWidth = 15;
         int scaledHeight = 15;
         context.blitSprite(
            GuiPipeline.CROSSHAIR,
            this.CUSTOM_CROSSHAIR,
            (context.guiWidth() - scaledWidth) / 2,
            (context.guiHeight() - scaledHeight) / 2,
            scaledWidth,
            scaledHeight
         );
      }
   }
}
```
</details>