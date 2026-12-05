package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.api.settings.NumberSetting;

/** Controls the live Gaussian world blur behind ClickGUI and HUD cards. */
public final class BlurModule extends Module {
    public final NumberSetting radius = new NumberSetting("Radius", 11f, 2f, 24f, 0.5f, "px");
    public final BooleanSetting hudCards = new BooleanSetting("Blur HUD Cards", true);

    public BlurModule() {
        super("Blur", Category.RENDER, "Separable Gaussian blur on ClickGUI backdrop and glass cards");
        addSetting(radius);
        addSetting(hudCards);
        enabled = true;
    }

    @Override
    public void onClientTick() {
        var ts = Aquamarine.get().themes().settings();
        ts.blur = enabled;
        ts.blurRadius = radius.getFloat();
        ts.hudBlur = hudCards.get();
    }

    @Override
    protected void onToggle(boolean enabled) {
        Aquamarine.get().themes().settings().blur = enabled;
    }
}
