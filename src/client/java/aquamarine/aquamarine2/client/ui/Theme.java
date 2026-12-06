package aquamarine.aquamarine2.client.ui;

import aquamarine.aquamarine2.client.ui.theme.ThemeColor;
import aquamarine.aquamarine2.client.ui.theme.ThemeParam;

import java.util.function.ToIntFunction;
import java.util.function.ToDoubleFunction;

/**
 * Colors of the interface as they appear on screen this frame. Values are published by the
 * theme manager (already blended while a theme transition runs); nothing else assigns them.
 */
public final class Theme {
    public static int accent;
    /** Second logo color: the wordmark gradient runs from {@link #accent} to this. */
    public static int ACCENT_2;
    /** Panel background color at the theme's opacity. */
    public static int PANEL_TINT;
    public static int SHADOW;
    public static int HAIRLINE;
    /** Recessed areas: the ClickGui content well and the dock. */
    public static int WELL;

    public static int SURFACE;
    public static int SURFACE_HOVER;
    public static int SURFACE_ACTIVE;
    public static int CONTROL;
    public static int KNOB;
    /** Knob of a switch that is off: a calmer version of {@link #KNOB}. */
    public static int KNOB_OFF;
    public static int HIGHLIGHT;

    public static int TEXT;
    public static int TEXT_DIM;
    public static int TEXT_FAINT;
    public static int ON_ACCENT;
    /** Warnings in the HUD: low health, worn armor, ending effects. */
    public static int WARN;

    public static float OPACITY;
    public static float BLUR;
    public static float GLASS;
    public static float RADIUS;
    public static float CARD_RADIUS;
    public static boolean DARK = true;

    private Theme() {
    }

    public static void publish(ToIntFunction<ThemeColor> color, ToDoubleFunction<ThemeParam> param, boolean dark) {
        accent = color.applyAsInt(ThemeColor.ACCENT);
        ACCENT_2 = color.applyAsInt(ThemeColor.ACCENT_2);
        OPACITY = (float) param.applyAsDouble(ThemeParam.OPACITY);
        BLUR = (float) param.applyAsDouble(ThemeParam.BLUR);
        GLASS = (float) param.applyAsDouble(ThemeParam.GLASS);
        RADIUS = (float) param.applyAsDouble(ThemeParam.RADIUS);
        CARD_RADIUS = (float) param.applyAsDouble(ThemeParam.CARD_RADIUS);
        PANEL_TINT = Colors.withAlpha(color.applyAsInt(ThemeColor.BACKGROUND), Math.round(OPACITY * 255f));
        SHADOW = color.applyAsInt(ThemeColor.SHADOW);
        HAIRLINE = color.applyAsInt(ThemeColor.HAIRLINE);
        WELL = color.applyAsInt(ThemeColor.WELL);
        SURFACE = color.applyAsInt(ThemeColor.SURFACE);
        SURFACE_HOVER = color.applyAsInt(ThemeColor.SURFACE_HOVER);
        SURFACE_ACTIVE = color.applyAsInt(ThemeColor.SURFACE_ACTIVE);
        CONTROL = color.applyAsInt(ThemeColor.CONTROL);
        KNOB = color.applyAsInt(ThemeColor.KNOB);
        HIGHLIGHT = color.applyAsInt(ThemeColor.HIGHLIGHT);
        TEXT = color.applyAsInt(ThemeColor.TEXT);
        TEXT_DIM = color.applyAsInt(ThemeColor.TEXT_DIM);
        TEXT_FAINT = color.applyAsInt(ThemeColor.TEXT_FAINT);
        ON_ACCENT = color.applyAsInt(ThemeColor.ON_ACCENT);
        WARN = color.applyAsInt(ThemeColor.WARN);
        DARK = dark;
        KNOB_OFF = Colors.lerp(TEXT_DIM, KNOB, dark ? 0.55f : 0.85f);
    }

    /** Opaque panel color, for surfaces drawn without the blurred backdrop. */
    public static int solidPanel() {
        return Colors.withAlpha(PANEL_TINT, Math.max(PANEL_TINT >>> 24, 0xE6));
    }
}
