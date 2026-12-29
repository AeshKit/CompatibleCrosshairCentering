package aesh.kai.compatiblecrosshaircentering.compat;

public final class Centering {
    private Centering() {}

    // same as in common HudMixin
    public static float offset(int screenPixels, int guiSize, float scale) {
        float start = (float)Math.floor((screenPixels - 15 * scale) / 2F) / scale;
        return start - (guiSize - 15) / 2;
    }
}