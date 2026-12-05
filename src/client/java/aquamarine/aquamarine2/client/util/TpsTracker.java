package aquamarine.aquamarine2.client.util;

public final class TpsTracker {
    private static long lastTimePacketMs = -1L;
    private static float estimatedTps = 20.0f;
    private static long sessionStartMs = System.currentTimeMillis();
    private static int sessionHits = 0;

    private TpsTracker() {
    }

    public static void onTimePacket() {
        long now = System.currentTimeMillis();
        if (lastTimePacketMs > 0L) {
            long elapsed = now - lastTimePacketMs;
            if (elapsed > 150L && elapsed < 15000L) {
                float sample = Math.min(20.0f, Math.max(0.0f, 20000.0f / (float) elapsed));
                estimatedTps = estimatedTps * 0.72f + sample * 0.28f;
            }
        }
        lastTimePacketMs = now;
    }

    public static void reset() {
        lastTimePacketMs = -1L;
        estimatedTps = 20.0f;
    }

    public static float getTps() {
        return estimatedTps;
    }

    public static long getSessionDurationSeconds() {
        return Math.max(0L, (System.currentTimeMillis() - sessionStartMs) / 1000L);
    }

    public static void resetSession() {
        sessionStartMs = System.currentTimeMillis();
        sessionHits = 0;
    }

    public static void recordHit() {
        sessionHits++;
    }

    public static int getSessionHits() {
        return sessionHits;
    }
}
