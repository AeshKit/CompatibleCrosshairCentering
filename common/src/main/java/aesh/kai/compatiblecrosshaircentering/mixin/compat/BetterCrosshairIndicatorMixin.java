
// INFOS
// https://github.com/AeshKit/CompatibleCrosshairCentering/blob/main/CompatIndex/info/BetterCrosshairIndicator.md

package aesh.kai.compatiblecrosshaircentering.mixin.compat;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(value = Hud.class, priority = 1050)
public class BetterCrosshairIndicatorMixin {

    @WrapMethod(method = "drawTintedTexturePackCrosshair", require = 0)
    private void centerTinted(GuiGraphicsExtractor graphics, int color, Operation<Void> original) {
        Centering.drawCentered(graphics, () -> original.call(graphics, color));
    }

    @WrapMethod(method = "drawCorner", require = 0)
    private void centerCorner(GuiGraphicsExtractor graphics, int cx, int cy, int offX, int offY,
                              int len, int dirX, int dirY, int color,
                              int cornerOffsetX, int cornerOffsetY,
                              Operation<Void> original) {
        Centering.drawCentered(graphics, () -> original.call(
                graphics, cx, cy, offX, offY, len, dirX, dirY, color, cornerOffsetX, cornerOffsetY));
    }
}