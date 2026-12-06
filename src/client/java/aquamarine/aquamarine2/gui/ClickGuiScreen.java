package aquamarine.aquamarine2.gui;

import aquamarine.aquamarine2.Aquamarine2Client;
import aquamarine.aquamarine2.anim.Anim;
import aquamarine.aquamarine2.config.Config;
import aquamarine.aquamarine2.hud.HudManager;
import aquamarine.aquamarine2.render.Blur;
import aquamarine.aquamarine2.render.FontRenderer;
import aquamarine.aquamarine2.render.Icons;
import aquamarine.aquamarine2.render.Logo;
import aquamarine.aquamarine2.render.ShapeBatch;
import aquamarine.aquamarine2.theme.Theme;
import aquamarine.aquamarine2.theme.ThemeManager;
import aquamarine.aquamarine2.util.ColorUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;

/**
 * ClickGUI — bottom-centre circular icon dock + paged panels.
 * Pages: HUD (toggles + drag-edit), INTERFACE (scale/blur), THEMES (palettes +
 * motion settings), CLIENT (keybind, about).
 */
public final class ClickGuiScreen extends Screen {
    public enum Page {
        NONE(""), HUD("arrange and toggle your modules"),
        INTERFACE("global look & feel"), THEMES("pick a palette"),
        CLIENT("keybind & about");
        public final String desc;
        Page(String desc) { this.desc = desc; }
        public String subtitle() { return desc; }
    }

    private static final float DOCK_ICON = 34f;
    private static final float DOCK_GAP = 14f;

    private final ShapeBatch batch;
    private final FontRenderer fonts;
    private final ThemeManager themes;
    private final HudManager hud;
    private final Config config;
    private final Blur blur = new Blur();
    private final aquamarine.aquamarine2.util.GLState glState = new aquamarine.aquamarine2.util.GLState();
    private boolean logged;
    private boolean frameLogged;

    private Page page = Page.THEMES;
    private float panelAlpha = 0f;
    private final Anim.Value panelIn = new Anim.Value(0f);

    // pointer state
    private float mouseGuiX, mouseGuiY;      // scaled GUI coords
    private float dragDx, dragDy;            // panel resize drag
    private boolean resizing;
    private boolean draggingHud;
    private HudManager.HudElement draggedElement;
    private float dragOffX, dragOffY;

    // panel geometry (framebuffer px)
    private float panelX, panelY, panelW = 500, panelH = 360;
    private float dockY;
    private int fbW, fbH;
    private float scale = 1f;
    private float us = 2f;   // UI scale — clamped so dock/panel always fit the framebuffer

    // keybind capture
    private boolean capturingKey;

    // rebindable key (extra to the registered KeyBinding)
    private Anim.Value dockHover = new Anim.Value(-1);

    public ClickGuiScreen() {
        super(net.minecraft.text.Text.literal(""));
        MinecraftClient c = MinecraftClient.getInstance();
        this.batch = Aquamarine2Client.get().hud() != null ? new ShapeBatch() : new ShapeBatch();
        this.fonts = Aquamarine2Client.get().fonts();
        this.themes = Aquamarine2Client.get().themes();
        this.hud = Aquamarine2Client.get().hud();
        this.config = Aquamarine2Client.get().config();
    }

    @Override
    public void init() {
        MinecraftClient c = MinecraftClient.getInstance();
        fbW = c.getWindow().getFramebufferWidth();
        fbH = c.getWindow().getFramebufferHeight();
        scale = c.getWindow().getScaleFactor();
        us = Math.min(scale, Math.min((fbW - 48f) / 520f, (fbH - 150f) / 380f));
        if (us < 1f) us = 1f;
        dockY = fbH - (DOCK_ICON + 30) * us;
        layoutPanel();
        panelIn.value = 0f;
        Anim.to(panelIn, 1f, 260, Anim::easeOutCubic);
        blur.init();
        blur.onResize();
    }

    private void layoutPanel() {
        panelX = (fbW - panelW * us) / 2f;
        panelY = dockY - 18 * us - panelH * us;
        if (panelY < 12) panelY = 12;
    }

    private float u(float gui) { return gui * us; }   // scaled GUI -> fb px

    // ---------------------------------------------------------------- render
    @Override
    public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        fbW = client.getWindow().getFramebufferWidth();
        fbH = client.getWindow().getFramebufferHeight();
        scale = client.getWindow().getScaleFactor();
        us = Math.min(scale, Math.min((fbW - 48f) / 520f, (fbH - 150f) / 380f));
        if (us < 1f) us = 1f;
        dockY = fbH - (DOCK_ICON + 30) * us;

        if (!frameLogged) {
            frameLogged = true;
            System.out.println("[aquamarine2] ClickGui frame #1 fb=" + fbW + "x" + fbH
                    + " us=" + us + " blur=" + themes.current().blur);
        }
        Aquamarine2Client.get().ensureFonts();
        Anim.tick();

        // flush MC entity batch so our GL sees a complete frame
        try {
            client.getBufferBuilders().getEntityVertexConsumers().draw();
        } catch (Throwable ignored) {
        }

        // capture + blur the world behind the GUI
        float pw = panelW * us, ph = panelH * us;
        if (panelX == 0) layoutPanel();
        panelX = Math.max(8, Math.min(panelX, fbW - pw - 8));
        panelY = Math.max(8, Math.min(panelY, dockY - 18 * us - ph));

        this.mouseGuiX = mouseX;
        this.mouseGuiY = mouseY;

        try {
            glState.save();
            batch.begin(fbW, fbH);
            if (themes.current().blur) {
                try {
                    blur.captureAndBlur(fbW, fbH);
                    blur.draw(batch, 0, 0, fbW, fbH, ColorUtil.withAlpha(themes.current().bg, 215));
                } catch (Throwable t) {
                    if (!logged) { logged = true; System.err.println("[aquamarine2] blur failed:"); t.printStackTrace(); }
                    batch.rect(0, 0, fbW, fbH, 0, ColorUtil.withAlpha(themes.current().bg, 215));
                }
            } else {
                batch.rect(0, 0, fbW, fbH, 0, ColorUtil.withAlpha(themes.current().bg, 215));
            }

            Theme th = themes.current();
            float time = System.currentTimeMillis() / 1000f;

            drawDock(th, time);
            if (page != Page.NONE) drawPanel(th, time);

            // HUD elements on top (essential while dragging in edit mode)
            hud.render(batch, fonts, th, fbW, fbH, time);

            batch.end();
        } catch (Throwable t) {
            if (!logged) { logged = true; System.err.println("[aquamarine2] ClickGui render failed:"); t.printStackTrace(); }
            try { batch.end(); } catch (Throwable ignored) {}
            try { context.drawText(MinecraftClient.getInstance().textRenderer,
                    "[aquamarine2] GUI error: " + t, 8, 30, 0xFFFF5555, false); } catch (Throwable ignored) {}
        } finally {
            glState.restore();
        }
    }

    private void drawDock(Theme th, float time) {
        float iconS = DOCK_ICON * us;
        float gap = DOCK_GAP * us;
        Page[] pages = {Page.HUD, Page.INTERFACE, Page.THEMES, Page.CLIENT};
        float totalW = pages.length * iconS + (pages.length - 1) * gap;
        float x = (fbW - totalW) / 2f;
        float y = dockY;

        // dock backing bar
        float barPad = 12 * us;
        b_round(x - barPad, y - barPad, totalW + barPad * 2, iconS + barPad * 2, (iconS + barPad * 2) / 2, th, time);

        for (int i = 0; i < pages.length; i++) {
            boolean active = page == pages[i];
            float cx = x + iconS / 2, cy = y + iconS / 2;
            if (active) {
                batch.shadow(x, y, iconS, iconS, iconS / 2, 10 * us, ColorUtil.withAlpha(th.accent, 140));
                batch.rectGrad(x, y, iconS, iconS, iconS / 2, th.accent, th.accent2);
            } else {
                batch.rect(x, y, iconS, iconS, iconS / 2, ColorUtil.withAlpha(th.panelAlt, 230));
                batch.stroke(x, y, iconS, iconS, iconS / 2, 1f, ColorUtil.withAlpha(th.border, 150), 0, 0);
            }
            int ic = active ? 0xFFFFFFFF : th.textDim;
            float s = iconS * 0.52f;
            switch (pages[i]) {
                case HUD -> Icons.hud(batch, cx, cy, s, ic);
                case INTERFACE -> Icons.ui(batch, cx, cy, s, ic);
                case THEMES -> Icons.themes(batch, cx, cy, s, ic);
                case CLIENT -> Icons.client(batch, cx, cy, s, ic);
            }
            x += iconS + gap;
        }

        // re-centre + close (small circles right of the dock)
        float cxR = (fbW + totalW) / 2f + 34 * us;
        circleButton(cxR, y + iconS / 2, iconS * 0.32f, th, time, "recenter");
        circleButton(cxR + iconS * 0.8f, y + iconS / 2, iconS * 0.32f, th, time, "close");
    }

    private void circleButton(float cx, float cy, float r, Theme th, float time, String kind) {
        batch.rect(cx - r, cy - r, r * 2, r * 2, r, ColorUtil.withAlpha(th.panelAlt, 220));
        batch.stroke(cx - r, cy - r, r * 2, r * 2, r, 1f, ColorUtil.withAlpha(th.border, 140), 0, 0);
        int c = th.textDim;
        if (kind.equals("recenter")) {
            // crosshair-ish re-centre glyph
            Icons.dot(batch, cx, cy, r * 0.22f, c);
            batch.rect(cx - r * 0.55f, cy - 0.75f, r * 0.35f, 1.5f, 0.75f, c);
            batch.rect(cx + r * 0.20f, cy - 0.75f, r * 0.35f, 1.5f, 0.75f, c);
            batch.rect(cx - 0.75f, cy - r * 0.55f, 1.5f, r * 0.35f, 0.75f, c);
            batch.rect(cx - 0.75f, cy + r * 0.20f, 1.5f, r * 0.35f, 0.75f, c);
        } else {
            Icons.close(batch, cx, cy, r * 1.1f, c);
        }
    }

    private void b_round(float x, float y, float w, float h, float r, Theme th, float time) {
        batch.shadow(x, y, w, h, r, 16 * us, ColorUtil.withAlpha(th.bg, 200));
        batch.rectGrad(x, y, w, h, r, th.panel, th.panelAlt);
        batch.stroke(x, y, w, h, r, 1.2f, ColorUtil.withAlpha(th.border, 150), th.waveAmp * 0.6f, time * th.waveSpeed);
    }

    private void drawPanel(Theme th, float time) {
        float x = panelX, y = panelY, w = panelW * us, h = panelH * us;
        float r = th.radius * us * 1.2f;
        float a = panelIn.value;

        // panel body (slightly translucent so the blur shows)
        batch.shadow(x, y, w, h, r, th.shadow * us, ColorUtil.withAlpha(th.accent, (int) (120 * a)));
        batch.rectGrad(x, y, w, h, r,
                ColorUtil.alpha(th.panel, 0.94f * a), ColorUtil.alpha(th.panelAlt, 0.96f * a));
        batch.stroke(x, y, w, h, r, 1.4f, ColorUtil.alpha(th.accent, 0.85f * a), th.waveAmp, time * th.waveSpeed);

        // title bar
        float pad = 18 * us;
        String title = switch (page) {
            case HUD -> "HUD";
            case INTERFACE -> "INTERFACE";
            case THEMES -> "THEMES";
            case CLIENT -> "CLIENT";
            default -> "";
        };
        fonts.draw(batch, title, x + pad, y + pad, 15 * us, ColorUtil.alpha(th.text, a), FontRenderer.Weight.SEMI);
        fonts.draw(batch, page.subtitle(), x + pad, y + pad + 17 * us, 11 * us,
                ColorUtil.alpha(th.textDim, a), FontRenderer.Weight.REGULAR);

        // close button inside the panel
        float bx = x + w - pad - 16 * us, by = y + pad - 2 * us;
        Icons.close(batch, bx + 8 * us, by + 8 * us, 14 * us, ColorUtil.alpha(th.textDim, a));

        // resize chevron (top-left corner of panel)
        Icons.chevron(batch, x + 14 * us, y + 14 * us, 16 * us, ColorUtil.alpha(th.textDim, a));

        float contentY = y + pad + 40 * us;
        switch (page) {
            case HUD -> drawHudPage(th, x + pad, contentY, w - pad * 2, h - pad * 2 - 40 * us, a, time);
            case INTERFACE -> drawInterfacePage(th, x + pad, contentY, w - pad * 2, h - pad * 2 - 40 * us, a, time);
            case THEMES -> drawThemesPage(th, x + pad, contentY, w - pad * 2, h - pad * 2 - 40 * us, a, time);
            case CLIENT -> drawClientPage(th, x + pad, contentY, w - pad * 2, h - pad * 2 - 40 * us, a, time);
            default -> {}
        }
    }

    // ----------------------------------------------------------------- pages
    private void drawHudPage(Theme th, float x, float y, float w, float h, float a, float time) {
        String[][] rows = {
                {"Watermark", "watermark"},
                {"FPS", "fps"},
                {"Dynamic Island", "island"},
                {"Info Corner", "info"},
                {"Scoreboard", "scoreboard"},
                {"Notifications", "notifications"},
                {"Clock", "clock"},
                {"Session", "session"},
        };
        float rowH = 30 * us;
        float colW = (w - 14 * us) / 2;
        for (int i = 0; i < rows.length; i++) {
            int col = i / 4, row = i % 4;
            float rx = x + col * (colW + 14 * us);
            float ry = y + row * rowH;
            boolean on = hudElementEnabled(rows[i][1]);
            batch.rect(rx, ry, colW, rowH - 6, 8 * us, ColorUtil.alpha(th.bg, 0.55f * a));
            fonts.draw(batch, rows[i][0], rx + 10 * us, ry + (rowH - 6 - 12 * us) / 2, 12 * us,
                    ColorUtil.alpha(on ? th.text : th.textDim, a), FontRenderer.Weight.REGULAR);
            toggle(rx + colW - 44 * us, ry + 5 * us, on, th, a);
        }
        // edit button
        float ey = y + 4 * rowH + 10 * us;
        button(x, ey, 150 * us, 30 * us, "Edit HUD positions", th, a, false);
        fonts.draw(batch, "drag elements in-game, then return here", x + 165 * us, ey + 9 * us,
                11 * us, ColorUtil.alpha(th.textDim, a), FontRenderer.Weight.REGULAR);
    }

    private void drawInterfacePage(Theme th, float x, float y, float w, float h, float a, float time) {
        slider(x, y, w, "HUD scale", config.hudScale, 0.6f, 1.8f, th, a, v -> {
            config.hudScale = v;
            config.save();
        });
        slider(x, y + 44 * us, w, "Blur radius", config.blurRadius, 0f, 24f, th, a, v -> {
            config.blurRadius = v;
            config.save();
        });
        float ty = y + 44 * us * 2 + 8 * us;
        batch.rect(x, ty, w, 34 * us, 8 * us, ColorUtil.alpha(th.bg, 0.55f * a));
        fonts.draw(batch, "Custom scoreboard sidebar", x + 12 * us, ty + 11 * us, 12 * us,
                ColorUtil.alpha(th.text, a), FontRenderer.Weight.REGULAR);
        toggle(x + w - 56 * us, ty + 7 * us, config.customScoreboard, th, a);
    }

    private void drawThemesPage(Theme th, float x, float y, float w, float h, float a, float time) {
        var list = themes.themes();
        int cols = 8;
        float cell = (w - (cols - 1) * 8 * us) / cols;
        float swatch = cell - 8 * us;
        int maxRows = Math.max(1, (int) ((h - 92 * us) / cell));
        int shown = Math.min(list.size(), cols * maxRows);
        for (int i = 0; i < shown; i++) {
            int col = i % cols, row = i / cols;
            float cx = x + col * (cell);
            float cy = y + row * (cell);
            Theme t = list.get(i);
            boolean sel = themes.index() == i;
            batch.rectGrad(cx, cy, swatch, swatch, 7 * us, t.panel, t.bg);
            batch.rect(cx, cy + swatch * 0.55f, swatch, swatch * 0.45f, 7 * us, t.accent);
            batch.rect(cx, cy + swatch - 7 * us, swatch, 7 * us, 0, t.accent2);
            if (sel) {
                batch.stroke(cx - 1.5f, cy - 1.5f, swatch + 3, swatch + 3, 8 * us, 2f, th.accent, 0, time * th.waveSpeed);
            } else {
                batch.stroke(cx, cy, swatch, swatch, 7 * us, 1f, ColorUtil.withAlpha(th.border, 120), 0, 0);
            }
        }
        // settings row under the grid
        float rowsUsed = (int) Math.ceil(shown / (float) cols);
        float sy = y + rowsUsed * cell + 6 * us;
        slider(x, sy, w, "Border wave", th.waveAmp, 0f, 1f, th, a, v -> {
            th.waveAmp = v;
            persistTheme(th);
        });
        slider(x, sy + 40 * us, w, "Glow", th.shadow, 0f, 40f, th, a, v -> {
            th.shadow = v;
            persistTheme(th);
        });
    }

    private void drawClientPage(Theme th, float x, float y, float w, float h, float a, float time) {
        // logo + name
        float logoH = 34 * us;
        float lw = Logo.draw(batch, x, y, logoH, ColorUtil.alpha(0xFFFFFFFF, a));
        fonts.draw(batch, "aquamarine", x + lw + 10 * us, y + 2 * us, 20 * us,
                ColorUtil.alpha(th.text, a), FontRenderer.Weight.SEMI);
        float nw = fonts.width("aquamarine", 20 * us, FontRenderer.Weight.SEMI);
        fonts.draw(batch, "2", x + lw + 13 * us + nw, y + 2 * us, 20 * us,
                ColorUtil.alpha(th.accent, a), FontRenderer.Weight.SEMI);
        fonts.draw(batch, "visual client · 1.21.11", x + lw + 10 * us, y + 24 * us, 11 * us,
                ColorUtil.alpha(th.textDim, a), FontRenderer.Weight.REGULAR);

        // keybind row
        float ky = y + 60 * us;
        batch.rect(x, ky, w, 40 * us, 8 * us, ColorUtil.alpha(th.bg, 0.55f * a));
        fonts.draw(batch, "ClickGUI key", x + 12 * us, ky + 8 * us, 12 * us,
                ColorUtil.alpha(th.text, a), FontRenderer.Weight.SEMI);
        fonts.draw(batch, capturingKey ? "press any key..." : "rebind",
                x + 12 * us, ky + 22 * us, 11 * us,
                ColorUtil.alpha(capturingKey ? th.accent : th.textDim, a), FontRenderer.Weight.REGULAR);
        String keyName = capturingKey ? "..." : keyName(config.clickGuiKey);
        float kw = fonts.width(keyName, 13 * us, FontRenderer.Weight.SEMI);
        batch.rect(x + w - 24 * us - kw - 20 * us, ky + 9 * us, kw + 20 * us, 22 * us,
                6 * us, ColorUtil.alpha(th.panelAlt, a));
        fonts.draw(batch, keyName, x + w - 14 * us - kw, ky + 14 * us, 13 * us,
                ColorUtil.alpha(th.accent, a), FontRenderer.Weight.SEMI);

        fonts.draw(batch, "HUD elements can be repositioned from the HUD page.",
                x, ky + 56 * us, 11 * us, ColorUtil.alpha(th.textDim, a), FontRenderer.Weight.REGULAR);
        fonts.draw(batch, "config: config/aquamarine2.json", x, ky + 74 * us, 11 * us,
                ColorUtil.alpha(th.textDim, a), FontRenderer.Weight.REGULAR);
    }

    // ------------------------------------------------------------- controls
    private void toggle(float x, float y, boolean on, Theme th, float a) {
        float w = 36 * us, h = 18 * us, r = h / 2;
        batch.rect(x, y, w, h, r, ColorUtil.alpha(on ? th.accent : th.bg, a));
        batch.stroke(x, y, w, h, r, 1f, ColorUtil.alpha(on ? th.accent : th.border, a), 0, 0);
        float kx = on ? x + w - h + 2 : x + 2;
        batch.rect(kx, y + 2, h - 4, h - 4, (h - 4) / 2, ColorUtil.alpha(0xFFFFFFFF, a));
    }

    private void button(float x, float y, float w, float h, String label, Theme th, float a, boolean hot) {
        batch.rect(x, y, w, h, 8 * us, ColorUtil.alpha(hot ? th.accent : th.panelAlt, a));
        batch.stroke(x, y, w, h, 8 * us, 1f, ColorUtil.alpha(th.border, a), 0, 0);
        float tw = fonts.width(label, 12 * us, FontRenderer.Weight.SEMI);
        fonts.draw(batch, label, x + (w - tw) / 2, y + (h - 12 * us) / 2 - 1, 12 * us,
                ColorUtil.alpha(hot ? 0xFFFFFFFF : th.text, a), FontRenderer.Weight.SEMI);
    }

    private interface FloatSink { void accept(float v); }

    private void slider(float x, float y, float w, String label, float value, float min, float max,
                        Theme th, float a, FloatSink sink) {
        float trackW = w;
        float tw = fonts.width(label, 12 * us, FontRenderer.Weight.REGULAR);
        fonts.draw(batch, label, x, y, 12 * us, ColorUtil.alpha(th.text, a), FontRenderer.Weight.REGULAR);
        String val = String.format("%.2f", value);
        float vw = fonts.widthMono(val, 11 * us, FontRenderer.Mono.REGULAR);
        fonts.drawMono(batch, val, x + trackW - vw, y + 1, 11 * us,
                ColorUtil.alpha(th.accent, a), FontRenderer.Mono.REGULAR);
        float ty = y + 20 * us, th2 = 5 * us;
        batch.rect(x, ty, trackW, th2, th2 / 2, ColorUtil.alpha(th.bg, a));
        float t = (value - min) / (max - min);
        batch.rect(x, ty, trackW * t, th2, th2 / 2, ColorUtil.alpha(th.accent, a));
        float kx = x + trackW * t - th2;
        batch.rect(kx, ty - 3 * us, th2 * 2, th2 + 6 * us, (th2 + 6 * us) / 2,
                ColorUtil.alpha(0xFFFFFFFF, a));
    }

    // ---------------------------------------------------------------- input
    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        MinecraftClient c = MinecraftClient.getInstance();
        float mx = (float) (mouseGuiX), my = (float) (mouseGuiY);
        float mxf = mx * scale, myf = my * scale;
        float time = System.currentTimeMillis() / 1000f;

        // panel resize chevron
        if (page != Page.NONE && dist(mxf, myf, panelX + 14 * us, panelY + 14 * us) < 16 * us) {
            resizing = true;
            dragDx = mxf - panelX;
            dragDy = myf - panelY;
            return true;
        }

        // dock icons
        Page[] pages = {Page.HUD, Page.INTERFACE, Page.THEMES, Page.CLIENT};
        float iconS = DOCK_ICON * us, gap = DOCK_GAP * us;
        float totalW = pages.length * iconS + (pages.length - 1) * gap;
        float dx = (fbW - totalW) / 2f;
        for (Page p : pages) {
            if (inside(mxf, myf, dx, dockY, iconS, iconS)) {
                page = (page == p) ? Page.NONE : p;
                panelIn.value = 0f;
                Anim.to(panelIn, 1f, 240, Anim::easeOutCubic);
                capturingKey = false;
                return true;
            }
            dx += iconS + gap;
        }
        // recenter / close
        float cxR = (fbW + totalW) / 2f + 34 * us;
        if (dist(mxf, myf, cxR, dockY + iconS / 2) < iconS * 0.4f) {
            panelX = (fbW - panelW * us) / 2f;
            return true;
        }
        if (dist(mxf, myf, cxR + iconS * 0.8f, dockY + iconS / 2) < iconS * 0.4f) {
            close();
            return true;
        }

        if (page == Page.NONE) return true;

        // panel close X
        float pad = 18 * us;
        float bx = panelX + panelW * us - pad - 16 * us + 8 * us;
        float by = panelY + pad + 6 * us;
        if (dist(mxf, myf, bx, by) < 14 * us) {
            close();
            return true;
        }

        handlePageClick(mxf, myf);
        return true;
    }

    private void handlePageClick(float mxf, float myf) {
        Theme th = themes.current();
        float pad = 18 * us;
        float x = panelX + pad, y = panelY + pad + 40 * us;
        float w = panelW * us - pad * 2;

        if (page == Page.HUD) {
            String[][] rows = {
                    {"Watermark", "watermark"}, {"FPS", "fps"}, {"Dynamic Island", "island"},
                    {"Info Corner", "info"}, {"Scoreboard", "scoreboard"},
                    {"Notifications", "notifications"}, {"Clock", "clock"}, {"Session", "session"},
            };
            float rowH = 30 * us;
            float colW = (w - 14 * us) / 2;
            for (int i = 0; i < rows.length; i++) {
                int col = i / 4, row = i % 4;
                float rx = x + col * (colW + 14 * us);
                float ry = y + row * rowH;
                if (inside(mxf, myf, rx, ry, colW, rowH - 6)) {
                    setHudElementEnabled(rows[i][1], !hudElementEnabled(rows[i][1]));
                    config.save();
                    hud.notify(rows[i][0], hudElementEnabled(rows[i][1]) ? "shown" : "hidden", 0);
                    return;
                }
            }
            float ey = y + 4 * rowH + 10 * us;
            if (inside(mxf, myf, x, ey, 150 * us, 30 * us)) {
                config.hudEditMode = !config.hudEditMode;
                config.save();
                draggingHud = false;
                draggedElement = null;
                hud.notify("HUD edit", config.hudEditMode ? "drag elements to move them" : "positions saved",
                        config.hudEditMode ? 0 : 1);
                return;
            }
        } else if (page == Page.THEMES) {
            var list = themes.themes();
            int cols = 8;
            float cell = (w - (cols - 1) * 8 * us) / cols;
            float ch = panelH * us - pad * 2 - 40 * us;
            int maxRows = Math.max(1, (int) ((ch - 92 * us) / cell));
            int shown = Math.min(list.size(), cols * maxRows);
            for (int i = 0; i < shown; i++) {
                int col = i % cols, row = i / cols;
                float cx = x + col * cell, cy = y + row * cell;
                if (inside(mxf, myf, cx, cy, cell - 8 * us, cell - 8 * us)) {
                    themes.select(i);
                    hud.notify("Theme", list.get(i).name, 1);
                    return;
                }
            }
        } else if (page == Page.CLIENT) {
            float ky = y + 60 * us;
            if (inside(mxf, myf, x, ky, w, 40 * us)) {
                capturingKey = true;
            }
        }
    }

    @Override
    public boolean mouseReleased(Click click) {
        resizing = false;
        draggingHud = false;
        draggedElement = null;
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double dx, double dy) {
        float mxf = mouseGuiX * scale, myf = mouseGuiY * scale;
        if (resizing) {
            panelX = mxf - dragDx;
            panelY = myf - dragDy;
            return true;
        }
        if (draggingHud && draggedElement != null) {
            draggedElement.fx = (mxf - dragOffX) / fbW;
            draggedElement.fy = (myf - dragOffY) / fbH;
            draggedElement.fx = clamp01(draggedElement.fx);
            draggedElement.fy = clamp01(draggedElement.fy);
            return true;
        }
        if (config.hudEditMode) {
            HudManager.HudElement hit = hitElement(mxf, myf);
            if (hit != null) {
                draggingHud = true;
                draggedElement = hit;
                dragOffX = mxf - hit.fx * fbW;
                dragOffY = myf - hit.fy * fbH;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseScrolled(double horizontal, double vertical, double x, double y) {
        return false; // everything fits
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (capturingKey) {
            int code = input.getKeycode();
            if (code > 0) {
                config.clickGuiKey = code;
                config.save();
                capturingKey = false;
                hud.notify("Keybind", "ClickGUI " + keyName(code), 1);
            }
            return true;
        }
        if (input.isEscape()) {
            close();
            return true;
        }
        if (input.isEnterOrSpace() && page == Page.NONE) {
            page = Page.THEMES;
            return true;
        }
        return false;
    }

    @Override
    public boolean charTyped(CharInput input) {
        return false; // no text fields
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false; // keep the world running while the GUI is open
    }

    @Override
    public void close() {
        capturingKey = false;
        config.save();
        themes.saveCustom();
        MinecraftClient.getInstance().setScreen(null);
    }

    // ------------------------------------------------------------- helpers
    /** Called from the mixin every frame so drags work while GUI is closed (edit mode). */
    public static void tickHudEdit() {
        // placeholder: edit-mode dragging is handled inside the screen
    }

    private HudManager.HudElement hitElement(float mxf, float myf) {
        for (HudManager.HudElement e : hud.elements()) {
            if (!e.enabled) continue;
            float ex = e.fx * fbW, ey = e.fy * fbH;
            float[] sz = elementSize(e.id);
            if (inside(mxf, myf, ex - 8, ey - 8, sz[0] + 16, sz[1] + 16)) return e;
        }
        return null;
    }

    private static float[] elementSize(String id) {
        return switch (id) {
            case "watermark" -> new float[]{110, 27};
            case "fps" -> new float[]{80, 27};
            case "island" -> new float[]{92, 30};
            case "info" -> new float[]{95, 74};
            case "scoreboard" -> new float[]{160, 170};
            case "notifications" -> new float[]{220, 52};
            case "clock" -> new float[]{120, 46};
            case "session" -> new float[]{95, 44};
            default -> new float[]{80, 30};
        };
    }

    private boolean hudElementEnabled(String id) {
        return switch (id) {
            case "watermark" -> config.hudWatermark;
            case "fps" -> config.hudFps;
            case "island" -> config.hudIsland;
            case "info" -> config.hudInfo;
            case "scoreboard" -> config.hudScoreboard;
            case "notifications" -> config.hudNotifications;
            case "clock" -> config.hudClock;
            case "session" -> config.hudSession;
            default -> true;
        };
    }

    private void setHudElementEnabled(String id, boolean v) {
        switch (id) {
            case "watermark" -> config.hudWatermark = v;
            case "fps" -> config.hudFps = v;
            case "island" -> config.hudIsland = v;
            case "info" -> config.hudInfo = v;
            case "scoreboard" -> config.hudScoreboard = v;
            case "notifications" -> config.hudNotifications = v;
            case "clock" -> config.hudClock = v;
            case "session" -> config.hudSession = v;
            default -> {}
        }
    }

    private void persistTheme(Theme th) {
        if (themes.index() == themes.themes().size()) {
            themes.custom(); // already the custom slot
            config.customTheme = th;
            config.save();
        }
    }

    private static String keyName(int code) {
        return switch (code) {
            case 256 -> "ESC";
            case 257 -> "ENTER";
            case 258 -> "TAB";
            case 259 -> "BACKSPACE";
            case 262 -> "RIGHT";
            case 263 -> "LEFT";
            case 264 -> "DOWN";
            case 265 -> "UP";
            case 32 -> "SPACE";
            case 340 -> "LSHIFT";
            case 341 -> "LCTRL";
            case 342 -> "LALT";
            case 344 -> "RSHIFT";
            case 345 -> "RCTRL";
            case 346 -> "RALT";
            default -> {
                if (code >= 48 && code <= 57) yield String.valueOf((char) code);
                if (code >= 65 && code <= 90) yield String.valueOf((char) code);
                if (code >= 290 && code <= 301) yield "F" + (code - 289);
                yield "KEY" + code;
            }
        };
    }

    private static boolean inside(float px, float py, float x, float y, float w, float h) {
        return px >= x && px <= x + w && py >= y && py <= y + h;
    }

    private static float dist(float px, float py, float x, float y) {
        float dx = px - x, dy = py - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    private static float clamp01(float v) { return Math.max(0f, Math.min(1f, v)); }

    /** Track mouse in GUI units — Screen gets raw scaled coords via mouseMoved. */
    @Override
    public void mouseMoved(double x, double y) {
        this.mouseGuiX = (float) x;
        this.mouseGuiY = (float) y;
    }
}
