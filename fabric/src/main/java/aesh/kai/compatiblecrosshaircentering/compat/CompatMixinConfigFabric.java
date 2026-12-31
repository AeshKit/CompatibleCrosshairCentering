package aesh.kai.compatiblecrosshaircentering.compat;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.util.List;
import java.util.Set;

public class CompatMixinConfigFabric implements IMixinConfigPlugin {
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        // Compat mixins found in aesh.kai.compatiblecrosshaircentering.mixin
        if(mixinClassName.endsWith(".CrosshairAddonsMixin"))
            return doesClassExist("walksy.crosshairaddons.CrosshairCenter");
        if(mixinClassName.endsWith(".CustomCrosshairMixin"))
            return doesClassExist("dev.ranush.customcrosshair.render.CrosshairRenderer");
        if(mixinClassName.endsWith(".ShieldIndicatorMixin"))
            return doesClassExist("bluebird.shieldindicator.client.mixin.MixinInGameHud");
        if(mixinClassName.endsWith(".PolyCrosshairMixin"))
            return doesClassExist("org.polyfrost.crosshair.render.CrosshairRenderer");
        return true;
    }

    private boolean doesClassExist(String name) {
        try {
            MixinService.getService().getBytecodeProvider().getClassNode(name);
            return true;
        } catch(Exception _) {
            return false;
        }
    }

    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
