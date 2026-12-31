package aesh.kai.compatiblecrosshaircentering.mixin;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import aesh.kai.compatiblecrosshaircentering.compat.Scale;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class ShieldIndicatorMixin {
    @Unique
    private static final String BLITSPRITE_GENERAL =
            "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V";

    @Inject(
            method = "extractCrosshair",
            at = @At(value = "INVOKE", target = BLITSPRITE_GENERAL, ordinal = 0),
            order = 950
    )
    private void pushShieldOffset(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        Window window = Minecraft.getInstance().getWindow();
        float guiScale = Scale.getGuiScale(window);

        graphics.pose().pushMatrix();
        graphics.pose().translate(
                Centering.offset(window.getWidth(), graphics.guiWidth(), guiScale),
                Centering.offset(window.getHeight(), graphics.guiHeight(), guiScale)
        );
    }

    @Inject(
            method = "extractCrosshair",
            at = @At(value = "INVOKE", target = BLITSPRITE_GENERAL, ordinal = 0),
            order = 1050
    )
    private void popShieldOffset(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        graphics.pose().popMatrix();
    }
}