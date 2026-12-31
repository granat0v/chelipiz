package zombie.client.ui.menu;

import zombie.client.aqua.TopHud;
import zombie.client.aqua.config.ConfigManager;
import zombie.client.aqua.config.ThemePreset;
import zombie.client.aqua.hud.NotificationManager;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.aqua.GuiSettings;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.ElementGroupSetting;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.KeybindUtil;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.Setting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.aqua.render.BlurRenderer;
import zombie.client.aqua.render.ColorUtil;
import zombie.client.aqua.render.FontManager;
import zombie.client.aqua.render.IconManager;
import zombie.client.aqua.render.MathUtil;
import zombie.client.aqua.render.Render2DEngine;
import zombie.client.i18n.Lang;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.StringSetting;
import zombie.client.account.AccountManager;
import zombie.client.module.impl.Commands;
import zombie.client.module.impl.InterfaceModule;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.ui.theme.Presets;
import zombie.client.ui.theme.ThemeColor;
import zombie.client.ui.theme.ThemeData;
import zombie.client.ui.theme.ThemeManager;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Aquamarine ClickGUI v3 for Minecraft 1.21.11.
 * Compact default dimensions (600x380), triangle-only corner resize, TikTok Display + JetBrains Mono typography,
 * mid-fading gradient borders, Color Picker Copy/Paste, and compact expandable per-element HUD settings.
 */
public final class ClickGuiScreen extends Screen {
    private static ClickGuiScreen instance;

    private static final float OUTER_PAD = 10.0f;
    private static final float SIDEBAR_X = OUTER_PAD;
    private static final float SIDEBAR_Y = OUTER_PAD;
    private static final float SIDEBAR_W = 158.0f;
    private static final float SIDEBAR_PAD = 10.0f;

    private static final float CONTENT_X = SIDEBAR_X + SIDEBAR_W + OUTER_PAD; // 178
    private static final float HEADER_Y = OUTER_PAD;
    private static final float HEADER_H = 36.0f;
    private static final float VIEW_Y = HEADER_Y + HEADER_H + OUTER_PAD;      // 56

    private static final float COL_GAP = 10.0f;
    private static final float CARD_PAD = 10.0f;
    private static final float CARD_GAP = 10.0f;
    private static final float SETTING_GAP = 6.0f;

    private static final float NAV_H = 22.0f;
    private static final float NAV_GAP = 2.0f;

    private Category selectedCategory = Category.VISUALS;

    // ---- our client pages (sidebar block under the categories) ----
    private enum Page {
        INTERFACE("Интерфейс", "sliders_horizontal"),
        THEMES("Темы", "palette"),
        AMBIENCE("Атмосфера", "wind"),
        CONFIGS("Конфиги", "layers"),
        ACCOUNTS("Аккаунты", "user"),
        KEYS("Клавиши", "keyboard");

        final String title;
        final String icon;

        Page(String title, String icon) {
            this.title = title;
            this.icon = icon;
        }
    }

    private Page selectedPage = null;
    private final java.util.Map<Page, Float> pageHoverAnim = new java.util.EnumMap<>(Page.class);
    private float pageScrollTarget = 0.0f;
    private float pageScrollVisual = 0.0f;
    private float pageMaxScroll = 0.0f;

    // ---- text editing (string settings + page inputs) ----
    private enum TextFocus { NONE, STRING, CONFIG_NAME, CONFIG_RENAME, ACCOUNT_NAME, ACCOUNT_SEARCH }
    private TextFocus textFocus = TextFocus.NONE;
    private StringSetting editingString = null;
    private final StringBuilder editBuffer = new StringBuilder();

    // ---- configs page state ----
    private final StringBuilder configNameInput = new StringBuilder();
    private final StringBuilder configRenameInput = new StringBuilder();
    private String configRenameFrom = null;
    private String configMsg = null;
    private long configMsgMs = 0L;

    // ---- accounts page state ----
    private final StringBuilder accountNameInput = new StringBuilder();
    private final StringBuilder accountSearchInput = new StringBuilder();
    private String accountMsg = null;
    private long accountMsgMs = 0L;
    private boolean accountMsgBad = false;
    private String accountConfirmDelete = null;
    private long accountConfirmMs = 0L;

    // ---- configs/themes page transient state ----
    private String configConfirmDelete = null;
    private long configConfirmMs = 0L;
    private boolean configMsgBad = false;
    private String themeConfirmDelete = null;
    private long themeConfirmMs = 0L;

    // ---- ambience page state ----
    private int ambienceOpenLayer = Ambience.LAYER_SKY;
    private final java.util.Map<Integer, Float> ambLayerAnim = new java.util.HashMap<>();
    private static final int[] AMBIENCE_LAYERS = {
            Ambience.LAYER_SKY, Ambience.LAYER_SNOW, Ambience.LAYER_LEAVES, Ambience.LAYER_BLOOD,
            Ambience.LAYER_RAIN, Ambience.LAYER_WET, Ambience.LAYER_LIGHTNING, Ambience.LAYER_PARTICLES,
            Ambience.LAYER_GRADING, Ambience.LAYER_EVENTS,
    };
    private boolean filterOnlyActive = false;
    private String searchQuery = "";
    private boolean searchFocused = false;

    // Smooth page transition & sidebar gliding indicator
    private float pageTransition = 1.0f;
    private float pageTransitionDir = 1.0f;
    private float sidebarIndicatorY = -1.0f;
    private float sidebarIndicatorH = NAV_H;
    private float brandHoverAnim = 0.0f;
    private final long guiCreatedMs = System.currentTimeMillis();

    // Smooth scroll per category
    private final Map<Category, Float> targetScrollByCat = new EnumMap<>(Category.class);
    private final Map<Category, Float> visualScrollByCat = new EnumMap<>(Category.class);
    private float currentMaxScroll = 0.0f;

    // Entrance / exit animation
    private float openProgress = 0.0f;
    private boolean closing = false;
    private long lastFrameNs = 0L;

    // Compact window bounds & triangle-only resize state
    private float winX = -1.0f;
    private float winY = -1.0f;
    private float winW = GuiSettings.DEFAULT_WIN_W;
    private float winH = GuiSettings.DEFAULT_WIN_H;

    private boolean draggingWindow = false;
    private float dragOffsetX = 0.0f;
    private float dragOffsetY = 0.0f;

    private boolean resizingByTriangle = false;
    private float resizeStartMouseX = 0.0f;
    private float resizeStartMouseY = 0.0f;
    private float resizeStartW = 0.0f;
    private float resizeStartH = 0.0f;
    private float resizeGripAnim = 0.0f;

    // Keybind listening states (middle-click module OR ClickGUI BindSetting)
    private Module listeningModule = null;
    private BindSetting listeningKeybindSetting = null;

    // Active interactive control drags
    private NumberSetting activeSlider = null;
    private float activeSliderX = 0.0f;
    private float activeSliderW = 1.0f;

    private ColorSetting activeColorHsb = null;
    private float activePickerX = 0.0f;
    private float activePickerY = 0.0f;
    private float activePickerW = 1.0f;
    private float activePickerH = 1.0f;

    private ColorSetting activeColorHue = null;
    private float activeHueX = 0.0f;
    private float activeHueW = 1.0f;

    private ColorSetting activeColorAlpha = null;
    private float activeAlphaX = 0.0f;
    private float activeAlphaW = 1.0f;

    // Visual feedback for color copy/paste buttons
    private ColorSetting feedbackColorSetting = null;
    private boolean feedbackWasCopy = false;
    private long feedbackTimestampMs = 0L;

    private final List<HitBox> hitBoxes = new ArrayList<>();
    private final Map<Category, Float> navHoverAnim = new EnumMap<>(Category.class);

    private record HitBox(
            float x,
            float y,
            float w,
            float h,
            boolean insideViewport,
            HitAction action
    ) {
        boolean contains(float lx, float ly) {
            return lx >= x && lx <= x + w && ly >= y && ly <= y + h;
        }
    }

    @FunctionalInterface
    private interface HitAction {
        boolean onClick(int button, float lx, float ly);
    }

    private ClickGuiScreen() {
        super(Text.literal(TopHud.CLIENT_NAME));
        for (Category c : Category.values()) {
            targetScrollByCat.put(c, 0.0f);
            visualScrollByCat.put(c, 0.0f);
            navHoverAnim.put(c, 0.0f);
        }
    }

    public static ClickGuiScreen getInstance() {
        if (instance == null) {
            instance = new ClickGuiScreen();
        }
        return instance;
    }

    @Override
    protected void init() {
        closing = false;
        openProgress = GuiSettings.INSTANCE.smoothAnimations.getValue() ? 0.0f : 1.0f;
        lastFrameNs = System.nanoTime();

        try {
            GuiSettings.INSTANCE.clickGuiBind.setKey(
                    ModuleManager.get(zombie.client.module.impl.ClickGui.class).bind().key());
        } catch (IllegalArgumentException ignored) {
        }

        GuiSettings ui = GuiSettings.INSTANCE;
        winW = ui.getWindowWidth();
        winH = ui.getWindowHeight();
        clampWindowDimensions();

        if (ui.rememberPosition.getValue() && ui.getWindowX() >= 0.0f && ui.getWindowY() >= 0.0f) {
            winX = ui.getWindowX();
            winY = ui.getWindowY();
        } else {
            winX = (this.width - winW) * 0.5f;
            winY = (this.height - winH) * 0.5f;
        }
        clampWindowPosition();
        sidebarIndicatorY = -1.0f;
        sidebarIndicatorH = NAV_H;
        resetCardLayoutInitialization();
    }

    /** Modules shown on a category page (or anywhere, while searching), mirroring the original filter. */
    private static List<Module> modulesFor(Category cat, String query, boolean onlyActive) {
        String q = query == null ? "" : query.trim().toLowerCase(java.util.Locale.ROOT);
        List<Module> out = new ArrayList<>();
        for (Module m : ModuleManager.all()) {
            if (m.isSettingsOnly()) {
                continue;
            }
            if (q.isEmpty()) {
                if (m.getCategory() != cat) {
                    continue;
                }
                if (onlyActive && !m.isEnabled()) {
                    continue;
                }
            } else if (!matchesSearch(m, q)) {
                continue;
            }
            out.add(m);
        }
        return out;
    }

    private static boolean matchesSearch(Module m, String q) {
        if (m.getName().toLowerCase(java.util.Locale.ROOT).contains(q)
                || Lang.t(m.getName()).toLowerCase(java.util.Locale.ROOT).contains(q)
                || m.displayDescription().toLowerCase(java.util.Locale.ROOT).contains(q)) {
            return true;
        }
        for (Setting<?> s : m.getSettings()) {
            if (matchesSetting(s, q)) {
                return true;
            }
        }
        return false;
    }

    private static boolean matchesSetting(Setting<?> s, String q) {
        if (s.label().toLowerCase(java.util.Locale.ROOT).contains(q)) {
            return true;
        }
        if (s instanceof zombie.client.module.setting.ElementGroupSetting grp) {
            if (matchesSetting(grp.getToggleSetting(), q)) {
                return true;
            }
            for (Setting<?> sub : grp.getSubSettings()) {
                if (matchesSetting(sub, q)) {
                    return true;
                }
            }
        }
        if (s instanceof MultiSetting multi) {
            for (String opt : multi.options()) {
                if (Lang.t(opt).toLowerCase(java.util.Locale.ROOT).contains(q)) {
                    return true;
                }
            }
        }
        if (s instanceof ModeSetting mode) {
            for (String opt : mode.modes()) {
                if (Lang.t(opt).toLowerCase(java.util.Locale.ROOT).contains(q)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** The holder bind setting is only a view: the ClickGui module bind is what actually opens the screen. */
    private void syncClickGuiBind() {
        try {
            ModuleManager.get(zombie.client.module.impl.ClickGui.class).bind()
                    .set(GuiSettings.INSTANCE.clickGuiBind.getKey());
        } catch (IllegalArgumentException ignored) {
        }
    }

    private void selectPage(Page page) {
        selectedPage = page;
        searchQuery = "";
        searchFocused = false;
        textFocus = TextFocus.NONE;
        editingString = null;
        pageScrollTarget = 0.0f;
        pageScrollVisual = 0.0f;
        pageTransition = GuiSettings.INSTANCE.smoothAnimations.getValue() ? 0.0f : 1.0f;
        if (page == Page.CONFIGS && configNameInput.length() == 0) {
            configNameInput.append(zombie.client.config.ConfigManager.suggestName());
        }
        resetCardLayoutInitialization();
    }

    private void resetCardLayoutInitialization() {
        for (Module m : ModuleManager.all()) {
            m.setLayoutInitialized(false);
        }
    }

    private void triggerPageSwitch(Category nextCategory) {
        if (nextCategory == selectedCategory && selectedPage == null && searchQuery.isEmpty()) {
            return;
        }
        pageTransitionDir = nextCategory.ordinal() >= selectedCategory.ordinal() ? 1.0f : -1.0f;
        selectedCategory = nextCategory;
        selectedPage = null;
        searchQuery = "";
        searchFocused = false;
        pageTransition = GuiSettings.INSTANCE.smoothAnimations.getValue() ? 0.0f : 1.0f;
        resetCardLayoutInitialization();
    }

    public void requestClose() {
        listeningModule = null;
        listeningKeybindSetting = null;
        if (!GuiSettings.INSTANCE.smoothAnimations.getValue()) {
            closeImmediate();
        } else {
            closing = true;
        }
    }

    private void closeImmediate() {
        clearActiveDrags();
        listeningModule = null;
        listeningKeybindSetting = null;
        searchFocused = false;
        saveGeometryAndConfig();
        if (this.client != null) {
            this.client.setScreen(null);
        }
    }

    @Override
    public void close() {
        closeImmediate();
    }

    @Override
    public void removed() {
        clearActiveDrags();
        listeningModule = null;
        listeningKeybindSetting = null;
        saveGeometryAndConfig();
    }

    private void saveGeometryAndConfig() {
        GuiSettings ui = GuiSettings.INSTANCE;
        ui.setWindowWidth(winW);
        ui.setWindowHeight(winH);
        if (ui.rememberPosition.getValue()) {
            ui.setWindowX(winX);
            ui.setWindowY(winY);
        }
        ConfigManager.save();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        // Suppresses vanilla menu blur so our rounded Dual-Gaussian frosted glass stays crisp
    }

    private float minWinW() {
        return Math.min(GuiSettings.MIN_WIN_W, Math.max(400.0f, this.width - 12.0f));
    }

    private float minWinH() {
        return Math.min(GuiSettings.MIN_WIN_H, Math.max(250.0f, this.height - 12.0f));
    }

    private float maxWinW() {
        return Math.max(minWinW(), this.width - 12.0f);
    }

    private float maxWinH() {
        return Math.max(minWinH(), this.height - 12.0f);
    }

    private void clampWindowDimensions() {
        winW = MathUtil.clamp(winW, minWinW(), maxWinW());
        winH = MathUtil.clamp(winH, minWinH(), maxWinH());
    }

    private void clampWindowPosition() {
        float minMargin = 6.0f;
        float maxX = Math.max(minMargin, this.width - winW - minMargin);
        float maxY = Math.max(minMargin, this.height - winH - minMargin);
        winX = MathUtil.clamp(winX, minMargin, maxX);
        winY = MathUtil.clamp(winY, minMargin, maxY);
    }

    /**
     * Strictly checks ONLY the bottom-right corner grip triangle inside the menu.
     */
    private boolean isHoveringResizeTriangle(float lx, float ly) {
        return lx >= winW - 19.0f && lx <= winW + 1.0f && ly >= winH - 19.0f && ly <= winH + 1.0f;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        Render2DEngine.clearScissors();
        hitBoxes.clear();

        long now = System.nanoTime();
        float dt = lastFrameNs == 0L ? 0.016f : (now - lastFrameNs) / 1_000_000_000.0f;
        lastFrameNs = now;
        dt = MathUtil.clamp(dt, 0.001f, 0.08f);
        float timeSeconds = (System.currentTimeMillis() - guiCreatedMs) / 1000.0f;

        GuiSettings ui = GuiSettings.INSTANCE;
        boolean smooth = ui.smoothAnimations.getValue();
        float animSpeed = 14.0f * ui.animationSpeed.getValue();

        if (closing) {
            openProgress = smooth ? MathUtil.approach(openProgress, 0.0f, animSpeed * 1.25f, dt) : 0.0f;
            if (openProgress <= 0.015f) {
                closeImmediate();
                return;
            }
        } else {
            openProgress = smooth ? MathUtil.approach(openProgress, 1.0f, animSpeed, dt) : 1.0f;
        }

        pageTransition = smooth ? MathUtil.approach(pageTransition, 1.0f, animSpeed * 1.15f, dt) : 1.0f;

        if (!resizingByTriangle) {
            clampWindowDimensions();
            clampWindowPosition();
        }

        float easedOpen = MathUtil.easeOutQuint(openProgress);
        float masterAlpha = MathUtil.clamp(easedOpen, 0.0f, 1.0f);

        float animScaleFactor = 0.97f + 0.03f * easedOpen;
        float drawWinX = winX + (winW * (1.0f - animScaleFactor)) * 0.5f;
        float drawWinY = winY + (winH * (1.0f - animScaleFactor)) * 0.5f;

        float lx = (mouseX - drawWinX) / animScaleFactor;
        float ly = (mouseY - drawWinY) / animScaleFactor;

        // 1. Capture live blurred world BEFORE GUI elements are composited
        GpuTextureView blurredView = null;
        if (ui.blurEnabled.getValue() && ui.blurStrength.getValue() > 0.1f) {
            blurredView = BlurRenderer.captureAndBlur(ui.blurStrength.getValue() * easedOpen);
        }

        // 2. Optional calm screen backdrop dim
        if (ui.backdropDim.getValue()) {
            float dimOpacity = (ui.backdropDimStrength.getValue() / 100.0f) * masterAlpha;
            context.fill(0, 0, this.width, this.height, ColorUtil.withAlphaFloat(0xFF05070B, dimOpacity));
        }

        float winR = ui.cornerRadius.getValue();
        float panelR = nestedRadius(winR, 0.72f, 2.0f);
        float navR = nestedRadius(winR, 0.50f, 0.0f);
        float ctrlR = nestedRadius(winR, 0.42f, 0.0f);
        float barR = winR <= 0.5f ? 0.0f : Math.min(3.0f, Math.max(1.5f, winR * 0.25f));

        int accent = ui.accentColor.getArgb();
        int windowBase = ui.windowColor.getArgb();
        int sidebarBase = ui.sidebarColor.getArgb();
        int cardBase = ui.cardColor.getArgb();
        int controlBase = ui.controlColor.getArgb();

        int textPrimary = ColorUtil.multiplyAlpha(ui.primaryTextColor.getArgb(), masterAlpha);
        int textSecondary = ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), masterAlpha);
        int textMuted = ColorUtil.multiplyAlpha(
                ColorUtil.lerp(ui.secondaryTextColor.getArgb(), windowBase, 0.28f),
                masterAlpha
        );

        boolean hasOutline = ui.surfaceOutline.getValue();
        float outlineAlpha = (ui.outlineOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(ui.borderColor.getArgb()) * masterAlpha;
        int hairlineColor = ColorUtil.withAlphaFloat(ui.borderColor.getArgb(), outlineAlpha);
        int subtleHairline = ColorUtil.withAlphaFloat(ui.borderColor.getArgb(), outlineAlpha * 0.78f);

        float glassDensity = (ui.windowOpacity.getValue() / 100.0f) * ColorUtil.alphaFloat(windowBase);

        boolean triangleActive = resizingByTriangle || isHoveringResizeTriangle(lx, ly);
        Cursor desiredCursor = triangleActive ? StandardCursors.RESIZE_ALL : StandardCursors.ARROW;

        float sidebarH = winH - OUTER_PAD * 2.0f;
        float contentW = winW - CONTENT_X - OUTER_PAD;
        float viewH = winH - VIEW_Y - OUTER_PAD;

        context.getMatrices().pushMatrix();
        context.getMatrices().translate(drawWinX, drawWinY);
        context.getMatrices().scale(animScaleFactor, animScaleFactor);

        // 3. Outer window soft ambient shadow (seamless overlap at d=0)
        if (ui.ambientShadow.getValue()) {
            Render2DEngine.drawSoftShadow(
                    context,
                    0.0f, 0.0f, winW, winH,
                    winR, 14.0f,
                    ColorUtil.withAlphaFloat(0xFF000000, 0.44f * masterAlpha)
            );
        }

        // 4. Frosted glass blurred window shell + gradient mid-fading border
        int windowTint = ColorUtil.withAlphaFloat(windowBase, glassDensity * masterAlpha);
        if (blurredView != null && masterAlpha > 0.96f) {
            Render2DEngine.drawRoundedBlur(
                    context, blurredView,
                    0.0f, 0.0f, winW, winH, winR,
                    ColorUtil.withAlphaFloat(windowBase, glassDensity)
            );
        } else if (blurredView != null) {
            Render2DEngine.drawRoundedBlur(
                    context, blurredView,
                    0.0f, 0.0f, winW, winH, winR,
                    windowTint
            );
        } else {
            Render2DEngine.drawRoundedRect(context, 0.0f, 0.0f, winW, winH, winR, windowTint);
        }

        if (hasOutline) {
            Render2DEngine.drawRoundedOutline(context, 0.0f, 0.0f, winW, winH, winR, 1.0f, hairlineColor);
        }

        Render2DEngine.pushScissor(context, 1.0f, 1.0f, winW - 2.0f, winH - 2.0f);

        // 5. Left Sidebar Panel
        float sbOpacity = MathUtil.clamp((ui.windowOpacity.getValue() / 100.0f) + 0.08f, 0.0f, 1.0f)
                * ColorUtil.alphaFloat(sidebarBase) * masterAlpha;
        Render2DEngine.drawRoundedRect(context, SIDEBAR_X, SIDEBAR_Y, SIDEBAR_W, sidebarH, panelR,
                ColorUtil.withAlphaFloat(sidebarBase, sbOpacity));
        if (hasOutline) {
            Render2DEngine.drawRoundedOutline(context, SIDEBAR_X, SIDEBAR_Y, SIDEBAR_W, sidebarH, panelR, 1.0f, subtleHairline);
        }

        Cursor sidebarCur = renderSidebar(
                context, sidebarH, lx, ly, dt, timeSeconds, smooth, animSpeed,
                navR, accent, controlBase, textPrimary, textSecondary, textMuted, subtleHairline, masterAlpha,
                StandardCursors.ARROW
        );
        if (!triangleActive && sidebarCur != StandardCursors.ARROW) {
            desiredCursor = sidebarCur;
        }

        // 6. Top Content Header Bar
        float cardOpacity = MathUtil.clamp((ui.windowOpacity.getValue() / 100.0f) + 0.06f, 0.0f, 1.0f)
                * ColorUtil.alphaFloat(cardBase) * masterAlpha;
        int cardFillAlpha = Math.round(cardOpacity * 255.0f);
        int headerFill = ColorUtil.withAlpha(cardBase, cardFillAlpha);
        Render2DEngine.drawRoundedRect(context, CONTENT_X, HEADER_Y, contentW, HEADER_H, panelR, headerFill);
        if (hasOutline) {
            Render2DEngine.drawRoundedOutline(context, CONTENT_X, HEADER_Y, contentW, HEADER_H, panelR, 1.0f, subtleHairline);
        }

        Cursor headerCur = renderTopHeader(
                context, contentW, lx, ly,
                ctrlR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha,
                StandardCursors.ARROW
        );
        if (!triangleActive && headerCur != StandardCursors.ARROW) {
            desiredCursor = headerCur;
        }

        // 7. Scrollable 2-Column Module / Settings Viewport (or one of our pages)
        Cursor viewCur = selectedPage != null
                ? renderPageViewport(
                        context, contentW, viewH, lx, ly, dt, smooth, animSpeed,
                        panelR, ctrlR, barR, winR,
                        accent, cardFillAlpha, cardBase, controlBase,
                        textPrimary, textSecondary, subtleHairline, hasOutline, masterAlpha,
                        !triangleActive,
                        StandardCursors.ARROW)
                : renderModuleViewport(
                context, contentW, viewH, lx, ly, dt, smooth, animSpeed,
                panelR, ctrlR, barR, winR,
                accent, cardFillAlpha, cardBase, controlBase,
                textPrimary, textSecondary, subtleHairline, hasOutline, masterAlpha,
                !triangleActive,
                StandardCursors.ARROW
        );
        if (!triangleActive && viewCur != StandardCursors.ARROW) {
            desiredCursor = viewCur;
        }

        // 8. Bottom-Right Corner Resize Triangle (ONLY resize handle in ClickGUI!)
        float gripSize = 9.0f;
        float gripInset = Math.max(3.5f, winR * 0.30f);
        float gripX = winW - gripInset - gripSize;
        float gripY = winH - gripInset - gripSize;

        float gripTarget = triangleActive ? 1.0f : 0.0f;
        resizeGripAnim = smooth ? MathUtil.approach(resizeGripAnim, gripTarget, animSpeed, dt) : gripTarget;

        int gripIdle = ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), 0.70f * masterAlpha);
        int gripActive = ColorUtil.multiplyAlpha(accent, masterAlpha);
        int gripColor = ColorUtil.lerp(gripIdle, gripActive, resizeGripAnim);
        float gripFillet = winR <= 1.0f ? 0.4f : 1.35f;
        Render2DEngine.drawResizeTriangle(context, gripX, gripY, gripSize, gripFillet, gripColor);

        if (resizeGripAnim > 0.02f) {
            String sizeText = Math.round(winW) + " × " + Math.round(winH);
            float badgeW = FontManager.MONO.getWidth(sizeText, 10.0f) + 12.0f;
            float badgeH = 17.0f;
            float badgeX = gripX - badgeW - 6.0f;
            float badgeY = winH - gripInset - badgeH + 2.0f;
            float badgeAlpha = resizeGripAnim * masterAlpha;
            Render2DEngine.drawRoundedRect(
                    context, badgeX, badgeY, badgeW, badgeH, Math.min(5.0f, ctrlR),
                    ColorUtil.withAlphaFloat(sidebarBase, 0.92f * badgeAlpha)
            );
            Render2DEngine.drawRoundedOutline(
                    context, badgeX, badgeY, badgeW, badgeH, Math.min(5.0f, ctrlR), 1.0f,
                    ColorUtil.withAlphaFloat(accent, 0.52f * badgeAlpha)
            );
            FontManager.MONO.drawCentered(
                    context, sizeText, badgeX + badgeW * 0.5f, badgeY, badgeH, 10.0f,
                    ColorUtil.withAlphaFloat(ui.primaryTextColor.getArgb(), badgeAlpha)
            );
        }

        Render2DEngine.popScissor(context);
        context.getMatrices().popMatrix();

        context.setCursor(desiredCursor);
    }

    private Cursor renderSidebar(
            DrawContext context,
            float sidebarH,
            float lx, float ly, float dt, float timeSeconds, boolean smooth, float animSpeed,
            float navR, int accent, int controlBase,
            int textPrimary, int textSecondary, int textMuted, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        float ix = SIDEBAR_X + SIDEBAR_PAD;
        float iw = SIDEBAR_W - SIDEBAR_PAD * 2.0f;

        // Centered Top Brand Slot: Shimmering 'A' Logo <-> Shimmering "Aquamarine" on hover
        float brandY = SIDEBAR_Y + SIDEBAR_PAD;
        float brandH = 26.0f;
        boolean brandHovered = MathUtil.isHovered(lx, ly, ix, brandY, iw, brandH);
        float bTarget = brandHovered ? 1.0f : 0.0f;
        brandHoverAnim = smooth ? MathUtil.approach(brandHoverAnim, bTarget, 11.0f * GuiSettings.INSTANCE.animationSpeed.getValue(), dt) : bTarget;

        float centerX = ix + iw * 0.5f;
        float logoAlpha = (1.0f - MathUtil.clamp(brandHoverAnim * 1.45f, 0.0f, 1.0f)) * masterAlpha;
        if (logoAlpha > 0.01f) {
            float logoSize = 22.0f * (1.0f - 0.16f * brandHoverAnim);
            IconManager.drawShimmerIcon(
                    context,
                    "logo_a",
                    centerX - logoSize * 0.5f,
                    brandY + (brandH - logoSize) * 0.5f,
                    logoSize,
                    accent,
                    GuiSettings.INSTANCE.primaryTextColor.getArgb(),
                    timeSeconds,
                    logoAlpha
            );
        }

        float nameAlpha = MathUtil.clamp((brandHoverAnim - 0.22f) / 0.78f, 0.0f, 1.0f) * masterAlpha;
        if (nameAlpha > 0.01f) {
            float titleSize = 14.0f * (0.93f + 0.07f * MathUtil.easeOutQuint(brandHoverAnim));
            FontManager.SEMIBOLD.drawShimmerCentered(
                    context,
                    TopHud.CLIENT_NAME,
                    centerX,
                    brandY,
                    brandH,
                    titleSize,
                    accent,
                    GuiSettings.INSTANCE.primaryTextColor.getArgb(),
                    timeSeconds,
                    nameAlpha
            );
        }

        // Search Box
        float searchY = brandY + brandH + 8.0f;
        float searchH = 26.0f;
        boolean searchHovered = MathUtil.isHovered(lx, ly, ix, searchY, iw, searchH);
        if (searchHovered) {
            cursor = StandardCursors.IBEAM;
        }

        float ctrlAlpha = ColorUtil.alphaFloat(controlBase);
        int searchBg = ColorUtil.withAlphaFloat(controlBase, (searchFocused ? 0.92f : 0.68f) * ctrlAlpha * masterAlpha);
        Render2DEngine.drawRoundedRect(context, ix, searchY, iw, searchH, navR, searchBg);
        int searchOutline = searchFocused
                ? ColorUtil.multiplyAlpha(accent, 0.72f * masterAlpha)
                : subtleHairline;
        Render2DEngine.drawRoundedOutline(context, ix, searchY, iw, searchH, navR, 1.0f, searchOutline);

        IconManager.drawIcon(
                context, "search",
                ix + 9.0f, searchY + 7.5f, 13.0f,
                searchFocused ? ColorUtil.multiplyAlpha(accent, masterAlpha) : textSecondary
        );

        boolean hasQuery = !searchQuery.isEmpty();
        float textMaxW = hasQuery ? iw - 48.0f : iw - 34.0f;
        if (hasQuery || searchFocused) {
            String shown = FontManager.REGULAR.trimToWidth(searchQuery, textMaxW, 11.5f);
            String caret = (searchFocused && ((System.currentTimeMillis() / 500L) % 2L == 0L)) ? "|" : "";
            FontManager.REGULAR.drawVCentered(context, shown + caret, ix + 28.0f, searchY, searchH, 11.5f, textPrimary);
        } else {
            FontManager.REGULAR.drawVCentered(context, "Поиск", ix + 28.0f, searchY, searchH, 11.5f, textMuted);
        }

        if (hasQuery) {
            float clearX = ix + iw - 20.0f;
            float clearY = searchY + 6.0f;
            boolean clearHover = MathUtil.isHovered(lx, ly, clearX - 2.0f, clearY - 2.0f, 18.0f, 18.0f);
            if (clearHover) {
                cursor = StandardCursors.POINTING_HAND;
            }
            IconManager.drawIcon(context, "x", clearX + 2.0f, clearY + 2.0f, 11.0f, clearHover ? textPrimary : textSecondary);
            hitBoxes.add(new HitBox(clearX - 2.0f, clearY - 2.0f, 18.0f, 18.0f, false, (btn, mx, my) -> {
                if (btn == 0) {
                    searchQuery = "";
                    return true;
                }
                return false;
            }));
        }

        hitBoxes.add(new HitBox(ix, searchY, iw, searchH, false, (btn, mx, my) -> {
            if (btn == 0) {
                searchFocused = true;
                selectedPage = null;
                textFocus = TextFocus.NONE;
                editingString = null;
                pageScrollTarget = 0.0f;
                pageScrollVisual = 0.0f;
                if (smooth) {
                    pageTransition = 0.0f;
                    pageTransitionDir = 1.0f;
                }
                resetCardLayoutInitialization();
                return true;
            } else if (btn == 1) {
                searchQuery = "";
                searchFocused = true;
                return true;
            }
            return false;
        }));

        // Navigation Items (categories; the CLIENT holders live on the Interface page)
        float navStartY = searchY + searchH + 10.0f;
        float navY = navStartY;
        Map<Category, Float> rowYs = new EnumMap<>(Category.class);
        for (Category cat : Category.values()) {
            if (cat.isSystemSection()) {
                continue;
            }
            rowYs.put(cat, navY);
            navY += NAV_H + NAV_GAP;
        }

        // Pages block under the categories
        float pagesLabelY = navY + 5.0f;
        float pageRowH = 19.0f;
        float pageRowGap = 1.0f;
        float pageRowY0 = pagesLabelY + 15.0f;

        float targetIndicatorY;
        float targetIndicatorH;
        if (selectedPage != null) {
            targetIndicatorY = pageRowY0 + selectedPage.ordinal() * (pageRowH + pageRowGap);
            targetIndicatorH = pageRowH;
        } else {
            targetIndicatorY = rowYs.getOrDefault(selectedCategory, navStartY);
            targetIndicatorH = NAV_H;
        }

        if (sidebarIndicatorY < 0.0f || !smooth) {
            sidebarIndicatorY = targetIndicatorY;
            sidebarIndicatorH = targetIndicatorH;
        } else {
            sidebarIndicatorY = MathUtil.approach(sidebarIndicatorY, targetIndicatorY, animSpeed * 1.25f, dt);
            sidebarIndicatorH = MathUtil.approach(sidebarIndicatorH, targetIndicatorH, animSpeed * 1.25f, dt);
        }

        if (searchQuery.isEmpty()) {
            int selBg = ColorUtil.withAlphaFloat(ColorUtil.lerp(controlBase, accent, 0.16f), 0.95f * ColorUtil.alphaFloat(controlBase) * masterAlpha);
            Render2DEngine.drawRoundedRect(context, ix, sidebarIndicatorY, iw, sidebarIndicatorH, navR, selBg);
            Render2DEngine.drawRoundedOutline(
                    context, ix, sidebarIndicatorY, iw, sidebarIndicatorH, navR, 1.0f,
                    ColorUtil.multiplyAlpha(accent, 0.34f * masterAlpha)
            );
            float pillR = navR <= 0.5f ? 0.0f : 1.5f;
            Render2DEngine.drawRoundedRect(
                    context, ix + 3.5f, sidebarIndicatorY + (sidebarIndicatorH - 14.0f) * 0.5f, 2.5f, Math.min(14.0f, sidebarIndicatorH - 6.0f), pillR,
                    ColorUtil.multiplyAlpha(accent, masterAlpha)
            );
        }

        for (Category cat : Category.values()) {
            if (cat.isSystemSection()) {
                continue;
            }
            float rowY = rowYs.get(cat);
            boolean selected = (selectedCategory == cat && selectedPage == null && searchQuery.isEmpty());
            boolean hovered = MathUtil.isHovered(lx, ly, ix, rowY, iw, NAV_H);
            if (hovered) {
                cursor = StandardCursors.POINTING_HAND;
            }

            float hTarget = (!selected && hovered) ? 1.0f : 0.0f;
            float hVal = smooth
                    ? MathUtil.approach(navHoverAnim.getOrDefault(cat, 0.0f), hTarget, animSpeed, dt)
                    : hTarget;
            navHoverAnim.put(cat, hVal);

            if (!selected && hVal > 0.01f) {
                Render2DEngine.drawRoundedRect(
                        context, ix, rowY, iw, NAV_H, navR,
                        ColorUtil.withAlphaFloat(controlBase, 0.48f * ColorUtil.alphaFloat(controlBase) * hVal * masterAlpha)
                );
            }

            float selBlend = selected ? 1.0f : hVal * 0.65f;
            int iconColor = selected
                    ? ColorUtil.multiplyAlpha(accent, masterAlpha)
                    : ColorUtil.lerp(textSecondary, textPrimary, selBlend);
            int labelColor = selected ? textPrimary : ColorUtil.lerp(textSecondary, textPrimary, selBlend);

            IconManager.drawIcon(context, cat.getIcon(), ix + 10.0f, rowY + (NAV_H - 15.0f) * 0.5f, 15.0f, iconColor);
            FontManager.MEDIUM.drawVCentered(context, cat.getDisplayName(), ix + 32.0f, rowY, NAV_H, 12.5f, labelColor);

            final Category clickedCat = cat;
            hitBoxes.add(new HitBox(ix, rowY, iw, NAV_H, false, (btn, mx, my) -> {
                if (btn == 0) {
                    triggerPageSwitch(clickedCat);
                    return true;
                }
                return false;
            }));
        }

        // pages label
        FontManager.MEDIUM.drawVCentered(context, "Страницы", ix + 4.0f, pagesLabelY, 13.0f, 9.5f,
                ColorUtil.multiplyAlpha(textSecondary, 0.85f * masterAlpha));

        for (Page page : Page.values()) {
            float rowY = pageRowY0 + page.ordinal() * (pageRowH + pageRowGap);
            boolean selected = (selectedPage == page && searchQuery.isEmpty());
            boolean hovered = MathUtil.isHovered(lx, ly, ix, rowY, iw, pageRowH);
            if (hovered) {
                cursor = StandardCursors.POINTING_HAND;
            }

            float hTarget = (!selected && hovered) ? 1.0f : 0.0f;
            float hVal = smooth
                    ? MathUtil.approach(pageHoverAnim.getOrDefault(page, 0.0f), hTarget, animSpeed, dt)
                    : hTarget;
            pageHoverAnim.put(page, hVal);

            if (!selected && hVal > 0.01f) {
                Render2DEngine.drawRoundedRect(
                        context, ix, rowY, iw, pageRowH, navR,
                        ColorUtil.withAlphaFloat(controlBase, 0.48f * ColorUtil.alphaFloat(controlBase) * hVal * masterAlpha)
                );
            }

            float selBlend = selected ? 1.0f : hVal * 0.65f;
            int iconColor = selected
                    ? ColorUtil.multiplyAlpha(accent, masterAlpha)
                    : ColorUtil.lerp(textSecondary, textPrimary, selBlend);
            int labelColor = selected ? textPrimary : ColorUtil.lerp(textSecondary, textPrimary, selBlend);

            IconManager.drawIcon(context, page.icon, ix + 10.0f, rowY + (pageRowH - 13.0f) * 0.5f, 13.0f, iconColor);
            FontManager.MEDIUM.drawVCentered(context, page.title, ix + 30.0f, rowY, pageRowH, 11.5f, labelColor);

            hitBoxes.add(new HitBox(ix, rowY, iw, pageRowH, false, (btn, mx, my) -> {
                if (btn == 0) {
                    selectPage(page);
                    return true;
                }
                return false;
            }));
        }

        return cursor;
    }

    private Cursor renderTopHeader(
            DrawContext context,
            float contentW,
            float lx, float ly,
            float ctrlR, int accent, int controlBase,
            int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        float hx = CONTENT_X + 12.0f;
        boolean searching = !searchQuery.trim().isEmpty();

        String headerIcon;
        String headerTitle;
        if (searching) {
            headerIcon = "search";
            headerTitle = "Результаты поиска";
        } else if (selectedPage != null) {
            headerIcon = selectedPage.icon;
            headerTitle = selectedPage.title;
        } else {
            headerIcon = selectedCategory.getIcon();
            headerTitle = selectedCategory.getDisplayName();
        }

        float easedPage = MathUtil.easeOutQuint(pageTransition);
        float titleAlphaFactor = 0.35f + 0.65f * easedPage;

        IconManager.drawIcon(
                context, headerIcon,
                hx, HEADER_Y + (HEADER_H - 15.0f) * 0.5f, 15.0f,
                ColorUtil.multiplyAlpha(accent, masterAlpha * titleAlphaFactor)
        );
        FontManager.SEMIBOLD.drawVCentered(
                context, headerTitle, hx + 22.0f, HEADER_Y, HEADER_H, 13.5f,
                ColorUtil.multiplyAlpha(textPrimary, titleAlphaFactor)
        );

        float titleW = FontManager.SEMIBOLD.getWidth(headerTitle, 13.5f);
        List<Module> visibleModules = modulesFor(selectedCategory, searchQuery, filterOnlyActive);
        float ctrlAlpha = ColorUtil.alphaFloat(controlBase);

        if (!searching && selectedPage == Page.INTERFACE) {
            ThemePreset[] presets = ThemePreset.values();
            float pillH = 22.0f;
            float pillGap = 5.0f;
            float rightEdge = CONTENT_X + contentW - 10.0f;

            for (int i = presets.length - 1; i >= 0; i--) {
                ThemePreset preset = presets[i];
                float textW = FontManager.MEDIUM.getWidth(preset.title, 10.5f);
                float pillW = textW + 21.0f;
                float px = rightEdge - pillW;
                if (px < hx + 22.0f + titleW + 8.0f) {
                    break;
                }
                float py = HEADER_Y + (HEADER_H - pillH) * 0.5f;

                boolean isActive = GuiSettings.INSTANCE.matchesPreset(preset);
                boolean hovered = MathUtil.isHovered(lx, ly, px, py, pillW, pillH);
                if (hovered) {
                    cursor = StandardCursors.POINTING_HAND;
                }

                int bg = isActive
                        ? ColorUtil.withAlphaFloat(ColorUtil.lerp(controlBase, accent, 0.20f), 0.96f * ctrlAlpha * masterAlpha)
                        : ColorUtil.withAlphaFloat(controlBase, (hovered ? 0.85f : 0.55f) * ctrlAlpha * masterAlpha);
                Render2DEngine.drawRoundedRect(context, px, py, pillW, pillH, ctrlR, bg);
                Render2DEngine.drawRoundedOutline(
                        context, px, py, pillW, pillH, ctrlR, 1.0f,
                        isActive ? ColorUtil.multiplyAlpha(accent, 0.50f * masterAlpha) : subtleHairline
                );

                float dotR = ctrlR <= 0.5f ? 0.0f : 2.5f;
                Render2DEngine.drawRoundedRect(
                        context, px + 6.5f, py + (pillH - 5.0f) * 0.5f, 5.0f, 5.0f, dotR,
                        ColorUtil.withAlphaFloat(preset.accent, masterAlpha)
                );
                FontManager.MEDIUM.drawVCentered(
                        context, preset.title, px + 15.5f, py, pillH, 10.5f,
                        isActive ? textPrimary : (hovered ? textPrimary : textSecondary)
                );

                final ThemePreset targetPreset = preset;
                hitBoxes.add(new HitBox(px, py, pillW, pillH, false, (btn, mx, my) -> {
                    if (btn == 0) {
                        GuiSettings.INSTANCE.applyPreset(targetPreset);
                        return true;
                    }
                    return false;
                }));

                rightEdge = px - pillGap;
            }
        } else {
            if (selectedPage == null) {
                String countMeta = visibleModules.size() + " шт.";
                FontManager.MONO.drawVCentered(context, countMeta, hx + 22.0f + titleW + 8.0f, HEADER_Y + 0.5f, HEADER_H, 10.5f,
                        ColorUtil.multiplyAlpha(textSecondary, titleAlphaFactor));
            }

            if (!searching && selectedPage == null) {
                String[] labels = {"Все", "Активные"};
                float pillH = 22.0f;
                float pillGap = 5.0f;
                float rightEdge = CONTENT_X + contentW - 10.0f;

                for (int i = 1; i >= 0; i--) {
                    boolean activeTab = (i == 1) == filterOnlyActive;
                    String lbl = labels[i];
                    float pw = FontManager.MEDIUM.getWidth(lbl, 11.0f) + 16.0f;
                    float px = rightEdge - pw;
                    float py = HEADER_Y + (HEADER_H - pillH) * 0.5f;
                    boolean hovered = MathUtil.isHovered(lx, ly, px, py, pw, pillH);
                    if (hovered) {
                        cursor = StandardCursors.POINTING_HAND;
                    }

                    int bg = activeTab
                            ? ColorUtil.withAlphaFloat(ColorUtil.lerp(controlBase, accent, 0.20f), 0.96f * ctrlAlpha * masterAlpha)
                            : ColorUtil.withAlphaFloat(controlBase, (hovered ? 0.85f : 0.55f) * ctrlAlpha * masterAlpha);
                    Render2DEngine.drawRoundedRect(context, px, py, pw, pillH, ctrlR, bg);
                    Render2DEngine.drawRoundedOutline(
                            context, px, py, pw, pillH, ctrlR, 1.0f,
                            activeTab ? ColorUtil.multiplyAlpha(accent, 0.45f * masterAlpha) : subtleHairline
                    );
                    FontManager.MEDIUM.drawCentered(context, lbl, px + pw * 0.5f, py, pillH, 11.0f, activeTab ? textPrimary : textSecondary);

                    final boolean setOnlyActive = (i == 1);
                    hitBoxes.add(new HitBox(px, py, pw, pillH, false, (btn, mx, my) -> {
                        if (btn == 0 && filterOnlyActive != setOnlyActive) {
                            filterOnlyActive = setOnlyActive;
                            pageTransition = GuiSettings.INSTANCE.smoothAnimations.getValue() ? 0.0f : 1.0f;
                            pageTransitionDir = setOnlyActive ? 1.0f : -1.0f;
                            resetCardLayoutInitialization();
                            return true;
                        }
                        return false;
                    }));

                    rightEdge = px - pillGap;
                }
            }
        }

        return cursor;
    }


    // ------------------------------------------------------------------ our pages

    /** Per-frame shared state for page renderers. */
    private static final class PageView {
        DrawContext context;
        float contentW;
        float viewH;
        float lx;
        float ly;
        float dt;
        boolean smooth;
        float animSpeed;
        float cardR;
        float ctrlR;
        float barR;
        float winR;
        int accent;
        int cardFillAlpha;
        int cardBase;
        int controlBase;
        int textPrimary;
        int textSecondary;
        int subtleHairline;
        boolean hasOutline;
        float masterAlpha;
        boolean mouseInViewport;
        Cursor cursor;
    }

    private Cursor renderPageViewport(
            DrawContext context,
            float contentW, float viewH,
            float lx, float ly, float dt, boolean smooth, float animSpeed,
            float cardR, float ctrlR, float barR, float winR,
            int accent, int cardFillAlpha, int cardBase, int controlBase,
            int textPrimary, int textSecondary, int subtleHairline, boolean hasOutline, float masterAlpha,
            boolean allowHoverCursor,
            Cursor cursor
    ) {
        PageView v = new PageView();
        v.context = context;
        v.contentW = contentW;
        v.viewH = viewH;
        v.lx = lx;
        v.ly = ly;
        v.dt = dt;
        v.smooth = smooth;
        v.animSpeed = animSpeed;
        v.cardR = cardR;
        v.ctrlR = ctrlR;
        v.barR = barR;
        v.winR = winR;
        v.accent = accent;
        v.cardBase = cardBase;
        v.controlBase = controlBase;
        v.hasOutline = hasOutline;
        v.cursor = cursor;
        v.mouseInViewport = allowHoverCursor
                && MathUtil.isHovered(lx, ly, CONTENT_X, VIEW_Y, contentW, viewH);

        float easedPage = MathUtil.easeOutQuint(pageTransition);
        float pageAlphaF = 0.22f + 0.78f * easedPage;
        float pageOffsetY = (1.0f - easedPage) * 14.0f * pageTransitionDir;
        v.masterAlpha = masterAlpha * pageAlphaF;
        v.cardFillAlpha = Math.round(cardFillAlpha * pageAlphaF);
        v.textPrimary = ColorUtil.multiplyAlpha(textPrimary, pageAlphaF);
        v.textSecondary = ColorUtil.multiplyAlpha(textSecondary, pageAlphaF);
        v.subtleHairline = ColorUtil.multiplyAlpha(subtleHairline, pageAlphaF);

        GuiSettings ui = GuiSettings.INSTANCE;
        pageScrollTarget = MathUtil.clamp(pageScrollTarget, 0.0f, pageMaxScroll);
        pageScrollVisual = ui.smoothScroll.getValue()
                ? MathUtil.approach(pageScrollVisual, pageScrollTarget, 16.0f, dt)
                : pageScrollTarget;
        pageScrollVisual = MathUtil.clamp(pageScrollVisual, 0.0f, pageMaxScroll);

        Render2DEngine.pushScissor(context, CONTENT_X, VIEW_Y, contentW, viewH);
        float contentHeight = switch (selectedPage) {
            case INTERFACE -> renderInterfacePage(v, pageOffsetY);
            case THEMES -> renderThemesPage(v, pageOffsetY);
            case AMBIENCE -> renderAmbiencePage(v, pageOffsetY);
            case CONFIGS -> renderConfigsPage(v, pageOffsetY);
            case ACCOUNTS -> renderAccountsPage(v, pageOffsetY);
            case KEYS -> renderKeysPage(v, pageOffsetY);
        };
        Render2DEngine.popScissor(context);

        pageMaxScroll = Math.max(0.0f, contentHeight - viewH);
        pageScrollTarget = MathUtil.clamp(pageScrollTarget, 0.0f, pageMaxScroll);

        if (pageMaxScroll > 1.0f) {
            float trackH = viewH - 8.0f;
            float trackY = VIEW_Y + 4.0f;
            float thumbRatio = MathUtil.clamp(viewH / (contentHeight + 0.001f), 0.12f, 1.0f);
            float thumbH = Math.max(22.0f, trackH * thumbRatio);
            float scrollFrac = pageMaxScroll > 0.0f ? pageScrollVisual / pageMaxScroll : 0.0f;
            float thumbY = trackY + (trackH - thumbH) * scrollFrac;
            float sbX = CONTENT_X + contentW + 3.5f;
            Render2DEngine.drawRoundedRect(
                    context, sbX, thumbY, 2.5f, thumbH, barR,
                    ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), 0.36f * masterAlpha)
            );
        }
        return v.cursor;
    }

    private float pageTop(PageView v, float offsetY) {
        return VIEW_Y - pageScrollVisual + offsetY;
    }

    private void drawPageCard(PageView v, float x, float y, float w, float h) {
        drawPageCard(v, x, y, w, h, v.cardBase, v.hasOutline, v.subtleHairline);
    }

    private void drawPageCard(PageView v, float x, float y, float w, float h, int base, boolean outline, int outlineColor) {
        Render2DEngine.drawRoundedRect(v.context, x, y, w, h, v.cardR, ColorUtil.withAlpha(base, v.cardFillAlpha));
        if (outline) {
            Render2DEngine.drawRoundedOutline(v.context, x, y, w, h, v.cardR, 1.0f, outlineColor);
        }
    }

    /** Renders one settings-only module as a full card (the archive card widget). Returns its height. */
    private float renderSettingsCard(PageView v, Module m, float x, float y, float w) {
        updateModuleAnimations(m, v.smooth, v.animSpeed, v.dt);
        float h = computeCardHeight(m, GuiSettings.INSTANCE.showDescriptions.getValue());
        v.cursor = renderCard(
                v.context, m, x, y, w, h,
                v.lx, v.ly, v.mouseInViewport, v.dt, v.smooth, v.animSpeed,
                v.cardR, v.ctrlR, v.barR, v.winR,
                v.accent, v.cardFillAlpha, v.cardBase, v.controlBase,
                v.textPrimary, v.textSecondary, v.subtleHairline, v.hasOutline, v.masterAlpha,
                v.cursor
        );
        return h;
    }

    private float renderStandaloneSetting(PageView v, Module owner, Setting s, float x, float y, float w) {
        float h = computeSettingHeight(s);
        v.cursor = renderSingleSetting(
                v.context, owner, s, x, y, w, h,
                v.lx, v.ly, v.mouseInViewport, v.dt, v.smooth, v.animSpeed,
                v.ctrlR, v.barR, v.winR, v.accent, v.controlBase, v.textPrimary, v.textSecondary,
                v.subtleHairline, v.masterAlpha, v.cursor
        );
        return h;
    }

    private void drawHint(PageView v, float x, float y, float w, String text) {
        FontManager.REGULAR.drawVCentered(v.context,
                FontManager.REGULAR.trimToWidth(text, w, 11.0f), x, y, 16.0f, 11.0f,
                ColorUtil.multiplyAlpha(v.textSecondary, 0.9f));
    }

    private float textField(PageView v, float x, float y, float w, float h,
                            StringBuilder buf, String placeholder, TextFocus focus) {
        boolean focused = textFocus == focus;
        boolean hovered = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, y, w, h);
        if (hovered) {
            v.cursor = StandardCursors.IBEAM;
        }
        float r = Math.min(v.ctrlR, 7.0f);
        int bg = ColorUtil.withAlphaFloat(v.controlBase,
                (focused ? 0.92f : 0.68f) * ColorUtil.alphaFloat(v.controlBase) * v.masterAlpha);
        Render2DEngine.drawRoundedRect(v.context, x, y, w, h, r, bg);
        Render2DEngine.drawRoundedOutline(v.context, x, y, w, h, r, 1.0f,
                focused ? ColorUtil.multiplyAlpha(v.accent, 0.72f * v.masterAlpha) : v.subtleHairline);

        String shown = buf.toString();
        String text = shown.isEmpty() && !focused ? placeholder : shown + (focused && ((System.currentTimeMillis() / 500L) % 2L == 0L) ? "|" : "");
        int color = shown.isEmpty() && !focused ? v.textSecondary : v.textPrimary;
        FontManager.REGULAR.drawVCentered(v.context,
                FontManager.REGULAR.trimToWidth(text, Math.max(10.0f, w - 14.0f), 12.0f),
                x + 7.0f, y, h, 12.0f, color);

        if (v.mouseInViewport) {
            hitBoxes.add(new HitBox(x, y, w, h, true, (btn, mx2, my2) -> {
                if (btn == 0) {
                    textFocus = focus;
                    editingString = null;
                    searchFocused = false;
                    return true;
                }
                return false;
            }));
        }
        return h;
    }

    private void miniButton(PageView v, float x, float y, float w, float h, String label, boolean primary, Runnable action) {
        boolean hovered = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, y, w, h);
        if (hovered) {
            v.cursor = StandardCursors.POINTING_HAND;
        }
        float r = Math.min(v.ctrlR, 7.0f);
        int bg;
        int fg;
        if (primary) {
            bg = ColorUtil.multiplyAlpha(ColorUtil.lerp(v.controlBase, v.accent, hovered ? 0.32f : 0.22f), v.masterAlpha);
            fg = v.textPrimary;
        } else {
            bg = ColorUtil.lerp(ColorUtil.multiplyAlpha(v.controlBase, 0.85f * v.masterAlpha),
                    ColorUtil.multiplyAlpha(v.accent, 0.18f * v.masterAlpha), hovered ? 1.0f : 0.35f);
            fg = hovered ? v.textPrimary : v.textSecondary;
        }
        Render2DEngine.drawRoundedRect(v.context, x, y, w, h, r, bg);
        Render2DEngine.drawRoundedOutline(v.context, x, y, w, h, r, 1.0f,
                primary ? ColorUtil.multiplyAlpha(v.accent, 0.45f * v.masterAlpha) : v.subtleHairline);
        FontManager.MEDIUM.drawCentered(v.context,
                FontManager.MEDIUM.trimToWidth(label, Math.max(8.0f, w - 10.0f), 11.0f),
                x + w * 0.5f, y, h, 11.0f, fg);
        if (v.mouseInViewport) {
            hitBoxes.add(new HitBox(x, y, w, h, true, (btn, mx2, my2) -> {
                if (btn == 0) {
                    action.run();
                    return true;
                }
                return false;
            }));
        }
    }

    private void iconButton(PageView v, float x, float y, float size, String icon, Runnable action) {
        boolean hovered = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, y, size, size);
        if (hovered) {
            v.cursor = StandardCursors.POINTING_HAND;
        }
        Render2DEngine.drawRoundedRect(v.context, x, y, size, size, Math.min(v.ctrlR, 6.0f),
                ColorUtil.multiplyAlpha(v.controlBase, (hovered ? 0.95f : 0.72f) * v.masterAlpha));
        IconManager.drawIcon(v.context, icon, x + (size - 12.0f) * 0.5f, y + (size - 12.0f) * 0.5f, 12.0f,
                hovered ? v.textPrimary : v.textSecondary);
        if (v.mouseInViewport) {
            hitBoxes.add(new HitBox(x, y, size, size, true, (btn, mx2, my2) -> {
                if (btn == 0) {
                    action.run();
                    return true;
                }
                return false;
            }));
        }
    }

    private void drawBadge(PageView v, float rightX, float midY, String text, int color) {
        float w = FontManager.MEDIUM.getWidth(text, 10.0f) + 14.0f;
        float h = 17.0f;
        float x = rightX - w;
        Render2DEngine.drawRoundedRect(v.context, x, midY - h * 0.5f, w, h, h * 0.5f,
                ColorUtil.withAlphaFloat(color, 0.20f * v.masterAlpha));
        Render2DEngine.drawRoundedOutline(v.context, x, midY - h * 0.5f, w, h, h * 0.5f, 1.0f,
                ColorUtil.withAlphaFloat(color, 0.55f * v.masterAlpha));
        FontManager.MEDIUM.drawCentered(v.context, text, x + w * 0.5f, midY - h * 0.5f, h, 10.0f,
                ColorUtil.withAlphaFloat(color, v.masterAlpha));
    }

    private float drawStatusLine(PageView v, float x, float y, float w, String msg, long msgMs, boolean bad) {
        if (msg == null || msg.isEmpty()) {
            return 0.0f;
        }
        long age = System.currentTimeMillis() - msgMs;
        if (age > 3500L) {
            return 0.0f;
        }
        float alpha = 1.0f - age / 3500.0f;
        int color = bad ? ColorUtil.SCARLET_NEGATIVE : v.accent;
        FontManager.REGULAR.drawVCentered(v.context,
                FontManager.REGULAR.trimToWidth(msg, w, 11.0f), x, y, 16.0f, 11.0f,
                ColorUtil.multiplyAlpha(color, alpha * v.masterAlpha));
        return 20.0f;
    }

    // ---- Interface page: GuiSettings cards + our Interface/Commands holders ----

    private float renderInterfacePage(PageView v, float offsetY) {
        List<Module> mods = new ArrayList<>(GuiSettings.INSTANCE.getCards());
        try {
            mods.add(ModuleManager.get(InterfaceModule.class));
        } catch (IllegalArgumentException ignored) {
        }
        try {
            mods.add(ModuleManager.get(Commands.class));
        } catch (IllegalArgumentException ignored) {
        }

        float colW = (v.contentW - COL_GAP) * 0.5f;
        float top = pageTop(v, offsetY);
        float col0H = 0.0f;
        float col1H = 0.0f;
        int count = mods.size();
        float[] heights = new float[count];
        for (int i = 0; i < count; i++) {
            Module m = mods.get(i);
            updateModuleAnimations(m, v.smooth, v.animSpeed, v.dt);
            float h = computeCardHeight(m, GuiSettings.INSTANCE.showDescriptions.getValue());
            heights[i] = h;
            if (i % 2 == 0) {
                col0H += h + CARD_GAP;
            } else {
                col1H += h + CARD_GAP;
            }
        }
        if (col0H > 0.0f) col0H -= CARD_GAP;
        if (col1H > 0.0f) col1H -= CARD_GAP;

        float y0 = 0.0f;
        float y1 = 0.0f;
        for (int i = 0; i < count; i++) {
            boolean col1 = i % 2 == 1;
            float x = col1 ? CONTENT_X + colW + COL_GAP : CONTENT_X;
            float y = top + (col1 ? y1 : y0);
            float h = heights[i];
            if (y + h >= VIEW_Y - 4.0f && y <= VIEW_Y + v.viewH + 4.0f) {
                renderSettingsCard(v, mods.get(i), x, y, colW);
            }
            if (col1) {
                y1 += h + CARD_GAP;
            } else {
                y0 += h + CARD_GAP;
            }
        }
        return Math.max(col0H, col1H);
    }

    // ---- Themes page: our legacy themes + cover-accent settings ----

    private void applyThemeToGuiSettings(ThemeData theme) {
        GuiSettings ui = GuiSettings.INSTANCE;
        ui.accentColor.setArgb(theme.color(ThemeColor.ACCENT));
        ui.windowColor.setArgb(theme.color(ThemeColor.BACKGROUND));
        ui.sidebarColor.setArgb(ColorUtil.lerp(theme.color(ThemeColor.BACKGROUND), 0xFF000000, 0.30f));
        ui.cardColor.setArgb(theme.color(ThemeColor.SURFACE));
        ui.controlColor.setArgb(theme.color(ThemeColor.CONTROL));
        ui.primaryTextColor.setArgb(theme.color(ThemeColor.TEXT));
        ui.secondaryTextColor.setArgb(theme.color(ThemeColor.TEXT_DIM));
        ui.borderColor.setArgb(theme.color(ThemeColor.HAIRLINE));
        ConfigManager.save();
    }

    private float renderThemesPage(PageView v, float offsetY) {
        List<ThemeData> themes = new ArrayList<>(Presets.all());
        themes.addAll(ThemeManager.custom());
        ThemeData current = ThemeManager.current();

        float top = pageTop(v, offsetY);
        float gap = 8.0f;
        float cellW = (v.contentW - gap) * 0.5f;
        float cellH = 86.0f;
        float cy = top;

        for (int i = 0; i < themes.size(); i++) {
            ThemeData theme = themes.get(i);
            int col = i % 2;
            float x = CONTENT_X + col * (cellW + gap);
            float y = cy;

            if (y + cellH >= VIEW_Y - 4.0f && y <= VIEW_Y + v.viewH + 4.0f) {
                boolean on = theme == current;
                boolean hovered = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, y, cellW, cellH);
                if (hovered) {
                    v.cursor = StandardCursors.POINTING_HAND;
                }
                int base = ColorUtil.lerp(v.cardBase, v.controlBase, hovered ? 0.18f : 0.0f);
                Render2DEngine.drawRoundedRect(v.context, x, y, cellW, cellH, v.cardR,
                        ColorUtil.withAlpha(base, v.cardFillAlpha));
                Render2DEngine.drawRoundedOutline(v.context, x, y, cellW, cellH, v.cardR, on ? 1.2f : 1.0f,
                        on ? ColorUtil.multiplyAlpha(v.accent, 0.65f * v.masterAlpha) : v.subtleHairline);

                float px = x + 8.0f;
                float py = y + 8.0f;
                float pw = cellW - 16.0f;
                float ph = 36.0f;
                Render2DEngine.drawRoundedRect(v.context, px, py, pw, ph, 6.0f,
                        ColorUtil.withAlphaFloat(theme.color(ThemeColor.BACKGROUND) | 0xFF000000, v.masterAlpha));
                Render2DEngine.drawRoundedOutline(v.context, px, py, pw, ph, 6.0f, 1.0f,
                        ColorUtil.withAlphaFloat(theme.color(ThemeColor.TEXT), 0.16f * v.masterAlpha));
                Render2DEngine.drawRoundedRect(v.context, px + 8.0f, py + 8.0f, pw * 0.5f, 3.0f, 1.5f,
                        ColorUtil.withAlphaFloat(theme.color(ThemeColor.TEXT), v.masterAlpha));
                Render2DEngine.drawRoundedRect(v.context, px + 8.0f, py + 16.0f, pw * 0.3f, 3.0f, 1.5f,
                        ColorUtil.withAlphaFloat(theme.color(ThemeColor.ACCENT_2), v.masterAlpha));
                Render2DEngine.drawRoundedRect(v.context, px + 8.0f, py + ph - 13.0f, 16.0f, 8.0f, 3.0f,
                        ColorUtil.withAlphaFloat(theme.color(ThemeColor.ACCENT), v.masterAlpha));

                FontManager.SEMIBOLD.drawVCentered(v.context,
                        FontManager.SEMIBOLD.trimToWidth(theme.name, cellW - 20.0f, 12.0f),
                        x + 10.0f, y + 50.0f, 16.0f, 12.0f, on ? v.accent : v.textPrimary);
                FontManager.REGULAR.drawVCentered(v.context,
                        theme.builtin ? "Встроенная" : "Своя тема",
                        x + 10.0f, y + 66.0f, 14.0f, 10.0f, v.textSecondary);

                if (on && theme.builtin) {
                    IconManager.drawIcon(v.context, "check", x + cellW - 20.0f, y + 10.0f, 12.0f,
                            ColorUtil.multiplyAlpha(v.accent, v.masterAlpha));
                }

                final ThemeData target = theme;
                if (v.mouseInViewport) {
                    hitBoxes.add(new HitBox(x, y, cellW, cellH, true, (btn, mx2, my2) -> {
                        if (btn == 0 && ThemeManager.current() != target) {
                            ThemeManager.select(target);
                            applyThemeToGuiSettings(target);
                            NotificationManager.INSTANCE.push("theme", target.name, "тема применена",
                                    NotificationManager.Kind.INFO);
                        }
                        return btn == 0;
                    }));
                }

                if (!theme.builtin) {
                    float bx = x + cellW - 30.0f;
                    float by = y + 10.0f;
                    iconButton(v, bx - 26.0f, by, 22.0f, "copy", () -> {
                        ThemeData copy = ThemeManager.duplicate(target);
                        if (copy != null) {
                            NotificationManager.INSTANCE.push("theme.copy", copy.name, "копия темы создана",
                                    NotificationManager.Kind.INFO);
                        }
                    });
                    boolean confirming = target.name.equals(themeConfirmDelete)
                            && System.currentTimeMillis() - themeConfirmMs < 2500L;
                    boolean delHover = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, bx, by, 22.0f, 22.0f);
                    if (delHover) {
                        v.cursor = StandardCursors.POINTING_HAND;
                    }
                    Render2DEngine.drawRoundedRect(v.context, bx, by, 22.0f, 22.0f, 6.0f,
                            ColorUtil.withAlphaFloat(confirming ? ColorUtil.SCARLET_NEGATIVE : v.controlBase,
                                    (confirming ? 0.30f : delHover ? 0.95f : 0.72f) * v.masterAlpha));
                    IconManager.drawIcon(v.context, "x", bx + 5.0f, by + 5.0f, 12.0f,
                            confirming ? ColorUtil.SCARLET_NEGATIVE : (delHover ? v.textPrimary : v.textSecondary));
                    if (v.mouseInViewport) {
                        hitBoxes.add(new HitBox(bx, by, 22.0f, 22.0f, true, (btn, mx2, my2) -> {
                            if (btn == 0) {
                                if (target.name.equals(themeConfirmDelete)
                                        && System.currentTimeMillis() - themeConfirmMs < 2500L) {
                                    themeConfirmDelete = null;
                                    ThemeManager.delete(target);
                                    NotificationManager.INSTANCE.push("theme.del", target.name, "тема удалена",
                                            NotificationManager.Kind.WARNING);
                                } else {
                                    themeConfirmDelete = target.name;
                                    themeConfirmMs = System.currentTimeMillis();
                                }
                                return true;
                            }
                            return false;
                        }));
                    }
                }
            }

            if (col == 1) {
                cy += cellH + gap;
            }
        }
        if (themes.size() % 2 == 1) {
            cy += cellH + gap;
        }
        float contentBottom = cy - top;

        // cover-accent settings of the Interface module live here
        try {
            InterfaceModule iface = ModuleManager.get(InterfaceModule.class);
            updateModuleAnimations(iface, v.smooth, v.animSpeed, v.dt);
            float cardX = CONTENT_X;
            float cardY = top + contentBottom + 12.0f;
            float cardW = v.contentW;
            float innerX = cardX + CARD_PAD;
            float innerW = cardW - CARD_PAD * 2.0f;
            float settingsH = 0.0f;
            int vis = 0;
            for (Setting<?> s : iface.accentSettings()) {
                if (!s.isVisible()) {
                    continue;
                }
                if (vis > 0) settingsH += SETTING_GAP;
                settingsH += computeSettingHeight(s);
                vis++;
            }
            float cardH = CARD_PAD + 22.0f + 8.0f + settingsH + CARD_PAD;
            if (vis > 0 && cardY + cardH >= VIEW_Y - 4.0f && cardY <= VIEW_Y + v.viewH + 4.0f) {
                drawPageCard(v, cardX, cardY, cardW, cardH);
                FontManager.SEMIBOLD.drawVCentered(v.context, "Акцент по обложке трека",
                        innerX, cardY + CARD_PAD, 20.0f, 13.0f, v.textPrimary);
                IconManager.drawIcon(v.context, "palette", innerX + innerW - 14.0f, cardY + CARD_PAD + 3.0f, 14.0f,
                        ColorUtil.multiplyAlpha(v.accent, v.masterAlpha));
                float sy = cardY + CARD_PAD + 22.0f + 8.0f;
                for (Setting<?> s : iface.accentSettings()) {
                    if (!s.isVisible()) {
                        continue;
                    }
                    sy += renderStandaloneSetting(v, iface, s, innerX, sy, innerW) + SETTING_GAP;
                }
            }
            contentBottom += 12.0f + cardH;
        } catch (IllegalArgumentException ignored) {
        }
        return contentBottom;
    }

    // ---- Ambience page: master switch + expandable layer cards ----

    private String ambienceLayerTitle(int layer) {
        return switch (layer) {
            case Ambience.LAYER_SKY -> "Небо и свет";
            case Ambience.LAYER_SNOW -> "Снег и мороз";
            case Ambience.LAYER_LEAVES -> "Сезон и листья";
            case Ambience.LAYER_BLOOD -> "Кровавые цветы";
            case Ambience.LAYER_RAIN -> "Дождь и ветер";
            case Ambience.LAYER_WET -> "Мокрый грунт";
            case Ambience.LAYER_LIGHTNING -> "Молнии";
            case Ambience.LAYER_PARTICLES -> "Частицы воздуха";
            case Ambience.LAYER_GRADING -> "Цветокоррекция";
            case Ambience.LAYER_EVENTS -> "Всплески событий";
            default -> "";
        };
    }

    private String ambienceLayerIcon(int layer) {
        return switch (layer) {
            case Ambience.LAYER_SKY -> "eye";
            case Ambience.LAYER_SNOW -> "layers";
            case Ambience.LAYER_LEAVES -> "activity";
            case Ambience.LAYER_BLOOD -> "flask";
            case Ambience.LAYER_RAIN -> "wind";
            case Ambience.LAYER_WET -> "navigation";
            case Ambience.LAYER_LIGHTNING -> "gauge";
            case Ambience.LAYER_PARTICLES -> "gem";
            case Ambience.LAYER_GRADING -> "sliders";
            case Ambience.LAYER_EVENTS -> "trophy";
            default -> "eye";
        };
    }

    private float renderAmbiencePage(PageView v, float offsetY) {
        Ambience amb = ModuleManager.get(Ambience.class);
        updateModuleAnimations(amb, v.smooth, v.animSpeed, v.dt);

        float top = pageTop(v, offsetY);
        float x = CONTENT_X;
        float w = v.contentW;
        float y = top;

        // master switch
        float heroH = 48.0f;
        if (y + heroH >= VIEW_Y - 4.0f && y <= VIEW_Y + v.viewH + 4.0f) {
            boolean on = amb.isEnabled();
            int base = ColorUtil.lerp(v.cardBase, v.accent, on ? 0.12f : 0.0f);
            Render2DEngine.drawRoundedRect(v.context, x, y, w, heroH, v.cardR,
                    ColorUtil.withAlpha(base, v.cardFillAlpha));
            Render2DEngine.drawRoundedOutline(v.context, x, y, w, heroH, v.cardR, 1.0f,
                    on ? ColorUtil.multiplyAlpha(v.accent, 0.40f * v.masterAlpha) : v.subtleHairline);
            IconManager.drawIcon(v.context, "wind", x + 14.0f, y + (heroH - 17.0f) * 0.5f, 17.0f,
                    on ? ColorUtil.multiplyAlpha(v.accent, v.masterAlpha) : v.textSecondary);
            FontManager.SEMIBOLD.drawVCentered(v.context, "Атмосфера мира",
                    x + 40.0f, y + 7.0f, 18.0f, 13.0f, v.textPrimary);
            FontManager.REGULAR.drawVCentered(v.context,
                    FontManager.REGULAR.trimToWidth(amb.displayDescription(), w - 110.0f, 11.0f),
                    x + 40.0f, y + 25.0f, 15.0f, 11.0f, v.textSecondary);
            Render2DEngine.drawIos27Switch(v.context, x + w - 50.0f, y + (heroH - 20.0f) * 0.5f,
                    amb.getToggleAnim(), amb.getPressAnim(), v.winR, v.accent, v.controlBase,
                    v.subtleHairline, v.masterAlpha);
            if (v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, y, w, heroH)) {
                v.cursor = StandardCursors.POINTING_HAND;
            }
            if (v.mouseInViewport) {
                hitBoxes.add(new HitBox(x, y, w, heroH, true, (btn, mx2, my2) -> {
                    if (btn == 0) {
                        amb.setPressAnim(1.0f);
                        amb.toggle();
                        ConfigManager.save();
                        return true;
                    }
                    return false;
                }));
            }
        }
        y += heroH + 10.0f;

        for (int layer : AMBIENCE_LAYERS) {
            Setting<?>[] list = amb.layerSettings(layer);
            if (list.length == 0) {
                continue;
            }
            boolean on = amb.isLayerOn(layer);
            boolean open = ambienceOpenLayer == layer;
            float toggleAnim = ambLayerAnim.getOrDefault(layer, on ? 1.0f : 0.0f);
            toggleAnim = v.smooth ? MathUtil.approach(toggleAnim, on ? 1.0f : 0.0f, v.animSpeed, v.dt) : (on ? 1.0f : 0.0f);
            ambLayerAnim.put(layer, toggleAnim);

            float settingsH = 0.0f;
            int visCount = 0;
            if (open) {
                for (Setting<?> s : list) {
                    if (!s.isVisible()) {
                        continue;
                    }
                    if (visCount > 0) settingsH += SETTING_GAP;
                    settingsH += computeSettingHeight(s);
                    visCount++;
                }
            }
            float headerH = 34.0f;
            float cardH = CARD_PAD + headerH + (open && visCount > 0 ? 6.0f + settingsH : 0.0f) + CARD_PAD;
            float cardY = y;

            if (cardY + cardH >= VIEW_Y - 4.0f && cardY <= VIEW_Y + v.viewH + 4.0f) {
                int base = ColorUtil.lerp(v.cardBase, v.accent, on ? 0.06f : 0.0f);
                Render2DEngine.drawRoundedRect(v.context, x, cardY, w, cardH, v.cardR,
                        ColorUtil.withAlpha(base, v.cardFillAlpha));
                Render2DEngine.drawRoundedOutline(v.context, x, cardY, w, cardH, v.cardR, 1.0f,
                        on ? ColorUtil.multiplyAlpha(v.accent, 0.34f * v.masterAlpha) : v.subtleHairline);

                float hy = cardY + CARD_PAD;
                IconManager.drawIcon(v.context, ambienceLayerIcon(layer), x + 12.0f, hy + (headerH - 15.0f) * 0.5f, 15.0f,
                        on ? ColorUtil.multiplyAlpha(v.accent, v.masterAlpha) : v.textSecondary);
                FontManager.SEMIBOLD.drawVCentered(v.context, ambienceLayerTitle(layer),
                        x + 34.0f, hy, headerH, 12.5f, on ? v.textPrimary : v.textSecondary);
                String countText = String.valueOf(list.length);
                float countW = FontManager.MONO.getWidth(countText, 10.5f);
                FontManager.MONO.drawVCentered(v.context, countText,
                        x + w - 66.0f - countW, hy, headerH, 10.5f, v.textSecondary);
                IconManager.drawIcon(v.context, open ? "chevron_down" : "chevron_right",
                        x + w - 58.0f, hy + (headerH - 12.5f) * 0.5f, 12.5f,
                        open ? ColorUtil.multiplyAlpha(v.accent, v.masterAlpha) : v.textSecondary);
                Render2DEngine.drawIos27Switch(v.context, x + w - 50.0f, hy + (headerH - 20.0f) * 0.5f,
                        toggleAnim, 0.0f, v.winR, v.accent, v.controlBase, v.subtleHairline, v.masterAlpha);

                if (v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, cardY, w, CARD_PAD + headerH)) {
                    v.cursor = StandardCursors.POINTING_HAND;
                }
                final int lay = layer;
                if (v.mouseInViewport) {
                    hitBoxes.add(new HitBox(x, cardY, w - 56.0f, CARD_PAD + headerH, true, (btn, mx2, my2) -> {
                        if (btn == 0 || btn == 1) {
                            ambienceOpenLayer = open ? -1 : lay;
                            pageScrollTarget = MathUtil.clamp(pageScrollTarget, 0.0f, pageMaxScroll);
                            return true;
                        }
                        return false;
                    }));
                    hitBoxes.add(new HitBox(x + w - 56.0f, cardY, 56.0f, CARD_PAD + headerH, true, (btn, mx2, my2) -> {
                        if (btn == 0) {
                            amb.toggleLayer(lay);
                            ConfigManager.save();
                            return true;
                        }
                        return false;
                    }));
                }

                if (open && visCount > 0) {
                    float sy = hy + headerH + 6.0f;
                    float innerX = x + CARD_PAD;
                    float innerW = w - CARD_PAD * 2.0f;
                    for (Setting<?> s : list) {
                        if (!s.isVisible()) {
                            continue;
                        }
                        sy += renderStandaloneSetting(v, amb, s, innerX, sy, innerW) + SETTING_GAP;
                    }
                }
            }
            y += cardH + 8.0f;
        }
        return (y - 8.0f) - top;
    }

    // ---- Configs page ----

    private void createConfigFromInput() {
        String name = configNameInput.toString();
        if (zombie.client.config.ConfigManager.save(name)) {
            configNameInput.setLength(0);
            configNameInput.append(zombie.client.config.ConfigManager.suggestName());
            configMsg = "Конфиг «" + zombie.client.config.ConfigManager.clean(name) + "» сохранён";
            configMsgBad = false;
            configMsgMs = System.currentTimeMillis();
        } else {
            configMsg = zombie.client.config.ConfigManager.writeRefusal(name);
            configMsgBad = true;
            configMsgMs = System.currentTimeMillis();
        }
    }

    private void confirmConfigRename() {
        if (configRenameFrom == null) {
            return;
        }
        String from = configRenameFrom;
        String to = configRenameInput.toString();
        String refusal = zombie.client.config.ConfigManager.refusal(to);
        if (refusal != null) {
            configMsg = refusal;
            configMsgBad = true;
            configMsgMs = System.currentTimeMillis();
            return;
        }
        if (zombie.client.config.ConfigManager.rename(from, to)) {
            configMsg = "Конфиг переименован в «" + zombie.client.config.ConfigManager.clean(to) + "»";
            configMsgBad = false;
            configRenameFrom = null;
        } else {
            configMsg = "Не удалось переименовать конфиг";
            configMsgBad = true;
        }
        configMsgMs = System.currentTimeMillis();
    }

    private float renderConfigsPage(PageView v, float offsetY) {
        float top = pageTop(v, offsetY);
        float x = CONTENT_X;
        float w = v.contentW;
        float y = top;

        drawHint(v, x, y, w, "Введите имя и нажмите «Создать» или положите .ac файлы в папку");
        y += 20.0f;
        y += drawStatusLine(v, x, y, w, configMsg, configMsgMs, configMsgBad);

        float createW = 84.0f;
        float folderW = 64.0f;
        float fieldW = Math.max(80.0f, w - createW - folderW - 16.0f);
        textField(v, x, y, fieldW, 30.0f, configNameInput, "Имя нового конфига", TextFocus.CONFIG_NAME);
        miniButton(v, x + fieldW + 8.0f, y, createW, 30.0f, "Создать", true, this::createConfigFromInput);
        miniButton(v, x + w - folderW, y, folderW, 30.0f, "Папка", false, () -> {
            zombie.client.config.ConfigManager.openFolder();
            configMsg = "Открыта папка конфигов";
            configMsgBad = false;
            configMsgMs = System.currentTimeMillis();
        });
        y += 38.0f;

        List<zombie.client.config.ConfigManager.Entry> list = zombie.client.config.ConfigManager.list();
        String active = zombie.client.config.ConfigManager.active() == null ? "" : zombie.client.config.ConfigManager.active();
        if (list.isEmpty()) {
            float mid = x + w * 0.5f;
            IconManager.drawIcon(v.context, "layers", mid - 11.0f, y + 14.0f, 22.0f, v.textSecondary);
            FontManager.SEMIBOLD.drawCentered(v.context, "Конфигов пока нет", mid, y + 40.0f, 18.0f, 13.0f, v.textSecondary);
            FontManager.REGULAR.drawCentered(v.context, "Создайте первый кнопкой выше", mid, y + 58.0f, 15.0f, 11.0f, v.textSecondary);
            y += 86.0f;
        } else {
            long now = System.currentTimeMillis();
            if (configConfirmDelete != null && now - configConfirmMs > 2500L) {
                configConfirmDelete = null;
            }
            for (zombie.client.config.ConfigManager.Entry entry : list) {
                boolean isActive = entry.name().equalsIgnoreCase(active);
                float rowH = 44.0f;
                float rowY = y;
                boolean renaming = entry.name().equals(configRenameFrom);
                String deleteLabel = entry.name().equals(configConfirmDelete) ? "Точно?" : "Удалить";
                if (rowY + rowH >= VIEW_Y - 4.0f && rowY <= VIEW_Y + v.viewH + 4.0f) {
                    int base = ColorUtil.lerp(v.cardBase, v.accent, isActive ? 0.10f : 0.0f);
                    Render2DEngine.drawRoundedRect(v.context, x, rowY, w, rowH, v.cardR,
                            ColorUtil.withAlpha(base, v.cardFillAlpha));
                    Render2DEngine.drawRoundedOutline(v.context, x, rowY, w, rowH, v.cardR, 1.0f,
                            isActive ? ColorUtil.multiplyAlpha(v.accent, 0.40f * v.masterAlpha) : v.subtleHairline);
                    float mid = rowY + rowH * 0.5f;
                    float right = x + w - 10.0f;

                    if (renaming) {
                        float okW = 44.0f;
                        float cancelW = 52.0f;
                        float delW = FontManager.MEDIUM.getWidth(deleteLabel, 11.0f) + 20.0f;
                        textField(v, x + 10.0f, rowY + 7.0f, Math.max(60.0f, right - delW - cancelW - okW - 44.0f), 30.0f,
                                configRenameInput, entry.name(), TextFocus.CONFIG_RENAME);
                        miniButton(v, right - delW - cancelW - okW - 16.0f, rowY + 7.0f, okW, 30.0f, "ОК", true, this::confirmConfigRename);
                        miniButton(v, right - delW - cancelW - 8.0f, rowY + 7.0f, cancelW, 30.0f, "Отмена", false, () -> {
                            configRenameFrom = null;
                            if (textFocus == TextFocus.CONFIG_RENAME) {
                                finishTextEdit();
                            }
                        });
                    } else {
                        float delW = FontManager.MEDIUM.getWidth(deleteLabel, 11.0f) + 20.0f;
                        boolean confirming = entry.name().equals(configConfirmDelete);
                        if (v.mouseInViewport) {
                            hitBoxes.add(new HitBox(right - delW, rowY + 7.0f, delW, 30.0f, true, (btn, mx2, my2) -> {
                                if (btn == 0) {
                                    if (confirming) {
                                        configConfirmDelete = null;
                                        zombie.client.config.ConfigManager.delete(entry.name());
                                        configMsg = "Конфиг «" + entry.name() + "» удалён";
                                        configMsgBad = false;
                                        configMsgMs = System.currentTimeMillis();
                                    } else {
                                        configConfirmDelete = entry.name();
                                        configConfirmMs = System.currentTimeMillis();
                                    }
                                    return true;
                                }
                                return false;
                            }));
                        }
                        boolean delHover = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, right - delW, rowY + 7.0f, delW, 30.0f);
                        if (delHover) {
                            v.cursor = StandardCursors.POINTING_HAND;
                        }
                        Render2DEngine.drawRoundedRect(v.context, right - delW, rowY + 7.0f, delW, 30.0f, Math.min(v.ctrlR, 7.0f),
                                ColorUtil.withAlphaFloat(confirming ? ColorUtil.SCARLET_NEGATIVE : v.controlBase,
                                        (confirming ? 0.28f : delHover ? 0.95f : 0.72f) * v.masterAlpha));
                        FontManager.MEDIUM.drawCentered(v.context, deleteLabel, right - delW * 0.5f, rowY + 7.0f, 30.0f, 11.0f,
                                confirming ? ColorUtil.SCARLET_NEGATIVE : (delHover ? v.textPrimary : v.textSecondary));
                        right -= delW + 8.0f;

                        miniButton(v, right - 48.0f, rowY + 7.0f, 48.0f, 30.0f, "Изм.", false, () -> {
                            configRenameFrom = entry.name();
                            configRenameInput.setLength(0);
                            configRenameInput.append(entry.name());
                            textFocus = TextFocus.CONFIG_RENAME;
                            editingString = null;
                            searchFocused = false;
                        });
                        right -= 56.0f;

                        float loadW = Math.max(64.0f, FontManager.MEDIUM.getWidth("Загрузить", 11.0f) + 20.0f);
                        if (isActive) {
                            drawBadge(v, right, mid, "Активен", v.accent);
                        } else {
                            miniButton(v, right - loadW, rowY + 7.0f, loadW, 30.0f, "Загрузить", true, () -> loadConfigEntry(entry.name()));
                        }
                        right -= loadW + 8.0f;

                        FontManager.SEMIBOLD.drawVCentered(v.context,
                                FontManager.SEMIBOLD.trimToWidth(entry.name(), Math.max(30.0f, right - x - 12.0f), 12.5f),
                                x + 12.0f, rowY + 6.0f, 16.0f, 12.5f, isActive ? v.accent : v.textPrimary);
                        FontManager.REGULAR.drawVCentered(v.context,
                                zombie.client.config.ConfigManager.describeTime(entry.modified()),
                                x + 12.0f, rowY + 23.0f, 14.0f, 10.5f, v.textSecondary);

                        if (v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, rowY, w, rowH)) {
                            v.cursor = StandardCursors.POINTING_HAND;
                        }
                        if (v.mouseInViewport && !isActive) {
                            hitBoxes.add(new HitBox(x, rowY, Math.max(20.0f, right - x), rowH, true, (btn, mx2, my2) -> {
                                if (btn == 0) {
                                    loadConfigEntry(entry.name());
                                    return true;
                                }
                                return false;
                            }));
                        }
                    }
                }
                y += rowH + 6.0f;
            }
        }
        return (y - top) - 6.0f;
    }

    private void loadConfigEntry(String name) {
        if (zombie.client.config.ConfigManager.load(name)) {
            configMsg = "Загружен конфиг «" + name + "»";
            configMsgBad = false;
        } else {
            configMsg = "Не удалось прочитать конфиг «" + name + "»";
            configMsgBad = true;
        }
        configMsgMs = System.currentTimeMillis();
        resetCardLayoutInitialization();
    }

    // ---- Accounts page (our AccountManager, aqua widgets) ----

    private void addAccountFromInput() {
        String name = accountNameInput.toString().trim();
        if (!AccountManager.validName(name)) {
            accountMsg = "Ник: 3–16 символов, латиница, цифры и _";
            accountMsgBad = true;
        } else if (AccountManager.INSTANCE.add(name)) {
            accountNameInput.setLength(0);
            accountMsg = "Аккаунт «" + name + "» добавлен";
            accountMsgBad = false;
        } else {
            accountMsg = "Такой аккаунт уже сохранён";
            accountMsgBad = true;
        }
        accountMsgMs = System.currentTimeMillis();
    }

    private float renderAccountsPage(PageView v, float offsetY) {
        AccountManager am = AccountManager.INSTANCE;
        float top = pageTop(v, offsetY);
        float x = CONTENT_X;
        float w = v.contentW;
        float y = top;

        // original (launcher) account hero
        float heroH = 54.0f;
        if (y + heroH >= VIEW_Y - 4.0f && y <= VIEW_Y + v.viewH + 4.0f) {
            boolean originalActive = am.originalActive();
            int base = ColorUtil.lerp(v.cardBase, v.accent, originalActive ? 0.08f : 0.0f);
            Render2DEngine.drawRoundedRect(v.context, x, y, w, heroH, v.cardR,
                    ColorUtil.withAlpha(base, v.cardFillAlpha));
            Render2DEngine.drawRoundedOutline(v.context, x, y, w, heroH, v.cardR, 1.0f,
                    originalActive ? ColorUtil.multiplyAlpha(v.accent, 0.36f * v.masterAlpha) : v.subtleHairline);
            Render2DEngine.drawRoundedRect(v.context, x + 12.0f, y + 10.0f, 34.0f, 34.0f, 17.0f,
                    ColorUtil.withAlphaFloat(v.accent, 0.18f * v.masterAlpha));
            IconManager.drawIcon(v.context, "user", x + 12.0f + 10.0f, y + 10.0f + 10.0f, 14.0f,
                    ColorUtil.multiplyAlpha(v.accent, v.masterAlpha));
            FontManager.SEMIBOLD.drawVCentered(v.context,
                    FontManager.SEMIBOLD.trimToWidth(am.originalName(), w - 180.0f, 13.0f),
                    x + 56.0f, y + 8.0f, 18.0f, 13.0f, v.textPrimary);
            FontManager.REGULAR.drawVCentered(v.context, "Аккаунт запуска",
                    x + 56.0f, y + 27.0f, 15.0f, 11.0f, v.textSecondary);
            if (originalActive) {
                drawBadge(v, x + w - 12.0f, y + heroH * 0.5f, "Активен", v.accent);
            } else {
                float bw = 92.0f;
                float bh = 28.0f;
                miniButton(v, x + w - 12.0f - bw, y + (heroH - bh) * 0.5f, bw, bh, "Вернуть", true, () -> {
                    am.restoreOriginal();
                    accountMsg = "Вернут аккаунт запуска";
                    accountMsgBad = false;
                    accountMsgMs = System.currentTimeMillis();
                });
            }
        }
        y += heroH + 10.0f;

        y += drawStatusLine(v, x, y, w, accountMsg, accountMsgMs, accountMsgBad);

        // add account row
        float randW = 92.0f;
        float addW = 92.0f;
        float fieldW = Math.max(80.0f, w - randW - addW - 16.0f);
        textField(v, x, y, fieldW, 30.0f, accountNameInput, "Новый ник (3–16)", TextFocus.ACCOUNT_NAME);
        miniButton(v, x + fieldW + 8.0f, y, randW, 30.0f, "Случайно", false, () -> {
            accountNameInput.setLength(0);
            accountNameInput.append(am.randomName());
        });
        miniButton(v, x + w - addW, y, addW, 30.0f, "Добавить", true, this::addAccountFromInput);
        y += 38.0f;

        textField(v, x, y, w, 26.0f, accountSearchInput, "Поиск аккаунтов", TextFocus.ACCOUNT_SEARCH);
        y += 34.0f;

        String query = accountSearchInput.toString().trim().toLowerCase(java.util.Locale.ROOT);
        List<AccountManager.Account> accounts = am.accounts();
        long now = System.currentTimeMillis();
        if (accountConfirmDelete != null && now - accountConfirmMs > 2500L) {
            accountConfirmDelete = null;
        }
        java.text.SimpleDateFormat dateFmt = new java.text.SimpleDateFormat("dd.MM HH:mm", java.util.Locale.ROOT);
        int shown = 0;
        for (AccountManager.Account account : accounts) {
            if (!query.isEmpty() && !account.name().toLowerCase(java.util.Locale.ROOT).contains(query)) {
                continue;
            }
            shown++;
            float rowH = 44.0f;
            float rowY = y;
            boolean isActive = am.isActive(account.name());
            if (rowY + rowH >= VIEW_Y - 4.0f && rowY <= VIEW_Y + v.viewH + 4.0f) {
                int base = ColorUtil.lerp(v.cardBase, v.accent, isActive ? 0.10f : 0.0f);
                Render2DEngine.drawRoundedRect(v.context, x, rowY, w, rowH, v.cardR,
                        ColorUtil.withAlpha(base, v.cardFillAlpha));
                Render2DEngine.drawRoundedOutline(v.context, x, rowY, w, rowH, v.cardR, 1.0f,
                        isActive ? ColorUtil.multiplyAlpha(v.accent, 0.40f * v.masterAlpha) : v.subtleHairline);

                Render2DEngine.drawRoundedRect(v.context, x + 12.0f, rowY + 9.0f, 26.0f, 26.0f, 8.0f,
                        ColorUtil.withAlphaFloat(isActive ? v.accent : v.controlBase,
                                (isActive ? 0.30f : 0.85f) * v.masterAlpha));
                IconManager.drawIcon(v.context, "user", x + 12.0f + 7.0f, rowY + 9.0f + 7.0f, 12.0f,
                        isActive ? ColorUtil.multiplyAlpha(v.accent, v.masterAlpha) : v.textSecondary);

                float right = x + w - 12.0f;
                String deleteLabel = account.name().equals(accountConfirmDelete) ? "Точно?" : "Удалить";
                float delW = FontManager.MEDIUM.getWidth(deleteLabel, 11.0f) + 20.0f;
                boolean confirming = account.name().equals(accountConfirmDelete);
                boolean delHover = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, right - delW, rowY + 7.0f, delW, 30.0f);
                if (delHover) {
                    v.cursor = StandardCursors.POINTING_HAND;
                }
                Render2DEngine.drawRoundedRect(v.context, right - delW, rowY + 7.0f, delW, 30.0f, Math.min(v.ctrlR, 7.0f),
                        ColorUtil.withAlphaFloat(confirming ? ColorUtil.SCARLET_NEGATIVE : v.controlBase,
                                (confirming ? 0.28f : delHover ? 0.95f : 0.72f) * v.masterAlpha));
                FontManager.MEDIUM.drawCentered(v.context, deleteLabel, right - delW * 0.5f, rowY + 7.0f, 30.0f, 11.0f,
                        confirming ? ColorUtil.SCARLET_NEGATIVE : (delHover ? v.textPrimary : v.textSecondary));
                final String accName = account.name();
                if (v.mouseInViewport) {
                    hitBoxes.add(new HitBox(right - delW, rowY + 7.0f, delW, 30.0f, true, (btn, mx2, my2) -> {
                        if (btn == 0) {
                            if (accName.equals(accountConfirmDelete)
                                    && System.currentTimeMillis() - accountConfirmMs < 2500L) {
                                accountConfirmDelete = null;
                                am.remove(accName);
                                accountMsg = "Аккаунт «" + accName + "» удалён";
                                accountMsgBad = false;
                                accountMsgMs = System.currentTimeMillis();
                            } else {
                                accountConfirmDelete = accName;
                                accountConfirmMs = System.currentTimeMillis();
                            }
                            return true;
                        }
                        return false;
                    }));
                }
                right -= delW + 8.0f;

                if (isActive) {
                    drawBadge(v, right, rowY + rowH * 0.5f, "Активен", v.accent);
                } else {
                    miniButton(v, right - 62.0f, rowY + 7.0f, 62.0f, 30.0f, "Войти", true, () -> loginAccount(accName));
                }
                right -= 70.0f;

                FontManager.SEMIBOLD.drawVCentered(v.context,
                        FontManager.SEMIBOLD.trimToWidth(account.name(), Math.max(30.0f, right - x - 50.0f), 12.5f),
                        x + 48.0f, rowY + 6.0f, 16.0f, 12.5f, isActive ? v.accent : v.textPrimary);
                FontManager.REGULAR.drawVCentered(v.context,
                        "добавлен " + dateFmt.format(new java.util.Date(account.added())),
                        x + 48.0f, rowY + 23.0f, 14.0f, 10.5f, v.textSecondary);

                if (!isActive && v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, rowY, w, rowH)) {
                    v.cursor = StandardCursors.POINTING_HAND;
                }
                if (!isActive && v.mouseInViewport) {
                    hitBoxes.add(new HitBox(x, rowY, Math.max(20.0f, right - x), rowH, true, (btn, mx2, my2) -> {
                        if (btn == 0) {
                            loginAccount(accName);
                            return true;
                        }
                        return false;
                    }));
                }
            }
            y += rowH + 6.0f;
        }
        if (shown == 0) {
            FontManager.REGULAR.drawCentered(v.context,
                    query.isEmpty() ? "Сохранённых аккаунтов пока нет" : "Ничего не найдено",
                    x + w * 0.5f, y + 4.0f, 18.0f, 12.0f, v.textSecondary);
            y += 26.0f;
        }
        return (y - top) - 6.0f;
    }

    private void loginAccount(String name) {
        AccountManager.INSTANCE.login(name);
        accountMsg = "Аккаунт «" + name + "»";
        accountMsgBad = false;
        accountMsgMs = System.currentTimeMillis();
    }

    // ---- Keys page: every module bind, click to rebind, right-click to clear ----

    private float renderKeysPage(PageView v, float offsetY) {
        float top = pageTop(v, offsetY);
        float x = CONTENT_X;
        float w = v.contentW;
        float y = top;

        drawHint(v, x, y, w, "Нажмите строку, чтобы сменить клавишу. Правая кнопка — сбросить бинд");
        y += 22.0f;

        List<Module> bound = new ArrayList<>();
        for (Module m : ModuleManager.all()) {
            if (!m.isSettingsOnly()) {
                bound.add(m);
            }
        }
        if (bound.isEmpty()) {
            FontManager.SEMIBOLD.drawCentered(v.context, "Модулей нет", x + w * 0.5f, y + 30.0f, 18.0f, 13.0f, v.textSecondary);
            y += 60.0f;
            return y - top;
        }

        float rowH = 38.0f;
        for (Module m : bound) {
            float rowY = y;
            boolean listening = listeningModule == m;
            if (rowY + rowH >= VIEW_Y - 4.0f && rowY <= VIEW_Y + v.viewH + 4.0f) {
                boolean hovered = v.mouseInViewport && MathUtil.isHovered(v.lx, v.ly, x, rowY, w, rowH);
                if (hovered) {
                    v.cursor = StandardCursors.POINTING_HAND;
                }
                int base = ColorUtil.lerp(v.cardBase, v.controlBase, (hovered || listening) ? 0.16f : 0.0f);
                Render2DEngine.drawRoundedRect(v.context, x, rowY, w, rowH, v.cardR,
                        ColorUtil.withAlpha(base, v.cardFillAlpha));
                Render2DEngine.drawRoundedOutline(v.context, x, rowY, w, rowH, v.cardR, 1.0f,
                        listening ? ColorUtil.multiplyAlpha(v.accent, 0.70f * v.masterAlpha) : v.subtleHairline);

                Render2DEngine.drawRoundedRect(v.context, x + 14.0f, rowY + rowH * 0.5f - 3.0f, 6.0f, 6.0f, 3.0f,
                        ColorUtil.multiplyAlpha(m.isEnabled() ? v.accent : v.controlBase,
                                (m.isEnabled() ? 1.0f : 0.8f) * v.masterAlpha));

                FontManager.SEMIBOLD.drawVCentered(v.context,
                        FontManager.SEMIBOLD.trimToWidth(Lang.t(m.getName()), w - 170.0f, 12.5f),
                        x + 28.0f, rowY + 4.0f, 16.0f, 12.5f, m.isEnabled() ? v.textPrimary : v.textSecondary);
                FontManager.REGULAR.drawVCentered(v.context, m.getCategory().getDisplayName(),
                        x + 28.0f, rowY + 20.0f, 14.0f, 10.5f, v.textSecondary);

                String keyText = listening ? "..." : (m.hasKeyBind() ? KeybindUtil.formatKey(m.getKeyBind()) : "—");
                float keyW = Math.max(46.0f, FontManager.MONO.getWidth(keyText, 11.0f) + 18.0f);
                float keyH = 22.0f;
                float keyX = x + w - 12.0f - keyW;
                float keyY = rowY + (rowH - keyH) * 0.5f;
                Render2DEngine.drawRoundedRect(v.context, keyX, keyY, keyW, keyH, Math.min(v.ctrlR, 6.0f),
                        ColorUtil.withAlphaFloat(ColorUtil.lerp(v.controlBase, v.accent, listening ? 0.35f : 0.0f),
                                ColorUtil.alphaFloat(v.controlBase) * v.masterAlpha));
                Render2DEngine.drawRoundedOutline(v.context, keyX, keyY, keyW, keyH, Math.min(v.ctrlR, 6.0f), 1.0f,
                        listening ? ColorUtil.multiplyAlpha(v.accent, 0.80f * v.masterAlpha) : v.subtleHairline);
                FontManager.MONO.drawCentered(v.context, keyText, keyX + keyW * 0.5f, keyY, keyH, 11.0f,
                        listening ? ColorUtil.multiplyAlpha(v.accent, v.masterAlpha) : v.textSecondary);

                if (v.mouseInViewport) {
                    hitBoxes.add(new HitBox(x, rowY, w, rowH, true, (btn, mx2, my2) -> {
                        if (btn == 0) {
                            listeningKeybindSetting = null;
                            listeningModule = (listeningModule == m) ? null : m;
                            return true;
                        } else if (btn == 1) {
                            m.setKeyBind(BindSetting.NONE);
                            NotificationManager.INSTANCE.onModuleKeybindChanged(m, "", true);
                            ConfigManager.save();
                            return true;
                        }
                        return false;
                    }));
                }
            }
            y += rowH + 5.0f;
        }
        return (y - top) - 5.0f;
    }


    private Cursor renderModuleViewport(
            DrawContext context,
            float contentW, float viewH,
            float lx, float ly, float dt, boolean smooth, float animSpeed,
            float cardR, float ctrlR, float barR, float winR,
            int accent, int cardFillAlpha, int cardBase, int controlBase,
            int textPrimary, int textSecondary, int subtleHairline, boolean hasOutline, float masterAlpha,
            boolean allowHoverCursor,
            Cursor cursor
    ) {
        GuiSettings ui = GuiSettings.INSTANCE;
        Category scrollKey = !searchQuery.trim().isEmpty() ? Category.COMBAT : selectedCategory;

        List<Module> modules = modulesFor(selectedCategory, searchQuery, filterOnlyActive);
        float colW = (contentW - COL_GAP) * 0.5f;

        float col0H = 0.0f;
        float col1H = 0.0f;
        int count = modules.size();
        float[] cardHeights = new float[count];
        float[] localTargetY = new float[count];
        boolean[] assignCol1 = new boolean[count];

        for (int i = 0; i < count; i++) {
            Module m = modules.get(i);
            updateModuleAnimations(m, smooth, animSpeed, dt);
            float h = computeCardHeight(m, ui.showDescriptions.getValue());
            cardHeights[i] = h;
            boolean col1 = (i % 2 == 1);
            assignCol1[i] = col1;
            if (!col1) {
                localTargetY[i] = col0H;
                col0H += h + CARD_GAP;
            } else {
                localTargetY[i] = col1H;
                col1H += h + CARD_GAP;
            }
        }
        if (col0H > 0.0f) col0H -= CARD_GAP;
        if (col1H > 0.0f) col1H -= CARD_GAP;

        float contentHeight = Math.max(col0H, col1H);
        currentMaxScroll = Math.max(0.0f, contentHeight - viewH);

        float targetScroll = MathUtil.clamp(targetScrollByCat.getOrDefault(scrollKey, 0.0f), 0.0f, currentMaxScroll);
        targetScrollByCat.put(scrollKey, targetScroll);

        float visualScroll = ui.smoothScroll.getValue()
                ? MathUtil.approach(visualScrollByCat.getOrDefault(scrollKey, 0.0f), targetScroll, 16.0f, dt)
                : targetScroll;
        visualScroll = MathUtil.clamp(visualScroll, 0.0f, currentMaxScroll);
        visualScrollByCat.put(scrollKey, visualScroll);

        float easedPage = MathUtil.easeOutQuint(pageTransition);
        float pageOffsetY = (1.0f - easedPage) * 14.0f * pageTransitionDir;
        float pageAlpha = masterAlpha * (0.22f + 0.78f * easedPage);

        boolean mouseInViewport = allowHoverCursor
                && MathUtil.isHovered(lx, ly, CONTENT_X, VIEW_Y, contentW, viewH);

        Render2DEngine.pushScissor(context, CONTENT_X, VIEW_Y, contentW, viewH);

        if (modules.isEmpty()) {
            String emptyMsg = !searchQuery.trim().isEmpty()
                    ? "Ничего не найдено по запросу «" + searchQuery.trim() + "»"
                    : "В этой категории пока нет модулей";
            FontManager.REGULAR.drawCentered(
                    context, emptyMsg,
                    CONTENT_X + contentW * 0.5f, VIEW_Y + pageOffsetY, viewH * 0.72f, 12.5f,
                    ColorUtil.multiplyAlpha(textSecondary, 0.25f + 0.75f * easedPage)
            );
        } else {
            for (int i = 0; i < count; i++) {
                Module m = modules.get(i);
                float cardH = cardHeights[i];
                boolean col1 = assignCol1[i];
                float targetX = col1 ? (CONTENT_X + colW + COL_GAP) : CONTENT_X;
                float targetRelY = localTargetY[i];

                if (!m.isLayoutInitialized() || !smooth || resizingByTriangle) {
                    m.setAnimX(targetX);
                    m.setAnimY(targetRelY);
                    m.setLayoutInitialized(true);
                } else {
                    m.setAnimX(MathUtil.approach(m.getAnimX(), targetX, animSpeed * 1.45f, dt));
                    m.setAnimY(MathUtil.approach(m.getAnimY(), targetRelY, animSpeed * 1.45f, dt));
                }

                float cardX = m.getAnimX();
                float cardY = VIEW_Y - visualScroll + m.getAnimY() + pageOffsetY;

                if (cardY + cardH >= VIEW_Y - 4.0f && cardY <= VIEW_Y + viewH + 4.0f) {
                    int pageCardFillAlpha = Math.round(cardFillAlpha * (0.22f + 0.78f * easedPage));
                    cursor = renderCard(
                            context, m, cardX, cardY, colW, cardH,
                            lx, ly, mouseInViewport, dt, smooth, animSpeed,
                            cardR, ctrlR, barR, winR,
                            accent, pageCardFillAlpha, cardBase, controlBase,
                            ColorUtil.multiplyAlpha(textPrimary, 0.22f + 0.78f * easedPage),
                            ColorUtil.multiplyAlpha(textSecondary, 0.22f + 0.78f * easedPage),
                            ColorUtil.multiplyAlpha(subtleHairline, 0.22f + 0.78f * easedPage),
                            hasOutline, pageAlpha,
                            cursor
                    );
                }
            }
        }

        Render2DEngine.popScissor(context);

        if (currentMaxScroll > 1.0f) {
            float trackH = viewH - 8.0f;
            float trackY = VIEW_Y + 4.0f;
            float thumbRatio = MathUtil.clamp(viewH / (contentHeight + 0.001f), 0.12f, 1.0f);
            float thumbH = Math.max(22.0f, trackH * thumbRatio);
            float scrollFrac = visualScroll / currentMaxScroll;
            float thumbY = trackY + (trackH - thumbH) * scrollFrac;
            float sbX = CONTENT_X + contentW + 3.5f;
            Render2DEngine.drawRoundedRect(
                    context, sbX, thumbY, 2.5f, thumbH, barR,
                    ColorUtil.multiplyAlpha(ui.secondaryTextColor.getArgb(), 0.36f * masterAlpha)
            );
        }

        return cursor;
    }

    private void updateModuleAnimations(Module m, boolean smooth, float animSpeed, float dt) {
        float toggleTarget = m.isEnabled() ? 1.0f : 0.0f;
        m.setToggleAnim(smooth ? MathUtil.approach(m.getToggleAnim(), toggleTarget, animSpeed, dt) : toggleTarget);
        m.setPressAnim(MathUtil.approach(m.getPressAnim(), 0.0f, animSpeed * 1.4f, dt));

        float expandTarget = m.isExpanded() ? 1.0f : 0.0f;
        m.setExpandAnim(smooth ? MathUtil.approach(m.getExpandAnim(), expandTarget, animSpeed, dt) : expandTarget);

        for (Setting s : m.getSettings()) {
            updateSettingAnimations(s, smooth, animSpeed, dt);
        }
    }

    private void updateSettingAnimations(Setting s, boolean smooth, float animSpeed, float dt) {
        if (s instanceof BoolSetting bs) {
            float bt = bs.getValue() ? 1.0f : 0.0f;
            bs.setAnimProgress(smooth ? MathUtil.approach(bs.getAnimProgress(), bt, animSpeed, dt) : bt);
            bs.setPressProgress(MathUtil.approach(bs.getPressProgress(), 0.0f, animSpeed * 1.4f, dt));
        } else if (s instanceof NumberSetting ss) {
            float st = ss.getFraction();
            ss.setVisualFraction(smooth ? MathUtil.approach(ss.getVisualFraction(), st, animSpeed * 1.35f, dt) : st);
        } else if (s instanceof ColorSetting cs) {
            float ct = cs.isExpanded() ? 1.0f : 0.0f;
            cs.setExpandProgress(smooth ? MathUtil.approach(cs.getExpandProgress(), ct, animSpeed, dt) : ct);
        } else if (s instanceof MultiSetting ms) {
            float mt = ms.isExpanded() ? 1.0f : 0.0f;
            ms.setExpandProgress(smooth ? MathUtil.approach(ms.getExpandProgress(), mt, animSpeed, dt) : mt);
        } else if (s instanceof ElementGroupSetting grp) {
            updateSettingAnimations(grp.getToggleSetting(), smooth, animSpeed, dt);
            float gt = grp.isExpanded() ? 1.0f : 0.0f;
            grp.setExpandProgress(smooth ? MathUtil.approach(grp.getExpandProgress(), gt, animSpeed, dt) : gt);
            for (Setting sub : grp.getSubSettings()) {
                updateSettingAnimations(sub, smooth, animSpeed, dt);
            }
        }
    }

    private float computeCardHeight(Module m, boolean showDesc) {
        boolean hasDesc = showDesc && m.displayDescription() != null && !m.displayDescription().isEmpty();
        float headerBlockH = hasDesc ? 36.0f : 22.0f;

        float settingsH = computeFullSettingsHeight(m);
        float expand = m.getExpandAnim();
        float expandedPart = (settingsH > 0.0f && expand > 0.002f)
                ? (8.0f + settingsH) * expand
                : 0.0f;

        return CARD_PAD + headerBlockH + expandedPart + CARD_PAD;
    }

    private float computeFullSettingsHeight(Module m) {
        float total = 0.0f;
        int visibleCount = 0;
        for (Setting s : m.getSettings()) {
            if (!s.isVisible()) {
                continue;
            }
            if (visibleCount > 0) {
                total += SETTING_GAP;
            }
            total += computeSettingHeight(s);
            visibleCount++;
        }
        return total;
    }

    private float computeSettingHeight(Setting s) {
        if (s instanceof MultiSetting ms) {
            return 26.0f + (4.0f + ms.options().size() * 22.0f + Math.max(0, ms.options().size() - 1) * 3.0f) * ms.getExpandProgress();
        } else if (s instanceof StringSetting) {
            return 26.0f;
        } else if (s instanceof BoolSetting) {
            return 24.0f;
        } else if (s instanceof NumberSetting) {
            return 32.0f;
        } else if (s instanceof ModeSetting || s instanceof BindSetting) {
            return 26.0f;
        } else if (s instanceof ColorSetting cs) {
            float drawerFull = cs.isAllowAlpha() ? 160.0f : 138.0f;
            return 24.0f + drawerFull * cs.getExpandProgress();
        } else if (s instanceof ActionSetting) {
            return 28.0f;
        } else if (s instanceof ElementGroupSetting grp) {
            float subTotal = 0.0f;
            int vis = 0;
            for (Setting sub : grp.getSubSettings()) {
                if (!sub.isVisible()) {
                    continue;
                }
                if (vis > 0) {
                    subTotal += 5.0f;
                }
                subTotal += computeSettingHeight(sub);
                vis++;
            }
            float expandedH = subTotal > 0.0f ? (8.0f + subTotal) * grp.getExpandProgress() : 0.0f;
            return 28.0f + expandedH;
        }
        return 24.0f;
    }

    private Cursor renderCard(
            DrawContext context,
            Module m,
            float cardX, float cardY, float cardW, float cardH,
            float lx, float ly, boolean mouseInViewport,
            float dt, boolean smooth, float animSpeed,
            float cardR, float ctrlR, float barR, float winR,
            int accent, int cardFillAlpha, int cardBase, int controlBase,
            int textPrimary, int textSecondary, int subtleHairline, boolean hasOutline, float masterAlpha,
            Cursor cursor
    ) {
        boolean cardHovered = mouseInViewport && MathUtil.isHovered(lx, ly, cardX, cardY, cardW, cardH);
        float hovTarget = cardHovered ? 1.0f : 0.0f;
        m.setHoverAnim(smooth ? MathUtil.approach(m.getHoverAnim(), hovTarget, animSpeed, dt) : hovTarget);

        int elevatedCard = ColorUtil.lerp(cardBase, controlBase, m.getHoverAnim() * 0.22f);
        int fill = ColorUtil.withAlpha(elevatedCard, cardFillAlpha);
        Render2DEngine.drawRoundedRect(context, cardX, cardY, cardW, cardH, cardR, fill);

        boolean bindingThisModule = (listeningModule == m);
        if (hasOutline || bindingThisModule) {
            int borderCol;
            if (bindingThisModule) {
                borderCol = ColorUtil.multiplyAlpha(accent, 0.82f * masterAlpha);
            } else if (!m.isAlwaysSettingsPanel() && m.getToggleAnim() > 0.05f) {
                borderCol = ColorUtil.lerp(subtleHairline, ColorUtil.multiplyAlpha(accent, 0.38f * masterAlpha), m.getToggleAnim());
            } else {
                borderCol = subtleHairline;
            }
            Render2DEngine.drawRoundedOutline(context, cardX, cardY, cardW, cardH, cardR, 1.0f, borderCol);
        }

        float innerX = cardX + CARD_PAD;
        float innerW = cardW - CARD_PAD * 2.0f;
        boolean showDesc = GuiSettings.INSTANCE.showDescriptions.getValue()
                && m.displayDescription() != null && !m.displayDescription().isEmpty();
        float headerH = showDesc ? 36.0f : 22.0f;
        float headerY = cardY + CARD_PAD;

        if (m.isAlwaysSettingsPanel()) {
            String secIcon = switch (m.name()) {
                case "Цвета поверхностей", "Типографика и контур" -> "palette";
                case "Форма и шейдер блюра" -> "layers";
                default -> "settings_2";
            };
            FontManager.SEMIBOLD.drawVCentered(context, m.getName(), innerX, headerY, 20.0f, 13.0f, textPrimary);
            IconManager.drawIcon(context, secIcon, innerX + innerW - 14.0f, headerY + 3.0f, 14.0f, ColorUtil.multiplyAlpha(accent, masterAlpha));
            if (showDesc) {
                String trimmedDesc = FontManager.REGULAR.trimToWidth(m.displayDescription(), innerW, 11.0f);
                FontManager.REGULAR.drawVCentered(context, trimmedDesc, innerX, headerY + 20.0f, 15.0f, 11.0f, textSecondary);
            }
        } else {
            float swX = innerX + innerW - 38.0f;
            float swY = headerY + 1.0f;
            boolean hasSettings = m.hasVisibleSettings();

            float rightControlsLeftX = hasSettings ? (swX - 18.0f) : swX;
            if (bindingThisModule || m.hasKeyBind()) {
                String bindText = bindingThisModule ? "..." : KeybindUtil.formatKey(m.getKeyBind());
                float badgeW = FontManager.MONO.getWidth(bindText, 9.5f) + 10.0f;
                float badgeH = 17.0f;
                float badgeX = rightControlsLeftX - badgeW - 5.0f;
                float badgeY = headerY + 2.5f;
                int badgeBg = bindingThisModule
                        ? ColorUtil.withAlphaFloat(ColorUtil.lerp(controlBase, accent, 0.25f), 0.96f * masterAlpha)
                        : ColorUtil.multiplyAlpha(controlBase, 0.84f * masterAlpha);
                Render2DEngine.drawRoundedRect(context, badgeX, badgeY, badgeW, badgeH, Math.min(5.0f, ctrlR), badgeBg);
                Render2DEngine.drawRoundedOutline(context, badgeX, badgeY, badgeW, badgeH, Math.min(5.0f, ctrlR), 1.0f,
                        bindingThisModule ? ColorUtil.multiplyAlpha(accent, 0.85f * masterAlpha) : subtleHairline);
                FontManager.MONO.drawCentered(context, bindText, badgeX + badgeW * 0.5f, badgeY, badgeH, 9.5f,
                        bindingThisModule ? ColorUtil.multiplyAlpha(accent, masterAlpha) : textSecondary);
                rightControlsLeftX = badgeX;
            }

            float titleMaxW = Math.max(36.0f, rightControlsLeftX - innerX - 6.0f);
            int nameColor = ColorUtil.lerp(
                    ColorUtil.lerp(textSecondary, textPrimary, 0.65f),
                    textPrimary,
                    m.getToggleAnim()
            );
            String trimmedName = FontManager.MEDIUM.trimToWidth(Lang.t(m.getName()), titleMaxW, 13.5f);
            FontManager.MEDIUM.drawVCentered(context, trimmedName, innerX, headerY, 22.0f, 13.5f, nameColor);

            if (showDesc) {
                String descHint = bindingThisModule ? "Нажмите клавишу (ESC — убрать)" : m.displayDescription();
                String trimmedDesc = FontManager.REGULAR.trimToWidth(descHint, innerW - 42.0f, 11.0f);
                FontManager.REGULAR.drawVCentered(context, trimmedDesc, innerX, headerY + 20.0f, 15.0f, 11.0f,
                        bindingThisModule ? ColorUtil.multiplyAlpha(accent, masterAlpha) : textSecondary);
            }

            if (hasSettings) {
                String chev = m.isExpanded() ? "chevron_down" : "chevron_right";
                IconManager.drawIcon(context, chev, swX - 18.0f, headerY + 4.5f, 12.5f, textSecondary);
            }

            Render2DEngine.drawIos27Switch(
                    context, swX, swY,
                    m.getToggleAnim(), m.getPressAnim(),
                    winR, accent, controlBase, subtleHairline, masterAlpha
            );

            boolean headerHovered = mouseInViewport && MathUtil.isHovered(lx, ly, cardX, cardY, cardW, CARD_PAD + headerH + 4.0f);
            if (headerHovered) {
                cursor = StandardCursors.POINTING_HAND;
            }

            final float chevronSplitX = hasSettings ? (swX - 22.0f) : swX;
            hitBoxes.add(new HitBox(cardX, cardY, cardW, CARD_PAD + headerH + 4.0f, true, (btn, mx, my) -> {
                if (btn == 2) {
                    listeningKeybindSetting = null;
                    listeningModule = (listeningModule == m) ? null : m;
                    return true;
                } else if (btn == 1) {
                    if (m.settingsOnPage()) {
                        selectPage(Page.AMBIENCE);
                        return true;
                    }
                    m.toggleExpanded();
                    return true;
                } else if (btn == 0) {
                    if (m.settingsOnPage()) {
                        selectPage(Page.AMBIENCE);
                        return true;
                    }
                    if (hasSettings && mx >= chevronSplitX && mx < swX - 2.0f) {
                        m.toggleExpanded();
                    } else {
                        m.setPressAnim(1.0f);
                        m.toggle();
                    }
                    return true;
                }
                return false;
            }));
        }

        // Render Settings Rows when expanded
        float expand = m.getExpandAnim();
        float fullSettingsH = computeFullSettingsHeight(m);
        if (fullSettingsH > 0.0f && expand > 0.005f) {
            float settingsTopY = headerY + headerH + 8.0f;
            float visibleClipH = fullSettingsH * expand;

            Render2DEngine.pushScissor(context, cardX + 2.0f, settingsTopY - 2.0f, cardW - 4.0f, visibleClipH + 4.0f);

            float sy = settingsTopY;
            for (Setting s : m.getSettings()) {
                if (!s.isVisible()) {
                    continue;
                }
                float sh = computeSettingHeight(s);
                boolean interactive = expand > 0.85f && mouseInViewport;

                cursor = renderSingleSetting(
                        context, m, s, innerX, sy, innerW, sh,
                        lx, ly, interactive, dt, smooth, animSpeed,
                        ctrlR, barR, winR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor
                );

                sy += sh + SETTING_GAP;
            }

            Render2DEngine.popScissor(context);
        }

        return cursor;
    }

    private Cursor renderSingleSetting(
            DrawContext context,
            Module ownerModule,
            Setting s,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive, float dt, boolean smooth, float animSpeed,
            float ctrlR, float barR, float winR,
            int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        if (s instanceof MultiSetting) {
            return renderMultiSetting(context, (MultiSetting) s, x, y, w, h, lx, ly, interactive, ctrlR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor);
        } else if (s instanceof StringSetting) {
            return renderStringSetting(context, (StringSetting) s, x, y, w, h, lx, ly, interactive, ctrlR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor);
        } else if (s instanceof BoolSetting bs) {
            return renderBooleanSetting(context, bs, x, y, w, h, lx, ly, interactive, winR, accent, controlBase, textPrimary, subtleHairline, masterAlpha, cursor);
        } else if (s instanceof NumberSetting ss) {
            return renderSliderSetting(context, ss, x, y, w, h, lx, ly, interactive, barR, winR, accent, controlBase, textPrimary, textSecondary, masterAlpha, cursor);
        } else if (s instanceof ModeSetting ms) {
            return renderModeSetting(context, ms, x, y, w, h, lx, ly, interactive, ctrlR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor);
        } else if (s instanceof BindSetting ks) {
            return renderKeybindSetting(context, ks, x, y, w, h, lx, ly, interactive, dt, smooth, animSpeed, ctrlR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor);
        } else if (s instanceof ColorSetting cs) {
            return renderColorSetting(context, cs, x, y, w, h, lx, ly, interactive, ctrlR, barR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor);
        } else if (s instanceof ActionSetting as) {
            return renderActionSetting(context, as, x, y, w, h, lx, ly, interactive, dt, smooth, animSpeed, ctrlR, accent, controlBase, textPrimary, subtleHairline, masterAlpha, cursor);
        } else if (s instanceof ElementGroupSetting grp) {
            return renderElementGroupSetting(context, ownerModule, grp, x, y, w, h, lx, ly, interactive, dt, smooth, animSpeed, ctrlR, barR, winR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor);
        }
        return cursor;
    }

    /**
     * Renders a compact per-element HUD row (Icon + Title + Settings Drawer Toggle + iOS 27 Switch)
     * with accordion expansion so only the chosen HUD element's settings occupy vertical space.
     */
    private Cursor renderElementGroupSetting(
            DrawContext context,
            Module ownerModule,
            ElementGroupSetting grp,
            float x, float y, float w, float totalH,
            float lx, float ly, boolean interactive, float dt, boolean smooth, float animSpeed,
            float ctrlR, float barR, float winR,
            int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        float rowH = 28.0f;
        BoolSetting toggle = grp.getToggleSetting();
        boolean rowHovered = interactive && MathUtil.isHovered(lx, ly, x, y, w, rowH);
        if (rowHovered) {
            cursor = StandardCursors.POINTING_HAND;
        }
        float hTarget = (rowHovered || grp.isExpanded()) ? 1.0f : 0.0f;
        grp.setHoverProgress(smooth ? MathUtil.approach(grp.getHoverProgress(), hTarget, animSpeed, dt) : hTarget);

        int rowBg = ColorUtil.withAlphaFloat(
                ColorUtil.lerp(controlBase, accent, grp.isExpanded() ? 0.12f : 0.0f),
                (0.55f + 0.25f * grp.getHoverProgress()) * ColorUtil.alphaFloat(controlBase) * masterAlpha
        );
        Render2DEngine.drawRoundedRect(context, x, y, w, rowH, ctrlR, rowBg);
        if (grp.getHoverProgress() > 0.04f) {
            Render2DEngine.drawRoundedOutline(
                    context, x, y, w, rowH, ctrlR, 1.0f,
                    ColorUtil.lerp(subtleHairline, ColorUtil.multiplyAlpha(accent, 0.42f * masterAlpha), grp.getHoverProgress())
            );
        }

        int iconCol = toggle.getValue()
                ? ColorUtil.multiplyAlpha(accent, masterAlpha)
                : textSecondary;
        IconManager.drawIcon(context, grp.getIconName(), x + 8.0f, y + (rowH - 13.0f) * 0.5f, 13.0f, iconCol);

        float swX = x + w - 42.0f;
        float swY = y + (rowH - 20.0f) * 0.5f;
        boolean hasSubs = grp.hasVisibleSubSettings();

        if (hasSubs) {
            String chev = grp.isExpanded() ? "chevron_down" : "sliders";
            int gearCol = grp.isExpanded() ? ColorUtil.multiplyAlpha(accent, masterAlpha) : textSecondary;
            IconManager.drawIcon(context, chev, swX - 18.0f, y + (rowH - 12.0f) * 0.5f, 12.0f, gearCol);
        }

        float maxTitleW = Math.max(36.0f, (hasSubs ? swX - 22.0f : swX - 6.0f) - (x + 26.0f));
        String title = FontManager.MEDIUM.trimToWidth(grp.label(), maxTitleW, 12.0f);
        FontManager.MEDIUM.drawVCentered(
                context, title, x + 26.0f, y, rowH, 12.0f,
                toggle.getValue() ? textPrimary : textSecondary
        );

        Render2DEngine.drawIos27Switch(
                context, swX, swY,
                toggle.getAnimProgress(), toggle.getPressProgress(),
                winR, accent, controlBase, subtleHairline, masterAlpha
        );

        if (interactive) {
            hitBoxes.add(new HitBox(x, y, w, rowH, true, (btn, mx, my) -> {
                if (btn == 1) {
                    if (hasSubs) {
                        toggleAccordionGroup(ownerModule, grp);
                        return true;
                    }
                    return false;
                } else if (btn == 0) {
                    if (mx >= swX - 2.0f) {
                        toggle.setPressProgress(1.0f);
                        toggle.toggle();
                        if (toggle == zombie.client.module.impl.Hud.INSTANCE.showNotifications && toggle.getValue()) {
                            NotificationManager.INSTANCE.push("ntf.init", "Notifications", "активны", NotificationManager.Kind.ENABLE);
                        }
                    } else if (hasSubs) {
                        toggleAccordionGroup(ownerModule, grp);
                    } else {
                        toggle.setPressProgress(1.0f);
                        toggle.toggle();
                    }
                    return true;
                }
                return false;
            }));
        }

        float exp = grp.getExpandProgress();
        if (hasSubs && exp > 0.01f) {
            float subTop = y + rowH + 6.0f;
            float clipH = Math.max(0.0f, totalH - rowH - 4.0f);
            Render2DEngine.pushScissor(context, x - 1.0f, subTop - 2.0f, w + 2.0f, clipH + 4.0f);

            // Clean vertical left guide line for nested element settings
            Render2DEngine.drawRoundedRect(
                    context, x + 4.0f, subTop + 2.0f, 2.0f, Math.max(4.0f, clipH - 4.0f), 1.0f,
                    ColorUtil.multiplyAlpha(accent, 0.48f * exp * masterAlpha)
            );

            float sx = x + 11.0f;
            float sw = w - 13.0f;
            float sy = subTop;
            boolean subInteractive = interactive && exp > 0.85f;

            for (Setting sub : grp.getSubSettings()) {
                if (!sub.isVisible()) {
                    continue;
                }
                float sh = computeSettingHeight(sub);
                cursor = renderSingleSetting(
                        context, ownerModule, sub, sx, sy, sw, sh,
                        lx, ly, subInteractive, dt, smooth, animSpeed,
                        ctrlR, barR, winR, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha, cursor
                );
                sy += sh + 5.0f;
            }

            Render2DEngine.popScissor(context);
        }

        return cursor;
    }

    private static void toggleAccordionGroup(Module owner, ElementGroupSetting clicked) {
        boolean next = !clicked.isExpanded();
        if (next && owner != null) {
            for (Setting s : owner.getSettings()) {
                if (s instanceof ElementGroupSetting other && other != clicked) {
                    other.setExpanded(false);
                }
            }
        }
        clicked.setExpanded(next);
    }

    private Cursor renderKeybindSetting(
            DrawContext context,
            BindSetting ks,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive, float dt, boolean smooth, float animSpeed,
            float ctrlR, int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        boolean listening = (listeningKeybindSetting == ks);
        String keyStr = listening ? "Нажмите..." : ks.formatKey();
        float textW = FontManager.MONO.getWidth(keyStr, 10.5f);
        float pillW = Math.max(50.0f, textW + 16.0f);
        float pillH = 21.0f;
        float pillX = x + w - pillW;
        float pillY = y + (h - pillH) * 0.5f;

        String label = FontManager.REGULAR.trimToWidth(ks.label(), w - pillW - 8.0f, 12.0f);
        FontManager.REGULAR.drawVCentered(context, label, x, y, h, 12.0f, textPrimary);

        boolean hovered = interactive && MathUtil.isHovered(lx, ly, pillX, pillY, pillW, pillH);
        if (hovered) {
            cursor = StandardCursors.POINTING_HAND;
        }
        float hTarget = (listening || hovered) ? 1.0f : 0.0f;
        ks.setHoverAnim(smooth ? MathUtil.approach(ks.getHoverAnim(), hTarget, animSpeed, dt) : hTarget);

        int bg = listening
                ? ColorUtil.withAlphaFloat(ColorUtil.lerp(controlBase, accent, 0.22f), 0.96f * masterAlpha)
                : ColorUtil.multiplyAlpha(controlBase, (0.78f + 0.18f * ks.getHoverAnim()) * masterAlpha);
        Render2DEngine.drawRoundedRect(context, pillX, pillY, pillW, pillH, ctrlR, bg);
        Render2DEngine.drawRoundedOutline(
                context, pillX, pillY, pillW, pillH, ctrlR, 1.0f,
                listening ? ColorUtil.multiplyAlpha(accent, 0.85f * masterAlpha)
                        : ColorUtil.lerp(subtleHairline, ColorUtil.multiplyAlpha(accent, 0.45f * masterAlpha), ks.getHoverAnim())
        );

        FontManager.MONO.drawCentered(
                context, keyStr, pillX + pillW * 0.5f, pillY, pillH, 10.5f,
                listening ? ColorUtil.multiplyAlpha(accent, masterAlpha) : (hovered ? textPrimary : textSecondary)
        );

        if (interactive) {
            hitBoxes.add(new HitBox(x, y, w, h, true, (btn, mx, my) -> {
                if (btn == 0 || btn == 2) {
                    listeningModule = null;
                    listeningKeybindSetting = (listeningKeybindSetting == ks) ? null : ks;
                    return true;
                } else if (btn == 1) {
                    ks.reset();
                    syncClickGuiBind();
                    return true;
                }
                return false;
            }));
        }
        return cursor;
    }

    private Cursor renderBooleanSetting(
            DrawContext context,
            BoolSetting bs,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive,
            float winR, int accent, int controlBase, int textPrimary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        String label = FontManager.REGULAR.trimToWidth(bs.label(), w - 44.0f, 12.0f);
        FontManager.REGULAR.drawVCentered(context, label, x, y, h, 12.0f, textPrimary);

        float swX = x + w - 38.0f;
        float swY = y + (h - 20.0f) * 0.5f;
        Render2DEngine.drawIos27Switch(
                context, swX, swY,
                bs.getAnimProgress(), bs.getPressProgress(),
                winR, accent, controlBase, subtleHairline, masterAlpha
        );

        if (interactive) {
            if (MathUtil.isHovered(lx, ly, x, y, w, h)) {
                cursor = StandardCursors.POINTING_HAND;
            }
            hitBoxes.add(new HitBox(x, y, w, h, true, (btn, mx, my) -> {
                if (btn == 0) {
                    bs.setPressProgress(1.0f);
                    bs.toggle();
                    return true;
                }
                return false;
            }));
        }
        return cursor;
    }

    private Cursor renderSliderSetting(
            DrawContext context,
            NumberSetting ss,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive,
            float barR, float winR, int accent, int controlBase, int textPrimary, int textSecondary, float masterAlpha,
            Cursor cursor
    ) {
        String valText = ss.formatValue();
        float valW = FontManager.MONO.getWidth(valText, 11.0f);
        String label = FontManager.REGULAR.trimToWidth(ss.label(), w - valW - 8.0f, 12.0f);

        boolean draggingThis = (activeSlider == ss);
        boolean hovered = interactive && MathUtil.isHovered(lx, ly, x, y, w, h);
        if (hovered || draggingThis) {
            cursor = StandardCursors.POINTING_HAND;
        }

        FontManager.REGULAR.drawVCentered(context, label, x, y, 15.0f, 12.0f, textPrimary);
        int readoutCol = draggingThis ? ColorUtil.multiplyAlpha(accent, masterAlpha) : textSecondary;
        FontManager.MONO.drawVCentered(context, valText, x + w - valW, y, 15.0f, 11.0f, readoutCol);

        float trackY = y + 20.5f;
        float trackH = 5.5f;
        Render2DEngine.drawRoundedRect(
                context, x, trackY, w, trackH, barR,
                ColorUtil.multiplyAlpha(controlBase, 0.92f * masterAlpha)
        );

        float frac = MathUtil.clamp(ss.getVisualFraction(), 0.0f, 1.0f);
        float fillW = w * frac;
        if (fillW > 0.5f) {
            Render2DEngine.drawRoundedRect(
                    context, x, trackY, Math.max(barR * 2.0f, fillW), trackH, barR,
                    ColorUtil.multiplyAlpha(accent, masterAlpha)
            );
        }

        float thumbSize = 11.5f;
        float thumbR = winR <= 0.5f ? 2.0f : 5.75f;
        float thumbX = x + (w - thumbSize) * frac;
        float thumbY = trackY + (trackH - thumbSize) * 0.5f;

        Render2DEngine.drawSoftShadow(
                context, thumbX, thumbY + 0.5f, thumbSize, thumbSize, thumbR, 2.0f,
                ColorUtil.withAlphaFloat(0xFF000000, 0.30f * masterAlpha)
        );
        Render2DEngine.drawRoundedRect(
                context, thumbX, thumbY, thumbSize, thumbSize, thumbR,
                ColorUtil.withAlphaFloat(0xFFFFFFFF, masterAlpha)
        );
        if (draggingThis || hovered) {
            Render2DEngine.drawRoundedOutline(
                    context, thumbX, thumbY, thumbSize, thumbSize, thumbR, 1.5f,
                    ColorUtil.multiplyAlpha(accent, masterAlpha)
            );
        }

        if (interactive) {
            hitBoxes.add(new HitBox(x - 2.0f, y + 13.0f, w + 4.0f, 19.0f, true, (btn, mx, my) -> {
                if (btn == 0) {
                    activeSlider = ss;
                    activeSliderX = x;
                    activeSliderW = w;
                    ss.setFromFraction((mx - x) / w);
                    return true;
                } else if (btn == 1) {
                    ss.reset();
                    return true;
                }
                return false;
            }));
        }
        return cursor;
    }

    private Cursor renderModeSetting(
            DrawContext context,
            ModeSetting ms,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive,
            float ctrlR, int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        String modeVal = ModeSetting.label(ms.getValue());
        float textW = FontManager.MEDIUM.getWidth(modeVal, 11.0f);
        float pillW = Math.min(w * 0.56f, textW + 24.0f);
        float pillH = 21.0f;
        float pillX = x + w - pillW;
        float pillY = y + (h - pillH) * 0.5f;

        String label = FontManager.REGULAR.trimToWidth(ms.label(), w - pillW - 6.0f, 12.0f);
        FontManager.REGULAR.drawVCentered(context, label, x, y, h, 12.0f, textPrimary);

        boolean hovered = interactive && MathUtil.isHovered(lx, ly, pillX, pillY, pillW, pillH);
        if (hovered) {
            cursor = StandardCursors.POINTING_HAND;
        }

        Render2DEngine.drawRoundedRect(
                context, pillX, pillY, pillW, pillH, ctrlR,
                ColorUtil.multiplyAlpha(controlBase, (hovered ? 0.96f : 0.78f) * masterAlpha)
        );
        Render2DEngine.drawRoundedOutline(
                context, pillX, pillY, pillW, pillH, ctrlR, 1.0f,
                hovered ? ColorUtil.multiplyAlpha(accent, 0.45f * masterAlpha) : subtleHairline
        );

        String trimmedMode = FontManager.MEDIUM.trimToWidth(modeVal, pillW - 22.0f, 11.0f);
        FontManager.MEDIUM.drawVCentered(context, trimmedMode, pillX + 7.5f, pillY, pillH, 11.0f, textPrimary);
        IconManager.drawIcon(context, "chevron_down", pillX + pillW - 15.0f, pillY + (pillH - 10.5f) * 0.5f, 10.5f, textSecondary);

        if (interactive) {
            hitBoxes.add(new HitBox(x, y, w, h, true, (btn, mx, my) -> {
                if (btn == 0) {
                    ms.cycleNext();
                    return true;
                } else if (btn == 1) {
                    int prev = (ms.getIndex() - 1 + ms.getModes().size()) % ms.getModes().size();
                    ms.setIndex(prev);
                    return true;
                }
                return false;
            }));
        }
        return cursor;
    }

    private Cursor renderColorSetting(
            DrawContext context,
            ColorSetting cs,
            float x, float y, float w, float totalH,
            float lx, float ly, boolean interactive,
            float ctrlR, float barR, int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        float rowH = 24.0f;
        int currentArgb = cs.getArgb();

        float swW = 24.0f;
        float swH = 15.0f;
        float swX = x + w - swW;
        float swY = y + (rowH - swH) * 0.5f;

        String hex = ColorUtil.toHex(currentArgb, cs.isAllowAlpha());
        float hexW = FontManager.MONO.getWidth(hex, 10.0f);
        String label = FontManager.REGULAR.trimToWidth(cs.label(), w - swW - hexW - 10.0f, 12.0f);

        FontManager.REGULAR.drawVCentered(context, label, x, y, rowH, 12.0f, textPrimary);
        FontManager.MONO.drawVCentered(context, hex, swX - hexW - 5.0f, y + 0.5f, rowH, 10.0f, textSecondary);

        float swatchR = Math.min(ctrlR, swH * 0.5f);
        Render2DEngine.drawAlphaBar(context, swX, swY, swW, swH, swatchR, ColorUtil.withAlpha(currentArgb, 255), masterAlpha);
        Render2DEngine.drawRoundedRect(
                context, swX, swY, swW, swH, swatchR,
                ColorUtil.multiplyAlpha(currentArgb, masterAlpha)
        );
        Render2DEngine.drawRoundedOutline(
                context, swX, swY, swW, swH, swatchR, 1.0f,
                cs.isExpanded() ? ColorUtil.multiplyAlpha(accent, 0.85f * masterAlpha) : subtleHairline
        );

        boolean headerHovered = interactive && MathUtil.isHovered(lx, ly, x, y, w, rowH);
        if (headerHovered) {
            cursor = StandardCursors.POINTING_HAND;
        }

        if (interactive) {
            hitBoxes.add(new HitBox(x, y, w, rowH, true, (btn, mx, my) -> {
                if (btn == 0) {
                    cs.toggleExpanded();
                    return true;
                } else if (btn == 1) {
                    cs.reset();
                    return true;
                }
                return false;
            }));
        }

        float exp = cs.getExpandProgress();
        if (exp > 0.01f) {
            float drawerTop = y + rowH + 6.0f;
            float drawerClipH = Math.max(0.0f, totalH - rowH - 4.0f);
            Render2DEngine.pushScissor(context, x - 2.0f, drawerTop - 2.0f, w + 4.0f, drawerClipH + 4.0f);

            float canvasH = 78.0f;
            Render2DEngine.drawHsbCanvas(context, x, drawerTop, w, canvasH, ctrlR, cs.getHue(), masterAlpha);
            Render2DEngine.drawRoundedOutline(context, x, drawerTop, w, canvasH, ctrlR, 1.0f, subtleHairline);

            float curX = x + MathUtil.clamp(cs.getSaturation(), 0.02f, 0.98f) * w;
            float curY = drawerTop + MathUtil.clamp(1.0f - cs.getBrightness(), 0.03f, 0.97f) * canvasH;
            float ringSize = 8.0f;
            float ringR = ctrlR <= 0.5f ? 1.5f : 4.0f;
            Render2DEngine.drawRoundedOutline(
                    context, curX - ringSize * 0.5f - 1.0f, curY - ringSize * 0.5f - 1.0f, ringSize + 2.0f, ringSize + 2.0f, ringR + 1.0f, 1.2f,
                    ColorUtil.withAlphaFloat(0xFF000000, 0.65f * masterAlpha)
            );
            Render2DEngine.drawRoundedOutline(
                    context, curX - ringSize * 0.5f, curY - ringSize * 0.5f, ringSize, ringSize, ringR, 1.6f,
                    ColorUtil.withAlphaFloat(0xFFFFFFFF, masterAlpha)
            );

            // Hue Spectrum Bar + Reset button
            float hueY = drawerTop + canvasH + 7.0f;
            float resetSize = 18.0f;
            float hueW = w - resetSize - 5.0f;
            float barH = 10.0f;
            float barDrawY = hueY + (resetSize - barH) * 0.5f;

            Render2DEngine.drawHueBar(context, x, barDrawY, hueW, barH, barR, masterAlpha);
            Render2DEngine.drawRoundedOutline(context, x, barDrawY, hueW, barH, barR, 1.0f, subtleHairline);

            float hueFrac = MathUtil.clamp(cs.getHue() / 360.0f, 0.0f, 1.0f);
            float hueKnobX = x + (hueW - 6.0f) * hueFrac;
            Render2DEngine.drawRoundedRect(
                    context, hueKnobX, barDrawY - 1.5f, 6.0f, barH + 3.0f, Math.min(3.0f, barR + 1.0f),
                    ColorUtil.withAlphaFloat(0xFFFFFFFF, masterAlpha)
            );

            float resetX = x + w - resetSize;
            boolean resetHover = interactive && exp > 0.85f && MathUtil.isHovered(lx, ly, resetX, hueY, resetSize, resetSize);
            Render2DEngine.drawRoundedRect(
                    context, resetX, hueY, resetSize, resetSize, Math.min(5.0f, ctrlR),
                    ColorUtil.multiplyAlpha(controlBase, (resetHover ? 0.98f : 0.78f) * masterAlpha)
            );
            Render2DEngine.drawRoundedOutline(context, resetX, hueY, resetSize, resetSize, Math.min(5.0f, ctrlR), 1.0f, subtleHairline);
            IconManager.drawIcon(context, "rotate_ccw", resetX + 3.5f, hueY + 3.5f, 11.0f, resetHover ? textPrimary : textSecondary);

            if (interactive && exp > 0.85f) {
                if (MathUtil.isHovered(lx, ly, x, drawerTop, w, canvasH)
                        || MathUtil.isHovered(lx, ly, x, hueY, w, resetSize)) {
                    cursor = StandardCursors.POINTING_HAND;
                }

                hitBoxes.add(new HitBox(x, drawerTop, w, canvasH, true, (btn, mx, my) -> {
                    if (btn == 0) {
                        activeColorHsb = cs;
                        activePickerX = x;
                        activePickerY = drawerTop;
                        activePickerW = w;
                        activePickerH = canvasH;
                        updateColorHsbFromMouse(mx, my);
                        return true;
                    }
                    return false;
                }));

                hitBoxes.add(new HitBox(x, hueY, hueW, resetSize, true, (btn, mx, my) -> {
                    if (btn == 0) {
                        activeColorHue = cs;
                        activeHueX = x;
                        activeHueW = hueW;
                        cs.setHue(MathUtil.clamp((mx - x) / hueW, 0.0f, 1.0f) * 359.9f);
                        return true;
                    }
                    return false;
                }));

                hitBoxes.add(new HitBox(resetX, hueY, resetSize, resetSize, true, (btn, mx, my) -> {
                    if (btn == 0) {
                        cs.reset();
                        return true;
                    }
                    return false;
                }));
            }

            float nextRowY = hueY + resetSize + 6.0f;

            // Transparency (Alpha) Bar + % readout
            if (cs.isAllowAlpha()) {
                String pctStr = Math.round((cs.getAlpha() / 255.0f) * 100.0f) + "%";
                float pctW = 28.0f;
                float alphaBarW = w - pctW - 6.0f;
                int opaqueRgb = ColorUtil.withAlpha(currentArgb, 255);

                Render2DEngine.drawAlphaBar(context, x, nextRowY, alphaBarW, barH, barR, opaqueRgb, masterAlpha);
                Render2DEngine.drawRoundedOutline(context, x, nextRowY, alphaBarW, barH, barR, 1.0f, subtleHairline);

                float alphaFrac = cs.getAlpha() / 255.0f;
                float alphaKnobX = x + (alphaBarW - 6.0f) * alphaFrac;
                Render2DEngine.drawRoundedRect(
                        context, alphaKnobX, nextRowY - 1.5f, 6.0f, barH + 3.0f, Math.min(3.0f, barR + 1.0f),
                        ColorUtil.withAlphaFloat(0xFFFFFFFF, masterAlpha)
                );

                float rw = FontManager.MONO.getWidth(pctStr, 10.0f);
                FontManager.MONO.drawVCentered(context, pctStr, x + w - rw, nextRowY - 1.0f, barH + 2.0f, 10.0f, textSecondary);

                if (interactive && exp > 0.85f) {
                    if (MathUtil.isHovered(lx, ly, x, nextRowY - 3.0f, alphaBarW, barH + 6.0f)) {
                        cursor = StandardCursors.POINTING_HAND;
                    }
                    final float aRowY = nextRowY;
                    hitBoxes.add(new HitBox(x, aRowY - 3.0f, alphaBarW, barH + 6.0f, true, (btn, mx, my) -> {
                        if (btn == 0) {
                            activeColorAlpha = cs;
                            activeAlphaX = x;
                            activeAlphaW = alphaBarW;
                            cs.setAlpha(Math.round(MathUtil.clamp((mx - x) / alphaBarW, 0.0f, 1.0f) * 255.0f));
                            return true;
                        }
                        return false;
                    }));
                }
                nextRowY += barH + 8.0f;
            }

            // Copy & Paste Color Buttons Row ("В палитре сделай копирование и вставку цвета")
            float btnGap = 6.0f;
            float btnW = (w - btnGap) * 0.5f;
            float btnH = 20.0f;
            float copyX = x;
            float pasteX = x + btnW + btnGap;

            boolean recentFeedback = (feedbackColorSetting == cs)
                    && (System.currentTimeMillis() - feedbackTimestampMs) < 1100L;
            boolean copiedFlash = recentFeedback && feedbackWasCopy;
            boolean pastedFlash = recentFeedback && !feedbackWasCopy;

            boolean copyHov = interactive && exp > 0.85f && MathUtil.isHovered(lx, ly, copyX, nextRowY, btnW, btnH);
            boolean pasteHov = interactive && exp > 0.85f && MathUtil.isHovered(lx, ly, pasteX, nextRowY, btnW, btnH);
            if (copyHov || pasteHov) {
                cursor = StandardCursors.POINTING_HAND;
            }

            drawClipboardColorBtn(
                    context, copyX, nextRowY, btnW, btnH, Math.min(5.0f, ctrlR),
                    copiedFlash ? "check" : "copy",
                    copiedFlash ? "Скопир." : "Копир.",
                    copyHov, copiedFlash, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha
            );
            drawClipboardColorBtn(
                    context, pasteX, nextRowY, btnW, btnH, Math.min(5.0f, ctrlR),
                    pastedFlash ? "check" : "paste",
                    pastedFlash ? "Готово" : "Вставить",
                    pasteHov, pastedFlash, accent, controlBase, textPrimary, textSecondary, subtleHairline, masterAlpha
            );

            if (interactive && exp > 0.85f) {
                final float clipRowY = nextRowY;
                hitBoxes.add(new HitBox(copyX, clipRowY, btnW, btnH, true, (btn, mx, my) -> {
                    if (btn == 0) {
                        String fullHex = ColorUtil.toFullHex(cs.getArgb(), cs.isAllowAlpha());
                        ColorUtil.setInternalClipboardHex(fullHex);
                        MinecraftClient mc = MinecraftClient.getInstance();
                        if (mc != null && mc.keyboard != null) {
                            mc.keyboard.setClipboard(fullHex);
                        }
                        feedbackColorSetting = cs;
                        feedbackWasCopy = true;
                        feedbackTimestampMs = System.currentTimeMillis();
                        return true;
                    }
                    return false;
                }));
                hitBoxes.add(new HitBox(pasteX, clipRowY, btnW, btnH, true, (btn, mx, my) -> {
                    if (btn == 0) {
                        MinecraftClient mc = MinecraftClient.getInstance();
                        String raw = (mc != null && mc.keyboard != null) ? mc.keyboard.getClipboard() : null;
                        Integer parsed = ColorUtil.parseHexColor(raw);
                        if (parsed == null) {
                            parsed = ColorUtil.parseHexColor(ColorUtil.getInternalClipboardHex());
                        }
                        if (parsed != null) {
                            cs.setArgb(parsed);
                            ConfigManager.save();
                            feedbackColorSetting = cs;
                            feedbackWasCopy = false;
                            feedbackTimestampMs = System.currentTimeMillis();
                        }
                        return true;
                    }
                    return false;
                }));
            }

            Render2DEngine.popScissor(context);
        }

        return cursor;
    }

    private void drawClipboardColorBtn(
            DrawContext context,
            float bx, float by, float bw, float bh, float br,
            String icon, String label,
            boolean hovered, boolean flashed,
            int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha
    ) {
        int bg = flashed
                ? ColorUtil.withAlphaFloat(ColorUtil.lerp(controlBase, accent, 0.24f), 0.96f * masterAlpha)
                : ColorUtil.multiplyAlpha(controlBase, (hovered ? 0.95f : 0.76f) * masterAlpha);
        Render2DEngine.drawRoundedRect(context, bx, by, bw, bh, br, bg);
        Render2DEngine.drawRoundedOutline(
                context, bx, by, bw, bh, br, 1.0f,
                flashed || hovered ? ColorUtil.multiplyAlpha(accent, (flashed ? 0.72f : 0.42f) * masterAlpha) : subtleHairline
        );

        float tw = FontManager.MEDIUM.getWidth(label, 10.5f);
        float groupW = 11.0f + 5.0f + tw;
        float sx = bx + (bw - groupW) * 0.5f;
        int iconCol = flashed ? ColorUtil.multiplyAlpha(accent, masterAlpha) : (hovered ? textPrimary : textSecondary);
        IconManager.drawIcon(context, icon, sx, by + (bh - 11.0f) * 0.5f, 11.0f, iconCol);
        FontManager.MEDIUM.drawVCentered(context, label, sx + 16.0f, by, bh, 10.5f,
                flashed || hovered ? textPrimary : textSecondary);
    }

    private Cursor renderActionSetting(
            DrawContext context,
            ActionSetting as,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive, float dt, boolean smooth, float animSpeed,
            float ctrlR, int accent, int controlBase, int textPrimary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        boolean hovered = interactive && MathUtil.isHovered(lx, ly, x, y, w, h);
        if (hovered) {
            cursor = StandardCursors.POINTING_HAND;
        }
        float hTarget = hovered ? 1.0f : 0.0f;
        as.setHoverAnim(smooth ? MathUtil.approach(as.getHoverAnim(), hTarget, animSpeed, dt) : hTarget);

        int btnBg = ColorUtil.lerp(
                ColorUtil.multiplyAlpha(controlBase, 0.80f * masterAlpha),
                ColorUtil.withAlphaFloat(ColorUtil.lerp(controlBase, accent, 0.18f), 0.96f * ColorUtil.alphaFloat(controlBase) * masterAlpha),
                as.getHoverAnim()
        );
        Render2DEngine.drawRoundedRect(context, x, y, w, h, ctrlR, btnBg);
        Render2DEngine.drawRoundedOutline(
                context, x, y, w, h, ctrlR, 1.0f,
                ColorUtil.lerp(subtleHairline, ColorUtil.multiplyAlpha(accent, 0.45f * masterAlpha), as.getHoverAnim())
        );

        String label = as.isBusy() ? as.busyText() : as.label();
        float textW = FontManager.MEDIUM.getWidth(label, 11.5f);
        FontManager.MEDIUM.drawVCentered(context, label, x + (w - textW) * 0.5f, y, h, 11.5f, textPrimary);

        double prog = as.isBusy() ? as.progress() : -1.0;
        if (prog >= 0.0) {
            float bw = Math.max(0.0f, (w - 16.0f) * (float) Math.min(1.0, prog));
            if (bw > 1.0f) {
                Render2DEngine.drawRoundedRect(context, x + 8.0f, y + h - 4.0f, bw, 2.0f, 1.0f,
                        ColorUtil.multiplyAlpha(accent, masterAlpha));
            }
        }

        if (interactive) {
            hitBoxes.add(new HitBox(x, y, w, h, true, (btn, mx, my) -> {
                if (btn == 0) {
                    as.run();
                    return true;
                }
                return false;
            }));
        }
        return cursor;
    }

    private Cursor renderMultiSetting(
            DrawContext context,
            MultiSetting ms,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive,
            float ctrlR, int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        String label = FontManager.REGULAR.trimToWidth(ms.label(), Math.max(40.0f, w - 110.0f), 12.0f);
        FontManager.REGULAR.drawVCentered(context, label, x, y, 26.0f, 12.0f, textPrimary);

        int n = ms.get().size();
        String pillText = n == 0 ? "—" : (n == 1 ? Lang.t(ms.get().iterator().next()) : n + " выбрано");
        float textW = FontManager.MEDIUM.getWidth(pillText, 11.0f);
        float pillW = Math.min(w * 0.52f, textW + 24.0f);
        float pillH = 21.0f;
        float pillX = x + w - pillW;
        float pillY = y + (26.0f - pillH) * 0.5f;

        boolean hovered = interactive && MathUtil.isHovered(lx, ly, pillX, pillY, pillW, pillH);
        if (hovered) {
            cursor = StandardCursors.POINTING_HAND;
        }

        Render2DEngine.drawRoundedRect(context, pillX, pillY, pillW, pillH, ctrlR,
                ColorUtil.multiplyAlpha(controlBase, (hovered ? 0.96f : 0.78f) * masterAlpha));
        Render2DEngine.drawRoundedOutline(context, pillX, pillY, pillW, pillH, ctrlR, 1.0f,
                ms.isExpanded() ? ColorUtil.multiplyAlpha(accent, 0.5f * masterAlpha)
                        : (hovered ? ColorUtil.multiplyAlpha(accent, 0.45f * masterAlpha) : subtleHairline));
        String trimmed = FontManager.MEDIUM.trimToWidth(pillText, pillW - 22.0f, 11.0f);
        FontManager.MEDIUM.drawVCentered(context, trimmed, pillX + 7.5f, pillY, pillH, 11.0f, textPrimary);
        IconManager.drawIcon(context, "chevron_down", pillX + pillW - 15.0f, pillY + (pillH - 10.5f) * 0.5f, 10.5f, textSecondary);

        if (interactive) {
            hitBoxes.add(new HitBox(x, y, w, 26.0f, true, (btn, mx, my) -> {
                if (btn == 0) {
                    ms.toggleExpanded();
                    return true;
                }
                return false;
            }));
        }

        float exp = ms.getExpandProgress();
        if (exp > 0.01f) {
            float oy = y + 26.0f + 4.0f;
            float clipH = Math.max(0.0f, h - 26.0f - 2.0f);
            Render2DEngine.pushScissor(context, x, oy - 2.0f, w, clipH + 4.0f);
            Render2DEngine.drawRoundedRect(context, x + 4.0f, oy + 1.0f, 2.0f, Math.max(4.0f, clipH - 4.0f), 1.0f,
                    ColorUtil.multiplyAlpha(accent, 0.48f * exp * masterAlpha));
            float ry = oy;
            for (String opt : ms.options()) {
                boolean on = ms.isEnabled(opt);
                boolean rowHover = interactive && exp > 0.85f && MathUtil.isHovered(lx, ly, x, ry, w, 22.0f);
                if (rowHover) {
                    cursor = StandardCursors.POINTING_HAND;
                }
                float bx = x + 12.0f;
                float by = ry + 4.5f;
                Render2DEngine.drawRoundedRect(context, bx, by, 13.0f, 13.0f, 4.0f,
                        on ? ColorUtil.withAlphaFloat(accent, masterAlpha) : ColorUtil.multiplyAlpha(controlBase, 0.8f * masterAlpha));
                if (on) {
                    IconManager.drawIcon(context, "check", bx + 1.5f, by + 1.5f, 10.0f, 0xFFFFFFFF);
                }
                FontManager.REGULAR.drawVCentered(context, Lang.t(opt), bx + 21.0f, ry, 22.0f, 11.5f, on ? textPrimary : textSecondary);
                final String option = opt;
                if (interactive && exp > 0.85f) {
                    hitBoxes.add(new HitBox(x, ry, w, 22.0f, true, (btn2, mx2, my2) -> {
                        if (btn2 == 0) {
                            ms.toggle(option);
                            return true;
                        }
                        return false;
                    }));
                }
                ry += 25.0f;
            }
            Render2DEngine.popScissor(context);
        }
        return cursor;
    }

    private Cursor renderStringSetting(
            DrawContext context,
            StringSetting ss,
            float x, float y, float w, float h,
            float lx, float ly, boolean interactive,
            float ctrlR, int accent, int controlBase, int textPrimary, int textSecondary, int subtleHairline, float masterAlpha,
            Cursor cursor
    ) {
        float fieldW = Math.min(w * 0.5f, 150.0f);
        float fieldH = 21.0f;
        float fieldX = x + w - fieldW;
        float fieldY = y + (26.0f - fieldH) * 0.5f;
        String label = FontManager.REGULAR.trimToWidth(ss.label(), Math.max(40.0f, w - fieldW - 8.0f), 12.0f);
        FontManager.REGULAR.drawVCentered(context, label, x, y, 26.0f, 12.0f, textPrimary);

        boolean editing = editingString == ss && textFocus == TextFocus.STRING;
        boolean hovered = interactive && MathUtil.isHovered(lx, ly, fieldX, fieldY, fieldW, fieldH);
        if (hovered) {
            cursor = StandardCursors.IBEAM;
        }

        float fieldR = Math.min(ctrlR, 7.0f);
        int bg = ColorUtil.withAlphaFloat(controlBase, (editing ? 0.92f : 0.68f) * ColorUtil.alphaFloat(controlBase) * masterAlpha);
        Render2DEngine.drawRoundedRect(context, fieldX, fieldY, fieldW, fieldH, fieldR, bg);
        Render2DEngine.drawRoundedOutline(context, fieldX, fieldY, fieldW, fieldH, fieldR, 1.0f,
                editing ? ColorUtil.multiplyAlpha(accent, 0.72f * masterAlpha) : subtleHairline);

        String shown = editing ? editBuffer.toString() : ss.get();
        String caret = (editing && ((System.currentTimeMillis() / 500L) % 2L == 0L)) ? "|" : "";
        String text = shown + caret;
        float tw = FontManager.MONO.getWidth(text, 11.0f);
        float tx = tw <= fieldW - 12.0f ? fieldX + 6.0f : fieldX + fieldW - 6.0f - tw;
        FontManager.MONO.drawVCentered(context, FontManager.MONO.trimToWidth(text, fieldW - 12.0f, 11.0f), tx, fieldY, fieldH, 11.0f, textPrimary);

        if (interactive && ss.isEditable()) {
            hitBoxes.add(new HitBox(fieldX, fieldY, fieldW, fieldH, true, (btn, mx, my) -> {
                if (btn == 0) {
                    editingString = ss;
                    editBuffer.setLength(0);
                    editBuffer.append(ss.get());
                    textFocus = TextFocus.STRING;
                    searchFocused = false;
                    return true;
                }
                return false;
            }));
        }
        return cursor;
    }

    private static float nestedRadius(float outerRadius, float scaleFactor, float minSubtract) {
        if (outerRadius <= 0.5f) {
            return 0.0f;
        }
        float scaled = outerRadius * scaleFactor;
        if (minSubtract > 0.0f && outerRadius > minSubtract + 2.0f) {
            scaled = Math.min(scaled, outerRadius - minSubtract);
        }
        return Math.max(2.0f, scaled);
    }

    private void updateColorHsbFromMouse(float lx, float ly) {
        if (activeColorHsb == null) {
            return;
        }
        float sat = MathUtil.clamp((lx - activePickerX) / activePickerW, 0.0f, 1.0f);
        float bri = 1.0f - MathUtil.clamp((ly - activePickerY) / activePickerH, 0.0f, 1.0f);
        activeColorHsb.setHsb(activeColorHsb.getHue(), sat, bri);
    }

    private StringBuilder activeBuilder() {
        return switch (textFocus) {
            case STRING -> editBuffer;
            case CONFIG_NAME -> configNameInput;
            case CONFIG_RENAME -> configRenameInput;
            case ACCOUNT_NAME -> accountNameInput;
            case ACCOUNT_SEARCH -> accountSearchInput;
            default -> null;
        };
    }

    private void finishTextEdit() {
        textFocus = TextFocus.NONE;
        editingString = null;
    }

    private void backspaceActiveInput(boolean clearAll) {
        StringBuilder b = activeBuilder();
        if (b == null || b.length() == 0) {
            return;
        }
        if (clearAll) {
            b.setLength(0);
        } else {
            b.setLength(b.offsetByCodePoints(b.length(), -1));
        }
        if (textFocus == TextFocus.STRING && editingString != null) {
            editingString.set(editBuffer.toString());
        }
    }

    private void appendToActiveInput(String s) {
        StringBuilder b = activeBuilder();
        if (b == null || s.isEmpty()) {
            return;
        }
        if (textFocus == TextFocus.STRING && editingString != null) {
            for (int i = 0; i < s.length(); ) {
                int cp = s.codePointAt(i);
                i += Character.charCount(cp);
                if (!editingString.getFilter().test(cp)) {
                    continue;
                }
                if (editBuffer.codePointCount(0, editBuffer.length()) >= editingString.getMaxLength()) {
                    break;
                }
                editBuffer.appendCodePoint(cp);
            }
            editingString.set(editBuffer.toString());
            return;
        }
        int max = textFocus == TextFocus.ACCOUNT_NAME ? 16 : 48;
        for (int i = 0; i < s.length() && b.length() < max; ) {
            int cp = s.codePointAt(i);
            i += Character.charCount(cp);
            b.appendCodePoint(cp);
        }
    }

    private void clearActiveDrags() {
        draggingWindow = false;
        resizingByTriangle = false;
        activeSlider = null;
        activeColorHsb = null;
        activeColorHue = null;
        activeColorAlpha = null;
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float lx = (float) click.x() - winX;
        float ly = (float) click.y() - winY;
        int button = click.button();

        if (listeningModule != null || listeningKeybindSetting != null) {
            if (button >= 2) {
                int code = BindSetting.mouseCode(button);
                if (listeningModule != null) {
                    listeningModule.setKeyBind(code);
                    NotificationManager.INSTANCE.onModuleKeybindChanged(
                            listeningModule, KeybindUtil.formatKey(code), false);
                } else {
                    listeningKeybindSetting.setKey(code);
                    if (listeningKeybindSetting == GuiSettings.INSTANCE.clickGuiBind) {
                        syncClickGuiBind();
                    }
                }
                listeningModule = null;
                listeningKeybindSetting = null;
                ConfigManager.save();
            } else {
                listeningModule = null;
                listeningKeybindSetting = null;
            }
            return true;
        }
        textFocus = TextFocus.NONE;
        editingString = null;

        searchFocused = false;

        // 1. Priority check: Resize STRICTLY via bottom-right triangle grip ONLY!
        if (button == 0 && isHoveringResizeTriangle(lx, ly)) {
            resizingByTriangle = true;
            resizeStartMouseX = (float) click.x();
            resizeStartMouseY = (float) click.y();
            resizeStartW = winW;
            resizeStartH = winH;
            return true;
        }

        // 2. Dispatch hitboxes in reverse draw order
        float contentW = winW - CONTENT_X - OUTER_PAD;
        float viewH = winH - VIEW_Y - OUTER_PAD;
        boolean inViewport = MathUtil.isHovered(lx, ly, CONTENT_X, VIEW_Y, contentW, viewH);
        for (int i = hitBoxes.size() - 1; i >= 0; i--) {
            HitBox hb = hitBoxes.get(i);
            if (hb.insideViewport() && !inViewport) {
                continue;
            }
            if (hb.contains(lx, ly)) {
                if (hb.action().onClick(button, lx, ly)) {
                    return true;
                }
            }
        }

        listeningModule = null;
        listeningKeybindSetting = null;

        // 3. Window drag by top header / sidebar brand region
        if (button == 0 && MathUtil.isHovered(lx, ly, 0.0f, 0.0f, winW, 56.0f)) {
            draggingWindow = true;
            dragOffsetX = (float) click.x() - winX;
            dragOffsetY = (float) click.y() - winY;
            return true;
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (resizingByTriangle) {
            float dx = (float) click.x() - resizeStartMouseX;
            float dy = (float) click.y() - resizeStartMouseY;
            float minW = minWinW();
            float minH = minWinH();

            winW = MathUtil.clamp(resizeStartW + dx, minW, Math.max(minW, this.width - winX - 6.0f));
            winH = MathUtil.clamp(resizeStartH + dy, minH, Math.max(minH, this.height - winY - 6.0f));
            return true;
        }

        if (draggingWindow) {
            winX = (float) click.x() - dragOffsetX;
            winY = (float) click.y() - dragOffsetY;
            clampWindowPosition();
            return true;
        }

        float lx = (float) click.x() - winX;
        float ly = (float) click.y() - winY;

        if (activeSlider != null) {
            activeSlider.setFromFraction((lx - activeSliderX) / activeSliderW);
            return true;
        }
        if (activeColorHsb != null) {
            updateColorHsbFromMouse(lx, ly);
            return true;
        }
        if (activeColorHue != null) {
            activeColorHue.setHue(MathUtil.clamp((lx - activeHueX) / activeHueW, 0.0f, 1.0f) * 359.9f);
            return true;
        }
        if (activeColorAlpha != null) {
            activeColorAlpha.setAlpha(Math.round(MathUtil.clamp((lx - activeAlphaX) / activeAlphaW, 0.0f, 1.0f) * 255.0f));
            return true;
        }

        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        boolean hadDrag = draggingWindow || resizingByTriangle || activeSlider != null
                || activeColorHsb != null || activeColorHue != null || activeColorAlpha != null;
        clearActiveDrags();
        if (hadDrag) {
            saveGeometryAndConfig();
            return true;
        }
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (Math.abs(verticalAmount) > 0.001) {
            if (selectedPage != null) {
                float stepP = GuiSettings.INSTANCE.scrollSpeed.getValue() * 1.45f;
                pageScrollTarget = MathUtil.clamp(pageScrollTarget - (float) verticalAmount * stepP, 0.0f, pageMaxScroll);
                return true;
            }
            GuiSettings ui = GuiSettings.INSTANCE;
            Category scrollKey = !searchQuery.trim().isEmpty() ? Category.COMBAT : selectedCategory;
            float step = ui.scrollSpeed.getValue() * 1.45f;
            float cur = targetScrollByCat.getOrDefault(scrollKey, 0.0f);
            float next = MathUtil.clamp(cur - (float) verticalAmount * step, 0.0f, currentMaxScroll);
            targetScrollByCat.put(scrollKey, next);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();

        if (listeningModule != null) {
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE) {
                listeningModule.setKeyBind(GLFW.GLFW_KEY_UNKNOWN);
                NotificationManager.INSTANCE.onModuleKeybindChanged(listeningModule, "", true);
            } else {
                listeningModule.setKeyBind(key);
                NotificationManager.INSTANCE.onModuleKeybindChanged(listeningModule, KeybindUtil.formatKey(key), false);
            }
            listeningModule = null;
            ConfigManager.save();
            return true;
        }

        if (listeningKeybindSetting != null) {
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE) {
                listeningKeybindSetting.setKey(GLFW.GLFW_KEY_UNKNOWN);
            } else {
                listeningKeybindSetting.setKey(key);
            }
            listeningKeybindSetting = null;
            syncClickGuiBind();
            ConfigManager.save();
            return true;
        }

        if (searchFocused) {
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                searchFocused = false;
                return true;
            }
            if (key == GLFW.GLFW_KEY_BACKSPACE) {
                if (!searchQuery.isEmpty()) {
                    if ((input.modifiers() & GLFW.GLFW_MOD_CONTROL) != 0) {
                        searchQuery = "";
                    } else {
                        int prevCp = searchQuery.offsetByCodePoints(searchQuery.length(), -1);
                        searchQuery = searchQuery.substring(0, prevCp);
                    }
                }
                return true;
            }
            return true;
        }

        if (textFocus != TextFocus.NONE) {
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                if (textFocus == TextFocus.CONFIG_NAME) {
                    createConfigFromInput();
                } else if (textFocus == TextFocus.CONFIG_RENAME) {
                    confirmConfigRename();
                } else if (textFocus == TextFocus.ACCOUNT_NAME) {
                    addAccountFromInput();
                }
                finishTextEdit();
                return true;
            }
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                finishTextEdit();
                return true;
            }
            if (key == GLFW.GLFW_KEY_BACKSPACE) {
                backspaceActiveInput((input.modifiers() & GLFW.GLFW_MOD_CONTROL) != 0);
                return true;
            }
            return true;
        }

        int clickGuiKey = GuiSettings.INSTANCE.clickGuiBind.getKey();
        if (key == GLFW.GLFW_KEY_ESCAPE
                || (clickGuiKey >= 0 && key == clickGuiKey)) {
            requestClose();
            return true;
        }

        if (key == GLFW.GLFW_KEY_F && (input.modifiers() & GLFW.GLFW_MOD_CONTROL) != 0) {
            searchFocused = true;
            return true;
        }

        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (listeningModule != null || listeningKeybindSetting != null) {
            return true;
        }
        if (textFocus != TextFocus.NONE && input.isValidChar()) {
            appendToActiveInput(input.asString());
            return true;
        }
        if (searchFocused && input.isValidChar()) {
            String s = input.asString();
            if (!s.isEmpty() && searchQuery.length() < 32) {
                searchQuery += s;
                return true;
            }
        }
        return super.charTyped(input);
    }
}
