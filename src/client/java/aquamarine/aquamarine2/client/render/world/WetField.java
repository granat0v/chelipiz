package aquamarine.aquamarine2.client.render.world;

/**
 * CPU mirror of the puddle noise in {@code wet_ground.fsh} (same integer hash, same octaves), so splashes and
 * footstep ripples happen exactly where the shader draws puddles.
 */
public final class WetField {
    public static final int SEED_PUDDLE = 1;

    private WetField() {
    }

    static int hash(int x, int y, int seed) {
        int h = x * 0x8da6b343 ^ y * 0xd8163841 ^ seed * 0xcb1ab31f;
        h ^= h >>> 13;
        h *= 0x5bd1e995;
        h ^= h >>> 15;
        return h;
    }

    static float rnd(int x, int y, int seed) {
        return (hash(x, y, seed) & 0xFFFFFF) / 16777215f;
    }

    static float vnoise(int bx, int bz, float fx, float fz, int shift, int seed) {
        int size = 1 << shift;
        int cx = bx >> shift;
        int cz = bz >> shift;
        float lx = ((bx & (size - 1)) + fx) / size;
        float lz = ((bz & (size - 1)) + fz) / size;
        float ux = lx * lx * (3f - 2f * lx);
        float uz = lz * lz * (3f - 2f * lz);
        float a = rnd(cx, cz, seed);
        float b = rnd(cx + 1, cz, seed);
        float c = rnd(cx, cz + 1, seed);
        float d = rnd(cx + 1, cz + 1, seed);
        float top = a + (b - a) * ux;
        float bottom = c + (d - c) * ux;
        return top + (bottom - top) * uz;
    }

    /** The raw field 0..1 at a world position. */
    public static float field(double x, double z, int shift) {
        int bx = (int) Math.floor(x);
        int bz = (int) Math.floor(z);
        float fx = (float) (x - bx);
        float fz = (float) (z - bz);
        return 0.55f * vnoise(bx, bz, fx, fz, shift, SEED_PUDDLE)
                + 0.30f * vnoise(bx, bz, fx, fz, Math.max(shift - 1, 0), SEED_PUDDLE + 1)
                + 0.15f * vnoise(bx, bz, fx, fz, Math.max(shift - 2, 0), SEED_PUDDLE + 2);
    }

    /** Puddle depth 0..1 for the given coverage, as drawn by the shader. */
    public static float puddle(double x, double z, int shift, float coverage) {
        if (coverage <= 0f) {
            return 0f;
        }
        float threshold = 0.80f + (0.36f - 0.80f) * coverage;
        float t = (field(x, z, shift) - threshold) / 0.045f;
        t = Math.max(0f, Math.min(1f, t));
        return t * t * (3f - 2f * t);
    }
}
