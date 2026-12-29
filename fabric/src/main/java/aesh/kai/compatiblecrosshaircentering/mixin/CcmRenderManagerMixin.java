package aesh.kai.compatiblecrosshaircentering.mixin;

import aesh.kai.compatiblecrosshaircentering.compat.Scale;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.wjbaker.ccm.crosshair.rendering.CrosshairRenderManager")
public class CcmRenderManagerMixin {
    @Inject(method = "draw", at = @At("HEAD"), require = 0)
    private void compatible_Crosshair_Centering$center(CallbackInfo ci, @Local(argsOnly = true) GuiGraphicsExtractor graphics) {
        Window window = Minecraft.getInstance().getWindow();
        float guiScale = Scale.getGuiScale(window);
        graphics.pose().pushMatrix();
        graphics.pose().translate(
                (window.getWidth() / 2) / guiScale - window.getGuiScaledWidth() / 2,
                (window.getHeight() / 2) / guiScale - window.getGuiScaledHeight() / 2);
    }

    @Inject(method = "draw", at = @At("RETURN"), require = 0)
    private void ccc$restore(CallbackInfo ci, @Local(argsOnly = true) GuiGraphicsExtractor graphics) {
        graphics.pose().popMatrix();
    }
}