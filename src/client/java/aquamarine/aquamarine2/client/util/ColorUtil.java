package aquamarine.aquamarine2.client.util;

public final class ColorUtil {
    private ColorUtil() {
    }

    public static int argb(int a, int r, int g, int b) {
        return ((clamp255(a)) << 24)
                | ((clamp255(r)) << 16)
                | ((clamp255(g)) << 8)
                | (clamp255(b));
    }

    public static int rgb(int r, int g, int b) {
        return argb(255, r, g, b);
    }

    public static int alpha(int argb) {
        return (argb >>> 24) & 0xFF;
    }

    public static int red(int argb) {
        return (argb >>> 16) & 0xFF;
    }

    public static int green(int argb) {
        return (argb >>> 8) & 0xFF;
    }

    public static int blue(int argb) {
        return argb & 0xFF;
    }

    public static float alphaF(int argb) {
        return ((argb >>> 24) & 0xFF) / 255.0f;
    }

    public static float redF(int argb) {
        return ((argb >>> 16) & 0xFF) / 255.0f;
    }

    public static float greenF(int argb) {
        return ((argb >>> 8) & 0xFF) / 255.0f;
    }

    public static float blueF(int argb) {
        return (argb & 0xFF) / 255.0f;
    }

    public static int withAlpha(int argb, int newAlpha) {
        return (argb & 0x00FFFFFF) | (clamp255(newAlpha) << 24);
    }

    public static int withAlphaF(int argb, float alpha01) {
        return withAlpha(argb, Math.round(clamp01(alpha01) * 255.0f));
    }

    public static int mulAlpha(int argb, float factor) {
        int a = Math.round(alpha(argb) * clamp01(factor));
        return withAlpha(argb, a);
    }

    public static int lerp(int c1, int c2, float t) {
        float k = clamp01(t);
        int a = Math.round(alpha(c1) + (alpha(c2) - alpha(c1)) * k);
        int r = Math.round(red(c1) + (red(c2) - red(c1)) * k);
        int g = Math.round(green(c1) + (green(c2) - green(c1)) * k);
        int b = Math.round(blue(c1) + (blue(c2) - blue(c1)) * k);
        return argb(a, r, g, b);
    }

    public static int darken(int c, float amount) {
        float k = 1.0f - clamp01(amount);
        return argb(
                alpha(c),
                Math.round(red(c) * k),
                Math.round(green(c) * k),
                Math.round(blue(c) * k)
        );
    }

    public static int brighten(int c, float amount) {
        float k = clamp01(amount);
        return argb(
                alpha(c),
                Math.round(red(c) + (255 - red(c)) * k),
                Math.round(green(c) + (255 - green(c)) * k),
                Math.round(blue(c) + (255 - blue(c)) * k)
        );
    }

    public static int hsbToArgb(float h, float s, float b, float alpha01) {
        float hue = h - (float) Math.floor(h);
        float sat = clamp01(s);
        float bri = clamp01(b);
        int r = 0, g = 0, bl = 0;
        if (sat == 0.0f) {
            r = g = bl = Math.round(bri * 255.0f);
        } else {
            float sector = hue * 6.0f;
            int idx = (int) Math.floor(sector);
            float f = sector - idx;
            float p = bri * (1.0f - sat);
            float q = bri * (1.0f - sat * f);
            float t = bri * (1.0f - (sat * (1.0f - f)));
            switch (idx % 6) {
                case 0 -> { r = Math.round(bri * 255.0f); g = Math.round(t * 255.0f); bl = Math.round(p * 255.0f); }
                case 1 -> { r = Math.round(q * 255.0f); g = Math.round(bri * 255.0f); bl = Math.round(p * 255.0f); }
                case 2 -> { r = Math.round(p * 255.0f); g = Math.round(bri * 255.0f); bl = Math.round(t * 255.0f); }
                case 3 -> { r = Math.round(p * 255.0f); g = Math.round(q * 255.0f); bl = Math.round(bri * 255.0f); }
                case 4 -> { r = Math.round(t * 255.0f); g = Math.round(p * 255.0f); bl = Math.round(bri * 255.0f); }
                default -> { r = Math.round(bri * 255.0f); g = Math.round(p * 255.0f); bl = Math.round(q * 255.0f); }
            }
        }
        return argb(Math.round(clamp01(alpha01) * 255.0f), r, g, bl);
    }

    public static float[] argbToHsb(int argb) {
        int r = red(argb);
        int g = green(argb);
        int b = blue(argb);
        int cmax = Math.max(r, Math.max(g, b));
        int cmin = Math.min(r, Math.min(g, b));
        float brightness = cmax / 255.0f;
        float saturation = (cmax != 0) ? ((float) (cmax - cmin)) / ((float) cmax) : 0.0f;
        float hue;
        if (saturation == 0.0f) {
            hue = 0.0f;
        } else {
            float redc = ((float) (cmax - r)) / ((float) (cmax - cmin));
            float greenc = ((float) (cmax - g)) / ((float) (cmax - cmin));
            float bluec = ((float) (cmax - b)) / ((float) (cmax - cmin));
            if (r == cmax) {
                hue = bluec - greenc;
            } else if (g == cmax) {
                hue = 2.0f + redc - bluec;
            } else {
                hue = 4.0f + greenc - redc;
            }
            hue /= 6.0f;
            if (hue < 0.0f) {
                hue += 1.0f;
            }
        }
        return new float[]{hue, saturation, brightness, alphaF(argb)};
    }

    public static String toHex(int argb, boolean includeAlpha) {
        if (includeAlpha) {
            return String.format("#%02X%02X%02X%02X", red(argb), green(argb), blue(argb), alpha(argb));
        }
        return String.format("#%02X%02X%02X", red(argb), green(argb), blue(argb));
    }

    public static int parseHex(String hex, int fallback) {
        if (hex == null) {
            return fallback;
        }
        String s = hex.trim();
        if (s.startsWith("#")) {
            s = s.substring(1);
        }
        try {
            if (s.length() == 6) {
                int v = Integer.parseUnsignedInt(s, 16);
                return 0xFF000000 | v;
            } else if (s.length() == 8) {
                long v = Long.parseUnsignedLong(s, 16);
                int r = (int) ((v >>> 24) & 0xFF);
                int g = (int) ((v >>> 16) & 0xFF);
                int b = (int) ((v >>> 8) & 0xFF);
                int a = (int) (v & 0xFF);
                return argb(a, r, g, b);
            }
        } catch (NumberFormatException ignored) {
        }
        return fallback;
    }

    public static int clamp255(int v) {
        return v < 0 ? 0 : (Math.min(v, 255));
    }

    public static float clamp01(float v) {
        return v < 0.0f ? 0.0f : (Math.min(v, 1.0f));
    }
}
