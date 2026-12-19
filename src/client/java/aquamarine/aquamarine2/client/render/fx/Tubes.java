package aquamarine.aquamarine2.client.render.fx;

/**
 * Round tubes along a path, built as one continuous mesh: neighbouring rings share their vertices, so there are no
 * seams or overlaps along the tube, and a closed loop shares the join too. Frames are carried along the path
 * (parallel transport), so the tube never twists.
 * <p>
 * Solid tubes are lit (sun-ish key light plus a bright rim like polished metal or crystal); glass tubes are drawn
 * additively and get brighter where the surface turns away from the camera, like a glowing glass filament.
 */
public final class Tubes {
    private static float[] frames = new float[64 * 9];
    private static final float[][] RING_COS = new float[33][];
    private static final float[][] RING_SIN = new float[33][];

    private static float[] ringCos(int sides) {
        if (sides < RING_COS.length && RING_COS[sides] != null) {
            return RING_COS[sides];
        }
        float[] t = new float[sides + 1];
        for (int i = 0; i <= sides; i++) {
            t[i] = (float) Math.cos(i * Math.PI * 2.0 / sides);
        }
        if (sides < RING_COS.length) {
            RING_COS[sides] = t;
        }
        return t;
    }

    private static float[] ringSin(int sides) {
        if (sides < RING_SIN.length && RING_SIN[sides] != null) {
            return RING_SIN[sides];
        }
        float[] t = new float[sides + 1];
        for (int i = 0; i <= sides; i++) {
            t[i] = (float) Math.sin(i * Math.PI * 2.0 / sides);
        }
        if (sides < RING_SIN.length) {
            RING_SIN[sides] = t;
        }
        return t;
    }

    private Tubes() {
    }

    /**
     * @param p      points (xyz triples)
     * @param count  number of points
     * @param closed the last point connects back to the first (do not repeat the first point)
     * @param radius tube radius
     * @param sides  sides around (6..16)
     * @param colour colour at k = 0..1 along the path (alpha used)
     * @param solid  lit opaque surface (call inside {@link WorldFx#opaque}) instead of additive glass
     */
    public static void tube(double[] p, int count, boolean closed, float radius, int sides, WorldFx.Gradient colour,
                            boolean solid) {
        if (count < 2) {
            return;
        }
        if (frames.length < count * 9) {
            frames = new float[count * 9 * 2];
        }
        // tangents
        for (int i = 0; i < count; i++) {
            int a = i - 1;
            int b = i + 1;
            if (closed) {
                a = (a + count) % count;
                b = b % count;
            } else {
                a = Math.max(0, a);
                b = Math.min(count - 1, b);
            }
            float tx = (float) (p[b * 3] - p[a * 3]);
            float ty = (float) (p[b * 3 + 1] - p[a * 3 + 1]);
            float tz = (float) (p[b * 3 + 2] - p[a * 3 + 2]);
            float l = (float) Math.sqrt(tx * tx + ty * ty + tz * tz) + 1e-9f;
            frames[i * 9] = tx / l;
            frames[i * 9 + 1] = ty / l;
            frames[i * 9 + 2] = tz / l;
        }
        // first normal: perpendicular to the first tangent
        float tx = frames[0];
        float ty = frames[1];
        float tz = frames[2];
        float rx = Math.abs(ty) < 0.9f ? 0f : 1f;
        float ry = Math.abs(ty) < 0.9f ? 1f : 0f;
        float rz = 0f;
        float nx = ty * rz - tz * ry;
        float ny = tz * rx - tx * rz;
        float nz = tx * ry - ty * rx;
        for (int i = 0; i < count; i++) {
            tx = frames[i * 9];
            ty = frames[i * 9 + 1];
            tz = frames[i * 9 + 2];
            // carry the previous normal over: remove its part along the new tangent
            float d = nx * tx + ny * ty + nz * tz;
            nx -= d * tx;
            ny -= d * ty;
            nz -= d * tz;
            float l = (float) Math.sqrt(nx * nx + ny * ny + nz * nz) + 1e-9f;
            nx /= l;
            ny /= l;
            nz /= l;
            frames[i * 9 + 3] = nx;
            frames[i * 9 + 4] = ny;
            frames[i * 9 + 5] = nz;
            frames[i * 9 + 6] = ty * nz - tz * ny;
            frames[i * 9 + 7] = tz * nx - tx * nz;
            frames[i * 9 + 8] = tx * ny - ty * nx;
        }
        double camX = WorldFx.cameraX();
        double camY = WorldFx.cameraY();
        double camZ = WorldFx.cameraZ();
        int segs = closed ? count : count - 1;
        float[] cosT = ringCos(sides);
        float[] sinT = ringSin(sides);
        for (int i = 0; i < segs; i++) {
            int j = (i + 1) % count;
            float k0 = i / (float) (closed ? count : count - 1);
            float k1 = (i + 1) / (float) (closed ? count : count - 1);
            int c0 = colour.at(k0);
            int c1 = colour.at(k1);
            for (int v = 0; v < sides; v++) {
                float cf0 = cosT[v];
                float sf0 = sinT[v];
                float cf1 = cosT[v + 1];
                float sf1 = sinT[v + 1];
                // normals at the four corners
                float ax = frames[i * 9 + 3] * cf0 + frames[i * 9 + 6] * sf0;
                float ay = frames[i * 9 + 4] * cf0 + frames[i * 9 + 7] * sf0;
                float az = frames[i * 9 + 5] * cf0 + frames[i * 9 + 8] * sf0;
                float bx = frames[j * 9 + 3] * cf0 + frames[j * 9 + 6] * sf0;
                float by = frames[j * 9 + 4] * cf0 + frames[j * 9 + 7] * sf0;
                float bz = frames[j * 9 + 5] * cf0 + frames[j * 9 + 8] * sf0;
                float cx = frames[j * 9 + 3] * cf1 + frames[j * 9 + 6] * sf1;
                float cy = frames[j * 9 + 4] * cf1 + frames[j * 9 + 7] * sf1;
                float cz = frames[j * 9 + 5] * cf1 + frames[j * 9 + 8] * sf1;
                float dx = frames[i * 9 + 3] * cf1 + frames[i * 9 + 6] * sf1;
                float dy = frames[i * 9 + 4] * cf1 + frames[i * 9 + 7] * sf1;
                float dz = frames[i * 9 + 5] * cf1 + frames[i * 9 + 8] * sf1;
                double pax = p[i * 3] + ax * radius;
                double pay = p[i * 3 + 1] + ay * radius;
                double paz = p[i * 3 + 2] + az * radius;
                double pbx = p[j * 3] + bx * radius;
                double pby = p[j * 3 + 1] + by * radius;
                double pbz = p[j * 3 + 2] + bz * radius;
                double pcx = p[j * 3] + cx * radius;
                double pcy = p[j * 3 + 1] + cy * radius;
                double pcz = p[j * 3 + 2] + cz * radius;
                double pdx = p[i * 3] + dx * radius;
                double pdy = p[i * 3 + 1] + dy * radius;
                double pdz = p[i * 3 + 2] + dz * radius;
                WorldFx.quad(!solid, WorldFx.SOLID,
                        pax, pay, paz, light(c0, ax, ay, az, pax - camX, pay - camY, paz - camZ, solid),
                        pbx, pby, pbz, light(c1, bx, by, bz, pbx - camX, pby - camY, pbz - camZ, solid),
                        pcx, pcy, pcz, light(c1, cx, cy, cz, pcx - camX, pcy - camY, pcz - camZ, solid),
                        pdx, pdy, pdz, light(c0, dx, dy, dz, pdx - camX, pdy - camY, pdz - camZ, solid));
            }
        }
    }

    /** Lit colour of a surface point with normal n seen along v (camera to point). */
    public static int light(int c, float nx, float ny, float nz, double vx, double vy, double vz, boolean solid) {
        double vl = Math.sqrt(vx * vx + vy * vy + vz * vz) + 1e-6;
        float facing = (float) Math.abs((nx * vx + ny * vy + nz * vz) / vl);
        float rim = 1f - facing;
        int alpha = c >>> 24;
        if (solid) {
            int lit = WorldFx.shade(c, nx, ny, nz);
            // a polished rim and a soft highlight from above
            float hi = Math.min(1f, rim * rim * rim * 0.55f + Math.max(0f, ny) * Math.max(0f, ny) * 0.18f);
            return (alpha << 24) | (lerp(lit, 0xFFFFFF, hi) & 0xFFFFFF);
        }
        float a = (0.16f + 0.84f * rim * rim + Math.max(0f, ny) * 0.12f) * alpha / 255f;
        return ((int) (Math.min(1f, a) * 255f) << 24) | (c & 0xFFFFFF);
    }

    private static int lerp(int a, int b, float t) {
        int ar = (a >> 16) & 0xFF;
        int ag = (a >> 8) & 0xFF;
        int ab = a & 0xFF;
        int r = (int) (ar + (((b >> 16) & 0xFF) - ar) * t);
        int g = (int) (ag + (((b >> 8) & 0xFF) - ag) * t);
        int bl = (int) (ab + ((b & 0xFF) - ab) * t);
        return (r << 16) | (g << 8) | bl;
    }
}
