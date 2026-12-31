package zombie.client.aqua.render;

import java.awt.Color;

public final class ColorUtil {
    // Vivid scarlet/crimson for harmful status effects ("алый")
    public static final int SCARLET_NEGATIVE = 0xFFFF3548;

    private ColorUtil() {
    }

    public static int rgba(int r, int g, int b, int a) {
        return ((clamp255(a) & 0xFF) << 24)
                | ((clamp255(r) & 0xFF) << 16)
                | ((clamp255(g) & 0xFF) << 8)
                | (clamp255(b) & 0xFF);
    }

    public static int rgb(int r, int g, int b) {
        return rgba(r, g, b, 255);
    }

    public static int withAlpha(int argb, int alpha) {
        return (argb & 0x00FFFFFF) | ((clamp255(alpha) & 0xFF) << 24);
    }

    public static int withAlphaFloat(int argb, float alpha) {
        return withAlpha(argb, Math.round(MathUtil.clamp(alpha, 0.0f, 1.0f) * 255.0f));
    }

    public static int multiplyAlpha(int argb, float factor) {
        int a = alpha(argb);
        return withAlpha(argb, Math.round(a * MathUtil.clamp(factor, 0.0f, 1.0f)));
    }

    public static int alpha(int argb) {
        return (argb >>> 24) & 0xFF;
    }

    public static float alphaFloat(int argb) {
        return alpha(argb) / 255.0f;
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

    public static int lerp(int c1, int c2, float t) {
        float k = MathUtil.clamp(t, 0.0f, 1.0f);
        int a = Math.round(alpha(c1) + (alpha(c2) - alpha(c1)) * k);
        int r = Math.round(red(c1) + (red(c2) - red(c1)) * k);
        int g = Math.round(green(c1) + (green(c2) - green(c1)) * k);
        int b = Math.round(blue(c1) + (blue(c2) - blue(c1)) * k);
        return rgba(r, g, b, a);
    }

    /**
     * Smooth pearlescent brand shimmer wave anchored to the active theme accent & primary text.
     */
    public static int brandShimmer(int accentArgb, int textPrimaryArgb, float u, float timeSeconds, float alphaFactor) {
        int crest = lerp(withAlpha(accentArgb, 255), withAlpha(textPrimaryArgb, 255), 0.78f);
        int mid = withAlpha(accentArgb, 255);
        int deep = lerp(withAlpha(accentArgb, 255), 0xFF0E1722, 0.20f);

        double phase = (timeSeconds * 0.62 - u * 0.85) * Math.PI * 2.0;
        float s = 0.5f + 0.5f * (float) Math.sin(phase);
        float sheen = s * s * (3.0f - 2.0f * s);

        int rgb;
        if (sheen < 0.5f) {
            rgb = lerp(deep, mid, sheen * 2.0f);
        } else {
            rgb = lerp(mid, crest, (sheen - 0.5f) * 2.0f);
        }
        float baseA = alphaFloat(accentArgb);
        return withAlphaFloat(rgb, baseA * MathUtil.clamp(alphaFactor, 0.0f, 1.0f));
    }

    public static int hsbToArgb(float hueDeg, float saturation, float brightness, int alpha) {
        float h = ((hueDeg % 360.0f) + 360.0f) % 360.0f / 360.0f;
        int rgb = Color.HSBtoRGB(h, MathUtil.clamp(saturation, 0.0f, 1.0f), MathUtil.clamp(brightness, 0.0f, 1.0f));
        return (rgb & 0x00FFFFFF) | ((clamp255(alpha) & 0xFF) << 24);
    }

    public static float[] argbToHsb(int argb) {
        float[] hsb = Color.RGBtoHSB(red(argb), green(argb), blue(argb), null);
        hsb[0] *= 360.0f;
        return hsb;
    }

    private static String internalClipboardHex = "";

    public static void setInternalClipboardHex(String hex) {
        internalClipboardHex = hex != null ? hex : "";
    }

    public static String getInternalClipboardHex() {
        return internalClipboardHex;
    }

    public static String toHex(int argb, boolean includeAlpha) {
        if (includeAlpha && alpha(argb) < 255) {
            return String.format("#%02X%02X%02X%02X", red(argb), green(argb), blue(argb), alpha(argb));
        }
        return String.format("#%02X%02X%02X", red(argb), green(argb), blue(argb));
    }

    public static String toFullHex(int argb, boolean includeAlpha) {
        if (includeAlpha) {
            return String.format("#%02X%02X%02X%02X", red(argb), green(argb), blue(argb), alpha(argb));
        }
        return String.format("#%02X%02X%02X", red(argb), green(argb), blue(argb));
    }

    /**
     * Parses #RRGGBB, #RRGGBBAA, 0xRRGGBB, #RGB, or bare 6/8-char hex strings from clipboard.
     * Returns null if string is not a valid hex color.
     */
    public static Integer parseHexColor(String raw) {
        if (raw == null) {
            return null;
        }
        String s = raw.trim();
        if (s.startsWith("#")) {
            s = s.substring(1);
        } else if (s.startsWith("0x") || s.startsWith("0X")) {
            s = s.substring(2);
        }
        s = s.trim();
        try {
            if (s.length() == 3) {
                int r = Integer.parseInt(s.substring(0, 1), 16) * 17;
                int g = Integer.parseInt(s.substring(1, 2), 16) * 17;
                int b = Integer.parseInt(s.substring(2, 3), 16) * 17;
                return rgba(r, g, b, 255);
            } else if (s.length() == 6) {
                int r = Integer.parseInt(s.substring(0, 2), 16);
                int g = Integer.parseInt(s.substring(2, 4), 16);
                int b = Integer.parseInt(s.substring(4, 6), 16);
                return rgba(r, g, b, 255);
            } else if (s.length() == 8) {
                int r = Integer.parseInt(s.substring(0, 2), 16);
                int g = Integer.parseInt(s.substring(2, 4), 16);
                int b = Integer.parseInt(s.substring(4, 6), 16);
                int a = Integer.parseInt(s.substring(6, 8), 16);
                return rgba(r, g, b, a);
            }
        } catch (NumberFormatException ignored) {
        }
        return null;
    }

    public static float luminance(int argb) {
        return (0.2126f * red(argb) + 0.7152f * green(argb) + 0.0722f * blue(argb)) / 255.0f;
    }

    public static int contrastTextOn(int backgroundArgb) {
        return luminance(backgroundArgb) > 0.58f ? 0xFF0E131B : 0xFFF8FAFC;
    }

    private static int clamp255(int v) {
        return Math.max(0, Math.min(255, v));
    }
}
