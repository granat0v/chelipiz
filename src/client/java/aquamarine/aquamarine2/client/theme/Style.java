package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.module.ModuleManager;

/**
 * Resolves the active theme plus the extended style settings into the
 * concrete colors and dimensions used while drawing.
 */
public final class Style {
    private Style() {
    }

    public static Theme theme() {
        return ThemeManager.get();
    }

    public static int accent() {
        return ThemeManager.accent();
    }

    public static int accentAlt() {
        return ThemeManager.accentAlt();
    }

    /** Panel fill — near-transparent so the blur reads through. */
    public static int background() {
        int base = theme().background;
        double factor = ThemeManager.GLASS_OPACITY.get() / 100.0;
        int alpha = (int) Math.round(((base >>> 24) & 0xFF) * factor);
        return (base & 0x00FFFFFF) | (clamp255(alpha) << 24);
    }

    /** Slightly stronger fill for headers ("чуть затонированный заголовок"). */
    public static int headerBackground() {
        int base = background();
        int alpha = Math.min(255, ((base >>> 24) & 0xFF) + 26);
        return (base & 0x00FFFFFF) | (alpha << 24);
    }

    public static int stroke() {
        int base = theme().stroke;
        double factor = ThemeManager.STROKE_OPACITY.get() / 40.0;
        int alpha = (int) Math.round(((base >>> 24) & 0xFF) * factor);
        return (base & 0x00FFFFFF) | (clamp255(alpha) << 24);
    }

    public static int text() {
        return theme().text;
    }

    public static int textDim() {
        return theme().textDim;
    }

    public static int shadowColor() {
        int strength = ThemeManager.SHADOW_STRENGTH.get().intValue();
        return (clamp255(strength) << 24);
    }

    public static double shadowSize() {
        return ThemeManager.SHADOW_SIZE.get();
    }

    public static double radius() {
        return ThemeManager.ROUNDNESS.get();
    }

    public static double textScale() {
        return ThemeManager.TEXT_SCALE.get();
    }

    public static double hudScale() {
        return ThemeManager.HUD_SCALE.get();
    }

    public static double animSpeed() {
        return ThemeManager.ANIM_SPEED.get();
    }

    public static double glow() {
        return ThemeManager.GLOW.get() / 100.0;
    }

    /** Neon waves: theme preference, overridable from ClickGUI settings. */
    public static boolean waves() {
        var gui = ModuleManager.clickGui();
        if (gui != null && !gui.waves.get()) return false;
        return theme().wave;
    }

    public static double wavePhase(float time) {
        return time * ThemeManager.WAVE_SPEED.get() * 1.7;
    }

    public static double waveAmplitude() {
        return ThemeManager.WAVE_AMPLITUDE.get();
    }

    public static int blurStrength() {
        return ThemeManager.BLUR_STRENGTH.get().intValue();
    }

    public static double blurFade() {
        return ThemeManager.BLUR_FADE.get();
    }

    /** Accent at reduced alpha for hover washes and glows. */
    public static int accentWash(int alpha) {
        return (accent() & 0x00FFFFFF) | (clamp255(alpha) << 24);
    }

    /** Darkens/brightens a color toward black by the given factor. */
    public static int mixDim(int argb, double factor) {
        int r = (int) (((argb >> 16) & 0xFF) * factor);
        int g = (int) (((argb >> 8) & 0xFF) * factor);
        int b = (int) ((argb & 0xFF) * factor);
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    public static int withAlpha(int argb, int alpha) {
        return (argb & 0x00FFFFFF) | (clamp255(alpha) << 24);
    }

    private static int clamp255(int v) {
        return Math.max(0, Math.min(255, v));
    }
}
