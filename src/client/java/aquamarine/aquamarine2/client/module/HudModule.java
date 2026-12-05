package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.NumberSetting;

/** Master controller for the on-screen HUD. */
public final class HudModule extends Module {
    public final NumberSetting margin = new NumberSetting("Edge Margin", 8f, 2f, 28f, 1f, "px");

    public HudModule() {
        super("HUD", Category.RENDER, "Master toggle and layout margin for all HUD elements");
        addSetting(margin);
        enabled = true;
    }
}
