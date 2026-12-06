package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;

/**
 * Shared layout of list-like HUD blocks (effects, the info column and later cooldowns and armor):
 * an optional {@link HudHeader} and rows that start with an icon, in one of the three views.
 * <ul>
 *   <li>whole: one panel, the header inside with a rule under it;</li>
 *   <li>semi-split: every row is its own pill, but the icons sit on one shared spine on the left that
 *       each row grows out of with a rounded fillet;</li>
 *   <li>split: the header and every row are separate cards of one group.</li>
 * </ul>
 * Padding, gaps and the spine are animated, so switching the view or toggling the header glides.
 */
public final class ListBlock {
    public static final float ICON = 14f;
    private static final float SIDE = 8f;
    private static final float FULL_PAD = 6f;
    private static final float SPINE = 24f;
    private static final float SPINE_GAP = 3f;

    /** Row contents supplied by the element. */
    public interface Rows {
        int count();

        void icon(Canvas c, int index, float cx, float cy);

        /** Draws the row between {@code x} and {@code right}, vertically centered on {@code cy}. */
        void content(Canvas c, int index, float x, float right, float cy);
    }

    public float rowH = 20f;
    private final Anim full = new Anim(1f, 12f);
    private final Anim gap = new Anim(0f, 12f);
    private final Anim spine = new Anim(0f, 12f);
    private final Anim head = new Anim(0f, 12f);
    private HudElement.View view = HudElement.View.FULL;
    private boolean snapped;

    /** Sets the targets for this frame; call before measuring. */
    public void update(HudElement.View view, boolean header, float dt) {
        this.view = view;
        float f = view == HudElement.View.FULL ? 1f : 0f;
        float g = switch (view) {
            case FULL -> 0f;
            case SEMI -> 3f;
            case SPLIT -> 4f;
        };
        float s = view == HudElement.View.SEMI ? 1f : 0f;
        float h = header ? 1f : 0f;
        if (!snapped) {
            snapped = true;
            full.snap(f);
            gap.snap(g);
            spine.snap(s);
            head.snap(h);
        }
        full.update(dt, f);
        gap.update(dt, g);
        spine.update(dt, s);
        head.update(dt, h);
    }

    /** Icon column center for a block at x (valid after {@link #update}). */
    public float iconCx(float x) {
        return lerp(x + SIDE + ICON * 0.5f, x + SPINE * 0.5f, spine.get());
    }

    /** Vertical center of row {@code i} for a block at y. */
    public float rowCy(float y, int i) {
        return y + FULL_PAD * full.get() + headerBlock() + i * (rowH + gap.get()) + rowH * 0.5f;
    }

    private float left() {
        return lerp(SIDE + ICON + 7f, SPINE + SPINE_GAP + SIDE, spine.get());
    }

    /** Total width for rows whose content needs {@code contentW}; the header may need more. */
    public float width(float contentW, String title) {
        float rows = left() + contentW + SIDE;
        float header = head.get() > 0.01f ? SIDE + HudHeader.width(title) + 40f : 0f;
        return Math.max(rows, header);
    }

    private float headerBlock() {
        return head.get() * (HudHeader.HEIGHT + gap.get() + 4f * full.get());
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
        float pad = FULL_PAD * f;
        float spineW = SPINE * s;
        float pieceX = x + (spineW + SPINE_GAP * s);
        float pieceW = x + w - pieceX;
        float iconCx = lerp(x + SIDE + ICON * 0.5f, x + SPINE * 0.5f, s);
        float contentX = x + left();
        float right = x + w - SIDE;
        int n = rows.count();
        float headTop = y + pad;
        float firstRow = y + pad + headerBlock();
        boolean showHeader = hd > 0.01f;

        // ---------------------------------------------------------------- surfaces
        switch (view) {
            case FULL -> frame.panel(c, Shape.rect(x, y, w, h, 10f));
            case SEMI -> {
                float sr = Math.min(9f, spineW * 0.5f);
                int shadow = Colors.alpha(Theme.SHADOW, 0.55f);
                c.shadow(Shape.rect(x, y, Math.max(1f, spineW), h, sr), 16f, shadow, true);
                if (showHeader) {
                    c.shadow(Shape.rect(pieceX, headTop, pieceW, HudHeader.HEIGHT * hd, 7f), 16f, shadow, true);
                }
                for (int i = 0; i < n; i++) {
                    c.shadow(Shape.rect(pieceX, firstRow + i * (rowH + g), pieceW, rowH, 7f), 16f, shadow, true);
                }
                if (showHeader) {
                    frame.surface(c, Shape.rect(pieceX, headTop, pieceW, HudHeader.HEIGHT * hd, 7f)
                            .fillet(x, y, Math.max(1f, spineW), h, sr, 4f));
                }
                for (int i = 0; i < n; i++) {
                    frame.surface(c, Shape.rect(pieceX, firstRow + i * (rowH + g), pieceW, rowH, 7f)
                            .fillet(x, y, Math.max(1f, spineW), h, sr, 4f));
                }
            }
            case SPLIT -> {
                int shadow = Colors.alpha(Theme.SHADOW, 0.6f);
                if (showHeader) {
                    c.shadow(Shape.rect(x, headTop, w, HudHeader.HEIGHT * hd, 8f), 16f, shadow, true);
                }
                for (int i = 0; i < n; i++) {
                    c.shadow(Shape.rect(x, firstRow + i * (rowH + g), w, rowH, 7f), 16f, shadow, true);
                }
                if (showHeader) {
                    Shape card = Shape.rect(x, headTop, w, HudHeader.HEIGHT * hd, 8f);
                    frame.surface(c, card);
                    c.stroke(card, 1f, Theme.HAIRLINE);
                }
                for (int i = 0; i < n; i++) {
                    Shape card = Shape.rect(x, firstRow + i * (rowH + g), w, rowH, 7f);
                    frame.surface(c, card);
                    c.stroke(card, 1f, Theme.HAIRLINE);
                }
            }
        }

        // ---------------------------------------------------------------- contents
        c.pushClip(x, y, w, h);
        if (showHeader) {
            float cy = headTop + HudHeader.HEIGHT * 0.5f;
            c.pushAlpha(hd);
            hh.tile(c, icon, iconCx, cy);
            hh.title(c, title, contentX, cy);
            hh.count(c, count, right, cy, dt);
            if (f > 0.01f) {
                c.pushAlpha(f);
                hh.rule(c, x + SIDE, headTop + HudHeader.HEIGHT + 2f, w - SIDE * 2f);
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
            rows.content(c, i, contentX, right, cy);
        }
        c.popClip();
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
