package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;

/**
 * Shared layout of list-like HUD blocks (effects, the info column, cooldowns, armor, binds): an optional
 * {@link HudHeader} and rows that start with an icon, in one of the three views of {@link HudStyle}.
 * <ul>
 *   <li>whole: one card; the header sits on the card and the rows on one lighter inner surface under it, like a
 *       module card in the ClickGui;</li>
 *   <li>semi-split: still one card, but every row is an inner piece of its own and the icons stand in an inner
 *       column. The column can be held and dragged to the left or the right edge, and the row text leans to the
 *       side it is on;</li>
 *   <li>split: the header and every row are separate small cards of one group; the header card is larger.</li>
 * </ul>
 * Nothing switches at once: geometry and surfaces blend between the views, so a change is one motion.
 */
public final class ListBlock {
    public static final float ICON = 14f;
    /** Room between the edge of a card and the icon or the text. */
    private static final float SIDE = 7f;
    private static final float TEXT_GAP = 6f;
    private static final float SPINE = 20f;
    private static final float INSET = HudStyle.INSET;
    private static final float GAP_SEMI = HudStyle.GAP_SEMI;
    private static final float GAP_SPLIT = HudStyle.GAP_SPLIT;
    private static final float PAD_PLAIN = 4f;
    /** Vertical room inside the inner surface of a whole block, above the first and below the last row. */
    private static final float INNER_PAD = 2f;
    private static final float HEAD_FULL = 20f;
    private static final float HEAD_SEMI = 21f;
    private static final float HEAD_SPLIT = HudHeader.HEIGHT_PIECE;
    private static final float PIECE_R = 4f;

    /** Row contents supplied by the element. */
    public interface Rows {
        int count();

        void icon(Canvas c, int index, float cx, float cy);

        /** Draws the row between {@code x} and {@code right}, vertically centered on {@code cy}. */
        void content(Canvas c, int index, float x, float right, float cy);
    }

    /** Row height of the whole view; the pieces of the other views are a little taller. */
    public float rowH = HudStyle.ROW;
    private final Anim full = new Anim(1f, 11f);
    private final Anim semi = new Anim(0f, 11f);
    private final Anim split = new Anim(0f, 11f);
    private final Anim head = new Anim(0f, 12f);
    private final Anim side = new Anim(0f, 10f);
    /** Where the icon column is: 0 at the left edge, 1 at the right one. Follows the hand while dragged. */
    private final Anim spinePos = new Anim(0f, 13f);
    private final Anim lift = new Anim(0f, 14f);
    private boolean mirror;
    private boolean snapped;

    private boolean dragging;
    private float dragW;
    private float dragLeft;
    private float grab;

    /** Sets the targets for this frame; call before measuring. */
    public void update(HudElement.View view, boolean header, float dt) {
        update(view, header, false, dt);
    }

    /** Same, with the icons on the right edge when {@code mirror} is set. */
    public void update(HudElement.View view, boolean header, boolean mirror, float dt) {
        if (dragging) {
            mirror = dragLeft + SPINE * 0.5f > dragW * 0.5f;
        }
        this.mirror = mirror;
        float f = view == HudElement.View.FULL ? 1f : 0f;
        float s = view == HudElement.View.SEMI ? 1f : 0f;
        float p = view == HudElement.View.SPLIT ? 1f : 0f;
        float h = header ? 1f : 0f;
        float m = mirror ? 1f : 0f;
        if (!snapped) {
            snapped = true;
            full.snap(f);
            semi.snap(s);
            split.snap(p);
            head.snap(h);
            side.snap(m);
            spinePos.snap(m);
        }
        if (view != HudElement.View.SEMI && dragging) {
            dragging = false;
        }
        full.update(dt, f);
        semi.update(dt, s);
        split.update(dt, p);
        head.update(dt, h);
        side.update(dt, m);
        lift.update(dt, dragging ? 1f : 0f);
        if (dragging) {
            spinePos.snap((dragLeft - INSET) / Math.max(1f, dragW - INSET * 2f - SPINE));
        } else {
            spinePos.update(dt, m);
        }
    }

    /** Whether the icons sit on the right (the row text should then lean right too). */
    public boolean mirrored() {
        return mirror;
    }

    // ---------------------------------------------------------------- view weights

    private float wf() {
        float sum = full.get() + semi.get() + split.get();
        return sum <= 0.001f ? 1f : full.get() / sum;
    }

    private float ws() {
        float sum = full.get() + semi.get() + split.get();
        return sum <= 0.001f ? 0f : semi.get() / sum;
    }

    private float wp() {
        float sum = full.get() + semi.get() + split.get();
        return sum <= 0.001f ? 0f : split.get() / sum;
    }

    private float mix(float f, float s, float p) {
        return f * wf() + s * ws() + p * wp();
    }

    // ---------------------------------------------------------------- dragging the icon column

    private float spineLeftLocal(float w) {
        return INSET + Math.max(0f, w - INSET * 2f - SPINE) * spinePos.get();
    }

    /** Starts dragging the icon column if it is under the local point (semi-split only). */
    public boolean grabSpine(float lx, float ly, float w, float h) {
        if (semi.get() < 0.9f) {
            return false;
        }
        float left = spineLeftLocal(w);
        if (lx < left - 2f || lx > left + SPINE + 2f || ly < 0f || ly > h) {
            return false;
        }
        dragging = true;
        dragW = w;
        dragLeft = left;
        grab = lx - left;
        return true;
    }

    public void dragSpine(float lx) {
        if (dragging) {
            dragLeft = Math.max(INSET, Math.min(dragW - INSET - SPINE, lx - grab));
        }
    }

    /** Ends the drag; returns the side it was dropped on (true = right), or null when cancelled or not dragging. */
    public Boolean releaseSpine(float lx) {
        if (!dragging) {
            return null;
        }
        dragging = false;
        if (Float.isNaN(lx)) {
            return null;
        }
        dragSpine(lx);
        return dragLeft + SPINE * 0.5f > dragW * 0.5f;
    }

    public boolean draggingSpine() {
        return dragging;
    }

    /** Whether the local point is over the icon column of a semi-split block (for the cursor). */
    public boolean overSpine(float lx, float ly, float w, float h) {
        if (semi.get() < 0.9f) {
            return false;
        }
        float left = spineLeftLocal(w);
        return lx >= left && lx <= left + SPINE && ly >= 0f && ly <= h;
    }

    // ---------------------------------------------------------------- geometry

    /** Room on the icon side before the row text starts. */
    private float iconSide() {
        return mix(SIDE + ICON + TEXT_GAP, INSET + SPINE + GAP_SEMI + TEXT_GAP, SIDE + ICON + TEXT_GAP);
    }

    /** Room on the far side after the row text ends. */
    private float farSide() {
        return mix(SIDE, INSET + TEXT_GAP, SIDE);
    }

    private float rowHeight() {
        return mix(rowH, rowH + 2f, rowH + 3f);
    }

    private float rowStep() {
        return rowHeight() + mix(0f, GAP_SEMI, GAP_SPLIT);
    }

    private float headHeight() {
        return mix(HEAD_FULL, HEAD_SEMI, HEAD_SPLIT);
    }

    private float headScale() {
        return mix(1f, 1.06f, HudHeader.PIECE_SCALE);
    }

    /** Offset of the first row's top from the top of the block. */
    private float firstRow() {
        float hd = head.get();
        float f = PAD_PLAIN * (1f - hd) + (HEAD_FULL + INNER_PAD) * hd;
        float s = INSET + (HEAD_SEMI + GAP_SEMI) * hd;
        float p = (HEAD_SPLIT + GAP_SPLIT) * hd;
        return mix(f, s, p);
    }

    private float bottomPad() {
        float hd = head.get();
        return mix(PAD_PLAIN * (1f - hd) + (INNER_PAD + INSET) * hd, INSET, 0f);
    }

    private float spineLeft(float x, float w) {
        return x + spineLeftLocal(w);
    }

    /** Icon column center for a block at x of width w (valid after {@link #update}). */
    public float iconCx(float x, float w) {
        float m = side.get();
        float loose = lerp(x + SIDE + ICON * 0.5f, x + w - SIDE - ICON * 0.5f, m);
        float onSpine = spineLeft(x, w) + SPINE * 0.5f;
        return lerp(loose, onSpine, ws());
    }

    /** Icon column center for an unmirrored block at x. */
    public float iconCx(float x) {
        return x + mix(SIDE + ICON * 0.5f, INSET + SPINE * 0.5f, SIDE + ICON * 0.5f);
    }

    /** Vertical center of row {@code i} for a block at y. */
    public float rowCy(float y, int i) {
        return y + firstRow() + i * rowStep() + rowHeight() * 0.5f;
    }

    /** Total width for rows whose content needs {@code contentW}; the header may need more. */
    public float width(float contentW, String title) {
        float rows = iconSide() + contentW + farSide();
        float header = head.get() > 0.01f ? iconSide() + HudHeader.titleWidth(title, headScale()) + farSide() + 8f : 0f;
        return Math.max(rows, header);
    }

    public float height(int rows) {
        return firstRow() + rows * rowHeight() + Math.max(0, rows - 1) * (rowStep() - rowHeight()) + bottomPad();
    }

    public void render(Canvas c, HudFrame frame, float x, float y, float w, float h, HudHeader hh, int icon, String title,
                       Rows rows, float dt) {
        float wf = wf();
        float ws = ws();
        float wp = wp();
        float hd = head.get();
        float m = side.get();
        int n = rows.count();
        boolean showHeader = hd > 0.01f;
        float rowHeight = rowHeight();
        float step = rowStep();
        float first = y + firstRow();
        float headH = headHeight();
        float k = headScale();
        float iconCx = iconCx(x, w);
        float textLeft = lerp(x + iconSide(), x + farSide(), m);
        float textRight = lerp(x + w - farSide(), x + w - iconSide(), m);

        // ---------------------------------------------------------------- surfaces
        float body = wf + ws;
        if (body > 0.01f) {
            c.pushAlpha(body);
            Shape card = Shape.rect(x, y, w, h, HudStyle.R_CARD);
            HudStyle.card(c, card);
            c.popAlpha();
        }
        if (wf > 0.01f && showHeader && n > 0) {
            // the rows' surface under the header
            c.pushAlpha(wf * hd);
            float top = y + HEAD_FULL;
            HudStyle.inner(c, Shape.rect(x + INSET, top, w - INSET * 2f, y + h - INSET - top, HudStyle.R_INNER));
            c.popAlpha();
        }
        if (ws > 0.01f) {
            c.pushAlpha(ws);
            float spineX = spineLeft(x, w);
            float lifted = lift.get();
            float pieceX = lerp(spineX + SPINE + GAP_SEMI, x + INSET, m);
            float pieceRight = lerp(x + w - INSET, spineX - GAP_SEMI, m);
            for (int i = 0; i < n; i++) {
                float top = first + i * step;
                boolean last = i == n - 1;
                boolean firstPiece = i == 0 && !showHeader;
                float outTop = firstPiece ? HudStyle.R_INNER : PIECE_R;
                float outBottom = last ? HudStyle.R_INNER : PIECE_R;
                // the corners on the outer side follow the card; the ones by the column stay small
                Shape piece = Shape.rect(pieceX, top, pieceRight - pieceX, rowHeight).radii(
                        lerp(PIECE_R, outTop, m), lerp(outTop, PIECE_R, m),
                        lerp(outBottom, PIECE_R, m), lerp(PIECE_R, outBottom, m));
                HudStyle.inner(c, piece);
            }
            Shape column = Shape.rect(spineX, y + INSET, SPINE, h - INSET * 2f, HudStyle.R_INNER);
            if (lifted > 0.01f) {
                c.shadow(column, 10f, Colors.alpha(Theme.SHADOW, 0.5f * lifted), true);
                HudStyle.material(c, column);
            }
            HudStyle.innerLit(c, column, 0.35f + 0.4f * lifted);
            if (lifted > 0.01f) {
                c.stroke(column, 1f, Colors.alpha(Theme.accent, 0.5f * lifted));
            }
            c.popAlpha();
        }
        if (wp > 0.01f) {
            c.pushAlpha(wp);
            if (showHeader) {
                c.pushAlpha(hd);
                HudStyle.card(c, Shape.rect(x, y, w, headH * hd, HudStyle.R_PIECE + 1f));
                c.popAlpha();
            }
            for (int i = 0; i < n; i++) {
                HudStyle.card(c, Shape.rect(x, first + i * step, w, rowHeight, HudStyle.R_PIECE));
            }
            c.popAlpha();
        }

        // ---------------------------------------------------------------- contents
        c.pushClip(x, y, w, h);
        if (showHeader) {
            float headTop = y + mix(0f, INSET, 0f);
            float cy = headTop + headH * hd * 0.5f + mix(0.5f, 0f, 0f);
            c.pushAlpha(hd);
            hh.tile(c, icon, iconCx, cy, k);
            if (m > 0.5f) {
                hh.title(c, title, textRight - HudHeader.titleWidth(title, k), cy, k, true);
            } else {
                hh.title(c, title, textLeft, cy, k, false);
            }
            c.popAlpha();
        }
        for (int i = 0; i < n; i++) {
            float cy = first + i * step + rowHeight * 0.5f;
            if (cy - rowHeight * 0.5f > y + h) {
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
