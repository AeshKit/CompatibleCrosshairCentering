
// INFOS
// https://github.com/AeshKit/CompatibleCrosshairCentering/blob/main/CompatIndex/info/CrosshairIndicator.md

package aesh.kai.compatiblecrosshaircentering.mixin.compat;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

@Pseudo
@Mixin(GuiGraphicsExtractor.class)
public class CrosshairIndicatorMixin {
    @Unique
    private static final Identifier compatible_Crosshair_Centering$ID =
            Identifier.fromNamespaceAndPath("crosshairindicator", "crosshair");

    @WrapMethod(method = "blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V")
    private void centerIndicator(GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, Operation<Void> original) {
        if(!compatible_Crosshair_Centering$ID.equals(location)) {
            original.call(guiPipeline, location, x, y, width, height);
            return;
        }

        Centering.drawCentered(
                (GuiGraphicsExtractor) (Object)this,
                () -> original.call(guiPipeline, location, x, y, width, height)
        );
    }
}
