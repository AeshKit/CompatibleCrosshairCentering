package aesh.kai.compatiblecrosshaircentering.compat;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.util.ToFloatFunction;

public final class Scale {
    private static ToFloatFunction<Window> source = Window::getGuiScale;

    private Scale() {}

    public static void setSource(ToFloatFunction<Window> newSource) {
        source = newSource;
    }

    public static float getGuiScale(Window window) {
        return source.applyAsFloat(window);
    }
}