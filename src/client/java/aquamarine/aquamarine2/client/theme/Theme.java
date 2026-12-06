package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.util.Util;

import java.util.ArrayList;
import java.util.List;

/** Visual theme: colors + effect parameters. 50 presets + user customs. */
public final class Theme {
    public String name = "Aqua";
    public int accent = 0xFF3ED6D2;
    public int panel = 0xE60E1518;
    public int panelAlt = 0xFF161E24;
    public int text = 0xFFF2F6F8;
    public int textDim = 0xFF8A9BA5;
    public float glow = 0.55f;
    public float waveSpeed = 1.0f;
    public float waveAmp = 3.0f;
    public float radius = 14f;
    public float blur = 1.0f;
    public float shadow = 0.6f;
    public boolean custom;

    public Theme() {
    }

    public Theme(String name, int accent, int panel) {
        this.name = name;
        this.accent = accent;
        this.panel = panel;
        this.panelAlt = Util.lerpColor(panel, 0xFFFFFFFF, 0.06f);
        this.panelAlt = Util.withAlpha(this.panelAlt, 255);
    }

    public int accentSoft(float a) {
        return Util.alpha(accent, a);
    }

    public int accentDim() {
        return Util.lerpColor(accent, 0xFF000000, 0.35f);
    }

    public Theme copy() {
        Theme t = new Theme();
        t.name = name;
        t.accent = accent;
        t.panel = panel;
        t.panelAlt = panelAlt;
        t.text = text;
        t.textDim = textDim;
        t.glow = glow;
        t.waveSpeed = waveSpeed;
        t.waveAmp = waveAmp;
        t.radius = radius;
        t.blur = blur;
        t.shadow = shadow;
        t.custom = custom;
        return t;
    }

    // ---------- presets (50) ----------

    private static final List<Theme> PRESETS = new ArrayList<>();

    private static void add(String name, int accent, int panel) {
        PRESETS.add(new Theme(name, accent, panel));
    }

    static {
        add("Aqua", 0xFF3ED6D2, 0xE60E1518);
        add("Ocean", 0xFF2E9BFF, 0xE60C1420);
        add("Deep", 0xFF3B6DFF, 0xE60A101F);
        add("Sky", 0xFF6EC3FF, 0xE60D1620);
        add("Frost", 0xFF9FE8FF, 0xE60E1A22);
        add("Mint", 0xFF4FE3A5, 0xE60C1812);
        add("Jade", 0xFF2FD68F, 0xE60B1811);
        add("Emerald", 0xFF22C55E, 0xE60A1710);
        add("Forest", 0xFF7FB069, 0xE60E1710);
        add("Lime", 0xFFB8E356, 0xE6121810);
        add("Gold", 0xFFFFC94D, 0xE61C160C);
        add("Amber", 0xFFFFA63D, 0xE61C120A);
        add("Sunset", 0xFFFF7A59, 0xE61E100C);
        add("Coral", 0xFFFF6B81, 0xE61E0E14);
        add("Rose", 0xFFFF5C8A, 0xE61E0E18);
        add("Crimson", 0xFFFF4D5E, 0xE61E0C10);
        add("Ruby", 0xFFE63956, 0xE61C0C12);
        add("Magenta", 0xFFE84DFF, 0xE61A0E22);
        add("Violet", 0xFF9B6DFF, 0xE6141024);
        add("Indigo", 0xFF6D7CFF, 0xE6101224);
        add("Lavender", 0xFFB79CFF, 0xE6161220);
        add("Blossom", 0xFFFF9ECF, 0xE61E1220);
        add("Peach", 0xFFFFB38A, 0xE61E1410);
        add("Topaz", 0xFFFFD166, 0xE61C180C);
        add("Opal", 0xFF7CF2E8, 0xE60C1A1E);
        add("Teal", 0xFF2EC4B6, 0xE60A1818);
        add("Cyan", 0xFF3ED6E8, 0xE60A1620);
        add("Sapphire", 0xFF4D7CFF, 0xE60C1224);
        add("Nebula", 0xFFB84DFF, 0xE6140C22);
        add("Aurora", 0xFF4DFFC3, 0xE60A1A16);
        add("Phantom", 0xFFD6DEE8, 0xE6121418);
        add("Specter", 0xFF9AA8C7, 0xE6101420);
        add("Onyx", 0xFFC7CDD6, 0xE60A0A0C);
        add("Pearl", 0xFFF2EDE4, 0xE6181614);
        add("Mono", 0xFFE8ECF0, 0xE6101113);
        add("Zenith", 0xFF5CE1E6, 0xE60A1618);
        add("Pulse", 0xFF4DFF88, 0xE60A1810);
        add("Orbit", 0xFF7C6DFF, 0xE6121024);
        add("Comet", 0xFF8AE2FF, 0xE60C1620);
        add("Lunar", 0xFFB8C4D6, 0xE60E1218);
        add("Solar", 0xFFFFB84D, 0xE61C140A);
        add("Ember", 0xFFFF5C3D, 0xE61C0E0A);
        add("Thunder", 0xFFFFE14D, 0xE61C1A0A);
        add("Mirage", 0xFF5CFFD6, 0xE60A1A1A);
        add("Echo", 0xFF6DFFB8, 0xE60A1A14);
        add("Flux", 0xFF4DD2FF, 0xE60C1622);
        add("Halo", 0xFFFFF2B8, 0xE61C1A12);
        add("Nova", 0xFFFF8AD6, 0xE61E0E1E);
        add("Quasar", 0xFF8AFFD6, 0xE60A1E1E);
        add("Vertex", 0xFF9CFF6D, 0xE6121C0C);
    }

    public static List<Theme> presets() {
        return PRESETS;
    }
}
