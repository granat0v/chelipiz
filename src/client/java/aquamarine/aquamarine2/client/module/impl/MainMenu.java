package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

/**
 * The Aquamarine main menu, the loading screens and the backdrop of the vanilla menus. Settings only: lives on the
 * Settings page of the ClickGui.
 */
public final class MainMenu extends Module {
    public final BoolSetting menu = add(new BoolSetting("Custom main menu", true)
            .describe("Our main menu instead of the vanilla title screen"));
    public final BoolSetting loaders = add(new BoolSetting("Loading screens", true)
            .describe("Resource loading, joining worlds and servers, saving"));
    public final BoolSetting backgrounds = add(new BoolSetting("Menu backgrounds", true)
            .describe("The dusty attic with the light of the window behind the vanilla menus"));
    public final BoolSetting skin = add(new BoolSetting("Custom menus", true)
            .describe("Our buttons, sliders, fields, lists and font in every other menu: options, worlds, servers"));
    public final BoolSetting hand = add(new BoolSetting("Hand with phone", true)
            .describe("The hand holding the phone in the main menu"));
    public final NumberSetting smoke = add(new NumberSetting("Haze", 100, 0, 150, 5, "%"));
    public final NumberSetting shafts = add(new NumberSetting("Light shafts", 100, 0, 150, 5, "%"));
    public final BoolSetting notifications = add(new BoolSetting("Phone notifications", true)
            .describe("Now and then something arrives on the phone").visibleWhen(hand::isEnabled));
    public final BoolSetting notificationSound = add(new BoolSetting("Notification sound", false)
            .visibleWhen(() -> hand.isEnabled() && notifications.isEnabled()));
    public final BoolSetting winter = add(new BoolSetting("Winter dress", true)
            .describe("Snow on the logo you can brush off with the cursor, a garland of lights and a Santa hat"));
    public final BoolSetting fullIntro = add(new BoolSetting("Intro every time", false)
            .describe("Play the whole intro after leaving a world too, not only at startup"));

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
