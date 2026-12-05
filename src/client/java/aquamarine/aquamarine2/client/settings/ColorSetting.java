package aquamarine.aquamarine2.client.settings;

/**
 * RGBA color setting (ARGB int internally).
 */
public final class ColorSetting extends Setting<Integer> {
    public ColorSetting(String name, String description, int value) {
        super(name, description, value);
    }

    public int red() {
        return (get() >> 16) & 0xFF;
    }

    public int green() {
        return (get() >> 8) & 0xFF;
    }

    public int blue() {
        return get() & 0xFF;
    }

    public int alpha() {
        return (get() >>> 24) & 0xFF;
    }

    public float[] toHsv() {
        return toHsvStatic(get());
    }

    public static float[] toHsvStatic(int argb) {
        int r = (argb >> 16) & 0xFF, g = (argb >> 8) & 0xFF, b = argb & 0xFF;
        float max = Math.max(r, Math.max(g, b));
        float min = Math.min(r, Math.min(g, b));
        float delta = max - min;

        float h;
        if (delta == 0) h = 0;
        else if (max == r) h = 60f * (((g - b) / delta) % 6);
        else if (max == g) h = 60f * (((b - r) / delta) + 2);
        else h = 60f * (((r - g) / delta) + 4);
        if (h < 0) h += 360;

        float s = max == 0 ? 0 : delta / max;
        float v = max / 255f;
        return new float[]{h, s, v};
    }

    public static int fromHsv(float h, float s, float v, int alpha) {
        h = ((h % 360) + 360) % 360;
        float c = v * s;
        float x = c * (1 - Math.abs((h / 60f) % 2 - 1));
        float m = v - c;
        float r = 0, g = 0, b = 0;
        if (h < 60) { r = c; g = x; }
        else if (h < 120) { r = x; g = c; }
        else if (h < 180) { g = c; b = x; }
        else if (h < 240) { g = x; b = c; }
        else if (h < 300) { r = x; b = c; }
        else { r = c; b = x; }

        int ir = Math.round((r + m) * 255);
        int ig = Math.round((g + m) * 255);
        int ib = Math.round((b + m) * 255);
        return (alpha & 0xFF) << 24 | (ir & 0xFF) << 16 | (ig & 0xFF) << 8 | (ib & 0xFF);
    }

    @Override
    public Object toJson() {
        return get();
    }

    @Override
    public void fromJson(Object json) {
        if (json instanceof Number n) set(n.intValue());
    }
}
