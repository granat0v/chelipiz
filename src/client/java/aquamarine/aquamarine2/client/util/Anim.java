package aquamarine.aquamarine2.client.util;

/**
 * Frame-rate-independent smooth damping and clean cubic ease-out curves.
 * Follows unslop motion principles: calm, purposeful ease-out, zero bouncy overshoot.
 */
public final class Anim {
    private static float globalSpeedMultiplier = 1.0f;
    private static boolean reducedMotion = false;

    private Anim() {
    }

    public static void setGlobalSpeedMultiplier(float mult) {
        globalSpeedMultiplier = Math.max(0.25f, Math.min(3.0f, mult));
    }

    public static float getGlobalSpeedMultiplier() {
        return globalSpeedMultiplier;
    }

    public static void setReducedMotion(boolean reduced) {
        reducedMotion = reduced;
    }

    public static boolean isReducedMotion() {
        return reducedMotion;
    }

    public static float damp(float current, float target, float speed, float dtSeconds) {
        if (reducedMotion) {
            return target;
        }
        if (Math.abs(target - current) < 0.0005f) {
            return target;
        }
        float effectiveSpeed = speed * globalSpeedMultiplier;
        float factor = 1.0f - (float) Math.exp(-effectiveSpeed * Math.min(dtSeconds, 0.1f));
        return current + (target - current) * factor;
    }

    public static float easeOutCubic(float t) {
        float x = ColorUtil.clamp01(t);
        float inv = 1.0f - x;
        return 1.0f - inv * inv * inv;
    }

    public static float easeOutQuart(float t) {
        float x = ColorUtil.clamp01(t);
        float inv = 1.0f - x;
        return 1.0f - inv * inv * inv * inv;
    }

    public static float clamp(float val, float min, float max) {
        return Math.max(min, Math.min(max, val));
    }
}
