package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.config.Config;
import aquamarine.aquamarine2.client.hud.Hud;
import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BooleanSetting;
import aquamarine.aquamarine2.client.module.setting.ButtonSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.KeybindSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.module.setting.SliderSetting;
import aquamarine.aquamarine2.client.render.Anim;
import aquamarine.aquamarine2.client.render.Blur;
import aquamarine.aquamarine2.client.render.Font;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Icons;
import aquamarine.aquamarine2.client.render.Render2D;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.util.Util;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Aquamarine ClickGUI: draggable/resizable window, bottom icon dock, 3 pages. */
public final class ClickGuiScreen extends Screen {
    private enum Page {MODULES, THEMES, SETTINGS}

    private float winX, winY, winW = 660, winH = 440;
    private float openT;
    private boolean closing;
    private Page page = Page.MODULES;
    private Category category = Category.HUD;
    private float scroll, scrollTarget;
    private float pageT = 1f;
    private int pageDir = 1;
    private boolean draggingWindow, resizing;
    private float dragOffX, dragOffY;
    private float resizeStartW, resizeStartH, resizeStartMx, resizeStartMy;
    private float fpsShown = 60f;

    private final TextField search = new TextField();
    private final TextField themeName = new TextField();
    private final Set<String> expanded = new HashSet<>();
    private final Map<String, Float> expandAnim = new HashMap<>();

    // theme editor
    private final ColorSetting editAccent = new ColorSetting("Accent", "", 0xFF3ED6D2);
    private final ColorSetting editPanel = new ColorSetting("Panel", "", 0xE60E1518);
    private final SliderSetting editGlow = new SliderSetting("Glow", "", 0.55, 0, 1, 0.05);
    private final SliderSetting editWave = new SliderSetting("Wave Speed", "", 1, 0.2, 3, 0.1);
    private final SliderSetting editRadius = new SliderSetting("Radius", "", 14, 4, 28, 1);
    private final SliderSetting editBlur = new SliderSetting("Blur", "", 1, 0.5, 3, 0.1);
    private final SliderSetting editShadow = new SliderSetting("Shadow", "", 0.6, 0, 1, 0.05);
    private String editingName = "";

    // layout (recomputed every frame, used by input)
    private float ex, ey, ew, eh;
    private float contentX, contentY, contentW, contentH;
    private float dockX, dockY, dockW, dockH;
    private final float[][] dockBtns = new float[3][4];
    private final List<CardRect> cardRects = new ArrayList<>();
    private final List<SettingRect> settingRects = new ArrayList<>();
    private final List<ThemeRect> themeRects = new ArrayList<>();
    private float closeBtnX, closeBtnY, centerBtnX, centerBtnY;
    private final float[] searchRect = new float[4];
    private final float[] themeNameRect = new float[4];
    private final float[][] pillRects = new float[3][4];
    private float editorX, editorY, editorW;
    private final List<float[]> editorBtns = new ArrayList<>();
    private float hudToggleX, hudToggleY, hudToggleW, hudToggleH;
    private float resetBtnX, resetBtnY, resetBtnW, resetBtnH;
    private float saveBtnX, saveBtnY, saveBtnW, saveBtnH;

    private static final class CardRect {
        Module module;
        float x, y, w, h;
        float settingsY;
    }

    private static final class SettingRect {
        Module module;
        Setting setting;
        float x, y, w;
    }

    private static final class ThemeRect {
        Theme theme;
        float x, y, w, h;
    }

    public ClickGuiScreen() {
        super(Text.literal("Aquamarine"));
        search.placeholder = "Search...";
        themeName.placeholder = "Theme name";
        themeName.maxLength = 20;
        syncEditorFromCurrent();
    }

    @Override
    protected void init() {
        super.init();
        Module cg = ModuleManager.get("clickgui");
        boolean autocenter = true;
        if (cg != null) {
            BooleanSetting b = cg.get("Auto Center");
            if (b != null) autocenter = b.value;
        }
        if (Config.guiX >= 0 && !autocenter) {
            winX = (float) Config.guiX;
            winY = (float) Config.guiY;
            winW = (float) Config.guiW;
            winH = (float) Config.guiH;
        } else {
            winW = (float) Config.guiW;
            winH = (float) Config.guiH;
            centerWindow();
        }
        clampWindow();
        openT = 0f;
        closing = false;
    }

    private void centerWindow() {
        winX = (width - winW) / 2f;
        winY = (height - winH) / 2f;
    }

    private void clampWindow() {
        winW = Util.clamp(winW, 480f, Math.max(480f, width - 24f));
        winH = Util.clamp(winH, 320f, Math.max(320f, height - 24f));
        winX = Util.clamp(winX, 4f, Math.max(4f, width - winW - 4f));
        winY = Util.clamp(winY, 4f, Math.max(4f, height - winH - 4f));
    }

    private void requestClose() {
        closing = true;
    }

    @Override
    public void close() {
        Config.guiX = winX;
        Config.guiY = winY;
        Config.guiW = winW;
        Config.guiH = winH;
        ModuleManager.saveAll();
        Config.saveNow();
        super.close();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    // ---------- render ----------

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        Fonts.ensureLoaded();
        float dt = Aquamarine2Client.frameDelta();
        Module cg = ModuleManager.get("clickgui");
        boolean anims = true;
        float animSpeed = 1f;
        if (cg != null) {
            BooleanSetting b = cg.get("Animations");
            if (b != null) anims = b.value;
            SliderSetting s = cg.get("Anim Speed");
            if (s != null) animSpeed = (float) s.value;
        }
        float speed = anims ? 7f * animSpeed : 60f;
        openT = Util.damp(openT, closing ? 0f : 1f, speed, dt);
        if (closing && openT < 0.03f) {
            close();
            return;
        }
        pageT = Math.min(1f, pageT + dt * 3.5f * animSpeed);
        scroll = Util.damp(scroll, scrollTarget, 12f, dt);
        MinecraftClient mc = MinecraftClient.getInstance();
        fpsShown = Util.damp(fpsShown, mc.getCurrentFps(), 8f, dt);
        if (!Fonts.MAIN.loaded()) return;

        Theme theme = ThemeManager.current();
        float scale = Math.max(0.2f, Anim.easeOutBack(Math.min(1f, openT)));
        float cx = winX + winW / 2f, cy = winY + winH / 2f;
        ew = winW * scale;
        eh = winH * scale;
        ex = cx - ew / 2f;
        ey = cy - eh / 2f;

        Render2D.begin(width, height, mc.getWindow().getFramebufferWidth(), mc.getWindow().getFramebufferHeight(),
                mc.getWindow().getScaleFactor());
        Render2D.setGlobalAlpha(Math.min(1f, openT * 1.4f));
        Module blurMod = ModuleManager.get("blur");
        if (blurMod != null && blurMod.enabled && Blur.available()) {
            SliderSetting s = blurMod.get("Strength");
            Blur.capture(s != null ? (float) s.value * theme.blur : theme.blur);
        }

        // shadow + panel
        Hud.panel(ex, ey, ew, eh, theme.radius, theme);
        // neon waves along the top edge
        Module waves = ModuleManager.get("waves");
        if (waves != null && waves.enabled) {
            SliderSetting sp = waves.get("Speed");
            SliderSetting amp = waves.get("Amplitude");
            float time = System.currentTimeMillis() / 1000f;
            Render2D.neonWave(ex + 16f, ey + 2f, ew - 32f, amp != null ? (float) amp.value : 3f,
                    sp != null ? (float) sp.value : 1f, time, theme.accent, 0.55f);
        }

        float headerH = 38f;
        drawHeader(theme, headerH, mouseX, mouseY);
        float dockH = 46f;
        dockW = 3 * 52f + 16f;
        dockH = 46f;
        dockX = cx - dockW / 2f;
        dockY = ey + eh - dockH / 2f;
        contentX = ex + 14f;
        contentY = ey + headerH + 8f;
        contentW = ew - 28f;
        contentH = dockY - contentY - 10f;

        float mx = toLocalX(mouseX);
        float my = toLocalY(mouseY);
        cardRects.clear();
        settingRects.clear();
        themeRects.clear();
        editorBtns.clear();
        float slide = (1f - Anim.easeOutCubic(pageT)) * 24f * pageDir;
        Render2D.scissor(contentX, contentY, contentW, contentH);
        switch (page) {
            case MODULES -> drawModulesPage(theme, mx, my, slide);
            case THEMES -> drawThemesPage(theme, mx, my, slide);
            case SETTINGS -> drawSettingsPage(theme, mx, my, slide);
        }
        Render2D.clearScissor();
        drawDock(theme, mx, my);
        drawGrip(theme, mx, my);
        Render2D.setGlobalAlpha(1f);
        Render2D.end();
    }

    private float toLocalX(float mx) {
        float cx = winX + winW / 2f;
        float scale = Math.max(0.2f, Anim.easeOutBack(Math.min(1f, openT)));
        return cx + (mx - cx) / scale;
    }

    private float toLocalY(float my) {
        float cy = winY + winH / 2f;
        float scale = Math.max(0.2f, Anim.easeOutBack(Math.min(1f, openT)));
        return cy + (my - cy) / scale;
    }

    private void drawHeader(Theme theme, float headerH, int mouseX, int mouseY) {
        Font disp = Fonts.DISPLAY;
        Font f = Fonts.MAIN;
        float mx = toLocalX(mouseX);
        float my = toLocalY(mouseY);
        float cy = ey + headerH / 2f;
        if (Fonts.logoTexture() > 0) {
            Render2D.textured(ex + 14f, cy - 10f, 20f, 20f, Fonts.logoTexture(), theme.text);
        } else {
            Icons.sparkles(ex + 24f, cy, 18f, theme.accent);
        }
        disp.draw("AQUAMARINE", ex + 42f, cy - disp.height(13f) / 2f, 13f, theme.text);
        f.draw("1.21.11", ex + 42f + disp.measure("AQUAMARINE", 13f) + 8f, cy - f.height(9f) / 2f, 9f, theme.textDim);

        // right side: fps, center, close
        String fps = String.valueOf(Math.round(fpsShown));
        float fpsW = f.measure(fps, 10f, true);
        f.draw(fps, ex + ew - 14f - 22f - 22f - 8f - fpsW, cy - f.height(10f) / 2f, 10f, theme.accent, false, true);
        centerBtnX = ex + ew - 14f - 22f - 22f;
        centerBtnY = cy - 11f;
        boolean centerHover = Util.inRect(mx, my, centerBtnX, centerBtnY, 22f, 22f);
        Render2D.roundedRect(centerBtnX, centerBtnY, 22f, 22f, 6f, centerHover ? Util.alpha(theme.accent, 0.25f) : Util.alpha(theme.panelAlt, 0.9f));
        Icons.target(centerBtnX + 11f, centerBtnY + 11f, 13f, centerHover ? theme.accent : theme.textDim);
        closeBtnX = ex + ew - 14f - 22f;
        closeBtnY = cy - 11f;
        boolean closeHover = Util.inRect(mx, my, closeBtnX, closeBtnY, 22f, 22f);
        Render2D.roundedRect(closeBtnX, closeBtnY, 22f, 22f, 6f, closeHover ? Util.alpha(0xFFFF5C5C, 0.3f) : Util.alpha(theme.panelAlt, 0.9f));
        Icons.close(closeBtnX + 11f, closeBtnY + 11f, 12f, closeHover ? 0xFFFF8A8A : theme.textDim);
        Render2D.rect(ex + 14f, ey + headerH - 1f, ew - 28f, 1f, Util.alpha(0xFFFFFFFF, 0.06f));
    }

    private void drawDock(Theme theme, float mx, float my) {
        // wave connectors from window bottom edge to the dock
        Module waves = ModuleManager.get("waves");
        float time = System.currentTimeMillis() / 1000f;
        if (waves != null && waves.enabled) {
            SliderSetting sp = waves.get("Speed");
            float leftW = dockX - ex - 20f;
            float rightX = dockX + dockW + 20f;
            float rightW = ex + ew - rightX - 20f;
            if (leftW > 10f) Render2D.neonWave(ex + 20f, ey + eh - 2f, leftW, 2f, sp != null ? (float) sp.value : 1f, time, theme.accent, 0.4f);
            if (rightW > 10f) Render2D.neonWave(rightX, ey + eh - 2f, rightW, 2f, sp != null ? (float) sp.value : 1f, time, theme.accent, 0.4f);
        }
        Hud.panel(dockX, dockY, dockW, dockH, dockH / 2f, theme);
        Page[] pages = {Page.MODULES, Page.THEMES, Page.SETTINGS};
        String[] icons = {"sliders", "palette", "gear"};
        String[] labels = {"Modules", "Themes", "Settings"};
        Font f = Fonts.MAIN;
        for (int i = 0; i < 3; i++) {
            float bx = dockX + 8f + i * 52f;
            float by = dockY + 6f;
            float bs = 34f;
            dockBtns[i][0] = bx;
            dockBtns[i][1] = by;
            dockBtns[i][2] = bs;
            dockBtns[i][3] = bs;
            boolean active = page == pages[i];
            boolean hover = Util.inRect(mx, my, bx, by, bs, bs);
            float bcx = bx + bs / 2f, bcy = by + bs / 2f;
            if (active) {
                Module glow = ModuleManager.get("glow");
                float gi = glow != null ? (float) ((SliderSetting) glow.get("Intensity")).value : 0.55f;
                for (int l = 3; l >= 1; l--) {
                    Render2D.circle(bcx, bcy, bs / 2f + l * 3f, Util.alpha(theme.accent, 0.05f * gi * (4f - l)));
                }
                Render2D.circle(bcx, bcy, bs / 2f, theme.accent);
                Icons.draw(icons[i], bcx, bcy, 17f, 0xFF0A0F12);
            } else {
                if (hover) Render2D.circle(bcx, bcy, bs / 2f, Util.alpha(theme.accent, 0.18f));
                Icons.draw(icons[i], bcx, bcy, 17f, hover ? theme.text : theme.textDim);
            }
            if (hover) {
                float tw = f.measure(labels[i], 9f);
                Render2D.roundedRect(bcx - tw / 2f - 6f, by - 22f, tw + 12f, 16f, 5f, Util.alpha(theme.panel, 0.95f));
                f.draw(labels[i], bcx - tw / 2f, by - 22f + 3f, 9f, theme.text);
            }
        }
    }

    private void drawGrip(Theme theme, float mx, float my) {
        float gx = ex + ew - 16f;
        float gy = ey + eh - 16f;
        boolean hover = Util.inRect(mx, my, gx - 4f, gy - 4f, 20f, 20f);
        int col = hover ? theme.accent : theme.textDim;
        Render2D.triangle(gx, gy + 10f, gx + 10f, gy + 10f, gx + 10f, gy, Util.alpha(col, 0.9f));
        Render2D.triangle(gx + 2f, gy + 10f, gx + 10f, gy + 10f, gx + 10f, gy + 2f, Util.alpha(theme.panel, 0.9f));
        Render2D.triangle(gx + 4f, gy + 10f, gx + 10f, gy + 10f, gx + 10f, gy + 4f, Util.alpha(col, 0.9f));
    }

    // ---------- modules page ----------

    private void drawModulesPage(Theme theme, float mx, float my, float slide) {
        Font f = Fonts.MAIN;
        // category pills
        float py = contentY;
        float px = contentX;
        Category[] cats = Category.values();
        for (int i = 0; i < cats.length; i++) {
            float pw = f.measure(cats[i].label, 10f, true) + 26f;
            pillRects[i][0] = px;
            pillRects[i][1] = py;
            pillRects[i][2] = pw;
            pillRects[i][3] = 24f;
            boolean active = category == cats[i];
            boolean hover = Util.inRect(mx, my, px, py, pw, 24f);
            Render2D.roundedRect(px, py, pw, 24f, 12f, active ? theme.accent : (hover ? Util.alpha(theme.accent, 0.15f) : Util.alpha(theme.panelAlt, 0.9f)));
            Icons.draw(cats[i].icon, px + 13f, py + 12f, 12f, active ? 0xFF0A0F12 : theme.textDim);
            f.draw(cats[i].label, px + 22f, py + 12f - f.height(10f) / 2f, 10f, active ? 0xFF0A0F12 : theme.text, true);
            px += pw + 8f;
        }
        // search
        float sw = 150f;
        searchRect[0] = contentX + contentW - sw;
        searchRect[1] = py;
        searchRect[2] = sw;
        searchRect[3] = 24f;
        search.render(searchRect[0], searchRect[1], sw, 24f, theme, f);
        Icons.search(searchRect[0] + 12f, py + 12f, 11f, theme.textDim);

        float listY = py + 32f - scroll;
        float listH = contentH - 32f;
        String q = search.text.trim().toLowerCase();
        float totalH = 0;
        List<Module> mods = ModuleManager.byCategory(category);
        for (Module m : mods) {
            if (!q.isEmpty() && !(m.name.toLowerCase().contains(q) || m.desc.toLowerCase().contains(q))) continue;
            totalH += cardHeight(m) + 8f;
        }
        scrollTarget = Util.clamp(scrollTarget, 0f, Math.max(0f, totalH - listH));
        scroll = Util.clamp(scroll, 0f, Math.max(0f, totalH - listH));

        for (Module m : mods) {
            if (!q.isEmpty() && !(m.name.toLowerCase().contains(q) || m.desc.toLowerCase().contains(q))) continue;
            float h = cardHeight(m);
            float cy = listY;
            if (cy + h > contentY && cy < contentY + contentH) {
                drawCard(m, contentX + slide, cy, contentW, h, theme, mx, my);
            }
            listY += h + 8f;
        }
    }

    private float cardHeight(Module m) {
        float target = 42f;
        if (expanded.contains(m.id)) {
            float s = 8f;
            for (Setting st : m.settings) s += st.height() + 4f;
            target = 42f + s + 6f;
        }
        float cur = expandAnim.getOrDefault(m.id, 42f);
        float next = Util.damp(cur, target, 14f, Aquamarine2Client.frameDelta());
        expandAnim.put(m.id, next);
        return next;
    }

    private void drawCard(Module m, float x, float y, float w, float h, Theme theme, float mx, float my) {
        Font f = Fonts.MAIN;
        CardRect rect = new CardRect();
        rect.module = m;
        rect.x = x;
        rect.y = y;
        rect.w = w;
        rect.h = h;
        cardRects.add(rect);
        Render2D.roundedRect(x, y, w, h, 10f, Util.alpha(theme.panelAlt, 0.92f));
        Render2D.roundedOutline(x, y, w, h, 10f, 1f, m.enabled ? Util.alpha(theme.accent, 0.25f) : Util.alpha(0xFFFFFFFF, 0.06f));
        // icon chip
        Render2D.roundedRect(x + 10f, y + 9f, 24f, 24f, 8f, m.enabled ? Util.alpha(theme.accent, 0.2f) : Util.alpha(0xFFFFFFFF, 0.05f));
        Icons.draw(m.icon, x + 22f, y + 21f, 14f, m.enabled ? theme.accent : theme.textDim);
        f.draw(m.name, x + 44f, y + 10f, 11f, theme.text, true);
        f.draw(m.desc, x + 44f, y + 25f, 9f, theme.textDim);
        // toggle
        float sw = 30f, sh = 16f;
        float sx = x + w - sw - 34f, sy = y + 13f;
        int track = m.enabled ? theme.accent : Util.alpha(theme.panel, 1f);
        Render2D.roundedRect(sx, sy, sw, sh, sh / 2f, track);
        Render2D.circle(sx + sh / 2f + (m.enabled ? sw - sh : 0f), sy + sh / 2f, sh / 2f - 2.5f, 0xFFF4F8FA);
        Icons.chevronDown(x + w - 16f, y + 21f, 11f, expanded.contains(m.id) ? theme.accent : theme.textDim);
        // settings
        if (h > 44f) {
            float sy2 = y + 46f;
            Render2D.scissor(x + 2f, y + 42f, w - 4f, h - 44f);
            for (Setting st : m.settings) {
                float sh2 = SettingComponent.render(m, st, x + 14f, sy2, w - 28f, mx, my, theme);
                SettingRect sr = new SettingRect();
                sr.module = m;
                sr.setting = st;
                sr.x = x + 14f;
                sr.y = sy2;
                sr.w = w - 28f;
                settingRects.add(sr);
                sy2 += sh2 + 4f;
            }
            Render2D.clearScissor();
        }
    }

    // ---------- themes page ----------

    private void drawThemesPage(Theme theme, float mx, float my, float slide) {
        Font f = Fonts.MAIN;
        float editorW = 208f;
        float gridW = contentW - editorW - 12f;
        editorX = contentX + gridW + 12f;
        editorY = contentY;
        editorW = editorW;
        // grid
        List<Theme> all = ThemeManager.all();
        int cols = Math.max(2, (int) (gridW / 128f));
        float cardW = (gridW - (cols - 1) * 8f) / cols;
        float cardH = 62f;
        float totalH = ((all.size() + cols - 1) / cols) * (cardH + 8f);
        scrollTarget = Util.clamp(scrollTarget, 0f, Math.max(0f, totalH - contentH));
        scroll = Util.clamp(scroll, 0f, Math.max(0f, totalH - contentH));
        float gy = contentY - scroll;
        for (int i = 0; i < all.size(); i++) {
            Theme t = all.get(i);
            int col = i % cols, row = i / cols;
            float cx = contentX + slide + col * (cardW + 8f);
            float cy = gy + row * (cardH + 8f);
            if (cy + cardH < contentY || cy > contentY + contentH) continue;
            ThemeRect rect = new ThemeRect();
            rect.theme = t;
            rect.x = cx;
            rect.y = cy;
            rect.w = cardW;
            rect.h = cardH;
            themeRects.add(rect);
            boolean active = ThemeManager.current().name.equals(t.name);
            boolean hover = Util.inRect(mx, my, cx, cy, cardW, cardH);
            Render2D.roundedRect(cx, cy, cardW, cardH, 10f, Util.alpha(t.panel, 0.95f));
            Render2D.roundedOutline(cx, cy, cardW, cardH, 10f, 1f, active ? t.accent : Util.alpha(0xFFFFFFFF, hover ? 0.18f : 0.07f));
            Render2D.roundedRect(cx + 8f, cy + 8f, cardW - 16f, 22f, 6f, Util.alpha(t.panelAlt, 1f));
            Render2D.roundedRect(cx + 12f, cy + 12f, 14f, 14f, 7f, t.accent);
            Render2D.roundedRect(cx + 30f, cy + 15f, cardW - 46f, 8f, 4f, Util.alpha(t.text, 0.25f));
            f.draw(t.name, cx + 8f, cy + 36f, 10f, active ? t.accent : theme.text, true);
            if (t.custom) f.draw("custom", cx + 8f + f.measure(t.name, 10f, true) + 6f, cy + 37f, 8f, theme.textDim);
            if (active) Icons.check(cx + cardW - 14f, cy + 41f, 11f, t.accent);
        }
        // editor
        drawThemeEditor(theme, mx, my);
    }

    private void drawThemeEditor(Theme theme, float mx, float my) {
        Font f = Fonts.MAIN;
        float x = editorX, y = editorY, w = editorW;
        Render2D.roundedRect(x, y, w, contentH, 10f, Util.alpha(theme.panelAlt, 0.92f));
        Render2D.roundedOutline(x, y, w, contentH, 10f, 1f, Util.alpha(0xFFFFFFFF, 0.06f));
        float cy = y + 10f;
        f.draw("Custom Theme", x + 12f, cy, 11f, theme.text, true);
        cy += 20f;
        themeNameRect[0] = x + 12f;
        themeNameRect[1] = cy;
        themeNameRect[2] = w - 24f;
        themeNameRect[3] = 24f;
        themeName.render(x + 12f, cy, w - 24f, 24f, theme, f);
        cy += 30f;
        Module dummy = new Module("editor", "Editor", "", Category.CLIENT, "palette", true);
        cy += SettingComponent.render(dummy, editAccent, x + 12f, cy, w - 24f, mx, my, theme) + 4f;
        cy += SettingComponent.render(dummy, editPanel, x + 12f, cy, w - 24f, mx, my, theme) + 4f;
        cy += SettingComponent.render(dummy, editGlow, x + 12f, cy, w - 24f, mx, my, theme) + 2f;
        cy += SettingComponent.render(dummy, editWave, x + 12f, cy, w - 24f, mx, my, theme) + 2f;
        cy += SettingComponent.render(dummy, editRadius, x + 12f, cy, w - 24f, mx, my, theme) + 2f;
        cy += SettingComponent.render(dummy, editBlur, x + 12f, cy, w - 24f, mx, my, theme) + 2f;
        cy += SettingComponent.render(dummy, editShadow, x + 12f, cy, w - 24f, mx, my, theme) + 6f;
        // buttons: Save / New / Delete
        float bw = (w - 24f - 8f) / 2f;
        saveBtnX = x + 12f;
        saveBtnY = cy;
        saveBtnW = bw;
        saveBtnH = 24f;
        editorBtns.add(new float[]{saveBtnX, saveBtnY, saveBtnW, saveBtnH, 0});
        boolean saveHover = Util.inRect(mx, my, saveBtnX, saveBtnY, saveBtnW, saveBtnH);
        Render2D.roundedRect(saveBtnX, saveBtnY, saveBtnW, saveBtnH, 6f, saveHover ? Util.alpha(theme.accent, 0.35f) : theme.accent);
        f.drawCentered("Save", saveBtnX + saveBtnW / 2f, saveBtnY + saveBtnH / 2f - f.height(10f) / 2f, 10f, 0xFF0A0F12, true);
        float newX = x + 12f + bw + 8f;
        editorBtns.add(new float[]{newX, saveBtnY, bw, saveBtnH, 1});
        boolean newHover = Util.inRect(mx, my, newX, saveBtnY, bw, saveBtnH);
        Render2D.roundedRect(newX, saveBtnY, bw, saveBtnH, 6f, newHover ? Util.alpha(theme.accent, 0.25f) : Util.alpha(theme.panel, 1f));
        f.drawCentered("New", newX + bw / 2f, saveBtnY + saveBtnH / 2f - f.height(10f) / 2f, 10f, theme.accent, true);
        if (!editingName.isEmpty()) {
            float dy = saveBtnY + saveBtnH + 8f;
            editorBtns.add(new float[]{x + 12f, dy, w - 24f, 24f, 2});
            boolean delHover = Util.inRect(mx, my, x + 12f, dy, w - 24f, 24f);
            Render2D.roundedRect(x + 12f, dy, w - 24f, 24f, 6f, delHover ? Util.alpha(0xFFFF5C5C, 0.3f) : Util.alpha(theme.panel, 1f));
            f.drawCentered("Delete Theme", x + w / 2f, dy + 12f - f.height(10f) / 2f, 10f, 0xFFFF8A8A, true);
        }
    }

    private void syncEditorFromCurrent() {
        Theme t = ThemeManager.current();
        editAccent.value = t.accent;
        editPanel.value = t.panel;
        editGlow.value = t.glow;
        editWave.value = t.waveSpeed;
        editRadius.value = t.radius;
        editBlur.value = t.blur;
        editShadow.value = t.shadow;
        editingName = t.custom ? t.name : "";
        themeName.setText(t.custom ? t.name : "");
    }

    private void loadEditor(Theme t) {
        editAccent.value = t.accent;
        editPanel.value = t.panel;
        editGlow.value = t.glow;
        editWave.value = t.waveSpeed;
        editRadius.value = t.radius;
        editBlur.value = t.blur;
        editShadow.value = t.shadow;
        editingName = t.custom ? t.name : "";
        themeName.setText(t.custom ? t.name : "");
    }

    private void saveEditor() {
        String name = themeName.text.trim();
        if (name.isEmpty()) name = editingName.isEmpty() ? "Custom" : editingName;
        Theme t = new Theme();
        t.name = name;
        t.accent = editAccent.value;
        t.panel = editPanel.value;
        t.panelAlt = Util.withAlpha(Util.lerpColor(t.panel, 0xFFFFFFFF, 0.06f), 255);
        t.glow = (float) editGlow.value;
        t.waveSpeed = (float) editWave.value;
        t.radius = (float) editRadius.value;
        t.blur = (float) editBlur.value;
        t.shadow = (float) editShadow.value;
        t.custom = true;
        ThemeManager.saveCustom(t);
        editingName = name;
        NotificationManager.add("Themes", "Saved theme \"" + name + "\"", NotificationManager.Type.SUCCESS);
    }

    // ---------- settings page ----------

    private void drawSettingsPage(Theme theme, float mx, float my, float slide) {
        Font f = Fonts.MAIN;
        float y = contentY - scroll;
        y = section(y, "Interface", theme, f, slide);
        Module cg = ModuleManager.get("clickgui");
        if (cg != null) {
            for (Setting st : cg.settings) {
                float h = SettingComponent.render(cg, st, contentX + slide, y, contentW, mx, my, theme);
                SettingRect sr = new SettingRect();
                sr.module = cg;
                sr.setting = st;
                sr.x = contentX + slide;
                sr.y = y;
                sr.w = contentW;
                settingRects.add(sr);
                y += h + 4f;
            }
        }
        y += 8f;
        y = section(y, "Effects", theme, f, slide);
        for (String id : new String[]{"waves", "glow", "blur", "shadow"}) {
            Module m = ModuleManager.get(id);
            if (m == null) continue;
            float h = 22f;
            f.draw(m.name, contentX + slide, y + h / 2f - f.height(10f) / 2f, 10f, theme.text);
            float sw = 30f, sh = 16f;
            float sx = contentX + slide + contentW - sw, sy = y + (h - sh) / 2f;
            int track = m.enabled ? theme.accent : Util.alpha(theme.panelAlt, 1f);
            Render2D.roundedRect(sx, sy, sw, sh, sh / 2f, track);
            Render2D.circle(sx + sh / 2f + (m.enabled ? sw - sh : 0f), sy + sh / 2f, sh / 2f - 2.5f, 0xFFF4F8FA);
            SettingRect sr = new SettingRect();
            sr.module = m;
            sr.setting = null;
            sr.x = sx;
            sr.y = sy;
            sr.w = sw;
            settingRects.add(sr);
            y += h + 4f;
            if (m.enabled) {
                for (Setting st : m.settings) {
                    float sh2 = SettingComponent.render(m, st, contentX + slide + 12f, y, contentW - 12f, mx, my, theme);
                    SettingRect sr2 = new SettingRect();
                    sr2.module = m;
                    sr2.setting = st;
                    sr2.x = contentX + slide + 12f;
                    sr2.y = y;
                    sr2.w = contentW - 12f;
                    settingRects.add(sr2);
                    y += sh2 + 4f;
                }
            }
        }
        y += 8f;
        y = section(y, "HUD", theme, f, slide);
        hudToggleX = contentX + slide;
        hudToggleY = y;
        hudToggleW = contentW;
        hudToggleH = 22f;
        f.draw("Show HUD", hudToggleX, y + 11f - f.height(10f) / 2f, 10f, theme.text);
        float sw = 30f, sh = 16f;
        float sx = hudToggleX + hudToggleW - sw, sy = y + 3f;
        int track = Config.hudEnabled ? theme.accent : Util.alpha(theme.panelAlt, 1f);
        Render2D.roundedRect(sx, sy, sw, sh, sh / 2f, track);
        Render2D.circle(sx + sh / 2f + (Config.hudEnabled ? sw - sh : 0f), sy + sh / 2f, sh / 2f - 2.5f, 0xFFF4F8FA);
        y += 30f;
        y = section(y, "Config", theme, f, slide);
        float bw = (contentW - 8f) / 2f;
        saveBtnX = contentX + slide;
        saveBtnY = y;
        saveBtnW = bw;
        saveBtnH = 24f;
        boolean saveHover = Util.inRect(mx, my, saveBtnX, saveBtnY, saveBtnW, saveBtnH);
        Render2D.roundedRect(saveBtnX, saveBtnY, saveBtnW, saveBtnH, 6f, saveHover ? Util.alpha(theme.accent, 0.3f) : Util.alpha(theme.panelAlt, 1f));
        f.drawCentered("Save Config", saveBtnX + saveBtnW / 2f, saveBtnY + 12f - f.height(10f) / 2f, 10f, theme.accent, true);
        resetBtnX = saveBtnX + bw + 8f;
        resetBtnY = y;
        resetBtnW = bw;
        resetBtnH = 24f;
        boolean resetHover = Util.inRect(mx, my, resetBtnX, resetBtnY, resetBtnW, resetBtnH);
        Render2D.roundedRect(resetBtnX, resetBtnY, resetBtnW, resetBtnH, 6f, resetHover ? Util.alpha(0xFFFF5C5C, 0.3f) : Util.alpha(theme.panelAlt, 1f));
        f.drawCentered("Reset Config", resetBtnX + resetBtnW / 2f, resetBtnY + 12f - f.height(10f) / 2f, 10f, 0xFFFF8A8A, true);
        y += 34f;
        y = section(y, "About", theme, f, slide);
        f.draw("Aquamarine 1.0 — Fabric client for Minecraft 1.21.11", contentX + slide, y, 10f, theme.textDim);
        y += 16f;
        f.draw("Custom GL renderer · Kawase blur · STB fonts (Inter + Montserrat)", contentX + slide, y, 9f, theme.textDim);
        float totalH = y - contentY + scroll + 20f;
        scrollTarget = Util.clamp(scrollTarget, 0f, Math.max(0f, totalH - contentH));
        scroll = Util.clamp(scroll, 0f, Math.max(0f, totalH - contentH));
    }

    private float section(float y, String title, Theme theme, Font f, float slide) {
        f.draw(title.toUpperCase(), contentX + slide, y, 9f, theme.accent, true);
        Render2D.rect(contentX + slide, y + 14f, contentW, 1f, Util.alpha(0xFFFFFFFF, 0.06f));
        return y + 20f;
    }

    // ---------- input ----------

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (closing) return true;
        float mx = toLocalX((float) click.x());
        float my = toLocalY((float) click.y());
        int button = click.button();
        Theme theme = ThemeManager.current();
        // header buttons
        if (Util.inRect(mx, my, closeBtnX, closeBtnY, 22f, 22f)) {
            requestClose();
            return true;
        }
        if (Util.inRect(mx, my, centerBtnX, centerBtnY, 22f, 22f)) {
            centerWindow();
            return true;
        }
        // dock
        Page[] pages = {Page.MODULES, Page.THEMES, Page.SETTINGS};
        for (int i = 0; i < 3; i++) {
            if (Util.inRect(mx, my, dockBtns[i][0], dockBtns[i][1], dockBtns[i][2], dockBtns[i][3])) {
                if (page != pages[i]) {
                    pageDir = pages[i].ordinal() > page.ordinal() ? 1 : -1;
                    page = pages[i];
                    pageT = 0f;
                    scrollTarget = 0;
                    scroll = 0;
                }
                return true;
            }
        }
        // resize grip
        float gx = ex + ew - 16f, gy = ey + eh - 16f;
        if (Util.inRect(mx, my, gx - 4f, gy - 4f, 20f, 20f)) {
            if (doubled) {
                centerWindow();
            } else {
                resizing = true;
                resizeStartW = winW;
                resizeStartH = winH;
                resizeStartMx = mx;
                resizeStartMy = my;
            }
            return true;
        }
        // window drag (header)
        if (Util.inRect(mx, my, ex, ey, ew, 38f)) {
            draggingWindow = true;
            dragOffX = mx - winX;
            dragOffY = my - winY;
            return true;
        }
        // page content
        if (page == Page.MODULES) {
            Category[] cats = Category.values();
            for (int i = 0; i < cats.length; i++) {
                if (Util.inRect(mx, my, pillRects[i][0], pillRects[i][1], pillRects[i][2], pillRects[i][3])) {
                    category = cats[i];
                    scrollTarget = 0;
                    return true;
                }
            }
            if (search.mouseClicked(searchRect[0], searchRect[1], searchRect[2], searchRect[3], mx, my)) return true;
            themeName.focused = false;
            for (CardRect r : cardRects) {
                if (Util.inRect(mx, my, r.x, r.y, r.w, r.h)) {
                    // toggle switch?
                    float sw = 30f, sh = 16f;
                    float sx = r.x + r.w - sw - 34f, sy = r.y + 13f;
                    if (Util.inRect(mx, my, sx, sy, sw, sh)) {
                        r.module.toggle();
                        return true;
                    }
                    if (button == 1) {
                        toggleExpand(r.module);
                        return true;
                    }
                    if (Util.inRect(mx, my, r.x, r.y, r.w, 42f)) {
                        toggleExpand(r.module);
                        return true;
                    }
                    // settings inside card
                    for (SettingRect sr : settingRects) {
                        if (sr.module == r.module && Util.inRect(mx, my, sr.x, sr.y, sr.w, sr.setting.height())) {
                            if (SettingComponent.mouseClicked(sr.module, sr.setting, sr.x, sr.y, sr.w, mx, my, button, theme)) return true;
                        }
                    }
                    return true;
                }
            }
        } else if (page == Page.THEMES) {
            for (ThemeRect r : themeRects) {
                if (Util.inRect(mx, my, r.x, r.y, r.w, r.h)) {
                    if (button == 1 && r.theme.custom) {
                        loadEditor(r.theme);
                    } else {
                        ThemeManager.apply(r.theme.name);
                        loadEditor(r.theme);
                    }
                    return true;
                }
            }
            if (themeName.mouseClicked(themeNameRect[0], themeNameRect[1], themeNameRect[2], themeNameRect[3], mx, my)) return true;
            search.focused = false;
            for (float[] b : editorBtns) {
                if (Util.inRect(mx, my, b[0], b[1], b[2], b[3])) {
                    if (b[4] == 0) saveEditor();
                    else if (b[4] == 1) {
                        editingName = "";
                        themeName.setText("");
                        syncEditorFromCurrent();
                    } else if (b[4] == 2) {
                        ThemeManager.deleteCustom(editingName);
                        editingName = "";
                        themeName.setText("");
                        NotificationManager.add("Themes", "Theme deleted", NotificationManager.Type.INFO);
                    }
                    return true;
                }
            }
            Module dummy = new Module("editor", "Editor", "", Category.CLIENT, "palette", true);
            Setting[] editorSettings = {editAccent, editPanel, editGlow, editWave, editRadius, editBlur, editShadow};
            // hit-test editor settings by re-deriving layout
            float ey2 = editorY + 10f + 20f + 30f;
            for (Setting st : editorSettings) {
                if (Util.inRect(mx, my, editorX + 12f, ey2, editorW - 24f, st.height())) {
                    if (SettingComponent.mouseClicked(dummy, st, editorX + 12f, ey2, editorW - 24f, mx, my, button, theme)) return true;
                }
                ey2 += st.height() + (st instanceof ColorSetting ? 4f : 2f);
            }
        } else if (page == Page.SETTINGS) {
            for (SettingRect sr : settingRects) {
                if (sr.setting == null) {
                    // effect module toggle
                    if (Util.inRect(mx, my, sr.x, sr.y, sr.w, 16f)) {
                        sr.module.toggle();
                        return true;
                    }
                    continue;
                }
                if (Util.inRect(mx, my, sr.x, sr.y, sr.w, sr.setting.height())) {
                    if (SettingComponent.mouseClicked(sr.module, sr.setting, sr.x, sr.y, sr.w, mx, my, button, theme)) return true;
                }
            }
            if (Util.inRect(mx, my, hudToggleX, hudToggleY, hudToggleW, hudToggleH)) {
                Config.hudEnabled = !Config.hudEnabled;
                Config.markDirty();
                return true;
            }
            if (Util.inRect(mx, my, saveBtnX, saveBtnY, saveBtnW, saveBtnH)) {
                ModuleManager.saveAll();
                Config.saveNow();
                NotificationManager.add("Config", "Saved", NotificationManager.Type.SUCCESS);
                return true;
            }
            if (Util.inRect(mx, my, resetBtnX, resetBtnY, resetBtnW, resetBtnH)) {
                Config.reset();
                NotificationManager.add("Config", "Reset to defaults", NotificationManager.Type.WARNING);
                return true;
            }
        }
        return false;
    }

    private void toggleExpand(Module m) {
        if (expanded.contains(m.id)) expanded.remove(m.id);
        else expanded.add(m.id);
    }

    @Override
    public boolean mouseReleased(Click click) {
        draggingWindow = false;
        resizing = false;
        SettingComponent.mouseReleased();
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        float mx = toLocalX((float) click.x());
        float my = toLocalY((float) click.y());
        if (draggingWindow) {
            winX = mx - dragOffX;
            winY = my - dragOffY;
            clampWindow();
            return true;
        }
        if (resizing) {
            winW = resizeStartW + (mx - resizeStartMx);
            winH = resizeStartH + (my - resizeStartMy);
            clampWindow();
            return true;
        }
        Module dummy = new Module("editor", "Editor", "", Category.CLIENT, "palette", true);
        for (SettingRect sr : settingRects) {
            if (sr.setting != null && SettingComponent.mouseDragged(sr.module, sr.setting, sr.x, sr.y, sr.w, mx, my)) return true;
        }
        if (page == Page.THEMES) {
            Setting[] editorSettings = {editAccent, editPanel, editGlow, editWave, editRadius, editBlur, editShadow};
            float ey2 = editorY + 10f + 20f + 30f;
            for (Setting st : editorSettings) {
                if (SettingComponent.mouseDragged(dummy, st, editorX + 12f, ey2, editorW - 24f, mx, my)) return true;
                ey2 += st.height() + (st instanceof ColorSetting ? 4f : 2f);
            }
        }
        return false;
    }

    @Override
    public boolean mouseScrolled(double x, double y, double horizontalAmount, double verticalAmount) {
        scrollTarget += (float) (-verticalAmount * 28f);
        scrollTarget = Math.max(0f, scrollTarget);
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (SettingComponent.keyPressed(key)) return true;
        if (search.focused || themeName.focused) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                search.focused = false;
                themeName.focused = false;
                return true;
            }
            if (search.keyPressed(key) || themeName.keyPressed(key)) return true;
        }
        Module cg = ModuleManager.get("clickgui");
        if (cg != null) {
            KeybindSetting kb = cg.get("Keybind");
            if (kb != null && key == kb.code) {
                requestClose();
                return true;
            }
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            requestClose();
            return true;
        }
        return false;
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (search.charTyped(input.codepoint())) return true;
        if (themeName.charTyped(input.codepoint())) return true;
        return false;
    }
}
