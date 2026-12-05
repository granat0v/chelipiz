package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.render.FontAtlas;
import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.render.SpriteAtlas;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.ColorUtil;
import aquamarine.aquamarine2.client.util.I18nClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/**
 * Interactive HUD Layout Editor with magnetic center/edge snapping, per-widget scroll scaling,
 * and zero dark background scrim.
 */
public final class HudEditorScreen extends Screen {
    private HudWidget draggingWidget = null;
    private float dragOffsetX = 0.0f;
    private float dragOffsetY = 0.0f;
    private boolean snapVerticalGuide = false;
    private boolean snapHorizontalGuide = false;

    private double lastMouseX = 0.0;
    private double lastMouseY = 0.0;

    // Back-to-ClickGUI top pill bounds
    private float barX, barY, barW, barH;
    private float backBtnX, backBtnW;
    private float resetBtnX, resetBtnW;

    public HudEditorScreen() {
        super(Text.literal("Aquamarine HUD Editor"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        // Intentionally empty: live world stays clean and un-darkened behind HUD Editor
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;
    }

    public void renderCustom(RenderEngine r, ClientTheme theme, VisualStyleSettings style, float dt) {
        float sw = r.screenWidth();
        float sh = r.screenHeight();
        float mx = (float) lastMouseX;
        float my = (float) lastMouseY;

        // Magnetic center & margin snap guides when dragging
        int guideCol = ColorUtil.withAlphaF(theme.accent1(), 0.42f);
        if (draggingWidget != null) {
            if (snapVerticalGuide) {
                r.drawRoundedRect(sw * 0.5f - 0.5f, 0.0f, 1.0f, sh, 0.0f, guideCol);
            }
            if (snapHorizontalGuide) {
                r.drawRoundedRect(0.0f, sh * 0.5f - 0.5f, sw, 1.0f, 0.0f, guideCol);
            }
        }

        // Render all enabled HUD widgets + selection outlines
        Aquamarine2Client.INSTANCE.hud().renderInGameHud(r, theme, style, dt, true);

        FontAtlas med = r.fonts().medium();
        FontAtlas mono = r.fonts().mono();

        for (HudWidget w : Aquamarine2Client.INSTANCE.hud().all()) {
            if (!w.isEnabled()) continue;
            float wx = w.screenX(sw);
            float wy = w.screenY(sh);
            float ww = w.scaledWidth();
            float wh = w.scaledHeight();

            boolean hovered = mx >= wx && mx <= wx + ww && my >= wy && my <= wy + wh;
            boolean active = (w == draggingWidget);

            if (hovered || active) {
                float rad = Math.min(10.0f, style.cornerRadius);
                int outline = ColorUtil.withAlphaF(theme.accent1(), active ? 0.90f : 0.55f);
                r.drawRoundedRectRadii(wx - 2.0f, wy - 2.0f, ww + 4.0f, wh + 4.0f, rad, rad, rad, rad,
                        0x00000000, outline, 1.25f);

                String badge = w.name() + String.format(" · %.0f%%", w.scale() * 100.0f);
                float bw = r.measureText(mono, badge, 9.5f) + 12.0f;
                float by = wy > 22.0f ? (wy - 18.0f) : (wy + wh + 4.0f);
                r.drawRoundedRect(wx, by, bw, 15.0f, 5.0f, ColorUtil.withAlphaF(theme.headerTone(), 0.88f));
                r.drawText(mono, badge, wx + 6.0f, by + 2.5f, 9.5f, theme.textPrimary());
            }
        }

        // Compact floating control pill at bottom-center
        String hint = I18nClient.tr("Перетаскивание · Колесо: масштаб · Shift: без привязки", "Drag to move · Scroll: scale · Shift: free move");
        String backTxt = I18nClient.tr("В меню", "ClickGUI");
        String resetTxt = I18nClient.tr("Сброс", "Reset");

        float hintW = r.measureText(med, hint, 11.0f);
        backBtnW = r.measureText(med, backTxt, 11.0f) + 28.0f;
        resetBtnW = r.measureText(med, resetTxt, 11.0f) + 26.0f;

        barW = hintW + backBtnW + resetBtnW + 42.0f;
        barH = 32.0f;
        barX = (sw - barW) * 0.5f;
        barY = sh - barH - 16.0f;

        r.drawStyledPanel(barX, barY, barW, barH, barH, barH * 0.5f, theme, style, true, 0.55f, 9.1f);
        r.drawText(med, hint, barX + 14.0f, barY + 9.5f, 11.0f, theme.textSecondary());

        resetBtnX = barX + barW - backBtnW - resetBtnW - 14.0f;
        boolean hovReset = mx >= resetBtnX && mx <= resetBtnX + resetBtnW && my >= barY + 4.0f && my <= barY + barH - 4.0f;
        r.drawRoundedRect(resetBtnX, barY + 4.5f, resetBtnW, barH - 9.0f, (barH - 9.0f) * 0.5f,
                ColorUtil.withAlphaF(theme.cardHover(), hovReset ? 0.85f : 0.45f));
        r.drawIcon(SpriteAtlas.Icon.RESET, resetBtnX + 7.0f, barY + 10.5f, 11.0f, theme.textPrimary());
        r.drawText(med, resetTxt, resetBtnX + 21.0f, barY + 9.5f, 11.0f, theme.textPrimary());

        backBtnX = barX + barW - backBtnW - 7.0f;
        boolean hovBack = mx >= backBtnX && mx <= backBtnX + backBtnW && my >= barY + 4.0f && my <= barY + barH - 4.0f;
        r.drawRoundedRect(backBtnX, barY + 4.5f, backBtnW, barH - 9.0f, (barH - 9.0f) * 0.5f,
                ColorUtil.withAlphaF(theme.accent1(), hovBack ? 0.92f : 0.76f));
        r.drawIcon(SpriteAtlas.Icon.HUD, backBtnX + 8.0f, barY + 10.5f, 11.0f, theme.isLight() ? 0xFFFFFFFF : 0xFF071014);
        r.drawText(med, backTxt, backBtnX + 22.0f, barY + 9.5f, 11.0f, theme.isLight() ? 0xFFFFFFFF : 0xFF071014);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float mx = (float) click.x();
        float my = (float) click.y();
        int btn = click.button();

        if (btn == 0) {
            if (mx >= backBtnX && mx <= backBtnX + backBtnW && my >= barY + 4.0f && my <= barY + barH - 4.0f) {
                ClickGuiScreen gui = Aquamarine2Client.INSTANCE.clickGui();
                gui.selectCategory(Category.HUD);
                client.setScreen(gui);
                return true;
            }
            if (mx >= resetBtnX && mx <= resetBtnX + resetBtnW && my >= barY + 4.0f && my <= barY + barH - 4.0f) {
                Aquamarine2Client.INSTANCE.hud().resetAllPositions();
                return true;
            }
        }

        float sw = width;
        float sh = height;
        var list = Aquamarine2Client.INSTANCE.hud().all();
        for (int i = list.size() - 1; i >= 0; i--) {
            HudWidget w = list.get(i);
            if (!w.isEnabled()) continue;
            float wx = w.screenX(sw);
            float wy = w.screenY(sh);
            if (mx >= wx && mx <= wx + w.scaledWidth() && my >= wy && my <= wy + w.scaledHeight()) {
                if (btn == 0) {
                    if (doubled) {
                        w.setScale(1.0f);
                    } else {
                        draggingWidget = w;
                        dragOffsetX = mx - wx;
                        dragOffsetY = my - wy;
                    }
                    return true;
                } else if (btn == 1) {
                    w.setEnabled(false);
                    return true;
                }
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (draggingWidget != null && click.button() == 0) {
            float sw = width;
            float sh = height;
            float targetX = (float) click.x() - dragOffsetX;
            float targetY = (float) click.y() - dragOffsetY;
            float ww = draggingWidget.scaledWidth();
            float wh = draggingWidget.scaledHeight();

            snapVerticalGuide = false;
            snapHorizontalGuide = false;

            boolean freeMove = client != null && client.getWindow() != null
                    && InputUtil.isKeyPressed(client.getWindow(), GLFW.GLFW_KEY_LEFT_SHIFT);

            if (!freeMove) {
                float snapDist = 7.0f;
                float centerTargetX = (sw - ww) * 0.5f;
                if (Math.abs(targetX - centerTargetX) < snapDist) {
                    targetX = centerTargetX;
                    snapVerticalGuide = true;
                } else if (Math.abs(targetX - 10.0f) < snapDist) {
                    targetX = 10.0f;
                } else if (Math.abs((targetX + ww) - (sw - 10.0f)) < snapDist) {
                    targetX = sw - 10.0f - ww;
                }

                float centerTargetY = (sh - wh) * 0.5f;
                if (Math.abs(targetY - centerTargetY) < snapDist) {
                    targetY = centerTargetY;
                    snapHorizontalGuide = true;
                } else if (Math.abs(targetY - 10.0f) < snapDist) {
                    targetY = 10.0f;
                } else if (Math.abs((targetY + wh) - (sh - 10.0f)) < snapDist) {
                    targetY = sh - 10.0f - wh;
                }
            }

            draggingWidget.setScreenPosition(targetX, targetY, sw, sh);
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (draggingWidget != null) {
            draggingWidget = null;
            snapVerticalGuide = false;
            snapHorizontalGuide = false;
            Aquamarine2Client.INSTANCE.configs().saveActive();
            return true;
        }
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        float sw = width;
        float sh = height;
        var list = Aquamarine2Client.INSTANCE.hud().all();
        for (int i = list.size() - 1; i >= 0; i--) {
            HudWidget w = list.get(i);
            if (!w.isEnabled()) continue;
            float wx = w.screenX(sw);
            float wy = w.screenY(sh);
            if (mouseX >= wx && mouseX <= wx + w.scaledWidth() && mouseY >= wy && mouseY <= wy + w.scaledHeight()) {
                w.setScale(w.scale() + (float) verticalAmount * 0.05f);
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.isEscape()) {
            Aquamarine2Client.INSTANCE.configs().saveActive();
            ClickGuiScreen gui = Aquamarine2Client.INSTANCE.clickGui();
            gui.selectCategory(Category.HUD);
            client.setScreen(gui);
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public void removed() {
        Aquamarine2Client.INSTANCE.configs().saveActive();
    }
}
