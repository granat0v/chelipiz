package zombie.client.util;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Humanized click timing: autocorrelated jitter around a drifting base rate,
 * lognormal-ish spread skewed to slower intervals, rare double taps and pauses.
 * Interval values stay continuous so no repeated sequences appear.
 */
public final class Clicks {

    private static double jitter;
    private static double fatigue;
    private static long lastClickAt;

    private Clicks() {
    }

    /** Next gap between clicks in ms for the given CPS window. */
    public static long intervalMs(double minCps, double maxCps, double chaos) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        long now = System.currentTimeMillis();
        long gap = now - lastClickAt;
        if (gap > 2500L) {
            fatigue = Math.max(0.0, fatigue - 0.25);
        } else {
            fatigue = Math.min(1.0, fatigue + 0.006);
        }
        lastClickAt = now;

        // AR(1) jitter approximates hand tremor better than white noise.
        jitter = 0.78 * jitter + 0.22 * (random.nextGaussian() * 0.55);

        double mid = (minCps + maxCps) / 2.0;
        double spread = (maxCps - minCps) / 2.0;
        double cps = mid + spread * (random.nextGaussian() * 0.45 + jitter)
                - fatigue * (mid - minCps) * 0.7;
        cps = clamp(cps, minCps * 0.72, maxCps * 1.12);
        double ms = 1000.0 / cps;

        // Human intervals lean slow: asymmetric multiplicative noise.
        ms *= 1.0 + Math.abs(random.nextGaussian()) * 0.06 * chaos;

        double roll = random.nextDouble();
        if (roll < 0.028 * chaos) {
            ms *= 0.42 + random.nextDouble() * 0.18;               // quick double tap
        } else if (roll > 0.982) {
            ms += 170.0 + random.nextDouble() * 420.0 * chaos;     // hesitation
        }
        return (long) clamp(ms, 28, 1500);
    }

    public static void reset() {
        jitter = 0;
        fatigue = 0;
        lastClickAt = 0;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
