package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/**
 * Layout editor for the HUD. Blocks are dragged directly; while dragging they snap to the screen
 * margins, the screen center and the edges and centers of the other blocks, and the line they snapped
 * to is shown. Right click hides a block, arrows nudge the selected one, R restores the defaults.
 */
public final class HudEditorScreen extends Screen implements UiLayer {
    private static final float SNAP = 5f;

    private final Screen parent;
    private final Anim open = new Anim(0f, 10f);
    private final Anim guideXAlpha = new Anim(0f, 18f);
    private final Anim guideYAlpha = new Anim(0f, 18f);

    private HudElement dragging;
    private HudElement selected;
    private float grabX;
    private float grabY;
    private float guideX = Float.NaN;
    private float guideY = Float.NaN;
    private float shownGuideX;
    private float shownGuideY;
    private float screenW = 960f;
    private float screenH = 540f;
    private Cursor cursor = StandardCursors.ARROW;

    public HudEditorScreen(Screen parent) {
        super(Text.literal("HUD"));
        this.parent = parent;
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        float o = Easing.outCubic(open.update(dt, 1f));
        HudFrame frame = HudManager.frame(MinecraftClient.getInstance(), c, AquaRenderer.uiScale(), dt, true);
        screenW = frame.screenW;
        screenH = frame.screenH;
        cursor = StandardCursors.ARROW;
        HudElement over = dragging != null ? dragging : pick(mx, my);
        if (over != null) {
            cursor = dragging != null ? StandardCursors.RESIZE_ALL : StandardCursors.POINTING_HAND;
        }

        // guides: the line the dragged block currently snaps to
        if (!Float.isNaN(guideX)) {
            shownGuideX = guideX;
        }
        if (!Float.isNaN(guideY)) {
            shownGuideY = guideY;
        }
        float gx = guideXAlpha.update(dt, dragging != null && !Float.isNaN(guideX) ? 1f : 0f);
        float gy = guideYAlpha.update(dt, dragging != null && !Float.isNaN(guideY) ? 1f : 0f);
        if (gx > 0.01f) {
            c.rect(shownGuideX - 0.5f, 0f, 1f, screenH, 0f, Colors.alpha(Theme.accent, 0.7f * gx));
        }
        if (gy > 0.01f) {
            c.rect(0f, shownGuideY - 0.5f, screenW, 1f, 0f, Colors.alpha(Theme.accent, 0.7f * gy));
        }

        for (HudElement element : HudManager.elements()) {
            element.layout(frame);
            element.presence.update(dt, element.visible ? 1f : 0.32f);
            HudManager.place(element, frame, element == dragging);
            float ex = element.drawX.get();
            float ey = element.drawY.get();
            float hv = element.hover.update(dt, element == over || element == selected && dragging == null && over == null ? 1f : 0f);

            c.pushAlpha(element.presence.get() * o);
            element.render(c, frame, ex, ey);
            c.popAlpha();

            Shape box = Shape.rect(ex - 3f, ey - 3f, element.width + 6f, element.height + 6f, 8f);
            c.pushAlpha(o);
            c.stroke(box, 1f, Colors.lerp(Theme.HAIRLINE, Theme.accent, hv));
            if (!element.visible) {
                c.icon(Icons.EYE_OFF, ex + element.width * 0.5f, ey + element.height * 0.5f, 14f, Theme.TEXT_DIM);
            }
            if (hv > 0.01f) {
                drawLabel(c, element, ex, ey, hv);
            }
            c.popAlpha();
        }
        drawHints(c, o);
    }

    private void drawLabel(Canvas c, HudElement element, float ex, float ey, float hv) {
        String text = element.title() + (element.visible ? "" : " · скрыт");
        float tw = Fonts.TEXT_BOLD.width(text, 8.5f);
        float w = tw + 28f;
        float h = 18f;
        float x = Math.max(4f, Math.min(screenW - w - 4f, ex + element.width * 0.5f - w * 0.5f));
        boolean above = ey - h - 8f > 0f;
        float y = above ? ey - h - 8f : ey + element.height + 8f;
        c.pushAlpha(hv);
        c.rect(x, y, w, h, h * 0.5f, Theme.accent);
        c.icon(element.icon(), x + 11f, y + h * 0.5f, 9f, Theme.ON_ACCENT);
        c.text(Fonts.TEXT_BOLD, text, x + 20f, y + h * 0.5f, 8.5f, Theme.ON_ACCENT);
        c.popAlpha();
    }

    private void drawHints(Canvas c, float o) {
        String[][] hints = {{"ЛКМ", "перетащить"}, {"ПКМ", "скрыть"}, {"R", "сброс"}, {"Esc", "готово"}};
        float size = 8.5f;
        float total = 0f;
        for (String[] hint : hints) {
            total += Fonts.TEXT_BOLD.width(hint[0], 8f) + 10f + 5f + Fonts.TEXT.width(hint[1], size) + 14f;
        }
        total += 6f;
        float h = 26f;
        float x = (screenW - total) * 0.5f;
        float y = screenH * 0.5f + 40f + (1f - o) * 10f;
        c.pushAlpha(o);
        Shape bar = Shape.rect(x, y, total, h, h * 0.5f);
        c.shadow(bar, 18f, Theme.SHADOW, true);
        c.backdrop(bar, Colors.withAlpha(Theme.PANEL_TINT, 0xC8));
        c.stroke(bar, 1f, Theme.HAIRLINE);
        float px = x + 10f;
        float cy = y + h * 0.5f;
        for (String[] hint : hints) {
            float kw = Fonts.TEXT_BOLD.width(hint[0], 8f) + 10f;
            c.rect(px, cy - 7f, kw, 14f, 4f, Theme.CONTROL);
            c.textCentered(Fonts.TEXT_BOLD, hint[0], px + kw * 0.5f, cy, 8f, Theme.TEXT);
            px += kw + 5f;
            px += c.text(Fonts.TEXT, hint[1], px, cy, size, Theme.TEXT_DIM) + 14f;
        }
        c.popAlpha();
    }

    // ------------------------------------------------------------------ input

    private HudElement pick(float mx, float my) {
        List<HudElement> elements = HudManager.elements();
        for (int i = elements.size() - 1; i >= 0; i--) {
            HudElement e = elements.get(i);
            float x = e.drawX.get();
            float y = e.drawY.get();
            if (!Float.isNaN(x) && mx >= x - 3f && my >= y - 3f && mx <= x + e.width + 3f && my <= y + e.height + 3f) {
                return e;
            }
        }
        return null;
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        HudElement hit = pick(mx, my);
        selected = hit;
        if (hit == null) {
            return true;
        }
        if (click.button() == 1) {
            hit.visible = !hit.visible;
            HudManager.save();
            return true;
        }
        if (click.button() == 0) {
            dragging = hit;
            grabX = mx - hit.drawX.get();
            grabY = my - hit.drawY.get();
        }
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (dragging == null) {
            return true;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        float x = mx - grabX;
        float y = my - grabY;
        boolean free = MinecraftClient.getInstance().isShiftPressed();
        guideX = Float.NaN;
        guideY = Float.NaN;
        if (!free) {
            float[] sx = snap(x, dragging.width, true);
            x = sx[0];
            guideX = sx[1];
            float[] sy = snap(y, dragging.height, false);
            y = sy[0];
            guideY = sy[1];
        }
        dragging.setFromPosition(x, y, screenW, screenH);
        return true;
    }

    /** Snaps the start, center or end of a span to the nearest guide. Returns {position, guide or NaN}. */
    private float[] snap(float pos, float size, boolean horizontal) {
        float full = horizontal ? screenW : screenH;
        float best = SNAP;
        float result = pos;
        float guide = Float.NaN;
        float[] own = {0f, size * 0.5f, size};
        float m = HudElement.MARGIN;
        float[] targets = new float[3 + HudManager.elements().size() * 3];
        int n = 0;
        targets[n++] = m;
        targets[n++] = full * 0.5f;
        targets[n++] = full - m;
        for (HudElement other : HudManager.elements()) {
            if (other == dragging || !other.visible) {
                continue;
            }
            float start = horizontal ? other.drawX.get() : other.drawY.get();
            float length = horizontal ? other.width : other.height;
            targets[n++] = start;
            targets[n++] = start + length * 0.5f;
            targets[n++] = start + length;
        }
        for (int i = 0; i < n; i++) {
            for (float offset : own) {
                float d = Math.abs(pos + offset - targets[i]);
                if (d < best) {
                    best = d;
                    result = targets[i] - offset;
                    guide = targets[i];
                }
            }
        }
        return new float[]{result, guide};
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (dragging != null) {
            dragging = null;
            guideX = Float.NaN;
            guideY = Float.NaN;
            HudManager.save();
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        if (key == GLFW.GLFW_KEY_R) {
            HudManager.resetLayout();
            HudManager.save();
            return true;
        }
        if (selected != null) {
            float step = input.hasShift() ? 10f : 1f;
            float dx = key == GLFW.GLFW_KEY_LEFT ? -step : key == GLFW.GLFW_KEY_RIGHT ? step : 0f;
            float dy = key == GLFW.GLFW_KEY_UP ? -step : key == GLFW.GLFW_KEY_DOWN ? step : 0f;
            if (dx != 0f || dy != 0f) {
                float x = selected.targetX(screenW) + dx;
                float y = selected.targetY(screenH) + dy;
                selected.setFromPosition(x, y, screenW, screenH);
                HudManager.save();
                return true;
            }
        }
        return super.keyPressed(input);
    }

    @Override
    public void close() {
        HudManager.save();
        if (client != null) {
            client.setScreen(parent);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        context.setCursor(cursor);
    }
}
