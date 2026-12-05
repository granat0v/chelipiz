package aquamarine.aquamarine2.util;

/** Colour helpers — packed ARGB ints. */
public final class ColorUtil {
    private ColorUtil() {}

    public static int argb(int a, int r, int g, int b) {
        return ((a & 0xFF) << 24) | ((r & 0xFF) << 16) | ((g & 0xFF) << 8) | (b & 0xFF);
    }

    public static int withAlpha(int argb, int a) {
        return (argb & 0x00FFFFFF) | ((a & 0xFF) << 24);
    }

    public static float a(int argb) { return ((argb >>> 24) & 0xFF) / 255f; }
    public static float r(int argb) { return ((argb >>> 16) & 0xFF) / 255f; }
    public static float g(int argb) { return ((argb >>> 8) & 0xFF) / 255f; }
    public static float b(int argb) { return (argb & 0xFF) / 255f; }

    public static int alpha(int argb, float a) {
        return withAlpha(argb, Math.round(a * 255f));
    }

    public static int mix(int c1, int c2, float t) {
        t = Math.max(0f, Math.min(1f, t));
        int a = Math.round(a(c1) * (1 - t) + a(c2) * t);
        int r = Math.round(r(c1) * (1 - t) + r(c2) * t);
        int g = Math.round(g(c1) * (1 - t) + g(c2) * t);
        int b = Math.round(b(c1) * (1 - t) + b(c2) * t);
        return argb(a, r, g, b);
    }

    public static int hsl(float h, float s, float l, int alpha) {
        h = ((h % 360f) + 360f) % 360f;
        s = Math.max(0f, Math.min(1f, s));
        l = Math.max(0f, Math.min(1f, l));
        float c = (1f - Math.abs(2f * l - 1f)) * s;
        float x = c * (1f - Math.abs(((h / 60f) % 2f) - 1f));
        float m = l - c / 2f;
        float rr = 0, gg = 0, bb = 0;
        if (h < 60) { rr = c; gg = x; }
        else if (h < 120) { rr = x; gg = c; }
        else if (h < 180) { gg = c; bb = x; }
        else if (h < 240) { gg = x; bb = c; }
        else if (h < 300) { rr = x; bb = c; }
        else { rr = c; bb = x; }
        return argb(alpha, Math.round((rr + m) * 255), Math.round((gg + m) * 255), Math.round((bb + m) * 255));
    }
}
