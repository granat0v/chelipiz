package zombie.client.ui;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.ui.anim.Easing;

/**
 * The switch of the client, shared by the ClickGui, the HUD and the menus. Styled as a wide pill
 * track with an elongated white capsule knob that sits inset evenly from the edges and stretches
 * subtly as it travels between off and on.
 */
public final class Switch {
    private Switch() {
    }

    /** Track with its top-left corner at (x, y); t is the animated on-state, hover in [0, 1]. */
    public static void draw(Canvas c, float x, float y, float w, float h, float t, float hover) {
        float e = Easing.clamp01(t);
        float trackR = h * 0.5f;
        int offTrack = Theme.DARK ? Colors.lerp(0xFF3A3C41, 0xFF474A50, hover)
                : Colors.lerp(Theme.CONTROL, Theme.SURFACE_ACTIVE, hover);
        Shape track = Shape.rect(x, y, w, h, trackR);
        if (e >= 0.999f) {
            c.fill(track, Theme.accent);
        } else {
            c.fill(track, offTrack);
            if (e > 0.001f) {
                burnCells(c, x, y, w, h, trackR, e);
            }
        }
        c.stroke(track, 0.5f, Colors.alpha(0xFFFFFFFF, Theme.DARK ? 0.06f + 0.05f * hover : 0.14f));

        float inset = Math.max(1.25f, h * 0.11f);
        float knobH = Math.max(2f, h - inset * 2f);
        float travel = (float) Math.sin(Math.PI * e);
        float baseW = Math.min(w - inset * 2f - Math.max(2f, h * 0.25f), Math.max(knobH * 1.35f, w * 0.56f));
        float knobW = Math.min(w - inset * 2f, baseW * (1f + 0.09f * travel + 0.03f * hover));
        float minX = x + inset;
        float maxX = x + w - inset - knobW;
        float kx = minX + (maxX - minX) * e;
        float ky = y + inset;
        float kr = knobH * 0.5f;

        Shape knob = Shape.rect(kx, ky, knobW, knobH, kr);
        c.shadow(Shape.rect(kx, ky + 0.35f, knobW, knobH, kr), Math.max(1.8f, h * 0.2f), 0x38000000, false);
        int knobCol = Colors.lerp(Theme.DARK ? 0xFFF7F8FA : Theme.KNOB, Theme.KNOB, e);
        c.fill(knob, knobCol);
    }

    /**
     * Ragged-edge dissolve: the accent burns in cell by cell along a noisy front, like
     * lit paper — in the theme accent, never black. The same front recedes when the
     * switch turns off, so enabling and disabling read as inverse burns.
     */
    private static void burnCells(Canvas c, float x, float y, float w, float h, float r, float e) {
        float cell = 3f;
        int cols = Math.max(1, Math.round(w / cell));
        int rows = Math.max(1, Math.round(h / cell));
        float cw = w / cols;
        float ch = h / rows;
        float front = e * 1.35f - 0.35f;
        for (int iy = 0; iy < rows; iy++) {
            for (int ix = 0; ix < cols; ix++) {
                float hn = hash01(ix * 31 + 7, iy * 57 + 3);
                float fx = cols > 1 ? ix / (float) (cols - 1) : 0f;
                if (hn + fx * 0.25f >= front) {
                    continue;
                }
                float cx = x + (ix + 0.5f) * cw;
                float cy = y + (iy + 0.5f) * ch;
                float px = Math.max(x + r, Math.min(x + w - r, cx));
                float py = Math.max(y + r, Math.min(y + h - r, cy));
                float dx = cx - px;
                float dy = cy - py;
                if (dx * dx + dy * dy > r * r) {
                    continue;
                }
                c.rect(x + ix * cw, y + iy * ch, cw + 0.6f, ch + 0.6f, 0f, Theme.accent);
            }
        }
    }

    private static float hash01(int a, int b) {
        int h = a * 374761393 + b * 668265263;
        h = (h ^ (h >>> 13)) * 1274126177;
        return ((h >>> 8) & 0xFFFFFF) / 16777216f;
    }
}
