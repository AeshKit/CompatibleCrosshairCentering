package aesh.kai.compatiblecrosshaircentering.mixin.compat;

import aesh.kai.compatiblecrosshaircentering.compat.Scale;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// CCM [ https://modrinth.com/mod/custom-crosshair-mod ]
@Pseudo
@Mixin(targets = "com.wjbaker.ccm.crosshair.styles.VanillaStyle")
public class CcmVanillaStyleMixin {
    @Inject(method = "draw", at = @At("HEAD"), require = 0)
    private void center(CallbackInfo ci, @Local(argsOnly = true) GuiGraphicsExtractor graphics) {
        Window window = Minecraft.getInstance().getWindow();
        float guiScale = Scale.getGuiScale(window);
        graphics.pose().pushMatrix();
        graphics.pose().translate(
                compatible_Crosshair_Centering$offset(window.getWidth(), guiScale),
                compatible_Crosshair_Centering$offset(window.getHeight(), guiScale)
        );
    }

    @Inject(method = "draw", at = @At("RETURN"), require = 0)
    private void ccc$restore(CallbackInfo ci, @Local(argsOnly = true) GuiGraphicsExtractor graphics) {
        graphics.pose().popMatrix();
    }

    @Unique
    private static float compatible_Crosshair_Centering$offset(int pixels, float s) {
        return ((float)Math.floor((pixels - 15 * s) / 2F) - pixels / 2) / s + 15 / 2;
    }
}