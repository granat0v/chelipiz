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
        for (int i = 0; i < segs; i++) {
            int j = (i + 1) % count;
            float k0 = i / (float) (closed ? count : count - 1);
            float k1 = (i + 1) / (float) (closed ? count : count - 1);
            int c0 = colour.at(k0);
            int c1 = colour.at(k1);
            for (int v = 0; v < sides; v++) {
                double f0 = v * Math.PI * 2 / sides;
                double f1 = (v + 1) * Math.PI * 2 / sides;
                float cf0 = (float) Math.cos(f0);
                float sf0 = (float) Math.sin(f0);
                float cf1 = (float) Math.cos(f1);
                float sf1 = (float) Math.sin(f1);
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

    /**
     * A tube whose geometry is built once and kept: the per-vertex position, normal and path fraction are stored,
     * so drawing it again only re-lights it for the current camera and pushes quads. Lightning bolts and other
     * tubes that live for several frames use this instead of rebuilding the whole mesh every frame.
     */
    public static final class Cached {
        final float[] pos;
        final float[] nrm;
        final float[] k;
        final float radius;
        final boolean solid;
        final int verts;

        private Cached(float[] pos, float[] nrm, float[] k, float radius, boolean solid, int verts) {
            this.pos = pos;
            this.nrm = nrm;
            this.k = k;
            this.radius = radius;
            this.solid = solid;
            this.verts = verts;
        }

        /** Draw the stored tube with the colours of {@code colour} (alpha is taken from it). */
        public void draw(WorldFx.Gradient colour) {
            if (verts == 0) {
                return;
            }
            double camX = WorldFx.cameraX();
            double camY = WorldFx.cameraY();
            double camZ = WorldFx.cameraZ();
            for (int i = 0; i < verts; i += 4) {
                int c0 = colour.at(k[i]);
                int c1 = colour.at(k[i + 1]);
                int c2 = colour.at(k[i + 2]);
                int c3 = colour.at(k[i + 3]);
                if ((c0 | c1 | c2 | c3) >>> 24 == 0) {
                    continue;
                }
                int i4 = i * 3;
                double x0 = pos[i4];
                double y0 = pos[i4 + 1];
                double z0 = pos[i4 + 2];
                double x1 = pos[i4 + 3];
                double y1 = pos[i4 + 4];
                double z1 = pos[i4 + 5];
                double x2 = pos[i4 + 6];
                double y2 = pos[i4 + 7];
                double z2 = pos[i4 + 8];
                double x3 = pos[i4 + 9];
                double y3 = pos[i4 + 10];
                double z3 = pos[i4 + 11];
                WorldFx.quad(!solid, WorldFx.SOLID,
                        x0, y0, z0, light(c0, nrm[i4], nrm[i4 + 1], nrm[i4 + 2], x0 - camX, y0 - camY, z0 - camZ, solid),
                        x1, y1, z1, light(c1, nrm[i4 + 3], nrm[i4 + 4], nrm[i4 + 5], x1 - camX, y1 - camY, z1 - camZ, solid),
                        x2, y2, z2, light(c2, nrm[i4 + 6], nrm[i4 + 7], nrm[i4 + 8], x2 - camX, y2 - camY, z2 - camZ, solid),
                        x3, y3, z3, light(c3, nrm[i4 + 9], nrm[i4 + 10], nrm[i4 + 11], x3 - camX, y3 - camY, z3 - camZ, solid));
            }
        }
    }

    /**
     * Build a tube once for {@link Cached#draw}. Same path/radius/sides/solid rules as {@link #tube}; the colour
     * is passed at draw time, so one stored tube can be faded or recoloured without rebuilding it.
     */
    public static Cached cache(double[] p, int count, boolean closed, float radius, int sides, boolean solid) {
        if (count < 2) {
            return new Cached(new float[0], new float[0], new float[0], radius, solid, 0);
        }
        if (frames.length < count * 9) {
            frames = new float[count * 9 * 2];
        }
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
        float tx = frames[0];
        float ty = frames[1];
        float tz = frames[2];
        float rx = Math.abs(ty) < 0.9f ? 0f : 1f;
        float ry = Math.abs(ty) < 0.9f ? 1f : 0f;
        float nx = ty * 0f - tz * ry;
        float ny = tz * rx - tx * 0f;
        float nz = tx * ry - ty * rx;
        for (int i = 0; i < count; i++) {
            tx = frames[i * 9];
            ty = frames[i * 9 + 1];
            tz = frames[i * 9 + 2];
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
        int segs = closed ? count : count - 1;
        int verts = segs * sides * 4;
        float[] outPos = new float[verts * 3];
        float[] outNrm = new float[verts * 3];
        float[] outK = new float[verts];
        float[] cos = new float[sides + 1];
        float[] sin = new float[sides + 1];
        for (int v = 0; v <= sides; v++) {
            double f = v * Math.PI * 2 / sides;
            cos[v] = (float) Math.cos(f);
            sin[v] = (float) Math.sin(f);
        }
        int o = 0;
        for (int i = 0; i < segs; i++) {
            int j = (i + 1) % count;
            float k0 = i / (float) (closed ? count : count - 1);
            float k1 = (i + 1) / (float) (closed ? count : count - 1);
            for (int v = 0; v < sides; v++) {
                float cf0 = cos[v];
                float sf0 = sin[v];
                float cf1 = cos[v + 1];
                float sf1 = sin[v + 1];
                float a0x = frames[i * 9 + 3] * cf0 + frames[i * 9 + 6] * sf0;
                float a0y = frames[i * 9 + 4] * cf0 + frames[i * 9 + 7] * sf0;
                float a0z = frames[i * 9 + 5] * cf0 + frames[i * 9 + 8] * sf0;
                float b0x = frames[j * 9 + 3] * cf0 + frames[j * 9 + 6] * sf0;
                float b0y = frames[j * 9 + 4] * cf0 + frames[j * 9 + 7] * sf0;
                float b0z = frames[j * 9 + 5] * cf0 + frames[j * 9 + 8] * sf0;
                float b1x = frames[j * 9 + 3] * cf1 + frames[j * 9 + 6] * sf1;
                float b1y = frames[j * 9 + 4] * cf1 + frames[j * 9 + 7] * sf1;
                float b1z = frames[j * 9 + 5] * cf1 + frames[j * 9 + 8] * sf1;
                float a1x = frames[i * 9 + 3] * cf1 + frames[i * 9 + 6] * sf1;
                float a1y = frames[i * 9 + 4] * cf1 + frames[i * 9 + 7] * sf1;
                float a1z = frames[i * 9 + 5] * cf1 + frames[i * 9 + 8] * sf1;
                int q = o * 3;
                outPos[q] = (float) (p[i * 3] + a0x * radius);
                outPos[q + 1] = (float) (p[i * 3 + 1] + a0y * radius);
                outPos[q + 2] = (float) (p[i * 3 + 2] + a0z * radius);
                outPos[q + 3] = (float) (p[j * 3] + b0x * radius);
                outPos[q + 4] = (float) (p[j * 3 + 1] + b0y * radius);
                outPos[q + 5] = (float) (p[j * 3 + 2] + b0z * radius);
                outPos[q + 6] = (float) (p[j * 3] + b1x * radius);
                outPos[q + 7] = (float) (p[j * 3 + 1] + b1y * radius);
                outPos[q + 8] = (float) (p[j * 3 + 2] + b1z * radius);
                outPos[q + 9] = (float) (p[i * 3] + a1x * radius);
                outPos[q + 10] = (float) (p[i * 3 + 1] + a1y * radius);
                outPos[q + 11] = (float) (p[i * 3 + 2] + a1z * radius);
                outNrm[q] = a0x;
                outNrm[q + 1] = a0y;
                outNrm[q + 2] = a0z;
                outNrm[q + 3] = b0x;
                outNrm[q + 4] = b0y;
                outNrm[q + 5] = b0z;
                outNrm[q + 6] = b1x;
                outNrm[q + 7] = b1y;
                outNrm[q + 8] = b1z;
                outNrm[q + 9] = a1x;
                outNrm[q + 10] = a1y;
                outNrm[q + 11] = a1z;
                outK[o] = k0;
                outK[o + 1] = k1;
                outK[o + 2] = k1;
                outK[o + 3] = k0;
                o += 4;
            }
        }
        return new Cached(outPos, outNrm, outK, radius, solid, o);
    }
}
