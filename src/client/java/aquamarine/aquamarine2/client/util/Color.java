package aquamarine.aquamarine2.client.util;

/**
 * Pure-math ARGB (0xAARRGGBB) colour utilities and HSB conversions (zero java.awt dependency).
 */
public final class Color {

    private Color() {}

    public static int rgb(int r, int g, int b) {
        return rgba(r, g, b, 255);
    }

    public static int rgba(int r, int g, int b, int a) {
        return ((Maths.clamp(a, 0, 255) & 0xFF) << 24)
             | ((Maths.clamp(r, 0, 255) & 0xFF) << 16)
             | ((Maths.clamp(g, 0, 255) & 0xFF) << 8)
             |  (Maths.clamp(b, 0, 255) & 0xFF);
    }

    public static int a(int argb) { return (argb >>> 24) & 0xFF; }
    public static int r(int argb) { return (argb >>> 16) & 0xFF; }
    public static int g(int argb) { return (argb >>> 8) & 0xFF; }
    public static int b(int argb) { return argb & 0xFF; }

    public static float af(int argb) { return a(argb) / 255f; }
    public static float rf(int argb) { return r(argb) / 255f; }
    public static float gf(int argb) { return g(argb) / 255f; }
    public static float bf(int argb) { return b(argb) / 255f; }

    public static int withAlpha(int argb, int alpha255) {
        return (argb & 0x00FFFFFF) | ((Maths.clamp(alpha255, 0, 255) & 0xFF) << 24);
    }

    public static int mulAlpha(int argb, float factor) {
        int na = Math.round(a(argb) * Maths.clamp(factor, 0f, 1f));
        return withAlpha(argb, na);
    }

    public static int lerp(int c1, int c2, float t) {
        t = Maths.clamp(t, 0f, 1f);
        int ra = Math.round(r(c1) + (r(c2) - r(c1)) * t);
        int ga = Math.round(g(c1) + (g(c2) - g(c1)) * t);
        int ba = Math.round(b(c1) + (b(c2) - b(c1)) * t);
        int aa = Math.round(a(c1) + (a(c2) - a(c1)) * t);
        return rgba(ra, ga, ba, aa);
    }

    /** Pure-math HSB in [0..1] -> opaque 0xFFRRGGBB. */
    public static int hsb(float hue, float sat, float bri) {
        sat = Maths.clamp(sat, 0f, 1f);
        bri = Maths.clamp(bri, 0f, 1f);
        if (sat == 0f) {
            int v = Math.round(bri * 255f);
            return rgb(v, v, v);
        }
        float h = (hue - (float) Math.floor(hue)) * 6.0f;
        int sector = (int) Math.floor(h);
        float f = h - sector;
        float p = bri * (1.0f - sat);
        float q = bri * (1.0f - sat * f);
        float t = bri * (1.0f - sat * (1.0f - f));
        float rf, gf, bf;
        switch (sector) {
            case 0 -> { rf = bri; gf = t;   bf = p; }
            case 1 -> { rf = q;   gf = bri; bf = p; }
            case 2 -> { rf = p;   gf = bri; bf = t; }
            case 3 -> { rf = p;   gf = q;   bf = bri; }
            case 4 -> { rf = t;   gf = p;   bf = bri; }
            default -> { rf = bri; gf = p;  bf = q; }
        }
        return rgb(Math.round(rf * 255f), Math.round(gf * 255f), Math.round(bf * 255f));
    }

    /** Pure-math packed ARGB -> float[]{h, s, b} in [0..1]. */
    public static float[] toHSB(int argb) {
        int ri = r(argb), gi = g(argb), bi = b(argb);
        int cmax = Math.max(ri, Math.max(gi, bi));
        int cmin = Math.min(ri, Math.min(gi, bi));
        float bri = cmax / 255f;
        float sat = cmax != 0 ? (cmax - cmin) / (float) cmax : 0f;
        float hue;
        if (sat == 0f) {
            hue = 0f;
        } else {
            float rc = (cmax - ri) / (float) (cmax - cmin);
            float gc = (cmax - gi) / (float) (cmax - cmin);
            float bc = (cmax - bi) / (float) (cmax - cmin);
            if (ri == cmax) hue = bc - gc;
            else if (gi == cmax) hue = 2f + rc - bc;
            else hue = 4f + gc - rc;
            hue /= 6f;
            if (hue < 0f) hue += 1f;
        }
        return new float[]{hue, sat, bri};
    }
}
