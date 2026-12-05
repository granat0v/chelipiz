package aquamarine.aquamarine2.client.theme;

public class Theme {
    public final String id;
    public final String name;
    public final String group;
    public final int bg;
    public final int bg2;
    public final int surface;
    public final int border;
    public final int text;
    public final int text2;
    public final int accent;
    public final int accent2;
    public final int waveA;
    public final int waveB;
    public final boolean dark;
    public final boolean custom;

    public Theme(String id, String name, String group, int bg, int bg2, int surface, int border,
                 int text, int text2, int accent, int accent2, int waveA, int waveB, boolean dark) {
        this(id, name, group, bg, bg2, surface, border, text, text2, accent, accent2, waveA, waveB, dark, false);
    }

    public Theme(String id, String name, String group, int bg, int bg2, int surface, int border,
                 int text, int text2, int accent, int accent2, int waveA, int waveB, boolean dark, boolean custom) {
        this.id = id;
        this.name = name;
        this.group = group;
        this.bg = bg;
        this.bg2 = bg2;
        this.surface = surface;
        this.border = border;
        this.text = text;
        this.text2 = text2;
        this.accent = accent;
        this.accent2 = accent2;
        this.waveA = waveA;
        this.waveB = waveB;
        this.dark = dark;
        this.custom = custom;
    }
}
