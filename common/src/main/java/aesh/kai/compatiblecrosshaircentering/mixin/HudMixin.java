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
        final int vanillaX = (graphics.guiWidth() - CROSSHAIR_SIZE) / 2;

        compatible_Crosshair_Centering$drawCentered(
                graphics,
                CROSSHAIR_SIZE,
                vanillaX,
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
        compatible_Crosshair_Centering$drawCentered(
                graphics,
                INDICATOR_WIDTH,
                compatible_Crosshair_Centering$vanillaIndicatorX(graphics),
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
        compatible_Crosshair_Centering$drawCentered(
                graphics,
                INDICATOR_WIDTH,
                compatible_Crosshair_Centering$vanillaIndicatorX(graphics),
                () -> original.call(graphics, guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height)
        );
    }

    @Unique
    private static void compatible_Crosshair_Centering$drawCentered(GuiGraphicsExtractor graphics, int spriteWidth, int vanillaX, Runnable draw) {
        final Window window = Minecraft.getInstance().getWindow();
        /*
        // Compat for https://github.com/lerith2w/precise-gui-scale
        // I assume it still works as it did 6 months ago. They haven't been updating their repo though
        @Inject(method = "getGuiScale", at = @At("HEAD"), cancellable = true)
        private void preciseGuiScale$getGuiScale(CallbackInfoReturnable<Integer> cir) {
            cir.setReturnValue(ScaleController.integerScaleFor(Minecraft.getInstance()));
        }
        // in ScaleController:
        public static int integerScaleFor(Minecraft client) {
            return Math.max(1, (int) Math.round(scaleFor(client)));
        }
        // This mod doesn't center the crosshair though, so uhh, it's still approximal
        // With testing though, it looks better with this mod, so I guess I'm the world's best developer or smth
         */
        final float guiScale = (float)window.getGuiScale();

        final float deltaX = compatible_Crosshair_Centering$centeredPosition(window.getWidth(), spriteWidth, guiScale) - vanillaX;

        final int vanillaCrosshairY = (graphics.guiHeight() - CROSSHAIR_SIZE) / 2;
        final float deltaY = compatible_Crosshair_Centering$centeredPosition(window.getHeight(), CROSSHAIR_SIZE, guiScale) - vanillaCrosshairY;

        graphics.pose().pushMatrix();
        graphics.pose().translate(deltaX, deltaY);
        try {
            draw.run();
        } finally {
            graphics.pose().popMatrix();
        }
    }

    /*
    OREGANO:
    int x = graphics.guiWidth() / 2 - 8;
    // 8 changed to width / 2 for maintainability
     */
    @Unique
    private static int compatible_Crosshair_Centering$vanillaIndicatorX(GuiGraphicsExtractor graphics) {
        return graphics.guiWidth() / 2 - INDICATOR_WIDTH / 2;
    }

    @Unique
    private static float compatible_Crosshair_Centering$centeredPosition(int screenPixels, int size, float guiScale) {
        final float startPixel = (float)Math.floor((screenPixels - size * guiScale) / 2F);
        return startPixel / guiScale;
    }
}