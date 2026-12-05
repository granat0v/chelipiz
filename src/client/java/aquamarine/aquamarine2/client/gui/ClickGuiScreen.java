package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.Aquamarine2;
import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.hud.HudEditorScreen;
import aquamarine.aquamarine2.client.hud.HudWidget;
import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.FontAtlas;
import aquamarine.aquamarine2.client.render.FontManager;
import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.render.SpriteAtlas;
import aquamarine.aquamarine2.client.setting.BooleanSetting;
import aquamarine.aquamarine2.client.setting.ColorSetting;
import aquamarine.aquamarine2.client.setting.KeybindSetting;
import aquamarine.aquamarine2.client.setting.ModeSetting;
import aquamarine.aquamarine2.client.setting.NumberSetting;
import aquamarine.aquamarine2.client.setting.Setting;
import aquamarine.aquamarine2.client.setting.StringSetting;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.ColorUtil;
import aquamarine.aquamarine2.client.util.FriendManager;
import aquamarine.aquamarine2.client.util.I18nClient;
import aquamarine.aquamarine2.client.util.KeyNameUtil;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

/**
 * Custom GPU-shader ClickGUI for Aquamarine (Minecraft 1.21.11).
 *
 * Key architectural traits:
 * - Zero vanilla background darkening (live world blurred directly behind frosted panels)
 * - Zero film grain / noise
 * - Deeper-tinted headers with unfilled multi-strand neon wave shader
 * - No left/right sidebars — bottom-center circular icon dock with analytical glow + tooltips
 * - Bottom-right 6-dot triangle resize grip + automatic center alignment
 */
public final class ClickGuiScreen extends Screen {
    // Window geometry (unscaled logical units)
    private float winW = 790.0f;
    private float winH = 486.0f;
    private float manualWinX = -1.0f;
    private float manualWinY = -1.0f;

    private static final float MIN_WIN_W = 640.0f;
    private static final float MAX_WIN_W = 1120.0f;
    private static final float MIN_WIN_H = 400.0f;
    private static final float MAX_WIN_H = 720.0f;
    private static final float HEADER_H = 48.0f;
    private static final float DOCK_GAP = 12.0f;
    private static final float DOCK_H = 50.0f;

    // Navigation & animation state
    private Category activeCategory = Category.COMBAT;
    private int pageSlideDirection = 1;
    private float pageTransition = 1.0f;
    private float openProgress = 0.0f;

    private final float[] dockHoverAnim = new float[Category.values().length];
    private final float[] dockActiveAnim = new float[Category.values().length];

    // Module filtering & search
    private int moduleFilterMode = 0; // 0 = All, 1 = Active, 2 = Favorites
    private String searchQuery = "";
    private boolean searchFocused = false;

    // Scrolling per page
    private float scrollTarget = 0.0f;
    private float scrollSmooth = 0.0f;
    private float maxScroll = 0.0f;

    // Dragging & interactive widget capture
    private boolean draggingWindow = false;
    private float dragWinOffsetX = 0.0f;
    private float dragWinOffsetY = 0.0f;

    private boolean resizingWindow = false;
    private float resizeStartMx = 0.0f;
    private float resizeStartMy = 0.0f;
    private float resizeStartW = 0.0f;
    private float resizeStartH = 0.0f;

    private NumberSetting activeNumberSlider = null;
    private float activeSliderX = 0.0f;
    private float activeSliderW = 1.0f;

    // Custom float slider callback for style/HUD sliders
    private Consumer<Float> activeRawSlider = null;
    private float activeRawMin = 0.0f;
    private float activeRawMax = 1.0f;

    // Keybind listening
    private KeybindSetting listeningKeybind = null;

    // Inline String editing
    private StringSetting editingStringSetting = null;
    private String activeTextFieldId = null; // "search", "theme_name", "config_name", "friend_name"

    // Color picker state
    private String expandedColorId = null;
    private int draggingColorComponent = -1; // 0 = SV box, 1 = Hue bar, 2 = Alpha bar
    private ColorSetting activeColorSetting = null;
    private Consumer<Integer> activeCustomColorConsumer = null;
    private float pickerH = 0.5f, pickerS = 0.8f, pickerV = 0.9f, pickerA = 1.0f;
    private float pickerBoxX, pickerBoxY, pickerBoxW, pickerBoxH;
    private float pickerHueX, pickerHueW;
    private float pickerAlphaX, pickerAlphaW;

    // Themes page state
    private ClientTheme.Group selectedThemeGroup = null; // null = All
    private int themeStudioTab = 0; // 0 = Shadow, 1 = Waves & Glass, 2 = Custom Theme
    private String customThemeName = "My Aqua";
    private boolean customThemeLight = false;
    private int customSurface = ColorUtil.rgb(12, 18, 25);
    private int customHeader = ColorUtil.rgb(8, 13, 19);
    private int customCard = ColorUtil.rgb(17, 25, 34);
    private int customAccent1 = ColorUtil.rgb(46, 226, 198);
    private int customAccent2 = ColorUtil.rgb(56, 168, 250);
    private int customText = ColorUtil.rgb(235, 244, 248);

    // Configs & Friends text buffers
    private String configInputName = "default";
    private String friendInputName = "";

    // Hit-region registry rebuilt cleanly each frame
    private record HitAction(float x, float y, float w, float h, int buttonMask, Runnable action) {}
    private final List<HitAction> hitActions = new ArrayList<>();

    private double lastMouseX = 0.0;
    private double lastMouseY = 0.0;

    // Computed frame layout bounds
    private float curWinX, curWinY, curWinW, curWinH;

    public ClickGuiScreen() {
        super(Text.literal("Aquamarine ClickGUI"));
        dockActiveAnim[0] = 1.0f;
    }

    public float windowWidth() {
        return winW;
    }

    public float windowHeight() {
        return winH;
    }

    public void setWindowDimensions(float w, float h) {
        this.winW = Anim.clamp(w, MIN_WIN_W, MAX_WIN_W);
        this.winH = Anim.clamp(h, MIN_WIN_H, MAX_WIN_H);
    }

    public void selectCategory(Category category) {
        if (category != null && category != this.activeCategory) {
            this.pageSlideDirection = category.ordinal() > this.activeCategory.ordinal() ? 1 : -1;
            this.activeCategory = category;
            this.pageTransition = 0.0f;
            this.scrollTarget = 0.0f;
            this.scrollSmooth = 0.0f;
            this.expandedColorId = null;
        }
    }

    public boolean isTypingText() {
        return searchFocused || activeTextFieldId != null || editingStringSetting != null || listeningKeybind != null;
    }

    @Override
    protected void init() {
        super.init();
        this.openProgress = 0.0f;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        // Intentionally empty: NO dark background scrim behind ClickGUI!
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;
    }

    /**
     * Invoked by RenderEngine after capturing the live game framebuffer into the Dual-Kawase blur pyramid.
     */
    public void renderCustom(RenderEngine r, ClientTheme theme, VisualStyleSettings style, float dt) {
        hitActions.clear();

        float sw = r.screenWidth();
        float sh = r.screenHeight();
        float mx = (float) lastMouseX;
        float my = (float) lastMouseY;

        openProgress = Anim.damp(openProgress, 1.0f, 16.0f, dt);
        pageTransition = Anim.damp(pageTransition, 1.0f, 15.0f, dt);
        scrollTarget = Anim.clamp(scrollTarget, 0.0f, maxScroll);
        scrollSmooth = Anim.damp(scrollSmooth, scrollTarget, 18.0f, dt);

        float uiScale = Anim.clamp(style.guiScale, 0.85f, 1.20f);
        curWinW = Math.min(sw - 28.0f, winW * uiScale);
        curWinH = Math.min(sh - DOCK_H - DOCK_GAP - 28.0f, winH * uiScale);
        curWinW = Math.max(540.0f, curWinW);
        curWinH = Math.max(340.0f, curWinH);

        float totalAssemblyH = curWinH + DOCK_GAP + DOCK_H;
        float centeredX = (sw - curWinW) * 0.5f;
        float centeredY = (sh - totalAssemblyH) * 0.5f;

        if (style.autoCenterWindow || manualWinX < 0.0f || manualWinY < 0.0f) {
            if (!draggingWindow) {
                manualWinX = Anim.damp(manualWinX < 0 ? centeredX : manualWinX, centeredX, 16.0f, dt);
                manualWinY = Anim.damp(manualWinY < 0 ? centeredY : manualWinY, centeredY, 16.0f, dt);
            }
        }
        curWinX = Anim.clamp(manualWinX, 10.0f, Math.max(10.0f, sw - curWinW - 10.0f));
        curWinY = Anim.clamp(manualWinY, 10.0f, Math.max(10.0f, sh - totalAssemblyH - 10.0f));

        float openEase = Anim.easeOutCubic(openProgress);
        float ySlide = (1.0f - openEase) * 10.0f;
        float wy = curWinY + ySlide;
        float rad = style.cornerRadius;

        // 1. Main Frosted Window + Analytical Soft Shadow + Deeper-Toned Neon-Wave Header
        r.drawStyledPanel(curWinX, wy, curWinW, curWinH, HEADER_H, rad, theme, style,
                style.wavesEnabled, 1.0f, 0.0f);

        // 2. Top Header Content (Logo, Title, Search Ctrl+F, Filter/Center/Lang controls)
        renderTopHeader(r, curWinX, wy, curWinW, HEADER_H, mx, my, theme, style);

        // 3. Main Page Canvas (Full width — ZERO sidebars!)
        float bodyX = curWinX;
        float bodyY = wy + HEADER_H + 1.0f;
        float bodyW = curWinW;
        float bodyH = curWinH - HEADER_H - 1.0f;

        float slidePx = (1.0f - Anim.easeOutCubic(pageTransition)) * 18.0f * pageSlideDirection;
        r.pushScissor(bodyX, bodyY, bodyW, bodyH);

        if (!searchQuery.isBlank() && activeCategory.isModulePage()) {
            renderModuleGridPage(r, bodyX + slidePx, bodyY, bodyW, bodyH, mx, my, theme, style, dt, true);
        } else {
            switch (activeCategory) {
                case COMBAT, MOVEMENT, VISUALS, PLAYER ->
                        renderModuleGridPage(r, bodyX + slidePx, bodyY, bodyW, bodyH, mx, my, theme, style, dt, false);
                case HUD ->
                        renderHudPage(r, bodyX + slidePx, bodyY, bodyW, bodyH, mx, my, theme, style, dt);
                case THEMES ->
                        renderThemesPage(r, bodyX + slidePx, bodyY, bodyW, bodyH, mx, my, theme, style, dt);
                case CONFIGS ->
                        renderConfigsPage(r, bodyX + slidePx, bodyY, bodyW, bodyH, mx, my, theme, style);
                case SETTINGS ->
                        renderSettingsPage(r, bodyX + slidePx, bodyY, bodyW, bodyH, mx, my, theme, style);
            }
        }
        r.popScissor();

        // Subtle minimal scroll thumb on right edge when content overflows
        if (maxScroll > 4.0f) {
            float trackH = bodyH - 22.0f;
            float thumbH = Math.max(24.0f, trackH * (bodyH / (bodyH + maxScroll)));
            float thumbY = bodyY + 8.0f + (trackH - thumbH) * Anim.clamp(scrollSmooth / maxScroll, 0.0f, 1.0f);
            r.drawRoundedRect(curWinX + curWinW - 4.5f, thumbY, 2.2f, thumbH, 1.1f,
                    ColorUtil.withAlphaF(theme.textMuted(), 0.35f));
        }

        // 4. Bottom-Right 6-Dot Triangle Resize Grip
        renderTriangleResizeGrip(r, curWinX + curWinW, wy + curWinH, mx, my, theme);

        // 5. Bottom-Center Circular Icon Dock (with glow + floating tooltips)
        renderBottomCircularDock(r, sw, wy + curWinH + DOCK_GAP, mx, my, theme, style, dt);
    }

    // ==================== TOP HEADER BAR ====================

    private void renderTopHeader(
            RenderEngine r, float x, float y, float w, float h,
            float mx, float my, ClientTheme theme, VisualStyleSettings style
    ) {
        FontAtlas semi = r.fonts().semiBold();
        FontAtlas med = r.fonts().medium();
        FontAtlas mono = r.fonts().mono();

        // Brand mark + Title + Category breadcrumb
        float logoSize = 20.0f;
        r.drawLogo(x + 16.0f, y + (h - logoSize) * 0.5f, logoSize, theme.accent1());

        float titleX = x + 44.0f;
        r.drawText(semi, Aquamarine2.CLIENT_NAME, titleX, y + 14.5f, 14.5f, theme.textPrimary());
        float brandW = r.measureText(semi, Aquamarine2.CLIENT_NAME, 14.5f);

        r.drawCircle(titleX + brandW + 9.0f, y + h * 0.5f, 1.5f, ColorUtil.withAlphaF(theme.textMuted(), 0.55f));
        r.drawText(med, activeCategory.title(), titleX + brandW + 18.0f, y + 15.5f, 13.0f, theme.accent1());

        // Center Search Bar (Ctrl+F)
        float searchW = Math.min(248.0f, w * 0.30f);
        float searchH = 28.0f;
        float searchX = x + (w - searchW) * 0.5f;
        float searchY = y + (h - searchH) * 0.5f;

        boolean hovSearch = inRect(mx, my, searchX, searchY, searchW, searchH);
        int searchBg = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF,
                searchFocused ? 0.11f : (hovSearch ? 0.08f : 0.055f));
        int searchBorder = searchFocused
                ? ColorUtil.withAlphaF(theme.accent1(), 0.72f)
                : ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.10f);
        r.drawRoundedRectBorder(searchX, searchY, searchW, searchH, searchH * 0.5f, searchBg, searchBorder, 1.0f);

        r.drawIcon(SpriteAtlas.Icon.SEARCH, searchX + 10.0f, searchY + 7.5f, 13.0f,
                searchFocused ? theme.accent1() : theme.textMuted());

        String displaySearch = searchQuery;
        if (displaySearch.isEmpty() && !searchFocused) {
            r.drawText(med, I18nClient.tr("Поиск модулей...", "Search modules..."),
                    searchX + 28.0f, searchY + 6.5f, 11.5f, theme.textMuted());
            String shortcut = "Ctrl+F";
            r.drawRightText(mono, shortcut, searchX + searchW - 10.0f, searchY + 7.5f, 9.5f,
                    ColorUtil.withAlphaF(theme.textMuted(), 0.70f));
        } else {
            String cursor = (searchFocused && ((System.currentTimeMillis() / 500L) % 2L == 0L)) ? "|" : "";
            r.drawTruncatedText(med, displaySearch + cursor, searchX + 28.0f, searchY + 6.5f, 11.5f,
                    searchW - 52.0f, theme.textPrimary());
            if (!searchQuery.isEmpty()) {
                float clearX = searchX + searchW - 21.0f;
                r.drawIcon(SpriteAtlas.Icon.CLOSE, clearX, searchY + 8.5f, 11.0f, theme.textMuted());
                registerHit(clearX - 3.0f, searchY + 4.0f, 18.0f, 20.0f, 1, () -> searchQuery = "");
            }
        }
        registerHit(searchX, searchY, searchW - (searchQuery.isEmpty() ? 0.0f : 24.0f), searchH, 1, () -> {
            clearTextFocus();
            searchFocused = true;
            if (!activeCategory.isModulePage()) {
                selectCategory(Category.COMBAT);
            }
        });

        // Right-side Quick Controls: Auto-Center toggle/snap, HUD Editor shortcut, RU/EN pill
        float rx = x + w - 14.0f;

        // Language Pill (RU / EN)
        String langTxt = I18nClient.isRussian() ? "RU" : "EN";
        float langW = 34.0f;
        rx -= langW;
        boolean hovLang = inRect(mx, my, rx, y + 11.0f, langW, 26.0f);
        r.drawRoundedRect(rx, y + 11.0f, langW, 26.0f, 13.0f,
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, hovLang ? 0.11f : 0.06f));
        r.drawCenteredText(mono, langTxt, rx + langW * 0.5f, y + 17.0f, 10.5f, theme.textPrimary());
        registerHit(rx, y + 11.0f, langW, 26.0f, 1, () -> {
            I18nClient.toggleLang();
            Aquamarine2Client.INSTANCE.configs().saveActive();
        });

        // Auto-Center button
        rx -= 32.0f;
        boolean hovCenter = inRect(mx, my, rx, y + 11.0f, 26.0f, 26.0f);
        int centerBg = style.autoCenterWindow
                ? ColorUtil.withAlphaF(theme.accent1(), hovCenter ? 0.28f : 0.18f)
                : ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, hovCenter ? 0.11f : 0.06f);
        r.drawRoundedRect(rx, y + 11.0f, 26.0f, 26.0f, 13.0f, centerBg);
        r.drawIcon(SpriteAtlas.Icon.CENTER_ALIGN, rx + 6.5f, y + 17.5f, 13.0f,
                style.autoCenterWindow ? theme.accent1() : theme.textSecondary());
        float finalRxCenter = rx;
        registerHit(finalRxCenter, y + 11.0f, 26.0f, 26.0f, 3, () -> {
            style.autoCenterWindow = !style.autoCenterWindow;
            if (style.autoCenterWindow) {
                manualWinX = (r.screenWidth() - curWinW) * 0.5f;
                manualWinY = (r.screenHeight() - (curWinH + DOCK_GAP + DOCK_H)) * 0.5f;
            }
            Aquamarine2Client.INSTANCE.configs().saveActive();
        });

        // Quick HUD Layout Editor button
        rx -= 32.0f;
        boolean hovHudBtn = inRect(mx, my, rx, y + 11.0f, 26.0f, 26.0f);
        r.drawRoundedRect(rx, y + 11.0f, 26.0f, 26.0f, 13.0f,
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, hovHudBtn ? 0.11f : 0.06f));
        r.drawIcon(SpriteAtlas.Icon.HUD, rx + 6.5f, y + 17.5f, 13.0f, theme.textSecondary());
        registerHit(rx, y + 11.0f, 26.0f, 26.0f, 1, () -> {
            if (client != null) client.setScreen(new HudEditorScreen());
        });
    }

    // ==================== BOTTOM-CENTER CIRCULAR ICON DOCK ====================

    private void renderBottomCircularDock(
            RenderEngine r, float sw, float dockY, float mx, float my,
            ClientTheme theme, VisualStyleSettings style, float dt
    ) {
        Category[] cats = Category.values();
        float btnDiameter = 36.0f;
        float btnGap = 8.0f;
        float padX = 10.0f;
        float dockW = padX * 2.0f + cats.length * btnDiameter + (cats.length - 1) * btnGap;
        float dockX = (sw - dockW) * 0.5f;

        // Frosted capsule dock container (no text clutter — ONLY circular icon buttons!)
        r.drawStyledPanel(dockX, dockY, dockW, DOCK_H, 0.0f, DOCK_H * 0.5f, theme, style, false, 0.0f, 0.0f);

        Category hoveredCategory = null;
        float hoveredCenterX = 0.0f;

        for (int i = 0; i < cats.length; i++) {
            Category cat = cats[i];
            float bx = dockX + padX + i * (btnDiameter + btnGap);
            float by = dockY + (DOCK_H - btnDiameter) * 0.5f;
            float cx = bx + btnDiameter * 0.5f;
            float cy = by + btnDiameter * 0.5f;

            boolean isSelected = (cat == activeCategory);
            boolean isHovered = Math.hypot(mx - cx, my - cy) <= (btnDiameter * 0.54f);

            dockHoverAnim[i] = Anim.damp(dockHoverAnim[i], isHovered ? 1.0f : 0.0f, 16.0f, dt);
            dockActiveAnim[i] = Anim.damp(dockActiveAnim[i], isSelected ? 1.0f : 0.0f, 14.0f, dt);

            float hAnim = dockHoverAnim[i];
            float aAnim = dockActiveAnim[i];
            float liftY = -2.2f * Math.max(hAnim * 0.65f, aAnim);
            float drawCy = cy + liftY;
            float radius = btnDiameter * 0.5f;

            // Analytical soft radial glow behind each circular dock button (requested by user!)
            float glowAmount = (0.30f * hAnim + 0.72f * aAnim) * style.dockGlowStrength;
            if (glowAmount > 0.02f) {
                int glowCol = ColorUtil.withAlphaF(ColorUtil.lerp(theme.accent1(), theme.accent2(), 0.3f), glowAmount * 0.48f);
                int rimCol = ColorUtil.withAlphaF(theme.accent1(), glowAmount * 0.65f);
                r.drawCircleGlow(cx, drawCy, radius, 12.0f + 5.0f * aAnim, glowCol, rimCol, 0.45f + 0.35f * aAnim);
            }

            // Circular button fill & crisp border
            int idleFill = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.055f + 0.05f * hAnim);
            int activeFill = ColorUtil.withAlphaF(theme.accent1(), 0.22f);
            int circleFill = ColorUtil.lerp(idleFill, activeFill, aAnim);

            int idleStroke = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.10f + 0.14f * hAnim);
            int activeStroke = ColorUtil.withAlphaF(theme.accent1(), 0.85f);
            int circleStroke = ColorUtil.lerp(idleStroke, activeStroke, aAnim);

            r.drawCircleRing(cx, drawCy, radius, circleFill, circleStroke, 1.15f);

            // Vector icon centered inside the circle
            float iconSize = 16.0f;
            int iconCol = ColorUtil.lerp(
                    ColorUtil.lerp(theme.textSecondary(), theme.textPrimary(), hAnim),
                    theme.accent1(),
                    aAnim
            );
            r.drawIcon(cat.icon(), cx - iconSize * 0.5f, drawCy - iconSize * 0.5f, iconSize, iconCol);

            // Tiny subtle active indicator dot beneath circle
            if (aAnim > 0.04f) {
                r.drawCircle(cx, dockY + DOCK_H - 4.0f, 1.6f * aAnim, ColorUtil.withAlphaF(theme.accent1(), aAnim));
            }

            if (isHovered) {
                hoveredCategory = cat;
                hoveredCenterX = cx;
            }

            final Category targetCat = cat;
            registerHit(cx - radius, by - 3.0f, btnDiameter, btnDiameter + 6.0f, 1, () -> selectCategory(targetCat));
        }

        // Floating frosted tooltip above hovered circular icon
        if (hoveredCategory != null) {
            FontAtlas med = r.fonts().medium();
            String tip = hoveredCategory.title();
            float tw = r.measureText(med, tip, 11.0f) + 18.0f;
            float th = 22.0f;
            float tx = hoveredCenterX - tw * 0.5f;
            float ty = dockY - th - 6.0f;
            r.drawFrostedRect(tx, ty, tw, th, 11.0f, 11.0f, 11.0f, 11.0f,
                    ColorUtil.withAlphaF(theme.headerTone(), 0.90f),
                    ColorUtil.withAlphaF(theme.accent1(), 0.35f), 1.0f, style.blurEnabled, 0.0f);
            r.drawCenteredText(med, tip, hoveredCenterX, ty + 4.5f, 11.0f, theme.textPrimary());
        }
    }

    // ==================== 6-DOT TRIANGLE RESIZE GRIP ====================

    private void renderTriangleResizeGrip(RenderEngine r, float rightX, float bottomY, float mx, float my, ClientTheme theme) {
        boolean hovered = resizingWindow || (mx >= rightX - 20.0f && mx <= rightX && my >= bottomY - 20.0f && my <= bottomY);
        r.drawTriangularResizeGrip(
                rightX, bottomY,
                ColorUtil.withAlphaF(theme.textMuted(), 0.55f),
                theme.accent1(),
                hovered ? 1.0f : 0.0f
        );
    }

    // ==================== MODULE PAGES (COMBAT / MOVEMENT / VISUALS / PLAYER) ====================

    private void renderModuleGridPage(
            RenderEngine r, float bx, float by, float bw, float bh,
            float mx, float my, ClientTheme theme, VisualStyleSettings style, float dt, boolean globalSearch
    ) {
        FontAtlas med = r.fonts().medium();
        FontAtlas mono = r.fonts().mono();

        float pad = 16.0f;
        float curY = by + 12.0f - scrollSmooth;

        // Sub-toolbar: Filter pills (All / Active / Favorites) + module count
        String[] filters = {
                I18nClient.tr("Все", "All"),
                I18nClient.tr("Активные", "Active"),
                I18nClient.tr("Избранные", "Favorites")
        };
        float fx = bx + pad;
        for (int i = 0; i < filters.length; i++) {
            float fw = r.measureText(med, filters[i], 11.0f) + 20.0f;
            boolean sel = (moduleFilterMode == i);
            boolean hov = inRect(mx, my, fx, curY, fw, 24.0f) && my >= by;
            int bg = sel ? ColorUtil.withAlphaF(theme.accent1(), 0.20f)
                    : ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, hov ? 0.08f : 0.045f);
            int brd = sel ? ColorUtil.withAlphaF(theme.accent1(), 0.65f) : 0x00000000;
            r.drawRoundedRectBorder(fx, curY, fw, 24.0f, 12.0f, bg, brd, 1.0f);
            r.drawCenteredText(med, filters[i], fx + fw * 0.5f, curY + 5.5f, 11.0f,
                    sel ? theme.accent1() : theme.textSecondary());
            final int filterIdx = i;
            if (my >= by) {
                registerHit(fx, curY, fw, 24.0f, 1, () -> moduleFilterMode = filterIdx);
            }
            fx += fw + 6.0f;
        }

        List<Module> source = globalSearch
                ? Aquamarine2Client.INSTANCE.modules().search(searchQuery)
                : Aquamarine2Client.INSTANCE.modules().byCategory(activeCategory);

        List<Module> modules = new ArrayList<>();
        for (Module m : source) {
            if (moduleFilterMode == 1 && !m.isEnabled()) continue;
            if (moduleFilterMode == 2 && !m.isFavorite()) continue;
            modules.add(m);
        }

        String countLabel = modules.size() + " " + I18nClient.tr("модулей", "modules");
        r.drawRightText(mono, countLabel, bx + bw - pad, curY + 6.5f, 10.5f, theme.textMuted());

        curY += 34.0f;

        if (modules.isEmpty()) {
            r.drawCenteredText(med, I18nClient.tr("Ничего не найдено", "No matching modules"),
                    bx + bw * 0.5f, by + bh * 0.44f, 13.0f, theme.textMuted());
            maxScroll = 0.0f;
            return;
        }

        // Responsive 2-column or 3-column masonry layout
        int cols = (bw >= 920.0f) ? 3 : 2;
        float colGap = 12.0f;
        float cardW = (bw - pad * 2.0f - colGap * (cols - 1)) / cols;
        float[] colY = new float[cols];
        for (int c = 0; c < cols; c++) colY[c] = curY;

        int cardSeed = 0;
        for (Module m : modules) {
            int bestCol = 0;
            for (int c = 1; c < cols; c++) {
                if (colY[c] < colY[bestCol]) bestCol = c;
            }
            float cx = bx + pad + bestCol * (cardW + colGap);
            float cy = colY[bestCol];

            float cardH = renderModuleCard(r, m, cx, cy, cardW, mx, my, by, by + bh, theme, style, dt, cardSeed++);
            colY[bestCol] += cardH + 10.0f;
        }

        float tallest = curY;
        for (float v : colY) if (v > tallest) tallest = v;
        float contentTotal = (tallest + scrollSmooth) - by + 12.0f;
        maxScroll = Math.max(0.0f, contentTotal - bh);
    }

    private float renderModuleCard(
            RenderEngine r, Module m, float x, float y, float w,
            float mx, float my, float clipTop, float clipBottom,
            ClientTheme theme, VisualStyleSettings style, float dt, int seedIdx
    ) {
        m.toggleAnim = Anim.damp(m.toggleAnim, m.isEnabled() ? 1.0f : 0.0f, 16.0f, dt);
        m.expandAnim = Anim.damp(m.expandAnim, m.isExpanded() ? 1.0f : 0.0f, 15.0f, dt);

        boolean headerHov = inRect(mx, my, x, y, w, 54.0f) && my >= clipTop && my <= clipBottom;
        m.hoverAnim = Anim.damp(m.hoverAnim, headerHov ? 1.0f : 0.0f, 16.0f, dt);

        // Compute visible settings height
        List<Setting<?>> visSettings = new ArrayList<>();
        for (Setting<?> s : m.settings()) {
            if (s.isVisible()) visSettings.add(s);
        }
        visSettings.add(m.keybind());

        float settingsFullH = 8.0f;
        for (Setting<?> s : visSettings) {
            settingsFullH += measureSettingRowHeight(m.id(), s);
        }

        float headerStripH = 38.0f;
        float descStripH = 22.0f;
        float baseH = headerStripH + descStripH;
        float expandedH = settingsFullH * Anim.easeOutCubic(m.expandAnim);
        float totalH = baseH + expandedH;

        if (y + totalH < clipTop - 20.0f || y > clipBottom + 20.0f) {
            return totalH;
        }

        float rad = Math.min(12.0f, style.cornerRadius * 0.85f);
        int cardFill = ColorUtil.withAlphaF(
                ColorUtil.lerp(theme.cardSurface(), theme.cardHover(), m.hoverAnim * 0.65f),
                Math.min(0.95f, style.glassOpacity + 0.04f)
        );
        int cardBorder = ColorUtil.lerp(
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity),
                ColorUtil.withAlphaF(theme.accent1(), 0.48f),
                m.toggleAnim
        );
        r.drawRoundedRectBorder(x, y, w, totalH, rad, cardFill, cardBorder, 1.0f);

        // Slightly deeper-toned module card header + subtle unfilled wave accent when active
        int headTone = ColorUtil.withAlphaF(theme.headerTone(), 0.72f + style.headerToneExtra);
        if (style.wavesEnabled && style.wavesOnCards && (m.toggleAnim > 0.03f || m.hoverAnim > 0.05f)) {
            float waveAmt = Math.max(m.toggleAnim * 0.72f, m.hoverAnim * 0.28f);
            r.drawWaveHeader(x, y, w, headerStripH, rad, rad, 0.0f, 0.0f,
                    headTone, theme.accent1(), theme.accent2(),
                    style.waveIntensity * waveAmt, style.waveSpeed, style.waveStrands,
                    style.waveHarmonics, style.waveShimmer, seedIdx * 1.37f);
        } else {
            r.drawRoundedRectRadii(x, y, w, headerStripH, rad, rad, 0.0f, 0.0f, headTone, 0, 0.0f);
        }

        FontAtlas med = r.fonts().medium();
        FontAtlas reg = r.fonts().regular();
        FontAtlas mono = r.fonts().mono();

        // Favorite star button
        float starX = x + 11.0f;
        float starY = y + 12.5f;
        SpriteAtlas.Icon starIcon = m.isFavorite() ? SpriteAtlas.Icon.STAR_FILLED : SpriteAtlas.Icon.STAR_OUTLINE;
        int starCol = m.isFavorite() ? theme.accent1() : ColorUtil.withAlphaF(theme.textMuted(), 0.65f);
        r.drawIcon(starIcon, starX, starY, 13.0f, starCol);
        if (my >= clipTop && my <= clipBottom) {
            registerHit(starX - 4.0f, y + 6.0f, 22.0f, 26.0f, 1, () -> {
                m.setFavorite(!m.isFavorite());
                Aquamarine2Client.INSTANCE.configs().saveActive();
            });
        }

        // Module Name
        r.drawTruncatedText(med, m.name(), x + 30.0f, y + 11.0f, 13.0f, w - 138.0f,
                ColorUtil.lerp(theme.textPrimary(), theme.accent1(), m.toggleAnim * 0.25f));

        // Keybind pill badge (if bound)
        float rightCursor = x + w - 12.0f;

        // Toggle Switch Pill (32 x 17)
        float swW = 32.0f, swH = 17.0f;
        rightCursor -= swW;
        float swY = y + (headerStripH - swH) * 0.5f;
        drawToggleSwitch(r, rightCursor, swY, swW, swH, m.toggleAnim, theme);

        // Expand chevron
        rightCursor -= 22.0f;
        SpriteAtlas.Icon chev = m.isExpanded() ? SpriteAtlas.Icon.CHEVRON_DOWN : SpriteAtlas.Icon.CHEVRON_RIGHT;
        r.drawIcon(chev, rightCursor + 4.0f, y + 13.0f, 12.0f, theme.textMuted());

        // Keybind badge
        if (m.keybind().isBound()) {
            String kName = KeyNameUtil.formatKey(m.keybind().get());
            float kw = r.measureText(mono, kName, 9.5f) + 10.0f;
            rightCursor -= (kw + 6.0f);
            r.drawRoundedRect(rightCursor, y + 10.5f, kw, 17.0f, 5.5f,
                    ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.08f));
            r.drawCenteredText(mono, kName, rightCursor + kw * 0.5f, y + 13.0f, 9.5f, theme.textSecondary());
        }

        // Click handlers on module header: LMB toggles module (except chevron area), RMB expands settings
        if (my >= clipTop && my <= clipBottom) {
            float chevHitX = x + w - 12.0f - swW - 24.0f;
            registerHit(chevHitX, y, 22.0f, headerStripH, 1, () -> m.setExpanded(!m.isExpanded()));
            registerHit(x + 28.0f, y, chevHitX - (x + 28.0f), headerStripH, 1, () -> {
                m.toggle();
                Aquamarine2Client.INSTANCE.configs().saveActive();
            });
            registerHit(x + w - 12.0f - swW, y, swW + 10.0f, headerStripH, 1, () -> {
                m.toggle();
                Aquamarine2Client.INSTANCE.configs().saveActive();
            });
            registerHit(x, y, w, baseH, 2, () -> m.setExpanded(!m.isExpanded()));
        }

        // Description row
        r.drawTruncatedText(reg, m.description(), x + 12.0f, y + headerStripH + 4.0f, 11.0f, w - 24.0f, theme.textMuted());

        // Expanded Settings Accordion
        if (m.expandAnim > 0.02f) {
            r.pushScissor(x, Math.max(clipTop, y + baseH), w, Math.min(clipBottom - Math.max(clipTop, y + baseH), expandedH));
            r.drawRoundedRect(x + 10.0f, y + baseH, w - 20.0f, 1.0f, 0.0f,
                    ColorUtil.withAlphaF(theme.textMuted(), 0.14f));
            float sy = y + baseH + 5.0f;
            for (Setting<?> s : visSettings) {
                sy += renderSettingControl(r, m.id(), s, x + 12.0f, sy, w - 24.0f, mx, my,
                        Math.max(clipTop, y + baseH), Math.min(clipBottom, y + totalH), theme, dt);
            }
            r.popScissor();
        }

        return totalH;
    }

    // ==================== RICH INLINE SETTING CONTROLS ====================

    private float measureSettingRowHeight(String ownerId, Setting<?> s) {
        if (s instanceof BooleanSetting) return 24.0f;
        if (s instanceof NumberSetting) return 32.0f;
        if (s instanceof ModeSetting) return 28.0f;
        if (s instanceof KeybindSetting) return 26.0f;
        if (s instanceof StringSetting) return 28.0f;
        if (s instanceof ColorSetting cs) {
            String cid = ownerId + ":" + cs.id();
            return cid.equals(expandedColorId) ? 136.0f : 26.0f;
        }
        return 24.0f;
    }

    private float renderSettingControl(
            RenderEngine r, String ownerId, Setting<?> s,
            float x, float y, float w, float mx, float my,
            float visTop, float visBottom, ClientTheme theme, float dt
    ) {
        FontAtlas med = r.fonts().medium();
        FontAtlas mono = r.fonts().mono();
        boolean interactable = (my >= visTop && my <= visBottom);

        if (s instanceof BooleanSetting bs) {
            bs.toggleAnim = Anim.damp(bs.toggleAnim, bs.get() ? 1.0f : 0.0f, 16.0f, dt);
            r.drawText(med, bs.name(), x, y + 4.5f, 11.5f, theme.textSecondary());
            drawToggleSwitch(r, x + w - 28.0f, y + 4.0f, 28.0f, 15.0f, bs.toggleAnim, theme);
            if (interactable) {
                registerHit(x, y, w, 23.0f, 1, () -> {
                    bs.toggle();
                    Aquamarine2Client.INSTANCE.configs().saveActive();
                });
            }
            return 24.0f;
        }

        if (s instanceof NumberSetting ns) {
            float targetFill = ns.normalized();
            ns.fillAnim = Anim.damp(ns.fillAnim, targetFill, 20.0f, dt);

            r.drawText(med, ns.name(), x, y + 2.5f, 11.5f, theme.textSecondary());
            r.drawRightText(mono, ns.formatValue(), x + w, y + 3.0f, 10.5f, theme.accent1());

            float barY = y + 20.0f;
            float barH = 4.5f;
            r.drawRoundedRect(x, barY, w, barH, barH * 0.5f,
                    ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.12f));
            float fillW = Math.max(barH, w * ns.fillAnim);
            r.drawRoundedRect(x, barY, fillW, barH, barH * 0.5f, theme.accent1());
            r.drawCircle(x + w * ns.fillAnim, barY + barH * 0.5f, 4.5f, theme.textPrimary());

            if (interactable) {
                registerHit(x - 3.0f, y + 12.0f, w + 6.0f, 18.0f, 1, () -> {
                    activeNumberSlider = ns;
                    activeSliderX = x;
                    activeSliderW = w;
                    ns.setNormalized((mx - x) / w);
                });
            }
            return 32.0f;
        }

        if (s instanceof ModeSetting ms) {
            r.drawText(med, ms.name(), x, y + 5.5f, 11.5f, theme.textSecondary());
            String valTxt = ms.current().label();
            float pillW = Math.min(w * 0.54f, r.measureText(med, valTxt, 11.0f) + 22.0f);
            float pillX = x + w - pillW;
            boolean hov = interactable && inRect(mx, my, pillX, y + 3.0f, pillW, 21.0f);
            r.drawRoundedRectBorder(pillX, y + 3.0f, pillW, 21.0f, 6.5f,
                    ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, hov ? 0.12f : 0.07f),
                    ColorUtil.withAlphaF(theme.accent1(), 0.28f), 1.0f);
            r.drawCenteredText(med, valTxt, pillX + pillW * 0.5f, y + 6.0f, 11.0f, theme.textPrimary());

            if (interactable) {
                registerHit(pillX, y + 3.0f, pillW, 21.0f, 1, () -> {
                    ms.next();
                    Aquamarine2Client.INSTANCE.configs().saveActive();
                });
                registerHit(pillX, y + 3.0f, pillW, 21.0f, 2, () -> {
                    ms.previous();
                    Aquamarine2Client.INSTANCE.configs().saveActive();
                });
            }
            return 28.0f;
        }

        if (s instanceof KeybindSetting ks) {
            r.drawText(med, ks.name(), x, y + 4.5f, 11.5f, theme.textSecondary());

            // BindMode chip (Toggle / Hold)
            String modeLbl = ks.bindMode().label();
            float modeW = r.measureText(med, modeLbl, 9.5f) + 12.0f;
            String keyLbl = (listeningKeybind == ks) ? "..." : KeyNameUtil.formatKey(ks.get());
            float keyW = Math.max(38.0f, r.measureText(mono, keyLbl, 10.0f) + 14.0f);

            float keyX = x + w - keyW;
            float modeX = keyX - modeW - 5.0f;

            r.drawRoundedRect(modeX, y + 3.5f, modeW, 19.0f, 5.5f,
                    ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.06f));
            r.drawCenteredText(med, modeLbl, modeX + modeW * 0.5f, y + 6.5f, 9.5f, theme.textMuted());

            int keyBg = (listeningKeybind == ks)
                    ? ColorUtil.withAlphaF(theme.accent1(), 0.28f)
                    : ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.09f);
            r.drawRoundedRectBorder(keyX, y + 3.5f, keyW, 19.0f, 5.5f, keyBg,
                    listeningKeybind == ks ? theme.accent1() : 0, 1.0f);
            r.drawCenteredText(mono, keyLbl, keyX + keyW * 0.5f, y + 6.5f, 10.0f,
                    listeningKeybind == ks ? theme.accent1() : theme.textPrimary());

            if (interactable) {
                registerHit(modeX, y + 3.5f, modeW, 19.0f, 1, () -> {
                    ks.toggleBindMode();
                    Aquamarine2Client.INSTANCE.configs().saveActive();
                });
                registerHit(keyX, y + 3.5f, keyW, 19.0f, 1, () -> {
                    clearTextFocus();
                    listeningKeybind = (listeningKeybind == ks) ? null : ks;
                });
                registerHit(keyX, y + 3.5f, keyW, 19.0f, 2, () -> {
                    ks.unbind();
                    listeningKeybind = null;
                    Aquamarine2Client.INSTANCE.configs().saveActive();
                });
            }
            return 26.0f;
        }

        if (s instanceof StringSetting ss) {
            r.drawText(med, ss.name(), x, y + 5.5f, 11.5f, theme.textSecondary());
            float boxW = w * 0.54f;
            float boxX = x + w - boxW;
            boolean focused = (editingStringSetting == ss);
            r.drawRoundedRectBorder(boxX, y + 3.0f, boxW, 21.0f, 6.0f,
                    ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, focused ? 0.12f : 0.06f),
                    focused ? theme.accent1() : 0, 1.0f);
            String cur = (focused && ((System.currentTimeMillis() / 500L) % 2L == 0L)) ? "|" : "";
            r.drawTruncatedText(med, ss.get() + cur, boxX + 7.0f, y + 6.0f, 10.5f, boxW - 14.0f, theme.textPrimary());
            if (interactable) {
                registerHit(boxX, y + 3.0f, boxW, 21.0f, 1, () -> {
                    clearTextFocus();
                    editingStringSetting = ss;
                });
            }
            return 28.0f;
        }

        if (s instanceof ColorSetting cs) {
            String cid = ownerId + ":" + cs.id();
            boolean open = cid.equals(expandedColorId);
            r.drawText(med, cs.name(), x, y + 4.5f, 11.5f, theme.textSecondary());

            String hex = String.format(Locale.US, "#%06X", cs.get() & 0xFFFFFF);
            r.drawRightText(mono, hex, x + w - 24.0f, y + 5.5f, 10.0f, theme.textMuted());
            r.drawRoundedRectBorder(x + w - 18.0f, y + 4.0f, 18.0f, 18.0f, 5.5f, cs.get(),
                    ColorUtil.withAlphaF(0xFFFFFFFF, 0.35f), 1.0f);

            if (interactable) {
                registerHit(x, y, w, 24.0f, 1, () -> {
                    if (open) {
                        expandedColorId = null;
                    } else {
                        expandedColorId = cid;
                        float[] hsv = ColorUtil.argbToHsb(cs.get());
                        pickerH = hsv[0];
                        pickerS = hsv[1];
                        pickerV = hsv[2];
                        pickerA = ColorUtil.alphaF(cs.get());
                    }
                });
            }

            if (open) {
                renderInlineHsvPicker(r, x, y + 28.0f, w, cs.allowAlpha(), mx, my, interactable, theme,
                        cs, null);
                return 136.0f;
            }
            return 26.0f;
        }

        return 24.0f;
    }

    private void renderInlineHsvPicker(
            RenderEngine r, float x, float y, float w, boolean allowAlpha,
            float mx, float my, boolean interactable, ClientTheme theme,
            ColorSetting targetSetting, Consumer<Integer> customCallback
    ) {
        float svH = 72.0f;

        // GPU Shader HSB Saturation-Value Field + Hue Spectrum Bar + Alpha Bar
        r.drawHsbField(x, y, w, svH, pickerH, 1.0f);
        r.drawCircle(x + pickerS * w, y + (1.0f - pickerV) * svH, 4.5f, 0xFFFFFFFF);
        r.drawCircle(x + pickerS * w, y + (1.0f - pickerV) * svH, 2.8f,
                ColorUtil.hsbToArgb(pickerH, pickerS, pickerV, 1.0f));

        float hueY = y + svH + 7.0f;
        r.drawHueBar(x, hueY, w, 8.0f, 1.0f);
        r.drawCircle(x + pickerH * w, hueY + 4.0f, 5.0f, 0xFFFFFFFF);

        float alphaY = hueY + 13.0f;
        if (allowAlpha) {
            int opaque = ColorUtil.hsbToArgb(pickerH, pickerS, pickerV, 1.0f);
            r.drawAlphaBar(x, alphaY, w, 8.0f, opaque, 1.0f);
            r.drawCircle(x + pickerA * w, alphaY + 4.0f, 5.0f, 0xFFFFFFFF);
        }

        if (interactable) {
            registerHit(x, y, w, svH, 1, () -> {
                draggingColorComponent = 0;
                activeColorSetting = targetSetting;
                activeCustomColorConsumer = customCallback;
                pickerBoxX = x; pickerBoxY = y; pickerBoxW = w; pickerBoxH = svH;
                applyPickerMouse(mx, my);
            });
            registerHit(x, hueY - 2.0f, w, 12.0f, 1, () -> {
                draggingColorComponent = 1;
                activeColorSetting = targetSetting;
                activeCustomColorConsumer = customCallback;
                pickerHueX = x; pickerHueW = w;
                applyPickerMouse(mx, my);
            });
            if (allowAlpha) {
                registerHit(x, alphaY - 2.0f, w, 12.0f, 1, () -> {
                    draggingColorComponent = 2;
                    activeColorSetting = targetSetting;
                    activeCustomColorConsumer = customCallback;
                    pickerAlphaX = x; pickerAlphaW = w;
                    applyPickerMouse(mx, my);
                });
            }
        }
    }

    private void applyPickerMouse(float mx, float my) {
        if (draggingColorComponent == 0) {
            pickerS = Anim.clamp((mx - pickerBoxX) / pickerBoxW, 0.0f, 1.0f);
            pickerV = 1.0f - Anim.clamp((my - pickerBoxY) / pickerBoxH, 0.0f, 1.0f);
        } else if (draggingColorComponent == 1) {
            pickerH = Anim.clamp((mx - pickerHueX) / pickerHueW, 0.0f, 1.0f);
        } else if (draggingColorComponent == 2) {
            pickerA = Anim.clamp((mx - pickerAlphaX) / pickerAlphaW, 0.05f, 1.0f);
        }
        int argb = ColorUtil.hsbToArgb(pickerH, pickerS, pickerV, pickerA);
        if (activeColorSetting != null) {
            activeColorSetting.set(argb);
        }
        if (activeCustomColorConsumer != null) {
            activeCustomColorConsumer.accept(argb);
        }
    }

    // ==================== DEDICATED THEMES PAGE (52+ THEMES + STUDIO + SOFT SHADOW) ====================

    private void renderThemesPage(
            RenderEngine r, float bx, float by, float bw, float bh,
            float mx, float my, ClientTheme theme, VisualStyleSettings style, float dt
    ) {
        FontAtlas med = r.fonts().medium();
        FontAtlas reg = r.fonts().regular();

        ThemeManager tm = Aquamarine2Client.INSTANCE.themes();
        float pad = 16.0f;

        // Split: Left 62% = Curated 52+ Theme Grid, Right 38% = Studio Inspector (Shadow / Waves & Glass / Custom Theme)
        float inspectorW = Math.min(286.0f, bw * 0.37f);
        float gridAreaW = bw - pad * 3.0f - inspectorW;

        // --- LEFT: Theme Group Filter Pills + Swatch Grid ---
        float curY = by + 12.0f - scrollSmooth;

        float fx = bx + pad;
        String allLbl = I18nClient.tr("Все", "All") + " (" + tm.getAllThemes().size() + ")";
        fx += drawSmallFilterChip(r, allLbl, fx, curY, selectedThemeGroup == null, mx, my, by, theme,
                () -> selectedThemeGroup = null) + 5.0f;

        for (ClientTheme.Group grp : ClientTheme.Group.values()) {
            List<ClientTheme> grpList = tm.byGroup(grp);
            if (grp == ClientTheme.Group.CUSTOM && grpList.isEmpty()) continue;
            float chipW = r.measureText(med, grp.label(), 10.5f) + 16.0f;
            if (fx + chipW > bx + pad + gridAreaW) {
                fx = bx + pad;
                curY += 25.0f;
            }
            final ClientTheme.Group gTarget = grp;
            fx += drawSmallFilterChip(r, grp.label(), fx, curY, selectedThemeGroup == grp, mx, my, by, theme,
                    () -> selectedThemeGroup = gTarget) + 5.0f;
        }
        curY += 32.0f;

        List<ClientTheme> visibleThemes = tm.byGroup(selectedThemeGroup);
        int cols = (gridAreaW >= 470.0f) ? 3 : 2;
        float gap = 9.0f;
        float swatchW = (gridAreaW - gap * (cols - 1)) / cols;
        float swatchH = 60.0f;

        for (int i = 0; i < visibleThemes.size(); i++) {
            ClientTheme ct = visibleThemes.get(i);
            int col = i % cols;
            int row = i / cols;
            float sx = bx + pad + col * (swatchW + gap);
            float sy = curY + row * (swatchH + gap);

            if (sy + swatchH >= by - 10.0f && sy <= by + bh + 10.0f) {
                boolean isSel = ct.id().equals(theme.id());
                boolean isHov = inRect(mx, my, sx, sy, swatchW, swatchH) && my >= by && my <= by + bh;

                int brd = isSel ? ct.accent1()
                        : ColorUtil.withAlphaF(ct.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, isHov ? 0.28f : 0.12f);
                r.drawRoundedRectBorder(sx, sy, swatchW, swatchH, 10.0f,
                        ColorUtil.withAlphaF(ct.surfaceBase(), 0.94f), brd, isSel ? 1.6f : 1.0f);

                // Deeper header preview strip with dual accent bar
                r.drawRoundedRectRadii(sx + 1.0f, sy + 1.0f, swatchW - 2.0f, 19.0f, 9.0f, 9.0f, 0.0f, 0.0f,
                        ColorUtil.withAlphaF(ct.headerTone(), 0.96f), 0, 0.0f);
                r.drawRoundedRect(sx + 9.0f, sy + 9.5f, swatchW * 0.28f, 2.2f, 1.1f, ct.accent1());
                r.drawRoundedRect(sx + 9.0f + swatchW * 0.24f, sy + 9.5f, swatchW * 0.22f, 2.2f, 1.1f, ct.accent2());

                if (isSel) {
                    r.drawIcon(SpriteAtlas.Icon.CHECK, sx + swatchW - 18.0f, sy + 5.0f, 11.0f, ct.accent1());
                } else {
                    r.drawCircle(sx + swatchW - 18.0f, sy + 10.5f, 3.2f, ct.accent1());
                    r.drawCircle(sx + swatchW - 10.0f, sy + 10.5f, 3.2f, ct.accent2());
                }

                r.drawTruncatedText(med, ct.displayName(), sx + 9.0f, sy + 26.0f, 11.5f, swatchW - 18.0f, ct.textPrimary());
                r.drawText(reg, ct.group().label(), sx + 9.0f, sy + 42.0f, 9.5f, ct.textMuted());

                if (my >= by && my <= by + bh) {
                    final ClientTheme pick = ct;
                    registerHit(sx, sy, swatchW, swatchH, 1, () -> {
                        tm.setActiveTheme(pick);
                        Aquamarine2Client.INSTANCE.configs().saveActive();
                    });
                    if (ct.isCustom()) {
                        registerHit(sx, sy, swatchW, swatchH, 2, () -> {
                            tm.deleteCustomTheme(pick);
                            Aquamarine2Client.INSTANCE.configs().saveActive();
                        });
                    }
                }
            }
        }

        int totalRows = (visibleThemes.size() + cols - 1) / cols;
        float gridBottom = (curY + scrollSmooth - by) + totalRows * (swatchH + gap) + 16.0f;
        maxScroll = Math.max(0.0f, gridBottom - bh);

        // --- RIGHT: Fixed Studio Inspector Panel ---
        float ix = bx + bw - pad - inspectorW;
        float iy = by + 12.0f;
        float ih = bh - 24.0f;

        r.drawRoundedRectBorder(ix, iy, inspectorW, ih, 12.0f,
                ColorUtil.withAlphaF(theme.cardSurface(), 0.86f),
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity), 1.0f);

        // 3 Studio Sub-tabs: Shadow | Waves & Glass | Custom Theme
        String[] studioTabs = {
                I18nClient.tr("Тени", "Shadow"),
                I18nClient.tr("Волны/Blur", "Waves/Blur"),
                I18nClient.tr("Своя тема", "Custom")
        };
        float tabW = (inspectorW - 16.0f) / 3.0f;
        for (int t = 0; t < 3; t++) {
            float tx = ix + 8.0f + t * tabW;
            boolean sel = (themeStudioTab == t);
            r.drawRoundedRect(tx, iy + 8.0f, tabW - 2.0f, 24.0f, 7.0f,
                    sel ? ColorUtil.withAlphaF(theme.accent1(), 0.22f) : 0x00000000);
            r.drawCenteredText(med, studioTabs[t], tx + (tabW - 2.0f) * 0.5f, iy + 13.5f, 10.5f,
                    sel ? theme.accent1() : theme.textSecondary());
            final int tabIdx = t;
            registerHit(tx, iy + 8.0f, tabW - 2.0f, 24.0f, 1, () -> {
                themeStudioTab = tabIdx;
                expandedColorId = null;
            });
        }

        float sy = iy + 40.0f;
        float swInner = inspectorW - 24.0f;
        float sxInner = ix + 12.0f;

        if (themeStudioTab == 0) {
            // SOFT SHADOW SETTINGS
            sy += drawInspectorToggle(r, I18nClient.tr("Мягкая тень", "Soft Drop Shadow"),
                    style.shadowEnabled, sxInner, sy, swInner, theme, v -> style.shadowEnabled = v);
            sy += drawInspectorSlider(r, I18nClient.tr("Размытие тени", "Shadow Blur"),
                    style.shadowBlur, 2.0f, 42.0f, "%.0f px", sxInner, sy, swInner, mx, my, theme,
                    v -> style.shadowBlur = v);
            sy += drawInspectorSlider(r, I18nClient.tr("Расширение (Spread)", "Shadow Spread"),
                    style.shadowSpread, -6.0f, 12.0f, "%+.1f px", sxInner, sy, swInner, mx, my, theme,
                    v -> style.shadowSpread = v);
            sy += drawInspectorSlider(r, I18nClient.tr("Плотность тени", "Shadow Opacity"),
                    style.shadowOpacity * 100.0f, 0.0f, 90.0f, "%.0f%%", sxInner, sy, swInner, mx, my, theme,
                    v -> style.shadowOpacity = v / 100.0f);
            sy += drawInspectorSlider(r, I18nClient.tr("Смещение Y", "Vertical Offset"),
                    style.shadowOffsetY, 0.0f, 18.0f, "%.1f px", sxInner, sy, swInner, mx, my, theme,
                    v -> style.shadowOffsetY = v);

            // Shadow Tint Mode selector
            r.drawText(med, I18nClient.tr("Оттенок тени", "Shadow Tint"), sxInner, sy + 4.0f, 11.0f, theme.textSecondary());
            String modeStr = style.shadowTintMode.label();
            float mw = r.measureText(med, modeStr, 10.5f) + 18.0f;
            r.drawRoundedRect(sxInner + swInner - mw, sy + 1.0f, mw, 20.0f, 6.0f,
                    ColorUtil.withAlphaF(theme.accent1(), 0.16f));
            r.drawCenteredText(med, modeStr, sxInner + swInner - mw * 0.5f, sy + 4.5f, 10.5f, theme.accent1());
            registerHit(sxInner + swInner - mw, sy + 1.0f, mw, 20.0f, 1, () -> {
                VisualStyleSettings.ShadowTintMode[] vals = VisualStyleSettings.ShadowTintMode.values();
                style.shadowTintMode = vals[(style.shadowTintMode.ordinal() + 1) % vals.length];
                Aquamarine2Client.INSTANCE.configs().saveActive();
            });
            sy += 28.0f;

            if (style.shadowTintMode == VisualStyleSettings.ShadowTintMode.CUSTOM) {
                sy += drawCustomColorSwatchRow(r, "shadow_col", I18nClient.tr("Цвет тени", "Custom Tint"),
                        style.customShadowColor, sxInner, sy, swInner, mx, my, theme,
                        col -> style.customShadowColor = col);
            }

            // Reset style button
            drawActionButton(r, I18nClient.tr("Сбросить стиль по умолчанию", "Reset Visual Defaults"),
                    sxInner, iy + ih - 32.0f, swInner, 24.0f, false, mx, my, theme, () -> {
                        style.resetDefaults();
                        Aquamarine2Client.INSTANCE.configs().saveActive();
                    });

        } else if (themeStudioTab == 1) {
            // NEON WAVES & FROSTED GLASS SETTINGS
            sy += drawInspectorToggle(r, I18nClient.tr("Размытие мира (Blur)", "Frosted World Blur"),
                    style.blurEnabled, sxInner, sy, swInner, theme, v -> style.blurEnabled = v);
            sy += drawInspectorSlider(r, I18nClient.tr("Сила Blur", "Blur Radius"),
                    style.blurRadius, 1.0f, 12.0f, "%.1f", sxInner, sy, swInner, mx, my, theme,
                    v -> style.blurRadius = v);
            sy += drawInspectorSlider(r, I18nClient.tr("Тонировка шапки", "Header Tone Depth"),
                    style.headerToneExtra * 100.0f, 0.0f, 35.0f, "+%.0f%%", sxInner, sy, swInner, mx, my, theme,
                    v -> style.headerToneExtra = v / 100.0f);
            sy += drawInspectorSlider(r, I18nClient.tr("Прозрачность стекла", "Glass Opacity"),
                    style.glassOpacity * 100.0f, 45.0f, 98.0f, "%.0f%%", sxInner, sy, swInner, mx, my, theme,
                    v -> style.glassOpacity = v / 100.0f);

            sy += drawInspectorToggle(r, I18nClient.tr("Неоновые волны", "Unfilled Neon Waves"),
                    style.wavesEnabled, sxInner, sy, swInner, theme, v -> style.wavesEnabled = v);
            sy += drawInspectorSlider(r, I18nClient.tr("Яркость волн", "Wave Intensity"),
                    style.waveIntensity * 100.0f, 15.0f, 130.0f, "%.0f%%", sxInner, sy, swInner, mx, my, theme,
                    v -> style.waveIntensity = v / 100.0f);
            sy += drawInspectorSlider(r, I18nClient.tr("Скорость волн", "Wave Speed"),
                    style.waveSpeed, 0.0f, 2.5f, "%.2fx", sxInner, sy, swInner, mx, my, theme,
                    v -> style.waveSpeed = v);
            sy += drawInspectorSlider(r, I18nClient.tr("Свечение док-иконок", "Dock Icon Glow"),
                    style.dockGlowStrength * 100.0f, 0.0f, 150.0f, "%.0f%%", sxInner, sy, swInner, mx, my, theme,
                    v -> style.dockGlowStrength = v / 100.0f);
            sy += drawInspectorToggle(r, I18nClient.tr("Волны на HUD", "Waves on HUD Headers"),
                    style.wavesOnHud, sxInner, sy, swInner, theme, v -> style.wavesOnHud = v);

        } else {
            // CUSTOM THEME BUILDER
            r.drawText(med, I18nClient.tr("Название темы", "Theme Name"), sxInner, sy + 2.0f, 10.5f, theme.textMuted());
            sy += 15.0f;
            boolean focusName = "theme_name".equals(activeTextFieldId);
            r.drawRoundedRectBorder(sxInner, sy, swInner, 22.0f, 6.0f,
                    ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, focusName ? 0.12f : 0.06f),
                    focusName ? theme.accent1() : 0, 1.0f);
            String cur = (focusName && ((System.currentTimeMillis() / 500L) % 2L == 0L)) ? "|" : "";
            r.drawTruncatedText(med, customThemeName + cur, sxInner + 8.0f, sy + 4.5f, 11.0f, swInner - 16.0f, theme.textPrimary());
            registerHit(sxInner, sy, swInner, 22.0f, 1, () -> {
                clearTextFocus();
                activeTextFieldId = "theme_name";
            });
            sy += 28.0f;

            sy += drawInspectorToggle(r, I18nClient.tr("Светлая база", "Light Surface Mode"),
                    customThemeLight, sxInner, sy, swInner, theme, v -> customThemeLight = v);
            sy += drawCustomColorSwatchRow(r, "ct_acc1", I18nClient.tr("Акцент 1 (Волна)", "Primary Accent"),
                    customAccent1, sxInner, sy, swInner, mx, my, theme, c -> customAccent1 = c);
            sy += drawCustomColorSwatchRow(r, "ct_acc2", I18nClient.tr("Акцент 2 (Волна)", "Secondary Accent"),
                    customAccent2, sxInner, sy, swInner, mx, my, theme, c -> customAccent2 = c);
            if (expandedColorId == null) {
                sy += drawCustomColorSwatchRow(r, "ct_surf", I18nClient.tr("Фон панели", "Panel Surface"),
                        customSurface, sxInner, sy, swInner, mx, my, theme, c -> customSurface = c);
                sy += drawCustomColorSwatchRow(r, "ct_head", I18nClient.tr("Тон шапки", "Header Tone"),
                        customHeader, sxInner, sy, swInner, mx, my, theme, c -> customHeader = c);
                sy += drawCustomColorSwatchRow(r, "ct_text", I18nClient.tr("Основной текст", "Primary Text"),
                        customText, sxInner, sy, swInner, mx, my, theme, c -> customText = c);
            }

            float btnY = iy + ih - 60.0f;
            drawActionButton(r, I18nClient.tr("Взять цвета текущей", "Copy Current Theme"),
                    sxInner, btnY, swInner, 22.0f, false, mx, my, theme, () -> {
                        customThemeLight = theme.isLight();
                        customSurface = theme.surfaceBase();
                        customHeader = theme.headerTone();
                        customCard = theme.cardSurface();
                        customAccent1 = theme.accent1();
                        customAccent2 = theme.accent2();
                        customText = theme.textPrimary();
                    });

            drawActionButton(r, I18nClient.tr("Сохранить свою тему", "Save Custom Theme"),
                    sxInner, btnY + 26.0f, swInner, 24.0f, true, mx, my, theme, () -> {
                        String id = "custom_" + customThemeName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9а-яё]+", "_");
                        if (id.length() < 8) id = "custom_" + (System.currentTimeMillis() % 10000);
                        int hoverCard = ColorUtil.lerp(customCard, customThemeLight ? 0xFF000000 : 0xFFFFFFFF, 0.05f);
                        int secTxt = ColorUtil.lerp(customText, customSurface, 0.32f);
                        int mutTxt = ColorUtil.lerp(customText, customSurface, 0.54f);
                        int borderHair = customThemeLight ? ColorUtil.argb(32, 15, 23, 32) : ColorUtil.argb(28, 255, 255, 255);
                        ClientTheme created = new ClientTheme(
                                id, customThemeName.isBlank() ? "Custom Theme" : customThemeName.trim(),
                                customThemeName.isBlank() ? "Custom Theme" : customThemeName.trim(),
                                ClientTheme.Group.CUSTOM,
                                customAccent1, customAccent2,
                                customSurface, customHeader, customCard, hoverCard,
                                customText, secTxt, mutTxt, borderHair,
                                customThemeLight, true
                        );
                        tm.saveCustomTheme(created);
                        Aquamarine2Client.INSTANCE.configs().saveActive();
                        NotificationManager.INSTANCE.pushInfo(
                                I18nClient.tr("Темы", "Themes"),
                                I18nClient.tr("Сохранена тема: ", "Saved theme: ") + created.displayName()
                        );
                    });
        }
    }

    // ==================== HUD MANAGEMENT PAGE ====================

    private void renderHudPage(
            RenderEngine r, float bx, float by, float bw, float bh,
            float mx, float my, ClientTheme theme, VisualStyleSettings style, float dt
    ) {
        FontAtlas semi = r.fonts().semiBold();
        FontAtlas med = r.fonts().medium();
        FontAtlas reg = r.fonts().regular();

        float pad = 16.0f;
        float curY = by + 12.0f - scrollSmooth;

        // Top Action Banner: Open Interactive HUD Editor + Global HUD Toggle + Reset Positions
        float bannerH = 44.0f;
        r.drawRoundedRectBorder(bx + pad, curY, bw - pad * 2.0f, bannerH, 11.0f,
                ColorUtil.withAlphaF(theme.headerTone(), 0.78f),
                ColorUtil.withAlphaF(theme.accent1(), 0.30f), 1.0f);

        r.drawIcon(SpriteAtlas.Icon.HUD, bx + pad + 14.0f, curY + 14.0f, 16.0f, theme.accent1());
        r.drawText(semi, I18nClient.tr("Интерактивный HUD клиента", "Client HUD Overlay"),
                bx + pad + 38.0f, curY + 8.0f, 13.0f, theme.textPrimary());
        r.drawText(reg, I18nClient.tr("Перетаскивайте элементы мышью, меняйте масштаб колесом и включайте нужные блоки",
                "Drag widgets freely, scroll to scale, and customize active telemetry cards"),
                bx + pad + 38.0f, curY + 24.5f, 10.5f, theme.textMuted());

        float editBtnW = 148.0f;
        float editBtnX = bx + bw - pad - editBtnW - 10.0f;
        drawActionButton(r, I18nClient.tr("Редактор позиций", "Edit Layout"),
                editBtnX, curY + 9.0f, editBtnW, 26.0f, true, mx, my, theme, () -> {
                    if (client != null) client.setScreen(new HudEditorScreen());
                });

        curY += bannerH + 12.0f;

        // 2-Column Grid of all 13 HUD Widgets with Enable Toggle, Scale Slider, and Per-Widget Settings
        List<HudWidget> widgets = Aquamarine2Client.INSTANCE.hud().all();
        int cols = (bw >= 920.0f) ? 3 : 2;
        float gap = 12.0f;
        float cardW = (bw - pad * 2.0f - gap * (cols - 1)) / cols;
        float[] colY = new float[cols];
        for (int c = 0; c < cols; c++) colY[c] = curY;

        for (HudWidget w : widgets) {
            int bestCol = 0;
            for (int c = 1; c < cols; c++) if (colY[c] < colY[bestCol]) bestCol = c;
            float cx = bx + pad + bestCol * (cardW + gap);
            float cy = colY[bestCol];

            w.toggleAnim = Anim.damp(w.toggleAnim, w.isEnabled() ? 1.0f : 0.0f, 16.0f, dt);

            float cardH = 74.0f + w.settings().size() * 24.0f;
            if (cy + cardH >= by - 15.0f && cy <= by + bh + 15.0f) {
                r.drawRoundedRectBorder(cx, cy, cardW, cardH, 11.0f,
                        ColorUtil.withAlphaF(theme.cardSurface(), 0.85f),
                        ColorUtil.lerp(
                                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity),
                                ColorUtil.withAlphaF(theme.accent1(), 0.45f),
                                w.toggleAnim
                        ), 1.0f);

                r.drawIcon(w.icon(), cx + 12.0f, cy + 12.0f, 14.0f, theme.accent1());
                r.drawText(med, w.name(), cx + 32.0f, cy + 10.5f, 12.5f, theme.textPrimary());
                drawToggleSwitch(r, cx + cardW - 42.0f, cy + 11.0f, 30.0f, 16.0f, w.toggleAnim, theme);

                if (my >= by && my <= by + bh) {
                    registerHit(cx, cy, cardW, 34.0f, 1, () -> {
                        w.toggle();
                        Aquamarine2Client.INSTANCE.configs().saveActive();
                    });
                }

                r.drawTruncatedText(reg, w.description(), cx + 12.0f, cy + 31.0f, 10.5f, cardW - 24.0f, theme.textMuted());

                // Scale slider
                float sy = cy + 48.0f;
                drawInspectorSlider(r, I18nClient.tr("Масштаб", "Scale"),
                        w.scale() * 100.0f, 60.0f, 160.0f, "%.0f%%", cx + 12.0f, sy - 4.0f, cardW - 24.0f, mx, my, theme,
                        val -> w.setScale(val / 100.0f));
                sy += 24.0f;

                for (Setting<?> s : w.settings()) {
                    sy += renderSettingControl(r, "hud_" + w.id(), s, cx + 12.0f, sy, cardW - 24.0f,
                            mx, my, by, by + bh, theme, dt);
                }
            }
            colY[bestCol] += cardH + 10.0f;
        }

        float tallest = curY;
        for (float v : colY) if (v > tallest) tallest = v;
        maxScroll = Math.max(0.0f, (tallest + scrollSmooth - by) + 12.0f - bh);
    }

    // ==================== CONFIGS PROFILE PAGE ====================

    private void renderConfigsPage(
            RenderEngine r, float bx, float by, float bw, float bh,
            float mx, float my, ClientTheme theme, VisualStyleSettings style
    ) {
        FontAtlas semi = r.fonts().semiBold();
        FontAtlas med = r.fonts().medium();
        FontAtlas mono = r.fonts().mono();

        var cfg = Aquamarine2Client.INSTANCE.configs();
        float pad = 16.0f;
        float curY = by + 14.0f - scrollSmooth;

        // Create / Save Profile Row + Clipboard Share Buttons
        r.drawRoundedRectBorder(bx + pad, curY, bw - pad * 2.0f, 52.0f, 11.0f,
                ColorUtil.withAlphaF(theme.cardSurface(), 0.86f),
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity), 1.0f);

        float inputW = 210.0f;
        boolean focusCfg = "config_name".equals(activeTextFieldId);
        r.drawRoundedRectBorder(bx + pad + 12.0f, curY + 13.0f, inputW, 26.0f, 7.0f,
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, focusCfg ? 0.12f : 0.06f),
                focusCfg ? theme.accent1() : 0, 1.0f);
        String cur = (focusCfg && ((System.currentTimeMillis() / 500L) % 2L == 0L)) ? "|" : "";
        r.drawTruncatedText(med, configInputName + cur, bx + pad + 20.0f, curY + 18.5f, 11.5f, inputW - 16.0f, theme.textPrimary());
        registerHit(bx + pad + 12.0f, curY + 13.0f, inputW, 26.0f, 1, () -> {
            clearTextFocus();
            activeTextFieldId = "config_name";
        });

        drawActionButton(r, I18nClient.tr("Сохранить профиль", "Save Profile"),
                bx + pad + 230.0f, curY + 13.0f, 134.0f, 26.0f, true, mx, my, theme, () -> {
                    cfg.saveProfile(configInputName);
                    NotificationManager.INSTANCE.pushInfo(
                            I18nClient.tr("Конфиги", "Configs"),
                            I18nClient.tr("Профиль сохранён: ", "Saved profile: ") + cfg.currentProfileName()
                    );
                });

        // Clipboard Export / Import
        drawActionButton(r, I18nClient.tr("Экспорт в буфер", "Copy Code"),
                bx + bw - pad - 246.0f, curY + 13.0f, 114.0f, 26.0f, false, mx, my, theme, () -> {
                    String code = cfg.exportShareCode();
                    if (client != null && !code.isEmpty()) {
                        client.keyboard.setClipboard(code);
                        NotificationManager.INSTANCE.pushInfo(
                                I18nClient.tr("Конфиги", "Configs"),
                                I18nClient.tr("Код скопирован в буфер обмена", "Share code copied to clipboard")
                        );
                    }
                });

        drawActionButton(r, I18nClient.tr("Импорт из буфера", "Paste Code"),
                bx + bw - pad - 124.0f, curY + 13.0f, 112.0f, 26.0f, false, mx, my, theme, () -> {
                    if (client != null) {
                        boolean ok = cfg.importShareCode(client.keyboard.getClipboard());
                        NotificationManager.INSTANCE.pushInfo(
                                I18nClient.tr("Конфиги", "Configs"),
                                ok ? I18nClient.tr("Конфиг импортирован", "Imported share code")
                                        : I18nClient.tr("Неверный код в буфере", "Invalid clipboard code")
                        );
                    }
                });

        curY += 66.0f;

        // Saved Profiles List
        List<String> profiles = cfg.listProfiles();
        for (String prof : profiles) {
            boolean isCurrent = prof.equalsIgnoreCase(cfg.currentProfileName());
            r.drawRoundedRectBorder(bx + pad, curY, bw - pad * 2.0f, 40.0f, 10.0f,
                    ColorUtil.withAlphaF(theme.cardSurface(), 0.82f),
                    isCurrent ? ColorUtil.withAlphaF(theme.accent1(), 0.55f)
                            : ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity), 1.0f);

            r.drawIcon(SpriteAtlas.Icon.CONFIGS, bx + pad + 13.0f, curY + 13.0f, 14.0f,
                    isCurrent ? theme.accent1() : theme.textMuted());
            r.drawText(semi, prof, bx + pad + 35.0f, curY + 12.5f, 12.5f, theme.textPrimary());
            if (isCurrent) {
                r.drawText(mono, I18nClient.tr("АКТИВЕН", "ACTIVE"),
                        bx + pad + 44.0f + r.measureText(semi, prof, 12.5f), curY + 14.0f, 9.5f, theme.accent1());
            }

            float actX = bx + bw - pad - 224.0f;
            drawActionButton(r, I18nClient.tr("Загрузить", "Load"), actX, curY + 8.0f, 76.0f, 24.0f, true, mx, my, theme, () -> {
                if (cfg.loadProfile(prof)) {
                    configInputName = prof;
                    NotificationManager.INSTANCE.pushInfo(I18nClient.tr("Конфиги", "Configs"),
                            I18nClient.tr("Загружен: ", "Loaded: ") + prof);
                }
            });
            drawActionButton(r, I18nClient.tr("Обновить", "Save"), actX + 82.0f, curY + 8.0f, 72.0f, 24.0f, false, mx, my, theme, () -> {
                cfg.saveProfile(prof);
                NotificationManager.INSTANCE.pushInfo(I18nClient.tr("Конфиги", "Configs"),
                        I18nClient.tr("Обновлён: ", "Updated: ") + prof);
            });
            if (!"default".equalsIgnoreCase(prof)) {
                drawActionButton(r, I18nClient.tr("Удалить", "Delete"), actX + 160.0f, curY + 8.0f, 56.0f, 24.0f, false, mx, my, theme,
                        () -> cfg.deleteProfile(prof));
            }
            curY += 46.0f;
        }

        maxScroll = Math.max(0.0f, (curY + scrollSmooth - by) + 10.0f - bh);
    }

    // ==================== CLIENT SETTINGS & FRIENDS PAGE ====================

    private void renderSettingsPage(
            RenderEngine r, float bx, float by, float bw, float bh,
            float mx, float my, ClientTheme theme, VisualStyleSettings style
    ) {
        FontAtlas semi = r.fonts().semiBold();
        FontAtlas med = r.fonts().medium();
        FontAtlas mono = r.fonts().mono();

        float pad = 16.0f;
        float colGap = 14.0f;
        float colW = (bw - pad * 2.0f - colGap) * 0.5f;
        float leftX = bx + pad;
        float rightX = leftX + colW + colGap;
        float ly = by + 14.0f - scrollSmooth;
        float ry = ly;

        // --- LEFT CARD: Typography, Language & Interface ---
        float leftCardH = 264.0f;
        r.drawRoundedRectBorder(leftX, ly, colW, leftCardH, 12.0f,
                ColorUtil.withAlphaF(theme.cardSurface(), 0.86f),
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity), 1.0f);
        r.drawText(semi, I18nClient.tr("Интерфейс и типографика", "Interface & Typography"),
                leftX + 14.0f, ly + 12.0f, 13.0f, theme.textPrimary());

        float iy = ly + 38.0f;
        float iw = colW - 28.0f;
        float ix = leftX + 14.0f;

        // Primary Font Family Switcher (Onest / Golos Text)
        r.drawText(med, I18nClient.tr("Основной шрифт", "Primary UI Font"), ix, iy + 3.0f, 11.5f, theme.textSecondary());
        String fLabel = r.fonts().getActiveFamily().displayName();
        float fw = r.measureText(med, fLabel, 11.0f) + 20.0f;
        r.drawRoundedRect(ix + iw - fw, iy, fw, 21.0f, 6.5f, ColorUtil.withAlphaF(theme.accent1(), 0.18f));
        r.drawCenteredText(med, fLabel, ix + iw - fw * 0.5f, iy + 3.5f, 11.0f, theme.accent1());
        registerHit(ix + iw - fw, iy, fw, 21.0f, 1, () -> {
            FontManager.PrimaryFamily next = (r.fonts().getActiveFamily() == FontManager.PrimaryFamily.ONEST)
                    ? FontManager.PrimaryFamily.GOLOS
                    : FontManager.PrimaryFamily.ONEST;
            r.fonts().setActiveFamily(next);
            Aquamarine2Client.INSTANCE.configs().saveActive();
        });
        iy += 28.0f;

        // Language Switcher
        r.drawText(med, I18nClient.tr("Язык клиента", "Client Language"), ix, iy + 3.0f, 11.5f, theme.textSecondary());
        String lLabel = I18nClient.isRussian() ? "Русский (RU)" : "English (EN)";
        float lw = r.measureText(med, lLabel, 11.0f) + 20.0f;
        r.drawRoundedRect(ix + iw - lw, iy, lw, 21.0f, 6.5f,
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.08f));
        r.drawCenteredText(med, lLabel, ix + iw - lw * 0.5f, iy + 3.5f, 11.0f, theme.textPrimary());
        registerHit(ix + iw - lw, iy, lw, 21.0f, 1, () -> {
            I18nClient.toggleLang();
            Aquamarine2Client.INSTANCE.configs().saveActive();
        });
        iy += 30.0f;

        iy += drawInspectorSlider(r, I18nClient.tr("Масштаб ClickGUI", "ClickGUI Scale"),
                style.guiScale * 100.0f, 85.0f, 120.0f, "%.0f%%", ix, iy, iw, mx, my, theme,
                v -> style.guiScale = v / 100.0f);
        iy += drawInspectorSlider(r, I18nClient.tr("Размер шрифта", "Font Size Offset"),
                r.fonts().getSizeOffset(), -1.5f, 2.0f, "%+.1f pt", ix, iy, iw, mx, my, theme,
                v -> r.fonts().setSizeOffset(v));
        iy += drawInspectorSlider(r, I18nClient.tr("Скорость анимаций", "Animation Speed"),
                Anim.getGlobalSpeedMultiplier(), 0.4f, 2.0f, "%.2fx", ix, iy, iw, mx, my, theme,
                Anim::setGlobalSpeedMultiplier);
        iy += drawInspectorToggle(r, I18nClient.tr("Авто-выравнивание по центру", "Auto-Center Window"),
                style.autoCenterWindow, ix, iy, iw, theme, v -> style.autoCenterWindow = v);
        drawInspectorToggle(r, I18nClient.tr("Уведомления модулей", "Toast Notifications"),
                NotificationManager.INSTANCE.isEnabled(), ix, iy, iw, theme, NotificationManager.INSTANCE::setEnabled);

        // --- RIGHT CARD: Friends Manager ---
        List<String> friends = new ArrayList<>(FriendManager.getFriends());
        float rightCardH = Math.max(264.0f, 94.0f + friends.size() * 28.0f);
        r.drawRoundedRectBorder(rightX, ry, colW, rightCardH, 12.0f,
                ColorUtil.withAlphaF(theme.cardSurface(), 0.86f),
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, style.borderOpacity), 1.0f);
        r.drawText(semi, I18nClient.tr("Список друзей (ESP / TriggerBot)", "Friends List (ESP / TriggerBot)"),
                rightX + 14.0f, ry + 12.0f, 13.0f, theme.textPrimary());

        float fInputW = colW - 108.0f;
        boolean focusFr = "friend_name".equals(activeTextFieldId);
        r.drawRoundedRectBorder(rightX + 14.0f, ry + 36.0f, fInputW, 24.0f, 6.5f,
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, focusFr ? 0.12f : 0.06f),
                focusFr ? theme.accent1() : 0, 1.0f);
        String fCur = (focusFr && ((System.currentTimeMillis() / 500L) % 2L == 0L)) ? "|" : "";
        String shownFr = friendInputName.isEmpty() && !focusFr
                ? I18nClient.tr("Никнейм игрока...", "Player name...")
                : (friendInputName + fCur);
        r.drawTruncatedText(med, shownFr, rightX + 22.0f, ry + 40.5f, 11.0f, fInputW - 16.0f,
                (friendInputName.isEmpty() && !focusFr) ? theme.textMuted() : theme.textPrimary());
        registerHit(rightX + 14.0f, ry + 36.0f, fInputW, 24.0f, 1, () -> {
            clearTextFocus();
            activeTextFieldId = "friend_name";
        });

        drawActionButton(r, I18nClient.tr("Добавить", "Add"),
                rightX + colW - 88.0f, ry + 36.0f, 74.0f, 24.0f, true, mx, my, theme, () -> {
                    if (!friendInputName.isBlank()) {
                        FriendManager.add(friendInputName.trim());
                        friendInputName = "";
                    }
                });

        float fy = ry + 68.0f;
        if (friends.isEmpty()) {
            r.drawText(med, I18nClient.tr("Друзья не добавлены (СКМ по игроку в мире)", "No friends yet (Middle-Click Friend module)"),
                    rightX + 14.0f, fy + 8.0f, 10.5f, theme.textMuted());
        } else {
            for (String fn : friends) {
                r.drawRoundedRect(rightX + 14.0f, fy, colW - 28.0f, 24.0f, 6.0f,
                        ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.05f));
                r.drawText(mono, fn, rightX + 22.0f, fy + 5.0f, 11.0f, theme.textPrimary());
                r.drawIcon(SpriteAtlas.Icon.CLOSE, rightX + colW - 30.0f, fy + 6.5f, 11.0f, theme.textMuted());
                final String remName = fn;
                registerHit(rightX + colW - 36.0f, fy, 22.0f, 24.0f, 1, () -> FriendManager.remove(remName));
                fy += 28.0f;
            }
        }

        maxScroll = Math.max(0.0f, Math.max(leftCardH, rightCardH) + 28.0f - bh);
    }

    // ==================== REUSABLE COMPACT UI WIDGETS ====================

    private void drawToggleSwitch(RenderEngine r, float x, float y, float w, float h, float anim, ClientTheme theme) {
        int offTrack = ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.14f);
        int onTrack = ColorUtil.withAlphaF(theme.accent1(), 0.88f);
        r.drawRoundedRect(x, y, w, h, h * 0.5f, ColorUtil.lerp(offTrack, onTrack, anim));

        float knobR = (h - 4.0f) * 0.5f;
        float knobX = x + 2.0f + knobR + (w - 4.0f - knobR * 2.0f) * anim;
        int knobCol = ColorUtil.lerp(theme.textSecondary(), theme.isLight() ? 0xFFFFFFFF : 0xFF071015, anim);
        r.drawCircle(knobX, y + h * 0.5f, knobR, knobCol);
    }

    private float drawSmallFilterChip(
            RenderEngine r, String label, float x, float y, boolean selected,
            float mx, float my, float clipTop, ClientTheme theme, Runnable onClick
    ) {
        FontAtlas med = r.fonts().medium();
        float w = r.measureText(med, label, 10.5f) + 16.0f;
        boolean hov = inRect(mx, my, x, y, w, 21.0f) && my >= clipTop;
        int bg = selected ? ColorUtil.withAlphaF(theme.accent1(), 0.22f)
                : ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, hov ? 0.09f : 0.045f);
        r.drawRoundedRectBorder(x, y, w, 21.0f, 10.5f, bg,
                selected ? ColorUtil.withAlphaF(theme.accent1(), 0.65f) : 0, 1.0f);
        r.drawCenteredText(med, label, x + w * 0.5f, y + 4.0f, 10.5f, selected ? theme.accent1() : theme.textSecondary());
        if (my >= clipTop) registerHit(x, y, w, 21.0f, 1, onClick);
        return w;
    }

    private float drawInspectorToggle(
            RenderEngine r, String label, boolean state,
            float x, float y, float w, ClientTheme theme, Consumer<Boolean> setter
    ) {
        r.drawText(r.fonts().medium(), label, x, y + 3.5f, 11.0f, theme.textSecondary());
        drawToggleSwitch(r, x + w - 28.0f, y + 3.0f, 28.0f, 15.0f, state ? 1.0f : 0.0f, theme);
        registerHit(x, y, w, 21.0f, 1, () -> {
            setter.accept(!state);
            Aquamarine2Client.INSTANCE.configs().saveActive();
        });
        return 23.0f;
    }

    private float drawInspectorSlider(
            RenderEngine r, String label, float value, float min, float max, String fmt,
            float x, float y, float w, float mx, float my, ClientTheme theme, Consumer<Float> setter
    ) {
        float frac = Anim.clamp((value - min) / (max - min), 0.0f, 1.0f);
        r.drawText(r.fonts().medium(), label, x, y + 1.5f, 10.5f, theme.textSecondary());
        r.drawRightText(r.fonts().mono(), String.format(Locale.US, fmt, value), x + w, y + 2.0f, 10.0f, theme.accent1());

        float barY = y + 17.5f;
        r.drawRoundedRect(x, barY, w, 4.0f, 2.0f,
                ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, 0.12f));
        r.drawRoundedRect(x, barY, Math.max(4.0f, w * frac), 4.0f, 2.0f, theme.accent1());
        r.drawCircle(x + w * frac, barY + 2.0f, 4.0f, theme.textPrimary());

        registerHit(x - 3.0f, y + 11.0f, w + 6.0f, 16.0f, 1, () -> {
            activeRawSlider = setter;
            activeRawMin = min;
            activeRawMax = max;
            activeSliderX = x;
            activeSliderW = w;
            float f = Anim.clamp((mx - x) / w, 0.0f, 1.0f);
            setter.accept(min + f * (max - min));
        });
        return 27.0f;
    }

    private float drawCustomColorSwatchRow(
            RenderEngine r, String pickerId, String label, int currentColor,
            float x, float y, float w, float mx, float my, ClientTheme theme, Consumer<Integer> setter
    ) {
        boolean open = pickerId.equals(expandedColorId);
        r.drawText(r.fonts().medium(), label, x, y + 3.5f, 11.0f, theme.textSecondary());
        r.drawRoundedRectBorder(x + w - 18.0f, y + 2.5f, 18.0f, 16.0f, 5.0f, currentColor,
                ColorUtil.withAlphaF(0xFFFFFFFF, 0.35f), 1.0f);
        registerHit(x, y, w, 21.0f, 1, () -> {
            if (open) {
                expandedColorId = null;
            } else {
                expandedColorId = pickerId;
                float[] hsv = ColorUtil.argbToHsb(currentColor);
                pickerH = hsv[0]; pickerS = hsv[1]; pickerV = hsv[2]; pickerA = 1.0f;
            }
        });
        if (open) {
            renderInlineHsvPicker(r, x, y + 23.0f, w, false, mx, my, true, theme, null, setter);
            return 120.0f;
        }
        return 22.0f;
    }

    private void drawActionButton(
            RenderEngine r, String label, float x, float y, float w, float h,
            boolean primary, float mx, float my, ClientTheme theme, Runnable action
    ) {
        boolean hov = inRect(mx, my, x, y, w, h);
        int bg = primary
                ? ColorUtil.withAlphaF(theme.accent1(), hov ? 0.94f : 0.80f)
                : ColorUtil.withAlphaF(theme.isLight() ? 0xFF0F1720 : 0xFFFFFFFF, hov ? 0.13f : 0.07f);
        int txtCol = primary ? (theme.isLight() ? 0xFFFFFFFF : 0xFF071014) : theme.textPrimary();
        r.drawRoundedRect(x, y, w, h, 7.0f, bg);
        FontAtlas med = r.fonts().medium();
        r.drawCenteredText(med, label, x + w * 0.5f, y + (h - r.fontHeight(med, 11.0f)) * 0.5f, 11.0f, txtCol);
        registerHit(x, y, w, h, 1, action);
    }

    // ==================== INPUT HANDLING (MOUSE, SCROLL, KEYBOARD) ====================

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float mx = (float) click.x();
        float my = (float) click.y();
        int btn = click.button();
        if (listeningKeybind != null && btn >= 2) {
            listeningKeybind.set(KeyNameUtil.encodeMouseButton(btn));
            listeningKeybind = null;
            Aquamarine2Client.INSTANCE.configs().saveActive();
            return true;
        }
        int mask = (btn == 0) ? 1 : ((btn == 1) ? 2 : 4);

        // Check bottom-right triangle resize grip first
        float openEase = Anim.easeOutCubic(openProgress);
        float wy = curWinY + (1.0f - openEase) * 10.0f;
        if (btn == 0 && mx >= curWinX + curWinW - 20.0f && mx <= curWinX + curWinW + 4.0f
                && my >= wy + curWinH - 20.0f && my <= wy + curWinH + 4.0f) {
            resizingWindow = true;
            resizeStartMx = mx;
            resizeStartMy = my;
            resizeStartW = winW;
            resizeStartH = winH;
            return true;
        }

        // Dispatch registered hit regions (reverse order so topmost overlays win)
        for (int i = hitActions.size() - 1; i >= 0; i--) {
            HitAction ha = hitActions.get(i);
            if ((ha.buttonMask & mask) != 0 && inRect(mx, my, ha.x, ha.y, ha.w, ha.h)) {
                ha.action.run();
                return true;
            }
        }

        clearTextFocus();

        // Dragging top header bar moves window when Auto-Center is disabled (or temporarily offsets)
        if (btn == 0 && inRect(mx, my, curWinX, wy, curWinW, HEADER_H)) {
            Aquamarine2Client.INSTANCE.themes().style().autoCenterWindow = false;
            draggingWindow = true;
            dragWinOffsetX = mx - curWinX;
            dragWinOffsetY = my - curWinY;
            return true;
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        float mx = (float) click.x();
        float my = (float) click.y();

        if (resizingWindow) {
            float uiScale = Anim.clamp(Aquamarine2Client.INSTANCE.themes().style().guiScale, 0.85f, 1.20f);
            boolean autoCenter = Aquamarine2Client.INSTANCE.themes().style().autoCenterWindow;
            float mult = autoCenter ? 2.0f : 1.0f;
            float newW = resizeStartW + ((mx - resizeStartMx) * mult) / uiScale;
            float newH = resizeStartH + ((my - resizeStartMy) * mult) / uiScale;
            setWindowDimensions(newW, newH);
            return true;
        }

        if (draggingWindow) {
            manualWinX = mx - dragWinOffsetX;
            manualWinY = my - dragWinOffsetY;
            // Magnetic center snap when dragged within 10px of screen center
            float centerTargetX = (width - curWinW) * 0.5f;
            float centerTargetY = (height - (curWinH + DOCK_GAP + DOCK_H)) * 0.5f;
            if (Math.abs(manualWinX - centerTargetX) < 10.0f && Math.abs(manualWinY - centerTargetY) < 10.0f) {
                manualWinX = centerTargetX;
                manualWinY = centerTargetY;
                Aquamarine2Client.INSTANCE.themes().style().autoCenterWindow = true;
            }
            return true;
        }

        if (activeNumberSlider != null) {
            activeNumberSlider.setNormalized((mx - activeSliderX) / activeSliderW);
            return true;
        }

        if (activeRawSlider != null) {
            float f = Anim.clamp((mx - activeSliderX) / activeSliderW, 0.0f, 1.0f);
            activeRawSlider.accept(activeRawMin + f * (activeRawMax - activeRawMin));
            return true;
        }

        if (draggingColorComponent >= 0) {
            applyPickerMouse(mx, my);
            return true;
        }

        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        boolean dirty = resizingWindow || draggingWindow || activeNumberSlider != null
                || activeRawSlider != null || draggingColorComponent >= 0;
        resizingWindow = false;
        draggingWindow = false;
        activeNumberSlider = null;
        activeRawSlider = null;
        draggingColorComponent = -1;
        activeColorSetting = null;
        activeCustomColorConsumer = null;
        if (dirty) {
            Aquamarine2Client.INSTANCE.configs().saveActive();
        }
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scrollTarget = Anim.clamp(scrollTarget - (float) verticalAmount * 34.0f, 0.0f, maxScroll);
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.getKeycode();

        // Keybind capture mode
        if (listeningKeybind != null) {
            if (input.isEscape() || key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE) {
                listeningKeybind.unbind();
            } else {
                listeningKeybind.set(key);
            }
            listeningKeybind = null;
            Aquamarine2Client.INSTANCE.configs().saveActive();
            return true;
        }

        // Ctrl+F instant search focus
        if (key == GLFW.GLFW_KEY_F && input.hasCtrlOrCmd()) {
            clearTextFocus();
            searchFocused = true;
            if (!activeCategory.isModulePage()) {
                selectCategory(Category.COMBAT);
            }
            return true;
        }

        // Active text inputs
        if (searchFocused || activeTextFieldId != null || editingStringSetting != null) {
            if (input.isEscape() || input.isEnter()) {
                clearTextFocus();
                Aquamarine2Client.INSTANCE.configs().saveActive();
                return true;
            }
            if (key == GLFW.GLFW_KEY_BACKSPACE) {
                backspaceActiveText();
                return true;
            }
            return true;
        }

        if (input.isEscape()) {
            Aquamarine2Client.INSTANCE.configs().saveActive();
            close();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        String ch = input.asString();
        if (ch == null || ch.isEmpty() || ch.charAt(0) < 32) {
            return false;
        }
        if (searchFocused) {
            if (searchQuery.length() < 42) searchQuery += ch;
            return true;
        }
        if ("theme_name".equals(activeTextFieldId)) {
            if (customThemeName.length() < 26) customThemeName += ch;
            return true;
        }
        if ("config_name".equals(activeTextFieldId)) {
            if (configInputName.length() < 26) configInputName += ch;
            return true;
        }
        if ("friend_name".equals(activeTextFieldId)) {
            if (friendInputName.length() < 20) friendInputName += ch;
            return true;
        }
        if (editingStringSetting != null) {
            editingStringSetting.set(editingStringSetting.get() + ch);
            return true;
        }
        return super.charTyped(input);
    }

    @Override
    public void removed() {
        clearTextFocus();
        Aquamarine2Client.INSTANCE.configs().saveActive();
    }

    private void clearTextFocus() {
        searchFocused = false;
        activeTextFieldId = null;
        editingStringSetting = null;
        listeningKeybind = null;
    }

    private void backspaceActiveText() {
        if (searchFocused && !searchQuery.isEmpty()) {
            searchQuery = searchQuery.substring(0, searchQuery.length() - 1);
        } else if ("theme_name".equals(activeTextFieldId) && !customThemeName.isEmpty()) {
            customThemeName = customThemeName.substring(0, customThemeName.length() - 1);
        } else if ("config_name".equals(activeTextFieldId) && !configInputName.isEmpty()) {
            configInputName = configInputName.substring(0, configInputName.length() - 1);
        } else if ("friend_name".equals(activeTextFieldId) && !friendInputName.isEmpty()) {
            friendInputName = friendInputName.substring(0, friendInputName.length() - 1);
        } else if (editingStringSetting != null && !editingStringSetting.get().isEmpty()) {
            String cur = editingStringSetting.get();
            editingStringSetting.set(cur.substring(0, cur.length() - 1));
        }
    }

    private void registerHit(float x, float y, float w, float h, int buttonMask, Runnable action) {
        hitActions.add(new HitAction(x, y, w, h, buttonMask, action));
    }

    private static boolean inRect(float px, float py, float x, float y, float w, float h) {
        return px >= x && px <= x + w && py >= y && py <= y + h;
    }
}
