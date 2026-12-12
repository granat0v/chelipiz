package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;

/**
 * The procedural 3D Aquamarine title menu, loading screens and generated backgrounds of vanilla menus. Settings only:
 * lives on the Settings page of the ClickGui.
 */
public final class MainMenu extends Module {
    public final BoolSetting menu = add(new BoolSetting("Custom main menu", true)
            .describe("Procedural 3D crystal-garden title screen with centered beveled controls"));
    public final BoolSetting loaders = add(new BoolSetting("Loading screens", true)
            .describe("Procedural 3D crystal loading screen for resources, worlds and servers"));
    public final BoolSetting backgrounds = add(new BoolSetting("Menu backgrounds", true)
            .describe("Generated aurora and 3D crystal flora behind vanilla title menus"));
    public final BoolSetting skin = add(new BoolSetting("Custom menus", true)
            .describe("Aquamarine buttons, sliders, fields, lists and type in vanilla menus and their subpages"));
    public final BoolSetting fullIntro = add(new BoolSetting("Intro every time", false)
            .describe("Replay the first-entry flower sequence whenever the title screen opens"));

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
}
