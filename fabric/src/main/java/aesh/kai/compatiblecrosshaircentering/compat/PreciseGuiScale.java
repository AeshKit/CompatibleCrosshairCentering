package aesh.kai.compatiblecrosshaircentering.compat;

import com.scale.preciseguiscale.ScaleController;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;

public class PreciseGuiScale {
    public static float guiScale(Window window) {
        try {
            return (float)ScaleController.clamp(ScaleController.scaleFor(Minecraft.getInstance()));
        } catch(LinkageError e) {
            return window.getGuiScale();
        }
    }
}
