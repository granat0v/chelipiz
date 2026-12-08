package aquamarine.aquamarine2.client.ui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import aquamarine.aquamarine2.client.ui.anim.Anim;

import java.util.ArrayList;
import java.util.List;

/**
 * Right-aligned number that changes like a mechanical counter: every digit rolls vertically
 * to its new value inside a fixed-width cell, so surrounding layout never jumps.
 */
public final class Odometer {
    private final List<Column> columns = new ArrayList<>();
    private final Anim width = new Anim(-1f, 16f);

    /** Draws the value with its right edge at {@code right}. Returns the drawn width. */
    public float draw(Canvas canvas, SdfFont font, String text, float right, float cy, float size, int color, float dt) {
        int len = text.length();
        while (columns.size() < len) {
            columns.add(new Column());
        }

        float k = size / font.base();
        float digitWidth = font.digitAdvance() * k;
        float lineHeight = size * 1.25f;

        float targetWidth = 0f;
        for (int i = 0; i < len; i++) {
            targetWidth += cellWidth(font, text.charAt(len - 1 - i), digitWidth, size);
        }
        boolean first = width.get() < 0f;
        if (first) {
            width.snap(targetWidth);
            for (int i = 0; i < len; i++) {
                columns.get(i).presence.snap(1f);
            }
        }
        float drawnWidth = width.update(dt, targetWidth);

        canvas.pushClip(right - drawnWidth - 2f, cy - lineHeight * 0.5f, drawnWidth + 4f, lineHeight);
        float x = right;
        for (int i = 0; i < columns.size(); i++) {
            Column column = columns.get(i);
            boolean present = i < len;
            char c = present ? text.charAt(len - 1 - i) : column.last;
            float visibility = column.presence.update(dt, present ? 1f : 0f);
            if (!present && visibility <= 0.001f) {
                continue;
            }
            float cell = cellWidth(font, c, digitWidth, size);
            x -= cell * visibility;
            int cellColor = Colors.alpha(color, visibility);

            if (c >= '0' && c <= '9') {
                int digit = c - '0';
                if (column.pos < 0f) {
                    column.pos = digit;
                }
                column.pos = approach(column.pos, digit, dt);
                int base = (int) Math.floor(column.pos);
                float frac = column.pos - base;
                float centerX = x + cell * 0.5f;
                // each digit also fades as it leaves the cell, so no sliver of a neighbour ever peeks out of the clip
                float fadeOut = leave(frac);
                if (fadeOut > 0.004f) {
                    drawDigit(canvas, font, base, centerX, cy - frac * lineHeight, size,
                            Colors.alpha(cellColor, fadeOut));
                }
                float fadeIn = leave(1f - frac);
                if (fadeIn > 0.004f) {
                    drawDigit(canvas, font, base + 1, centerX, cy + (1f - frac) * lineHeight, size,
                            Colors.alpha(cellColor, fadeIn));
                }
            } else {
                column.pos = -1f;
                canvas.text(font, String.valueOf(c), x, cy, size, cellColor);
            }
            if (present) {
                column.last = c;
            }
        }
        canvas.popClip();
        return drawnWidth;
    }

    private static void drawDigit(Canvas canvas, SdfFont font, int digit, float centerX, float cy, float size, int color) {
        int d = Math.floorMod(digit, 10);
        canvas.textCentered(font, String.valueOf((char) ('0' + d)), centerX, cy, size, color);
    }

    /** Opacity of a digit that is {@code d} line heights away from the centre: gone before it reaches the clip. */
    private static float leave(float d) {
        float t = Math.max(0f, Math.min(1f, (d - 0.2f) / 0.35f));
        return 1f - t * t * (3f - 2f * t);
    }

    private static float cellWidth(SdfFont font, char c, float digitWidth, float size) {
        return c >= '0' && c <= '9' ? digitWidth : font.width(String.valueOf(c), size);
    }

    private static float approach(float current, float target, float dt) {
        float k = 1f - (float) Math.exp(-14f * dt);
        float next = current + (target - current) * k;
        return Math.abs(target - next) < 0.01f ? target : next;
    }

    private static final class Column {
        float pos = -1f;
        char last = ' ';
        final Anim presence = new Anim(0f, 14f);
    }
}
