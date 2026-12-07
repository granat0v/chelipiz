package aquamarine.aquamarine2.client.fxutil;

import java.util.Locale;

/**
 * ARGB helpers.
 */
public final class ColorUtil {
    private ColorUtil() {
    }

    public static int alpha(int c) {
        return (c >>> 24) & 0xFF;
    }

    public static int red(int c) {
        return (c >> 16) & 0xFF;
    }

    public static int green(int c) {
        return (c >> 8) & 0xFF;
    }

    public static int blue(int c) {
        return c & 0xFF;
    }

    public static int argb(int a, int r, int g, int b) {
        return (clamp(a) << 24) | (clamp(r) << 16) | (clamp(g) << 8) | clamp(b);
    }

    private static int clamp(int v) {
        return v < 0 ? 0 : Math.min(255, v);
    }

    /** Replaces the alpha channel, {@code a} in 0..1. */
    public static int withAlpha(int c, float a) {
        return (c & 0x00FFFFFF) | (clamp(Math.round(a * 255f)) << 24);
    }

    /** Multiplies the existing alpha by {@code factor}. */
    public static int fade(int c, float factor) {
        return (c & 0x00FFFFFF) | (clamp(Math.round(alpha(c) * factor)) << 24);
    }

    public static int lerp(int a, int b, float t) {
        t = t < 0f ? 0f : (t > 1f ? 1f : t);
        return argb(
                Math.round(alpha(a) + (alpha(b) - alpha(a)) * t),
                Math.round(red(a) + (red(b) - red(a)) * t),
                Math.round(green(a) + (green(b) - green(a)) * t),
                Math.round(blue(a) + (blue(b) - blue(a)) * t));
    }

    /** Mixes towards white ({@code amount} > 0) or black ({@code amount} < 0). */
    public static int shade(int c, float amount) {
        return amount >= 0 ? lerp(c, c | 0x00FFFFFF, amount) : lerp(c, c & 0xFF000000, -amount);
    }

    /** h, s, v in 0..1 -> opaque RGB. */
    public static int hsv(float h, float s, float v) {
        h = (h % 1f + 1f) % 1f;
        float r;
        float g;
        float b;
        int i = (int) (h * 6f);
        float f = h * 6f - i;
        float p = v * (1f - s);
        float q = v * (1f - f * s);
        float t = v * (1f - (1f - f) * s);
        switch (i % 6) {
            case 0 -> { r = v; g = t; b = p; }
            case 1 -> { r = q; g = v; b = p; }
            case 2 -> { r = p; g = v; b = t; }
            case 3 -> { r = p; g = q; b = v; }
            case 4 -> { r = t; g = p; b = v; }
            default -> { r = v; g = p; b = q; }
        }
        return argb(255, Math.round(r * 255f), Math.round(g * 255f), Math.round(b * 255f));
    }

    /** RGB -> {h, s, v}, all 0..1. */
    public static float[] toHsv(int c) {
        float r = red(c) / 255f;
        float g = green(c) / 255f;
        float b = blue(c) / 255f;
        float max = Math.max(r, Math.max(g, b));
        float min = Math.min(r, Math.min(g, b));
        float d = max - min;
        float h;
        if (d == 0f) {
            h = 0f;
        } else if (max == r) {
            h = ((g - b) / d) % 6f;
        } else if (max == g) {
            h = (b - r) / d + 2f;
        } else {
            h = (r - g) / d + 4f;
        }
        h /= 6f;
        if (h < 0f) {
            h += 1f;
        }
        return new float[]{h, max == 0f ? 0f : d / max, max};
    }

    /** {@code #RRGGBB}, {@code #RRGGBBAA}, {@code RRGGBB} or {@code r, g, b[, a]}; null if it is none of them. */
    public static Integer parse(String raw, boolean alpha) {
        if (raw == null) {
            return null;
        }
        String s = raw.strip();
        try {
            if (s.contains(",") || s.toLowerCase(Locale.ROOT).startsWith("rgb")) {
                String[] parts = s.replaceAll("(?i)rgba?|[()\\s]", "").split(",");
                if (parts.length < 3) {
                    return null;
                }
                int r = clamp(Integer.parseInt(parts[0]));
                int g = clamp(Integer.parseInt(parts[1]));
                int b = clamp(Integer.parseInt(parts[2]));
                int a = 255;
                if (parts.length > 3) {
                    a = parts[3].contains(".") ? clamp(Math.round(Float.parseFloat(parts[3]) * 255f))
                            : clamp(Integer.parseInt(parts[3]));
                }
                return ((alpha ? a : 255) << 24) | (r << 16) | (g << 8) | b;
            }
            if (s.startsWith("#")) {
                s = s.substring(1);
            } else if (s.toLowerCase(Locale.ROOT).startsWith("0x")) {
                s = s.substring(2);
            }
            if (s.length() == 3) {
                s = "" + s.charAt(0) + s.charAt(0) + s.charAt(1) + s.charAt(1) + s.charAt(2) + s.charAt(2);
            }
            if (s.length() == 6) {
                return 0xFF000000 | Integer.parseUnsignedInt(s, 16);
            }
            if (s.length() == 8) {
                int rgba = Integer.parseUnsignedInt(s, 16);
                int a = alpha ? rgba & 0xFF : 0xFF;
                return (a << 24) | (rgba >>> 8);
            }
        } catch (NumberFormatException e) {
            return null;
        }
        return null;
    }

}
