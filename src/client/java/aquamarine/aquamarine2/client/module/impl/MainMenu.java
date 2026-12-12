package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

/**
 * The Aquamarine main menu: the night garden with its intro, the loading screens and the backdrop of the
 * vanilla menus. Settings only: lives on the Settings page of the ClickGui.
 */
public final class MainMenu extends Module {
    public final BoolSetting menu = add(new BoolSetting("Custom main menu", true)
            .describe("Our main menu instead of the vanilla title screen"));
    public final BoolSetting loaders = add(new BoolSetting("Loading screens", true)
            .describe("Resource loading, joining worlds and servers, saving"));
    public final BoolSetting backgrounds = add(new BoolSetting("Menu backgrounds", true)
            .describe("The night garden behind the vanilla menus: options, worlds, servers"));
    public final BoolSetting skin = add(new BoolSetting("Custom menus", true)
            .describe("Our buttons, sliders, fields, lists and font in every other menu: options, worlds, servers"));
    public final BoolSetting fullIntro = add(new BoolSetting("Intro every time", false)
            .describe("Play the whole intro after leaving a world too, not only at startup"));
    public final NumberSetting wind = add(new NumberSetting("Wind", 100, 0, 150, 5, "%")
            .describe("How hard the wind blows over the meadow"));
    public final BoolSetting notes = add(new BoolSetting("Notes", true)
            .describe("Musical notes fly out of the flowers you click"));

    private static MainMenu instance;

    public MainMenu() {
        super("MainMenu", "Main menu, loading screens and menu backgrounds", Category.CLIENT);
        instance = this;
    }

    @Override
    public boolean isSettingsOnly() {
        return true;
    }

    public static MainMenu get() {
        if (instance == null) {
            instance = ModuleManager.get(MainMenu.class);
        }
        return instance;
    }

    public static boolean menuOn() {
        MainMenu m = get();
        return m != null && m.menu.isEnabled();
    }

    public static boolean loadersOn() {
        MainMenu m = get();
        return m != null && m.loaders.isEnabled();
    }

    public static boolean skinOn() {
        MainMenu m = get();
        return m != null && m.skin.isEnabled();
    }

    public static boolean backgroundsOn() {
        MainMenu m = get();
        return m != null && m.backgrounds.isEnabled();
    }

    public static float windScale() {
        MainMenu m = get();
        return m == null ? 1f : m.wind.getFloat() / 100f;
    }

    public static boolean notesOn() {
        MainMenu m = get();
        return m == null || m.notes.isEnabled();
    }
}
