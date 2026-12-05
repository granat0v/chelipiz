package aquamarine.aquamarine2.client.util;

/**
 * Simple RGBA color with helpers. Channels are 0..255 ints, alpha included.
 */
public class Color {
    public static final Color WHITE = new Color(255, 255, 255, 255);
    public static final Color BLACK = new Color(0, 0, 0, 255);

    public int r, g, b, a;

    public Color(int r, int g, int b, int a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
    }

    public Color(int r, int g, int b) {
        this(r, g, b, 255);
    }

    public Color(Color other) {
        this.r = other.r;
        this.g = other.g;
        this.b = other.b;
        this.a = other.a;
    }

    public Color set(int r, int g, int b, int a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
        return this;
    }

    public Color set(Color other) {
        this.r = other.r;
        this.g = other.g;
        this.b = other.b;
        this.a = other.a;
        return this;
    }

    public Color copy() {
        return new Color(this);
    }

    public Color alpha(double factor) {
        int a2 = (int) (this.a * factor);
        return new Color(r, g, b, Math.max(0, Math.min(255, a2)));
    }

    /** Multiply all channels by a factor (0..1). Used for fading. */
    public Color mul(double factor) {
        int r2 = (int) (r * factor);
        int g2 = (int) (g * factor);
        int b2 = (int) (b * factor);
        int a2 = (int) (a * factor);
        return new Color(clamp(r2), clamp(g2), clamp(b2), clamp(a2));
    }

    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }

    public static Color lerp(Color from, Color to, double t) {
        t = Math.max(0, Math.min(1, t));
        return new Color(
            (int) (from.r + (to.r - from.r) * t),
            (int) (from.g + (to.g - from.g) * t),
            (int) (from.b + (to.b - from.b) * t),
            (int) (from.a + (to.a - from.a) * t)
        );
    }

    /** Parses "#RRGGBB" or "#RRGGBBAA" or "RRGGBB(AA)". */
    public static Color fromHex(String hex) {
        hex = hex.replace("#", "").replace(" ", "");
        if (hex.length() < 6) return new Color(255, 255, 255, 255);
        int r = Integer.parseInt(hex.substring(0, 2), 16);
        int g = Integer.parseInt(hex.substring(2, 4), 16);
        int b = Integer.parseInt(hex.substring(4, 6), 16);
        int a = hex.length() >= 8 ? Integer.parseInt(hex.substring(6, 8), 16) : 255;
        return new Color(r, g, b, a);
    }

    /** h in 0..360, s/v in 0..1. */
    public static Color fromHSV(float h, float s, float v, int alpha) {
        h = ((h % 360) + 360) % 360 / 60f;
        int i = (int) Math.floor(h);
        float f = h - i;
        float p = v * (1 - s);
        float q = v * (1 - s * f);
        float t = v * (1 - s * (1 - f));
        float r = 0, g = 0, b = 0;
        switch (i) {
            case 0 -> { r = v; g = t; b = p; }
            case 1 -> { r = q; g = v; b = p; }
            case 2 -> { r = p; g = v; b = t; }
            case 3 -> { r = p; g = q; b = v; }
            case 4 -> { r = t; g = p; b = v; }
            default -> { r = v; g = p; b = q; }
        }
        return new Color((int) (r * 255), (int) (g * 255), (int) (b * 255), alpha);
    }

    /** Returns {h 0..360, s 0..1, v 0..1}. */
    public float[] toHSV() {
        float rf = r / 255f, gf = g / 255f, bf = b / 255f;
        float max = Math.max(rf, Math.max(gf, bf));
        float min = Math.min(rf, Math.min(gf, bf));
        float d = max - min;
        float h;
        if (d == 0) h = 0;
        else if (max == rf) h = 60 * (((gf - bf) / d) % 6);
        else if (max == gf) h = 60 * (((bf - rf) / d) + 2);
        else h = 60 * (((rf - gf) / d) + 4);
        if (h < 0) h += 360;
        return new float[]{h, max == 0 ? 0 : d / max, max};
    }

    public String toHex() {
        return String.format("#%02X%02X%02X%02X", r, g, b, a);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Color c)) return false;
        return r == c.r && g == c.g && b == c.b && a == c.a;
    }

    @Override
    public int hashCode() {
        int result = r;
        result = 31 * result + g;
        result = 31 * result + b;
        result = 31 * result + a;
        return result;
    }
}
