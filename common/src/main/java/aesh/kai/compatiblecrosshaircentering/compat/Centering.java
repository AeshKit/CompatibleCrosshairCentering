package aesh.kai.compatiblecrosshaircentering.compat;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import static aesh.kai.compatiblecrosshaircentering.Constants.CROSSHAIR_SIZE;
import static aesh.kai.compatiblecrosshaircentering.Constants.INDICATOR_WIDTH;

public final class Centering {
    private Centering() {}

    public static float offset(int screenPixels, int guiSize, float scale) {
        float start = (float)Math.floor((screenPixels - 15 * scale) / 2F) / scale;
        return start - (guiSize - 15) / 2;
    }

    public static float position(int screenPixels, float guiScale) {
        return (float) Math.floor((screenPixels - CROSSHAIR_SIZE * guiScale) / 2F) / guiScale;
    }

    public static void drawCrosshair(GuiGraphicsExtractor graphics, Runnable draw) {
        final Window window = Minecraft.getInstance().getWindow();
        final float guiScale = Scale.getGuiScale(window);

        final float dx = offset(window.getWidth(), graphics.guiWidth(), guiScale);
        final float dy = offset(window.getHeight(), graphics.guiHeight(), guiScale);

        graphics.pose().pushMatrix();
        graphics.pose().translate(dx, dy);
        try {
            draw.run();
        } finally {
            graphics.pose().popMatrix();
        }
    }

    public static void drawIndicatorCentered(GuiGraphicsExtractor graphics, Runnable draw) {
        final Window window = Minecraft.getInstance().getWindow();
        final float guiScale = Scale.getGuiScale(window);

        float crosshairDx = offset(window.getWidth(), graphics.guiWidth(), guiScale);
        float indicatorDx =
                centeredPosition(window.getWidth(), INDICATOR_WIDTH, guiScale)
                        - vanillaIndicatorX(graphics);

        graphics.pose().pushMatrix();
        graphics.pose().translate(indicatorDx - crosshairDx, 0);
        try {
            draw.run();
        } finally {
            graphics.pose().popMatrix();
        }
    }

    /*
    OREGANO:
    int x = graphics.guiWidth() / 2 - 8;
    // 8 changed to width / 2 for maintainability
     */
    public static int vanillaIndicatorX(GuiGraphicsExtractor graphics) {
        return graphics.guiWidth() / 2 - INDICATOR_WIDTH / 2;
    }

    public static float centeredPosition(int screenPixels, int size, float guiScale) {
        final float startPixel = (float)Math.floor((screenPixels - size * guiScale) / 2F);
        return startPixel / guiScale;
    }
}