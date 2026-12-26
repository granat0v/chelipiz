package zombie.client.render.gl;

import zombie.client.render.world.WorldProjection;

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

    /** Adds a world-space box; only a box straddling the camera plane falls back to the whole screen. */
    public void add(double x0, double y0, double z0, double x1, double y1, double z1) {
        if (full) {
            return;
        }
        int behind = 0;
        float bMinX = Float.MAX_VALUE;
        float bMinY = Float.MAX_VALUE;
        float bMaxX = -Float.MAX_VALUE;
        float bMaxY = -Float.MAX_VALUE;
        for (int i = 0; i < 8; i++) {
            double x = (i & 1) == 0 ? x0 : x1;
            double y = (i & 2) == 0 ? y0 : y1;
            double z = (i & 4) == 0 ? z0 : z1;
            if (!WorldProjection.project(x, y, z, ndc)) {
                behind++;
                continue;
            }
            bMinX = Math.min(bMinX, ndc[0]);
            bMinY = Math.min(bMinY, ndc[1]);
            bMaxX = Math.max(bMaxX, ndc[0]);
            bMaxY = Math.max(bMaxY, ndc[1]);
        }
        if (behind == 8) {
            return;
        }
        if (behind > 0) {
            full = true;
            return;
        }
        minX = Math.min(minX, bMinX);
        minY = Math.min(minY, bMinY);
        maxX = Math.max(maxX, bMaxX);
        maxY = Math.max(maxY, bMaxY);
        empty = false;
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

    /** Returns true when at least one pixel of the bounds (with {@code padPx} padding) lies on screen. */
    public boolean visible(int width, int height, int padPx) {
        if (full) {
            return true;
        }
        if (empty) {
            return false;
        }
        int x0 = Math.max(0, (int) Math.floor((minX * 0.5f + 0.5f) * width) - padPx);
        int y0 = Math.max(0, (int) Math.floor((minY * 0.5f + 0.5f) * height) - padPx);
        int x1 = Math.min(width, (int) Math.ceil((maxX * 0.5f + 0.5f) * width) + padPx);
        int y1 = Math.min(height, (int) Math.ceil((maxY * 0.5f + 0.5f) * height) + padPx);
        return x1 > x0 && y1 > y0;
    }

    /** Blits only the padded screen region from the currently bound read FBO to the draw FBO. */
    public boolean blit(int width, int height, int padPx) {
        if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE
                || glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
            return false;
        }
        if (full) {
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
            return true;
        }
        if (empty) {
            return false;
        }
        int x0 = Math.max(0, (int) Math.floor((minX * 0.5f + 0.5f) * width) - padPx);
        int y0 = Math.max(0, (int) Math.floor((minY * 0.5f + 0.5f) * height) - padPx);
        int x1 = Math.min(width, (int) Math.ceil((maxX * 0.5f + 0.5f) * width) + padPx);
        int y1 = Math.min(height, (int) Math.ceil((maxY * 0.5f + 0.5f) * height) + padPx);
        if (x1 <= x0 || y1 <= y0) {
            return false;
        }
        if ((long) (x1 - x0) * (y1 - y0) > (long) width * height * 9 / 10) {
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
            return true;
        }
        glBlitFramebuffer(x0, y0, x1, y1, x0, y0, x1, y1, GL_COLOR_BUFFER_BIT, GL_NEAREST);
        return true;
    }
}
