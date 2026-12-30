package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.Setting;

import java.util.List;

/**
 * Shader material settings for Liquid Glass and backdrop Blur, shared cleanly across ClickGui and
 * HUD with zero duplicate controls in other sections. Track-cover accent settings remain stored here
 * for config compatibility, while being displayed solely on the Themes page.
 */
public final class InterfaceModule extends Module {
    public static final String GLASS = "Liquid glass";
    public static final String BLUR = "Blur";

    public final ModeSetting menu = add(new ModeSetting("Menu material", GLASS, GLASS, BLUR));
    public final ModeSetting hud = add(new ModeSetting("HUD material", GLASS, GLASS, BLUR));
    public final NumberSetting blur = add(new NumberSetting("Blur strength", 100, 0, 200, 5, "%"));
    public final NumberSetting refraction = add(new NumberSetting("Refraction", 55, 0, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting bevel = add(new NumberSetting("Bevel width", 70, 40, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting borderAlpha = add(new NumberSetting("Light rim", 8, 0, 32, 1, "%"));
    public final NumberSetting highlight = add(new NumberSetting("Rim highlight", 60, 0, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting smoke = add(new NumberSetting("Smoke density", 14, 0, 88, 2, "%")
            .describe("Extra matte smoke over the menu and HUD glass"));

    public final BoolSetting coverAccent = add(
            new BoolSetting("Cover accent", false)
                    .describe("While music plays the theme accent takes the colours of the cover art. "
                            + "Off means the theme never changes by itself"));
    public final NumberSetting coverStrength = add(new NumberSetting("Cover accent strength", 85, 10, 100, 5, "%")
            .visibleWhen(coverAccent::enabled));
    public final BoolSetting coverOnlyPlaying = add(
            new BoolSetting("While playing only", true)
                    .describe("On pause the theme colour comes back").visibleWhen(coverAccent::enabled));

    /** Liquid Glass & Blur shader settings (shown strictly in Settings -> Liquid Glass & Blur). */
    public List<Setting<?>> materialSettings() {
        return List.of(menu, hud, blur, refraction, bevel, borderAlpha, highlight, smoke);
    }

    /** Theme cover-accent settings (shown strictly on the Themes page). */
    public List<Setting<?>> accentSettings() {
        return List.of(coverAccent, coverStrength, coverOnlyPlaying);
    }

    public InterfaceModule() {
        super("Interface", "Menu and HUD material", Category.CLIENT);
    }

    private boolean anyGlass() {
        return menu.is(GLASS) || hud.is(GLASS);
    }

    @Override
    public boolean isSettingsOnly() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public void toggle() {
    }
}
