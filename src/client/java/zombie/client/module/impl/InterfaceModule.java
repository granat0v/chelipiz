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
    public static final String GLASS = "Жидкое стекло";
    public static final String BLUR = "Размытие";

    /** Overall size of the whole interface: everything is laid out on a 960x540 logical screen. */
    public final NumberSetting scale = add(new NumberSetting("Interface scale", 100, 60, 160, 5, "%")
            .describe("Размер всего интерфейса клиента: ClickGUI, HUD, модалок и уведомлений. "
                    + "100% — обычный, меньше — компактнее (видно больше), больше — крупнее"));
    public final ModeSetting menu = add(new ModeSetting("Материал меню", GLASS, GLASS, BLUR));
    public final ModeSetting hud = add(new ModeSetting("Материал HUD", GLASS, GLASS, BLUR));
    public final NumberSetting blur = add(new NumberSetting("Сила размытия", 100, 0, 200, 5, "%"));
    public final NumberSetting refraction = add(new NumberSetting("Преломление", 55, 0, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting bevel = add(new NumberSetting("Ширина кромки", 70, 40, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting borderAlpha = add(new NumberSetting("Светлая кромка", 8, 0, 32, 1, "%"));
    public final NumberSetting highlight = add(new NumberSetting("Блик кромки", 60, 0, 200, 5, "%")
            .visibleWhen(this::anyGlass));
    public final NumberSetting smoke = add(new NumberSetting("Плотность дымки", 14, 0, 88, 2, "%")
            .describe("Дополнительная матовая дымка поверх жидкого стекла меню и HUD"));

    public final BoolSetting coverAccent = add(
            new BoolSetting("Акцент по обложке трека", false)
                    .describe("Пока играет музыка, акцент темы берёт цвета обложки трека. Выключено — тема не "
                            + "меняется сама"));
    public final NumberSetting coverStrength = add(new NumberSetting("Сила акцента обложки", 85, 10, 100, 5, "%")
            .visibleWhen(coverAccent::enabled));
    public final BoolSetting coverOnlyPlaying = add(
            new BoolSetting("Только во время игры", true)
                    .describe("На паузе возвращается цвет темы").visibleWhen(coverAccent::enabled));

    /** Liquid Glass & Blur shader settings (shown strictly in Settings -> Liquid Glass & Blur). */
    public List<Setting<?>> materialSettings() {
        return List.of(scale, menu, hud, blur, refraction, bevel, borderAlpha, highlight, smoke);
    }

    /** Theme cover-accent settings (shown strictly on the Themes page). */
    public List<Setting<?>> accentSettings() {
        return List.of(coverAccent, coverStrength, coverOnlyPlaying);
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
