package aquamarine.aquamarine2.client.ui.theme;

import aquamarine.aquamarine2.client.ui.Colors;
import com.google.gson.JsonObject;

import java.util.Locale;

/** One named palette with its surface parameters. Built-in themes are derived from four seed colors. */
public final class ThemeData {
    public String name;
    public boolean dark;
    public boolean builtin;
    public final int[] colors = new int[ThemeColor.values().length];
    public final float[] params = new float[ThemeParam.values().length];

    public ThemeData(String name, boolean dark) {
        this.name = name;
        this.dark = dark;
    }

    public int color(ThemeColor role) {
        return colors[role.ordinal()];
    }

    public void color(ThemeColor role, int argb) {
        colors[role.ordinal()] = argb;
    }

    public float param(ThemeParam param) {
        return params[param.ordinal()];
    }

    public void param(ThemeParam param, float value) {
        params[param.ordinal()] = param.clamp(value);
    }

    public ThemeData copy(String newName) {
        ThemeData t = new ThemeData(newName, dark);
        System.arraycopy(colors, 0, t.colors, 0, colors.length);
        System.arraycopy(params, 0, t.params, 0, params.length);
        return t;
    }

    // ------------------------------------------------------------------ derivation

    /**
     * Derives a full palette from the panel background, the text color and the two logo colors.
     * Secondary text and the accent are pushed toward the text color until they read on the background.
     */
    public static ThemeData derive(String name, boolean dark, int bg, int text, int accent, int accent2) {
        bg |= 0xFF000000;
        text |= 0xFF000000;
        accent |= 0xFF000000;
        accent2 |= 0xFF000000;
        ThemeData t = new ThemeData(name, dark);
        t.builtin = true;
        t.color(ThemeColor.BACKGROUND, bg);
        t.color(ThemeColor.TEXT, text);
        t.color(ThemeColor.TEXT_DIM, ensureContrast(Colors.lerp(text, bg, 0.38f), text, bg, 5.0));
        t.color(ThemeColor.TEXT_FAINT, ensureContrast(Colors.lerp(text, bg, 0.6f), text, bg, 2.9));
        accent = ensureContrast(accent, text, bg, dark ? 3.2 : 3.4);
        t.color(ThemeColor.ACCENT, accent);
        t.color(ThemeColor.ACCENT_2, ensureContrast(accent2, text, bg, 2.6));
        int ink = dark ? Colors.lerp(bg, 0xFF000000, 0.35f) : Colors.lerp(text, 0xFF000000, 0.2f);
        int onAccent = contrast(accent, ink) >= contrast(accent, 0xFFFFFFFF) ? ink : 0xFFFFFFFF;
        t.color(ThemeColor.ON_ACCENT, onAccent);
        t.color(ThemeColor.SURFACE, Colors.withAlpha(text, dark ? 0x0D : 0x0B));
        t.color(ThemeColor.SURFACE_HOVER, Colors.withAlpha(text, dark ? 0x17 : 0x13));
        t.color(ThemeColor.SURFACE_ACTIVE, Colors.withAlpha(text, dark ? 0x21 : 0x1C));
        t.color(ThemeColor.CONTROL, Colors.withAlpha(text, dark ? 0x1F : 0x1A));
        t.color(ThemeColor.KNOB, contrast(accent, 0xFFFFFFFF) >= 1.45 ? 0xFFFFFFFF : onAccent);
        t.color(ThemeColor.WELL, dark ? 0x38000000 : Colors.withAlpha(text, 0x0A));
        t.color(ThemeColor.HAIRLINE, Colors.withAlpha(text, dark ? 0x16 : 0x16));
        t.color(ThemeColor.SHADOW, dark ? 0x66000000 : 0x30000000);
        t.color(ThemeColor.HIGHLIGHT, dark ? 0x59FFFFFF : 0xB3FFFFFF);
        t.color(ThemeColor.WARN, ensureContrast(dark ? 0xFFF2B35B : 0xFFC2700E, text, bg, 3.0));
        t.param(ThemeParam.OPACITY, dark ? 0.74f : 0.78f);
        t.param(ThemeParam.BLUR, 0.7f);
        t.param(ThemeParam.GLASS, 0.6f);
        t.param(ThemeParam.RADIUS, 16f);
        t.param(ThemeParam.CARD_RADIUS, 12f);
        return t;
    }

    /** Moves {@code color} toward {@code toward} until its contrast against {@code bg} reaches the ratio. */
    static int ensureContrast(int color, int toward, int bg, double ratio) {
        int c = color;
        for (int i = 1; i <= 20 && contrast(c, bg) < ratio; i++) {
            c = Colors.lerp(color, toward, i / 20f);
        }
        return c;
    }

    public static double luminance(int argb) {
        return 0.2126 * channel((argb >> 16) & 0xFF) + 0.7152 * channel((argb >> 8) & 0xFF) + 0.0722 * channel(argb & 0xFF);
    }

    private static double channel(int v) {
        double c = v / 255.0;
        return c <= 0.03928 ? c / 12.92 : Math.pow((c + 0.055) / 1.055, 2.4);
    }

    public static double contrast(int a, int b) {
        double la = luminance(a);
        double lb = luminance(b);
        return (Math.max(la, lb) + 0.05) / (Math.min(la, lb) + 0.05);
    }

    // ------------------------------------------------------------------ json

    public JsonObject toJson() {
        JsonObject root = new JsonObject();
        root.addProperty("name", name);
        root.addProperty("dark", dark);
        JsonObject c = new JsonObject();
        for (ThemeColor role : ThemeColor.values()) {
            c.addProperty(role.key, hex(color(role)));
        }
        root.add("colors", c);
        JsonObject p = new JsonObject();
        for (ThemeParam param : ThemeParam.values()) {
            p.addProperty(param.key, param(param));
        }
        root.add("params", p);
        return root;
    }

    /** Reads a theme; missing values come from {@code base}. */
    public static ThemeData fromJson(JsonObject o, ThemeData base) {
        String name = o.has("name") ? o.get("name").getAsString().trim() : base.name;
        if (name.isEmpty()) {
            name = base.name;
        }
        ThemeData t = base.copy(name.length() > 28 ? name.substring(0, 28) : name);
        t.dark = o.has("dark") ? o.get("dark").getAsBoolean() : base.dark;
        if (o.has("colors")) {
            JsonObject c = o.getAsJsonObject("colors");
            for (String key : c.keySet()) {
                ThemeColor role = ThemeColor.byKey(key);
                if (role != null) {
                    t.color(role, parseHex(c.get(key).getAsString(), t.color(role)));
                }
            }
        }
        if (o.has("params")) {
            JsonObject p = o.getAsJsonObject("params");
            for (String key : p.keySet()) {
                ThemeParam param = ThemeParam.byKey(key);
                if (param != null) {
                    t.param(param, p.get(key).getAsFloat());
                }
            }
        }
        return t;
    }

    /** #RRGGBBAA, the order people type colors in. */
    public static String hex(int argb) {
        return String.format(Locale.ROOT, "#%06X%02X", argb & 0xFFFFFF, argb >>> 24);
    }

    public static int parseHex(String s, int fallback) {
        String v = s.trim();
        if (v.startsWith("#")) {
            v = v.substring(1);
        }
        try {
            if (v.length() == 6) {
                return 0xFF000000 | Integer.parseUnsignedInt(v, 16);
            }
            if (v.length() == 8) {
                int rgba = Integer.parseUnsignedInt(v, 16);
                return (rgba << 24) | (rgba >>> 8);
            }
        } catch (NumberFormatException ignored) {
            // keep the fallback
        }
        return fallback;
    }
}
