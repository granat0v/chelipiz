package aquamarine.aquamarine2.client.dev;

import org.lwjgl.opengl.GL11C;

/**
 * Section timer for the visual passes, used by {@link FxBench}. Off unless the game runs with
 * {@code -Daquamarine2.bench=true}; then every section is fenced with {@code glFinish} so its GPU work is counted
 * where it was issued (slow, but it tells which pass costs what).
 */
public final class FxProfiler {
    public static final boolean ON = Boolean.getBoolean("aquamarine2.bench");

    public static final int WET = 0;
    public static final int WORLD_FX = 1;
    public static final int MOTION_BLUR = 2;
    public static final int CHAMS_BEFORE = 3;
    public static final int CHAMS_AFTER = 4;
    public static final int HAND = 5;
    public static final int OVERLAY = 6;
    public static final int UI = 7;
    public static final int COUNT = 8;
    public static final String[] NAMES = {"wet", "worldfx", "mblur", "chamsPre", "chamsPost", "hand", "overlay", "ui"};

    private static final long[] TOTAL = new long[COUNT];
    private static final long[] STARTED = new long[COUNT];

    private FxProfiler() {
    }

    public static void begin(int section) {
        if (ON) {
            GL11C.glFinish();
            STARTED[section] = System.nanoTime();
        }
    }

    public static void end(int section) {
        if (ON && STARTED[section] != 0L) {
            GL11C.glFinish();
            TOTAL[section] += System.nanoTime() - STARTED[section];
            STARTED[section] = 0L;
        }
    }

    /** Adds time measured elsewhere (e.g. the hand pass, which spans two hooks). */
    public static void add(int section, long nanos) {
        if (ON) {
            TOTAL[section] += nanos;
        }
    }

    public static void reset() {
        java.util.Arrays.fill(TOTAL, 0L);
        LAPS.clear();
        COUNTS.clear();
    }

    private static final java.util.Map<String, long[]> LAPS = new java.util.LinkedHashMap<>();
    private static long lapMark;

    /** Starts a chain of laps inside a pass. */
    public static void lapStart() {
        if (ON) {
            GL11C.glFinish();
            lapMark = System.nanoTime();
        }
    }

    /** Time since the previous lap (or {@link #lapStart}) goes to {@code name}. */
    public static void lap(String name) {
        if (ON) {
            GL11C.glFinish();
            long now = System.nanoTime();
            LAPS.computeIfAbsent(name, k -> new long[1])[0] += now - lapMark;
            lapMark = now;
        }
    }

    /** Adds a count (vertices, draws...) reported per frame next to the laps. */
    public static void count(String name, long value) {
        if (ON) {
            COUNTS.computeIfAbsent(name, k -> new long[1])[0] += value;
        }
    }

    private static final java.util.Map<String, long[]> COUNTS = new java.util.LinkedHashMap<>();

    public static java.util.Map<String, long[]> counts() {
        return COUNTS;
    }

    public static java.util.Map<String, long[]> laps() {
        return LAPS;
    }

    public static long total(int section) {
        return TOTAL[section];
    }
}
