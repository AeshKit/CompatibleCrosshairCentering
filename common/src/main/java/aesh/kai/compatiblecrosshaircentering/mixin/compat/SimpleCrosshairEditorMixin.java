package aesh.kai.compatiblecrosshaircentering.mixin.compat;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "com.astrolddd.firstt.client.CrosshairRenderer")
public class SimpleCrosshairEditorMixin {
    @WrapMethod(method = "render", require = 0)
    private static void center(GuiGraphicsExtractor graphics, Operation<Void> original) {
        Centering.drawCrosshair(graphics, () -> original.call(graphics));
    }
}