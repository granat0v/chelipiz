package aquamarine.aquamarine2.client.gui.theme;

import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.util.Color;

import java.util.ArrayList;
import java.util.List;

/**
 * Current theme + user overrides. The GUI theme page edits these live.
 */
public class ThemeManager {
    private static ThemeManager instance;

    /** The active preset. */
    public Theme preset;

    /** Live-edited copy shown in the GUI. */
    public Theme current;

    // Global overrides (settings page / theme page)
    public final Setting.Bool wavesEnabled = new Setting.Bool("Волны", true);
    public final Setting.Bool shadowEnabled = new Setting.Bool("Тень", true);
    public final Setting.Bool glowEnabled = new Setting.Bool("Свечение", true);
    public final Setting.DoubleS waveSpeed = new Setting.DoubleS("Скорость волн", 1.0, 0.0, 3.0);
    public final Setting.DoubleS waveAmplitude = new Setting.DoubleS("Амплитуда волн", 0.3, 0.0, 0.8);
    public final Setting.Int waveCount = new Setting.Int("Кол-во волн", 3, 1, 6);
    public final Setting.DoubleS waveAlpha = new Setting.DoubleS("Яркость волн", 0.55, 0.0, 1.5);
    public final Setting.DoubleS shadowAlpha = new Setting.DoubleS("Сила тени", 1.0, 0.0, 2.0);
    public final Setting.DoubleS shadowSigma = new Setting.DoubleS("Мягкость тени", 10, 2, 26);
    public final Setting.DoubleS shadowOffsetY = new Setting.DoubleS("Смещение тени", 6, -12, 20);
    public final Setting.DoubleS radius = new Setting.DoubleS("Скругление", 10, 0, 20);
    public final Setting.DoubleS bgAlpha = new Setting.DoubleS("Непрозрачность панелей", 1.0, 0.0, 1.0);

    private final List<Runnable> listeners = new ArrayList<>();

    private ThemeManager() {}

    public static ThemeManager get() {
        if (instance == null) {
            instance = new ThemeManager();
            aquamarine.aquamarine2.client.gui.theme.Themes.init();
            instance.applyPreset(Themes.byId("aquamarine"));
        }
        return instance;
    }

    public void applyPreset(Theme preset) {
        this.preset = preset;
        this.current = preset.copy(preset.id, preset.title);
        notifyListeners();
    }

    /** Rebuilds the current theme from the preset + overrides. */
    public void refreshOverrides() {
        Theme base = preset.copy(preset.id, preset.title);

        base.waves(
            wavesEnabled.value ? waveCount.value : 0,
            waveSpeed.value.floatValue(),
            waveAmplitude.value.floatValue(),
            waveAlpha.value.floatValue()
        );
        base.shadow(shadowEnabled.value,
            (float) (preset.shadowAlpha * shadowAlpha.value),
            shadowSigma.value.floatValue(),
            preset.shadowOffsetX,
            shadowOffsetY.value.floatValue());
        base.glow(glowEnabled.value, preset.glowIntensity);
        base.shade(
            (float) (preset.bgAlpha * bgAlpha.value),
            (float) (preset.bgHeaderAlpha * bgAlpha.value),
            preset.borderAlpha,
            radius.value.floatValue()
        );

        this.current = base;
        notifyListeners();
    }

    public void notifyListeners() {
        for (Runnable r : listeners) r.run();
    }

    public void onThemeChange(Runnable r) {
        listeners.add(r);
    }

    // Convenience accessors used everywhere
    public static Color accent() {
        return get().current.accent;
    }
}
