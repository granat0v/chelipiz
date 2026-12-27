package zombie.client.ui;

import zombie.client.render.Canvas;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.anim.Anim;

import java.util.ArrayList;
import java.util.List;

/**
 * Right-aligned text that updates in place by cross-fading: when a character changes, the old
 * glyph fades out where it stands while the new one fades in from partial opacity, so a changing
 * digit is never fully transparent and nothing ever rolls or scrolls. The cell keeps a fixed
 * width per character (digits use the tabular advance), so the layout never jumps.
 */
public final class FadeText {
    /** How far the incoming glyph has to fade in: fully present after this many seconds. */
    private static final float FADE_TIME = 0.28f;
    /** Opacity the incoming glyph starts from — it appears already partly there, never from blank. */
    private static final float IN_FLOOR = 0.32f;

    private final List<Cell> cells = new ArrayList<>();
    private final Anim width = new Anim(-1f, 16f);

    /** Draws the value with its right edge at {@code right}. Returns the drawn width. */
    public float drawRight(Canvas canvas, SdfFont font, String text, float right, float cy, float size, int color, float dt) {
        int len = text.length();
        while (cells.size() < len) {
            cells.add(new Cell());
        }
        float k = size / font.base();
        float digitWidth = font.digitAdvance() * k;

        float targetWidth = 0f;
        for (int i = 0; i < len; i++) {
            targetWidth += cellWidth(font, text.charAt(len - 1 - i), digitWidth, size);
        }
        boolean first = width.get() < 0f;
        if (first) {
            width.snap(targetWidth);
        }
        float drawnWidth = width.update(dt, targetWidth);

        canvas.pushClip(right - drawnWidth - 2f, cy - size * 0.75f, drawnWidth + 4f, size * 1.5f);
        float x = right;
        for (int i = 0; i < cells.size(); i++) {
            Cell cell = cells.get(i);
            boolean present = i < len;
            char c = present ? text.charAt(len - 1 - i) : cell.cur;
            float presence = cell.presence.update(dt, present ? 1f : 0f);
            if (!present && presence <= 0.001f) {
                continue;
            }
            if (present && cell.cur != c) {
                if (cell.cur != 0) {
                    cell.prev = cell.cur;
                    cell.hasPrev = true;
                }
                cell.cur = c;
                cell.t = first ? 1f : 0f;
            }
            if (cell.t < 1f) {
                cell.t = Math.min(1f, cell.t + dt / FADE_TIME);
            }
            float cellW = cellWidth(font, cell.cur, digitWidth, size);
            x -= cellW * presence;
            int baseColor = Colors.alpha(color, presence);

            if (cell.hasPrev && cell.t < 1f) {
                canvas.text(font, String.valueOf(cell.prev), x, cy, size,
                        Colors.alpha(baseColor, (1f - cell.t) * 0.85f));
            }
            float in = IN_FLOOR + (1f - IN_FLOOR) * cell.t;
            canvas.text(font, String.valueOf(cell.cur), x, cy, size, Colors.alpha(baseColor, in));
            if (cell.t >= 1f) {
                cell.hasPrev = false;
            }
        }
        canvas.popClip();
        return drawnWidth;
    }

    private static float cellWidth(SdfFont font, char c, float digitWidth, float size) {
        return c >= '0' && c <= '9' ? digitWidth : font.width(String.valueOf(c), size);
    }

    private static final class Cell {
        char cur;
        char prev;
        boolean hasPrev;
        float t = 1f;
        final Anim presence = new Anim(1f, 14f);
    }
}
