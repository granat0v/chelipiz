package zombie.client.util;

/**
 * Per-anticheat limits for the quiet combat modules. Every module picks its own "Обход"
 * (anticheat) setting and passes it here, so one server can be Grim-strict while another
 * module runs Polar-style — no shared global profile.
 */
public final class Anticheat {

    public static final String OFF = "Выкл";
    public static final String GRIM = "Грим";
    public static final String POLAR = "Полар";
    public static final String SHARD = "Шард";

    private Anticheat() {
    }

    /** Max crosshair turn per tick, degrees. */
    public static float turnPerTick(String mode) {
        return switch (mode) {
            case POLAR -> 18f;
            case SHARD -> 22f;
            case OFF -> 120f;
            default -> 32f;
        };
    }

    /** Whether rotations must be snapped to the mouse sensitivity quantum. */
    public static boolean gcdRotations(String mode) {
        return !OFF.equals(mode);
    }

    /** How far the packet look may drift from the camera-driven look, degrees. */
    public static float moveFixConeDeg(String mode) {
        return switch (mode) {
            case GRIM -> 55f;
            case POLAR -> 80f;
            default -> 180f;
        };
    }

    /** Extra randomness in click timing (1 = Grim baseline, higher = looser humanization). */
    public static double clickChaos(String mode) {
        return switch (mode) {
            case POLAR -> 1.35;
            case SHARD -> 1.5;
            case OFF -> 0.6;
            default -> 1.0;
        };
    }

    /** Reach the server will still accept, blocks. */
    public static double reachCap(String mode) {
        return switch (mode) {
            case GRIM -> 3.0;
            case POLAR -> 3.05;
            case SHARD -> 3.0;
            default -> 3.2;
        };
    }

    /** Human-like trigger delay range (min ms, max ms) — indexes 0 and 1. */
    public static long[] triggerDelayMs(String mode) {
        return switch (mode) {
            case POLAR -> new long[]{90, 180};
            // Shard Nano 2 reads attack TIMING as its main signal — the cadence is slower and
            // far less regular on purpose, so "ticks since attack" never falls into a pattern
            case SHARD -> new long[]{120, 260};
            case OFF -> new long[]{15, 50};
            default -> new long[]{60, 130};
        };
    }
}
