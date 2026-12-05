package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.settings.DoubleSetting;

import java.util.ArrayList;
import java.util.List;

/**
 * Fifty built-in palettes plus the global style knobs that layer on top of
 * any theme (blur, shadows, waves, glass opacity, animation speed...).
 */
public final class ThemeManager {
    // -------------------------------------------------- extended theme settings

    public static final DoubleSetting BLUR_STRENGTH =
        new DoubleSetting("Blur strength", "How much the world blurs behind the GUI", 9, 1, 20, 1);
    public static final DoubleSetting BLUR_FADE =
        new DoubleSetting("Blur fade", "How fast the blur appears with the GUI", 2.5, 0.5, 6, 0.1);
    public static final DoubleSetting SHADOW_STRENGTH =
        new DoubleSetting("Shadow strength", "Opacity of soft shadows", 45, 0, 100, 1);
    public static final DoubleSetting SHADOW_SIZE =
        new DoubleSetting("Shadow size", "Spread of soft shadows", 10, 2, 24, 1);
    public static final DoubleSetting GLASS_OPACITY =
        new DoubleSetting("Glass opacity", "Panel fill transparency", 55, 0, 100, 1);
    public static final DoubleSetting STROKE_OPACITY =
        new DoubleSetting("Border opacity", "Hairline border strength", 40, 0, 100, 1);
    public static final DoubleSetting WAVE_SPEED =
        new DoubleSetting("Wave speed", "Speed of the neon border wave", 1.0, 0.2, 3, 0.1);
    public static final DoubleSetting WAVE_AMPLITUDE =
        new DoubleSetting("Wave amplitude", "Height of the neon border wave", 1.6, 0, 4, 0.1);
    public static final DoubleSetting GLOW =
        new DoubleSetting("Glow", "Button glow intensity", 55, 0, 100, 1);
    public static final DoubleSetting ANIM_SPEED =
        new DoubleSetting("Animation speed", "Interface animation speed", 1.0, 0.4, 2.5, 0.1);
    public static final DoubleSetting ROUNDNESS =
        new DoubleSetting("Roundness", "Corner radius of panels", 10, 4, 18, 1);
    public static final DoubleSetting TEXT_SCALE =
        new DoubleSetting("Text scale", "Global UI text size", 1.0, 0.8, 1.3, 0.05);
    public static final DoubleSetting HUD_SCALE =
        new DoubleSetting("HUD scale", "Size of HUD elements", 1.0, 0.7, 1.4, 0.05);

    public static final List<DoubleSetting> SETTINGS = List.of(
        BLUR_STRENGTH, BLUR_FADE,
        SHADOW_STRENGTH, SHADOW_SIZE,
        GLASS_OPACITY, STROKE_OPACITY,
        WAVE_SPEED, WAVE_AMPLITUDE, GLOW,
        ANIM_SPEED, ROUNDNESS, TEXT_SCALE, HUD_SCALE
    );

    // ------------------------------------------------------------------ themes

    private static final List<Theme> THEMES = new ArrayList<>();

    static {
        add("aquamarine", "Aquamarine", 0xFF22E6D2, 0xFF3FA9FF, true);
        add("cyber", "Cyber", 0xFF00E5FF, 0xFF7C4DFF, true);
        add("aqua-mint", "Aqua Mint", 0xFF00E5C7, 0xFF7DF9E6, true);
        add("ocean", "Ocean", 0xFF38BDF8, 0xFF6366F1, false);
        add("sky", "Sky", 0xFF0EA5E9, 0xFF7DD3FC, false);
        add("arctic", "Arctic", 0xFF38BDF8, 0xFFE0F2FE, false);
        add("blue", "Blue", 0xFF2563EB, 0xFF60A5FA, false);
        add("navy", "Navy", 0xFF1D4ED8, 0xFF3B82F6, false);
        add("indigo", "Indigo", 0xFF6366F1, 0xFFA5B4FC, false);
        add("royal", "Royal", 0xFF4F46E5, 0xFF818CF8, false);
        add("violet", "Violet", 0xFF8B5CF6, 0xFFC4B5FD, false);
        add("purple", "Purple", 0xFFA855F7, 0xFFDDD6FE, false);
        add("lavender", "Lavender", 0xFFA78BFA, 0xFFE9D5FF, false);
        add("grape", "Grape", 0xFF7E22CE, 0xFFC084FC, false);
        add("orchid", "Orchid", 0xFFC026D3, 0xFFF5D0FE, false);
        add("magenta", "Magenta", 0xFFD946EF, 0xFFF0ABFC, false);
        add("pink", "Pink", 0xFFEC4899, 0xFFF472B6, false);
        add("rose", "Rose", 0xFFF43F5E, 0xFFFDA4AF, false);
        add("flamingo", "Flamingo", 0xFFF472B6, 0xFFFBCFE8, false);
        add("coral", "Coral", 0xFFFF6B6B, 0xFFFFA8A8, false);
        add("red", "Red", 0xFFEF4444, 0xFFF87171, false);
        add("crimson", "Crimson", 0xFFE11D48, 0xFFFB7185, false);
        add("blood-moon", "Blood Moon", 0xFFDC2626, 0xFFF97316, true);
        add("sunset", "Sunset", 0xFFFB7185, 0xFFFDBA74, true);
        add("peach", "Peach", 0xFFFB923C, 0xFFFED7AA, false);
        add("orange", "Orange", 0xFFF97316, 0xFFFDBA74, false);
        add("amber", "Amber", 0xFFF59E0B, 0xFFFCD34D, false);
        add("solar", "Solar", 0xFFFBBF24, 0xFFFB923C, false);
        add("gold", "Gold", 0xFFEAB308, 0xFFFDE68A, false);
        add("bronze", "Bronze", 0xFFD97706, 0xFFFCD34D, false);
        add("lime", "Lime", 0xFFA3E635, 0xFFFDE68A, false);
        add("spring", "Spring", 0xFF84CC16, 0xFFD9F99D, false);
        add("olive", "Olive", 0xFF65A30D, 0xFFBEF264, false);
        add("forest", "Forest", 0xFF22C55E, 0xFFA3E635, false);
        add("emerald", "Emerald", 0xFF10B981, 0xFF34D399, false);
        add("jade", "Jade", 0xFF059669, 0xFF6EE7B7, false);
        add("mint", "Mint", 0xFF34D399, 0xFFA7F3D0, false);
        add("teal", "Teal", 0xFF14B8A6, 0xFF5EEAD4, false);
        add("neon-green", "Neon Green", 0xFF4ADE80, 0xFFBBF7D0, true);
        add("neon-yellow", "Neon Yellow", 0xFFFFE94D, 0xFFFFF7A8, true);
        add("neon-pink", "Neon Pink", 0xFFFF4D9D, 0xFFFF9AC7, true);
        add("neon-purple", "Neon Purple", 0xFFB24BF3, 0xFFE0A3FF, true);
        add("steel", "Steel", 0xFF64748B, 0xFF94A3B8, false);
        add("slate", "Slate", 0xFF94A3B8, 0xFFCBD5E1, false);
        add("graphite", "Graphite", 0xFFE2E8F0, 0xFF94A3B8, false);
        add("white", "White", 0xFFFFFFFF, 0xFFCBD5E1, false);
        add("black", "Black", 0xFF3F3F46, 0xFF71717A, false);
        add("midnight", "Midnight", 0xFF818CF8, 0xFFC084FC, false);
        add("ice", "Ice", 0xFF7DD3FC, 0xFFF0F9FF, false);
        add("neon-cyan", "Neon Cyan", 0xFF22D3EE, 0xFFA5F3FC, true);
    }

    private static int selected = 0;
    private static boolean accentOverrideEnabled;
    private static int accentOverride = 0xFF22E6D2;

    private ThemeManager() {
    }

    private static void add(String id, String name, int accent, int accentAlt, boolean wave) {
        THEMES.add(new Theme(id, name, accent, accentAlt, wave));
    }

    public static List<Theme> themes() {
        return java.util.Collections.unmodifiableList(THEMES);
    }

    public static Theme get() {
        return THEMES.get(Math.max(0, Math.min(THEMES.size() - 1, selected)));
    }

    public static int selectedIndex() {
        return selected;
    }

    public static void select(int index) {
        selected = Math.max(0, Math.min(THEMES.size() - 1, index));
    }

    public static boolean isAccentOverride() {
        return accentOverrideEnabled;
    }

    public static int getAccentOverride() {
        return accentOverride;
    }

    public static void setAccentOverride(boolean enabled, int color) {
        accentOverrideEnabled = enabled;
        accentOverride = color | 0xFF000000;
    }

    /**
     * Effective accent — either the override or the palette color,
     * optionally mixed toward white when the UI wants a soft highlight.
     */
    public static int accent() {
        return accentOverrideEnabled ? accentOverride : get().accent;
    }

    public static int accentAlt() {
        return accentOverrideEnabled ? accentOverride : get().accentAlt;
    }
}
