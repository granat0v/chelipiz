package aquamarine.aquamarine2.theme;

/** A complete visual palette + motion settings. */
public final class Theme {
    public String name;
    public int accent;      // primary neon
    public int accent2;     // secondary / gradient end
    public int bg;          // deep background (panels over the world)
    public int panel;       // card background
    public int panelAlt;    // alt card / hover
    public int text;
    public int textDim;
    public int border;
    public float radius = 10f;
    public float waveAmp = 0.55f;      // neon border wave strength (0 = off)
    public float waveSpeed = 1.6f;     // radians / second
    public float shadow = 18f;         // glow spread px
    public boolean blur = true;

    public Theme() {}

    public Theme(String name, int accent, int accent2, int bg, int panel, int panelAlt,
                 int text, int textDim, int border) {
        this.name = name;
        this.accent = accent;
        this.accent2 = accent2;
        this.bg = bg;
        this.panel = panel;
        this.panelAlt = panelAlt;
        this.text = text;
        this.textDim = textDim;
        this.border = border;
    }

    public Theme copy() {
        Theme t = new Theme(name, accent, accent2, bg, panel, panelAlt, text, textDim, border);
        t.radius = radius;
        t.waveAmp = waveAmp;
        t.waveSpeed = waveSpeed;
        t.shadow = shadow;
        t.blur = blur;
        return t;
    }
}
