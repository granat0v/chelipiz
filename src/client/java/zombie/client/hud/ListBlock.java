package zombie.client.hud;

import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.ui.anim.Anim;

/**
 * Shared single-view layout for list-like HUD blocks (effects, info column, cooldowns, armor column,
 * key binds): one airy Liquid Glass card with an optional minimalist {@link HudHeader} (glowing
 * accent micro-notch, icon, title and fading hairline divider) and rows floating directly on the
 * glass without nested inner boxes. Automatically mirrors horizontally when placed on the right edge.
 */
public final class ListBlock {
    public static final float ICON = 13.5f;
    private static final float SIDE = 8.5f;
    private static final float TEXT_GAP = 6.5f;
    private static final float PAD_V = 6f;
    private static final float HEAD_H = HudHeader.HEIGHT + 2f;
    private static final float HEAD_GAP = 3.5f;
    private static final float NOTCH_INSET = 4.5f;

    /** Row contents supplied by the element. */
    public interface Rows {
        int count();

        void icon(Canvas c, int index, float cx, float cy);

        /** Draws the row between {@code x} and {@code right}, vertically centered on {@code cy}. */
        void content(Canvas c, int index, float x, float right, float cy);
    }

    /** Row height inside the unified glass card. */
    public float rowH = HudStyle.ROW;
    private final Anim head = new Anim(1f, 12f);
    private final Anim side = new Anim(0f, 10f);
    private boolean mirror;
    private boolean snapped;

    /** Sets the targets for this frame; call before measuring. */
    public void update(boolean header, boolean mirror, float dt) {
        this.mirror = mirror;
        float h = header ? 1f : 0f;
        float m = mirror ? 1f : 0f;
        if (!snapped) {
            snapped = true;
            head.snap(h);
            side.snap(m);
        }
        head.update(dt, h);
        side.update(dt, m);
    }

    /** Whether icons sit on the right edge (row text then leans right too). */
    public boolean mirrored() {
        return mirror;
    }

    private float iconSide() {
        return SIDE + ICON + TEXT_GAP;
    }

    private float farSide() {
        return SIDE;
    }

    private float firstRowOffset() {
        float hd = head.get();
        return PAD_V * (1f - hd) + (HEAD_H + HEAD_GAP) * hd;
    }

    private float bottomPad() {
        return PAD_V;
    }

    /** Icon column center for a block at {@code x} of width {@code w}. */
    public float iconCx(float x, float w) {
        return lerp(x + SIDE + ICON * 0.5f, x + w - SIDE - ICON * 0.5f, side.get());
    }

    /** Vertical center of row {@code i} for a block at {@code y}. */
    public float rowCy(float y, int i) {
        return y + firstRowOffset() + i * rowH + rowH * 0.5f;
    }

    /** Total width for rows whose content needs {@code contentW}; the header may widen the card. */
    public float width(float contentW, String title) {
        float rows = iconSide() + contentW + farSide();
        float header = head.get() > 0.01f ? NOTCH_INSET + iconSide() + HudHeader.titleWidth(title, 1f) + farSide() + 6f : 0f;
        return Math.max(rows, header);
    }

    public float height(int rows) {
        return firstRowOffset() + Math.max(0, rows) * rowH + bottomPad();
    }

    public void render(Canvas c, HudFrame frame, float x, float y, float w, float h, HudHeader hh, int icon, String title,
                       Rows rows, float dt) {
        float hd = head.get();
        float m = side.get();
        int n = rows.count();
        boolean showHeader = hd > 0.01f;
        float first = y + firstRowOffset();
        float iconCx = iconCx(x, w);
        float textLeft = lerp(x + iconSide(), x + farSide(), m);
        float textRight = lerp(x + w - farSide(), x + w - iconSide(), m);

        HudStyle.card(c, Shape.rect(x, y, w, h, HudStyle.R_CARD));

        c.pushClip(x, y, w, h);
        if (showHeader) {
            float cy = y + HEAD_H * 0.5f + 0.5f;
            float notchX = lerp(x + NOTCH_INSET, x + w - NOTCH_INSET, m);
            c.pushAlpha(hd);
            hh.notch(c, notchX, cy, 1f);
            float hIconCx = lerp(x + NOTCH_INSET + 4f + HudHeader.TILE * 0.5f,
                    x + w - NOTCH_INSET - 4f - HudHeader.TILE * 0.5f, m);
            hh.tile(c, icon, hIconCx, cy, 1f);
            float tw = HudHeader.titleWidth(title, 1f);
            float tx = m > 0.5f ? hIconCx - HudHeader.TILE * 0.5f - 5f - tw : hIconCx + HudHeader.TILE * 0.5f + 5f;
            hh.title(c, title, tx, cy, 1f, m > 0.5f);
            if (n > 0) {
                hh.divider(c, x + SIDE, y + HEAD_H, w - SIDE * 2f);
            }
            c.popAlpha();
        }
        for (int i = 0; i < n; i++) {
            float cy = first + i * rowH + rowH * 0.5f;
            if (cy - rowH * 0.5f > y + h) {
                break;
            }
            rows.icon(c, i, iconCx, cy);
            rows.content(c, i, textLeft, textRight, cy);
        }
        c.popClip();
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
