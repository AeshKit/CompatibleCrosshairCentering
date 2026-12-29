package aesh.kai.compatiblecrosshaircentering.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Hud.class)
public class HudMixin {
    @Unique
    private static final int CROSSHAIR_SIZE = 15;
    @Unique
    private static final int INDICATOR_WIDTH = 16;

    /*
    ORIGINAL:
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
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V",
                    ordinal = 0
            )
    )
    private void centerCrosshair(GuiGraphicsExtractor graphics, GuiPipeline guiPipeline, Identifier location,
                                 int x, int y, int width, int height,
                                 Operation<Void> original) {
        final int vanillaX = (graphics.guiWidth() - CROSSHAIR_SIZE) / 2;

        drawCentered(
                graphics,
                CROSSHAIR_SIZE,
                vanillaX,
                () -> original.call(graphics, guiPipeline, location, x, y, width, height)
        );
    }

    /*
    ONIGIRI:
    // ordinal = 1
    if (renderMaxAttackIndicator) {
        graphics.blitSprite(GuiPipeline.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE, x, y, 16, 16);
    }
    // oridinal = 2
    else if (attackStrengthScale < 1.0F) {
        graphics.blitSprite(GuiPipeline.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE, x, y, 16, 4);
    }
     */
    @WrapOperation(
            method = "extractCrosshair",
            at = {
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V",
                            ordinal = 1
                    ),
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V",
                            ordinal = 2
                    )
            }
    )
    private void centerIndicator(GuiGraphicsExtractor graphics, GuiPipeline guiPipeline, Identifier location,
                                 int x, int y, int width, int height,
                                 Operation<Void> original) {
        drawCentered(
                graphics,
                INDICATOR_WIDTH,
                vanillaIndicatorX(graphics),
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
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"
            )
    )
    private void centerProgress(GuiGraphicsExtractor graphics, GuiPipeline guiPipeline, Identifier location,
                                int spriteWidth, int spriteHeight, int textureX, int textureY,
                                int x, int y, int width, int height,
                                Operation<Void> original) {
        drawCentered(
                graphics,
                INDICATOR_WIDTH,
                vanillaIndicatorX(graphics),
                () -> original.call(graphics, guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height)
        );
    }

    /*
    OREGANO:
    int x = graphics.guiWidth() / 2 - 8;
    // 8 changed to width / 2 for mod compat
     */
    @Unique
    private static int vanillaIndicatorX(GuiGraphicsExtractor graphics) {
        return graphics.guiWidth() / 2 - INDICATOR_WIDTH / 2;
    }

    @Unique
    private static void drawCentered(GuiGraphicsExtractor graphics, int spriteWidth, int vanillaX, Runnable draw) {
        final Window window = Minecraft.getInstance().getWindow();
        final float guiScale = (float)window.getGuiScale();

        final float deltaX = centeredPosition(window.getWidth(), spriteWidth, guiScale) - vanillaX;

        final int vanillaCrosshairY = (graphics.guiHeight() - CROSSHAIR_SIZE) / 2;
        final float deltaY = centeredPosition(window.getHeight(), CROSSHAIR_SIZE, guiScale) - vanillaCrosshairY;

        graphics.pose().pushMatrix();
        graphics.pose().translate(deltaX, deltaY);
        try {
            draw.run();
        } finally {
            graphics.pose().popMatrix();
        }
    }

    @Unique
    private static float centeredPosition(int screenPixels, int size, float scale) {
        final float startPixel = (float)Math.floor((screenPixels - size * scale) / 2);
        return startPixel / scale;
    }
}