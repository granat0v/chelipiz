package aquamarine.aquamarine2.client.ui.mainmenu;

/**
 * Pose of the hand holding the phone. Hand and phone are one rendered picture ({@code menu/hand_phone.png}), so the
 * pose is a plain 2D placement of it: where the middle of the phone is, how big it is and how it is turned. Stage
 * units: the screen is 10 units tall, x grows to the right, y up, 0 in the middle.
 * <p>
 * Phone space (as in {@code menu_scene.fsh}): units of half the phone's height, y up, origin in its middle. The
 * display of the phone is seen a little in perspective; {@link #toScreen} maps a phone point into it through the
 * homography of its four corners.
 */
final class MenuRig {
    /** Half height of the screen in stage units. */
    static final float HALF = 5f;

    /** Half width of the phone body. */
    static final float PW = 0.48f;
    /** Corners of the display in phone space: top left, top right, bottom right, bottom left. */
    static final float[][] SCREEN = {
            {-0.3957f, 0.7440f}, {0.4100f, 0.7514f}, {0.4659f, -0.6996f}, {-0.3398f, -0.7367f}};
    /** The home button. */
    static final float HOME_X = 0.0713f;
    static final float HOME_Y = -0.8382f;
    static final float HOME_R = 0.081f;

    /** Phone point -> display uv (homogeneous): rows of the 3x3 matrix, also handed to the shader. */
    static final float[] INV = inverseHomography();

    // ------------------------------------------------------------------ inputs
    float x;
    float y;
    /** Stage units per phone unit (half the phone's height). */
    float scale = 2.55f;
    float roll;

    // ------------------------------------------------------------------ outputs
    /** Projected display window: centre, half axis x, half axis y (ndc, x scaled by the aspect). */
    final float[] halo = new float[6];

    void update() {
        float cx = 0f;
        float cy = 0f;
        for (float[] c : SCREEN) {
            cx += c[0] * 0.25f;
            cy += c[1] * 0.25f;
        }
        float hx = (SCREEN[1][0] + SCREEN[2][0] - SCREEN[0][0] - SCREEN[3][0]) * 0.25f;
        float hy = (SCREEN[0][1] + SCREEN[1][1] - SCREEN[2][1] - SCREEN[3][1]) * 0.25f;
        float[] c = toNdc(cx, cy);
        float[] px = toNdc(cx + hx, cy);
        float[] py = toNdc(cx, cy + hy);
        halo[0] = c[0];
        halo[1] = c[1];
        halo[2] = px[0] - c[0];
        halo[3] = px[1] - c[1];
        halo[4] = py[0] - c[0];
        halo[5] = py[1] - c[1];
    }

    /** Phone point -> ndc (x scaled by the aspect). */
    float[] toNdc(float lx, float ly) {
        float cs = (float) Math.cos(roll);
        float sn = (float) Math.sin(roll);
        float sx = x + (cs * lx - sn * ly) * scale;
        float sy = y + (sn * lx + cs * ly) * scale;
        return new float[]{sx / HALF, sy / HALF};
    }

    /** Ndc (x scaled by the aspect) -> phone point. */
    float[] toPhone(float nx, float ny) {
        float cs = (float) Math.cos(roll);
        float sn = (float) Math.sin(roll);
        float qx = (nx * HALF - x) / scale;
        float qy = (ny * HALF - y) / scale;
        return new float[]{cs * qx + sn * qy, -sn * qx + cs * qy};
    }

    /** Phone point -> display uv (0..1, v down), unclamped. */
    static float[] toScreen(float px, float py) {
        float[] m = INV;
        float u = m[0] * px + m[1] * py + m[2];
        float v = m[3] * px + m[4] * py + m[5];
        float w = m[6] * px + m[7] * py + m[8];
        return new float[]{u / w, v / w};
    }

    /** Whether a phone point is on the body of the phone (a rounded rectangle). */
    static boolean onPhone(float[] p) {
        float qx = Math.abs(p[0]) - PW + 0.09f;
        float qy = Math.abs(p[1]) - 1f + 0.09f;
        float out = (float) Math.hypot(Math.max(qx, 0f), Math.max(qy, 0f)) + Math.min(Math.max(qx, qy), 0f) - 0.09f;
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

    /**
     * The homography taking the unit square (u right, v down) onto the display corners, inverted: phone point to
     * display uv. Square to quad after Heckbert.
     */
    private static float[] inverseHomography() {
        double x0 = SCREEN[0][0], y0 = SCREEN[0][1];
        double x1 = SCREEN[1][0], y1 = SCREEN[1][1];
        double x2 = SCREEN[2][0], y2 = SCREEN[2][1];
        double x3 = SCREEN[3][0], y3 = SCREEN[3][1];
        double dx1 = x1 - x2, dx2 = x3 - x2, dx3 = x0 - x1 + x2 - x3;
        double dy1 = y1 - y2, dy2 = y3 - y2, dy3 = y0 - y1 + y2 - y3;
        double den = dx1 * dy2 - dx2 * dy1;
        double g = (dx3 * dy2 - dx2 * dy3) / den;
        double h = (dx1 * dy3 - dx3 * dy1) / den;
        // forward: [x y w] = M [u v 1]
        double a = x1 - x0 + g * x1, b = x3 - x0 + h * x3, c = x0;
        double d = y1 - y0 + g * y1, e = y3 - y0 + h * y3, f = y0;
        double[][] m = {{a, b, c}, {d, e, f}, {g, h, 1.0}};
        double det = m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
                - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
                + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
        double[][] inv = new double[3][3];
        inv[0][0] = (m[1][1] * m[2][2] - m[1][2] * m[2][1]) / det;
        inv[0][1] = (m[0][2] * m[2][1] - m[0][1] * m[2][2]) / det;
        inv[0][2] = (m[0][1] * m[1][2] - m[0][2] * m[1][1]) / det;
        inv[1][0] = (m[1][2] * m[2][0] - m[1][0] * m[2][2]) / det;
        inv[1][1] = (m[0][0] * m[2][2] - m[0][2] * m[2][0]) / det;
        inv[1][2] = (m[0][2] * m[1][0] - m[0][0] * m[1][2]) / det;
        inv[2][0] = (m[1][0] * m[2][1] - m[1][1] * m[2][0]) / det;
        inv[2][1] = (m[0][1] * m[2][0] - m[0][0] * m[2][1]) / det;
        inv[2][2] = (m[0][0] * m[1][1] - m[0][1] * m[1][0]) / det;
        float[] out = new float[9];
        for (int i = 0; i < 9; i++) {
            out[i] = (float) inv[i / 3][i % 3];
        }
        return out;
    }
}
