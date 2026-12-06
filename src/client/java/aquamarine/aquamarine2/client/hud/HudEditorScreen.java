package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/**
 * Full-screen HUD editor. Every block is shown (hidden ones faded) with its outline; the editing
 * itself lives in {@link HudEditor}, which the open chat uses as well. Esc closes the side panel
 * first, then the editor; arrows nudge the block whose settings are open; R restores the layout.
 */
public final class HudEditorScreen extends Screen implements UiLayer {
    private final Screen parent;
    private final HudEditor editor = new HudEditor(false);
    private final Anim open = new Anim(0f, 10f);
    private final Anim hints = new Anim(1f, 6f);
    private float screenW = 960f;
    private float screenH = 540f;
    private boolean touched;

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
        for (HudElement element : HudManager.elements()) {
            HudManager.prepare(element, frame);
            element.presence.update(dt, element.visible() ? 1f : 0.32f);
            HudManager.place(element, frame, List.of());
            c.pushAlpha(element.presence.get() * o);
            element.draw(c, frame);
            c.popAlpha();
        }
        editor.render(c, frame, mx, my, dt, o, true);
        drawHints(c, o * hints.update(dt, touched || editor.panelOpen() ? 0f : 1f));
    }

    private void drawHints(Canvas c, float o) {
        if (o < 0.01f) {
            return;
        }
        String[][] hints = {{"ЛКМ", "настройки блока"}, {"Тянуть", "переместить"}, {"ПКМ", "сменить вид"},
                {"Пусто", "общие настройки"}, {"Esc", "готово"}};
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

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        touched = true;
        editor.press(AquaRenderer.fromGuiScaled(click.x()), AquaRenderer.fromGuiScaled(click.y()), click.button());
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        editor.drag(AquaRenderer.fromGuiScaled(click.x()), AquaRenderer.fromGuiScaled(click.y()));
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        editor.release(AquaRenderer.fromGuiScaled(click.x()), AquaRenderer.fromGuiScaled(click.y()));
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        editor.scroll(AquaRenderer.fromGuiScaled(mouseX), AquaRenderer.fromGuiScaled(mouseY), verticalAmount);
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (editor.keyPressed(key)) {
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (editor.panelOpen()) {
                editor.closePanel();
            } else {
                close();
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_R) {
            HudManager.resetLayout();
            HudManager.save();
            return true;
        }
        float step = input.hasShift() ? 10f : 1f;
        float dx = key == GLFW.GLFW_KEY_LEFT ? -step : key == GLFW.GLFW_KEY_RIGHT ? step : 0f;
        float dy = key == GLFW.GLFW_KEY_UP ? -step : key == GLFW.GLFW_KEY_DOWN ? step : 0f;
        if ((dx != 0f || dy != 0f) && editor.nudge(dx, dy)) {
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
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
        context.setCursor(editor.cursor());
    }
}
