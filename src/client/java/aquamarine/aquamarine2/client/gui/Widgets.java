package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Draw + hitzone helpers for ClickGui rows. Rendering records hit zones,
 * ClickGui consumes them in mouse handlers.
 */
public class Widgets {
    public static final double ROW = 22;

    /** Interactive zone recorded during render. */
    public static class Zone {
        public final Object key;
        public final String type; // "bool" | "slider" | "enum" | "color" | "key"
        public final double x, y, w, h;
        public final Setting<?> setting;
        public final double min, max;

        public Zone(Object key, String type, double x, double y, double w, double h, Setting<?> setting, double min, double max) {
            this.key = key;
            this.type = type;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.setting = setting;
            this.min = min;
            this.max = max;
        }
    }

    public static class Zones {
        public final List<Zone> list = new ArrayList<>();
        /** Per-key animations, created lazily. */
        public final Map<Object, Anim> anims = new HashMap<>();
        /** Per-key temp HSV for color pickers. */
        public final Map<Object, float[]> hsv = new HashMap<>();
        /** Per-key expanded state for color pickers. */
        public final Map<Object, Boolean> expanded = new HashMap<>();

        public Anim anim(Object key, double speed) {
            return anims.computeIfAbsent(key, k -> new Anim(0, speed));
        }

        public void add(Zone zone) {
            list.add(zone);
        }

        public void clear() {
            list.clear();
        }
    }

    private static Color withAlpha(Color c, double factor) {
        return new Color(c.r, c.g, c.b, (int) Math.max(0, Math.min(255, c.a * factor)));
    }

    /**
     * Boolean toggle row. Returns height consumed.
     */
    public static double bool(Renderer2D r, Theme t, Zones zones, Object key, double x, double y, double w,
                              String name, boolean value, double delta) {
        var job = Fonts.mainJob(11.5);
        var nameJob = Fonts.mainJob(11.5);

        double h = ROW;
        zones.add(new Zone(key, "bool", x, y, w, h, null, 0, 0));

        Anim hover = zones.anim(key + ":hover", 12);
        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
        hover.setTarget(hovered ? 1 : 0);
        hover.update(delta);

        r.text(nameJob, name, x, y + (h - job.height()) / 2, t.text, false);

        // Switch
        double sw = 30, sh = 14;
        double sx = x + w - sw;
        double sy = y + (h - sh) / 2;

        Anim on = zones.anim(key + ":on", 14);
        on.setTarget(value ? 1 : 0);
        on.update(delta);

        Color trackOff = new Color(t.checkbox.r, t.checkbox.g, t.checkbox.b, (int) (t.checkbox.a * 1.4));
        Color trackOn = new Color(t.accent.r, t.accent.g, t.accent.b, 200);
        Color track = Color.lerp(trackOff, trackOn, on.easeOut());

        r.roundRect(sx, sy, sw, sh, sh / 2, track);

        double knobR = sh / 2 - 2.5;
        double kx = sx + 2 + knobR + (sw - sh) * on.easeOut();
        double ky = sy + sh / 2;

        if (value && t.glowEnabled) {
            r.glow(sx, sy - 2, sw, sh + 4, sh / 2, 0.8 * t.glowIntensity, new Color(t.accent.r, t.accent.g, t.accent.b, 110));
        }

        r.circle(kx, ky, knobR, Color.WHITE);
        return h;
    }

    /**
     * Numeric slider row. Returns height consumed.
     */
    public static double slider(Renderer2D r, Theme t, Zones zones, Object key, double x, double y, double w,
                                String name, double value, double min, double max, String fmt, double delta, boolean dragging) {
        double h = ROW;
        zones.add(new Zone(key, "slider", x, y, w, h, null, min, max));

        var job = Fonts.mainJob(11);
        var valJob = Fonts.monoJob(10);

        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
        double norm = Math.max(0, Math.min(1, (value - min) / (max - min)));

        r.text(job, name, x, y + 2, t.textSecondary, false);
        String valStr = String.format(fmt, value);
        r.text(valJob, valStr, x + w - valJob.width(valStr), y + 3, t.text, false);

        // Track
        double ty = y + h - 9;
        double tw = w;
        r.roundRect(x, ty, tw, 3.5, 1.75, withAlpha(t.checkbox, 1.3));

        double fillW = Math.max(3.5, tw * norm);
        if (dragging || (value != min && value != max)) {
            Color fillCol = new Color(t.accent.r, t.accent.g, t.accent.b, 235);
            r.roundRect(x, ty, fillW, 3.5, 1.75, fillCol);
        }

        // Knob
        double kx = x + fillW;
        double ky = ty + 1.75;
        double knobR = dragging ? 5 : 4.2;

        if (t.glowEnabled && norm > 0) {
            r.glow(kx - knobR * 2, ky - knobR * 2, knobR * 4, knobR * 4, knobR * 2,
                0.7 * t.glowIntensity, new Color(t.accent.r, t.accent.g, t.accent.b, 120));
        }
        r.circle(kx, ky, knobR, Color.WHITE);

        return h;
    }

    /**
     * Enum cycle row. Returns height consumed.
     */
    public static double enumRow(Renderer2D r, Theme t, Zones zones, Object key, double x, double y, double w,
                                 String name, String value, double delta) {
        double h = ROW;
        zones.add(new Zone(key, "enum", x, y, w, h, null, 0, 0));

        var job = Fonts.mainJob(11.5);
        var valJob = Fonts.semiJob(10.5);

        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;

        r.text(job, name, x, y + (h - job.height()) / 2, t.text, false);

        double vw = Math.max(valJob.width(value) + 18, 34);
        double vx = x + w - vw;
        double vy = y + (h - 15) / 2;

        Color bg = hovered ? withAlpha(t.accent, 0.28) : withAlpha(t.checkbox, 1.2);
        r.roundRect(vx, vy, vw, 15, 7.5, bg);
        r.text(valJob, value, vx + (vw - valJob.width(value)) / 2, vy + 2.5, t.text, false);

        return h;
    }

    /**
     * Color setting row with expandable HSV picker. Returns height consumed.
     */
    public static double colorRow(Renderer2D r, Theme t, Zones zones, Object key, double x, double y, double w,
                                  String name, Color value, double delta) {
        var job = Fonts.mainJob(11.5);
        double h = ROW;
        zones.add(new Zone(key, "color", x, y, w, h, null, 0, 0));

        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;

        r.text(job, name, x, y + (h - job.height()) / 2, t.text, false);

        double sw = 30, sh = 14;
        double sx = x + w - sw;
        double sy = y + (h - sh) / 2;

        r.roundRect(sx, sy, sw, sh, sh / 2, new Color(value.r, value.g, value.b, 235));
        r.border(sx, sy, sw, sh, sh / 2, 1, Color.WHITE.alpha(0.35));

        Boolean exp = zones.expanded.get(key);
        if (exp == null || !exp) return h;

        // Expanded HSV picker
        float[] hsvv = zones.hsv.computeIfAbsent(key, k -> value.toHSV());
        double py = y + h;
        double ph = 74;
        r.roundRect(x - 4, py, w + 8, ph, 6, withAlpha(t.bgHeader, 1.4));

        double ix = x + 2;
        double iw = w - 4;

        String[] labels = {"Оттенок", "Насыщ", "Ярк"};
        for (int i = 0; i < 3; i++) {
            double min = i == 0 ? 0 : 0;
            double max = i == 0 ? 360 : 1;
            double v = hsvv[i];

            r.text(Fonts.mainJob(10), labels[i], ix, py + i * 22, t.textSecondary, false);

            double ty2 = py + 10 + i * 22;
            if (i == 0) {
                // Hue strip: 6 segments
                int segs = 6;
                double segW = iw / segs;
                for (int sgi = 0; sgi < segs; sgi++) {
                    Color seg = Color.fromHSV((float) (sgi + 0.5) * 60, 0.85f, 0.95f, 255);
                    r.roundRect(ix + sgi * segW, ty2, Math.ceil(segW) + 0.5, 3.5, 0, seg);
                }
            } else {
                r.roundRect(ix, ty2, iw, 3.5, 1.75, withAlpha(t.checkbox, 1.4));
            }

            double fillW = iw * (v - min) / (max - min);
            Color fillCol;
            if (i == 0) fillCol = Color.fromHSV((float) v, 0.85f, 0.95f, 255);
            else if (i == 1) fillCol = Color.fromHSV(hsvv[0], 1, 0.8f, 255);
            else fillCol = Color.fromHSV(hsvv[0], hsvv[1], 1, 255);

            r.roundRect(ix, ty2, Math.max(3.5, fillW), 3.5, 1.75, fillCol);
            r.circle(ix + fillW, ty2 + 1.75, 4, Color.WHITE);

            zones.add(new Zone(key + ":hsv" + i, "hsv", ix, py + 6 + i * 22, iw, 12, null, min, max));
        }

        return h + ph;
    }

    /**
     * Keybind row. Returns height consumed.
     */
    public static double keyRow(Renderer2D r, Theme t, Zones zones, Object key, double x, double y, double w,
                                String name, int keyCode, boolean listening, double delta) {
        double h = ROW;
        zones.add(new Zone(key, "key", x, y, w, h, null, 0, 0));

        var job = Fonts.mainJob(11.5);
        var valJob = Fonts.semiJob(10.5);

        r.text(job, name, x, y + (h - job.height()) / 2, t.text, false);

        String label = listening ? "..." : keyName(keyCode);
        double vw = Math.max(valJob.width(label) + 18, 34);
        double vx = x + w - vw;
        double vy = y + (h - 15) / 2;

        Color bg = listening ? withAlpha(t.accent, 0.3) : withAlpha(t.checkbox, 1.2);
        r.roundRect(vx, vy, vw, 15, 7.5, bg);
        r.text(valJob, label, vx + (vw - valJob.width(label)) / 2, vy + 2.5, t.text, false);

        return h;
    }

    private static String keyName(int key) {
        if (key <= 0) return "Нет";
        if (key >= org.lwjgl.glfw.GLFW.GLFW_KEY_A && key <= org.lwjgl.glfw.GLFW.GLFW_KEY_Z)
            return String.valueOf((char) ('A' + key - org.lwjgl.glfw.GLFW.GLFW_KEY_A));
        if (key >= org.lwjgl.glfw.GLFW.GLFW_KEY_0 && key <= org.lwjgl.glfw.GLFW.GLFW_KEY_9)
            return String.valueOf((char) ('0' + key - org.lwjgl.glfw.GLFW.GLFW_KEY_0));
        return switch (key) {
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_SHIFT, org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT -> "Shift";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL, org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_CONTROL -> "Ctrl";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_ALT, org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_ALT -> "Alt";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_SPACE -> "Space";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_TAB -> "Tab";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_GRAVE_ACCENT -> "`";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_MINUS -> "-";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_EQUAL -> "=";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_BRACKET -> "[";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_BRACKET -> "]";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_SEMICOLON -> ";";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_APOSTROPHE -> "'";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_COMMA -> ",";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_PERIOD -> ".";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_SLASH -> "/";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSLASH -> "\\";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_UP -> "Up";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_DOWN -> "Down";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT -> "Left";
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT -> "Right";
            default -> "[" + key + "]";
        };
    }

    // Mouse position shared by widgets and screen (set by ClickGui each render)
    public static double mouseX;
    public static double mouseY;
}
