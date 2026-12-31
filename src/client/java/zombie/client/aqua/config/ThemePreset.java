package zombie.client.aqua.config;

/**
 * Handcrafted unslop-compliant color palettes: quiet tinted neutral ramps + one deliberate accent.
 */
public enum ThemePreset {
    AQUAMARINE(
            "Aquamarine",
            0xFF34D8C6, // Mineral Aquamarine accent
            0xFF10141D, // Window surface (Ink ramp)
            0xFF0B0E15, // Sidebar deepest surface
            0xFF161C27, // Card surface
            0xFF212938, // Control / raised track
            0xFFEEF2F7, // Primary text
            0xFF8E99AD, // Secondary text
            0xFFFFFFFF, // Hairline border base
            84.0f,
            9.0f
    ),
    GRAPHITE(
            "Graphite",
            0xFFEDEDEF, // Crisp off-white accent on pure neutral graphite
            0xFF141416,
            0xFF0F0F11,
            0xFF1B1B1E,
            0xFF26262A,
            0xFFEDEDEF,
            0xFF9A9AA2,
            0xFFFFFFFF,
            88.0f,
            8.0f
    ),
    OCEANIC(
            "Abyss",
            0xFF4DA3FF, // Clear cobalt sky blue
            0xFF0D1320,
            0xFF090D17,
            0xFF131B2C,
            0xFF1D2840,
            0xFFEDF2FA,
            0xFF8A9AB5,
            0xFFD8E6FF,
            85.0f,
            10.0f
    ),
    SAGE(
            "Obsidian",
            0xFF4CC38A, // Toned emerald sage
            0xFF111513,
            0xFF0C0F0E,
            0xFF171D1A,
            0xFF212A25,
            0xFFECF2EE,
            0xFF8C9B92,
            0xFFFFFFFF,
            86.0f,
            9.0f
    ),
    FROST_LIGHT(
            "Frost",
            0xFF0D9488, // Deep teal with WCAG AA contrast on light glass
            0xFFF3F5F9,
            0xFFE9EDF4,
            0xFFFFFFFF,
            0xFFDCE2EC,
            0xFF111827,
            0xFF525E73,
            0xFF0F172A,
            88.0f,
            10.0f
    );

    public final String title;
    public final int accent;
    public final int windowBg;
    public final int sidebarBg;
    public final int cardBg;
    public final int controlBg;
    public final int primaryText;
    public final int secondaryText;
    public final int borderBase;
    public final float windowOpacity;
    public final float borderOpacity;

    ThemePreset(
            String title,
            int accent,
            int windowBg,
            int sidebarBg,
            int cardBg,
            int controlBg,
            int primaryText,
            int secondaryText,
            int borderBase,
            float windowOpacity,
            float borderOpacity
    ) {
        this.title = title;
        this.accent = accent;
        this.windowBg = windowBg;
        this.sidebarBg = sidebarBg;
        this.cardBg = cardBg;
        this.controlBg = controlBg;
        this.primaryText = primaryText;
        this.secondaryText = secondaryText;
        this.borderBase = borderBase;
        this.windowOpacity = windowOpacity;
        this.borderOpacity = borderOpacity;
    }

    public static ThemePreset byTitle(String title) {
        for (ThemePreset p : values()) {
            if (p.title.equalsIgnoreCase(title)) {
                return p;
            }
        }
        return AQUAMARINE;
    }
}
