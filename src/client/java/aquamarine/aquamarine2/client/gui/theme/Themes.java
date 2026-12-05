package aquamarine.aquamarine2.client.gui.theme;

import aquamarine.aquamarine2.client.util.Color;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Built-in theme presets - 70 curated palettes.
 */
public abstract class Themes {
    private static final Map<String, Theme> ALL = new LinkedHashMap<>();

    private static Color c(int rgb) {
        return new Color((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, 255);
    }

    private static Color c(int rgb, int a) {
        return new Color((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, a);
    }

    private static void add(Theme t) {
        ALL.put(t.id, t);
    }

    /** Dark neutral panel base used by most dark themes. */
    private static final Color BASE_BG = c(0x101318);
    private static final Color BASE_HDR = c(0x0B0E12);
    private static final Color BASE_BORDER = c(0x3A4150);
    private static final Color BASE_TEXT = c(0xF2F5FA);
    private static final Color BASE_TEXT2 = c(0x9AA3B2);

    private static Theme base(String id, String title, int accent, int accent2) {
        return new Theme(id, title,
            BASE_BG.copy(), BASE_HDR.copy(), BASE_BORDER.copy(),
            BASE_TEXT.copy(), BASE_TEXT2.copy(),
            c(accent), c(accent2),
            c(accent), c(0x2A2F3A), c(0x2E3542));
    }

    /** Warm/dim variant of the dark base. */
    private static Theme baseDim(String id, String title, int accent, int accent2, int bg) {
        Theme t = new Theme(id, title,
            c(bg), c(bg).mul(0.55), c(0x3A4150).mul(0.9),
            BASE_TEXT.copy(), BASE_TEXT2.copy(),
            c(accent), c(accent2),
            c(accent), c(0x2A2F3A), c(0x2E3542));
        return t;
    }

    private static Theme light(String id, String title, int accent, int accent2) {
        return new Theme(id, title,
            c(0xF4F6FA), c(0xE9EDF4), c(0xC2C9D6),
            c(0x1A1D24), c(0x5A6270),
            c(accent), c(accent2),
            c(accent), c(0xD6DBE4), c(0xC9D0DC))
            .shade(235, 245, 130, 10)
            .shadow(true, 60, 9, 0, 5)
            .waves(3, 1.0f, 0.3f, 0.35f);
    }

    public static void init() {
        if (!ALL.isEmpty()) return;

        // ---- Signature ----
        add(base("aquamarine", "Aquamarine", 0x66E0DC, 0x4A9EDE)
            .waves(3, 1.0f, 0.32f, 0.6f).glow(true, 1.0f));
        add(base("deepsea", "Deep Sea", 0x2E86C1, 0x1B4F72).waves(4, 0.8f, 0.28f, 0.5f));
        add(base("lagoon", "Lagoon", 0x18C5C4, 0x0E8F8E).waves(2, 1.2f, 0.35f, 0.55f));
        add(base("tide", "Tide", 0x5AC8FA, 0x32AADC).waves(3, 1.1f, 0.3f, 0.6f));
        add(base("abyss", "Abyss", 0x0F6E8C, 0x083E52).waves(2, 0.7f, 0.25f, 0.45f));

        // ---- Blues ----
        add(base("cobalt", "Cobalt", 0x4D7DF7, 0x2E52C8));
        add(base("azure", "Azure", 0x38A2F5, 0x1F6FC4));
        add(base("sapphire", "Sapphire", 0x2743D6, 0x151F7A).waves(4, 0.9f, 0.25f, 0.5f));
        add(base("steel", "Steel", 0x8FA6C8, 0x5F7D9E));
        add(base("navy", "Navy", 0x33518F, 0x1C2E56));
        add(base("denim", "Denim", 0x5C7AAA, 0x3B557D));
        add(base("icicle", "Icicle", 0xA9D6F5, 0x6FB7E0));
        add(base("glacier", "Glacier", 0x7FC8E8, 0x4A93B8));

        // ---- Greens ----
        add(base("mint", "Mint", 0x63E6B0, 0x2FBA82));
        add(base("forest", "Forest", 0x3E9B5F, 0x1F5E38));
        add(base("lime", "Lime", 0xA8E063, 0x56AB2F));
        add(base("emerald", "Emerald", 0x2ECC71, 0x1A8A4A));
        add(base("moss", "Moss", 0x8AA36B, 0x55703E));
        add(base("jade", "Jade", 0x3BC9A8, 0x1E8F76));
        add(base("fern", "Fern", 0x67B26F, 0x387540));
        add(base("pistachio", "Pistachio", 0xB6D7A8, 0x7FA868));
        add(base("cactus", "Cactus", 0x4C9B6E, 0x2A5F3F));
        add(base("matcha", "Matcha", 0x9DC183, 0x6A9555));

        // ---- Warm ----
        add(base("sunset", "Sunset", 0xF2994A, 0xD45B27));
        add(base("amber", "Amber", 0xFFB74D, 0xD98E1F));
        add(base("coral", "Coral", 0xFF7F6E, 0xD14C3C));
        add(base("peach", "Peach", 0xFFB199, 0xE58A6F));
        add(base("salmon", "Salmon", 0xFA8072, 0xC25B4E));
        add(base("citrus", "Citrus", 0xFFD166, 0xE0A426));
        add(base("magma", "Magma", 0xFF6B4A, 0xC23212).waves(5, 1.4f, 0.38f, 0.65f));
        add(base("honey", "Honey", 0xE8B04B, 0xB7822A));

        // ---- Reds / Pinks ----
        add(base("crimson", "Crimson", 0xE0455A, 0xA31F35));
        add(base("ruby", "Ruby", 0xD6336C, 0x9C1E4E));
        add(base("cherry", "Cherry", 0xE8434E, 0xAE1F28));
        add(base("rose", "Rose", 0xF6A1B5, 0xD16F87));
        add(base("flamingo", "Flamingo", 0xFC7FB1, 0xD14E85));
        add(base("wine", "Wine", 0x9B2D50, 0x6B1632).waves(2, 0.75f, 0.24f, 0.45f));
        add(base("bubblegum", "Bubblegum", 0xFF8FD4, 0xE0559F));

        // ---- Purples ----
        add(base("violet", "Violet", 0x8E7CF5, 0x5F4BD1));
        add(base("amethyst", "Amethyst", 0x9B59D0, 0x6E2F9E));
        add(base("orchid", "Orchid", 0xC07CF7, 0x8C43D1));
        add(base("plum", "Plum", 0x7D4A9E, 0x55286B));
        add(base("lavender", "Lavender", 0xB9A7F2, 0x8A73D4));
        add(base("nebula", "Nebula", 0x6A5AE0, 0x3B2FA8).waves(4, 1.15f, 0.34f, 0.62f));
        add(base("grape", "Grape", 0x5E3A9E, 0x3C2268));

        // ---- Cyan / Teal ----
        add(base("teal", "Teal", 0x2FB8AD, 0x1B7A73));
        add(base("cyan", "Cyan", 0x36D1F0, 0x1D93AE));
        add(base("aqua", "Aqua", 0x4AE3C2, 0x22B08C));
        add(base("turquoise", "Turquoise", 0x40D9D9, 0x1FA3A3));
        add(base("surf", "Surf", 0x5EEAD4, 0x2FB8A0));

        // ---- Monochrome ----
        add(base("graphite", "Graphite", 0xA9B2C0, 0x6E7787).waves(2, 0.8f, 0.22f, 0.4f));
        add(base("onyx", "Onyx", 0xE8EAEE, 0x9AA0AB).waves(1, 0.7f, 0.2f, 0.35f));
        add(base("platinum", "Platinum", 0xD6D9E0, 0x9CA1AC));
        add(base("slate", "Slate", 0x7B8794, 0x4C5560));
        add(base("ink", "Ink", 0xFFFFFF, 0xB9BDC7).waves(2, 0.9f, 0.26f, 0.5f));

        // ---- Dim / warm-dark variants ----
        add(baseDim("coffee", "Coffee", 0xC8A882, 0x8F6B4A, 0x17130F).waves(2, 0.85f, 0.26f, 0.45f));
        add(baseDim("whiskey", "Whiskey", 0xE0A45C, 0xA96F2B, 0x1A130C));
        add(baseDim("sand", "Sand", 0xD8C3A5, 0xA08B6C, 0x1B1713));
        add(baseDim("olive", "Olive", 0xB5B26B, 0x7D7A3F, 0x14160F));
        add(baseDim("rust", "Rust", 0xC96A4A, 0x8C3F27, 0x1A110D));
        add(baseDim("mocha", "Mocha", 0xA98F7B, 0x6E5646, 0x151013));
        add(baseDim("mossdark", "Dark Moss", 0x8CA05E, 0x5C7030, 0x101408));
        add(baseDim("desert", "Desert", 0xE3B778, 0xB07F3C, 0x1B150C));

        // ---- Light themes ----
        add(light("snow", "Snow", 0x3E8DE0, 0x2567B8));
        add(light("paper", "Paper", 0x3BA56F, 0x237A4E));
        add(light("linen", "Linen", 0xE0885A, 0xB85E2E));
        add(light("sky", "Sky", 0x58A6F0, 0x2F76C4));
        add(light("sakura", "Sakura", 0xE57C9C, 0xB84E70));
        add(light("foam", "Foam", 0x2FB8AD, 0x1B7A73));
        add(light("cloud", "Cloud", 0x8E7CF5, 0x5F4BD1));
    }

    public static List<Theme> all() {
        return new ArrayList<>(ALL.values());
    }

    public static Theme byId(String id) {
        return ALL.get(id);
    }
}
