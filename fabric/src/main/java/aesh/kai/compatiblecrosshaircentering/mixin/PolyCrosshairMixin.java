package aesh.kai.compatiblecrosshaircentering.mixin;

import aesh.kai.compatiblecrosshaircentering.compat.Centering;
import aesh.kai.compatiblecrosshaircentering.compat.Scale;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

import static aesh.kai.compatiblecrosshaircentering.Constants.CROSSHAIR_SIZE;

@Pseudo
@Mixin(targets = "org.polyfrost.crosshair.render.CrosshairRenderer")
public class PolyCrosshairMixin {
    @Unique
    private boolean compatible_Crosshair_Centering$drawingVanilla;

    /*
    ORIGINAL:
    private fun drawVanilla(graphics: GuiGraphicsExtractor, vanillaVisible: Boolean): Boolean {
        val options = ModConfig.vanilla
        if (!visible(options.showInThirdPerson, options.visibleInSpectator, vanillaVisible)) return false
        drawVanillaAt(graphics, WINDOW_CENTER, WINDOW_CENTER)
        return true
    }

    // This has to be one of the ways you could do this
     */
    @WrapMethod(method = "drawVanilla", require = 0)
    private boolean markVanilla(GuiGraphicsExtractor graphics, boolean vanillaVisible, Operation<Boolean> original) {
        compatible_Crosshair_Centering$drawingVanilla = true;
        try {
            return original.call(graphics, vanillaVisible);
        } finally {
            compatible_Crosshair_Centering$drawingVanilla = false;
        }
    }

    /*
    ORGASM:
    private fun centered(screenPixels: Int, size: Float): Float {
        val guiScale = guiScale()
        return (floor((screenPixels - size * guiScale) / 2) / guiScale).toFloat()
    }

    // That's right we check that boolean we alter twice every frame, every frame.
    // I don't give a damn about your "framerate" you decided to use a Poly mod. I don't even believe in "resource usage" any unused resource is a resource wasted
     */
    @WrapMethod(method = "centered(IF)F", require = 0)
    private float centerVanilla(int screenPixels, float size, Operation<Float> original) {
        if(!compatible_Crosshair_Centering$drawingVanilla) {
            return original.call(screenPixels, size);
        }
        final float guiScale = Scale.getGuiScale(Minecraft.getInstance().getWindow());
        final float spriteScale = size * guiScale / CROSSHAIR_SIZE;

        final float screenStart = Centering.centeredPosition(screenPixels, CROSSHAIR_SIZE, spriteScale) * spriteScale;
        return screenStart / guiScale;
    }
}