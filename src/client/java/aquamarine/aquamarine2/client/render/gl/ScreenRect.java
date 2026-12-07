package aquamarine.aquamarine2.client.render.gl;

import aquamarine.aquamarine2.client.render.world.WorldProjection;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Screen-space bounds of a few world boxes, used to scissor full-screen post passes down to the pixels an effect can
 * actually touch (a player's chams, ...). Everything outside keeps the frame as it was, which is exactly what those
 * passes would have written there anyway.
 */
public final class ScreenRect {
    private final float[] ndc = new float[3];
    private float minX;
    private float minY;
    private float maxX;
    private float maxY;
    private boolean full;
    private boolean empty;

    public void reset() {
        minX = Float.MAX_VALUE;
        minY = Float.MAX_VALUE;
        maxX = -Float.MAX_VALUE;
        maxY = -Float.MAX_VALUE;
        full = false;
        empty = true;
    }

    /** Adds a world-space box; a corner behind the camera makes the rect cover the whole screen. */
    public void add(double x0, double y0, double z0, double x1, double y1, double z1) {
        if (full) {
            return;
        }
        for (int i = 0; i < 8; i++) {
            double x = (i & 1) == 0 ? x0 : x1;
            double y = (i & 2) == 0 ? y0 : y1;
            double z = (i & 4) == 0 ? z0 : z1;
            if (!WorldProjection.project(x, y, z, ndc)) {
                full = true;
                return;
            }
            minX = Math.min(minX, ndc[0]);
            minY = Math.min(minY, ndc[1]);
            maxX = Math.max(maxX, ndc[0]);
            maxY = Math.max(maxY, ndc[1]);
            empty = false;
        }
    }

    /** Marks the whole screen (unknown bounds). */
    public void setFull() {
        full = true;
    }

    /**
     * Enables a scissor box around the bounds, padded by {@code padPx} pixels. Returns false when nothing of it is on
     * screen (the pass can be skipped). Leaves the scissor disabled when the bounds cover (nearly) the whole screen.
     */
    public boolean apply(int width, int height, int padPx) {
        if (full) {
            glDisable(GL_SCISSOR_TEST);
            return true;
        }
        if (empty) {
            return false;
        }
        int x0 = (int) Math.floor((minX * 0.5f + 0.5f) * width) - padPx;
        int y0 = (int) Math.floor((minY * 0.5f + 0.5f) * height) - padPx;
        int x1 = (int) Math.ceil((maxX * 0.5f + 0.5f) * width) + padPx;
        int y1 = (int) Math.ceil((maxY * 0.5f + 0.5f) * height) + padPx;
        x0 = Math.max(0, x0);
        y0 = Math.max(0, y0);
        x1 = Math.min(width, x1);
        y1 = Math.min(height, y1);
        if (x1 <= x0 || y1 <= y0) {
            return false;
        }
        if ((long) (x1 - x0) * (y1 - y0) > (long) width * height * 9 / 10) {
            glDisable(GL_SCISSOR_TEST);
            return true;
        }
        glEnable(GL_SCISSOR_TEST);
        glScissor(x0, y0, x1 - x0, y1 - y0);
        return true;
    }
}
