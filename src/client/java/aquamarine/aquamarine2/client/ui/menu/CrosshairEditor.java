package aquamarine.aquamarine2.client.ui.menu;

import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.impl.visual.Crosshair;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.fx.Render2D;
import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.Arrays;

/**
 * Pixel editor for the custom crosshair: a grid you paint with the left button and erase with the right, mirrored
 * on both axes if you want, with a live preview at the real size. Saved into the Crosshair module as you paint.
 */
public final class CrosshairEditor extends Screen implements UiLayer {
    private static final int N = Crosshair.GRID;
    private static final float CELL = 22f;
    private static final float BUTTON_W = 120f;
    private static final float BUTTON_H = 30f;

    private final Screen parent;
    private final Crosshair module;
    private final boolean[] cells;
    private boolean mirror = true;
    private int paint = -1;
    private float canvasW = 960f;
    private float canvasH = 540f;
    private float mouseX;
    private float mouseY;
    private float fade;

    public CrosshairEditor(Screen parent, Crosshair module) {
        super(Text.literal("Crosshair editor"));
        this.parent = parent;
        this.module = module;
        this.cells = module.pattern();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void close() {
        module.setPattern(cells);
        MinecraftClient.getInstance().setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private float gridX() {
        return canvasW / 2f - N * CELL / 2f - 110f;
    }

    private float gridY() {
        return canvasH / 2f - N * CELL / 2f + 12f;
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        canvasW = c.width() / AquaRenderer.uiScale();
        canvasH = c.height() / AquaRenderer.uiScale();
        mouseX = mx;
        mouseY = my;
        fade = Math.min(1f, fade + dt * 6f);
        c.pushAlpha(fade);
        c.fill(Shape.rect(0f, 0f, canvasW, canvasH), 0xB0060A0D);
        float gx = gridX();
        float gy = gridY();
        float size = N * CELL;
        c.text(Fonts.TEXT_BOLD, Lang.t("Crosshair editor"), gx - 8f, gy - 40f, 18f, Theme.TEXT);
        c.text(Fonts.TEXT, Lang.t("Left button paints, right button erases"), gx - 8f, gy - 21f, 11f, Theme.TEXT_DIM);
        Shape panel = Shape.rect(gx - 8f, gy - 8f, size + 16f, size + 16f, 12f);
        c.shadow(panel, 14f, Theme.SHADOW, true);
        c.fill(panel, 0xE0101820);
        c.stroke(panel, 1f, Theme.HAIRLINE);
        int hoverI = (int) Math.floor((mouseX - gx) / CELL);
        int hoverJ = (int) Math.floor((mouseY - gy) / CELL);
        for (int j = 0; j < N; j++) {
            for (int i = 0; i < N; i++) {
                float x = gx + i * CELL;
                float y = gy + j * CELL;
                boolean on = cells[j * N + i];
                boolean centre = i == N / 2 && j == N / 2;
                int bg = centre ? 0x30FFFFFF : ((i + j) & 1) == 0 ? 0x14FFFFFF : 0x0AFFFFFF;
                Shape cell = Shape.rect(x + 1f, y + 1f, CELL - 2f, CELL - 2f, 4f);
                c.fill(cell, on ? Theme.accent | 0xFF000000 : bg);
                if (i == hoverI && j == hoverJ) {
                    c.stroke(cell, 1.5f, 0xAAFFFFFF);
                }
            }
        }
        // preview at the real size on a sky and a grass patch
        float px = gx + size + 50f;
        float py = gy;
        c.text(Fonts.TEXT, Lang.t("Preview"), px, py - 12f, 12f, Theme.TEXT_DIM);
        c.fill(Shape.rect(px, py, 180f, 90f, 10f), 0xFF7FB2E8);
        c.fill(Shape.rect(px, py + 100f, 180f, 90f, 10f), 0xFF5E8F3A);
        Render2D.begin(c);
        try {
            module.drawPattern(px + 90f, py + 45f, cells, Theme.accent | 0xFF000000, true);
            module.drawPattern(px + 90f, py + 145f, cells, 0xFFFFFFFF, true);
        } finally {
            Render2D.end();
        }
        float by = py + 210f;
        button(c, px, by, Lang.t(mirror ? "Mirror: on" : "Mirror: off"));
        button(c, px, by + BUTTON_H + 8f, Lang.t("Clear all"));
        button(c, px, by + (BUTTON_H + 8f) * 2, Lang.t("Done"));
        c.popAlpha();
    }

    private void button(Canvas c, float x, float y, String label) {
        boolean hover = mouseX >= x && mouseX <= x + BUTTON_W && mouseY >= y && mouseY <= y + BUTTON_H;
        c.fill(Shape.rect(x, y, BUTTON_W, BUTTON_H, 8f), hover ? 0x40FFFFFF : 0x22FFFFFF);
        c.textCentered(Fonts.TEXT, label, x + BUTTON_W / 2f, y + BUTTON_H / 2f, 12f, 0xFFFFFFFF);
    }

    private boolean inButton(float mx, float my, int index) {
        float px = gridX() + N * CELL + 50f;
        float by = gridY() + 210f + index * (BUTTON_H + 8f);
        return mx >= px && mx <= px + BUTTON_W && my >= by && my <= by + BUTTON_H;
    }

    private void set(int i, int j, boolean on) {
        if (i < 0 || j < 0 || i >= N || j >= N) {
            return;
        }
        cells[j * N + i] = on;
        if (mirror) {
            cells[j * N + (N - 1 - i)] = on;
            cells[(N - 1 - j) * N + i] = on;
            cells[(N - 1 - j) * N + (N - 1 - i)] = on;
        }
        module.setPattern(cells);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        if (click.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            if (inButton(mx, my, 0)) {
                mirror = !mirror;
                return true;
            }
            if (inButton(mx, my, 1)) {
                Arrays.fill(cells, false);
                module.setPattern(cells);
                return true;
            }
            if (inButton(mx, my, 2)) {
                close();
                return true;
            }
        }
        int i = (int) Math.floor((mx - gridX()) / CELL);
        int j = (int) Math.floor((my - gridY()) / CELL);
        if (i >= 0 && j >= 0 && i < N && j < N) {
            paint = click.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT ? 1 : 0;
            set(i, j, paint == 1);
        }
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (paint >= 0) {
            float mx = AquaRenderer.fromGuiScaled(click.x());
            float my = AquaRenderer.fromGuiScaled(click.y());
            set((int) Math.floor((mx - gridX()) / CELL), (int) Math.floor((my - gridY()) / CELL), paint == 1);
        }
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        paint = -1;
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        return super.keyPressed(input);
    }
}
