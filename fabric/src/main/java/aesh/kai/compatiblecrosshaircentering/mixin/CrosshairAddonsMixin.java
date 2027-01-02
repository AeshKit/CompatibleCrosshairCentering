package aesh.kai.compatiblecrosshaircentering.mixin;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import aesh.kai.compatiblecrosshaircentering.compat.Scale;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "walksy.crosshairaddons.CrosshairCenter")
public class CrosshairAddonsMixin {
    // Just for modpacks so it's always centered :3
    @ModifyReturnValue(method = "enabled", at = @At("RETURN"), require = 0)
    private static boolean ccc$disableTheirCentering(boolean original) {
        return false;
    }

    @ModifyReturnValue(method = "iconsShifted", at = @At("RETURN"), require = 0)
    private static boolean ccc$alwaysShiftIcons(boolean original) {
        return true;
    }

    @ModifyReturnValue(method = "offsetX", at = @At("RETURN"), require = 0)
    private static float ccc$offsetX(float original) {
        Window window = Minecraft.getInstance().getWindow();
        return Centering.offset(window.getWidth(), window.getGuiScaledWidth(), Scale.getGuiScale(window));
    }

    @ModifyReturnValue(method = "offsetY", at = @At("RETURN"), require = 0)
    private static float ccc$offsetY(float original) {
        Window window = Minecraft.getInstance().getWindow();
        return Centering.offset(window.getHeight(), window.getGuiScaledHeight(), Scale.getGuiScale(window));
    }
}