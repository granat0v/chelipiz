package zombie.client.aqua.render;

public final class MathUtil {
    private MathUtil() {
    }

    public static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    public static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    public static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    public static float lerp(float a, float b, float t) {
        return a + (b - a) * clamp(t, 0.0f, 1.0f);
    }

    /**
     * Frame-rate-independent exponential smoothing matching unslop's calm cubic-bezier feel.
     */
    public static float approach(float current, float target, float speed, float deltaSeconds) {
        if (Math.abs(target - current) < 0.0005f) {
            return target;
        }
        float factor = 1.0f - (float) Math.exp(-speed * Math.min(deltaSeconds, 0.1f));
        return current + (target - current) * clamp(factor, 0.0f, 1.0f);
    }

    /**
     * Smooth ease-out curve approximating cubic-bezier(0.22, 1, 0.36, 1).
     */
    public static float easeOutQuint(float t) {
        float x = clamp(t, 0.0f, 1.0f);
        float inv = 1.0f - x;
        return 1.0f - inv * inv * inv * inv;
    }

    public static boolean isHovered(double mx, double my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }
}
