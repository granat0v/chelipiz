package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;

/**
 * Shared layout of list-like HUD blocks (effects, the info column, cooldowns, armor, binds): an
 * optional {@link HudHeader} and rows that start with an icon, in one of the three views.
 * <ul>
 *   <li>whole: one panel, the header inside over a fading hairline;</li>
 *   <li>semi-split: the panel is cut by thin straight gaps into a column for the icons and one piece
 *       per row; only the four outer corners stay round, the cut corners are tight, so it still reads
 *       as one body. The icon column can be held and dragged to the left or the right edge, and the
 *       row text leans to the side it is on;</li>
 *   <li>split: the header and every row are separate cards of one group.</li>
 * </ul>
 * Nothing switches at once: the whole panel fades into the pieces while the gaps open and the column
 * grows, so a view change is one continuous motion.
 */
public final class ListBlock {
    public static final float ICON = 14f;
    private static final float SIDE = 7f;
    private static final float FULL_PAD = 5f;
    private static final float SPINE = 22f;
    private static final float SPINE_GAP = 2f;
    private static final float PIECE_R = 6f;
    /** Outer corners of the semi-split body. */
    private static final float BODY_R = 9f;
    /** Corners along the cuts of the semi-split body. */
    private static final float CUT_R = 3f;

    /** Row contents supplied by the element. */
    public interface Rows {
        int count();

        void icon(Canvas c, int index, float cx, float cy);

        /** Draws the row between {@code x} and {@code right}, vertically centered on {@code cy}. */
        void content(Canvas c, int index, float x, float right, float cy);
    }

    public float rowH = 20f;
    private final Anim full = new Anim(1f, 11f);
    private final Anim gap = new Anim(0f, 11f);
    private final Anim spine = new Anim(0f, 11f);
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
        float g = switch (view) {
            case FULL -> 0f;
            case SEMI -> SPINE_GAP;
            case SPLIT -> 3f;
        };
        float s = view == HudElement.View.SEMI ? 1f : 0f;
        float h = header ? 1f : 0f;
        float m = mirror ? 1f : 0f;
        if (!snapped) {
            snapped = true;
            full.snap(f);
            gap.snap(g);
            spine.snap(s);
            head.snap(h);
            side.snap(m);
            spinePos.snap(m);
        }
        if (view != HudElement.View.SEMI && dragging) {
            dragging = false;
        }
        full.update(dt, f);
        gap.update(dt, g);
        spine.update(dt, s);
        head.update(dt, h);
        side.update(dt, m);
        lift.update(dt, dragging ? 1f : 0f);
        if (dragging) {
            spinePos.snap(dragLeft / Math.max(1f, dragW - SPINE));
        } else {
            spinePos.update(dt, m);
        }
    }

    /** Whether the icons sit on the right (the row text should then lean right too). */
    public boolean mirrored() {
        return mirror;
    }

    // ---------------------------------------------------------------- dragging the icon column

    /** Starts dragging the icon column if it is under the local point (semi-split only). */
    public boolean grabSpine(float lx, float ly, float w, float h) {
        if (spine.get() < 0.9f) {
            return false;
        }
        float left = (w - SPINE) * spinePos.get();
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
            dragLeft = Math.max(0f, Math.min(dragW - SPINE, lx - grab));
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
        if (spine.get() < 0.9f) {
            return false;
        }
        float left = (w - SPINE) * spinePos.get();
        return lx >= left && lx <= left + SPINE && ly >= 0f && ly <= h;
    }

    // ---------------------------------------------------------------- geometry

    private float spineLeft(float x, float w) {
        return x + (w - SPINE * spine.get()) * spinePos.get();
    }

    /** Icon column center for a block at x of width w (valid after {@link #update}). */
    public float iconCx(float x, float w) {
        float m = side.get();
        float loose = lerp(x + SIDE + ICON * 0.5f, x + w - SIDE - ICON * 0.5f, m);
        float onSpine = spineLeft(x, w) + SPINE * spine.get() * 0.5f;
        return lerp(loose, onSpine, spine.get());
    }

    /** Icon column center for an unmirrored block at x. */
    public float iconCx(float x) {
        return x + lerp(SIDE + ICON * 0.5f, SPINE * 0.5f, spine.get());
    }

    /** Vertical center of row {@code i} for a block at y. */
    public float rowCy(float y, int i) {
        return y + FULL_PAD * full.get() + headerBlock() + i * (rowH + gap.get()) + rowH * 0.5f;
    }

    /** Room taken on the icon side before the row text starts. */
    private float iconSide() {
        return lerp(SIDE + ICON + 6f, SPINE + SPINE_GAP + SIDE, spine.get());
    }

    /** Size factor of the header: larger as a piece of its own. */
    private float headScale() {
        return lerp(HudHeader.PIECE_SCALE, 1f, full.get());
    }

    private float headHeight() {
        return lerp(HudHeader.HEIGHT_PIECE, HudHeader.HEIGHT, full.get());
    }

    /** Total width for rows whose content needs {@code contentW}; the header may need more. */
    public float width(float contentW, String title) {
        float rows = iconSide() + contentW + SIDE;
        float header = head.get() > 0.01f ? iconSide() + HudHeader.titleWidth(title, headScale()) + SIDE + 8f : 0f;
        return Math.max(rows, header);
    }

    private float headerBlock() {
        return head.get() * (headHeight() + gap.get() + 3f * full.get());
    }

    public float height(int rows) {
        float pad = FULL_PAD * full.get();
        float g = gap.get();
        return pad * 2f + headerBlock() + rows * rowH + Math.max(0, rows - 1) * g;
    }

    public void render(Canvas c, HudFrame frame, float x, float y, float w, float h, HudHeader hh, int icon, String title,
                       Rows rows, float dt) {
        float f = full.get();
        float g = gap.get();
        float s = spine.get();
        float hd = head.get();
        float m = side.get();
        float pad = FULL_PAD * f;
        float spineW = SPINE * s;
        float taken = spineW + SPINE_GAP * s;
        float spineX = spineLeft(x, w);
        float pieceX = lerp(x + taken, x, m);
        float pieceW = w - taken;
        float iconCx = iconCx(x, w);
        float textLeft = lerp(x + iconSide(), x + SIDE, m);
        float textRight = lerp(x + w - SIDE, x + w - iconSide(), m);
        int n = rows.count();
        float headTop = y + pad;
        float headH = headHeight() * hd;
        float k = headScale();
        float firstRow = y + pad + headerBlock();
        boolean showHeader = hd > 0.01f;
        int pieces = n + (showHeader ? 1 : 0);

        // ---------------------------------------------------------------- surfaces
        if (f > 0.01f) {
            c.pushAlpha(f);
            Shape panel = Shape.rect(x, y, w, h, 9f);
            frame.panel(c, panel);
            if (showHeader) {
                c.pushAlpha(hd);
                hh.haze(c, Shape.rect(x, y, w, pad + headH + 1.5f).radii(9f, 9f, 0f, 0f));
                c.popAlpha();
            }
            c.popAlpha();
        }
        if (f < 0.99f) {
            c.pushAlpha(1f - f);
            boolean withSpine = spineW > 1f;
            int shadow = Colors.alpha(Theme.SHADOW, 0.4f);
            float lifted = lift.get();
            for (int j = 0; j < pieces; j++) {
                c.shadow(piece(pieceX, pieceY(j, showHeader, headTop, firstRow, g), pieceW,
                        pieceH(j, showHeader, headH), j, pieces, s, m), 12f, shadow, true);
            }
            if (showHeader) {
                Shape card = piece(pieceX, headTop, pieceW, headH, 0, pieces, s, m);
                frame.surface(c, card);
                c.pushAlpha(hd);
                hh.wash(c, card, m > 0.5f);
                c.popAlpha();
            }
            for (int i = 0; i < n; i++) {
                int j = i + (showHeader ? 1 : 0);
                frame.surface(c, piece(pieceX, firstRow + i * (rowH + g), pieceW, rowH, j, pieces, s, m));
            }
            // split cards get a hairline edge; the semi pieces read as one body and do without
            float edge = 1f - s;
            if (edge > 0.01f) {
                c.pushAlpha(edge);
                for (int j = 0; j < pieces; j++) {
                    c.stroke(piece(pieceX, pieceY(j, showHeader, headTop, firstRow, g), pieceW,
                            pieceH(j, showHeader, headH), j, pieces, s, m), 1f, Theme.HAIRLINE);
                }
                c.popAlpha();
            }
            if (withSpine) {
                // the icon column: tight corners toward the rows, round ones outside; free while held
                float cut = lerp(CUT_R, BODY_R, lifted);
                float out = Math.min(BODY_R, spineW * 0.5f);
                float inner = Math.min(cut, spineW * 0.5f);
                Shape col = Shape.rect(spineX, y, spineW, h).radii(
                        lerp(out, inner, m), lerp(inner, out, m), lerp(inner, out, m), lerp(out, inner, m));
                c.shadow(col, 12f + 8f * lifted, Colors.alpha(Theme.SHADOW, 0.4f + 0.35f * lifted), true);
                frame.surface(c, col);
                if (lifted > 0.01f) {
                    c.stroke(col, 1f, Colors.alpha(Theme.accent, 0.45f * lifted));
                }
            }
            c.popAlpha();
        }

        // ---------------------------------------------------------------- contents
        c.pushClip(x, y, w, h);
        if (showHeader) {
            float cy = headTop + headH * 0.5f;
            c.pushAlpha(hd);
            hh.tile(c, icon, iconCx, cy, k);
            if (m > 0.5f) {
                hh.title(c, title, textRight - HudHeader.titleWidth(title, k), cy, k, true);
            } else {
                hh.title(c, title, textLeft, cy, k, false);
            }
            if (f > 0.01f) {
                c.pushAlpha(f);
                hh.divider(c, x + SIDE, headTop + HudHeader.HEIGHT + 1.5f, w - SIDE * 2f);
                c.popAlpha();
            }
            c.popAlpha();
        }
        for (int i = 0; i < n; i++) {
            float cy = firstRow + i * (rowH + g) + rowH * 0.5f;
            if (cy - rowH * 0.5f > y + h) {
                break;
            }
            rows.icon(c, i, iconCx, cy);
            rows.content(c, i, textLeft, textRight, cy);
        }
        c.popClip();
    }

    private float pieceY(int j, boolean header, float headTop, float firstRow, float g) {
        if (header) {
            return j == 0 ? headTop : firstRow + (j - 1) * (rowH + g);
        }
        return firstRow + j * (rowH + g);
    }

    private float pieceH(int j, boolean header, float headH) {
        return header && j == 0 ? headH : rowH;
    }

    /**
     * Piece {@code j} of {@code count}: split cards are evenly rounded; in semi-split only the corners
     * on the outside of the body are round and the cut ones are tight.
     */
    private static Shape piece(float x, float y, float w, float h, int j, int count, float s, float m) {
        boolean first = j == 0;
        boolean last = j == count - 1;
        // icons on the left: the right side is the outside
        float outTop = first ? BODY_R : CUT_R;
        float outBottom = last ? BODY_R : CUT_R;
        float tl = lerp(CUT_R, outTop, m);
        float tr = lerp(outTop, CUT_R, m);
        float br = lerp(outBottom, CUT_R, m);
        float bl = lerp(CUT_R, outBottom, m);
        float split = first ? PIECE_R + 1f : PIECE_R;
        return Shape.rect(x, y, w, h).radii(lerp(split, tl, s), lerp(split, tr, s), lerp(split, br, s), lerp(split, bl, s));
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
