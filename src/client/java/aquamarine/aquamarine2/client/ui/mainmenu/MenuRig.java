package aquamarine.aquamarine2.client.ui.mainmenu;

/**
 * Pose of the hand holding the phone. The hand is a photograph and the phone is drawn into the hole it holds, so the
 * pose is a plain 2D placement of the two together: where the middle of the phone is, how big it is and how it is
 * turned. Stage units as before: the screen is 10 units tall, x grows to the right, y up, 0 in the middle.
 * <p>
 * Phone space (as in {@code menu_scene.fsh}): units of half the phone's height, y up, origin in its middle.
 */
final class MenuRig {
    /** Half height of the screen in stage units. */
    static final float HALF = 5f;

    static final float PW = 0.44f;
    static final float SCR_CX = 0f;
    static final float SCR_CY = 0.47f;
    static final float SCR_HX = 0.33f;
    static final float SCR_HY = 0.41f;
    static final float KEY_Y = -0.07f;
    static final float KEY_SIDE_X = 0.255f;
    static final float KEY_SIDE_R = 0.062f;
    static final float KEY_MID_R = 0.088f;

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
        float[] c = toNdc(SCR_CX, SCR_CY);
        float[] px = toNdc(SCR_CX + SCR_HX, SCR_CY);
        float[] py = toNdc(SCR_CX, SCR_CY + SCR_HY);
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
