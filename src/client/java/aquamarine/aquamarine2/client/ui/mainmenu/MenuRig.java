package aquamarine.aquamarine2.client.ui.mainmenu;

/**
 * Pose of the hand holding the phone: where the phone is, how it is turned, and where every joint of the hand is.
 * <p>
 * The phone lies across the palm; the four fingers wrap around its far (left) edge and the thumb comes over the near
 * edge onto the keys. The fingers are not posed by angles: each one follows the outline of the phone's cross-section
 * (inflated by the finger's thickness), so they hug the body whatever their lengths are. The thumb follows a cubic
 * curve from its root to a target on the face of the phone (resting, hovering over the power key, pressing it).
 * <p>
 * Spaces as in {@code menu_scene.fsh}: stage, phone space P, hand-local (the beta hand model, a left hand: P -> local is
 * a reflection, which makes it the right hand).
 */
final class MenuRig {
    static final float CAM_Z = 14f;
    static final float TAN_HALF = 0.35714287f;

    static final float PW = 0.68f;
    static final float PH = 1.40f;
    static final float PT = 0.10f;
    static final float RE = 0.07f;
    static final float SCR_CY = 0.43f;
    static final float SCR_HX = 0.53f;
    static final float SCR_HY = 0.66f;
    /** Hand-local position of the phone centre. */
    static final float CX = -0.5f;
    static final float CY = 1.70f;
    static final float CZ = 0.33f;

    private static final float[] FINGER_X = {-0.5f, -0.165f, 0.165f, 0.47f};
    private static final float[] FINGER_Y = {1.46f, 1.53f, 1.48f, 1.33f};
    private static final float[][] FINGER_LEN = {
            {0.6f, 0.38f, 0.29f}, {0.67f, 0.43f, 0.31f}, {0.63f, 0.4f, 0.29f}, {0.48f, 0.31f, 0.25f}};
    private static final float[][] FINGER_RAD = {
            {0.165f, 0.152f, 0.142f, 0.128f}, {0.17f, 0.158f, 0.147f, 0.132f},
            {0.16f, 0.148f, 0.138f, 0.124f}, {0.142f, 0.13f, 0.12f, 0.108f}};
    private static final float[] THUMB_RAD = {0.22f, 0.19f, 0.165f, 0.14f};
    private static final float[] THUMB_BASE = {-0.56f, 0.36f, 0.14f};

    // ------------------------------------------------------------------ inputs
    float x;
    float y;
    float z;
    float scale = 1.6f;
    float yaw;
    float pitch;
    float roll;
    /** 0 thumb resting next to the keys, 1 hovering over the power key. */
    float thumbHover;
    /** 0..1 pressing the power key. */
    float thumbPress;
    /** Seconds, for the small idle movements of the fingers. */
    float clock;

    // ------------------------------------------------------------------ outputs
    /** P -> stage rotation, row major. */
    final float[] rot = new float[9];
    final float[] dig = new float[60];
    final float[] digR = new float[20];
    final float[] digB = new float[20];
    final float[] digLat = new float[15];
    final float[] wrist = new float[3];
    final float[] elbow = new float[3];
    final float[] bound = new float[4];
    final float[] capA = new float[3];
    final float[] capB = new float[3];
    float capR;
    final float[] screenPos = new float[3];
    final float[] screenN = new float[3];
    /** Projected display window: centre, half axis x, half axis y (ndc, x scaled by the aspect). */
    final float[] halo = new float[6];

    void update() {
        rotation(yaw, pitch, roll, rot);
        fingers();
        thumb();
        bounds();

        // forearm: from the wrist down and to the right, out of the frame
        float wx = 2.05f, wy = -0.5f, wz = -0.33f;
        float dx = 0.42f, dy = -0.88f, dz = -0.22f;
        float dl = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        wrist[0] = wx;
        wrist[1] = wy;
        wrist[2] = wz;
        elbow[0] = wx + dx / dl * 7f;
        elbow[1] = wy + dy / dl * 7f;
        elbow[2] = wz + dz / dl * 7f;
        toStage(wx, wy, wz, capA);
        toStage(elbow[0], elbow[1], elbow[2], capB);
        capR = 0.78f * scale;
        float[] c = new float[3];
        toStage(0.62f, -0.12f, 0.05f, c);
        bound[0] = c[0];
        bound[1] = c[1];
        bound[2] = c[2];
        bound[3] = 2.3f * scale;

        toStage(0f, SCR_CY, PT, screenPos);
        screenN[0] = rot[2];
        screenN[1] = rot[5];
        screenN[2] = rot[8];
        float[] p = new float[2];
        float[] px = new float[2];
        float[] py = new float[2];
        project(0f, SCR_CY, PT, p);
        project(SCR_HX, SCR_CY, PT, px);
        project(0f, SCR_CY + SCR_HY, PT, py);
        halo[0] = p[0];
        halo[1] = p[1];
        halo[2] = px[0] - p[0];
        halo[3] = px[1] - p[1];
        halo[4] = py[0] - p[0];
        halo[5] = py[1] - p[1];
    }

    /** P point -> stage. */
    void toStage(float px, float py, float pz, float[] out) {
        float sx = px * scale;
        float sy = py * scale;
        float sz = pz * scale;
        out[0] = x + rot[0] * sx + rot[1] * sy + rot[2] * sz;
        out[1] = y + rot[3] * sx + rot[4] * sy + rot[5] * sz;
        out[2] = z + rot[6] * sx + rot[7] * sy + rot[8] * sz;
    }

    /** P point -> ndc (x scaled by the aspect). */
    void project(float px, float py, float pz, float[] out) {
        float[] s = new float[3];
        toStage(px, py, pz, s);
        float k = 1f / Math.max(0.5f, CAM_Z - s[2]) / TAN_HALF;
        out[0] = s[0] * k;
        out[1] = s[1] * k;
    }

    // ------------------------------------------------------------------ digits

    private void fingers() {
        float yE = CY + PW;
        float zb = CZ - PT;
        float zf = CZ + PT;
        float[] pt = new float[2];
        for (int f = 0; f < 4; f++) {
            int o = f * 12;
            dig[o] = FINGER_X[f];
            dig[o + 1] = FINGER_Y[f];
            dig[o + 2] = 0.02f;
            // a slow, barely visible shift of the grip, different for every finger
            float grip = 1f + 0.012f * (float) Math.sin(clock * 1.3f + f * 1.7f)
                    + 0.006f * (float) Math.sin(clock * 3.1f + f * 0.9f);
            float s = 0f;
            for (int j = 0; j < 3; j++) {
                s += FINGER_LEN[f][j] * grip;
                float r = FINGER_RAD[f][j + 1];
                contour(FINGER_Y[f], s, r, yE, zb, zf, pt);
                dig[o + (j + 1) * 3] = FINGER_X[f] * (1f - 0.05f * (j + 1));
                dig[o + (j + 1) * 3 + 1] = pt[0];
                dig[o + (j + 1) * 3 + 2] = pt[1];
            }
            System.arraycopy(FINGER_RAD[f], 0, digR, f * 4, 4);
            digLat[f * 3] = 1f;
            digLat[f * 3 + 1] = 0f;
            digLat[f * 3 + 2] = 0f;
        }
    }

    /**
     * Point at arc length {@code s} along the cross-section of the phone inflated by {@code r} (hand-local y, z):
     * along the back from {@code y0}, round the far edge, then back along the face.
     */
    private static void contour(float y0, float s, float r, float yE, float zb, float zf, float[] out) {
        float yc = yE - RE;
        float big = RE + r;
        float la = Math.max(0f, yc - y0);
        if (s <= la) {
            out[0] = y0 + s;
            out[1] = zb - r;
            return;
        }
        s -= la;
        float arc = (float) (Math.PI * 0.5) * big;
        if (s <= arc) {
            double t = -Math.PI * 0.5 + s / big;
            out[0] = yc + big * (float) Math.cos(t);
            out[1] = zb + RE + big * (float) Math.sin(t);
            return;
        }
        s -= arc;
        float side = Math.max(0f, zf - zb - 2f * RE);
        if (s <= side) {
            out[0] = yE + r;
            out[1] = zb + RE + s;
            return;
        }
        s -= side;
        if (s <= arc) {
            double t = s / big;
            out[0] = yc + big * (float) Math.cos(t);
            out[1] = zf - RE + big * (float) Math.sin(t);
            return;
        }
        s -= arc;
        out[0] = yc - s;
        out[1] = zf + r;
    }

    private void thumb() {
        // targets on the face of the phone, in P
        float restX = 0.64f, restY = -0.88f, restZ = 0.27f;
        float hovX = 0.5f, hovY = -0.44f, hovZ = 0.52f;
        float preX = 0.45f, preY = -0.54f, preZ = 0.252f;
        float h = smooth(thumbHover);
        float pr = smooth(thumbPress);
        float tx = lerp(restX, hovX, h);
        float ty = lerp(restY, hovY, h);
        float tz = lerp(restZ, hovZ, h);
        tx = lerp(tx, preX, pr);
        ty = lerp(ty, preY, pr);
        tz = lerp(tz, preZ, pr);
        // idle: the thumb shifts a little on its rest
        float idle = (1f - h) * (1f - pr);
        ty += 0.015f * (float) Math.sin(clock * 0.8f) * idle;
        // P -> hand-local
        float lx = -ty + CX;
        float ly = -tx + CY;
        float lz = tz + CZ;

        float bx = THUMB_BASE[0], by = THUMB_BASE[1], bz = THUMB_BASE[2];
        float c1x = bx - 0.02f, c1y = by + 0.22f, c1z = bz + 0.5f;
        float c2x = lx - 0.08f, c2y = ly - 0.32f, c2z = lz + 0.16f;
        int o = 16 * 3;
        dig[o] = bx;
        dig[o + 1] = by;
        dig[o + 2] = bz;
        float[] ts = {0.38f, 0.71f, 1f};
        for (int j = 0; j < 3; j++) {
            float t = ts[j];
            float u = 1f - t;
            float a = u * u * u, b = 3f * u * u * t, c = 3f * u * t * t, d = t * t * t;
            dig[o + (j + 1) * 3] = a * bx + b * c1x + c * c2x + d * lx;
            dig[o + (j + 1) * 3 + 1] = a * by + b * c1y + c * c2y + d * ly;
            dig[o + (j + 1) * 3 + 2] = a * bz + b * c1z + c * c2z + d * lz;
        }
        System.arraycopy(THUMB_RAD, 0, digR, 16, 4);
        // lateral axis: the pad of the thumb faces the phone (-z local)
        float dx = lx - bx, dy = ly - by, dz = lz - bz;
        float dl = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        dx /= dl;
        dy /= dl;
        dz /= dl;
        float pbx = 0f, pby = 0f, pbz = -1f;
        float dot = pbx * dx + pby * dy + pbz * dz;
        pbx -= dot * dx;
        pby -= dot * dy;
        pbz -= dot * dz;
        float pl = (float) Math.sqrt(pbx * pbx + pby * pby + pbz * pbz);
        pbx /= pl;
        pby /= pl;
        pbz /= pl;
        digLat[12] = dy * pbz - dz * pby;
        digLat[13] = dz * pbx - dx * pbz;
        digLat[14] = dx * pby - dy * pbx;
    }

    private void bounds() {
        for (int f = 0; f < 5; f++) {
            int o = f * 12;
            float cx = (dig[o] + dig[o + 3] + dig[o + 6] + dig[o + 9]) / 4f;
            float cy = (dig[o + 1] + dig[o + 4] + dig[o + 7] + dig[o + 10]) / 4f;
            float cz = (dig[o + 2] + dig[o + 5] + dig[o + 8] + dig[o + 11]) / 4f;
            float r = 0f;
            for (int j = 0; j < 4; j++) {
                float ddx = dig[o + j * 3] - cx;
                float ddy = dig[o + j * 3 + 1] - cy;
                float ddz = dig[o + j * 3 + 2] - cz;
                r = Math.max(r, (float) Math.sqrt(ddx * ddx + ddy * ddy + ddz * ddz) + digR[f * 4 + j]);
            }
            digB[f * 4] = cx;
            digB[f * 4 + 1] = cy;
            digB[f * 4 + 2] = cz;
            digB[f * 4 + 3] = r + 0.08f;
        }
    }

    // ------------------------------------------------------------------ math

    /** Ry(yaw) * Rx(pitch) * Rz(roll), row major. */
    static void rotation(float yaw, float pitch, float roll, float[] out) {
        float cy = (float) Math.cos(yaw), sy = (float) Math.sin(yaw);
        float cp = (float) Math.cos(pitch), sp = (float) Math.sin(pitch);
        float cr = (float) Math.cos(roll), sr = (float) Math.sin(roll);
        float[] ry = {cy, 0, sy, 0, 1, 0, -sy, 0, cy};
        float[] rx = {1, 0, 0, 0, cp, -sp, 0, sp, cp};
        float[] rz = {cr, -sr, 0, sr, cr, 0, 0, 0, 1};
        float[] t = new float[9];
        mul(ry, rx, t);
        mul(t, rz, out);
    }

    static void mul(float[] a, float[] b, float[] out) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                out[r * 3 + c] = a[r * 3] * b[c] + a[r * 3 + 1] * b[3 + c] + a[r * 3 + 2] * b[6 + c];
            }
        }
    }

    static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    static float smooth(float t) {
        t = Math.max(0f, Math.min(1f, t));
        return t * t * (3f - 2f * t);
    }
}
