package zombie.client.util;

/**
 * Per-anticheat limits for the quiet combat modules. Every module picks its own "Обход"
 * (anticheat) setting and passes it here, so one server can be Grim-strict while another
 * module runs Polar-style — no shared global profile. The numbers themselves live in
 * {@link CombatAssist} (the single source of truth every profiled module reads); this class
 * keeps the older small-module API and adds the Vulcan/Matrix profiles alongside.
 */
public final class Anticheat {

    public static final String OFF = "Выкл";
    public static final String GRIM = "Грим";
    public static final String POLAR = "Полар";
    public static final String SHARD = "Шард";
    public static final String VULCAN = "Вулкан";
    public static final String MATRIX = "Матрикс";

    private Anticheat() {
    }

    /** Max crosshair turn per tick, degrees — the silent-layer cap for the profile. */
    public static float turnPerTick(String mode) {
        return CombatAssist.turnCapDeg(mode);
    }

    /** Whether rotations must be snapped to the mouse sensitivity quantum (always, off «Выкл»). */
    public static boolean gcdRotations(String mode) {
        return !OFF.equals(CombatAssist.normalizeBypass(mode));
    }

    /** How far the packet look may drift from the camera-driven look, degrees (sprint guard). */
    public static float moveFixConeDeg(String mode) {
        return CombatAssist.sprintGuardDeg(mode);
    }

    /** Extra randomness in click timing (1 = Grim baseline, higher = looser humanization). */
    public static double clickChaos(String mode) {
        return switch (CombatAssist.normalizeBypass(mode)) {
            case "PolarAC" -> 1.35;
            case "ShardAC" -> 1.5;
            case "Vulcan" -> 1.45;
            case "Matrix" -> 1.3;
            case "Выкл" -> 0.6;
            default -> 1.0;
        };
    }

    /** Reach the server will still accept, blocks. */
    public static double reachCap(String mode) {
        return CombatAssist.entityReach(mode, false);
    }

    /** Human-like trigger delay range (min ms, max ms) — indexes 0 and 1. */
    public static long[] triggerDelayMs(String mode) {
        return switch (CombatAssist.normalizeBypass(mode)) {
            case "PolarAC" -> new long[]{90, 180};
            // Shard Nano 2 reads attack TIMING as its main signal — the cadence is slower and
            // far less regular on purpose, so "ticks since attack" never falls into a pattern
            case "ShardAC" -> new long[]{120, 260};
            case "Vulcan" -> new long[]{130, 270};
            case "Matrix" -> new long[]{110, 230};
            case "Выкл" -> new long[]{15, 50};
            default -> new long[]{60, 130};
        };
    }
}
