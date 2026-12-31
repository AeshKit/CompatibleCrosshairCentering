
// INFOS
// https://github.com/AeshKit/CompatibleCrosshairCentering/blob/main/CompatIndex/info/CustomCrosshair.md

package aesh.kai.compatiblecrosshaircentering.mixin;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import aesh.kai.compatiblecrosshaircentering.compat.Scale;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Pseudo
@Mixin(targets = "dev.ranush.customcrosshair.render.CrosshairRenderer")
public class CustomCrosshairMixin {
    @Unique
    private static final String DRAW =
            "Ldev/ranush/customcrosshair/render/CrosshairRenderer;draw(Ldev/ranush/customcrosshair/render/Canvas;Ldev/ranush/customcrosshair/config/CrosshairConfig;ZZFFF)V";

    @ModifyArg(
            method = "renderHud",
            at = @At(
                value = "INVOKE",
                target = DRAW
            ),
            index = 4,
            require = 0
    )
    private static float compatible_Crosshair_Centering$replaceX(float x) {
        Window window = Minecraft.getInstance().getWindow();
        return x + Centering.offset(window.getWidth(), window.getGuiScaledWidth(), Scale.getGuiScale(window));
    }

    @ModifyArg(
            method = "renderHud",
            at = @At(
                    value = "INVOKE",
                    target = DRAW
            ),
            index = 5,
            require = 0
    )
    private static float compatible_Crosshair_Centering$replaceY(float y) {
        Window window = Minecraft.getInstance().getWindow();
        return y + Centering.offset(window.getHeight(), window.getGuiScaledHeight(), Scale.getGuiScale(window));
    }
}
