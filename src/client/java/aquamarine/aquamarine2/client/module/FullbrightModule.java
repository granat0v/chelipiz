package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.NumberSetting;

/** Boosts world brightness cleanly via gamma override without potion icons. */
public final class FullbrightModule extends Module {
    public final NumberSetting strength = new NumberSetting("Brightness", 14f, 2f, 16f, 0.5f, "x");

    public FullbrightModule() {
        super("Fullbright", Category.RENDER, "Illuminates dark caves and night scenes cleanly");
        addSetting(strength);
        enabled = false;
    }
}
