package aesh.kai.compatiblecrosshaircentering;

import aesh.kai.compatiblecrosshaircentering.compat.PreciseGuiScale;
import aesh.kai.compatiblecrosshaircentering.compat.Scale; // common
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class CompatibleCrosshairCentering implements ModInitializer {

    @Override
    public void onInitialize() {
        if(FabricLoader.getInstance().isModLoaded("precise-gui-scale")) {
            Scale.setSource(PreciseGuiScale::guiScale);
        }
    }
}
