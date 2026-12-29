package aesh.kai.compatiblecrosshaircentering.mixin.compat;

import aesh.kai.compatiblecrosshaircentering.compat.Scale;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.wjbaker.ccm.crosshair.rendering.CrosshairRenderManager")
public class CcmRenderManagerMixin {
    @Inject(method = "draw", at = @At("HEAD"), require = 0)
    private void center(CallbackInfo ci, @Local(argsOnly = true) GuiGraphicsExtractor graphics) {
        Window window = Minecraft.getInstance().getWindow();
        float guiScale = Scale.getGuiScale(window);
        graphics.pose().pushMatrix();
        graphics.pose().translate(
                (window.getWidth() / 2) / guiScale - window.getGuiScaledWidth() / 2,
                (window.getHeight() / 2) / guiScale - window.getGuiScaledHeight() / 2);
    }

    @Inject(method = "draw", at = @At("RETURN"), require = 0)
    private void restore(CallbackInfo ci, @Local(argsOnly = true) GuiGraphicsExtractor graphics) {
        graphics.pose().popMatrix();
    }

    @WrapOperation(
            method = "preTransformation",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/joml/Matrix3x2fStack;rotateLocal(F)Lorg/joml/Matrix3x2f;"
            ),
            require = 0
    )
    private Matrix3x2f keepOffsetUnrotated(Matrix3x2fStack matrices, float angle, Operation<Matrix3x2f> original) {
        float dx = matrices.m20(), dy = matrices.m21();
        matrices.translateLocal(-dx, -dy);
        original.call(matrices, angle);
        return matrices.translateLocal(dx, dy);
    }
}