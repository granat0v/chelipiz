package zombie.client.ui.menu;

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
import zombie.client.config.ConfigManager;
import zombie.client.i18n.Lang;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.InterfaceModule;
import zombie.client.module.impl.Sounds;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.Setting;
import zombie.client.module.setting.StringSetting;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Glass;
import zombie.client.ui.KeyNames;
import zombie.client.ui.Material;
import zombie.client.ui.Switch;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;
import zombie.client.ui.theme.Presets;
import zombie.client.ui.theme.ThemeColor;
import zombie.client.ui.theme.ThemeData;
import zombie.client.ui.theme.ThemeManager;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/**
 * ClickGUI — ThunderHack-form columns over a living haze, drawn by the client renderer.
 * <p>
 * Six draggable columns (Search, Combat, Movement, Visuals, Player, Client) on the 960x540
 * logical screen. A row click toggles the module; the chevron (or turning a module on) unfolds
 * its settings as a sheet under the row — downward near the top of the column, upward near the
 * bottom, on a spring, like paper pulled from the row. The right button opens the module menu
 * (bind, reset, on/off, hide). The gear in the Client header opens the settings pages modal:
 * Interface, Themes, Ambience, Configs, Accounts and Keys.
 * <p>
 * Behind the glass there is a shader haze board with drifting mist banks and slow accent glows;
 * the columns open by burning in through a theme-coloured ember front and close by burning shut
 * the same front in reverse (Canvas KIND_BURN). The screen is a {@link UiLayer}: input arrives in
 * {@link #mouseClicked}, {@link #keyPressed} and {@link #charTyped}; Esc unwinds the topmost
 * layer first (prompt, menu, sheet, search) and only then closes the ClickGUI.
 */
public final class ClickGuiScreen extends Screen implements UiLayer {
    // ---------------------------------------------------------------- geometry (logical units)

    private static final float DESIGN_W = 960f;
    private static final float DESIGN_H = 540f;
    private static final float COL_TOP = 38f;
    private static final float HEAD_H = 29f;
    private static final float ROW_H = 21f;
    private static final float COL_RADIUS = 14f;
    private static final float COL_GAP = 9f;
    /** How long a column takes to burn in on open, seconds. */
    private static final float BURN_TIME = 0.62f;
    /** How long the columns take to burn shut on close, seconds. */
    private static final float CLOSE_TIME = 0.45f;
    /** How far the columns drift with the pointer (edges a little more), logical units. */
    private static final float PARALLAX = 3.4f;

    private static final float BTN_H = 28f;
    private static final float SMALL_BTN_H = 24f;
    private static final float ICON_BTN = 26f;
    private static final float ROW_H_PAGE = 42f;
    private static final float MODAL_W = 560f;
    private static final float MODAL_H = 452f;
    private static final float MENU_MIN_W = 176f;
    private static final float MENU_ITEM_H = 26f;

    // meter heights
    private static final float METER_H = 27f;
    private static final float NUMBER_H = 36f;
    private static final float ACTION_H = 30f;
    private static final float CHIP_H = 20f;
    private static final float KEYCAP_H = 17f;

    // type sizes
    private static final float NAME_SIZE = 11f;
    private static final float HEAD_SIZE = 11.5f;
    private static final float LABEL_SIZE = 11f;
    private static final float BODY_SIZE = 11.5f;
    private static final float SMALL_SIZE = 10.5f;
    private static final float META_SIZE = 9.5f;
    private static final float TITLE_SIZE = 14.5f;

    private static final float SCROLL_STEP = 44f;
    private static final float TOAST_TIME = 2.0f;
    private static final float CONFIRM_TIME = 2.6f;

    private static final int QUICK_COLOURS[] = {
            0xFF38BDF8, 0xFF34D399, 0xFFFACC15, 0xFFFB923C,
            0xFFF87171, 0xFFE879F9, 0xFFA855F7, 0xFFF1F5F9
    };

    // ---------------------------------------------------------------- small value types

    private record Hit(float x, float y, float w, float h, Runnable action) {
    }

    private record MenuItem(String label, String right, boolean danger, boolean separator, boolean disabled,
                            Runnable action) {
        static MenuItem of(String label, Runnable action) {
            return new MenuItem(label, "", false, false, false, action);
        }

        static MenuItem of(String label, String right, Runnable action) {
            return new MenuItem(label, right, false, false, false, action);
        }

        static MenuItem off(String label, boolean disabled, Runnable action) {
            return new MenuItem(label, "", false, false, disabled, action);
        }

        static MenuItem sep() {
            return new MenuItem("", "", false, true, false, null);
        }
    }

    /** One column of the ClickGUI: a header, then its module rows (and maybe the open sheet). */
    private static final class Panel {
        final String title;
        final int icon;
        final Category cat;
        boolean search;
        float x;
        float y;
        float w;
        float h;
        /** Set once the column has been dragged: its own placement wins over the automatic one. */
        boolean custom;
        float scroll;
        float scrollTarget;
        float scrollMax;
        float bodyY;
        float bodyH;
        /** Burn-in of the column when the window opens: 0 = covered by the sheet, 1 = gone. */
        float reveal = 1f;
        boolean revealArmed;
        List<Module> list = new ArrayList<>();

        Panel(String title, int icon, Category cat) {
            this.title = title;
            this.icon = icon;
            this.cat = cat;
            this.w = 150f;
            this.h = HEAD_H + ROW_H * 6f;
        }
    }

    private enum Modal {NONE, PAGES, BIND, PICKER, PROMPT, STRING}

    private enum Page {IFACE, THEMES, AMBIENCE, CONFIGS, ACCOUNTS, KEYS}

    private enum PromptKind {NEW_CONFIG, RENAME_CONFIG}

    // ---------------------------------------------------------------- persisted UI memory

    /**
     * Tiny persisted memory of the ClickGui so the open settings sheet survives closing the screen
     * and a module hidden from a column stays hidden: {@code config/zombie/clickgui.properties}.
     */
    private static final class Memory {
        private static Properties props;
        private static boolean loaded;

        private static Path file() {
            return net.fabricmc.loader.api.FabricLoader.getInstance().getConfigDir()
                    .resolve("zombie").resolve("clickgui.properties");
        }

        private static void ensure() {
            if (loaded) {
                return;
            }
            loaded = true;
            props = new Properties();
            Path p = file();
            if (Files.isRegularFile(p)) {
                try (InputStream in = Files.newInputStream(p)) {
                    props.load(in);
                } catch (IOException ignored) {
                    // a broken file just means no memory
                }
            }
        }

        static String open() {
            ensure();
            String v = props.getProperty("open", "");
            return v.isEmpty() ? null : v;
        }

        static void setOpen(String name) {
            ensure();
            if (name == null || name.isEmpty()) {
                props.remove("open");
            } else {
                props.setProperty("open", name);
            }
            save();
        }

        static List<String> hiddenAll() {
            ensure();
            List<String> list = new ArrayList<>();
            String raw = props.getProperty("hidden", "");
            if (!raw.isEmpty()) {
                for (String part : raw.split(",")) {
                    if (!part.isEmpty()) {
                        list.add(part);
                    }
                }
            }
            return list;
        }

        static void clearHidden() {
            ensure();
            props.remove("hidden");
            save();
        }

        static boolean hidden(String module) {
            ensure();
            String raw = props.getProperty("hidden", "");
            if (raw.isEmpty()) {
                return false;
            }
            for (String part : raw.split(",")) {
                if (part.equals(module)) {
                    return true;
                }
            }
            return false;
        }

        static void setHidden(String module, boolean hidden) {
            ensure();
            List<String> list = new ArrayList<>();
            String raw = props.getProperty("hidden", "");
            if (!raw.isEmpty()) {
                for (String part : raw.split(",")) {
                    if (!part.isEmpty() && !part.equals(module)) {
                        list.add(part);
                    }
                }
            }
            if (hidden) {
                list.add(module);
            }
            if (list.isEmpty()) {
                props.remove("hidden");
            } else {
                props.setProperty("hidden", String.join(",", list));
            }
            save();
        }

        private static void save() {
            Path p = file();
            try {
                Files.createDirectories(p.getParent());
                try (OutputStream out = Files.newOutputStream(p)) {
                    props.store(out, "ClickGUI interface memory");
                }
            } catch (IOException ignored) {
                // best effort only
            }
        }
    }

    // ---------------------------------------------------------------- state

    private final Screen parent;
    private final AccountsView accounts = new AccountsView(true);

    private float screenW = DESIGN_W;
    private float screenH = DESIGN_H;
    private float dt;
    private float uiTime;

    private final StringBuilder query = new StringBuilder();
    private boolean searchFocused;
    private float caretTime;

    private String openName;
    private Module hoverModule;
    private String hoverSetting;
    private String hoverSettingLabel = "";
    private String hoverHint = "";
    private final Anim hoverHintAnim = new Anim(0f, 13f);
    private float modalScroll;
    private float modalScrollMax;
    private float wheelCooldown;

    private final Anim windowIn = new Anim(0f, 9f);
    private final Anim modalIn = new Anim(0f, 16f);
    private float parallaxX;
    private float parallaxY;
    /** 0 = the screen is open, 1 = its panels have burnt shut and it is about to close. */
    private float closing;
    private boolean closingRequested;
    private boolean closeCommitted;
    private final Anim pageIn = new Anim(0f, 16f);
    /** Ambience page: which layers are unfolded. */
    private final Set<Integer> ambienceOpen = new HashSet<>();
    private final Map<Integer, Spring> ambienceUnfold = new HashMap<>();
    /** Per-module sheet springs and the direction each sheet grows (true = downward). */
    private final Map<String, Spring> unfold = new HashMap<>();
    private final Set<String> unfoldOut = new HashSet<>();
    private final Map<String, Boolean> unfoldDown = new HashMap<>();
    /** Switch knob animation, keyed by the setting (or module / layer) it belongs to. */
    private final Map<Object, Anim> switchAnims = new HashMap<>();

    private float toastAge = TOAST_TIME;
    private String toast = "";
    private int toastColor;
    private boolean toastBright;
    private String confirmDelete;
    private float confirmAge;

    private Modal modal = Modal.NONE;
    private Page page = Page.IFACE;
    private PromptKind promptKind = PromptKind.NEW_CONFIG;
    private final StringBuilder promptInput = new StringBuilder();
    private float promptCaret;
    private String promptError = "";
    private String promptTarget;
    private StringSetting promptSetting;

    private Module bindModule;
    private BindSetting bindSetting;

    // colour picker state
    private ColorSetting pickSetting;
    private float pickHue;
    private float pickSat;
    private float pickVal;
    private float pickAlpha = 1f;
    private boolean pickAlphaOn;
    private int pickDrag; // 0 none, 1 sat/val, 2 hue, 3 alpha
    private float pickX, pickY, pickW;
    private float pickSvX, pickSvY, pickSvW, pickSvH;
    private float pickHueX, pickHueY, pickHueW, pickHueH;
    private float pickAlphaX, pickAlphaY, pickAlphaW, pickAlphaH;

    private final List<MenuItem> menuItems = new ArrayList<>();
    private float menuX;
    private float menuY;
    private float menuW;
    private float menuH;
    private final Anim menuIn = new Anim(0f, 18f);

    // hit boxes of the frame drawn this pass; input is dispatched against them
    private final List<Hit> hits = new ArrayList<>();
    private final List<Hit> modalHits = new ArrayList<>();
    private final List<Hit> menuHits = new ArrayList<>();

    private List<Panel> panels = new ArrayList<>();
    private Panel dragPanel;
    private float dragGrabX;
    private float dragGrabY;
    private float dragStartX;
    private float dragStartY;
    private boolean panelMoved;

    private NumberSetting dragSlider;
    private float dragX;
    private float dragW;

    // layout of this pass (logical units)
    private float modalX;
    private float modalY;
    private float modalW;
    private float modalH;
    private float bodyX;
    private float bodyY;
    private float bodyW;
    private float bodyH;

    private Cursor cursor = StandardCursors.ARROW;
    private float lastMx;
    private float lastMy;

    public ClickGuiScreen(Screen parent) {
        super(Text.literal("ClickGUI"));
        this.parent = parent;
        String remembered = Memory.open();
        if (remembered != null) {
            Module m = byName(remembered);
            if (m != null && inFolder(m) && shown(m)) {
                openName = m.name();
                unfoldDown.put(m.name(), true);
            }
        }
    }

    // ---------------------------------------------------------------- Screen lifecycle

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void close() {
        if (!closeCommitted) {
            // closing is animated: the columns burn shut and only then does the screen go
            if (!closingRequested) {
                closingRequested = true;
                Sounds.userInput();
            }
            return;
        }
        Memory.setOpen(openName);
        accounts.hidden();
        ModuleManager.save();
        if (this.client != null) {
            this.client.setScreen(parent);
        }
    }

    /** Leaves the screen right away, without the closing animation (a theme switch rebuilds the menu). */
    private void leaveNow() {
        closeCommitted = true;
        close();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        context.setCursor(cursor);
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    /**
     * The living backdrop behind the columns: a dim of the world, then a board of shader haze
     * (domain-warped mist banks drifting between the theme colours) with slow breathing accent
     * glows wandering through it. Drawn in the backdrop pass, so the glass of the panels blurs
     * and refracts it like real fog behind frosted glass.
     */
    @Override
    public void renderBackdrop(Canvas c, float deltaSeconds) {
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        float enter = Easing.outCubic(windowIn.get());
        float leave = 1f - Easing.outCubic(closing);
        float a = enter * leave;
        if (a <= 0.004f) {
            return;
        }
        c.fill(Shape.rect(0f, 0f, w, h), Colors.alpha(scrimColor(), 0.30f * a));

        float t = uiTime;
        // the mist covers the whole frame edge to edge (extended past the borders, so no board
        // edge is ever visible) and stays a whisper over the world, not a slab over it
        Shape board = Shape.rect(-48f, -48f, w + 96f, h + 96f);
        int mistA = Colors.lerp(Colors.withAlpha(Theme.solidPanel(), 0xFF), Theme.accent, 0.18f);
        c.haze(board, Colors.alpha(mistA, 0.30f * a), Theme.ACCENT_2 & 0xFFFFFF, t % 4096f);

        // slow accent glows breathing inside the mist, each on its own drift period and depth
        glowOrb(c, w * 0.26f + (float) Math.sin(t * 0.11) * 46f + parallaxX * 7f,
                h * 0.30f + (float) Math.cos(t * 0.073) * 30f + parallaxY * 5f,
                95f, Theme.accent, 0.10f * (0.85f + 0.15f * (float) Math.sin(t * 0.23)) * a);
        glowOrb(c, w * 0.74f + (float) Math.cos(t * 0.091 + 2.1) * 54f - parallaxX * 5f,
                h * 0.60f + (float) Math.sin(t * 0.063 + 1.3) * 34f - parallaxY * 4f,
                125f, Theme.ACCENT_2, 0.08f * (0.85f + 0.15f * (float) Math.sin(t * 0.19 + 2.0)) * a);
        glowOrb(c, w * 0.50f + (float) Math.sin(t * 0.052 + 4.0) * 74f,
                h * 0.88f + (float) Math.cos(t * 0.081 + 0.7) * 18f,
                85f, Theme.accent, 0.07f * (0.85f + 0.15f * (float) Math.sin(t * 0.27 + 4.0)) * a);
    }

    private static void glowOrb(Canvas c, float cx, float cy, float radius, int argb, float alpha) {
        if (alpha <= 0.004f) {
            return;
        }
        c.shadow(Shape.circle(cx, cy, radius), radius * 0.9f, Colors.alpha(argb, alpha), false);
    }

    /** The surface of a column: the client material (liquid glass or blur) with a hairline rim. */
    private static void panelSurface(Canvas c, Shape box, float shadow) {
        c.shadow(box, shadow, Theme.SHADOW, true);
        Material.menu(c, box, Theme.PANEL_TINT);
        float smoke = Material.smoke();
        if (smoke > 0.01f) {
            int tint = Theme.solidPanel();
            int base = Theme.DARK ? Colors.alpha(tint, smoke)
                    : Colors.alpha(tint, Math.min(0.92f, smoke + 0.18f));
            c.fill(box, base);
        }
        c.stroke(box, 0.85f, Colors.alpha(Theme.TEXT, 0.10f));
    }

    /** Fully opaque panel color: surfaces that sit over other panels must not let them bleed through. */
    private static int opaquePanel() {
        return Colors.withAlpha(Theme.solidPanel(), 0xFF);
    }

    /** Sheet surface inside a column: a quiet step lighter than the column, still opaque. */
    private static int sheetSurface() {
        return Colors.lerp(opaquePanel(), Theme.TEXT, Theme.DARK ? 0.08f : 0.0f);
    }

    /** Dim behind the window: a deep shade of the theme background rather than a fixed blue-black. */
    private static int scrimColor() {
        return Colors.withAlpha(Colors.lerp(Theme.solidPanel(), 0xFF000000, 0.55f), 0xFF);
    }

    // ---------------------------------------------------------------- helpers

    private static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }

    /** Top of the columns: near the top on a 16:9 window, nudged down on taller ones. */
    private float panelTop() {
        return COL_TOP + Math.min(44f, Math.max(0f, screenH - DESIGN_H) * 0.35f);
    }

    private float panelMaxHeight(float y) {
        // the bottom 44 units stay clear for the hotbar, so no column ever slides under it
        return Math.max(96f, screenH - y - 44f);
    }

    private static float clamp(float v, float lo, float hi) {
        return v < lo ? lo : (v > hi ? hi : v);
    }

    private static Module byName(String name) {
        for (Module m : ModuleManager.all()) {
            if (m.name().equals(name)) {
                return m;
            }
        }
        return null;
    }

    /** Interface and Commands hold client pages and never appear as folder cards. */
    private static boolean inFolder(Module m) {
        return m != null && !m.isSettingsOnly();
    }

    /** Modules of the column that were hidden from it through the module menu. */
    private static List<Module> hiddenModules(Category cat) {
        List<Module> out = new ArrayList<>();
        for (Module m : ModuleManager.byCategory(cat)) {
            if (inFolder(m) && !shown(m)) {
                out.add(m);
            }
        }
        return out;
    }

    private static boolean shown(Module m) {
        return !Memory.hidden(m.name());
    }

    private static String t(String english) {
        return Lang.t(english);
    }

    private String bindLabel(Module m) {
        BindSetting b = m.bind();
        return b == null || !b.isBound() ? "" : KeyNames.name(b.key());
    }

    private void say(String text) {
        say(text, Theme.TEXT_DIM);
    }

    private void say(String text, int color) {
        toast = text;
        toastColor = color;
        toastBright = color == Theme.TEXT_DIM;
        toastAge = 0f;
    }

    private void resetModule(Module m) {
        for (Setting<?> s : m.settings()) {
            s.reset();
        }
        say(String.format(t("%s reset to defaults"), m.name()), Theme.TEXT_DIM);
    }

    private void toggleModule(Module m, boolean on) {
        if (m == null || m.isSettingsOnly() || m.isEnabled() == on) {
            return;
        }
        m.setEnabled(on);
        hoverHintAnim.snap(0f);
    }

    /** Animated on-state for a switch (setting, module or layer key). */
    private float switchT(Object key, boolean on) {
        Anim a = switchAnims.computeIfAbsent(key, k -> new Anim(on ? 1f : 0f, 16f));
        return a.update(dt, on ? 1f : 0f);
    }

    private void setModal(Modal m) {
        modal = m;
        if (m != Modal.NONE) {
            modalIn.snap(0f);
        }
    }

    private void closeMenu() {
        menuItems.clear();
    }

    private boolean menuOpen() {
        return !menuItems.isEmpty();
    }

    private void openMenu(float x, float y, List<MenuItem> items) {
        menuItems.clear();
        menuItems.addAll(items);
        menuW = MENU_MIN_W;
        menuH = 10f;
        for (MenuItem item : menuItems) {
            if (item.separator) {
                menuH += 11f;
                continue;
            }
            float w = Fonts.MONT.width(item.label, LABEL_SIZE) + 30f;
            if (!item.right.isEmpty()) {
                w += Fonts.MONO.width(item.right, META_SIZE) + 14f;
            }
            menuW = Math.max(menuW, w);
            menuH += MENU_ITEM_H;
        }
        menuH += 10f;
        menuW = Math.min(menuW, screenW - 12f);
        menuX = clamp(x, 6f, Math.max(6f, screenW - menuW - 6f));
        menuY = clamp(y, 6f, Math.max(6f, screenH - menuH - 6f));
        menuIn.snap(0f);
    }

    private boolean escape() {
        if (modal != Modal.NONE) {
            closeModal();
            return true;
        }
        if (menuOpen()) {
            closeMenu();
            return true;
        }
        if (openName != null) {
            foldSheet();
            return true;
        }
        if (searchFocused || query.length() > 0) {
            query.setLength(0);
            searchFocused = false;
            return true;
        }
        return false;
    }

    private void closeModal() {
        setModal(Modal.NONE);
        promptError = "";
        promptInput.setLength(0);
        promptTarget = null;
        promptSetting = null;
        bindModule = null;
        bindSetting = null;
        pickSetting = null;
        pickDrag = 0;
        accounts.hidden();
    }

    // ---------------------------------------------------------------- data

    private List<Module> folderModules(Category cat) {
        List<Module> out = new ArrayList<>();
        for (Module m : ModuleManager.byCategory(cat)) {
            if (inFolder(m) && shown(m)) {
                out.add(m);
            }
        }
        return out;
    }

    private static boolean hit(Module m, String q) {
        if (q.isEmpty()) {
            return true;
        }
        if (m.name().toLowerCase(Locale.ROOT).contains(q)) {
            return true;
        }
        if (m.displayDescription().toLowerCase(Locale.ROOT).contains(q)) {
            return true;
        }
        for (Setting<?> s : m.settings()) {
            if (s.label().toLowerCase(Locale.ROOT).contains(q)) {
                return true;
            }
        }
        return false;
    }

    /** Rows of a panel: a category sorted by name length (short names on top), or every match when searching. */
    private List<Module> listed(Category cat) {
        String q = query.toString().trim().toLowerCase(Locale.ROOT);
        List<Module> out = new ArrayList<>();
        if (cat == null) {
            for (Module m : ModuleManager.all()) {
                if (!m.isSettingsOnly() && shown(m) && inFolder(m) && hit(m, q)) {
                    out.add(m);
                }
            }
        } else {
            for (Module m : folderModules(cat)) {
                if (hit(m, q)) {
                    out.add(m);
                }
            }
        }
        out.sort((a, b) -> {
            int c = Integer.compare(a.name().length(), b.name().length());
            return c != 0 ? c : a.name().compareToIgnoreCase(b.name());
        });
        return out;
    }

    private String settingHit(Module m, String q) {
        if (q.isEmpty()) {
            return "";
        }
        if (m.name().toLowerCase(Locale.ROOT).contains(q)
                || m.displayDescription().toLowerCase(Locale.ROOT).contains(q)) {
            return "";
        }
        for (Setting<?> s : m.settings()) {
            if (s.label().toLowerCase(Locale.ROOT).contains(q)) {
                return s.label();
            }
        }
        return "";
    }

    private Module openModule() {
        return openName == null ? null : byName(openName);
    }

    private List<Setting<?>> visibleSettings(Module m) {
        List<Setting<?>> out = new ArrayList<>();
        if (m == null || m.settingsOnPage()) {
            return out;
        }
        for (Setting<?> s : m.settings()) {
            if (s.isVisible()) {
                out.add(s);
            }
        }
        return out;
    }

    /** The visible ones of a raw settings list (pages hide what their conditions hide). */
    private static List<Setting<?>> vis(List<Setting<?>> list) {
        List<Setting<?>> out = new ArrayList<>();
        for (Setting<?> s : list) {
            if (s.isVisible()) {
                out.add(s);
            }
        }
        return out;
    }

    private static List<Setting<?>> vis(Setting<?>[] list) {
        List<Setting<?>> out = new ArrayList<>();
        for (Setting<?> s : list) {
            if (s.isVisible()) {
                out.add(s);
            }
        }
        return out;
    }

    // ---------------------------------------------------------------- frame render

    @Override
    public void renderUi(Canvas c, float mx, float my, float deltaSeconds) {
        dt = Math.min(Math.max(deltaSeconds, 0f), 0.05f);
        uiTime += dt;
        caretTime += dt;
        promptCaret += dt;
        wheelCooldown = Math.max(0f, wheelCooldown - dt);
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();
        lastMx = mx;
        lastMy = my;
        cursor = StandardCursors.ARROW;

        if (toastAge < TOAST_TIME + 1f) {
            toastAge += dt;
        }
        if (confirmDelete != null) {
            confirmAge += dt;
            if (confirmAge > CONFIRM_TIME) {
                confirmDelete = null;
            }
        }
        if (closingRequested) {
            closing = Math.min(1f, closing + dt / CLOSE_TIME);
            if (closing >= 1f) {
                leaveNow();
                return;
            }
        }

        float enter = Easing.outCubic(windowIn.update(dt, 1f));
        // the pointer pulls the columns by a few units, like a stack of paper in a light wind
        float sway = Easing.outCubic(Math.min(1f, windowIn.get()));
        float targetX = clamp((mx - screenW * 0.5f) / Math.max(1f, screenW * 0.5f), -1f, 1f) * PARALLAX * sway;
        float targetY = clamp((my - screenH * 0.5f) / Math.max(1f, screenH * 0.5f), -1f, 1f) * PARALLAX * 0.6f * sway;
        float pk = 1f - (float) Math.exp(-6f * dt);
        parallaxX += (targetX - parallaxX) * pk;
        parallaxY += (targetY - parallaxY) * pk;

        hoverModule = null;
        hoverSetting = null;
        hoverSettingLabel = "";

        hits.clear();
        modalHits.clear();
        menuHits.clear();

        if (modal != Modal.NONE) {
            // the columns stay visible under the scrim but take no input
            drawPanels(c, mx, my);
            modalHits.clear();
            drawModal(c, mx, my);
            drawHoverHint(c, null);
        } else {
            drawPanels(c, mx, my);
            drawMenu(c, mx, my);
            drawHoverHint(c, menuOpen() ? null : hoverModule);
            drawToast(c);
        }
        enterVignette(c, enter);
        drawBrand(c, enter);
    }

    /** A soft theme-tinted vignette over the whole frame, so the columns sit in a pool of light. */
    private void enterVignette(Canvas c, float enter) {
        float a = 0.20f * enter * (1f - closing);
        if (a <= 0.004f) {
            return;
        }
        c.vignette(0f, 0f, screenW, screenH, Colors.alpha(0xFF000000, a));
    }

    /** The wordmark in the top-left corner: logo mark and the name with a soft accent glow, like light through mist. */
    private void drawBrand(Canvas c, float enter) {
        float a = enter * (1f - closing);
        if (a <= 0.004f) {
            return;
        }
        float cy = 15f;
        c.pushAlpha(a);
        c.icon(Icons.LOGO, 20f, cy, 12f, Theme.accent);
        c.textSoft(Fonts.MONT_XB, "Zombie", 32f, cy, 12.5f, Colors.alpha(Theme.accent, 0.5f), 5f);
        c.text(Fonts.MONT_XB, "Zombie", 32f, cy, 12.5f, Theme.TEXT);
        c.popAlpha();
    }

    /**
     * One plain line of help at the top of the screen: the description of the hovered module or
     * setting, the search summary, or the description of the open module. Just text — no plate
     * under it. A faint dark copy underneath keeps it readable over bright sky.
     */
    private void drawHoverHint(Canvas c, Module target) {
        target = hoverModule != null ? hoverModule : target;
        if (hoverSetting == null && target == null) {
            target = openModule();
        }
        String want;
        if (hoverSetting != null) {
            want = hoverSettingLabel.isEmpty() ? t(hoverSetting)
                    : hoverSettingLabel + " — " + t(hoverSetting);
        } else {
            want = target == null || target.description() == null ? "" : target.displayDescription();
        }
        if (want.isEmpty() && !query.toString().trim().isEmpty()) {
            int found = 0;
            for (Module m : ModuleManager.all()) {
                if (!m.isSettingsOnly() && shown(m) && hit(m, query.toString().trim().toLowerCase(Locale.ROOT))) {
                    found++;
                }
            }
            want = String.format(t("%d found"), found);
        }
        if (!want.isEmpty() && !want.equals(hoverHint)) {
            hoverHint = Fonts.MONT.trim(want, SMALL_SIZE, Math.max(80f, screenW - 260f));
            hoverHintAnim.snap(0f);
        }
        float k = Easing.outCubic(hoverHintAnim.update(dt, want.isEmpty() ? 0f : 1f));
        if (k <= 0.004f || hoverHint.isEmpty()) {
            return;
        }
        float cy = 13f - 3f * (1f - k);
        c.pushAlpha(k * (1f - closing));
        c.textCentered(Fonts.MONT, hoverHint, screenW * 0.5f, cy + 0.8f, SMALL_SIZE,
                Colors.alpha(0xFF000000, 0.45f));
        c.textCentered(Fonts.MONT, hoverHint, screenW * 0.5f, cy, SMALL_SIZE,
                Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, k));
        c.popAlpha();
    }

    // ---------------------------------------------------------------- columns

    /**
     * The columns spread evenly across the logical screen, search first; a dragged column keeps
     * its own placement. The edge columns sway a little more with the pointer — a shallow depth cue.
     */
    private void buildPanels() {
        if (panels.isEmpty()) {
            Panel search = new Panel(t("Search"), Icons.SEARCH, null);
            search.search = true;
            panels.add(search);
            for (Category cat : Category.values()) {
                panels.add(new Panel(cat.title(), cat.icon(), cat));
            }
        }
        float avail = Math.max(200f, screenW - 20f);
        float searchW = clamp(avail * 0.158f, 118f, 152f);
        float catW = (avail - searchW - COL_GAP * (panels.size() - 1)) / Math.max(1, panels.size() - 1);
        float top = panelTop();
        float x = 10f;
        for (int i = 0; i < panels.size(); i++) {
            Panel pn = panels.get(i);
            pn.w = pn.search ? searchW : catW;
            pn.list = listed(pn.cat);
            float depth = panels.size() <= 1 ? 0f : Math.abs((float) i / (panels.size() - 1f) - 0.5f) * 2f;
            float sway = 1f + depth * 0.8f;
            if (pn != dragPanel) {
                if (pn.custom) {
                    pn.x = clamp(pn.x, 4f, Math.max(4f, screenW - pn.w - 4f));
                    pn.y = clamp(pn.y, 8f, Math.max(8f, screenH - HEAD_H - 6f));
                } else {
                    pn.x = x + parallaxX * sway;
                    pn.y = top + parallaxY * sway * 0.7f;
                    if (i == 0) {
                        // the search column is anchored to the left edge x and ignores its own sway depth
                        pn.x = x + parallaxX;
                    }
                }
            }
            x += pn.w + COL_GAP;
        }
    }

    private void drawPanels(Canvas c, float mx, float my) {
        buildPanels();
        hoverModule = null;
        hoverSetting = null;
        hoverSettingLabel = "";
        Panel lifted = dragPanel;
        for (Panel pn : panels) {
            if (pn != lifted) {
                drawPanel(c, pn, mx, my);
            }
        }
        if (lifted != null) {
            drawPanel(c, lifted, mx, my);
        }
        // one cover sheet per column: on open it burns away to reveal the column, on close the
        // very same front sweeps back the other way and consumes the column
        for (int i = 0; i < panels.size(); i++) {
            Panel pn = panels.get(i);
            if (closingRequested) {
                float back = closeBurnOf(i);
                if (back > 0.001f && back < 0.999f) {
                    float heat = 0.45f + 0.5f * (float) Math.sin(back * Math.PI);
                    burnSheet(c, pn, burnSheetColor(), 1f - back, heat, reverseDir(sheetDir(i)));
                }
                continue;
            }
            float reveal = revealOf(pn, i);
            if (reveal > 0.001f && reveal < 0.999f) {
                burnSheet(c, pn, burnSheetColor(), reveal, 1f - reveal * 0.45f, sheetDir(i));
            }
        }
    }

    /** Closing burn of a column: 0 = nothing yet, 1 = the sheet has swallowed it whole. Edge columns lag. */
    private float closeBurnOf(int index) {
        float mid = (panels.size() - 1) * 0.5f;
        float delay = Math.abs(index - mid) * 0.045f;
        float local = clamp((closing - delay) / Math.max(0.05f, 1f - delay), 0f, 1f);
        return Easing.inOutCubic(local);
    }

    /** Direction of the burn: the left half sweeps right, the right half sweeps left, meeting in the middle. */
    private int sheetDir(int index) {
        return index <= (panels.size() - 1) / 2 ? 0 : 1;
    }

    /** The opposite sweep: 0 (left to right) <-> 1 (right to left), 2 <-> 3, radial stays radial. */
    private static int reverseDir(int dir) {
        return switch (dir) {
            case 0 -> 1;
            case 1 -> 0;
            case 2 -> 3;
            case 3 -> 2;
            default -> dir;
        };
    }

    /** Reveal progress of a column: 0 = covered by the sheet, 1 = fully shown. */
    private float revealOf(Panel pn, int index) {
        if (!pn.revealArmed) {
            pn.reveal = 0f;
            pn.revealArmed = true;
        }
        float delay = index * 0.055f;
        float local = clamp((uiTime - delay) / BURN_TIME, 0f, 1f);
        pn.reveal = Easing.outCubic(local);
        return pn.reveal;
    }

    /**
     * Covers a column with the theme sheet and burns it away, so the finished column is revealed
     * through the shader. {@code progress} 0 keeps the sheet whole, 1 has burnt it away.
     */
    private void burnSheet(Canvas c, Panel pn, int sheetColor, float progress, float heat, int dir) {
        if (progress < 0f || progress >= 1f || pn.h <= 0f) {
            return;
        }
        Shape sheet = Shape.rect(pn.x, pn.y, pn.w, pn.h, COL_RADIUS);
        c.burn(sheet, sheetColor, Theme.accent, clamp(progress, 0f, 1f), clamp(heat, 0f, 1f), dir);
    }

    /** The colour of the burning cover sheet: the panel colour leaned into the theme accent. */
    private static int burnSheetColor() {
        return Colors.withAlpha(Colors.lerp(opaquePanel(), Theme.accent, 0.16f), 0xFF);
    }

    private void drawPanel(Canvas c, Panel pn, float mx, float my) {
        if (pn.search) {
            drawSearchPanel(c, pn, mx, my);
        } else {
            drawCategoryPanel(c, pn, mx, my);
        }
    }

    /** Smooths the column scroll toward its target and clamps both to the range. */
    private void updateScroll(Panel pn) {
        float kk = 1f - (float) Math.exp(-16f * dt);
        pn.scroll += (pn.scrollTarget - pn.scroll) * kk;
        pn.scrollTarget = clamp(pn.scrollTarget, 0f, pn.scrollMax);
        pn.scroll = clamp(pn.scroll, 0f, pn.scrollMax);
    }

    private void drawSearchPanel(Canvas c, Panel pn, float mx, float my) {
        String q = query.toString().trim();
        boolean blank = q.isEmpty();
        float fieldY = pn.y + HEAD_H + 7f;
        float fieldH = 24f;
        float rowsY = fieldY + fieldH + 6f;
        float required = blank ? HEAD_H + 7f + fieldH + 8f
                : rowsY - pn.y + pn.list.size() * ROW_H + 8f;
        float maxH = panelMaxHeight(pn.y);
        pn.h = Math.min(Math.max(required, HEAD_H + 7f + fieldH + 8f), maxH);
        pn.scrollMax = Math.max(0f, required - pn.h);
        updateScroll(pn);

        Shape box = Shape.rect(pn.x, pn.y, pn.w, pn.h, COL_RADIUS);
        panelSurface(c, box, 20f);
        c.pushClip(pn.x, pn.y, pn.w, pn.h);
        drawPanelHead(c, pn, mx, my);

        float fx = pn.x + 7f;
        float fw = pn.w - 14f;
        Shape field = Shape.rect(fx, fieldY, fw, fieldH, 8f);
        c.fill(field, Colors.alpha(Theme.TEXT, 0.05f));
        c.stroke(field, 0.9f, searchFocused ? Colors.alpha(Theme.accent, 0.65f)
                : Colors.alpha(Theme.TEXT, 0.10f));
        float iconX = fx + 11f;
        c.icon(Icons.SEARCH, iconX, fieldY + fieldH * 0.5f, 8.5f,
                searchFocused ? Theme.accent : Theme.TEXT_FAINT);
        String text = query.toString();
        float tx = iconX + 9f;
        c.pushClip(iconX + 7f, fieldY, Math.max(4f, fw - 24f), fieldH);
        if (text.isEmpty()) {
            c.text(Fonts.MONT, t("Search..."), tx, fieldY + fieldH * 0.5f, SMALL_SIZE, Theme.TEXT_FAINT);
        }
        float adv = c.text(Fonts.MONT, text, tx, fieldY + fieldH * 0.5f, SMALL_SIZE, Theme.TEXT);
        if (searchFocused && (caretTime % 1f) < 0.55f) {
            c.rect(tx + adv + 1f, fieldY + fieldH * 0.5f - 5f, 1f, 10f, 0.5f, Theme.accent);
        }
        c.popClip();
        if (inside(mx, my, fx, fieldY, fw, fieldH) && modal == Modal.NONE && !menuOpen()) {
            cursor = StandardCursors.IBEAM;
        }
        hits.add(new Hit(fx, fieldY, fw, fieldH, () -> {
            searchFocused = true;
            caretTime = 0f;
        }));

        pn.bodyY = rowsY;
        pn.bodyH = Math.max(0f, pn.y + pn.h - rowsY - 4f);
        if (!blank) {
            c.pushClip(pn.x, rowsY, pn.w, Math.max(0f, pn.y + pn.h - rowsY));
            if (pn.list.isEmpty()) {
                c.textCentered(Fonts.MONT, t("Nothing found"), pn.x + pn.w * 0.5f, rowsY + 12f, SMALL_SIZE,
                        Theme.TEXT_FAINT);
            } else {
                drawPanelRows(c, pn, pn.x, rowsY - pn.scroll, mx, my, false);
            }
            drawScrollFades(c, pn);
            c.popClip();
            drawScrollbar(c, pn);
        }
        c.popClip();
    }

    /** Starts dragging a column by its title bar. */
    private void beginDrag(Panel pn, float mx, float my) {
        dragPanel = pn;
        dragGrabX = clamp(mx - pn.x, 0f, pn.w);
        dragGrabY = clamp(my - pn.y, 0f, HEAD_H);
        dragStartX = mx;
        dragStartY = my;
        panelMoved = false;
    }

    private void drawPanelHead(Canvas c, Panel pn, float mx, float my) {
        float tcy = pn.y + HEAD_H * 0.5f;
        // icon chip
        float chip = 19f;
        float chipX = pn.x + 8f;
        c.fill(Shape.rect(chipX, tcy - chip * 0.5f, chip, chip, 6f), Colors.alpha(Theme.TEXT, 0.06f));
        c.icon(pn.icon, chipX + chip * 0.5f, tcy, 10f, Theme.accent);
        // title, left-aligned after the chip (the search field below says what this column is for)
        float gearReserve = pn.cat == Category.CLIENT ? 30f : 0f;
        String title = Fonts.MONT_XB.trim(pn.title, HEAD_SIZE, Math.max(20f, pn.w - 44f - gearReserve));
        c.text(Fonts.MONT_XB, title, chipX + chip + 7f, tcy, HEAD_SIZE, Theme.TEXT);
        c.rect(pn.x + 10f, pn.y + HEAD_H - 0.75f, pn.w - 20f, 0.75f, 0f, Colors.alpha(Theme.TEXT, 0.07f));
        if (inside(mx, my, pn.x, pn.y, pn.w, pn.h) && modal == Modal.NONE && !menuOpen()
                && inside(mx, my, pn.x, pn.y, pn.w, HEAD_H)) {
            cursor = StandardCursors.POINTING_HAND;
        }
        final float hx = pn.x;
        final float hy0 = pn.y;
        hits.add(new Hit(hx, hy0, pn.w, HEAD_H, () -> beginDrag(pn, lastMx, lastMy)));
        if (pn.cat == Category.CLIENT) {
            // the settings-pages gear lives on the right of the Client header
            float gx = pn.x + pn.w - 15f;
            boolean overGear = inside(mx, my, gx - 10f, pn.y + 4f, 20f, HEAD_H - 8f)
                    && modal == Modal.NONE && !menuOpen();
            if (overGear) {
                c.fill(Shape.rect(gx - 9f, pn.y + 5f, 18f, HEAD_H - 10f, 6f), Colors.alpha(Theme.TEXT, 0.12f));
                cursor = StandardCursors.POINTING_HAND;
            }
            c.icon(Icons.SETTINGS, gx, tcy, 10f, overGear ? Theme.TEXT : Theme.TEXT_DIM);
            hits.add(new Hit(gx - 10f, pn.y + 4f, 20f, HEAD_H - 8f, () -> openPages(Page.IFACE)));
        }
    }

    private void drawCategoryPanel(Canvas c, Panel pn, float mx, float my) {
        // the open module of this category, with its settings
        Module open = null;
        List<Setting<?>> settings = null;
        if (openName != null) {
            Module m = openModule();
            if (m != null && m.category() == pn.cat) {
                open = m;
                settings = visibleSettings(m);
            }
        }
        boolean searching = !query.toString().trim().isEmpty();
        float required = categoryRequired(pn, open, settings);
        float maxH = panelMaxHeight(pn.y);
        float floor;
        if (pn.cat == Category.CLIENT && pn.list.isEmpty() && !searching) {
            // three shortcut rows under the header
            floor = HEAD_H + 5f + ROW_H * 3f + 8f;
        } else if (pn.list.isEmpty()) {
            floor = HEAD_H + (searching ? 10f : 38f);
        } else {
            floor = HEAD_H + 5f + ROW_H + 8f;
        }
        pn.h = Math.min(Math.max(required, floor), maxH);
        pn.scrollMax = Math.max(0f, required - pn.h);
        updateScroll(pn);

        Shape box = Shape.rect(pn.x, pn.y, pn.w, pn.h, COL_RADIUS);
        panelSurface(c, box, 20f);
        c.pushClip(pn.x, pn.y, pn.w, pn.h);
        drawPanelHead(c, pn, mx, my);

        float rowsY = pn.y + HEAD_H + 5f;
        pn.bodyY = rowsY;
        pn.bodyH = Math.max(0f, pn.y + pn.h - rowsY - 5f);
        c.pushClip(pn.x, rowsY - 1f, pn.w, Math.max(0f, pn.y + pn.h - rowsY + 1f));
        float cy = rowsY - pn.scroll;
        if (pn.cat == Category.CLIENT && pn.list.isEmpty() && !searching) {
            drawClientShortcuts(c, pn, cy, mx, my);
        } else if (pn.list.isEmpty()) {
            if (!searching) {
                c.textCentered(Fonts.MONT, t("No modules here yet"), pn.x + pn.w * 0.5f, cy + 15f, SMALL_SIZE,
                        Theme.TEXT_FAINT);
            }
        } else {
            drawPanelRows(c, pn, pn.x, cy, mx, my, true);
        }
        drawScrollFades(c, pn);
        c.popClip();
        drawScrollbar(c, pn);
        c.popClip();
    }

    /** The Client column holds the settings pages, not toggleable modules: three shortcut rows into them. */
    private void drawClientShortcuts(Canvas c, Panel pn, float y, float mx, float my) {
        record Shortcut(int icon, String label, Page page) {
        }
        List<Shortcut> rows = List.of(
                new Shortcut(Icons.LAYERS, t("Interface"), Page.IFACE),
                new Shortcut(Icons.CHAT, t("Commands"), Page.IFACE),
                new Shortcut(Icons.KEYBOARD, "ClickGUI", Page.IFACE));
        float cy = y;
        for (Shortcut row : rows) {
            boolean over = inside(mx, my, pn.x + 4f, cy + 1.5f, pn.w - 8f, ROW_H - 3f)
                    && modal == Modal.NONE && !menuOpen();
            if (over) {
                c.fill(Shape.rect(pn.x + 4f, cy + 1.5f, pn.w - 8f, ROW_H - 3f, 7f),
                        Colors.alpha(Theme.TEXT, 0.07f));
                cursor = StandardCursors.POINTING_HAND;
            }
            float mid = cy + ROW_H * 0.5f;
            c.icon(row.icon(), pn.x + 15f, mid, 9.5f, over ? Theme.accent : Theme.TEXT_DIM);
            c.text(Fonts.MONT, Fonts.MONT.trim(row.label(), NAME_SIZE, pn.w - 52f), pn.x + 25f, mid, NAME_SIZE,
                    over ? Theme.TEXT : Theme.TEXT_DIM);
            c.textRight(Fonts.MONT, "\u203a", pn.x + pn.w - 10f, mid, 11f, Theme.TEXT_FAINT);
            final Page target = row.page();
            hits.add(new Hit(pn.x + 4f, cy + 1f, pn.w - 8f, ROW_H - 2f, () -> openPages(target)));
            cy += ROW_H;
        }
    }

    /** Fades where a scrolled column dissolves into its edges instead of being cut by them. */
    private void drawScrollFades(Canvas c, Panel pn) {
        if (pn.scrollMax <= 0.5f) {
            return;
        }
        int solid = Colors.withAlpha(Theme.solidPanel(), 0xE6);
        float fade = 14f;
        if (pn.scroll > 0.5f) {
            c.gradientV(Shape.rect(pn.x + 1f, pn.bodyY, pn.w - 2f, fade, 0f),
                    Colors.alpha(solid, 0.85f), Colors.alpha(solid, 0f));
        }
        if (pn.scroll < pn.scrollMax - 0.5f) {
            c.gradientV(Shape.rect(pn.x + 1f, pn.bodyY + pn.bodyH - fade, pn.w - 2f, fade, 0f),
                    Colors.alpha(solid, 0f), Colors.alpha(solid, 0.85f));
        }
    }

    private void drawScrollbar(Canvas c, Panel pn) {
        if (pn.scrollMax <= 0.5f || pn.bodyH < 24f) {
            return;
        }
        float barH = Math.max(18f, pn.bodyH * (pn.bodyH / (pn.bodyH + pn.scrollMax)));
        float barY = pn.bodyY + (pn.bodyH - barH) * (pn.scroll / pn.scrollMax);
        boolean overPanel = inside(lastMx, lastMy, pn.x, pn.y, pn.w, pn.h);
        float alpha = overPanel ? 0.5f : 0.28f;
        c.rect(pn.x + pn.w - 5f, barY, 2.5f, barH, 1.25f, Colors.alpha(Theme.TEXT_FAINT, alpha));
    }


    /** Height a panel needs for every row and for the settings sheet that is open (or folding) in it. */
    private float categoryRequired(Panel pn, Module open, List<Setting<?>> settings) {
        float h = HEAD_H + 5f;
        for (Module m : pn.list) {
            h += ROW_H;
            if (open != null && m.name().equals(open.name()) && settings != null) {
                // a sheet that grows downward takes room in the column flow; one that grows upward
                // hangs over the rows above and takes none
                if (unfoldDown.getOrDefault(m.name(), Boolean.TRUE)) {
                    h += sheetHeight(settings, pn.w - 30f) * sheetK(m.name());
                }
            }
        }
        if (pn.list.isEmpty() && query.toString().trim().isEmpty()) {
            h += 34f;
        }
        // a sheet that is folding back keeps its room for as long as it is still on screen
        for (Module m : pn.list) {
            if (open != null && m.name().equals(open.name())) {
                continue;
            }
            if (!unfoldOut.contains(m.name())) {
                continue;
            }
            float k = sheetK(m.name());
            if (k <= 0.002f) {
                continue;
            }
            if (unfoldDown.getOrDefault(m.name(), Boolean.TRUE)) {
                h += sheetHeight(visibleSettings(m), pn.w - 30f) * k;
            }
        }
        return h;
    }

    /** Current unfold factor of a module's sheet (reads the spring without advancing it far). */
    private float sheetK(String name) {
        Spring s = unfold.get(name);
        if (s == null) {
            return name.equals(openName) ? 1f : 0f;
        }
        return clamp(s.get(), 0f, 1.08f);
    }

    /**
     * Rows of a panel. Click toggles the module (an enabled row carries the accent gradient, as in
     * ThunderHack); the chevron unfolds its settings sheet from the row, down or up by position.
     */
    private void drawPanelRows(Canvas c, Panel pn, float x, float y, float mx, float my, boolean settings) {
        String low = query.toString().trim().toLowerCase(Locale.ROOT);
        float cy = y;
        String open = openName;
        for (Module m : pn.list) {
            boolean onScreen = cy + ROW_H > pn.bodyY && cy < pn.bodyY + pn.bodyH;
            boolean overRow = onScreen && inside(mx, my, x + 4f, cy + 1.5f, pn.w - 8f, ROW_H - 3f)
                    && modal == Modal.NONE && !menuOpen();
            boolean on = m.isEnabled();
            boolean opened = open != null && open.equals(m.name());
            boolean hasSettings = settings && pn.cat != null && !visibleSettings(m).isEmpty();
            float rowMid = cy + ROW_H * 0.5f;

            if (on || overRow || opened) {
                Shape slab = Shape.rect(x + 4f, cy + 1.5f, pn.w - 8f, ROW_H - 3f, 7f);
                if (on) {
                    int a = Colors.alpha(Theme.accent, opened ? 0.36f : 0.27f);
                    int b = Colors.alpha(Theme.ACCENT_2, opened ? 0.20f : 0.12f);
                    c.gradientH(slab, a, b);
                } else {
                    c.fill(slab, Colors.alpha(Theme.TEXT, overRow ? 0.075f : 0.05f));
                }
                if (opened) {
                    c.stroke(slab, 0.9f, Colors.alpha(Theme.accent, 0.45f));
                }
                if (on) {
                    c.rect(x + 6f, cy + 5f, 2f, ROW_H - 10f, 1f, Theme.accent);
                }
            }

            String bind = bindLabel(m);
            float bindW = bind.isEmpty() ? 0f : Fonts.MONO.width(bind, META_SIZE) + 9f;
            boolean settingMatch = !settingHit(m, low).isEmpty();
            float reserve = 10f + bindW + (hasSettings ? 17f : 3f) + (settingMatch ? 12f : 0f);
            zombie.client.render.font.SdfFont font = on ? Fonts.MONT_XB : Fonts.MONT;
            String name = font.trim(m.name(), NAME_SIZE, Math.max(24f, pn.w - reserve));
            c.text(font, name, x + 11f, rowMid, NAME_SIZE,
                    on || overRow || opened ? Theme.TEXT : Theme.TEXT_DIM);
            if (settingMatch) {
                c.textRight(Fonts.MONT, "\u2713", x + pn.w - 10f - bindW - (hasSettings ? 16f : 0f),
                        rowMid, 9f, Theme.accent);
            }
            if (!bind.isEmpty()) {
                c.textRight(Fonts.MONO, bind, x + pn.w - 10f - (hasSettings ? 16f : 0f), rowMid + 0.5f,
                        META_SIZE, Colors.alpha(Theme.TEXT_FAINT, on ? 0.95f : 0.8f));
            }
            if (onScreen) {
                hits.add(new Hit(x + 4f, cy + 1.5f, pn.w - 8f, ROW_H - 3f, new RowHit(m)));
            }
            if (hasSettings) {
                boolean overArrow = overRow && mx >= x + pn.w - 24f;
                if (overArrow) {
                    c.fill(Shape.rect(x + pn.w - 23f, cy + 2.5f, 17f, ROW_H - 5f, 6f),
                            Colors.alpha(Theme.TEXT, 0.08f));
                }
                c.icon(Icons.CHEVRON_DOWN, x + pn.w - 14.5f, rowMid, 7.5f, opened ? 3.1415927f : 0f,
                        opened ? Theme.accent : Colors.alpha(Theme.TEXT, overArrow ? 0.6f : 0.32f));
                if (onScreen) {
                    hits.add(new Hit(x + pn.w - 24f, cy, 20f, ROW_H, () -> toggleOpen(m)));
                }
            }
            if (overRow) {
                cursor = StandardCursors.POINTING_HAND;
                hoverModule = m;
            }
            cy += ROW_H;
            if (settings && pn.cat != null && (opened || unfoldingOut(m))) {
                float after = drawOpenSettings(c, pn, m, x, cy, mx, my);
                if (opened || unfoldDown.getOrDefault(m.name(), Boolean.TRUE)) {
                    cy = after;
                }
            }
        }
    }

    /** True while the sheet of a module is still folding back after it was closed. */
    private boolean unfoldingOut(Module m) {
        return unfoldOut.contains(m.name());
    }

    /**
     * The settings sheet of the open module. It unfolds like a sheet of paper pulled from the
     * row: the height grows on a spring (a whisper of overshoot, like macOS), the content rides
     * a few units from the row edge and fades in as it spreads. Downward for a row near the top
     * of the column, upward (hanging over the rows above with its own opaque paper) near the bottom.
     */
    private float drawOpenSettings(Canvas c, Panel pn, Module m, float x, float y, float mx, float my) {
        List<Setting<?>> list = visibleSettings(m);
        boolean open = m.name().equals(openName);
        Spring spring = unfold.computeIfAbsent(m.name(), k -> new Spring(0f, 165f, 21f));
        spring.target(open ? 1f : 0f);
        float raw = spring.update(dt);
        float k = clamp(raw, 0f, 1.08f);
        if (!open && Math.abs(raw) < 0.01f && Math.abs(spring.velocity()) < 0.05f) {
            unfoldOut.remove(m.name());
            spring.snap(0f);
            unfold.remove(m.name());
            return y;
        }
        if (k <= 0.002f) {
            return y;
        }
        boolean down = unfoldDown.getOrDefault(m.name(), Boolean.TRUE);

        float innerW = pn.w - 20f;
        float blockH = sheetBlockHeight(list, innerW - 10f);
        float full = blockH + 12f;
        float shown = Math.max(0f, full * k);
        float top;
        float bottom;
        if (down) {
            top = y + 2f;
            bottom = top + shown;
        } else {
            bottom = y + 2f;
            top = bottom - shown;
        }

        float sx = x + 5f;
        float sw = pn.w - 10f;
        Shape paper = Shape.rect(sx, top, sw, Math.max(0f, bottom - top), 9f);
        c.shadow(paper, 10f, Colors.alpha(Theme.SHADOW, 0.6f), true);
        c.fill(paper, sheetSurface());
        c.stroke(paper, 0.8f, Colors.alpha(Theme.accent, down ? 0.22f : 0.32f));

        c.pushClip(sx, top, sw, Math.max(0f, bottom - top));
        float slide = (1f - clamp(k, 0f, 1f)) * (down ? -3f : 3f);
        c.pushAlpha(clamp(k * 1.7f - 0.25f, 0f, 1f));
        c.pushTranslate(0f, slide);
        float sy = down ? top + 6f : bottom - blockH - 6f;
        if (list.isEmpty()) {
            c.text(Fonts.MONT, t("This module has no settings."), sx + 8f, sy + 8f, SMALL_SIZE, Theme.TEXT_FAINT);
        } else {
            List<Hit> sink = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                Setting<?> s = list.get(i);
                float sh = settingHeight(s, innerW - 10f);
                List<Hit> out = (open && k > 0.55f && sy + sh > pn.bodyY && sy < pn.bodyY + pn.bodyH) ? hits : sink;
                drawSetting(c, s, sx + 5f, sy, innerW - 10f, mx, my, out);
                sy += sh + 3f;
                if (i < list.size() - 1) {
                    c.rect(sx + 10f, sy - 1.5f, sw - 20f, 0.75f, 0f, Colors.alpha(Theme.TEXT, 0.06f));
                }
            }
        }
        c.popTransform();
        c.popAlpha();
        c.popClip();
        return down ? bottom + 3f : y;
    }

    /** Full height the settings sheet of a module needs, including its padding. */
    private float sheetHeight(List<Setting<?>> list, float w) {
        return sheetBlockHeight(list, w) + 12f;
    }

    private float sheetBlockHeight(List<Setting<?>> list, float w) {
        if (list.isEmpty()) {
            return 16f;
        }
        float h = 0f;
        for (int i = 0; i < list.size(); i++) {
            h += settingHeight(list.get(i), w) + (i < list.size() - 1 ? 3f : 0f);
        }
        return h;
    }

    private float settingHeight(Setting<?> s, float w) {
        if (s instanceof MultiSetting multi) {
            int rows = chipRows(multi, w - 20f);
            return 20f + rows * CHIP_H + (rows - 1) * 4f + 7f;
        }
        if (s instanceof StringSetting str && str.isEditable()) {
            return 52f;
        }
        if (s instanceof ActionSetting) {
            return ACTION_H;
        }
        if (s instanceof NumberSetting) {
            return NUMBER_H;
        }
        return METER_H;
    }

    private static List<String> wrapText(String text, float size, float maxW, int maxLines) {
        List<String> out = new ArrayList<>(2);
        if (text == null || text.isEmpty()) {
            return out;
        }
        String rest = text;
        for (int line = 0; line < maxLines; line++) {
            if (rest.isEmpty()) {
                break;
            }
            if (Fonts.MONT.width(rest, size) <= maxW) {
                out.add(rest);
                break;
            }
            int cut = rest.length();
            while (cut > 1 && Fonts.MONT.width(rest.substring(0, cut), size) > maxW) {
                cut = rest.offsetByCodePoints(cut, -1);
            }
            int space = rest.lastIndexOf(' ', cut);
            if (space > cut / 2) {
                cut = space;
            }
            String piece = rest.substring(0, cut).stripTrailing();
            rest = rest.substring(cut).stripLeading();
            if (line == maxLines - 1 && !rest.isEmpty()) {
                piece = Fonts.MONT.trim(piece + "\u2026", size, maxW);
            }
            out.add(piece);
        }
        return out;
    }

    private int chipRows(MultiSetting multi, float usable) {
        float x = 0f;
        int rows = 1;
        for (String opt : multi.options()) {
            float cw = Fonts.MONT.width(ModeSetting.label(opt), SMALL_SIZE) + 18f;
            if (x > 0f && x + cw > usable) {
                rows++;
                x = 0f;
            }
            x += cw + 5f;
        }
        return rows;
    }

    /** A list of meters (settings page or insertion into another list): rows, hairlines between them. */
    private float drawSettingsList(Canvas c, List<Setting<?>> list, float x, float y, float w,
                                   float mx, float my, List<Hit> out, boolean separators) {
        if (list.isEmpty()) {
            c.icon(Icons.SETTINGS, x + w * 0.5f, y + 16f, 14f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.MONT, t("This module has no settings."), x + w * 0.5f, y + 36f, SMALL_SIZE,
                    Theme.TEXT_FAINT);
            return 56f;
        }
        float cy = y;
        for (int i = 0; i < list.size(); i++) {
            Setting<?> s = list.get(i);
            drawSetting(c, s, x, cy, w, mx, my, out);
            cy += settingHeight(s, w);
            if (i < list.size() - 1) {
                if (separators) {
                    c.rect(x + 12f, cy + 1.5f, w - 24f, 0.75f, 0f, Colors.alpha(Theme.TEXT, 0.06f));
                }
                cy += 3f;
            }
        }
        return cy - y;
    }

    private void drawSetting(Canvas c, Setting<?> s, float x, float y, float w, float mx, float my, List<Hit> out) {
        // a setting under the pointer explains itself in the line at the top of the screen
        String described = s.getDescription();
        if (described != null && !described.isEmpty() && inside(mx, my, x, y, w, settingHeight(s, w))) {
            hoverSetting = described;
            hoverSettingLabel = s.label();
        }
        if (s instanceof NumberSetting num) {
            drawNumber(c, num, x, y, w, mx, my, out);
        } else if (s instanceof BoolSetting bool) {
            drawBool(c, bool, x, y, w, mx, my, out);
        } else if (s instanceof ModeSetting mode) {
            drawMode(c, mode, x, y, w, mx, my, out);
        } else if (s instanceof MultiSetting multi) {
            drawMulti(c, multi, x, y, w, mx, my, out);
        } else if (s instanceof ColorSetting color) {
            drawColor(c, color, x, y, w, mx, my, out);
        } else if (s instanceof BindSetting bind) {
            drawBindRow(c, bind, x, y, w, mx, my, out);
        } else if (s instanceof StringSetting str) {
            drawString(c, str, x, y, w, mx, my, out);
        } else if (s instanceof ActionSetting action) {
            drawAction(c, action, x, y, w, mx, my, out);
        }
    }

    /** A hover wash under a meter row: no card, no border — the row just lights up a touch. */
    private void meterWash(Canvas c, float x, float y, float w, float h, boolean over) {
        if (over) {
            c.fill(Shape.rect(x, y + 1f, w, h - 2f, 8f), Colors.alpha(Theme.TEXT, 0.055f));
        }
    }

    private void drawNumber(Canvas c, NumberSetting num, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, NUMBER_H);
        meterWash(c, x, y, w, NUMBER_H, over);
        float cy = y + 11f;
        String value = num.format() + num.suffix();
        float valW = Fonts.MONO.width(value, LABEL_SIZE);
        c.text(Fonts.MONT, Fonts.MONT.trim(num.label(), LABEL_SIZE, Math.max(20f, w - 24f - valW)),
                x + 10f, cy, LABEL_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        c.textRight(Fonts.MONO, value, x + w - 10f, cy, LABEL_SIZE,
                over ? Theme.TEXT : Colors.alpha(Theme.TEXT, 0.85f));
        double lo = Math.min(num.min(), num.max());
        double hi = Math.max(num.min(), num.max());
        float k = hi <= lo ? 0f : (float) ((num.get() - lo) / (hi - lo));
        float tx = x + 10f;
        float tw = w - 20f;
        float by = y + NUMBER_H - 10f;
        c.fill(Shape.rect(tx, by, tw, 3f, 1.5f), Colors.alpha(Theme.TEXT, 0.10f));
        if (k > 0.001f) {
            c.fill(Shape.rect(tx, by, Math.max(3f, tw * clamp(k, 0f, 1f)), 3f, 1.5f),
                    over ? Theme.accent : Colors.alpha(Theme.accent, 0.75f));
        }
        float kx = tx + tw * clamp(k, 0f, 1f);
        c.circle(kx, by + 1.5f, 4.5f, Theme.KNOB);
        c.circle(kx, by + 1.5f, 2f, Theme.accent);
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        final float sx = tx;
        final float sw = tw;
        out.add(new Hit(x, y, w, NUMBER_H, () -> {
            dragSlider = num;
            dragX = sx;
            dragW = sw;
            applySlider(num, lastMx);
        }));
    }

    private void applySlider(NumberSetting num, float mx) {
        float k = clamp((mx - dragX) / Math.max(1f, dragW), 0f, 1f);
        double lo = Math.min(num.min(), num.max());
        double hi = Math.max(num.min(), num.max());
        num.set(lo + k * (hi - lo));
    }

    private void drawBool(Canvas c, BoolSetting bool, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean on = bool.enabled();
        boolean over = inside(mx, my, x, y, w, METER_H);
        float cy = y + METER_H * 0.5f;
        meterWash(c, x, y, w, METER_H, over);
        float swW = 30f;
        float swH = 16f;
        Switch.draw(c, x + w - 10f - swW, cy - swH * 0.5f, swW, swH, switchT(bool, on), over ? 1f : 0f);
        c.text(Fonts.MONT, Fonts.MONT.trim(bool.label(), LABEL_SIZE, Math.max(20f, w - 24f - swW)),
                x + 10f, cy, LABEL_SIZE, on || over ? Theme.TEXT : Theme.TEXT_DIM);
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, METER_H, bool::toggle));
    }

    private void drawMode(Canvas c, ModeSetting mode, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, METER_H);
        float cy = y + METER_H * 0.5f;
        meterWash(c, x, y, w, METER_H, over);
        int count = mode.modes().size();
        String value = ModeSetting.label(mode.get());
        float valW = Fonts.MONT_XB.width(value, LABEL_SIZE);
        c.text(Fonts.MONT, Fonts.MONT.trim(mode.label(), LABEL_SIZE, Math.max(20f, w - 34f - valW)),
                x + 10f, cy, LABEL_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        c.textRight(Fonts.MONT_XB, value, x + w - 24f, cy, LABEL_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        c.icon(Icons.CHEVRON_DOWN, x + w - 13f, cy, 7f, over ? Theme.accent : Colors.alpha(Theme.TEXT, 0.4f));
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        boolean many = count > 4;
        out.add(new Hit(x, y, w, METER_H, () -> {
            if (!many) {
                mode.cycle(1);
                return;
            }
            List<MenuItem> items = new ArrayList<>();
            for (String option : mode.modes()) {
                items.add(MenuItem.of(ModeSetting.label(option), option.equals(mode.get()) ? "\u2713" : "",
                        () -> mode.set(option)));
            }
            openMenu(x, y + METER_H + 2f, items);
        }));
    }

    private void drawMulti(Canvas c, MultiSetting multi, float x, float y, float w, float mx, float my, List<Hit> out) {
        c.text(Fonts.MONT, Fonts.MONT.trim(multi.label(), LABEL_SIZE, w - 20f), x + 10f, y + 10f,
                LABEL_SIZE, Theme.TEXT_DIM);
        float cx = x + 10f;
        float cy = y + 20f + CHIP_H * 0.5f;
        float limit = x + w - 10f;
        for (String opt : multi.options()) {
            String label = ModeSetting.label(opt);
            float cw = Fonts.MONT.width(label, SMALL_SIZE) + 18f;
            if (cx > x + 10f && cx + cw > limit) {
                cx = x + 10f;
                cy += CHIP_H + 4f;
            }
            boolean on = multi.has(opt);
            boolean over = inside(mx, my, cx, cy - CHIP_H * 0.5f, cw, CHIP_H);
            Shape chip = Shape.rect(cx, cy - CHIP_H * 0.5f, cw, CHIP_H, CHIP_H * 0.5f);
            if (on) {
                c.fill(chip, Colors.alpha(Theme.accent, 0.16f));
                c.stroke(chip, 0.8f, Colors.alpha(Theme.accent, 0.4f));
            } else {
                if (over) {
                    c.fill(chip, Colors.alpha(Theme.TEXT, 0.05f));
                }
                c.stroke(chip, 0.9f, over ? Colors.alpha(Theme.TEXT, 0.28f) : Theme.HAIRLINE);
            }
            c.textCentered(Fonts.MONT, label, cx + cw * 0.5f, cy, SMALL_SIZE,
                    on || over ? Theme.TEXT : Theme.TEXT_DIM);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            out.add(new Hit(cx, cy - CHIP_H * 0.5f, cw, CHIP_H, () -> multi.toggle(opt)));
            cx += cw + 5f;
        }
    }

    private void drawColor(Canvas c, ColorSetting color, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, METER_H);
        float cy = y + METER_H * 0.5f;
        meterWash(c, x, y, w, METER_H, over);
        int argb = color.argb();
        float swW = 20f;
        float swH = 12f;
        Shape swatch = Shape.rect(x + w - 10f - swW, cy - swH * 0.5f, swW, swH, 4f);
        c.fill(swatch, argb);
        c.stroke(swatch, 0.8f, Colors.alpha(Theme.TEXT, 0.28f));
        String hex = String.format(Locale.ROOT, "#%06X", argb & 0xFFFFFF);
        float hexW = Fonts.MONO.width(hex, META_SIZE);
        c.textRight(Fonts.MONO, hex, x + w - 18f - swW, cy, META_SIZE, Theme.TEXT_FAINT);
        c.text(Fonts.MONT, Fonts.MONT.trim(color.label(), LABEL_SIZE,
                        Math.max(20f, w - 24f - swW - hexW - 18f)),
                x + 10f, cy, LABEL_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, METER_H, () -> openPicker(color)));
    }

    private void drawBindRow(Canvas c, BindSetting bind, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, METER_H);
        float cy = y + METER_H * 0.5f;
        meterWash(c, x, y, w, METER_H, over);
        c.text(Fonts.MONT, Fonts.MONT.trim(bind.label(), LABEL_SIZE, Math.max(20f, w - 80f)),
                x + 10f, cy, LABEL_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        String value = bind.isBound() ? KeyNames.name(bind.key()) : "\u2014";
        float kw = Fonts.MONO.width(value, META_SIZE) + 12f;
        float kx = x + w - 10f - kw;
        Shape key = Shape.rect(kx, cy - KEYCAP_H * 0.5f, kw, KEYCAP_H, 5f);
        if (bind.isBound()) {
            c.fill(key, Colors.alpha(Theme.TEXT, 0.10f));
            c.textCentered(Fonts.MONO, value, kx + kw * 0.5f, cy, META_SIZE, Theme.TEXT);
        } else {
            c.stroke(key, 0.9f, Theme.HAIRLINE);
            c.textCentered(Fonts.MONO, value, kx + kw * 0.5f, cy, META_SIZE, Theme.TEXT_FAINT);
        }
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, METER_H, () -> {
            bindSetting = bind;
            bindModule = null;
            setModal(Modal.BIND);
            promptError = "";
            closeMenu();
        }));
    }

    private void drawString(Canvas c, StringSetting str, float x, float y, float w, float mx, float my, List<Hit> out) {
        if (!str.isEditable()) {
            c.text(Fonts.MONT, Fonts.MONT.trim(str.label(), LABEL_SIZE, w - 20f), x + 10f, y + METER_H * 0.5f,
                    LABEL_SIZE, Theme.TEXT_DIM);
            return;
        }
        c.text(Fonts.MONT, Fonts.MONT.trim(str.label(), LABEL_SIZE, w - 20f), x + 10f, y + 10f,
                LABEL_SIZE, Theme.TEXT_DIM);
        float fy = y + 20f;
        boolean over = inside(mx, my, x + 10f, fy, w - 20f, 26f);
        Shape field = Shape.rect(x + 10f, fy, w - 20f, 26f, 7f);
        c.fill(field, Theme.WELL);
        c.stroke(field, over ? 1f : 0.75f, over ? Colors.alpha(Theme.TEXT, 0.30f) : Theme.HAIRLINE);
        String value = str.get() == null ? "" : str.get();
        c.pushClip(x + 18f, fy, w - 36f, 26f);
        if (value.isEmpty()) {
            c.text(Fonts.MONO, "\u2014", x + 18f, fy + 13f, BODY_SIZE, Theme.TEXT_FAINT);
        } else {
            c.text(Fonts.MONO, value, x + 18f, fy + 13f, BODY_SIZE, Theme.TEXT);
        }
        c.popClip();
        if (over) {
            cursor = StandardCursors.IBEAM;
        }
        out.add(new Hit(x + 10f, fy, w - 20f, 26f, () -> openStringPrompt(str)));
    }

    private void drawAction(Canvas c, ActionSetting action, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean busy = action.isBusy();
        boolean over = inside(mx, my, x, y, w, ACTION_H);
        Shape row = Shape.rect(x + 4f, y + 1f, w - 8f, ACTION_H - 2f, 9f);
        c.fill(row, busy ? Colors.alpha(Theme.accent, 0.14f)
                : Colors.alpha(Theme.TEXT, over ? 0.08f : 0.04f));
        c.stroke(row, 0.9f, busy ? Colors.alpha(Theme.accent, 0.45f)
                : (over ? Colors.alpha(Theme.TEXT, 0.20f) : Colors.alpha(Theme.HAIRLINE, 0.85f)));
        float cy = y + ACTION_H * 0.5f;
        String label = busy ? t(action.busyText()) : action.label();
        float tw = Fonts.MONT_XB.width(label, LABEL_SIZE);
        float tx = x + (w - (tw + 17f)) * 0.5f;
        c.icon(action.icon(), tx + 5f, cy, 11f, busy ? Theme.accent : Theme.TEXT_DIM);
        c.text(Fonts.MONT_XB, label, tx + 16f, cy, LABEL_SIZE, busy ? Theme.accent : Theme.TEXT);
        double progress = action.progress();
        if (busy && progress >= 0.0) {
            float p = clamp((float) progress, 0f, 1f);
            c.rect(x + 12f, y + ACTION_H - 4.5f, (w - 24f) * p, 2f, 1f, Theme.accent);
        }
        if (over && !busy) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, ACTION_H, action::run));
    }

    // ---------------------------------------------------------------- toast, menu

    private void drawToast(Canvas c) {
        if (toastAge >= TOAST_TIME || toast.isEmpty()) {
            return;
        }
        float a = Easing.clamp01((TOAST_TIME - toastAge) * 3f) * Easing.clamp01(toastAge * 8f);
        float w = Fonts.MONT_XB.width(toast, SMALL_SIZE) + 26f;
        float x = (screenW - w) * 0.5f;
        float y = screenH - 32f + (1f - Easing.outCubic(Easing.clamp01(toastAge * 6f))) * 5f;
        c.pushAlpha(a * (1f - closing));
        Shape pill = Shape.rect(x, y, w, 23f, 11.5f);
        c.shadow(pill, 12f, Colors.alpha(Theme.SHADOW, 0.5f), true);
        c.fill(pill, opaquePanel());
        c.stroke(pill, 0.8f, Colors.alpha(Theme.TEXT, 0.12f));
        c.textCentered(Fonts.MONT_XB, toast, screenW * 0.5f, y + 11.5f, SMALL_SIZE,
                toastBright ? Theme.TEXT : toastColor);
        c.popAlpha();
    }

    private void drawMenu(Canvas c, float mx, float my) {
        if (!menuOpen()) {
            return;
        }
        float k = Easing.outCubic(menuIn.update(dt, 1f));
        c.pushAlpha(k);
        c.pushTranslate(0f, (1f - k) * 3f);
        Shape box = Shape.rect(menuX, menuY, menuW, menuH, 12f);
        c.shadow(box, 20f, Theme.SHADOW, true);
        c.fill(box, opaquePanel());
        c.stroke(box, 0.85f, Colors.alpha(Theme.TEXT, 0.12f));
        float y = menuY + 5f;
        for (int i = 0; i < menuItems.size(); i++) {
            MenuItem item = menuItems.get(i);
            if (item.separator) {
                c.rect(menuX + 10f, y + 5f, menuW - 20f, 0.75f, 0f, Colors.alpha(Theme.TEXT, 0.08f));
                y += 11f;
                continue;
            }
            boolean over = inside(mx, my, menuX + 5f, y, menuW - 10f, MENU_ITEM_H - 2f) && !item.disabled;
            if (over) {
                c.fill(Shape.rect(menuX + 5f, y, menuW - 10f, MENU_ITEM_H - 2f, 7f), Colors.alpha(Theme.TEXT, 0.07f));
                cursor = StandardCursors.POINTING_HAND;
            }
            int color = item.disabled ? Theme.TEXT_FAINT : (item.danger ? Theme.WARN : Theme.TEXT);
            c.text(Fonts.MONT, item.label, menuX + 14f, y + (MENU_ITEM_H - 2f) * 0.5f, LABEL_SIZE, color);
            if (!item.right.isEmpty()) {
                c.textRight(Fonts.MONO, item.right, menuX + menuW - 14f, y + (MENU_ITEM_H - 2f) * 0.5f, META_SIZE,
                        Theme.TEXT_FAINT);
            }
            if (!item.disabled) {
                final int idx = i;
                menuHits.add(new Hit(menuX + 5f, y, menuW - 10f, MENU_ITEM_H - 2f, () -> {
                    if (idx >= menuItems.size()) {
                        return;
                    }
                    Runnable action = menuItems.get(idx).action;
                    closeMenu();
                    if (action != null) {
                        action.run();
                    }
                }));
            }
            y += MENU_ITEM_H;
        }
        c.popTransform();
        c.popAlpha();
    }

    private void moduleMenu(Module m, float mx, float my) {
        List<MenuItem> items = new ArrayList<>();
        String bind = bindLabel(m);
        items.add(MenuItem.of(t("Bind key"), bind, () -> startBind(m)));
        items.add(MenuItem.of(t("Reset"), () -> resetModule(m)));
        items.add(MenuItem.sep());
        if (m.isEnabled()) {
            items.add(MenuItem.of(t("Turn off"), () -> toggleModule(m, false)));
        } else {
            items.add(MenuItem.of(t("Turn on"), () -> toggleModule(m, true)));
        }
        if (Memory.hidden(m.name())) {
            items.add(MenuItem.of(t("Show in folder"), () -> {
                Memory.setHidden(m.name(), false);
                say(m.name() + " — " + t("Show in folder"));
            }));
        } else {
            items.add(MenuItem.of(t("Hide from folder"), () -> {
                Memory.setHidden(m.name(), true);
                if (m.name().equals(openName)) {
                    foldSheet();
                }
                say(m.name() + " — " + t("Hide from folder"));
            }));
        }
        openMenu(mx, my, items);
    }

    private void folderMenu(Category cat, float mx, float my) {
        // the column menu only holds the hidden modules of the column
        List<Module> hiddenHere = hiddenModules(cat);
        if (hiddenHere.isEmpty()) {
            return;
        }
        List<MenuItem> items = new ArrayList<>();
        items.add(MenuItem.of(String.format(t("Show hidden (%d)"), hiddenHere.size()), () -> {
            for (Module m : hiddenHere) {
                Memory.setHidden(m.name(), false);
            }
            say(String.format(t("Back in the folder: %d"), hiddenHere.size()));
        }));
        openMenu(mx, my, items);
    }

    // ---------------------------------------------------------------- modal dispatch

    private void openPages(Page p) {
        closeMenu();
        setModal(Modal.PAGES);
        page = p;
        modalScroll = 0f;
        promptError = "";
        pageIn.snap(0f);
        accounts.hidden();
    }

    private void drawModal(Canvas c, float mx, float my) {
        c.fill(Shape.rect(0f, 0f, screenW, screenH), Colors.alpha(scrimColor(), 0.45f));
        float k = Easing.outCubic(modalIn.update(dt, 1f));
        c.pushAlpha(k);
        c.pushTranslate(0f, (1f - k) * 6f);
        switch (modal) {
            case BIND -> drawBindModal(c, mx, my);
            case PICKER -> drawPickerModal(c, mx, my);
            case PROMPT -> drawPromptModal(c, mx, my);
            case STRING -> drawStringModal(c, mx, my);
            default -> drawPagesModal(c, mx, my);
        }
        c.popTransform();
        c.popAlpha();
    }

    private void drawPagesModal(Canvas c, float mx, float my) {
        modalW = Math.min(MODAL_W, screenW - 24f);
        modalH = Math.min(MODAL_H, screenH - 24f);
        modalX = (screenW - modalW) * 0.5f;
        modalY = (screenH - modalH) * 0.5f;

        pageIn.update(dt, 1f);

        Shape box = Shape.rect(modalX, modalY, modalW, modalH, 16f);
        Glass.pane(c, box, 30f);
        c.pushClip(modalX, modalY, modalW, modalH);

        // header: gear chip, title, close chip
        float chip = 26f;
        c.fill(Shape.rect(modalX + 16f, modalY + 14f, chip, chip, 8f), Colors.alpha(Theme.accent, 0.14f));
        c.icon(Icons.SETTINGS, modalX + 16f + chip * 0.5f, modalY + 14f + chip * 0.5f, 12f, Theme.accent);
        c.text(Fonts.MONT_XB, t("Settings"), modalX + 16f + chip + 10f, modalY + 27f, TITLE_SIZE, Theme.TEXT);
        float clX = modalX + modalW - 14f - ICON_BTN;
        float clY = modalY + 14f;
        boolean overClose = inside(mx, my, clX, clY, ICON_BTN, ICON_BTN);
        if (overClose) {
            c.fill(Shape.rect(clX, clY, ICON_BTN, ICON_BTN, 8f), Colors.alpha(Theme.TEXT, 0.09f));
            cursor = StandardCursors.POINTING_HAND;
        }
        c.icon(Icons.CLOSE, clX + ICON_BTN * 0.5f, clY + ICON_BTN * 0.5f, 11f,
                overClose ? Theme.TEXT : Theme.TEXT_FAINT);
        modalHits.add(new Hit(clX, clY, ICON_BTN, ICON_BTN, this::closeModal));

        // page tabs: quiet text pills, the current one filled with the accent wash
        float chipX = modalX + 16f;
        float chipY = modalY + 52f;
        float chipH = 24f;
        for (Page p : Page.values()) {
            String label = pageLabel(p);
            float cw = Fonts.MONT_XB.width(label, SMALL_SIZE) + 26f;
            boolean on = p == page;
            boolean over = inside(mx, my, chipX, chipY, cw, chipH);
            if (on) {
                c.fill(Shape.rect(chipX, chipY, cw, chipH, chipH * 0.5f), Colors.alpha(Theme.accent, 0.18f));
            } else if (over) {
                c.fill(Shape.rect(chipX, chipY, cw, chipH, chipH * 0.5f), Colors.alpha(Theme.TEXT, 0.06f));
                cursor = StandardCursors.POINTING_HAND;
            }
            c.textCentered(Fonts.MONT_XB, label, chipX + cw * 0.5f, chipY + chipH * 0.5f, SMALL_SIZE,
                    on ? Theme.accent : (over ? Theme.TEXT : Theme.TEXT_DIM));
            final Page target = p;
            modalHits.add(new Hit(chipX, chipY, cw, chipH, () -> {
                if (page == target) {
                    return;
                }
                page = target;
                modalScroll = 0f;
                promptError = "";
                pageIn.snap(0f);
                if (target != Page.ACCOUNTS) {
                    accounts.hidden();
                }
            }));
            chipX += cw + 4f;
        }
        c.rect(modalX + 16f, chipY + chipH + 9f, modalW - 32f, 0.75f, 0f, Colors.alpha(Theme.TEXT, 0.07f));

        bodyX = modalX + 18f;
        bodyW = modalW - 36f;
        bodyY = chipY + chipH + 18f;
        bodyH = Math.max(60f, modalY + modalH - 16f - bodyY);
        c.pushClip(bodyX - 2f, bodyY, bodyW + 4f, bodyH);
        float pa = Easing.outCubic(pageIn.get());
        c.pushAlpha(pa);
        c.pushTranslate(0f, (1f - pa) * 7f);
        switch (page) {
            case IFACE -> drawIfacePage(c, mx, my);
            case THEMES -> drawThemesPage(c, mx, my);
            case AMBIENCE -> drawAmbiencePage(c, mx, my);
            case CONFIGS -> drawConfigsPage(c, mx, my);
            case ACCOUNTS -> drawAccountsPage(c, mx, my);
            case KEYS -> drawKeysPage(c, mx, my);
        }
        c.popTransform();
        c.popAlpha();
        if (modalScrollMax > 0.5f) {
            float fade = 24f;
            c.gradientV(Shape.rect(bodyX - 2f, bodyY + bodyH - fade, bodyW + 4f, fade, 0f),
                    Colors.alpha(opaquePanel(), 0f), Colors.alpha(opaquePanel(), 1f));
        }
        c.popClip();
        c.popClip();
    }

    /** Rail label of a settings page. */
    private static String pageLabel(Page p) {
        return switch (p) {
            case IFACE -> t("Interface");
            case THEMES -> t("Themes");
            case AMBIENCE -> t("Ambience");
            case CONFIGS -> t("Configs");
            case ACCOUNTS -> t("Accounts");
            case KEYS -> t("Keys");
        };
    }

    private void drawPageScrollbar(Canvas c) {
        if (modalScrollMax <= 0.5f) {
            return;
        }
        float barH = Math.max(24f, bodyH * (bodyH / (bodyH + modalScrollMax)));
        float barY = bodyY + (bodyH - barH) * (modalScroll / modalScrollMax);
        c.rect(modalX + modalW - 7f, bodyY, 2.5f, bodyH, 1.25f, Colors.alpha(Theme.HAIRLINE, 0.4f));
        c.rect(modalX + modalW - 7f, barY, 2.5f, barH, 1.25f, Colors.alpha(Theme.TEXT_FAINT, 0.6f));
    }

    private float hint(Canvas c, float x, float y, float w, String text) {
        List<String> lines = wrapText(text, SMALL_SIZE, w, 3);
        float cy = y + 7f;
        for (String line : lines) {
            c.text(Fonts.MONT, line, x, cy, SMALL_SIZE, Theme.TEXT_FAINT);
            cy += 15f;
        }
        return cy - y + 4f;
    }

    // ---- Interface page

    private void drawIfacePage(Canvas c, float mx, float my) {
        float x = bodyX;
        float w = bodyW;
        float cy = bodyY + 4f - modalScroll;
        InterfaceModule iface = ModuleManager.get(InterfaceModule.class);
        Module commands = byName("Commands");
        if (iface != null) {
            cy += section(c, x, cy, w, Icons.LAYERS, t("Material"),
                    t("Applied to the ClickGUI and the HUD"));
            cy += drawSettingsList(c, vis(iface.materialSettings()), x, cy, w, mx, my, modalHits, true);
            cy += 12f;
        }
        Module gui = byName("ClickGUI");
        if (gui != null) {
            cy += section(c, x, cy, w, Icons.KEYBOARD, "ClickGUI", t("Opens the ClickGUI on a key"));
            drawBindRow(c, gui.bind(), x, cy, w, mx, my, modalHits);
            cy += METER_H + 12f;
        }
        if (commands != null) {
            cy += section(c, x, cy, w, Icons.CHAT, t("Commands"), t("Chat commands of the client"));
            cy += drawSettingsList(c, visibleSettings(commands), x, cy, w, mx, my, modalHits, true);
        }
        finishPage(c, cy);
    }

    /** Section heading of a settings page: icon, title and a quiet one-line note under it. */
    private float section(Canvas c, float x, float y, float w, int icon, String title, String note) {
        c.icon(icon, x + 6f, y + 7f, 10.5f, Theme.accent);
        c.text(Fonts.MONT_XB, title, x + 16f, y + 7f, 12f, Theme.TEXT);
        float cy = y + 19f;
        if (note != null && !note.isEmpty()) {
            cy += hint(c, x, cy, w, note) - 2f;
        }
        return cy - y;
    }

    /** Closes a scrolled page: updates the scroll range and draws the bar. */
    private void finishPage(Canvas c, float cy) {
        float content = cy - (bodyY + 4f) + modalScroll + 12f;
        modalScrollMax = Math.max(0f, content - bodyH + 8f);
        modalScroll = clamp(modalScroll, 0f, modalScrollMax);
        drawPageScrollbar(c);
    }

    // ---- Ambience page

    private static final int[] AMBIENCE_LAYERS = {
            zombie.client.module.impl.visual.Ambience.LAYER_SKY,
            zombie.client.module.impl.visual.Ambience.LAYER_SNOW,
            zombie.client.module.impl.visual.Ambience.LAYER_LEAVES,
            zombie.client.module.impl.visual.Ambience.LAYER_BLOOD,
            zombie.client.module.impl.visual.Ambience.LAYER_RAIN,
            zombie.client.module.impl.visual.Ambience.LAYER_WET,
            zombie.client.module.impl.visual.Ambience.LAYER_LIGHTNING,
            zombie.client.module.impl.visual.Ambience.LAYER_PARTICLES,
            zombie.client.module.impl.visual.Ambience.LAYER_GRADING,
            zombie.client.module.impl.visual.Ambience.LAYER_EVENTS,
    };

    private String ambienceLayerTitle(int layer) {
        return switch (layer) {
            case zombie.client.module.impl.visual.Ambience.LAYER_SKY -> t("Sky & light");
            case zombie.client.module.impl.visual.Ambience.LAYER_SNOW -> t("Snow & frost");
            case zombie.client.module.impl.visual.Ambience.LAYER_LEAVES -> t("Season & leaves");
            case zombie.client.module.impl.visual.Ambience.LAYER_BLOOD -> t("Blood flowers");
            case zombie.client.module.impl.visual.Ambience.LAYER_RAIN -> t("Rain & wind");
            case zombie.client.module.impl.visual.Ambience.LAYER_WET -> t("Wet ground");
            case zombie.client.module.impl.visual.Ambience.LAYER_LIGHTNING -> t("Lightning");
            case zombie.client.module.impl.visual.Ambience.LAYER_PARTICLES -> t("Air particles");
            case zombie.client.module.impl.visual.Ambience.LAYER_GRADING -> t("Cinema grading");
            case zombie.client.module.impl.visual.Ambience.LAYER_EVENTS -> t("Event bursts");
            default -> "";
        };
    }

    private int ambienceLayerIcon(int layer) {
        return switch (layer) {
            case zombie.client.module.impl.visual.Ambience.LAYER_SKY -> Icons.SUN;
            case zombie.client.module.impl.visual.Ambience.LAYER_SNOW -> Icons.STORM;
            case zombie.client.module.impl.visual.Ambience.LAYER_LEAVES -> Icons.SPARKLES;
            case zombie.client.module.impl.visual.Ambience.LAYER_BLOOD -> Icons.FIRE;
            case zombie.client.module.impl.visual.Ambience.LAYER_RAIN -> Icons.MOVE;
            case zombie.client.module.impl.visual.Ambience.LAYER_WET -> Icons.DROP;
            case zombie.client.module.impl.visual.Ambience.LAYER_LIGHTNING -> Icons.BOLT;
            case zombie.client.module.impl.visual.Ambience.LAYER_PARTICLES -> Icons.TARGET;
            case zombie.client.module.impl.visual.Ambience.LAYER_GRADING -> Icons.PALETTE;
            case zombie.client.module.impl.visual.Ambience.LAYER_EVENTS -> Icons.STAR;
            default -> Icons.EYE;
        };
    }

    /** The Ambience module lives on its own page: every layer of the atmosphere with all its settings. */
    private void drawAmbiencePage(Canvas c, float mx, float my) {
        zombie.client.module.impl.visual.Ambience amb =
                zombie.client.module.impl.visual.Ambience.active();
        if (amb == null) {
            amb = ModuleManager.get(zombie.client.module.impl.visual.Ambience.class);
        }
        if (amb == null) {
            return;
        }
        float x = bodyX;
        float w = bodyW;
        float cy = bodyY + 4f - modalScroll;

        // the master switch of the whole atmosphere
        Shape hero = Shape.rect(x, cy, w, 42f, 12f);
        c.fill(hero, Colors.lerp(cardSurface(), Theme.accent, amb.isEnabled() ? 0.10f : 0f));
        c.stroke(hero, 0.9f, amb.isEnabled() ? Colors.alpha(Theme.accent, 0.35f) : Colors.alpha(Theme.HAIRLINE, 0.9f));
        c.fill(Shape.rect(x + 10f, cy + 9f, 24f, 24f, 7f), Colors.alpha(Theme.TEXT, 0.06f));
        c.icon(Icons.GLOBE, x + 22f, cy + 21f, 12f, amb.isEnabled() ? Theme.accent : Theme.TEXT_DIM);
        c.text(Fonts.MONT_XB, t("World ambience"), x + 44f, cy + 16f, 12.5f, Theme.TEXT);
        c.text(Fonts.MONT, Fonts.MONT.trim(amb.displayDescription(), SMALL_SIZE, Math.max(30f, w - 160f)),
                x + 44f, cy + 31f, SMALL_SIZE, Theme.TEXT_FAINT);
        float swW = 38f;
        float swH = 20f;
        Switch.draw(c, x + w - 12f - swW, cy + 21f - swH * 0.5f, swW, swH, switchT(amb, amb.isEnabled()), 0f);
        boolean overHero = inside(mx, my, x, cy, w, 42f);
        if (overHero) {
            cursor = StandardCursors.POINTING_HAND;
        }
        final zombie.client.module.impl.visual.Ambience target = amb;
        modalHits.add(new Hit(x, cy, w, 42f, target::toggle));
        cy += 52f;

        // layers, each with its own switch and an unfolding sheet of settings
        for (int layer : AMBIENCE_LAYERS) {
            List<Setting<?>> list = vis(amb.layerSettings(layer));
            if (amb.layerSettings(layer).length == 0) {
                continue;
            }
            boolean on = amb.isLayerOn(layer);
            boolean expanded = ambienceOpen.contains(layer);
            boolean overRow = inside(mx, my, x, cy, w, 34f);
            Shape row = Shape.rect(x, cy, w, 34f, 10f);
            if (overRow || on) {
                c.fill(row, Colors.lerp(Colors.alpha(Theme.TEXT, 0f), Theme.accent, on ? 0.05f : 0f));
                if (overRow) {
                    c.fill(row, Colors.alpha(Theme.TEXT, 0.05f));
                }
                c.stroke(row, 0.8f, Colors.alpha(on ? Theme.accent : Theme.TEXT, on ? 0.28f : 0.14f));
            }
            float mid = cy + 17f;
            c.fill(Shape.rect(x + 8f, mid - 11f, 22f, 22f, 7f), Colors.alpha(Theme.TEXT, 0.06f));
            c.icon(ambienceLayerIcon(layer), x + 19f, mid, 11f, on ? Theme.accent : Theme.TEXT_DIM);
            c.text(Fonts.MONT_XB, ambienceLayerTitle(layer), x + 40f, mid, 11.5f,
                    on ? Theme.TEXT : Theme.TEXT_DIM);
            c.icon(Icons.CHEVRON_DOWN, x + w - 54f, mid, 8f, expanded ? 3.1415927f : 0f,
                    expanded ? Theme.accent : Theme.TEXT_FAINT);
            float lswW = 30f;
            float lswH = 16f;
            float lswX = x + w - 10f - lswW;
            Switch.draw(c, lswX, mid - lswH * 0.5f, lswW, lswH, switchT("layer:" + layer, on), 0f);
            if (overRow) {
                cursor = StandardCursors.POINTING_HAND;
            }
            final int lay = layer;
            modalHits.add(new Hit(x + 4f, cy, w - 64f, 34f, () -> {
                if (ambienceOpen.contains(lay)) {
                    ambienceOpen.remove(lay);
                } else {
                    ambienceOpen.add(lay);
                }
            }));
            final zombie.client.module.impl.visual.Ambience am = amb;
            modalHits.add(new Hit(lswX - 4f, cy, lswW + 8f, 34f, () -> am.toggleLayer(lay)));

            Spring spring = ambienceUnfold.get(layer);
            float k = 0f;
            if (expanded) {
                spring = ambienceUnfold.computeIfAbsent(layer, n -> new Spring(0f, 150f, 21f));
                spring.target(1f);
                k = clamp(spring.update(dt), 0f, 1.08f);
            } else if (spring != null) {
                spring.target(0f);
                k = clamp(spring.update(dt), 0f, 1f);
                if (k <= 0.002f && Math.abs(spring.velocity()) < 0.05f) {
                    ambienceUnfold.remove(layer);
                    k = 0f;
                }
            }
            cy += 38f;
            if (k > 0.002f && !list.isEmpty()) {
                float inset = 8f;
                float blockH = 0f;
                for (int i = 0; i < list.size(); i++) {
                    blockH += settingHeight(list.get(i), w - inset * 2f - 16f) + (i < list.size() - 1 ? 3f : 0f);
                }
                float shown = (blockH + 12f) * k;
                Shape paper = Shape.rect(x + inset, cy, w - inset * 2f, shown, 10f);
                c.shadow(paper, 8f, Colors.alpha(Theme.SHADOW, 0.5f), true);
                c.fill(paper, sheetSurface());
                c.stroke(paper, 0.8f, Colors.alpha(Theme.TEXT, 0.12f));
                c.pushClip(x + inset, cy, w - inset * 2f, shown);
                c.pushAlpha(clamp(k * 1.7f - 0.25f, 0f, 1f));
                float sy = cy + 6f;
                for (int i = 0; i < list.size(); i++) {
                    float sh = settingHeight(list.get(i), w - inset * 2f - 16f);
                    drawSetting(c, list.get(i), x + inset + 8f, sy, w - inset * 2f - 16f, mx, my,
                            k > 0.55f ? modalHits : new ArrayList<>());
                    sy += sh + 3f;
                }
                c.popAlpha();
                c.popClip();
                cy += shown + 4f;
            }
            cy += 4f;
        }
        finishPage(c, cy);
    }

    private static int cardSurface() {
        return Theme.DARK ? Colors.lerp(Theme.WELL, Theme.TEXT, 0.075f) : Theme.SURFACE;
    }

    // ---- Themes page

    private void drawThemesPage(Canvas c, float mx, float my) {
        List<ThemeData> themes = new ArrayList<>(Presets.all());
        themes.addAll(ThemeManager.custom());
        int cols = 4;
        float gap = 8f;
        float cellW = (bodyW - gap * (cols - 1)) / cols;
        float cellH = 78f;
        float top = bodyY + 4f - modalScroll;
        ThemeData current = ThemeManager.current();
        for (int i = 0; i < themes.size(); i++) {
            ThemeData theme = themes.get(i);
            int col = i % cols;
            int row = i / cols;
            float cx = bodyX + col * (cellW + gap);
            float cy = top + row * (cellH + gap);
            if (cy + cellH < bodyY - 8f || cy > bodyY + bodyH + 8f) {
                continue;
            }
            boolean on = theme == current;
            boolean over = inside(mx, my, cx, cy, cellW, cellH);
            Shape card = Shape.rect(cx, cy, cellW, cellH, 10f);
            if (over && !on) {
                c.fill(card, Colors.alpha(Theme.TEXT, 0.05f));
            }
            c.stroke(card, on ? 1.3f : 0.8f, on ? Theme.accent
                    : (over ? Colors.alpha(Theme.TEXT, 0.24f) : Colors.alpha(Theme.HAIRLINE, 0.9f)));

            float px = cx + 6f;
            float py = cy + 6f;
            float pw = cellW - 12f;
            float ph = 42f;
            Shape prev = Shape.rect(px, py, pw, ph, 7f);
            c.fill(prev, theme.color(ThemeColor.BACKGROUND) | 0xFF000000);
            c.stroke(prev, 0.8f, Colors.alpha(Theme.TEXT, 0.14f));
            c.rect(px + 8f, py + 9f, pw * 0.52f, 3f, 1.5f, theme.color(ThemeColor.TEXT));
            c.rect(px + 8f, py + 17f, pw * 0.32f, 3f, 1.5f, theme.color(ThemeColor.ACCENT_2));
            c.fill(Shape.rect(px + 8f, py + ph - 17f, 17f, 9f, 3f), theme.color(ThemeColor.ACCENT) | 0xFF000000);
            if (on) {
                c.fill(Shape.circle(cx + cellW - 13f, cy + 13f, 7f), Theme.accent);
                c.icon(Icons.CHECK, cx + cellW - 13f, cy + 13f, 8f, Theme.ON_ACCENT);
            }
            c.text(Fonts.MONT, Fonts.MONT.trim(t(theme.name), SMALL_SIZE, cellW - 14f), cx + 7f, cy + 63f,
                    SMALL_SIZE, on ? Theme.TEXT : Theme.TEXT_DIM);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            modalHits.add(new Hit(cx, cy, cellW, cellH, () -> {
                if (ThemeManager.current() != theme) {
                    ThemeManager.select(theme);
                    say(t("Theme") + ": " + t(theme.name), Theme.accent);
                }
            }));
        }
        float rows = (themes.size() + cols - 1) / cols;
        float cy = top + rows * (cellH + gap) - gap + 14f;

        // the cover-accent settings of the Interface module live on the themes page
        Module iface = byName("Interface");
        if (iface instanceof InterfaceModule im) {
            cy += section(c, bodyX, cy, bodyW, Icons.ALBUM, "Акцент по обложке трека", "");
            cy += drawSettingsList(c, vis(im.accentSettings()), bodyX, cy, bodyW, mx, my, modalHits, true);
        }
        finishPage(c, cy);
    }

    // ---- Configs page

    private void drawConfigsPage(Canvas c, float mx, float my) {
        float x = bodyX;
        float w = bodyW;
        float cy = bodyY + 4f - modalScroll;
        cy += hint(c, x, cy, w, t("Type a name and press Create, or drop .ac files into the folder"));

        float fieldW = Math.max(80f, w - 112f - 8f - 30f - 6f);
        boolean overField = inside(mx, my, x, cy, fieldW, 30f);
        Shape field = Shape.rect(x, cy, fieldW, 30f, 9f);
        c.fill(field, Colors.lerp(Theme.WELL, Theme.SURFACE, overField ? 0.6f : 0f));
        c.stroke(field, overField ? 1f : 0.75f, overField ? Colors.alpha(Theme.TEXT, 0.30f) : Theme.HAIRLINE);
        c.text(Fonts.MONT, t("New config name"), x + 12f, cy + 15f, BODY_SIZE,
                overField ? Theme.TEXT : Theme.TEXT_FAINT);
        if (overField) {
            cursor = StandardCursors.POINTING_HAND;
        }
        modalHits.add(new Hit(x, cy, fieldW, 30f, this::newConfigPrompt));
        String create = t("Create");
        float addW = Math.max(72f, Fonts.MONT_XB.width(create, SMALL_SIZE) + 24f);
        float ax = x + w - 30f - 6f - addW;
        boolean overAdd = inside(mx, my, ax, cy, addW, 30f);
        c.rect(ax, cy, addW, 30f, 9f, overAdd ? Colors.lerp(Theme.accent, Theme.TEXT, 0.14f) : Theme.accent);
        c.textCentered(Fonts.MONT_XB, create, ax + addW * 0.5f, cy + 15f, SMALL_SIZE, Theme.ON_ACCENT);
        if (overAdd) {
            cursor = StandardCursors.POINTING_HAND;
        }
        modalHits.add(new Hit(ax, cy, addW, 30f, this::newConfigPrompt));
        float openX = x + w - 30f;
        boolean overOpen = inside(mx, my, openX, cy, 30f, 30f);
        c.rect(openX, cy, 30f, 30f, 9f, overOpen ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.icon(Icons.FOLDER, openX + 15f, cy + 15f, 11f, overOpen ? Theme.TEXT : Theme.TEXT_DIM);
        if (overOpen) {
            cursor = StandardCursors.POINTING_HAND;
        }
        modalHits.add(new Hit(openX, cy, 30f, 30f, () -> {
            ConfigManager.openFolder();
            say(t("Opened the configs folder"));
        }));
        cy += 42f;

        List<ConfigManager.Entry> list = ConfigManager.list();
        String active = ConfigManager.active() == null ? "" : ConfigManager.active();
        if (list.isEmpty()) {
            float mid = x + w * 0.5f;
            c.icon(Icons.SAVE, mid, cy + 26f, 18f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.MONT_XB, t("No configs yet"), mid, cy + 48f, 13f, Theme.TEXT_DIM);
            c.textCentered(Fonts.MONT, t("Type a name and press Create, or drop .ac files into the folder"), mid,
                    cy + 65f, SMALL_SIZE, Theme.TEXT_FAINT);
            cy += 96f;
        } else {
            for (ConfigManager.Entry entry : list) {
                boolean isActive = entry.name().equalsIgnoreCase(active);
                boolean over = inside(mx, my, x, cy, w, ROW_H_PAGE);
                Shape row = Shape.rect(x, cy, w, ROW_H_PAGE, 10f);
                if (isActive) {
                    c.fill(row, Colors.alpha(Theme.accent, 0.09f));
                    c.stroke(row, 0.8f, Colors.alpha(Theme.accent, 0.30f));
                } else if (over) {
                    c.fill(row, Colors.alpha(Theme.TEXT, 0.05f));
                }
                float mid = cy + ROW_H_PAGE * 0.5f;
                float right = x + w - 10f;
                boolean confirming = entry.name().equals(confirmDelete);
                float delX = right - ICON_BTN;
                float delY = mid - ICON_BTN * 0.5f;
                boolean overDel = inside(mx, my, delX, delY, ICON_BTN, ICON_BTN);
                if (confirming) {
                    c.rect(delX, delY, ICON_BTN, ICON_BTN, 8f, Colors.alpha(Theme.WARN, 0.24f));
                } else if (overDel) {
                    c.rect(delX, delY, ICON_BTN, ICON_BTN, 8f, Theme.SURFACE_ACTIVE);
                }
                c.icon(Icons.DELETE, delX + ICON_BTN * 0.5f, mid, 11f,
                        confirming || overDel ? Theme.WARN : Theme.TEXT_FAINT);
                modalHits.add(new Hit(delX, delY, ICON_BTN, ICON_BTN, () -> onDeleteConfig(entry)));
                right = delX - 4f;
                float rnX = right - ICON_BTN;
                boolean overRn = inside(mx, my, rnX, delY, ICON_BTN, ICON_BTN);
                if (overRn) {
                    c.rect(rnX, delY, ICON_BTN, ICON_BTN, 8f, Theme.SURFACE_ACTIVE);
                }
                c.icon(Icons.EDIT, rnX + ICON_BTN * 0.5f, mid, 10.5f, overRn ? Theme.TEXT : Theme.TEXT_FAINT);
                modalHits.add(new Hit(rnX, delY, ICON_BTN, ICON_BTN, () -> renameConfigPrompt(entry)));
                right = rnX - 8f;
                if (isActive) {
                    String tag = t("Active");
                    float tw = Fonts.MONT_XB.width(tag, 8.5f) + 14f;
                    drawBadge(c, right - tw, mid, tag, Theme.accent);
                    right -= tw + 10f;
                } else {
                    String label = t("Load");
                    float lw = Math.max(56f, Fonts.MONT_XB.width(label, SMALL_SIZE) + 22f);
                    float lx = right - lw;
                    float ly = mid - SMALL_BTN_H * 0.5f;
                    boolean overLoad = inside(mx, my, lx, ly, lw, SMALL_BTN_H);
                    c.rect(lx, ly, lw, SMALL_BTN_H, 8f, overLoad ? Theme.accent : Colors.alpha(Theme.accent, 0.15f));
                    c.textCentered(Fonts.MONT_XB, label, lx + lw * 0.5f, mid, SMALL_SIZE,
                            overLoad ? Theme.ON_ACCENT : Theme.accent);
                    if (overLoad) {
                        cursor = StandardCursors.POINTING_HAND;
                    }
                    modalHits.add(new Hit(lx, ly, lw, SMALL_BTN_H, () -> loadConfig(entry)));
                    right = lx - 10f;
                }
                float tx = x + 14f;
                float textW = Math.max(30f, right - tx);
                c.text(Fonts.MONT_XB, Fonts.MONT_XB.trim(entry.name(), BODY_SIZE, textW), tx, mid - 7f,
                        BODY_SIZE, isActive ? Theme.accent : Theme.TEXT);
                c.text(Fonts.MONT, Fonts.MONT.trim(ConfigManager.describeTime(entry.modified()), SMALL_SIZE, textW),
                        tx, mid + 8f, SMALL_SIZE, Theme.TEXT_FAINT);
                if (over) {
                    cursor = StandardCursors.POINTING_HAND;
                }
                final ConfigManager.Entry ref = entry;
                modalHits.add(new Hit(x, cy, Math.max(20f, right - x), ROW_H_PAGE, () -> loadConfig(ref)));
                cy += ROW_H_PAGE + 6f;
            }
        }
        finishPage(c, cy);
    }

    private void loadConfig(ConfigManager.Entry entry) {
        if (ConfigManager.load(entry.name())) {
            say(String.format(t("Loaded config %s"), entry.name()), Theme.accent);
        } else {
            say(String.format(t("Could not read %s"), entry.name()), Theme.WARN);
        }
    }

    private void onDeleteConfig(ConfigManager.Entry entry) {
        if (entry.name().equals(confirmDelete)) {
            ConfigManager.delete(entry.name());
            confirmDelete = null;
            say(String.format(t("Deleted config %s"), entry.name()), Theme.WARN);
        } else {
            confirmDelete = entry.name();
            confirmAge = 0f;
            say(String.format(t("Press %s again to delete"), t("Delete")), Theme.WARN);
        }
    }

    private void renameConfigPrompt(ConfigManager.Entry entry) {
        promptKind = PromptKind.RENAME_CONFIG;
        promptTarget = entry.name();
        promptInput.setLength(0);
        promptInput.append(entry.name());
        promptError = "";
        promptCaret = 0f;
        setModal(Modal.PROMPT);
    }

    private void newConfigPrompt() {
        promptKind = PromptKind.NEW_CONFIG;
        promptInput.setLength(0);
        promptInput.append(ConfigManager.suggestName());
        promptError = "";
        promptCaret = 0f;
        setModal(Modal.PROMPT);
    }

    private void drawBadge(Canvas c, float x, float cy, String label, int color) {
        float w = Fonts.MONT_XB.width(label, 8.5f) + 14f;
        float h = 15f;
        Shape pill = Shape.rect(x, cy - h * 0.5f, w, h, h * 0.5f);
        c.fill(pill, Colors.alpha(color, 0.16f));
        c.stroke(pill, 0.8f, Colors.alpha(color, 0.45f));
        c.textCentered(Fonts.MONT_XB, label, x + w * 0.5f, cy, 8.5f, color);
    }

    // ---- Accounts page

    private float accX = -1f;
    private float accY = -1f;
    private float accW = -1f;
    private float accH = -1f;

    private void drawAccountsPage(Canvas c, float mx, float my) {
        if (accX != bodyX || accY != bodyY || accW != bodyW || accH != bodyH) {
            accounts.hidden();
            accX = bodyX;
            accY = bodyY;
            accW = bodyW;
            accH = bodyH;
        }
        accounts.render(c, bodyX, bodyY, bodyW, bodyH, mx, my, dt);
        if (accounts.overTextField(mx, my)) {
            cursor = StandardCursors.IBEAM;
        } else if (accounts.wantsPointer(mx, my)) {
            cursor = StandardCursors.POINTING_HAND;
        }
        modalScrollMax = 0f;
        modalScroll = 0f;
    }

    // ---- Keys page

    private void drawKeysPage(Canvas c, float mx, float my) {
        float x = bodyX;
        float w = bodyW;
        float cy = bodyY + 4f - modalScroll;
        cy += hint(c, x, cy, w, t("Binds on mouse buttons and keys. Click a row to rebind"));
        List<Module> bound = new ArrayList<>();
        for (Module m : ModuleManager.all()) {
            if (!m.isSettingsOnly() && m.bind() != null && m.bind().isBound()) {
                bound.add(m);
            }
        }
        if (bound.isEmpty()) {
            float mid = x + w * 0.5f;
            c.icon(Icons.KEYBOARD, mid, cy + 26f, 18f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.MONT_XB, t("No binds yet"), mid, cy + 48f, 13f, Theme.TEXT_DIM);
            c.textCentered(Fonts.MONT, t("Right-click a card to bind"), mid, cy + 65f, SMALL_SIZE, Theme.TEXT_FAINT);
            cy += 96f;
        } else {
            for (Module m : bound) {
                boolean over = inside(mx, my, x, cy, w, ROW_H_PAGE);
                Shape row = Shape.rect(x, cy, w, ROW_H_PAGE, 10f);
                if (over) {
                    c.fill(row, Colors.alpha(Theme.TEXT, 0.05f));
                }
                float mid = cy + ROW_H_PAGE * 0.5f;
                String bind = bindLabel(m);
                float kw = Fonts.MONO.width(bind, META_SIZE) + 14f;
                float kx = x + w - 12f - kw;
                c.fill(Shape.rect(kx, mid - KEYCAP_H * 0.5f, kw, KEYCAP_H, 5f), Colors.alpha(Theme.TEXT, 0.10f));
                c.textCentered(Fonts.MONO, bind, kx + kw * 0.5f, mid, META_SIZE, Theme.TEXT);
                float tx = x + 14f;
                float textW = Math.max(30f, kx - 10f - tx);
                c.text(Fonts.MONT_XB, Fonts.MONT_XB.trim(m.name(), BODY_SIZE, textW), tx, mid - 7f,
                        BODY_SIZE, m.isEnabled() ? Theme.TEXT : Theme.TEXT_DIM);
                c.text(Fonts.MONT, Fonts.MONT.trim(m.category().title(), SMALL_SIZE, textW), tx, mid + 8f,
                        SMALL_SIZE, Theme.TEXT_FAINT);
                if (over) {
                    cursor = StandardCursors.POINTING_HAND;
                }
                final Module target = m;
                modalHits.add(new Hit(x, cy, w, ROW_H_PAGE, () -> startBind(target)));
                cy += ROW_H_PAGE + 6f;
            }
        }
        finishPage(c, cy);
    }

    // ---- Bind modal

    private void startBind(Module m) {
        bindModule = m;
        bindSetting = null;
        setModal(Modal.BIND);
        promptError = "";
        closeMenu();
        accounts.hidden();
    }

    private String bindModalTitle() {
        if (bindModule != null) {
            return t("Mouse button") + " — " + bindModule.name();
        }
        if (bindSetting != null) {
            return t("Mouse button") + " — " + bindSetting.label();
        }
        return t("Mouse button");
    }

    private void assignBind(int code) {
        if (bindModule != null) {
            bindModule.bind().set(code);
            ModuleManager.save();
            say(bindModule.name() + " → " + KeyNames.name(code), Theme.accent);
        } else if (bindSetting != null) {
            bindSetting.set(code);
            ModuleManager.save();
            say(bindSetting.label() + " → " + KeyNames.name(code), Theme.accent);
        }
        closeModal();
    }

    private void clearBind() {
        if (bindModule != null) {
            bindModule.bind().set(BindSetting.NONE);
            ModuleManager.save();
            say(String.format(t("Removed bind from %s"), bindModule.name()), Theme.TEXT_DIM);
        } else if (bindSetting != null) {
            bindSetting.set(BindSetting.NONE);
            ModuleManager.save();
            say(String.format(t("Removed bind from %s"), bindSetting.label()), Theme.TEXT_DIM);
        }
        closeModal();
    }

    private void drawBindModal(Canvas c, float mx, float my) {
        float mw = Math.min(340f, screenW - 24f);
        float mh = 152f;
        modalW = mw;
        modalH = mh;
        modalX = (screenW - mw) * 0.5f;
        modalY = (screenH - mh) * 0.5f;
        Shape box = Shape.rect(modalX, modalY, mw, mh, 14f);
        Glass.pane(c, box, 28f);
        c.text(Fonts.MONT_XB, Fonts.MONT_XB.trim(bindModalTitle(), TITLE_SIZE, mw - 64f), modalX + 18f, modalY + 24f,
                TITLE_SIZE, Theme.TEXT);
        c.icon(Icons.CLOSE, modalX + mw - 22f, modalY + 24f, 11f, Theme.TEXT_FAINT);
        modalHits.add(new Hit(modalX + mw - 34f, modalY + 12f, 24f, 24f, this::closeModal));
        List<String> lines = wrapText(t("Press a mouse button or a key — Esc cancels, the left button is reserved"),
                BODY_SIZE, mw - 36f, 3);
        for (int i = 0; i < lines.size(); i++) {
            c.text(Fonts.MONT, lines.get(i), modalX + 18f, modalY + 50f + i * 16f, BODY_SIZE, Theme.TEXT_DIM);
        }
        float bw = (mw - 36f - 8f) * 0.5f;
        float by = modalY + mh - 14f - BTN_H;
        float x1 = modalX + 18f;
        boolean over1 = inside(mx, my, x1, by, bw, BTN_H);
        c.rect(x1, by, bw, BTN_H, 9f, over1 ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.MONT_XB, t("Reset"), x1 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(x1, by, bw, BTN_H, this::clearBind));
        float x2 = x1 + bw + 8f;
        boolean over2 = inside(mx, my, x2, by, bw, BTN_H);
        c.rect(x2, by, bw, BTN_H, 9f, over2 ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.MONT_XB, t("Cancel"), x2 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.ON_ACCENT);
        modalHits.add(new Hit(x2, by, bw, BTN_H, this::closeModal));
        if (over1 || over2) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    // ---- colour picker modal

    private void openPicker(ColorSetting color) {
        pickSetting = color;
        int argb = color.argb();
        float[] hsv = Colors.toHsv(0xFF000000 | (argb & 0xFFFFFF));
        pickHue = hsv[0];
        pickSat = hsv[1];
        pickVal = hsv[2];
        pickAlpha = ((argb >>> 24) & 0xFF) / 255f;
        pickAlphaOn = color.hasAlpha();
        pickDrag = 0;
        setModal(Modal.PICKER);
        closeMenu();
    }

    private int pickArgb() {
        int rgb = Colors.hsv(pickHue, pickSat, pickVal) & 0xFFFFFF;
        int a = pickAlphaOn ? Math.round(clamp(pickAlpha, 0f, 1f) * 255f) : 255;
        return (a << 24) | rgb;
    }

    private void applyPick() {
        if (pickSetting != null) {
            pickSetting.set(pickArgb());
        }
    }

    private void drawPickerModal(Canvas c, float mx, float my) {
        float mw = Math.min(300f, screenW - 24f);
        float mh = pickAlphaOn ? 348f : 316f;
        modalW = mw;
        modalH = mh;
        modalX = (screenW - mw) * 0.5f;
        modalY = (screenH - mh) * 0.5f;
        pickX = modalX;
        pickY = modalY;
        pickW = mw;
        Shape box = Shape.rect(modalX, modalY, mw, mh, 14f);
        Glass.pane(c, box, 28f);
        String title = pickSetting == null ? t("Colour") : pickSetting.label();
        c.text(Fonts.MONT_XB, Fonts.MONT_XB.trim(title, TITLE_SIZE, mw - 110f), modalX + 18f, modalY + 24f,
                TITLE_SIZE, Theme.TEXT);
        c.icon(Icons.CLOSE, modalX + mw - 22f, modalY + 24f, 11f, Theme.TEXT_FAINT);
        modalHits.add(new Hit(modalX + mw - 34f, modalY + 12f, 24f, 24f, this::closeModal));
        String hex = String.format(Locale.ROOT, pickAlphaOn ? "#%08X" : "#%06X", pickArgb());
        c.textRight(Fonts.MONO, hex, modalX + mw - 42f, modalY + 24f, META_SIZE, Theme.TEXT_DIM);

        float pad = 18f;
        float innerW = mw - pad * 2f;
        pickSvX = modalX + pad;
        pickSvY = modalY + 42f;
        pickSvW = innerW;
        pickSvH = 118f;
        c.saturationValueField(Shape.rect(pickSvX, pickSvY, pickSvW, pickSvH, 10f), Colors.hsv(pickHue, 1f, 1f));
        float kx = pickSvX + pickSat * pickSvW;
        float ky = pickSvY + (1f - pickVal) * pickSvH;
        c.circle(kx, ky, 6f, Theme.KNOB);
        c.circle(kx, ky, 3.8f, Colors.hsv(pickHue, pickSat, pickVal));
        modalHits.add(new Hit(pickSvX, pickSvY, pickSvW, pickSvH, null));

        pickHueX = modalX + pad;
        pickHueY = pickSvY + pickSvH + 12f;
        pickHueW = innerW;
        pickHueH = 12f;
        c.hueBar(Shape.rect(pickHueX, pickHueY, pickHueW, pickHueH, pickHueH * 0.5f));
        float hr = pickHueH * 0.5f;
        float hx = pickHueX + hr + pickHue * (pickHueW - pickHueH);
        c.circle(hx, pickHueY + hr, 6.4f, Theme.KNOB);
        c.circle(hx, pickHueY + hr, 4.4f, Colors.hsv(pickHue, 1f, 1f));
        modalHits.add(new Hit(pickHueX, pickHueY - 4f, pickHueW, pickHueH + 8f, null));

        float nextY = pickHueY + pickHueH + 12f;
        if (pickAlphaOn) {
            pickAlphaX = modalX + pad;
            pickAlphaY = nextY;
            pickAlphaW = innerW;
            pickAlphaH = 12f;
            c.alphaBar(Shape.rect(pickAlphaX, pickAlphaY, pickAlphaW, pickAlphaH, 6f), Colors.hsv(pickHue, pickSat, pickVal), 5f);
            float ar = pickAlphaH * 0.5f;
            float ax = pickAlphaX + ar + pickAlpha * (pickAlphaW - pickAlphaH);
            c.circle(ax, pickAlphaY + ar, 6.4f, Theme.KNOB);
            c.circle(ax, pickAlphaY + ar, 4.4f, pickArgb());
            modalHits.add(new Hit(pickAlphaX, pickAlphaY - 4f, pickAlphaW, pickAlphaH + 8f, null));
            nextY += pickAlphaH + 10f;
        }

        float dotY = nextY + 8f;
        float step = innerW / QUICK_COLOURS.length;
        for (int i = 0; i < QUICK_COLOURS.length; i++) {
            float dx = modalX + pad + step * i + step * 0.5f;
            boolean over = inside(mx, my, dx - 8f, dotY - 8f, 16f, 16f);
            boolean match = ((QUICK_COLOURS[i] & 0xFFFFFF) == (pickArgb() & 0xFFFFFF));
            c.circle(dx, dotY, 6f, QUICK_COLOURS[i]);
            if (match || over) {
                c.ring(dx, dotY, 7.4f, 1.4f, Theme.TEXT);
            }
            final int qc = QUICK_COLOURS[i];
            modalHits.add(new Hit(dx - 8f, dotY - 8f, 16f, 16f, () -> {
                float[] hsv = Colors.toHsv(qc);
                pickHue = hsv[0];
                pickSat = hsv[1];
                pickVal = hsv[2];
                applyPick();
            }));
        }

        float bw = (innerW - 8f) * 0.5f;
        float by = modalY + mh - 14f - BTN_H;
        float b1 = modalX + pad;
        boolean overReset = inside(mx, my, b1, by, bw, BTN_H);
        c.rect(b1, by, bw, BTN_H, 9f, overReset ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.MONT_XB, t("Reset"), b1 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(b1, by, bw, BTN_H, () -> {
            if (pickSetting != null) {
                pickSetting.reset();
                openPickerRefresh();
            }
        }));
        float b2 = b1 + bw + 8f;
        boolean overDone = inside(mx, my, b2, by, bw, BTN_H);
        c.rect(b2, by, bw, BTN_H, 9f, overDone ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.MONT_XB, t("Done"), b2 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.ON_ACCENT);
        modalHits.add(new Hit(b2, by, bw, BTN_H, this::closeModal));
        if (overReset || overDone) {
            cursor = StandardCursors.POINTING_HAND;
        }
        if (inside(mx, my, pickSvX, pickSvY, pickSvW, pickSvH) || pickDrag != 0) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    private void openPickerRefresh() {
        if (pickSetting == null) {
            return;
        }
        int argb = pickSetting.argb();
        float[] hsv = Colors.toHsv(0xFF000000 | (argb & 0xFFFFFF));
        pickHue = hsv[0];
        pickSat = hsv[1];
        pickVal = hsv[2];
        pickAlpha = ((argb >>> 24) & 0xFF) / 255f;
    }

    // ---- prompt modal (new / rename config)

    private void drawPromptModal(Canvas c, float mx, float my) {
        String title;
        String hint;
        String confirmLabel;
        if (promptKind == PromptKind.RENAME_CONFIG) {
            title = t("Rename");
            hint = t("Type a name for the config");
            confirmLabel = t("Rename");
        } else {
            title = t("New config");
            hint = t("Configs keep the modules, values, binds and the theme");
            confirmLabel = t("Create");
        }
        float mw = Math.min(360f, screenW - 24f);
        float mh = 150f;
        modalW = mw;
        modalH = mh;
        modalX = (screenW - mw) * 0.5f;
        modalY = (screenH - mh) * 0.5f;
        Shape box = Shape.rect(modalX, modalY, mw, mh, 14f);
        Glass.pane(c, box, 28f);
        c.text(Fonts.MONT_XB, title, modalX + 18f, modalY + 23f, TITLE_SIZE, Theme.TEXT);
        c.text(Fonts.MONT, Fonts.MONT.trim(hint, SMALL_SIZE, mw - 36f), modalX + 18f, modalY + 43f, SMALL_SIZE,
                Theme.TEXT_FAINT);
        float fx = modalX + 18f;
        float fy = modalY + 58f;
        float fw = mw - 36f;
        drawInputField(c, fx, fy, fw, 34f, promptInput, promptCaret % 1f < 0.55f,
                promptError.isEmpty() ? Colors.alpha(Theme.accent, 0.55f) : Colors.alpha(Theme.WARN, 0.8f), mx, my);
        if (!promptError.isEmpty()) {
            c.text(Fonts.MONT, Fonts.MONT.trim(promptError, SMALL_SIZE, fw), fx, fy + 47f, SMALL_SIZE, Theme.WARN);
        }
        float bw = (fw - 8f) * 0.5f;
        float by = modalY + mh - 14f - 30f;
        float x1 = fx;
        boolean over1 = inside(mx, my, x1, by, bw, 30f);
        c.rect(x1, by, bw, 30f, 9f, over1 ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.MONT_XB, t("Cancel"), x1 + bw * 0.5f, by + 15f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(x1, by, bw, 30f, this::closeModal));
        float x2 = x1 + bw + 8f;
        boolean over2 = inside(mx, my, x2, by, bw, 30f);
        c.rect(x2, by, bw, 30f, 9f, over2 ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.MONT_XB, confirmLabel, x2 + bw * 0.5f, by + 15f, BODY_SIZE, Theme.ON_ACCENT);
        modalHits.add(new Hit(x2, by, bw, 30f, this::submitPrompt));
        if (over1 || over2) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    /** One-line editable field bound to a buffer that takes characters from the prompt. */
    private void drawInputField(Canvas c, float x, float y, float w, float h, StringBuilder buffer, boolean caret,
                                int border, float mx, float my) {
        Shape field = Shape.rect(x, y, w, h, 9f);
        c.fill(field, Theme.WELL);
        c.stroke(field, 1f, border);
        String value = buffer.toString();
        float cy = y + h * 0.5f;
        c.pushClip(x + 8f, y, w - 16f, h);
        float adv = c.text(Fonts.MONT, value, x + 10f, cy, BODY_SIZE, Theme.TEXT);
        if (caret) {
            c.rect(x + 10f + adv + 1f, cy - 7f, 1f, 14f, 0.5f, Theme.accent);
        }
        c.popClip();
        if (inside(mx, my, x, y, w, h)) {
            cursor = StandardCursors.IBEAM;
        }
    }

    // ---- editable text setting prompt

    private void openStringPrompt(StringSetting str) {
        promptSetting = str;
        promptInput.setLength(0);
        promptInput.append(str.get() == null ? "" : str.get());
        promptError = "";
        promptCaret = 0f;
        setModal(Modal.STRING);
        closeMenu();
    }

    private void drawStringModal(Canvas c, float mx, float my) {
        String title = promptSetting == null ? "" : promptSetting.label();
        String hint = promptSetting == null || promptSetting.getDescription() == null
                ? "" : t(promptSetting.getDescription());
        float mw = Math.min(340f, screenW - 24f);
        float mh = 134f;
        modalW = mw;
        modalH = mh;
        modalX = (screenW - mw) * 0.5f;
        modalY = (screenH - mh) * 0.5f;
        Shape box = Shape.rect(modalX, modalY, mw, mh, 14f);
        Glass.pane(c, box, 28f);
        c.text(Fonts.MONT_XB, Fonts.MONT_XB.trim(title, TITLE_SIZE, mw - 64f), modalX + 18f, modalY + 23f,
                TITLE_SIZE, Theme.TEXT);
        c.icon(Icons.CLOSE, modalX + mw - 22f, modalY + 23f, 11f, Theme.TEXT_FAINT);
        modalHits.add(new Hit(modalX + mw - 34f, modalY + 11f, 24f, 24f, this::closeModal));
        if (!hint.isEmpty()) {
            c.text(Fonts.MONT, Fonts.MONT.trim(hint, SMALL_SIZE, mw - 36f), modalX + 18f, modalY + 42f, SMALL_SIZE,
                    Theme.TEXT_FAINT);
        }
        float fx = modalX + 18f;
        float fy = modalY + 56f;
        float fw = mw - 36f;
        drawInputField(c, fx, fy, fw, 32f, promptInput, promptCaret % 1f < 0.55f,
                promptError.isEmpty() ? Colors.alpha(Theme.accent, 0.55f) : Colors.alpha(Theme.WARN, 0.8f), mx, my);
        if (!promptError.isEmpty()) {
            c.text(Fonts.MONT, Fonts.MONT.trim(promptError, SMALL_SIZE, fw), fx, fy + 41f, SMALL_SIZE, Theme.WARN);
        }
        float bw = (fw - 8f) * 0.5f;
        float by = modalY + mh - 12f - 28f;
        float x1 = fx;
        boolean over1 = inside(mx, my, x1, by, bw, 28f);
        c.rect(x1, by, bw, 28f, 9f, over1 ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.MONT_XB, t("Cancel"), x1 + bw * 0.5f, by + 14f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(x1, by, bw, 28f, this::closeModal));
        float x2 = x1 + bw + 8f;
        boolean over2 = inside(mx, my, x2, by, bw, 28f);
        c.rect(x2, by, bw, 28f, 9f, over2 ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.MONT_XB, t("Save"), x2 + bw * 0.5f, by + 14f, BODY_SIZE, Theme.ON_ACCENT);
        modalHits.add(new Hit(x2, by, bw, 28f, this::submitPrompt));
        if (over1 || over2) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    private void submitPrompt() {
        if (modal == Modal.STRING) {
            String value = promptInput.toString().trim();
            if (value.isEmpty() && promptSetting != null && promptSetting.defaultValue() != null
                    && !promptSetting.defaultValue().isEmpty()) {
                promptError = t("The value cannot be empty");
                return;
            }
            if (promptSetting != null) {
                // the setting sanitises the text itself (length, character filter, empty fallback)
                promptSetting.set(value);
                say(String.format(t("%s · %s"), promptSetting.label(), promptSetting.get()),
                        Theme.TEXT_DIM);
            }
            closeModal();
            return;
        }
        String name = promptInput.toString().trim();
        String refusal = ConfigManager.refusal(name);
        if (refusal != null) {
            promptError = refusal;
            return;
        }
        if (promptKind == PromptKind.NEW_CONFIG) {
            if (ConfigManager.save(name)) {
                say(String.format(t("Saved config %s"), name), Theme.accent);
                closeModal();
            } else {
                promptError = ConfigManager.writeRefusal(name);
            }
        } else {
            String from = promptTarget;
            if (from == null || !ConfigManager.rename(from, name)) {
                promptError = ConfigManager.writeRefusal(name);
                return;
            }
            say(String.format(t("Renamed %s to %s"), from, name), Theme.accent);
            closeModal();
        }
    }

    // ---------------------------------------------------------------- input: mouse

    /** Ends a column drag; a click on a title bar without movement still counts as no move. */
    private void endDrag() {
        dragPanel = null;
        panelMoved = false;
    }

    private Panel panelAt(float mx, float my) {
        Panel hit = null;
        for (Panel pn : panels) {
            if (inside(mx, my, pn.x, pn.y, pn.w, pn.h)) {
                hit = pn;
                if (pn == dragPanel) {
                    return pn;
                }
            }
        }
        return hit;
    }

    /** The row under the pointer, or null. Only rows of panels on top of the stack count. */
    private Module rowAt(float mx, float my) {
        Module found = null;
        for (int i = hits.size() - 1; i >= 0; i--) {
            Hit h = hits.get(i);
            if (h.action instanceof RowHit row && inside(mx, my, h.x, h.y, h.w, h.h)) {
                found = row.module;
                break;
            }
        }
        return found;
    }

    /** Each row hit carries its module, so the same table serves clicks and the right-button menu. */
    private record RowHit(Module module) implements Runnable {
        @Override
        public void run() {
        }
    }

    private void clickRow(Module m) {
        toggleModule(m, !m.isEnabled());
        if (!m.isEnabled()) {
            if (m.name().equals(openName)) {
                foldSheet();
            }
            return;
        }
        // a module that has settings unfolds them from its row as soon as it is turned on
        if (!visibleSettings(m).isEmpty()) {
            cycleOpen(m);
        }
    }

    /** Opens the settings of the module, or folds them away when it is already open. */
    private void toggleOpen(Module m) {
        buildPanels();
        if (m.name().equals(openName)) {
            foldSheet();
            return;
        }
        cycleOpen(m);
    }

    /** Closes the open settings sheet, letting it fold back under its row instead of vanishing. */
    private void foldSheet() {
        if (openName != null && unfold.get(openName) != null && unfold.get(openName).get() > 0.002f) {
            unfoldOut.add(openName);
        }
        openName = null;
    }

    /**
     * Switches the open module to {@code m}. The sheet unfolds away from the row edge: downward
     * when the row sits in the upper part of the column, upward when it sits near the bottom.
     */
    private void cycleOpen(Module m) {
        buildPanels();
        boolean down = true;
        for (Panel pn : panels) {
            if (pn.search || pn.cat != m.category()) {
                continue;
            }
            int index = pn.list.indexOf(m);
            if (index >= 0) {
                float rowTop = HEAD_H + 5f + index * ROW_H;
                float viewH = pn.bodyH > 0f ? pn.bodyH : panelMaxHeight(pn.y) - HEAD_H;
                down = rowTop < HEAD_H + 5f + viewH * 0.52f;
            }
        }
        unfoldDown.put(m.name(), down);
        if (openName != null && !openName.equals(m.name())
                && unfold.get(openName) != null && unfold.get(openName).get() > 0.002f) {
            unfoldOut.add(openName);
        }
        Spring spring = unfold.computeIfAbsent(m.name(), k -> new Spring(0f, 165f, 21f));
        spring.snap(0f);
        openName = m.name();
        scrollIntoView(m);
    }

    /** Scrolls the column of an open module so its row and the settings under (or over) it stay in view. */
    private void scrollIntoView(Module m) {
        for (Panel pn : panels) {
            if (pn.search || pn.cat != m.category()) {
                continue;
            }
            List<Setting<?>> list = visibleSettings(m);
            boolean down = unfoldDown.getOrDefault(m.name(), Boolean.TRUE);
            float top = 0f;
            for (Module row : pn.list) {
                if (row.name().equals(m.name())) {
                    break;
                }
                top += ROW_H;
            }
            float sheet = sheetHeight(list, pn.w - 30f);
            float bottom = down ? top + ROW_H + sheet : top + ROW_H;
            float view = Math.max(60f, pn.h - HEAD_H - 10f);
            float scroll = pn.scrollTarget;
            if (down) {
                if (top < scroll) {
                    scroll = top;
                } else if (bottom > scroll + view) {
                    scroll = bottom - top > view ? top : bottom - view;
                }
            } else {
                float sheetTop = bottom - sheet;
                if (sheetTop < scroll) {
                    scroll = Math.max(0f, sheetTop);
                } else if (top + ROW_H > scroll + view) {
                    scroll = top + ROW_H - view;
                }
            }
            pn.scrollTarget = Math.max(0f, scroll);
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (closingRequested) {
            return true;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        lastMx = mx;
        lastMy = my;
        int button = click.button();
        Sounds.userInput();
        caretTime = 0f;
        promptCaret = 0f;

        // ---- 1. modals
        if (modal == Modal.BIND) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                for (int i = modalHits.size() - 1; i >= 0; i--) {
                    Hit h = modalHits.get(i);
                    if (inside(mx, my, h.x, h.y, h.w, h.h) && h.action != null) {
                        h.action.run();
                        return true;
                    }
                }
                say(t("The left button is busy — pick another one"), Theme.WARN);
                return true;
            }
            assignBind(BindSetting.mouseCode(button));
            return true;
        }
        if (modal == Modal.PICKER) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                if (inside(mx, my, pickSvX, pickSvY, pickSvW, pickSvH)) {
                    pickDrag = 1;
                    pickFromPointer(mx, my);
                    return true;
                }
                if (inside(mx, my, pickHueX, pickHueY - 4f, pickHueW, pickHueH + 8f)) {
                    pickDrag = 2;
                    pickFromPointer(mx, my);
                    return true;
                }
                if (pickAlphaOn && inside(mx, my, pickAlphaX, pickAlphaY - 4f, pickAlphaW, pickAlphaH + 8f)) {
                    pickDrag = 3;
                    pickFromPointer(mx, my);
                    return true;
                }
                for (int i = modalHits.size() - 1; i >= 0; i--) {
                    Hit h = modalHits.get(i);
                    if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                        if (h.action != null) {
                            h.action.run();
                        }
                        return true;
                    }
                }
            }
            return true;
        }
        if (modal != Modal.NONE) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                for (int i = modalHits.size() - 1; i >= 0; i--) {
                    Hit h = modalHits.get(i);
                    if (inside(mx, my, h.x, h.y, h.w, h.h) && h.action != null) {
                        h.action.run();
                        return true;
                    }
                }
                if (modal == Modal.PAGES && page == Page.ACCOUNTS) {
                    if (accounts.mouseClicked(mx, my, button)) {
                        return true;
                    }
                }
                if (!inside(mx, my, modalX, modalY, modalW, modalH)) {
                    closeModal();
                }
            }
            return true;
        }

        // ---- 2. a context menu floats above everything
        if (menuOpen()) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT || button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                for (int i = menuHits.size() - 1; i >= 0; i--) {
                    Hit h = menuHits.get(i);
                    if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                        h.action.run();
                        return true;
                    }
                }
                boolean inMenu = inside(mx, my, menuX, menuY, menuW, menuH);
                closeMenu();
                if (inMenu || button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    return true;
                }
            }
        }

        // ---- 3. the right button: module menu on a row, folder menu on a title bar
        if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
            Module row = rowAt(mx, my);
            if (row != null) {
                moduleMenu(row, mx, my);
                return true;
            }
            Panel pn = panelAt(mx, my);
            if (pn != null && !pn.search) {
                folderMenu(pn.cat, mx, my);
            }
            return true;
        }

        // ---- 4. other mouse buttons: a module bound to this button toggles inside the frame
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            toggleByMouseBind(button);
            return true;
        }

        // ---- 5. the columns, topmost hit first
        for (int i = hits.size() - 1; i >= 0; i--) {
            Hit h = hits.get(i);
            if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                if (h.action instanceof RowHit row) {
                    clickRow(row.module);
                    return true;
                }
                if (h.action != null) {
                    h.action.run();
                    return true;
                }
            }
        }

        // ---- 6. empty space: drops the search focus
        if (searchFocused) {
            searchFocused = false;
            return true;
        }
        return false;
    }

    private void pickFromPointer(float mx, float my) {
        if (pickDrag == 1) {
            pickSat = clamp((mx - pickSvX) / Math.max(1f, pickSvW), 0f, 1f);
            pickVal = 1f - clamp((my - pickSvY) / Math.max(1f, pickSvH), 0f, 1f);
        } else if (pickDrag == 2) {
            float r = pickHueH * 0.5f;
            pickHue = clamp((mx - pickHueX - r) / Math.max(1f, pickHueW - pickHueH), 0f, 0.9999f);
        } else if (pickDrag == 3) {
            float r = pickAlphaH * 0.5f;
            pickAlpha = clamp((mx - pickAlphaX - r) / Math.max(1f, pickAlphaW - pickAlphaH), 0f, 1f);
        } else {
            return;
        }
        applyPick();
    }

    private void toggleByMouseBind(int button) {
        int code = BindSetting.mouseCode(button);
        for (Module m : ModuleManager.all()) {
            if (m.isSettingsOnly() || m.bind() == null) {
                continue;
            }
            if (m.bind().key() == code) {
                toggleModule(m, !m.isEnabled());
                say(m.name() + " — " + (m.isEnabled() ? t("on") : t("off")),
                        m.isEnabled() ? Theme.accent : Theme.TEXT_DIM);
                return;
            }
        }
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        lastMx = mx;
        lastMy = my;
        if (dragSlider != null) {
            applySlider(dragSlider, mx);
            return true;
        }
        if (dragPanel != null) {
            if (!panelMoved && (Math.abs(mx - dragStartX) > 3f || Math.abs(my - dragStartY) > 3f)) {
                panelMoved = true;
            }
            if (panelMoved) {
                dragPanel.custom = true;
                dragPanel.x = clamp(mx - dragGrabX, 4f, Math.max(4f, screenW - dragPanel.w - 4f));
                dragPanel.y = clamp(my - dragGrabY, 8f, Math.max(8f, screenH - HEAD_H - 6f));
            }
            return true;
        }
        if (modal == Modal.PICKER && pickDrag != 0) {
            pickFromPointer(mx, my);
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        dragSlider = null;
        pickDrag = 0;
        endDrag();
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        float mx = AquaRenderer.fromGuiScaled(mouseX);
        float my = AquaRenderer.fromGuiScaled(mouseY);
        lastMx = mx;
        lastMy = my;
        float delta = (float) verticalAmount * SCROLL_STEP;
        Sounds.userInput();

        if (modal != Modal.NONE) {
            if (modal == Modal.PAGES) {
                if (page == Page.ACCOUNTS && accounts.mouseScrolled(mx, my, verticalAmount)) {
                    return true;
                }
                modalScroll = clamp(modalScroll - delta, 0f, modalScrollMax);
            }
            return true;
        }
        if (menuOpen()) {
            return true;
        }
        Panel pn = panelAt(mx, my);
        if (pn != null) {
            if (pn.scrollMax > 0.5f) {
                pn.scrollTarget = clamp(pn.scrollTarget - delta, 0f, pn.scrollMax);
                return true;
            }
            return true;
        }
        // outside the columns the wheel walks the open module along its column
        if (openName != null) {
            walkOpen(verticalAmount > 0 ? -1 : 1);
            return true;
        }
        return false;
    }

    /** Moves the open module to the next or previous one in the same column. */
    private void walkOpen(int dir) {
        buildPanels();
        Module open = openModule();
        if (open == null) {
            return;
        }
        Panel pn = null;
        for (Panel p : panels) {
            if (!p.search && p.cat == open.category()) {
                pn = p;
                break;
            }
        }
        if (pn == null || pn.list.isEmpty()) {
            return;
        }
        int idx = pn.list.indexOf(open);
        int next = ((idx + dir) % pn.list.size() + pn.list.size()) % pn.list.size();
        cycleOpen(pn.list.get(next));
    }

    /** Left/Right walk the columns: the open module moves to the next column, same row. */
    private void cyclePanel(int dir) {
        buildPanels();
        List<Panel> cats = new ArrayList<>();
        for (Panel p : panels) {
            if (!p.search) {
                cats.add(p);
            }
        }
        if (cats.isEmpty()) {
            return;
        }
        Module open = openModule();
        int index = 0;
        int row = 0;
        if (open != null) {
            Panel here = panelOf(open);
            index = here == null ? 0 : Math.max(0, cats.indexOf(here)) + dir;
            row = Math.max(0, here == null ? 0 : here.list.indexOf(open));
        }
        index = ((index % cats.size()) + cats.size()) % cats.size();
        for (int step = 0; step < cats.size(); step++) {
            Panel target = cats.get(((index % cats.size()) + cats.size()) % cats.size());
            if (!target.list.isEmpty()) {
                Module m = target.list.get(Math.min(row, target.list.size() - 1));
                cycleOpen(m);
                return;
            }
            index += dir;
        }
    }

    private Panel panelOf(Module m) {
        for (Panel p : panels) {
            if (!p.search && p.cat == m.category()) {
                return p;
            }
        }
        return null;
    }

    // ---------------------------------------------------------------- input: keyboard

    /** Shift is held: right now the modifier keys are read straight from the window. */
    private static boolean shiftDown() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null) {
            return false;
        }
        long w = mc.getWindow().getHandle();
        return GLFW.glfwGetKey(w, GLFW.GLFW_KEY_LEFT_SHIFT) == GLFW.GLFW_PRESS
                || GLFW.glfwGetKey(w, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
    }

    private static boolean isModifierKey(int key) {
        return key == GLFW.GLFW_KEY_LEFT_SHIFT || key == GLFW.GLFW_KEY_RIGHT_SHIFT
                || key == GLFW.GLFW_KEY_LEFT_CONTROL || key == GLFW.GLFW_KEY_RIGHT_CONTROL
                || key == GLFW.GLFW_KEY_LEFT_ALT || key == GLFW.GLFW_KEY_RIGHT_ALT
                || key == GLFW.GLFW_KEY_LEFT_SUPER || key == GLFW.GLFW_KEY_RIGHT_SUPER;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (closingRequested) {
            return true;
        }
        int key = input.key();
        boolean ctrl = input.hasCtrl();
        Sounds.userInput();
        promptCaret = 0f;

        // ---- 1. bind capture
        if (modal == Modal.BIND) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                closeModal();
            } else if (key >= 0 && !isModifierKey(key)) {
                assignBind(key);
            }
            return true;
        }

        // ---- 2. modals
        if (modal != Modal.NONE) {
            if (modal == Modal.PAGES && page == Page.ACCOUNTS && accounts.keyPressed(key, ctrl)) {
                return true;
            }
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                closeModal();
                return true;
            }
            if (modal == Modal.PROMPT || modal == Modal.STRING) {
                if (key == GLFW.GLFW_KEY_BACKSPACE) {
                    if (ctrl) {
                        promptInput.setLength(0);
                    } else if (promptInput.length() > 0) {
                        promptInput.setLength(promptInput.offsetByCodePoints(promptInput.length(), -1));
                    }
                    promptError = "";
                    return true;
                }
                if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                    submitPrompt();
                    return true;
                }
                if (key == GLFW.GLFW_KEY_V && ctrl) {
                    appendPrompt(clipboard());
                    return true;
                }
                return true;
            }
            if (modal == Modal.PAGES) {
                if (key == GLFW.GLFW_KEY_PAGE_UP || key == GLFW.GLFW_KEY_PAGE_DOWN) {
                    modalScroll = clamp(modalScroll
                            + (key == GLFW.GLFW_KEY_PAGE_UP ? -bodyH * 0.8f : bodyH * 0.8f), 0f, modalScrollMax);
                }
            }
            return true;
        }

        // ---- 3. Esc unwinds the layers, then closes the screen
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (escape()) {
                return true;
            }
            close();
            return true;
        }
        if (key == GLFW.GLFW_KEY_F && ctrl) {
            searchFocused = true;
            caretTime = 0f;
            return true;
        }

        buildPanels();

        // ---- 4. the search field
        if (searchFocused) {
            if (key == GLFW.GLFW_KEY_BACKSPACE) {
                if (ctrl) {
                    query.setLength(0);
                } else if (query.length() > 0) {
                    query.setLength(query.offsetByCodePoints(query.length(), -1));
                }
                return true;
            }
            if (key == GLFW.GLFW_KEY_V && ctrl) {
                appendQuery(clipboard());
                return true;
            }
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                Panel search = null;
                for (Panel p : panels) {
                    if (p.search) {
                        search = p;
                    }
                }
                if (search != null && !search.list.isEmpty()) {
                    toggleOpen(search.list.get(0));
                }
                return true;
            }
            if (key == GLFW.GLFW_KEY_TAB) {
                searchFocused = false;
                return true;
            }
            if (key != GLFW.GLFW_KEY_DOWN && key != GLFW.GLFW_KEY_UP) {
                return true;
            }
            searchFocused = false;
        }

        // ---- 5. slash focuses the search, arrows and Tab walk the columns
        if (key == GLFW.GLFW_KEY_SLASH) {
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        if (key == GLFW.GLFW_KEY_TAB) {
            cyclePanel(shiftDown() ? -1 : 1);
            return true;
        }
        if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_DOWN) {
            walkOpen(key == GLFW.GLFW_KEY_DOWN ? 1 : -1);
            return true;
        }
        if (key == GLFW.GLFW_KEY_RIGHT) {
            cyclePanel(1);
            return true;
        }
        if (key == GLFW.GLFW_KEY_LEFT) {
            cyclePanel(-1);
            return true;
        }
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            Module m = openModule();
            if (m == null) {
                cyclePanel(1);
                m = openModule();
            }
            if (m != null) {
                toggleModule(m, !m.isEnabled());
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_SPACE) {
            // space folds the open module away, or opens the first one of the column
            Module m = openModule();
            if (m == null) {
                cyclePanel(1);
                m = openModule();
            }
            if (m != null) {
                toggleOpen(m);
            }
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (!input.isValidChar()) {
            return false;
        }
        String text = input.asString();
        if (modal == Modal.PROMPT || modal == Modal.STRING) {
            appendPrompt(text);
            return true;
        }
        if (modal != Modal.NONE) {
            if (modal == Modal.PAGES && page == Page.ACCOUNTS) {
                return accounts.charTyped(text);
            }
            return false;
        }
        if (text.isEmpty()) {
            return false;
        }
        if (!searchFocused) {
            searchFocused = true;
            caretTime = 0f;
        }
        appendQuery(text);
        return true;
    }

    private String clipboard() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc == null || mc.keyboard == null ? "" : mc.keyboard.getClipboard();
    }

    private void appendQuery(String text) {
        for (int i = 0; i < text.length() && query.length() < 32; ) {
            int cp = text.codePointAt(i);
            if (cp >= 32) {
                query.appendCodePoint(cp);
            }
            i += Character.charCount(cp);
        }
        caretTime = 0f;
        // a new search starts with the columns folded, so every one of them shows its matches at once
        foldSheet();
        closeMenu();
    }

    private void appendPrompt(String text) {
        int limit = 48;
        for (int i = 0; i < text.length() && promptInput.length() < limit; ) {
            int cp = text.codePointAt(i);
            if (cp >= 32) {
                promptInput.appendCodePoint(cp);
            }
            i += Character.charCount(cp);
        }
        promptCaret = 0f;
        promptError = "";
    }
}
