package aquamarine.aquamarine2.client.util;

/** Small math / color helpers shared by the whole client. */
public final class Util {
    private Util() {
    }

    public static float clamp(float v, float min, float max) {
        return v < min ? min : (v > max ? max : v);
    }

    public static double clamp(double v, double min, double max) {
        return v < min ? min : (v > max ? max : v);
    }

    public static int clamp(int v, int min, int max) {
        return v < min ? min : (v > max ? max : v);
    }

    public static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    public static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    /** Frame-rate independent exponential smoothing. */
    public static float damp(float current, float target, float speed, float dt) {
        return lerp(current, target, 1.0f - (float) Math.exp(-speed * dt));
    }

    public static double damp(double current, double target, float speed, float dt) {
        return lerp(current, target, 1.0f - (float) Math.exp(-speed * dt));
    }

    public static boolean inRect(double mx, double my, double x, double y, double w, double h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    // ---------- colors (ARGB ints) ----------

    public static int argb(int a, int r, int g, int b) {
        return (clamp(a, 0, 255) << 24) | (clamp(r, 0, 255) << 16) | (clamp(g, 0, 255) << 8) | clamp(b, 0, 255);
    }

    public static int rgb(int r, int g, int b) {
        return argb(255, r, g, b);
    }

    public static int alpha(int color, float a) {
        return (clamp((int) (a * 255f), 0, 255) << 24) | (color & 0x00FFFFFF);
    }

    public static int withAlpha(int color, int a) {
        return (clamp(a, 0, 255) << 24) | (color & 0x00FFFFFF);
    }

    public static float alphaF(int color) {
        return ((color >>> 24) & 0xFF) / 255f;
    }

    public static int red(int color) {
        return (color >>> 16) & 0xFF;
    }

    public static int green(int color) {
        return (color >>> 8) & 0xFF;
    }

    public static int blue(int color) {
        return color & 0xFF;
    }

    public static int lerpColor(int c1, int c2, float t) {
        int a = (int) lerp(alphaF(c1), alphaF(c2), t) * 255;
        int r = (int) lerp(red(c1), red(c2), t);
        int g = (int) lerp(green(c1), green(c2), t);
        int b = (int) lerp(blue(c1), blue(c2), t);
        return argb(a, r, g, b);
    }

    /** HSL -> ARGB. h in [0,360), s/v in [0,1]. */
    public static int hsl(float h, float s, float v) {
        float c = v * s;
        float x = c * (1f - Math.abs(((h / 60f) % 2f) - 1f));
        float m = v - c;
        float r, g, b;
        if (h < 60) { r = c; g = x; b = 0; }
        else if (h < 120) { r = x; g = c; b = 0; }
        else if (h < 180) { r = 0; g = c; b = x; }
        else if (h < 240) { r = 0; g = x; b = c; }
        else if (h < 300) { r = x; g = 0; b = c; }
        else { r = c; g = 0; b = x; }
        return rgb((int) ((r + m) * 255f), (int) ((g + m) * 255f), (int) ((b + m) * 255f));
    }

    public static String hex(int color) {
        return String.format("#%02X%02X%02X", red(color), green(color), blue(color));
    }

    public static int parseHex(String s) {
        if (s == null) return 0xFFFFFFFF;
        s = s.trim();
        if (s.startsWith("#")) s = s.substring(1);
        try {
            if (s.length() == 6) return 0xFF000000 | Integer.parseInt(s, 16);
            if (s.length() == 8) return (int) Long.parseLong(s, 16);
        } catch (NumberFormatException ignored) {
        }
        return 0xFFFFFFFF;
    }

    /** Rolling-counter helper: splits a number into digits for the odometer effect. */
    public static String pad(int v, int width) {
        String s = Integer.toString(v);
        while (s.length() < width) s = "0" + s;
        return s;
    }

    public static String formatTime(long ticks) {
        long total = ticks / 20L;
        long h = total / 3600;
        long m = (total % 3600) / 60;
        long s = total % 60;
        if (h > 0) return h + "h " + m + "m";
        if (m > 0) return m + "m " + s + "s";
        return s + "s";
    }

    public static String formatClock(long worldTime) {
        long t = (worldTime + 6000L) % 24000L;
        int hh = (int) (t / 1000);
        int mm = (int) ((t % 1000) / 1000f * 60f);
        return String.format("%02d:%02d", hh, mm);
    }
}
