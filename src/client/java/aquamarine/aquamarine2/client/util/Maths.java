package aquamarine.aquamarine2.client.util;

public final class Maths {

    private Maths() {}

    public static float clamp(float v, float min, float max) {
        return v < min ? min : (v > max ? max : v);
    }

    public static int clamp(int v, int min, int max) {
        return v < min ? min : (v > max ? max : v);
    }

    public static double clamp(double v, double min, double max) {
        return v < min ? min : (v > max ? max : v);
    }

    public static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    public static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    public static float smoothstep(float edge0, float edge1, float x) {
        if (edge1 == edge0) return 0f;
        float t = clamp((x - edge0) / (edge1 - edge0), 0f, 1f);
        return t * t * (3f - 2f * t);
    }

    public static float easeOutCubic(float t) {
        t = clamp(t, 0f, 1f);
        float f = 1f - t;
        return 1f - f * f * f;
    }

    public static float damp(float speed, float dt) {
        return 1f - (float) Math.exp(-Math.max(0f, speed) * Math.max(0f, dt));
    }

    public static boolean inBounds(double mx, double my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    public static boolean isHovered(double mx, double my, float x, float y, float w, float h) {
        return inBounds(mx, my, x, y, w, h);
    }
}
