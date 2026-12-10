package aquamarine.aquamarine2.client.ui.mainmenu;

/**
 * Pose of the hand holding the phone. Both are real geometry ray marched by {@code menu_scene.fsh}; the pose is a
 * placement on the screen (where the middle of the phone is, how big it is, how it is rolled) plus a tilt of the
 * phone in 3D around its middle (yaw, pitch), seen through a perspective camera. Stage units: the screen is 10 units
 * tall, x grows to the right, y up, 0 in the middle.
 * <p>
 * Phone space (as in the shader): units of half the phone's height, x right, y up, z towards the viewer, origin in
 * the middle of the phone. Before the tilt, the plane z = 0 of the phone lies exactly where the 2D placement puts
 * it. Picking casts the same ray the shader marches and meets it with the front glass.
 */
final class MenuRig {
    /** Half height of the screen in stage units. */
    static final float HALF = 5f;
    /** Distance of the camera from the phone, stage units. */
    static final float CAMERA = 32f;

    /** Half extents of the phone body (the shader keeps the same numbers). */
    static final float PW = 0.48f;
    static final float PT = 0.052f;
    static final float CORNER = 0.105f;
    /** The display on the glass: x0, y0, x1, y1. */
    static final float[] DISPLAY = {-0.405f, -0.70f, 0.405f, 0.74f};
    /** The home button. */
    static final float HOME_X = 0f;
    static final float HOME_Y = -0.852f;
    static final float HOME_R = 0.074f;

    // ------------------------------------------------------------------ inputs
    float x;
    float y;
    /** Stage units per phone unit (half the phone's height). */
    float scale = 2.55f;
    float roll;
    /** Turn around the phone's vertical axis (positive: the right edge goes back). */
    float yaw;
    /** Turn around its horizontal axis (positive: the top comes forward). */
    float pitch;

    // ------------------------------------------------------------------ outputs
    /** Projected display window: centre, half axis x, half axis y (ndc, x scaled by the aspect). */
    final float[] halo = new float[6];

    void update() {
        float cx = (DISPLAY[0] + DISPLAY[2]) * 0.5f;
        float cy = (DISPLAY[1] + DISPLAY[3]) * 0.5f;
        float hx = (DISPLAY[2] - DISPLAY[0]) * 0.5f;
        float hy = (DISPLAY[3] - DISPLAY[1]) * 0.5f;
        float[] c = toNdc(cx, cy, PT);
        float[] px = toNdc(cx + hx, cy, PT);
        float[] py = toNdc(cx, cy + hy, PT);
        halo[0] = c[0];
        halo[1] = c[1];
        halo[2] = px[0] - c[0];
        halo[3] = px[1] - c[1];
        halo[4] = py[0] - c[0];
        halo[5] = py[1] - c[1];
    }

    float cameraDistance() {
        return CAMERA / scale;
    }

    /** Tilt: local -> plane frame, R = Ry(yaw) * Rx(pitch), as columns like the shader's mat3. */
    private float[] tilt() {
        float cy = (float) Math.cos(yaw), sy = (float) Math.sin(yaw);
        float cp = (float) Math.cos(pitch), sp = (float) Math.sin(pitch);
        // Ry = [[cy,0,sy],[0,1,0],[-sy,0,cy]], Rx = [[1,0,0],[0,cp,-sp],[0,sp,cp]] (rows)
        return new float[]{
                cy, sy * sp, sy * cp,
                0f, cp, -sp,
                -sy, cy * sp, cy * cp};
    }

    /** Phone point (local, with depth) -> ndc (x scaled by the aspect). */
    float[] toNdc(float lx, float ly, float lz) {
        float[] r = tilt();
        float wx = r[0] * lx + r[1] * ly + r[2] * lz;
        float wy = r[3] * lx + r[4] * ly + r[5] * lz;
        float wz = r[6] * lx + r[7] * ly + r[8] * lz;
        // camera in the plane frame
        float cs = (float) Math.cos(roll);
        float sn = (float) Math.sin(roll);
        float ux = -x / scale;
        float uy = -y / scale;
        float camX = cs * ux + sn * uy;
        float camY = -sn * ux + cs * uy;
        float camZ = cameraDistance();
        // project through the camera onto the plane z = 0
        float k = camZ / Math.max(1.0e-4f, camZ - wz);
        float px = camX + (wx - camX) * k;
        float py = camY + (wy - camY) * k;
        float sx = x + (cs * px - sn * py) * scale;
        float sy = y + (sn * px + cs * py) * scale;
        return new float[]{sx / HALF, sy / HALF};
    }

    /** Ndc (x scaled by the aspect) -> the point of the front glass plane under it (local x, y); NaN if none. */
    float[] toPhone(float nx, float ny) {
        float cs = (float) Math.cos(roll);
        float sn = (float) Math.sin(roll);
        float qx = (nx * HALF - x) / scale;
        float qy = (ny * HALF - y) / scale;
        float planeX = cs * qx + sn * qy;
        float planeY = -sn * qx + cs * qy;
        float ux = -x / scale;
        float uy = -y / scale;
        float ox = cs * ux + sn * uy;
        float oy = -sn * ux + cs * uy;
        float oz = cameraDistance();
        float dx = planeX - ox;
        float dy = planeY - oy;
        float dz = -oz;
        // into the tilted frame: transpose of the tilt
        float[] r = tilt();
        float lox = r[0] * ox + r[3] * oy + r[6] * oz;
        float loy = r[1] * ox + r[4] * oy + r[7] * oz;
        float loz = r[2] * ox + r[5] * oy + r[8] * oz;
        float ldx = r[0] * dx + r[3] * dy + r[6] * dz;
        float ldy = r[1] * dx + r[4] * dy + r[7] * dz;
        float ldz = r[2] * dx + r[5] * dy + r[8] * dz;
        if (Math.abs(ldz) < 1.0e-6f) {
            return new float[]{Float.NaN, Float.NaN};
        }
        float t = (PT - loz) / ldz;
        return new float[]{lox + ldx * t, loy + ldy * t};
    }

    /** Glass point -> display uv (0..1, v down), unclamped. */
    static float[] toScreen(float px, float py) {
        return new float[]{(px - DISPLAY[0]) / (DISPLAY[2] - DISPLAY[0]), (DISPLAY[3] - py) / (DISPLAY[3] - DISPLAY[1])};
    }

    /** Whether a glass point is on the body of the phone (a rounded rectangle). */
    static boolean onPhone(float[] p) {
        if (Float.isNaN(p[0])) {
            return false;
        }
        float qx = Math.abs(p[0]) - PW + CORNER;
        float qy = Math.abs(p[1]) - 1f + CORNER;
        float out = (float) Math.hypot(Math.max(qx, 0f), Math.max(qy, 0f)) + Math.min(Math.max(qx, qy), 0f) - CORNER;
        return out <= 0.01f;
    }

    static boolean onHome(float[] p) {
        return Math.hypot(p[0] - HOME_X, p[1] - HOME_Y) <= HOME_R * 1.35f;
    }

    /** Position of the rig in ndc. */
    float ndcX() {
        return x / HALF;
    }

    float ndcY() {
        return y / HALF;
    }

    float ndcScale() {
        return scale / HALF;
    }
}
