package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;

/**
 * Shared layout of list-like HUD blocks (effects, the info column, cooldowns, armor): an optional
 * {@link HudHeader} and rows that start with an icon, in one of the three views.
 * <ul>
 *   <li>whole: one panel, the header inside with a wave under it;</li>
 *   <li>semi-split: every row is its own slim piece, but the icons sit on one shared spine that
 *       each row grows out of with a rounded fillet;</li>
 *   <li>split: the header and every row are separate cards of one group.</li>
 * </ul>
 * Nothing switches at once: the whole panel fades into the pieces while the gaps open, and the spine
 * grows or melts away, so a view change is one continuous motion. Blocks in the right half can be
 * mirrored: the icons (and the spine) move to the right edge, toward the screen side.
 */
public final class ListBlock {
    public static final float ICON = 14f;
    private static final float SIDE = 7f;
    private static final float FULL_PAD = 5f;
    private static final float SPINE = 22f;
    private static final float SPINE_GAP = 2f;
    private static final float PIECE_R = 6f;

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
    private boolean mirror;
    private boolean snapped;

    /** Sets the targets for this frame; call before measuring. */
    public void update(HudElement.View view, boolean header, float dt) {
        update(view, header, false, dt);
    }

    /** Same, with the icons on the right edge when {@code mirror} is set. */
    public void update(HudElement.View view, boolean header, boolean mirror, float dt) {
        this.mirror = mirror;
        float f = view == HudElement.View.FULL ? 1f : 0f;
        float g = switch (view) {
            case FULL -> 0f;
            case SEMI -> 2f;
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
        }
        full.update(dt, f);
        gap.update(dt, g);
        spine.update(dt, s);
        head.update(dt, h);
        side.update(dt, m);
    }

    /** Whether the icons sit on the right (the row text should then lean right too). */
    public boolean mirrored() {
        return mirror;
    }

    /** Icon column center for a block at x of width w (valid after {@link #update}). */
    public float iconCx(float x, float w) {
        float fromEdge = lerp(SIDE + ICON * 0.5f, SPINE * 0.5f, spine.get());
        return lerp(x + fromEdge, x + w - fromEdge, side.get());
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

    /** Total width for rows whose content needs {@code contentW}; the header may need more. */
    public float width(float contentW, String title) {
        float rows = iconSide() + contentW + SIDE;
        float header = head.get() > 0.01f ? iconSide() + HudHeader.width(title) - HudHeader.TILE - 6f + 26f : 0f;
        return Math.max(rows, header);
    }

    private float headerBlock() {
        return head.get() * (HudHeader.HEIGHT + gap.get() + 3f * full.get());
    }

    public float height(int rows) {
        float pad = FULL_PAD * full.get();
        float g = gap.get();
        return pad * 2f + headerBlock() + rows * rowH + Math.max(0, rows - 1) * g;
    }

    public void render(Canvas c, HudFrame frame, float x, float y, float w, float h, HudHeader hh, int icon, String title,
                       String count, Rows rows, float dt) {
        float f = full.get();
        float g = gap.get();
        float s = spine.get();
        float hd = head.get();
        float m = side.get();
        float pad = FULL_PAD * f;
        float spineW = SPINE * s;
        float taken = spineW + SPINE_GAP * s;
        // the spine slides from the left edge to the right one when mirrored
        float spineX = lerp(x, x + w - spineW, m);
        float pieceX = lerp(x + taken, x, m);
        float pieceW = w - taken;
        float iconCx = iconCx(x, w);
        float textLeft = lerp(x + iconSide(), x + SIDE, m);
        float textRight = lerp(x + w - SIDE, x + w - iconSide(), m);
        int n = rows.count();
        float headTop = y + pad;
        float headH = HudHeader.HEIGHT * hd;
        float firstRow = y + pad + headerBlock();
        boolean showHeader = hd > 0.01f;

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
            float sr = Math.min(8f, spineW * 0.5f);
            boolean withSpine = spineW > 1f;
            int shadow = Colors.alpha(Theme.SHADOW, 0.4f);
            if (withSpine) {
                c.shadow(Shape.rect(spineX, y, spineW, h, sr), 12f, shadow, true);
            }
            if (showHeader) {
                c.shadow(Shape.rect(pieceX, headTop, pieceW, headH, PIECE_R + 1f), 12f, shadow, true);
            }
            for (int i = 0; i < n; i++) {
                c.shadow(Shape.rect(pieceX, firstRow + i * (rowH + g), pieceW, rowH, PIECE_R), 12f, shadow, true);
            }
            float fillet = 3.5f * s;
            if (showHeader) {
                Shape card = Shape.rect(pieceX, headTop, pieceW, headH, PIECE_R + 1f);
                if (withSpine) {
                    card.fillet(spineX, y, spineW, h, sr, fillet);
                }
                frame.surface(c, card);
                c.pushAlpha(hd);
                hh.haze(c, Shape.rect(pieceX, headTop, pieceW, headH, PIECE_R + 1f));
                c.popAlpha();
            }
            for (int i = 0; i < n; i++) {
                Shape card = Shape.rect(pieceX, firstRow + i * (rowH + g), pieceW, rowH, PIECE_R);
                if (withSpine) {
                    card.fillet(spineX, y, spineW, h, sr, fillet);
                }
                frame.surface(c, card);
            }
            // split cards get a hairline edge; the semi pieces read as one body and do without
            float edge = 1f - s;
            if (edge > 0.01f) {
                c.pushAlpha(edge);
                if (showHeader) {
                    c.stroke(Shape.rect(pieceX, headTop, pieceW, headH, PIECE_R + 1f), 1f, Theme.HAIRLINE);
                }
                for (int i = 0; i < n; i++) {
                    c.stroke(Shape.rect(pieceX, firstRow + i * (rowH + g), pieceW, rowH, PIECE_R), 1f, Theme.HAIRLINE);
                }
                c.popAlpha();
            }
            c.popAlpha();
        }

        // ---------------------------------------------------------------- contents
        c.pushClip(x, y, w, h);
        if (showHeader) {
            float cy = headTop + headH * 0.5f;
            c.pushAlpha(hd);
            hh.tile(c, icon, iconCx, cy);
            if (m > 0.5f) {
                float tw = Fonts.TEXT_BOLD.width(title, HudHeader.TITLE);
                hh.title(c, title, textRight - tw, cy);
                hh.countLeft(c, count, textLeft, cy, dt);
            } else {
                hh.title(c, title, textLeft, cy);
                hh.count(c, count, textRight, cy, dt);
            }
            if (f > 0.01f) {
                c.pushAlpha(f);
                hh.rule(c, x + SIDE, headTop + HudHeader.HEIGHT + 1.5f, w - SIDE * 2f);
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

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
