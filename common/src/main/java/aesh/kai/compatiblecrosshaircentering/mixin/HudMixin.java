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
        int vanillaX = (graphics.guiWidth() - CROSSHAIR_SIZE) / 2;

        drawCentered(
                graphics,
                CROSSHAIR_SIZE,
                vanillaX,
                () -> original.call(graphics, guiPipeline, location, x, y, width, height)
        );
    }

    @Unique
    private static void drawCentered(GuiGraphicsExtractor graphics, int spriteWidth, int vanillaX, Runnable draw) {
        Window window = Minecraft.getInstance().getWindow();
        float scale = (float)window.getGuiScale();

        float offsetX = centeredPosition(window.getWidth(), spriteWidth, scale) - vanillaX;

        int vanillaCrosshairY = (graphics.guiHeight() - CROSSHAIR_SIZE) / 2;
        float offsetY = centeredPosition(window.getHeight(), CROSSHAIR_SIZE, scale) - vanillaCrosshairY;

        graphics.pose().pushMatrix();
        graphics.pose().translate(offsetX, offsetY);
        try {
            draw.run();
        } finally {
            graphics.pose().popMatrix();
        }
    }

    @Unique
    private static float centeredPosition(int screenPixels, int size, float scale) {
        float startPixel = (float)Math.floor((screenPixels - size * scale) / 2);
        return startPixel / scale;
    }
}