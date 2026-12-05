package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.module.ClickGuiModule;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.render.VectorIcons;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Aquamarine Custom Shader ClickGUI (Minecraft 1.21.11):
 * - Live Gaussian world blur with ZERO solid GUI background fill.
 * - Bottom-center Circular Icon Dock with glowing buttons (no sidebars or top tabs).
 * - Unified floating workspace with slightly darker toned header, shader neon wave filaments + outline (no fill),
 *   and fixed soft SDF shadow.
 * - Bottom-right corner triangle dot-grip handle for smooth resizing and auto-center alignment.
 * - Separate Themes page with 52+ themes and full live shader/shadow customization.
 */
public final class ClickGuiScreen extends Screen {

    private static final float MIN_W = 470f;
    private static final float MAX_W = 940f;
    private static final float MIN_H = 290f;
    private static final float MAX_H = 640f;

    private Category activeCategory = Category.HUD;
    private final Map<Category, List<ModuleCard>> cardsByCategory = new EnumMap<>(Category.class);
    private final List<ModuleCard> allCards = new ArrayList<>();
    private final CircularDock dock = new CircularDock();
    private final ThemesPage themesPage = new ThemesPage();

    private final Anim openAnim = new Anim(0f);
    private final Anim scrollAnim = new Anim(0f);
    private float scrollTarget = 0f;
    private float maxScroll = 0f;

    // Window placement, dragging & corner-triangle resizing
    private float winX = 0f, winY = 0f, winW = 650f, winH = 400f;
    private boolean posInitialized = false;
    private boolean draggingHeader = false;
    private float dragOffX = 0f, dragOffY = 0f;
    private boolean snappedCenterX = false, snappedCenterY = false;

    private boolean resizingCorner = false;
    private float resizeStartMx, resizeStartMy, resizeStartW, resizeStartH;
    private long lastCornerClickMs = 0L;

    // Search bar state
    private boolean searchFocused = false;
    private String searchQuery = "";
    private float searchBoxX, searchBoxY, searchBoxW, searchBoxH;
    private float centerBtnX, centerBtnY, centerBtnR;

    private double lastMouseX = 0, lastMouseY = 0;
    private boolean closing = false;

    public ClickGuiScreen() {
        super(Text.literal("Aquamarine"));
        for (Category c : Category.values()) {
            if (c == Category.THEME) continue;
            List<ModuleCard> list = new ArrayList<>();
            for (Module m : Aquamarine.get().modules().byCategory(c)) {
                ModuleCard card = new ModuleCard(m);
                list.add(card);
                allCards.add(card);
            }
            cardsByCategory.put(c, list);
        }
        List<Category> cats = Aquamarine.get().modules().activeCategories();
        if (!cats.isEmpty() && !cats.contains(activeCategory)) {
            activeCategory = cats.get(0);
        }
    }

    public void onOpen() {
        closing = false;
        openAnim.snap(0.02f);
        openAnim.setTarget(1f);
        ClickGuiModule mod = Aquamarine.get().modules().get(ClickGuiModule.class);
        if (mod != null) mod.enabled = true;
    }

    @Override
    public boolean shouldPause() {
        ClickGuiModule mod = Aquamarine.get().modules().get(ClickGuiModule.class);
        return mod != null && mod.pauseGame.get();
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        // Intentionally empty: NO vanilla darkening gradient or double-blur!
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;
    }

    /**
     * Invoked from Aquamarine's pure OpenGL post-blit pass so all custom shaders render crisply
     * over the blurred 3D world with zero vanilla GUI interference.
     */
    public void renderCustomGl() {
        MinecraftClient mc = MinecraftClient.getInstance();
        float sw = mc.getWindow().getScaledWidth();
        float sh = mc.getWindow().getScaledHeight();

        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        openAnim.setTarget(closing ? 0f : 1f);
        float open = openAnim.update(ts.animSpeed * 1.45f);
        if (closing && open < 0.03f) {
            closing = false;
            ClickGuiModule mod = Aquamarine.get().modules().get(ClickGuiModule.class);
            if (mod != null) mod.enabled = false;
            mc.setScreen(null);
            return;
        }

        float alpha = Maths.easeOutCubic(open);

        // 1) Pure Gaussian world blur backdrop with NO solid GUI background fill
        if (ts.blur) {
            Renderer.blurRoundRect(0f, 0f, sw, sh, 0f, ts.blurOpacity * alpha);
        }

        // 2) Render HUD underneath (with subtle interactive hover borders so HUD cards can be dragged live!)
        Aquamarine.get().hud().render(true, lastMouseX, lastMouseY);

        // 3) Window geometry & auto-center alignment
        float dockReserve = dock.reservedBottomSpace();
        float maxAvailW = Math.max(360f, sw - 28f);
        float maxAvailH = Math.max(220f, sh - dockReserve - 20f);
        winW = Maths.clamp(ts.guiWidth, Math.min(MIN_W, maxAvailW), Math.min(MAX_W, maxAvailW));
        winH = Maths.clamp(ts.guiHeight, Math.min(MIN_H, maxAvailH), Math.min(MAX_H, maxAvailH));

        float centeredX = (sw - winW) * 0.5f;
        float centeredY = Math.max(10f, (sh - dockReserve - winH) * 0.5f);

        if (!posInitialized || ts.autoCenterGui) {
            winX = centeredX;
            winY = centeredY;
            posInitialized = true;
        } else {
            winX = Maths.clamp(winX, 6f, Math.max(6f, sw - winW - 6f));
            winY = Maths.clamp(winY, 6f, Math.max(6f, sh - dockReserve - winH));
        }

        // Subtle center alignment guide hairlines when dragging/resizing near center
        if ((draggingHeader || resizingCorner) && (snappedCenterX || snappedCenterY || ts.autoCenterGui)) {
            int guideCol = Color.mulAlpha(tm.accent(), 0.35f * alpha);
            if (snappedCenterX || ts.autoCenterGui) {
                Renderer.line(sw * 0.5f, 0f, sw * 0.5f, sh - dockReserve, 1f, guideCol);
            }
            if (snappedCenterY || ts.autoCenterGui) {
                float cy = centeredY + winH * 0.5f;
                Renderer.line(0f, cy, sw, cy, 1f, guideCol);
            }
        }

        float scaleAnim = 0.94f + 0.06f * alpha;
        Renderer.pushTransform(winX + winW * 0.5f, winY + winH * 0.5f, scaleAnim);

        float headerH = 36f * fs;
        float rad = ts.cornerRadius + 2f;

        // Main window chrome: soft SDF shadow, frosted glass, darker toned header, shader neon waves (zero fill)
        Renderer.panelChrome(winX, winY, winW, winH, rad, headerH, alpha, ts.blur, 1.0f);

        // Header: Aquamarine clover emblem + brand + active section pill
        float logoSz = 16f * fs;
        float lx = winX + 12f * fs;
        float ly = winY + (headerH - logoSz) * 0.5f;
        if (ts.glow) {
            Renderer.glow(lx, ly, logoSz, logoSz, logoSz * 0.5f, 8f, Color.mulAlpha(tm.accent(), 0.42f * alpha));
        }
        Renderer.logo(lx, ly, logoSz, Color.mulAlpha(tm.accent(), alpha));

        float titleX = lx + logoSz + 8f * fs;
        p.draw("Aquamarine", titleX, winY + (headerH - p.height(1.02f * fs)) * 0.5f,
               1.02f * fs, Color.mulAlpha(t.text, alpha));

        String secLabel = !searchQuery.isEmpty() ? "Search" : activeCategory.label;
        float secX = titleX + p.width("Aquamarine", 1.02f * fs) + 9f * fs;
        float secW = s.width(secLabel, 0.84f * fs) + 12f * fs;
        float secH = 16.5f * fs;
        float secY = winY + (headerH - secH) * 0.5f;
        Renderer.roundRectBorder(secX, secY, secW, secH, secH * 0.5f,
                                 Color.mulAlpha(Color.withAlpha(tm.accent(), 42), alpha),
                                 1f, Color.mulAlpha(Color.withAlpha(tm.accent(), 120), alpha));
        s.drawCentered(secLabel, secX + secW * 0.5f, secY + (secH - s.height(0.84f * fs)) * 0.5f,
                       0.84f * fs, Color.mulAlpha(tm.accent(), alpha));

        // Right side of header: Auto-Center toggle button + Search box
        centerBtnR = 9.5f * fs;
        centerBtnX = winX + winW - 12f * fs - centerBtnR;
        centerBtnY = winY + headerH * 0.5f;
        boolean centerHov = Math.hypot(lastMouseX - centerBtnX, lastMouseY - centerBtnY) <= centerBtnR + 1.5f;
        int cBtnBg = ts.autoCenterGui ? Color.withAlpha(tm.accent(), 65) : t.surface;
        int cBtnBrd = (ts.autoCenterGui || centerHov) ? tm.accent() : t.border;
        Renderer.circleBorder(centerBtnX, centerBtnY, centerBtnR,
                              Color.mulAlpha(cBtnBg, alpha), 1f, Color.mulAlpha(cBtnBrd, alpha));
        VectorIcons.drawCenterTarget(centerBtnX, centerBtnY, 4.8f * fs,
                                     Color.mulAlpha(ts.autoCenterGui ? tm.accent() : t.text2, alpha));

        searchBoxW = 148f * fs;
        searchBoxH = 20f * fs;
        searchBoxX = centerBtnX - centerBtnR - 8f * fs - searchBoxW;
        searchBoxY = winY + (headerH - searchBoxH) * 0.5f;
        int sbBrd = searchFocused ? tm.accent() : t.border;
        Renderer.roundRectBorder(searchBoxX, searchBoxY, searchBoxW, searchBoxH, searchBoxH * 0.5f,
                                 Color.mulAlpha(t.surface, alpha * 0.9f), 1f, Color.mulAlpha(sbBrd, alpha));
        VectorIcons.drawSearch(searchBoxX + 9.5f * fs, searchBoxY + searchBoxH * 0.5f, 4.2f * fs,
                               Color.mulAlpha(searchFocused ? tm.accent() : t.text2, alpha));

        String dispSearch = searchQuery.isEmpty() && !searchFocused
                ? "Search..."
                : (searchQuery + (searchFocused && (System.currentTimeMillis() / 500L) % 2L == 0L ? "|" : ""));
        int searchTxtCol = (searchQuery.isEmpty() && !searchFocused) ? t.text2 : t.text;
        p.draw(p.trimToWidth(dispSearch, searchBoxW - 24f * fs, 0.84f * fs),
               searchBoxX + 18f * fs, searchBoxY + (searchBoxH - p.height(0.84f * fs)) * 0.5f,
               0.84f * fs, Color.mulAlpha(searchTxtCol, alpha));

        // Window Content Area
        float pad = 12f * fs;
        float contentX = winX + pad;
        float contentY = winY + headerH + 10f * fs;
        float contentW = winW - pad * 2f;
        float contentH = winH - headerH - 18f * fs;

        if (activeCategory == Category.THEME && searchQuery.isEmpty()) {
            themesPage.render(contentX, contentY, contentW, contentH, searchQuery, lastMouseX, lastMouseY, alpha);
        } else if (activeCategory == Category.THEME) {
            themesPage.render(contentX, contentY, contentW, contentH, searchQuery, lastMouseX, lastMouseY, alpha);
        } else {
            renderModuleColumns(contentX, contentY, contentW, contentH, fs, tm, alpha);
        }

        // Bottom-Right Corner Triangle Grip (resize + auto-align center)
        boolean cornerHov = isOverCornerGrip(lastMouseX, lastMouseY) || resizingCorner;
        int gripCol = Color.mulAlpha(cornerHov ? tm.accent() : t.text2, alpha * (cornerHov ? 1f : 0.78f));
        int gripGlow = (ts.glow && cornerHov) ? Color.mulAlpha(tm.accent(), 0.45f * alpha) : 0;
        VectorIcons.drawCornerGripTriangle(winX + winW - 6.5f, winY + winH - 6.5f, 4.2f, gripCol, gripGlow);

        Renderer.popTransform();

        // 4) Bottom-center Circular Glowing Icon Dock
        dock.render(sw, sh, activeCategory, lastMouseX, lastMouseY, alpha);
    }

    private void renderModuleColumns(float cx, float cy, float cw, float ch,
                                     float fs, ThemeManager tm, float alpha) {
        String q = searchQuery.trim().toLowerCase(Locale.ROOT);
        List<ModuleCard> source = !q.isEmpty() ? allCards : cardsByCategory.getOrDefault(activeCategory, List.of());

        List<ModuleCard> filtered = new ArrayList<>();
        for (ModuleCard mc : source) {
            if (q.isEmpty() || mc.module.name.toLowerCase(Locale.ROOT).contains(q)
                    || mc.module.description.toLowerCase(Locale.ROOT).contains(q)) {
                filtered.add(mc);
            }
        }

        int cols = cw >= 560f ? 3 : 2;
        float gap = 9f * fs;
        float colW = (cw - gap * (cols - 1)) / cols;
        float[] colHeights = new float[cols];

        scrollAnim.setTarget(Maths.clamp(scrollTarget, 0f, maxScroll));
        float scrollY = scrollAnim.update(tm.settings().animSpeed * 1.5f);

        Renderer.pushScissor(cx - 2f, cy - 2f, cw + 4f, ch + 4f);

        for (ModuleCard card : filtered) {
            int shortest = 0;
            for (int c = 1; c < cols; c++) {
                if (colHeights[c] < colHeights[shortest]) shortest = c;
            }
            float cardX = cx + shortest * (colW + gap);
            float cardY = cy + colHeights[shortest] - scrollY;
            float cardH = card.currentHeight();

            if (cardY + cardH >= cy - 8f && cardY <= cy + ch + 8f) {
                card.render(cardX, cardY, colW, lastMouseX, lastMouseY, alpha);
            } else {
                // Keep layout coordinates up to date even when scrolled off-screen
                card.currentHeight();
            }
            colHeights[shortest] += cardH + gap;
        }

        Renderer.popScissor();

        float tallest = 0f;
        for (float h : colHeights) if (h > tallest) tallest = h;
        maxScroll = Math.max(0f, tallest - ch + 4f);
        scrollTarget = Maths.clamp(scrollTarget, 0f, maxScroll);

        if (maxScroll > 2f) {
            float barH = Math.max(20f, ch * (ch / (ch + maxScroll)));
            float barY = cy + (ch - barH) * (scrollY / maxScroll);
            Renderer.roundRect(cx + cw + 3f, barY, 2.2f, barH, 1.1f, Color.mulAlpha(tm.accent(), 0.45f * alpha));
        }
    }

    private boolean isOverCornerGrip(double mx, double my) {
        return mx >= winX + winW - 22f && mx <= winX + winW + 2f
            && my >= winY + winH - 22f && my <= winY + winH + 2f;
    }

    private void snapCenterAndSave() {
        ThemeSettings ts = Aquamarine.get().themes().settings();
        ts.autoCenterGui = true;
        MinecraftClient mc = MinecraftClient.getInstance();
        winX = (mc.getWindow().getScaledWidth() - winW) * 0.5f;
        winY = Math.max(10f, (mc.getWindow().getScaledHeight() - dock.reservedBottomSpace() - winH) * 0.5f);
        Aquamarine.get().config().markDirty();
    }

    // ---- Minecraft 1.21.11 Input Overrides ----

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x();
        double my = click.y();
        int button = click.button();
        this.lastMouseX = mx;
        this.lastMouseY = my;

        ThemeSettings ts = Aquamarine.get().themes().settings();
        float fs = ts.fontScale;
        float headerH = 36f * fs;

        // 1) Circular bottom-center dock
        if (dock.mouseClicked(mx, my, button, cat -> {
            activeCategory = cat;
            scrollTarget = 0f;
            searchQuery = "";
            searchFocused = false;
        })) {
            return true;
        }

        // 2) Bottom-right corner triangle handle:
        //    - Left drag: smooth resize (symmetric around center when autoCenterGui is enabled)
        //    - Right click or double left click: auto-align to screen center & toggle autoCenterGui
        if (isOverCornerGrip(mx, my)) {
            long now = System.currentTimeMillis();
            if (button == 1 || doubled || (now - lastCornerClickMs < 280L)) {
                snapCenterAndSave();
                lastCornerClickMs = 0L;
                return true;
            }
            lastCornerClickMs = now;
            if (button == 0) {
                resizingCorner = true;
                resizeStartMx = (float) mx;
                resizeStartMy = (float) my;
                resizeStartW = winW;
                resizeStartH = winH;
                return true;
            }
        }

        // 3) Inside Main Window
        if (Maths.inBounds(mx, my, winX, winY, winW, winH)) {
            // Auto-center button in header
            if (Math.hypot(mx - centerBtnX, my - centerBtnY) <= centerBtnR + 2f) {
                if (button == 0) {
                    ts.autoCenterGui = !ts.autoCenterGui;
                    if (ts.autoCenterGui) snapCenterAndSave();
                    Aquamarine.get().config().markDirty();
                } else if (button == 1) {
                    ts.guiWidth = 650f;
                    ts.guiHeight = 400f;
                    snapCenterAndSave();
                }
                return true;
            }

            // Search box
            if (Maths.inBounds(mx, my, searchBoxX, searchBoxY, searchBoxW, searchBoxH)) {
                if (button == 1) {
                    searchQuery = "";
                }
                searchFocused = true;
                return true;
            } else {
                searchFocused = false;
            }

            // Header bar drag (detaches autoCenterGui smoothly & magnetically snaps back near center!)
            if (button == 0 && Maths.inBounds(mx, my, winX, winY, winW, headerH)) {
                draggingHeader = true;
                ts.autoCenterGui = false;
                dragOffX = (float) mx - winX;
                dragOffY = (float) my - winY;
                return true;
            }

            // Page body
            if (activeCategory == Category.THEME) {
                if (themesPage.mouseClicked(mx, my, button)) return true;
            } else {
                float contentY = winY + headerH + 8f * fs;
                float contentH = winH - headerH - 16f * fs;
                if (my >= contentY && my <= contentY + contentH) {
                    List<ModuleCard> list = !searchQuery.isEmpty()
                            ? allCards
                            : cardsByCategory.getOrDefault(activeCategory, List.of());
                    for (ModuleCard card : list) {
                        if (card.mouseClicked(mx, my, button)) return true;
                    }
                }
            }
            return true;
        } else {
            searchFocused = false;
        }

        // 4) Outside window & dock -> allow dragging HUD cards directly on screen!
        if (Aquamarine.get().hud().mouseClicked(mx, my, button)) {
            return true;
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        double mx = click.x();
        double my = click.y();
        this.lastMouseX = mx;
        this.lastMouseY = my;

        MinecraftClient mc = MinecraftClient.getInstance();
        float sw = mc.getWindow().getScaledWidth();
        float sh = mc.getWindow().getScaledHeight();
        float dockReserve = dock.reservedBottomSpace();
        ThemeSettings ts = Aquamarine.get().themes().settings();

        if (resizingCorner) {
            float dx = (float) mx - resizeStartMx;
            float dy = (float) my - resizeStartMy;
            // When autoCenterGui is active, dragging the corner expands symmetrically from center (2x delta)
            float mult = ts.autoCenterGui ? 2f : 1f;
            float maxAvailW = Math.max(360f, sw - 28f);
            float maxAvailH = Math.max(220f, sh - dockReserve - 20f);
            ts.guiWidth = Maths.clamp(resizeStartW + dx * mult, Math.min(MIN_W, maxAvailW), Math.min(MAX_W, maxAvailW));
            ts.guiHeight = Maths.clamp(resizeStartH + dy * mult, Math.min(MIN_H, maxAvailH), Math.min(MAX_H, maxAvailH));
            Aquamarine.get().config().markDirty();
            return true;
        }

        if (draggingHeader) {
            float nx = (float) mx - dragOffX;
            float ny = (float) my - dragOffY;
            float centerX = (sw - winW) * 0.5f;
            float centerY = Math.max(10f, (sh - dockReserve - winH) * 0.5f);

            snappedCenterX = Math.abs(nx - centerX) < 10f;
            snappedCenterY = Math.abs(ny - centerY) < 10f;
            if (snappedCenterX) nx = centerX;
            if (snappedCenterY) ny = centerY;
            if (snappedCenterX && snappedCenterY) {
                ts.autoCenterGui = true;
            }

            winX = Maths.clamp(nx, 6f, Math.max(6f, sw - winW - 6f));
            winY = Maths.clamp(ny, 6f, Math.max(6f, sh - dockReserve - winH));
            return true;
        }

        if (Aquamarine.get().hud().mouseDragged(mx, my)) {
            Aquamarine.get().config().markDirty();
            return true;
        }

        if (activeCategory == Category.THEME) {
            themesPage.mouseDragged(mx, my);
        } else {
            for (ModuleCard card : allCards) card.mouseDragged(mx, my);
        }

        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        resizingCorner = false;
        draggingHeader = false;
        snappedCenterX = false;
        snappedCenterY = false;
        Aquamarine.get().hud().mouseReleased();
        themesPage.mouseReleased();
        for (ModuleCard card : allCards) {
            card.mouseReleased(click.x(), click.y(), click.button());
        }
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (activeCategory == Category.THEME) {
            if (themesPage.mouseScrolled(mouseX, mouseY, verticalAmount)) return true;
        } else if (Maths.inBounds(mouseX, mouseY, winX, winY, winW, winH)) {
            scrollTarget = Maths.clamp(scrollTarget - (float) verticalAmount * 28f, 0f, maxScroll);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();

        // Give listening KeybindComponents first priority
        for (ModuleCard card : allCards) {
            if (card.keyPressed(key)) return true;
        }

        if (searchFocused) {
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_ENTER) {
                searchFocused = false;
                return true;
            }
            if (key == GLFW.GLFW_KEY_BACKSPACE && !searchQuery.isEmpty()) {
                searchQuery = searchQuery.substring(0, searchQuery.length() - 1);
                scrollTarget = 0f;
                return true;
            }
        }

        ClickGuiModule guiMod = Aquamarine.get().modules().get(ClickGuiModule.class);
        int closeKey = guiMod != null ? guiMod.bind.key : GLFW.GLFW_KEY_RIGHT_SHIFT;
        if (key == GLFW.GLFW_KEY_ESCAPE || (!searchFocused && key == closeKey)) {
            requestClose();
            return true;
        }

        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (searchFocused && input.isValidChar()) {
            String s = input.asString();
            if (s != null && !s.isEmpty() && searchQuery.length() < 28) {
                searchQuery += s;
                scrollTarget = 0f;
                return true;
            }
        }
        return super.charTyped(input);
    }

    public void requestClose() {
        closing = true;
        Aquamarine.get().config().save();
    }

    @Override
    public void close() {
        requestClose();
    }
}
