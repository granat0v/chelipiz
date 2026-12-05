package aquamarine.aquamarine2.client.util;

/**
 * Monotonic frame-delta and elapsed-time tracker for shaders and animations.
 */
public final class Time {

    private static final long START_NANO = System.nanoTime();
    private static long lastFrameNano = START_NANO;
    private static float deltaSec = 1f / 60f;
    private static float elapsedSec = 0f;

    private Time() {}

    public static void update() {
        long now = System.nanoTime();
        float rawDt = (now - lastFrameNano) / 1_000_000_000f;
        lastFrameNano = now;
        deltaSec = Maths.clamp(rawDt, 0.0005f, 0.1f);
        elapsedSec = (now - START_NANO) / 1_000_000_000f;
    }

    public static float dt() {
        return deltaSec;
    }

    public static float elapsed() {
        return elapsedSec;
    }
}
