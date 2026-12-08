package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

/**
 * Material of the interface: liquid glass or plain blur, chosen separately for the menu and the
 * HUD, with the strength of each effect. Percentages scale the values of the current theme.
 */
public final class InterfaceModule extends Module {
    public static final String GLASS = "Жидкое стекло";
    public static final String BLUR = "Размытие";

    public final ModeSetting menu = add(new ModeSetting("Материал меню", GLASS, GLASS, BLUR));
    public final ModeSetting hud = add(new ModeSetting("Материал HUD", BLUR, BLUR, GLASS));
    public final NumberSetting blur = add(new NumberSetting("Сила размытия", 100, 0, 200, 5, "%"));
    public final NumberSetting refraction = add(new NumberSetting("Преломление", 100, 0, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting bevel = add(new NumberSetting("Ширина кромки", 100, 40, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting highlight = add(new NumberSetting("Блик", 100, 0, 200, 5, "%")
            .visibleWhen(this::anyGlass));

    public final aquamarine.aquamarine2.client.module.setting.BoolSetting coverAccent = add(
            new aquamarine.aquamarine2.client.module.setting.BoolSetting("Акцент по обложке трека", false)
                    .describe("Пока играет музыка, акцент темы берёт цвета обложки трека. Выключено — тема не "
                            + "меняется сама"));
    public final NumberSetting coverStrength = add(new NumberSetting("Сила акцента обложки", 85, 10, 100, 5, "%")
            .visibleWhen(coverAccent::enabled));
    public final aquamarine.aquamarine2.client.module.setting.BoolSetting coverOnlyPlaying = add(
            new aquamarine.aquamarine2.client.module.setting.BoolSetting("Только во время игры", true)
                    .describe("На паузе возвращается цвет темы").visibleWhen(coverAccent::enabled));

    /** Settings of the accent card (the rest is the material card). */
    public java.util.List<aquamarine.aquamarine2.client.module.setting.Setting<?>> accentSettings() {
        return java.util.List.of(coverAccent, coverStrength, coverOnlyPlaying);
    }

    public InterfaceModule() {
        super("Interface", "Материал меню и HUD", Category.CLIENT);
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
