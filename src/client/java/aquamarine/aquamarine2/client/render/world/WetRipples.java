package aquamarine.aquamarine2.client.render.world;

import java.nio.FloatBuffer;

/**
 * Ring buffer of ripples from footsteps and landings, read by the wet pass every frame.
 */
public final class WetRipples {
    private static final int CAPACITY = 16;
    /** Seconds a ripple lives. */
    private static final float LIFE = 1.9f;
    private static final double[] X = new double[CAPACITY];
    private static final double[] Z = new double[CAPACITY];
    private static final long[] BORN = new long[CAPACITY];
    private static final float[] STRENGTH = new float[CAPACITY];
    private static int next;

    private WetRipples() {
    }

    public static void add(double x, double z, float strength) {
        X[next] = x;
        Z[next] = z;
        BORN[next] = System.nanoTime();
        STRENGTH[next] = strength;
        next = (next + 1) % CAPACITY;
    }

    public static void clear() {
        for (int i = 0; i < CAPACITY; i++) {
            STRENGTH[i] = 0f;
        }
    }

    /** Writes live ripples as (x, z relative to the camera block, age, strength); returns how many. */
    static int fill(FloatBuffer out, int camBlockX, int camBlockZ, int max) {
        long now = System.nanoTime();
        int count = 0;
        for (int i = 0; i < CAPACITY && count < max; i++) {
            if (STRENGTH[i] <= 0f) {
                continue;
            }
            float age = (now - BORN[i]) / 1.0e9f;
            if (age > LIFE) {
                STRENGTH[i] = 0f;
                continue;
            }
            out.put((float) (X[i] - camBlockX)).put((float) (Z[i] - camBlockZ)).put(age).put(STRENGTH[i]);
            count++;
        }
        return count;
    }
}
