package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;

/**
 * The Aquamarine flower-garden title screen, loading flower and vanilla-menu skin. Settings only: lives on the
 * Settings page of the ClickGui.
 */
public final class MainMenu extends Module {
    public final BoolSetting menu = add(new BoolSetting("Custom main menu", true)
            .describe("The Aquamarine flower garden instead of the vanilla title screen"));
    public final BoolSetting loaders = add(new BoolSetting("Loading screens", true)
            .describe("The Aquamarine flower screen while resources and worlds load"));
    public final BoolSetting skin = add(new BoolSetting("Custom menus", true)
            .describe("Aquamarine buttons, sliders, fields, lists and type in options, worlds and servers"));

    private static MainMenu instance;

    public MainMenu() {
        super("MainMenu", "Flower-garden main menu, loading screens and Aquamarine menu skin", Category.CLIENT);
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

}
