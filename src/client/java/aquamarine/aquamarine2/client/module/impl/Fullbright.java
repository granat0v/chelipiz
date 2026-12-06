package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

/** Raises the brightness the lightmap is built with, far past the vanilla slider. */
public final class Fullbright extends Module {
    private final NumberSetting strength = add(new NumberSetting("Яркость", 100, 10, 100, 1, "%"));

    public Fullbright() {
        super("Fullbright", "Видно в пещерах и ночью без факелов", Category.VISUALS);
    }

    /** Gamma override, or NaN when the module is off. */
    public static double gamma() {
        Fullbright module = ModuleManager.get(Fullbright.class);
        return module.isEnabled() ? 1.0 + module.strength.get() * 0.15 : Double.NaN;
    }
}
