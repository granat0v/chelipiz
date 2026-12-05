package aquamarine.aquamarine2.client.theme;

/**
 * Immutable visual theme. Fifty built-in palettes plus runtime-tunable
 * {@link ThemeSettings} that layer on top of any theme.
 */
public final class Theme {
    public final String id;
    public final String name;

    /** Primary neon accent (panel highlights, toggle on-state, icons). */
    public final int accent;
    /** Secondary accent used by waves and gradients (kept close to the primary). */
    public final int accentAlt;
    /** Very subtle panel fill — near-transparent, blur shows through. */
    public final int background;
    /** Hairline border color. */
    public final int stroke;
    public final int text;
    public final int textDim;
    /** Whether this theme gets the animated neon wave on panel borders. */
    public final boolean wave;

    Theme(String id, String name, int accent, int accentAlt, boolean wave) {
        this.id = id;
        this.name = name;
        this.accent = accent;
        this.accentAlt = accentAlt;
        this.wave = wave;
        this.background = rgba(8, 10, 14, 150);
        this.stroke = withAlpha(accent, 46);
        this.text = 0xFFF2F4F8;
        this.textDim = 0xFF8A93A6;
    }

    static int rgba(int r, int g, int b, int a) {
        return (a & 0xFF) << 24 | (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }

    static int withAlpha(int argb, int alpha) {
        return (argb & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }

    /** Mixes two colors in sRGB space (t >= 0.5 leans to b). */
    static int mix(int a, int b, float t) {
        int aa = a >>> 24, ar = (a >> 16) & 0xFF, ag = (a >> 8) & 0xFF, ab = a & 0xFF;
        int ba = b >>> 24, br = (b >> 16) & 0xFF, bg = (b >> 8) & 0xFF, bb = b & 0xFF;
        int r = (int) (ar + (br - ar) * t);
        int g = (int) (ag + (bg - ag) * t);
        int bl = (int) (ab + (bb - ab) * t);
        int al = (int) (aa + (ba - aa) * t);
        return rgba(r, g, bl, al);
    }
}
