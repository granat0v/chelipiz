package aquamarine.aquamarine2.client.render.fx;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import net.minecraft.item.ItemStack;

/**
 * Immediate-style 2D drawing for the screen-space effects ({@link FxOverlay}): a small static API in the spirit of
 * the NanoVG helpers the effects were written against, recorded into the overlay's {@link Canvas}. Only valid
 * while {@link FxOverlay} renders its sources. Coordinates are logical units of the overlay canvas.
 */
public final class Render2D {
    public static final int LEFT = 0;
    public static final int CENTER = 1;
    public static final int RIGHT = 2;

    private static Canvas canvas;
    private static int saved;

    private Render2D() {
    }

    public static void begin(Canvas c) {
        canvas = c;
        saved = 0;
    }

    public static void end() {
        while (saved > 0) {
            restore();
        }
        canvas = null;
    }

    public static Canvas canvas() {
        return canvas;
    }

    /** Starts a transform scope; every {@link #scale} inside it is undone by {@link #restore}. */
    public static void save() {
        canvas.pushTransform(0f, 0f, 1f);
        saved++;
    }

    public static void restore() {
        if (saved > 0) {
            canvas.popTransform();
            saved--;
        }
    }

    /** Scales around a pivot (inside save/restore). Implemented as a nested transform popped by restore. */
    public static void scale(float pivotX, float pivotY, float factor) {
        canvas.popTransform();
        canvas.pushScale(pivotX, pivotY, factor);
    }

    public static void rect(float x, float y, float w, float h, int color) {
        if (w > 0f && h > 0f) {
            canvas.fill(Shape.rect(x, y, w, h), color);
        }
    }

    public static void roundRect(float x, float y, float w, float h, float r, int color) {
        if (w > 0f && h > 0f) {
            canvas.fill(Shape.rect(x, y, w, h, Math.min(r, Math.min(w, h) / 2f)), color);
        }
    }

    public static void roundRectStroke(float x, float y, float w, float h, float r, float width, int color) {
        if (w > 0f && h > 0f) {
            canvas.stroke(Shape.rect(x, y, w, h, Math.min(r, Math.min(w, h) / 2f)), width, color);
        }
    }

    /** Soft shadow of a rounded box. */
    public static void shadow(float x, float y, float w, float h, float r, float blur, float offsetY, int color) {
        canvas.shadow(Shape.rect(x, y + offsetY, w, h, Math.min(r, Math.min(w, h) / 2f)), blur, color, false);
    }

    public static void circle(float cx, float cy, float radius, int color) {
        if (radius > 0f) {
            canvas.fill(Shape.circle(cx, cy, radius), color);
        }
    }

    /** Ring centred on {@code radius}. */
    public static void circleStroke(float cx, float cy, float radius, float stroke, int color) {
        canvas.ring(cx, cy, radius, stroke, color);
    }

    public static void line(float x1, float y1, float x2, float y2, float width, int color) {
        canvas.line(x1, y1, x2, y2, width, color);
    }

    /** Arc stroke, radians clockwise from +x, round caps. */
    public static void arc(float cx, float cy, float radius, float from, float to, float stroke, int color) {
        canvas.arc(cx, cy, radius, from, to, stroke, color);
    }

    public static float textWidth(String text, SdfFont font, float size) {
        return text == null || text.isEmpty() ? 0f : font.width(text, size);
    }

    /** Text vertically centred on y. Returns the x after the text. */
    public static float text(String text, float x, float y, SdfFont font, float size, int color, int align) {
        if (text == null || text.isEmpty()) {
            return x;
        }
        float w = font.width(text, size);
        float left = align == CENTER ? x - w / 2f : align == RIGHT ? x - w : x;
        canvas.text(font, text, left, y, size, color);
        return left + w;
    }

    /** Text with a soft glow edge. */
    public static void textBlurred(String text, float x, float y, SdfFont font, float size, int color, int align,
                                   float blur) {
        if (text == null || text.isEmpty()) {
            return;
        }
        float w = font.width(text, size);
        float left = align == CENTER ? x - w / 2f : align == RIGHT ? x - w : x;
        canvas.textSoft(font, text, left, y, size, color, Math.min(blur, size * 0.25f));
    }

    /** A game item icon, drawn by the vanilla GUI pass right above this layer. */
    public static void item(ItemStack stack, float x, float y, float size) {
        FxOverlay.queueItem(stack, x, y, size);
    }
}
