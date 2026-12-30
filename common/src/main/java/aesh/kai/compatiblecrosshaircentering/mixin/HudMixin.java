package aesh.kai.compatiblecrosshaircentering.mixin;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = Hud.class)
public class HudMixin {

    @Unique
    private static final String BLITSPRITE_GENERAL =
            "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V";
    @Unique
    private static final String BLITSPRITE_TEXTURE_INFO =
            "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V";

    /*
    ORIGINAL:
    // ordinal = 0
    graphics.blitSprite(
            GuiPipeline.CROSSHAIR, CROSSHAIR_SPRITE,
            (graphics.guiWidth() - 15) / 2,
            (graphics.guiHeight() - 15) / 2,
            15,
            15
    );
    // Considering `int size = 15;` is written the line before, my mind boggles as to why they didn't use it here
     */
    @WrapOperation(
            method = "extractCrosshair",
            at = @At(value = "INVOKE", target = BLITSPRITE_GENERAL, ordinal = 0)
    )
    private void centerCrosshair(GuiGraphicsExtractor graphics, GuiPipeline guiPipeline, Identifier location,
                                 int x, int y, int width, int height,
                                 Operation<Void> original) {
        Centering.drawCrosshair(
                graphics,
                () -> original.call(graphics, guiPipeline, location, x, y, width, height)
        );
    }

    /*
    ONIGIRI:
    // orbital = 1
    if (renderMaxAttackIndicator) {
        graphics.blitSprite(GuiPipeline.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE, x, y, 16, 16);
    }
    // oral = 2
    else if (attackStrengthScale < 1.0F) {
        graphics.blitSprite(GuiPipeline.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE, x, y, 16, 4);
    }
     */
    @WrapOperation(
            method = "extractCrosshair",
            at = {
                    @At(value = "INVOKE", target = BLITSPRITE_GENERAL, ordinal = 1),
                    @At(value = "INVOKE", target = BLITSPRITE_GENERAL, ordinal = 2)
            }
    )
    private void centerIndicator(GuiGraphicsExtractor graphics, GuiPipeline guiPipeline, Identifier location,
                                 int x, int y, int width, int height,
                                 Operation<Void> original) {
        Centering.drawIndicatorCentered(
                graphics,
                () -> original.call(graphics, guiPipeline, location, x, y, width, height)
        );
    }

    /*
    ORIGAMI:
    else if (attackStrengthScale < 1.0F) {
        int progress = (int)(attackStrengthScale * 17.0F);
        graphics.blitSprite(GuiPipeline.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE, 16, 4, 0, 0, x, y, progress, 4);
    }
     */
    @WrapOperation(
            method = "extractCrosshair",
            at = @At(value = "INVOKE", target = BLITSPRITE_TEXTURE_INFO)
    )
    private void centerProgress(GuiGraphicsExtractor graphics, GuiPipeline guiPipeline, Identifier location,
                                int spriteWidth, int spriteHeight, int textureX, int textureY,
                                int x, int y, int width, int height,
                                Operation<Void> original) {
        Centering.drawIndicatorCentered(
                graphics,
                () -> original.call(graphics, guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height)
        );
    }
}