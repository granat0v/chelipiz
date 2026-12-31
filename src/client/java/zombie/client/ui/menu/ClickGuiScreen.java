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
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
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
import java.util.List;
import java.util.Locale;
import java.util.Properties;

/**
 * ClickGui «Папки» — the folder design, ported from the prototype in {@code process/clickgui}.
 * <p>
 * A wide window (660×504 on the 960×540 logical screen) with the Zombie wordmark, a search field
 * and the gear; folder tabs for the categories, then three columns of module cards. A click on a
 * card pops its settings beside the window on the side of the card — the window gives the panel
 * its width and slides the other way, so the pair stays centred together. Double-click toggles
 * the module, the right button opens the module menu (bind, reset, on/off, hide from the folder).
 * The gear opens the pages modal: Interface (menu/HUD material, command prefix, the opening key),
 * Themes, Configs, Accounts (the shared {@link AccountsView}) and Keys.
 * <p>
 * The screen is a {@link UiLayer}: {@code AquaRenderer} draws it over the vanilla frame, and
 * input arrives in {@link #mouseClicked}, {@link #keyPressed} and {@link #charTyped}. Esc always
 * unwinds the topmost layer first: a prompt, the menu, the settings panel, the search — and only
 * then closes the ClickGui.
 */
public final class ClickGuiScreen extends Screen implements UiLayer {
    // ---------------------------------------------------------------- geometry (logical units)

    private static final float DESIGN_W = 960f;
    private static final float DESIGN_H = 540f;
    /*
     * Panels are placed from the screen size every frame (buildPanels), so the only fixed numbers
     * left are their widths, the sizes of the pieces and the heights of the modal pages.
     */
    private static final float PANEL_W = 164f;
    private static final float SEARCH_W = 132f;
    private static final float PANEL_HEAD = 26f;
    private static final float PANEL_ROW = 20f;
    private static final float SEARCH_FIELD_H = 21f;
    /** Top of the columns on a 540 tall logical screen; the hint pill floats above them. */
    private static final float PANEL_TOP = 24f;
    private static final float PANEL_TITLE = 12.5f;
    private static final float PANEL_NAME = 11.5f;
    /** How long the panels take to burn away when the window opens, seconds. */
    private static final float BURN_TIME = 0.62f;
    /** How long the columns take to fold away before the screen closes, seconds. */
    private static final float CLOSE_TIME = 0.42f;
    /** How far the panels drift with the pointer, logical units. */
    private static final float PARALLAX = 3.6f;
    /** Corner radius of the columns and of the modal pages. */
    private static final float PANEL_RADIUS = 12f;

    // pieces shared with the pages modal and the context menu
    private static final float BTN_H = 28f;
    private static final float SMALL_BTN_H = 24f;
    private static final float ICON_BTN = 24f;
    private static final float ROW_H = 46f;
    private static final float METER_H = 32f;
    private static final float CHIP_H = 24f;
    private static final float KEYCAP_H = 18f;
    private static final float MODAL_W = 540f;
    private static final float MODAL_H = 432f;
    private static final float MENU_MIN_W = 176f;
    private static final float MENU_ITEM_H = 28f;

    private static final float NAME_SIZE = 13f;
    private static final float DESC_SIZE = 11f;
    private static final float META_SIZE = 10f;
    private static final float BRAND_SIZE = 15f;
    private static final float TITLE_SIZE = 15f;
    private static final float BODY_SIZE = 12f;
    private static final float SMALL_SIZE = 11f;
    private static final float ROW_NAME_SIZE = 12.5f;
    private static final float ROW_SUB_SIZE = 10.5f;
    private static final float POP_NAME_SIZE = 15f;
    private static final float METER_NAME_SIZE = 12f;
    private static final float KEYCAP_SIZE = 9.5f;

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

    /**
     * One column of the ClickGUI: a title bar, an optional header strip, and its module rows.
     * The geometry is refreshed on every render pass, so hit boxes always match what is on screen.
     */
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
        float scrollMax;
        float bodyY;
        float bodyH;
        /** Burn-in of the column when the window opens: 0 = covered by the theme sheet, 1 = gone. */
        float reveal = 1f;
        boolean revealArmed;
        /** Fade of the whole column, used while the screen closes. */
        float out = 1f;
        List<Module> list = new ArrayList<>();

        Panel(String title, int icon, Category cat) {
            this.title = title;
            this.icon = icon;
            this.cat = cat;
            this.w = cat == null ? SEARCH_W : PANEL_W;
            this.h = PANEL_HEAD + PANEL_ROW * 6f;
        }
    }

    private enum Modal {NONE, PAGES, BIND, PICKER, PROMPT, STRING}

    private enum Page {IFACE, THEMES, AMBIENCE, CONFIGS, ACCOUNTS, KEYS}

    private enum PromptKind {NEW_CONFIG, RENAME_CONFIG}

    // ---------------------------------------------------------------- persisted UI memory

    /**
     * Tiny persisted memory of the ClickGui so the open settings panel survives closing the screen
     * and a module hidden from a folder stays hidden: {@code config/zombie/clickgui.properties}.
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

    private final StringBuilder query = new StringBuilder();
    private boolean searchFocused;
    private float caretTime;

    private String openName;
    /** Module under the pointer on the grid: feeds the description line above the window. */
    private Module hoverModule;
    /** A setting under the pointer (popup or the pages modal): its description wins over the card. */
    private String hoverSetting;
    /** Name of the setting whose description is on the hint line. */
    private String hoverSettingLabel = "";
    /** Hover description line: the text on screen and its fade. */
    private String hoverHint = "";
    private float hoverHintX;
    private final Anim hoverHintAnim = new Anim(0f, 13f);
    private float modalScroll;
    private float modalScrollMax;
    private float wheelCooldown;

    private final Anim windowIn = new Anim(0f, 12f);
    /** Pointer position in logical units, for the parallax sway of the columns. */
    private float parallaxX;
    private float parallaxY;
    /** 0 = the screen is open, 1 = its panels have folded away and it is about to close. */
    private float closing;
    /** Set on the first close(): the columns fold away before the screen actually goes. */
    private boolean closingRequested;
    private boolean closeCommitted;
    /** Seconds since the window started to open: drives the per-column burn-in. */
    private float burnClock;
    /** Fade of the settings page body when the page changes. */
    private final Anim pageIn = new Anim(0f, 16f);
    /** Ambience page: which layers are unfolded, and their unfold progress. */
    private final java.util.Set<Integer> ambienceOpen = new java.util.HashSet<>();
    private final java.util.Map<Integer, Anim> ambienceUnfold = new java.util.HashMap<>();
    /** Per-module unfold of the settings block and the direction it grows in (true = downward). */
    private final java.util.Map<String, Anim> unfold = new java.util.HashMap<>();
    /** Modules whose settings sheet is folding back after being closed. */
    private final java.util.Set<String> unfoldOut = new java.util.HashSet<>();
    private final java.util.Map<String, Boolean> unfoldDown = new java.util.HashMap<>();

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

    // hit boxes of the frame drawn this pass; input is dispatched against them
    private final List<Hit> hits = new ArrayList<>();
    private final List<Hit> modalHits = new ArrayList<>();
    private final List<Hit> menuHits = new ArrayList<>();

    private List<Panel> panels = new ArrayList<>();
    private Panel dragPanel;
    private float dragGrabX;
    private float dragGrabY;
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
            // closing is animated: the columns fold away under the cover sheet and only then
            // does the screen go, so every later call just lets the animation run on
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

    @Override
    public void renderBackdrop(Canvas c, float deltaSeconds) {
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        float enter = Easing.outCubic(windowIn.get());
        float leave = 1f - Easing.outCubic(closing);
        c.fill(Shape.rect(0f, 0f, w, h), Colors.alpha(scrimColor(), 0.5f * enter * leave));
    }

    /**
     * The surface of a column: the client material picked in the settings (liquid glass with a
     * refracting bevel, plain backdrop blur, or a solid tint when both are off), the same one the
     * modals and the HUD use, finished with the theme shadow and a hairline rim.
     */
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
        return PANEL_TOP + Math.max(0f, screenH - 620f) * 0.4f;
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

    /** Modules of the folder that were hidden from it through the module menu. */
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
            float w = Fonts.TEXT_BOLD.width(item.label, BODY_SIZE) + 28f;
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
        modal = Modal.NONE;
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

    /** The rows of a panel: a category's modules, or every match when searching. */
    private List<Module> listed(Category cat) {
        String q = query.toString().trim().toLowerCase(Locale.ROOT);
        List<Module> out = new ArrayList<>();
        if (cat == null) {
            // the search panel shows matches from every category
            for (Module m : ModuleManager.all()) {
                if (!m.isSettingsOnly() && shown(m) && inFolder(m) && hit(m, q)) {
                    out.add(m);
                }
            }
            out.sort((a, b) -> {
                int c = Integer.compare(a.name().length(), b.name().length());
                return c != 0 ? c : a.name().compareToIgnoreCase(b.name());
            });
            return out;
        }
        for (Module m : folderModules(cat)) {
            if (hit(m, q)) {
                out.add(m);
            }
        }
        // rows are stacked like a ragged shelf: short names on top, longer ones below, and a
        // column reads as a quiet staircase instead of a wall of equal bars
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

    // ---------------------------------------------------------------- frame render

    @Override
    public void renderUi(Canvas c, float mx, float my, float deltaSeconds) {
        dt = Math.min(Math.max(deltaSeconds, 0f), 0.05f);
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

        burnClock += dt;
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
            // the panels stay visible under the scrim but take no input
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
    }

    /** A soft theme-tinted vignette over the whole frame, so the columns sit in a pool of light. */
    private void enterVignette(Canvas c, float enter) {
        float a = 0.22f * enter * (1f - closing);
        if (a <= 0.004f) {
            return;
        }
        c.vignette(0f, 0f, screenW, screenH, Colors.alpha(0xFF000000, a));
    }

    /**
     * One line of help above the whole screen: the description of the hovered module or setting,
     * the search summary, or the description of the module that is open. It fades in fast, drains
     * to a faint grey and fades out when there is nothing to say.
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
            hoverHint = Fonts.TEXT.trim(want, SMALL_SIZE, Math.max(80f, screenW - 40f));
            hoverHintAnim.snap(0f);
        }
        float k = Easing.outCubic(hoverHintAnim.update(dt, want.isEmpty() ? 0f : 1f));
        if (k <= 0.004f || hoverHint.isEmpty()) {
            return;
        }
        float cy = 13f - 3f * (1f - k);
        hoverHintX = screenW * 0.5f;
        // the hint is just the line of text: no chip, no plate, no shadow under it
        c.pushAlpha(k * (1f - closing));
        c.textCentered(Fonts.TEXT, hoverHint, hoverHintX, cy, SMALL_SIZE,
                Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, k));
        c.popAlpha();
    }

    // ---------------------------------------------------------------- panels

    /**
     * The columns: one panel per category plus the search panel. Placement is derived from the
     * screen size every frame — the columns spread evenly, the search panel goes first and can be
     * dragged by its title bar — so no window size leaves a panel off screen.
     */
    private void buildPanels() {
        if (panels.isEmpty()) {
            Panel search = new Panel(t("Search"), Icons.SEARCH, null);
            search.search = true;
            panels.add(search);
            for (Category cat : Category.values()) {
                Panel pn = new Panel(cat.title(), cat.icon(), cat);
                pn.list = listed(cat);
                panels.add(pn);
            }
        }
        Panel search = null;
        List<Panel> cats = new ArrayList<>();
        for (Panel pn : panels) {
            if (pn.search) {
                search = pn;
            } else {
                cats.add(pn);
            }
        }
        if (search == null) {
            return;
        }
        for (Panel pn : cats) {
            pn.list = listed(pn.cat);
        }
        search.list = listed(null);

        // the columns spread evenly across the screen, leaving the search panel room on the left
        float maxW = Math.max(60f, screenW - 16f - SEARCH_W);
        float width = Math.min(PANEL_W, maxW / Math.max(1, cats.size()));
        float catsW = width * cats.size();
        float step = Math.max(0f, (screenW - SEARCH_W - catsW) / (cats.size() + 2));

        float top = panelTop();
        float depth = 0f;
        if (search.custom) {
            search.x = clamp(search.x, 4f, Math.max(4f, screenW - search.w - 4f));
        } else {
            search.w = SEARCH_W;
            search.x = step + parallaxX * (1f - depth);
        }
        search.y = top + parallaxY * (1f - depth);
        float x = step + SEARCH_W + step;
        for (int i = 0; i < cats.size(); i++) {
            Panel pn = cats.get(i);
            pn.w = width;
            depth = cats.size() <= 1 ? 0f : (float) i / (cats.size() - 1f) - 0.5f;
            if (pn != dragPanel) {
                if (pn.custom) {
                    pn.x = clamp(pn.x, 4f, Math.max(4f, screenW - pn.w - 4f));
                    pn.y = clamp(pn.y, PANEL_TOP - 6f, Math.max(PANEL_TOP, screenH - 60f));
                } else {
                    // the columns further from the middle sway a little more: a shallow depth cue
                    pn.x = x + parallaxX * (1f + depth * 1.7f);
                    pn.y = top + parallaxY * (1f + depth * 1.4f);
                }
            }
            x += pn.w + step;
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
        // very same front sweeps back the other way and consumes the column, so the menu leaves
        // the screen by burning shut rather than by being cut off
        for (int i = 0; i < panels.size(); i++) {
            Panel pn = panels.get(i);
            if (closingRequested) {
                // the reverse burn: the ember front runs back the other way (progress 1 -> 0)
                // and the sheet it leaves behind covers the column, so the column is eaten shut
                float back = closeBurnOf(i);
                if (back > 0f && back < 1f) {
                    burnSheet(c, pn, burnSheetColor(), 1f - back, 0.85f, reverseDir(sheetDir(pn, i)));
                }
                continue;
            }
            float reveal = revealOf(pn, i);
            if (reveal > 0f && reveal < 1f) {
                burnSheet(c, pn, burnSheetColor(), reveal, 1f, sheetDir(pn, i));
            }
        }
    }

    /** Closing burn of a column: 0 = nothing yet, 1 = the sheet has swallowed it whole. */
    private float closeBurnOf(int index) {
        float delay = index * 0.035f;
        float local = clamp((closing - delay) / Math.max(0.05f, 1f - delay), 0f, 1f);
        return Easing.inOutCubic(local);
    }

    /** Direction of the burn of a column: the left ones sweep right, the right ones sweep left. */
    private static int sheetDir(Panel pn, int index) {
        return index == 0 ? 0 : (index % 2 == 0 ? 1 : 0);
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
        float delay = index * 0.06f;
        float local = clamp((burnClock - delay) / BURN_TIME, 0f, 1f);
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
        Shape sheet = Shape.rect(pn.x, pn.y, pn.w, pn.h, PANEL_RADIUS);
        c.burn(sheet, sheetColor, Theme.accent, clamp(progress, 0f, 1f), clamp(heat, 0f, 1f), dir);
    }

    /** The colour of the burning cover sheet: the theme panel colour, a step lighter than the panel. */
    private static int burnSheetColor() {
        return Colors.withAlpha(Colors.lerp(opaquePanel(), Theme.accent, 0.10f), 0xFF);
    }

    private void drawPanel(Canvas c, Panel pn, float mx, float my) {
        // the column is always drawn in full: while the screen closes the reverse burn sheet
        // (drawn in drawPanels over the finished column) consumes it, exactly like the reveal
        if (pn.search) {
            drawSearchPanel(c, pn, mx, my);
        } else {
            drawCategoryPanel(c, pn, mx, my);
        }
    }

    private void drawSearchPanel(Canvas c, Panel pn, float mx, float my) {
        float rowsY = pn.y + PANEL_HEAD + 5f + SEARCH_FIELD_H + 6f;
        boolean blank = query.toString().trim().isEmpty();
        pn.h = Math.min(rowsY - pn.y + (blank ? 0 : Math.max(1, pn.list.size())) * PANEL_ROW + 8f,
                Math.max(90f, screenH - pn.y - 10f));
        Shape box = Shape.rect(pn.x, pn.y, pn.w, pn.h, PANEL_RADIUS);
        panelSurface(c, box, 20f);
        c.pushClip(pn.x, pn.y, pn.w, pn.h);
        drawPanelHead(c, pn, mx, my);
        // the field
        float fy = pn.y + PANEL_HEAD + 5f;
        Shape field = Shape.rect(pn.x + 7f, fy, pn.w - 14f, SEARCH_FIELD_H, 7f);
        c.fill(field, Colors.alpha(Theme.TEXT, 0.05f));
        c.stroke(field, 0.9f, searchFocused ? Colors.alpha(Theme.accent, 0.65f)
                : Colors.alpha(Theme.TEXT, 0.10f));
        float iconX = field.x() + 10f;
        c.icon(Icons.SEARCH, iconX, fy + SEARCH_FIELD_H * 0.5f, 8.5f,
                searchFocused ? Theme.accent : Theme.TEXT_FAINT);
        String text = query.toString();
        float tx = iconX + 9f;
        c.pushClip(iconX + 7f, fy, field.width() - 26f, SEARCH_FIELD_H);
        if (text.isEmpty()) {
            c.text(Fonts.TEXT, t("Search..."), tx, fy + SEARCH_FIELD_H * 0.5f, SMALL_SIZE, Theme.TEXT_FAINT);
        }
        float adv = c.text(Fonts.TEXT, text, tx, fy + SEARCH_FIELD_H * 0.5f, SMALL_SIZE, Theme.TEXT);
        if (searchFocused && (caretTime % 1f) < 0.55f) {
            c.rect(tx + adv + 1f, fy + SEARCH_FIELD_H * 0.5f - 5f, 1f, 10f, 0.5f, Theme.accent);
        }
        c.popClip();
        if (inside(mx, my, field.x(), fy, field.width(), SEARCH_FIELD_H) && modal == Modal.NONE && !menuOpen()) {
            cursor = StandardCursors.IBEAM;
        }
        hits.add(new Hit(field.x(), fy, field.width(), SEARCH_FIELD_H, () -> {
            searchFocused = true;
            caretTime = 0f;
        }));
        pn.bodyY = rowsY;
        pn.bodyH = Math.max(0f, pn.y + pn.h - rowsY - 4f);
        if (!blank) {
            c.pushClip(pn.x, rowsY, pn.w, Math.max(0f, pn.y + pn.h - rowsY));
            if (pn.list.isEmpty()) {
                c.textCentered(Fonts.TEXT, t("Nothing found"), pn.x + pn.w * 0.5f, rowsY + 10f, SMALL_SIZE,
                        Theme.TEXT_FAINT);
            } else {
                drawPanelRows(c, pn, pn.x, rowsY, mx, my, false);
            }
            c.popClip();
        }
        c.popClip();
    }

    /** Starts dragging a column by its title bar. */
    private void beginDrag(Panel pn, float mx, float my) {
        dragPanel = pn;
        dragGrabX = clamp(mx - pn.x, 0f, pn.w);
        dragGrabY = clamp(my - pn.y, 0f, PANEL_HEAD);
        panelMoved = false;
    }

    private void drawPanelHead(Canvas c, Panel pn, float mx, float my) {
        // the head is a calm slab: a touch of the accent over the panel, rounded with the column
        c.fill(Shape.rect(pn.x, pn.y, pn.w, PANEL_HEAD, 0f).radii(PANEL_RADIUS, PANEL_RADIUS, 0f, 0f),
                Colors.lerp(opaquePanel(), Theme.accent, 0.12f));
        float tcy = pn.y + PANEL_HEAD * 0.5f;
        float reserve = pn.cat == Category.CLIENT ? 15f : 0f;
        String title = Fonts.TEXT_BOLD.trim(pn.title, PANEL_TITLE, pn.w - 36f - reserve);
        float tw = Fonts.TEXT_BOLD.width(title, PANEL_TITLE);
        float tx = pn.x + (pn.w - reserve - (tw + 16f)) * 0.5f;
        c.icon(pn.icon, tx + 5f, tcy, 10.5f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, title, tx + 15f, tcy, PANEL_TITLE, Theme.TEXT);
        if (inside(mx, my, pn.x, pn.y, pn.w, PANEL_HEAD) && modal == Modal.NONE && !menuOpen()) {
            cursor = StandardCursors.POINTING_HAND;
        }
        final float hx = pn.x;
        final float hy0 = pn.y;
        hits.add(new Hit(hx, hy0, pn.w, PANEL_HEAD, () -> beginDrag(pn, lastMx, lastMy)));
        if (pn.cat == Category.CLIENT) {
            // the Client column carries the settings pages button on the right of its title
            float gx = pn.x + pn.w - 15f;
            boolean overGear = inside(mx, my, gx - 9f, pn.y, 18f, PANEL_HEAD) && modal == Modal.NONE && !menuOpen();
            if (overGear) {
                c.fill(Shape.rect(gx - 8f, pn.y + 4f, 16f, PANEL_HEAD - 8f, 6f), Colors.alpha(Theme.TEXT, 0.12f));
                cursor = StandardCursors.POINTING_HAND;
            }
            c.icon(Icons.SETTINGS, gx, tcy, 10f, overGear ? Theme.TEXT : Theme.TEXT_DIM);
            hits.add(new Hit(gx - 9f, pn.y, 18f, PANEL_HEAD, () -> openPages(Page.IFACE)));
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
        float required = categoryRequired(pn, open, settings);
        float maxH = panelMaxHeight();
        // a column with nothing to show (an empty search) keeps just its title bar and, when the
        // search is off, one hint line — instead of a tall empty slab
        boolean searching = !query.toString().trim().isEmpty();
        float floor = pn.list.isEmpty()
                ? PANEL_HEAD + (searching ? 8f : PANEL_ROW + 10f)
                : PANEL_HEAD + PANEL_ROW * 2f + 8f;
        pn.h = Math.min(Math.max(required, floor), maxH);
        pn.scrollMax = Math.max(0f, required - pn.h);
        pn.scroll = clamp(pn.scroll, 0f, pn.scrollMax);

        Shape box = Shape.rect(pn.x, pn.y, pn.w, pn.h, PANEL_RADIUS);
        panelSurface(c, box, 20f);
        c.pushClip(pn.x, pn.y, pn.w, pn.h);
        drawPanelHead(c, pn, mx, my);

        // rows, then the settings of the open module under its own row
        float rowsY = pn.y + PANEL_HEAD + 4f;
        pn.bodyY = rowsY;
        pn.bodyH = Math.max(0f, pn.y + pn.h - rowsY - 4f);
        c.pushClip(pn.x, rowsY - 1f, pn.w, Math.max(0f, pn.y + pn.h - rowsY + 1f));
        float cy = rowsY - pn.scroll;
        if (pn.list.isEmpty()) {
            if (query.toString().trim().isEmpty()) {
                c.textCentered(Fonts.TEXT, t("No modules here yet"), pn.x + pn.w * 0.5f, cy + PANEL_ROW, SMALL_SIZE,
                        Theme.TEXT_FAINT);
            }
        } else {
            drawPanelRows(c, pn, pn.x, cy, mx, my, true);
        }
        if (pn.scrollMax > 0.5f) {
            float barH = Math.max(18f, pn.bodyH * (pn.bodyH / (pn.bodyH + pn.scrollMax)));
            float barY = pn.bodyY + (pn.bodyH - barH) * (pn.scroll / pn.scrollMax);
            c.rect(pn.x + pn.w - 4f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, 0.55f));
            // the list dissolves at the bottom instead of being cut by the panel edge
            float fade = 18f;
            c.gradientV(Shape.rect(pn.x + 1f, rowsY + pn.bodyH - fade, pn.w - 2f, fade, 0f),
                    Colors.alpha(opaquePanel(), 0f), Colors.alpha(opaquePanel(), 0.96f));
        }
        c.popClip();
        c.popClip();
    }

    /** Height a panel needs for every row and for the settings of the module that is open in it. */
    private float categoryRequired(Panel pn, Module open, List<Setting<?>> settings) {
        float h = PANEL_HEAD + 4f;
        for (Module m : pn.list) {
            h += PANEL_ROW;
            if (open != null && m.name().equals(open.name()) && settings != null) {
                // a sheet that grows downward takes room in the column flow; one that grows upward
                // hangs over the rows above and takes none
                if (unfoldDown.getOrDefault(m.name(), Boolean.TRUE)) {
                    h += sheetHeight(settings, pn.w - 12f);
                } else {
                    h += 4f;
                }
            }
        }
        if (pn.list.isEmpty() && query.toString().trim().isEmpty()) {
            h += PANEL_ROW + 6f;
        }
        // a sheet that is folding back keeps its room for as long as it is still on screen
        for (Module m : pn.list) {
            if (open != null && m.name().equals(open.name())) {
                continue;
            }
            Anim a = unfold.get(m.name());
            if (a == null || a.get() <= 0.002f) {
                continue;
            }
            float k = Easing.outCubic(a.get());
            if (unfoldDown.getOrDefault(m.name(), Boolean.TRUE)) {
                h += sheetHeight(visibleSettings(m), pn.w - 12f) * k;
            } else {
                // an upward sheet hangs over the rows above and takes no room in the flow
                h += 4f;
            }
        }
        return h;
    }

    private float panelMaxHeight() {
        return Math.max(90f, Math.min(screenH - panelTop() - 10f, screenH * 0.818f));
    }

    /**
     * Rows of a panel. Click toggles the module, the chevron folds its settings out under the row
     * (or above it, when the row sits low in the column, like a sheet unfolding from that edge).
     */
    private void drawPanelRows(Canvas c, Panel pn, float x, float y, float mx, float my, boolean settings) {
        String low = query.toString().trim().toLowerCase(Locale.ROOT);
        float cy = y;
        String open = openName;
        for (Module m : pn.list) {
            boolean onScreen = pn.cat == null || (cy + PANEL_ROW > pn.bodyY && cy < pn.bodyY + pn.bodyH);
            boolean overRow = onScreen && inside(mx, my, x, cy, pn.w, PANEL_ROW) && modal == Modal.NONE && !menuOpen();
            boolean on = m.isEnabled();
            boolean opened = open != null && open.equals(m.name());
            float rowMid = cy + PANEL_ROW * 0.5f;
            // a rounded row slab: the hovered row lifts a little, the open one carries the accent
            if (overRow || opened) {
                Shape slab = Shape.rect(x + 3f, cy + 1f, pn.w - 6f, PANEL_ROW - 2f, 7f);
                c.fill(slab, opened ? Colors.alpha(Theme.accent, 0.16f) : Colors.alpha(Theme.TEXT, 0.055f));
                if (on && opened) {
                    // a small lit bar on the left edge marks a module that is on and open
                    c.rect(x + 4f, cy + 4f, 2f, PANEL_ROW - 8f, 1f, Theme.accent);
                }
            } else if (on) {
                c.rect(x + 4f, cy + 4f, 2f, PANEL_ROW - 8f, 1f, Colors.alpha(Theme.accent, 0.75f));
            }
            String name = Fonts.TEXT.trim(m.name(), PANEL_NAME, Math.max(24f, pn.w - 22f - 18f));
            c.text(on ? Fonts.TEXT_BOLD : Fonts.TEXT, name, x + 10f, rowMid, PANEL_NAME,
                    on || overRow || opened ? Theme.TEXT : Theme.TEXT_DIM);
            if (!settingHit(m, low).isEmpty()) {
                c.textRight(Fonts.MONO, "\u2713", x + pn.w - 9f, rowMid, 8.5f, Theme.accent);
            }
            if (onScreen) {
                hits.add(new Hit(x + 1f, cy, pn.w - 2f, PANEL_ROW, new RowHit(m)));
            }
            // the little chevron: it shows on hover and stays lit while the settings are folded out
            if (settings && pn.cat != null && !visibleSettings(m).isEmpty()) {
                boolean overArrow = overRow && mx >= x + pn.w - 22f && !menuOpen();
                if (overArrow) {
                    c.fill(Shape.rect(x + pn.w - 21f, cy + 2f, 17f, PANEL_ROW - 4f, 6f),
                            Colors.alpha(Theme.TEXT, 0.07f));
                }
                c.icon(Icons.CHEVRON_DOWN, x + pn.w - 12.5f, rowMid, 7.5f, opened ? 3.1415927f : 0f,
                        opened ? Theme.accent : Colors.alpha(Theme.TEXT, overArrow ? 0.55f : 0.28f));
                if (onScreen) {
                    hits.add(new Hit(x + pn.w - 22f, cy, 20f, PANEL_ROW, () -> toggleOpen(m)));
                }
            }
            if (overRow) {
                cursor = StandardCursors.POINTING_HAND;
                hoverModule = m;
            }
            cy += PANEL_ROW;
            if (settings && pn.cat != null && (opened || unfoldingOut(m))) {
                float after = drawOpenSettings(c, pn, m, x, cy, mx, my, settings);
                // only a downward sheet takes room in the flow; one that folds up hangs over the
                // rows above and leaves the cursor where it is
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
     * The settings block of the open module. It unfolds like a sheet of paper: the height grows
     * from the row edge (down for a row near the top, up for a row near the bottom of the column)
     * and the content is clipped and slightly darkened while it spreads.
     */
    private float drawOpenSettings(Canvas c, Panel pn, Module m, float x, float y, float mx, float my,
                                   boolean settings) {
        List<Setting<?>> list = visibleSettings(m);
        List<Hit> sink = new ArrayList<>();
        Anim anim = unfold.computeIfAbsent(m.name(), k -> new Anim(0f, 15f));
        boolean down = unfoldDown.computeIfAbsent(m.name(), k -> true);
        boolean open = m.name().equals(openName);
        float k = Easing.outCubic(anim.update(dt, open ? 1f : 0f));
        if (!open && k <= 0.01f) {
            // the sheet has folded away: forget the animation so the next open starts clean
            unfoldOut.remove(m.name());
            anim.snap(0f);
            return y;
        }
        if (k <= 0.002f) {
            return y;
        }

        // measure the block
        float innerW = pn.w - 12f;
        float blockH = list.isEmpty() ? 16f : 0f;
        if (!list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                blockH += settingHeight(list.get(i), innerW) + (i < list.size() - 1 ? 4f : 0f);
            }
        }
        float full = blockH + 14f;
        float shown = full * k;
        float top;
        float bottom;
        if (down) {
            top = y + 2f;
            bottom = top + shown;
        } else {
            // grows up: the sheet hangs from the row and its lower edge stays put
            bottom = y + 2f;
            top = bottom - shown;
        }

        // an upward sheet hangs over the rows above it, so it carries its own panel
        if (!down) {
            Shape paper = Shape.rect(x + 1f, top, pn.w - 2f, Math.max(0f, bottom - top), 9f);
            c.fill(paper, opaquePanel());
        }
        c.pushClip(x + 1f, top, pn.w - 2f, Math.max(0f, bottom - top));
        float sy = down ? top + 4f : bottom - blockH - 6f;
        if (list.isEmpty()) {
            c.text(Fonts.TEXT, t("This module has no settings."), x + 10f, sy + 8f, 10f, Theme.TEXT_FAINT);
        } else {
            for (Setting<?> s : list) {
                float sh = settingHeight(s, innerW);
                List<Hit> out = (open && sy + sh > pn.bodyY && sy < pn.bodyY + pn.bodyH && k > 0.55f)
                        ? hits : sink;
                drawSetting(c, s, x + 6f, sy, innerW, mx, my, out);
                sy += sh + 4f;
            }
        }
        // the fold line: a faint hairline under the sheet marks where the block ends
        c.rect(x + 8f, down ? bottom - 3f : top + 3f, pn.w - 16f, 1f, 0f, Colors.alpha(Theme.TEXT, 0.07f));
        if (k < 0.999f) {
            // a small shade while the paper is still spreading
            c.fill(Shape.rect(x + 1f, top, pn.w - 2f, Math.max(0f, bottom - top), 0f),
                    Colors.alpha(0xFF000000, 0.18f * (1f - k)));
        }
        c.popClip();
        return down ? bottom + 4f : y;
    }

    /** Full height the settings block of a module needs, including the sheet padding. */
    private float sheetHeight(List<Setting<?>> list, float w) {
        float blockH = list.isEmpty() ? 16f : 0f;
        if (!list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                blockH += settingHeight(list.get(i), w) + (i < list.size() - 1 ? 4f : 0f);
            }
        }
        return blockH + 18f;
    }

    private float settingHeight(Setting<?> s, float w) {
        if (s instanceof MultiSetting multi) {
            int rows = chipRows(multi, w - 20f);
            return 10f + 14f + 8f + rows * CHIP_H + (rows - 1) * 5f + 11f;
        }
        if (s instanceof StringSetting str && str.isEditable()) {
            return 66f;
        }
        if (s instanceof ActionSetting) {
            return METER_H + 4f;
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
            if (Fonts.TEXT.width(rest, size) <= maxW) {
                out.add(rest);
                break;
            }
            int cut = rest.length();
            while (cut > 1 && Fonts.TEXT.width(rest.substring(0, cut), size) > maxW) {
                cut = rest.offsetByCodePoints(cut, -1);
            }
            int space = rest.lastIndexOf(' ', cut);
            if (space > cut / 2) {
                cut = space;
            }
            String piece = rest.substring(0, cut).stripTrailing();
            rest = rest.substring(cut).stripLeading();
            if (line == maxLines - 1 && !rest.isEmpty()) {
                piece = Fonts.TEXT.trim(piece + "\u2026", size, maxW);
            }
            out.add(piece);
        }
        return out;
    }

    private int chipRows(MultiSetting multi, float usable) {
        float x = 0f;
        int rows = 1;
        for (String opt : multi.options()) {
            float cw = Fonts.TEXT.width(ModeSetting.label(opt), SMALL_SIZE) + 18f;
            if (x > 0f && x + cw > usable) {
                rows++;
                x = 0f;
            }
            x += cw + 5f;
        }
        return rows;
    }

    private static int cardSurface() {
        return Theme.DARK ? Colors.lerp(Theme.WELL, Theme.TEXT, 0.075f) : Theme.SURFACE;
    }

    private float drawSettings(Canvas c, List<Setting<?>> list, float x, float y, float w, float mx, float my,
                               List<Hit> out) {
        if (list.isEmpty()) {
            c.icon(Icons.SETTINGS, x + w * 0.5f, y + 14f, 14f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.TEXT, t("This module has no settings."), x + w * 0.5f, y + 34f, SMALL_SIZE,
                    Theme.TEXT_FAINT);
            return 52f;
        }
        float cy = y;
        for (int i = 0; i < list.size(); i++) {
            Setting<?> s = list.get(i);
            drawSetting(c, s, x, cy, w, mx, my, out);
            cy += settingHeight(s, w) + (i < list.size() - 1 ? 5f : 0f);
        }
        return cy - y;
    }

    private void drawSetting(Canvas c, Setting<?> s, float x, float y, float w, float mx, float my, List<Hit> out) {
        // a setting under the pointer explains itself in the line above the window
        String described = s.getDescription();
        if (described != null && !described.isEmpty() && inside(mx, my, x, y, w, settingHeight(s, w))) {
            hoverSetting = described;
        }
        if (inside(mx, my, x, y, w, settingHeight(s, w))) {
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

    private void meterBase(Canvas c, float x, float y, float w, float hover) {
        Shape row = Shape.rect(x, y, w, METER_H, 9f);
        c.fill(row, Colors.lerp(cardSurface(), Theme.TEXT, hover * 0.08f));
        c.stroke(row, 0.8f, hover > 0.5f ? Colors.alpha(Theme.TEXT, 0.16f) : Colors.alpha(Theme.HAIRLINE, 0.85f));
    }

    /** A slim progress fill under a slider row: shows the current position of the value. */
    private void sliderTrack(Canvas c, float x, float y, float w, float k, int accent) {
        float barH = 3f;
        float by = y + METER_H - 5f;
        Shape track = Shape.rect(x + 10f, by, w - 20f, barH, barH * 0.5f);
        c.fill(track, Colors.alpha(Theme.TEXT, 0.08f));
        float fillW = Math.max(barH, (w - 20f) * clamp(k, 0f, 1f));
        if (k > 0.001f) {
            c.fill(Shape.rect(x + 10f, by, fillW, barH, barH * 0.5f), accent);
        }
    }

    private void drawNumber(Canvas c, NumberSetting num, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, METER_H);
        meterBase(c, x, y, w, over ? 1f : 0f);
        float cy = y + METER_H * 0.5f - 1f;
        String value = num.format() + num.suffix();
        float valW = Fonts.MONO.width(value, METER_NAME_SIZE);
        double lo = Math.min(num.min(), num.max());
        double hi = Math.max(num.min(), num.max());
        float k = hi <= lo ? 0f : (float) ((num.get() - lo) / (hi - lo));
        sliderTrack(c, x, y, w, k, over ? Theme.accent : Colors.alpha(Theme.accent, 0.72f));
        c.text(Fonts.TEXT, Fonts.TEXT.trim(num.label(), METER_NAME_SIZE, w - 20f - valW - 10f), x + 10f, cy,
                METER_NAME_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        c.textRight(Fonts.MONO, value, x + w - 10f, cy, METER_NAME_SIZE, Theme.TEXT);
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        final float sx = x;
        final float sw = w;
        out.add(new Hit(x, y, w, METER_H, () -> {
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
        meterBase(c, x, y, w, over ? 1f : 0f);
        if (on) {
            c.fill(Shape.rect(x, y, w, METER_H, 9f), Colors.alpha(Theme.accent, 0.10f));
            c.stroke(Shape.rect(x, y, w, METER_H, 9f), 0.8f, Colors.alpha(Theme.accent, 0.28f));
        }
        float cy = y + METER_H * 0.5f;
        float swW = 28f, swH = 15f;
        float swX = x + w - 10f - swW;
        Shape track = Shape.rect(swX, cy - swH * 0.5f, swW, swH, swH * 0.5f);
        c.fill(track, on ? Colors.alpha(Theme.accent, 0.9f) : Colors.alpha(Theme.TEXT, 0.12f));
        float k = 11.5f;
        float kx = on ? swX + swW - k - 1.75f : swX + 1.75f;
        c.circle(kx + k * 0.5f, cy, k * 0.5f, on ? Theme.ON_ACCENT : Theme.KNOB_OFF);
        c.text(Fonts.TEXT, Fonts.TEXT.trim(bool.label(), METER_NAME_SIZE, w - 20f - swW - 8f), x + 10f, cy,
                METER_NAME_SIZE, on || over ? Theme.TEXT : Theme.TEXT_DIM);
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, METER_H, bool::toggle));
    }

    private void drawMode(Canvas c, ModeSetting mode, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, METER_H);
        meterBase(c, x, y, w, over ? 1f : 0f);
        int count = mode.modes().size();
        float cy = y + METER_H * 0.5f;
        String value = ModeSetting.label(mode.get());
        float valW = Fonts.TEXT_BOLD.width(value, METER_NAME_SIZE) + 22f;
        c.text(Fonts.TEXT, Fonts.TEXT.trim(mode.label(), METER_NAME_SIZE, w - 20f - valW - 12f), x + 10f, cy,
                METER_NAME_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        c.textRight(Fonts.TEXT_BOLD, value, x + w - 22f, cy, METER_NAME_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        c.icon(Icons.CHEVRON_DOWN, x + w - 13f, cy, 7f, over ? Theme.accent : Colors.alpha(Theme.TEXT, 0.35f));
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
        float h = settingHeight(multi, w);
        Shape row = Shape.rect(x, y, w, h, 9f);
        c.fill(row, cardSurface());
        c.stroke(row, 0.8f, Colors.alpha(Theme.HAIRLINE, 0.85f));
        c.text(Fonts.TEXT, Fonts.TEXT.trim(multi.label(), METER_NAME_SIZE, w - 20f), x + 10f, y + 18f,
                METER_NAME_SIZE, Theme.TEXT_DIM);
        float cx = x + 10f;
        float cy = y + 32f + CHIP_H * 0.5f;
        float limit = x + w - 10f;
        for (String opt : multi.options()) {
            String label = ModeSetting.label(opt);
            float cw = Fonts.TEXT.width(label, SMALL_SIZE) + 18f;
            if (cx > x + 10f && cx + cw > limit) {
                cx = x + 10f;
                cy += CHIP_H + 5f;
            }
            boolean on = multi.has(opt);
            boolean over = inside(mx, my, cx, cy - CHIP_H * 0.5f, cw, CHIP_H);
            Shape chip = Shape.rect(cx, cy - CHIP_H * 0.5f, cw, CHIP_H, 7f);
            if (on) {
                c.fill(chip, Colors.alpha(Theme.accent, 0.16f));
                c.stroke(chip, 0.8f, Colors.alpha(Theme.accent, 0.4f));
            } else {
                c.fill(chip, Colors.alpha(Theme.TEXT, over ? 0.05f : 0f));
                c.stroke(chip, 0.9f, over ? Colors.alpha(Theme.TEXT, 0.28f) : Theme.HAIRLINE);
            }
            c.textCentered(Fonts.TEXT, label, cx + cw * 0.5f, cy, SMALL_SIZE,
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
        int argb = color.argb();
        meterBase(c, x, y, w, over ? 1f : 0f);
        float cy = y + METER_H * 0.5f;
        float sw = 13f;
        float sx = x + 10f;
        Shape swatch = Shape.rect(sx, cy - sw * 0.5f, sw, sw, 5f);
        c.fill(swatch, 0xFF000000 | (argb & 0xFFFFFF));
        c.stroke(swatch, 0.8f, Colors.alpha(Theme.TEXT, 0.24f));
        String hex = String.format(Locale.ROOT, "#%06X", argb & 0xFFFFFF);
        float hexW = Fonts.MONO.width(hex, META_SIZE);
        c.textRight(Fonts.MONO, hex, x + w - 10f, cy, META_SIZE, Theme.TEXT_DIM);
        c.text(Fonts.TEXT, Fonts.TEXT.trim(color.label(), METER_NAME_SIZE, w - 20f - sw - 12f - hexW - 10f),
                sx + sw + 8f, cy, METER_NAME_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, METER_H, () -> openPicker(color)));
    }

    private void drawBindRow(Canvas c, BindSetting bind, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, METER_H);
        meterBase(c, x, y, w, over ? 1f : 0f);
        float cy = y + METER_H * 0.5f;
        c.text(Fonts.TEXT, Fonts.TEXT.trim(bind.label(), METER_NAME_SIZE, w - 20f - 60f), x + 10f, cy,
                METER_NAME_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        String value = bind.isBound() ? KeyNames.name(bind.key()) : "—";
        float kw = Fonts.MONO.width(value, KEYCAP_SIZE) + 10f;
        float kx = x + w - 10f - kw;
        Shape key = Shape.rect(kx, cy - KEYCAP_H * 0.5f, kw, KEYCAP_H, 4f);
        if (bind.isBound()) {
            c.fill(key, Colors.alpha(Theme.TEXT, 0.10f));
            c.textCentered(Fonts.MONO, value, kx + kw * 0.5f, cy, KEYCAP_SIZE, Theme.TEXT_DIM);
        } else {
            c.stroke(key, 0.9f, Theme.HAIRLINE);
            c.textCentered(Fonts.MONO, value, kx + kw * 0.5f, cy, KEYCAP_SIZE, Theme.TEXT_FAINT);
        }
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, METER_H, () -> {
            bindSetting = bind;
            bindModule = null;
            modal = Modal.BIND;
            promptError = "";
            closeMenu();
        }));
    }

    private void drawString(Canvas c, StringSetting str, float x, float y, float w, float mx, float my, List<Hit> out) {
        if (!str.isEditable()) {
            meterBase(c, x, y, w, 0f);
            c.text(Fonts.TEXT, Fonts.TEXT.trim(str.label(), METER_NAME_SIZE, w - 20f), x + 10f, y + METER_H * 0.5f,
                    METER_NAME_SIZE, Theme.TEXT_DIM);
            return;
        }
        Shape head = Shape.rect(x, y, w, 32f, 8f);
        c.fill(head, Colors.lerp(cardSurface(), Theme.TEXT, inside(mx, my, x, y, w, 32f) ? 0.09f : 0f));
        c.stroke(head, 0.75f, Colors.alpha(Theme.HAIRLINE, 0.9f));
        c.text(Fonts.TEXT, Fonts.TEXT.trim(str.label(), METER_NAME_SIZE, w - 20f), x + 10f, y + 16f,
                METER_NAME_SIZE, Theme.TEXT_DIM);
        float fy = y + 36f;
        boolean over = inside(mx, my, x, fy, w, 30f);
        Shape field = Shape.rect(x, fy, w, 30f, 8f);
        c.fill(field, Theme.SURFACE);
        c.stroke(field, over ? 1f : 0.75f, over ? Colors.alpha(Theme.TEXT, 0.30f) : Theme.HAIRLINE);
        String value = str.get() == null ? "" : str.get();
        c.pushClip(x + 8f, fy, w - 16f, 30f);
        c.text(Fonts.MONO, value, x + 10f, fy + 15f, BODY_SIZE, Theme.TEXT);
        c.popClip();
        if (over) {
            cursor = StandardCursors.IBEAM;
        }
        out.add(new Hit(x, fy, w, 30f, () -> openStringPrompt(str)));
    }

    private void drawAction(Canvas c, ActionSetting action, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean busy = action.isBusy();
        boolean over = inside(mx, my, x, y, w, METER_H + 4f);
        Shape row = Shape.rect(x, y, w, METER_H + 4f, 10f);
        c.fill(row, busy ? Colors.alpha(Theme.accent, 0.16f)
                : Colors.lerp(cardSurface(), Theme.TEXT, over ? 0.08f : 0f));
        c.stroke(row, 0.9f, busy ? Colors.alpha(Theme.accent, 0.45f)
                : (over ? Colors.alpha(Theme.TEXT, 0.18f) : Colors.alpha(Theme.HAIRLINE, 0.85f)));
        float cy = y + (METER_H + 4f) * 0.5f;
        String label = busy ? t(action.busyText()) : action.label();
        float tw = Fonts.TEXT_BOLD.width(label, BODY_SIZE);
        float tx = x + (w - (tw + 17f)) * 0.5f;
        c.icon(action.icon(), tx + 5f, cy, 11.5f, busy ? Theme.accent : Theme.TEXT_DIM);
        c.text(Fonts.TEXT_BOLD, label, tx + 16f, cy, BODY_SIZE, busy ? Theme.accent : Theme.TEXT);
        double progress = action.progress();
        if (busy && progress >= 0.0) {
            float p = clamp((float) progress, 0f, 1f);
            c.rect(x + 8f, y + METER_H + 1f, (w - 16f) * p, 2f, 1f, Theme.accent);
        }
        if (over && !busy) {
            cursor = StandardCursors.POINTING_HAND;
        }
        out.add(new Hit(x, y, w, METER_H + 4f, action::run));
    }

    // ---------------------------------------------------------------- toast, menu
    private void drawToast(Canvas c) {
        if (toastAge >= TOAST_TIME || toast.isEmpty()) {
            return;
        }
        float a = Easing.clamp01((TOAST_TIME - toastAge) * 3f) * Easing.clamp01(toastAge * 8f);
        float w = Fonts.TEXT_BOLD.width(toast, SMALL_SIZE) + 24f;
        float x = (screenW - w) * 0.5f;
        float y = screenH - 32f;
        c.pushAlpha(a * (1f - closing));
        Shape pill = Shape.rect(x, y, w, 22f, 11f);
        c.shadow(pill, 12f, Colors.alpha(Theme.SHADOW, 0.5f), true);
        c.fill(pill, opaquePanel());
        c.stroke(pill, 0.8f, Colors.alpha(Theme.TEXT, 0.12f));
        c.textCentered(Fonts.TEXT_BOLD, toast, screenW * 0.5f, y + 11f, SMALL_SIZE,
                toastBright ? Theme.TEXT : toastColor);
        c.popAlpha();
    }

    private void drawMenu(Canvas c, float mx, float my) {
        if (!menuOpen()) {
            return;
        }
        // the menu sits over the cards: lift it with a shadow and an opaque body, not more glass
        Shape box = Shape.rect(menuX, menuY, menuW, menuH, 11f);
        c.shadow(box, 20f, Theme.SHADOW, true);
        c.fill(box, opaquePanel());
        c.stroke(box, 0.85f, Colors.alpha(Theme.TEXT, 0.12f));
        float y = menuY + 5f;
        for (int i = 0; i < menuItems.size(); i++) {
            MenuItem item = menuItems.get(i);
            if (item.separator) {
                c.rect(menuX + 8f, y + 5f, menuW - 16f, 1f, 0f, Colors.alpha(Theme.TEXT, 0.08f));
                y += 11f;
                continue;
            }
            boolean over = inside(mx, my, menuX + 5f, y, menuW - 10f, MENU_ITEM_H - 2f) && !item.disabled;
            if (over) {
                c.fill(Shape.rect(menuX + 5f, y, menuW - 10f, MENU_ITEM_H - 2f, 7f), Colors.alpha(Theme.TEXT, 0.07f));
                cursor = StandardCursors.POINTING_HAND;
            }
            int color = item.disabled ? Theme.TEXT_FAINT : (item.danger ? Theme.accent : Theme.TEXT);
            c.text(Fonts.TEXT_BOLD, item.label, menuX + 14f, y + (MENU_ITEM_H - 2f) * 0.5f, BODY_SIZE, color);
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
        // the folder menu only holds the hidden modules of the column: turning everything on or off
        // at once lives on the row itself, not in a menu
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
        modal = Modal.PAGES;
        page = p;
        modalScroll = 0f;
        promptError = "";
        pageIn.snap(0f);
        accounts.hidden();
    }

    private void drawModal(Canvas c, float mx, float my) {
        c.fill(Shape.rect(0f, 0f, screenW, screenH), Colors.alpha(scrimColor(), 0.5f));
        switch (modal) {
            case BIND -> drawBindModal(c, mx, my);
            case PICKER -> drawPickerModal(c, mx, my);
            case PROMPT -> drawPromptModal(c, mx, my);
            case STRING -> drawStringModal(c, mx, my);
            default -> drawPagesModal(c, mx, my);
        }
    }

    private void drawPagesModal(Canvas c, float mx, float my) {
        modalW = Math.min(MODAL_W, screenW - 24f);
        modalH = Math.min(MODAL_H, screenH - 24f);
        modalX = (screenW - modalW) * 0.5f;
        modalY = (screenH - modalH) * 0.5f;

        pageIn.update(dt, 1f);

        Shape box = Shape.rect(modalX, modalY, modalW, modalH, PANEL_RADIUS + 2f);
        c.shadow(box, 34f, Theme.SHADOW, true);
        c.fill(box, opaquePanel());
        c.stroke(box, 0.9f, Colors.alpha(Theme.TEXT, 0.12f));
        c.pushClip(modalX, modalY, modalW, modalH);

        c.icon(Icons.SETTINGS, modalX + 20f, modalY + 25f, 10.5f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, t("Settings"), modalX + 31f, modalY + 25f, TITLE_SIZE, Theme.TEXT);
        float clX = modalX + modalW - 12f - ICON_BTN;
        float clY = modalY + 12f;
        boolean overClose = inside(mx, my, clX, clY, ICON_BTN, ICON_BTN);
        if (overClose) {
            c.fill(Shape.rect(clX, clY, ICON_BTN, ICON_BTN, 8f), Colors.alpha(Theme.TEXT, 0.09f));
            cursor = StandardCursors.POINTING_HAND;
        }
        c.icon(Icons.CLOSE, clX + ICON_BTN * 0.5f, clY + ICON_BTN * 0.5f, 11f,
                overClose ? Theme.TEXT : Theme.TEXT_FAINT);
        modalHits.add(new Hit(clX, clY, ICON_BTN, ICON_BTN, this::closeModal));

        // pages: a rounded pill rail, the current page sits on a raised accent segment
        float chipX = modalX + 18f;
        float chipY = modalY + 44f;
        float segTotal = 0f;
        for (Page p : Page.values()) {
            segTotal += Fonts.TEXT_BOLD.width(pageLabel(p), SMALL_SIZE) + 32f;
        }
        Shape strip = Shape.rect(chipX, chipY, segTotal, CHIP_H, CHIP_H * 0.5f);
        c.fill(strip, Colors.lerp(opaquePanel(), 0xFF000000, Theme.DARK ? 0.30f : 0.06f));
        c.stroke(strip, 0.8f, Colors.alpha(Theme.TEXT, 0.08f));
        for (Page p : Page.values()) {
            String label = pageLabel(p);
            float cw = Fonts.TEXT_BOLD.width(label, SMALL_SIZE) + 32f;
            boolean on = p == page;
            boolean over = inside(mx, my, chipX, chipY, cw, CHIP_H);
            if (on) {
                c.fill(Shape.rect(chipX + 2.5f, chipY + 2.5f, cw - 5f, CHIP_H - 5f, (CHIP_H - 5f) * 0.5f),
                        Colors.alpha(Theme.accent, 0.20f));
                c.stroke(Shape.rect(chipX + 2.5f, chipY + 2.5f, cw - 5f, CHIP_H - 5f, (CHIP_H - 5f) * 0.5f),
                        0.8f, Colors.alpha(Theme.accent, 0.35f));
            } else if (over) {
                c.fill(Shape.rect(chipX + 2.5f, chipY + 2.5f, cw - 5f, CHIP_H - 5f, (CHIP_H - 5f) * 0.5f),
                        Colors.alpha(Theme.TEXT, 0.06f));
                cursor = StandardCursors.POINTING_HAND;
            }
            c.textCentered(Fonts.TEXT_BOLD, label, chipX + cw * 0.5f, chipY + CHIP_H * 0.5f, SMALL_SIZE,
                    on ? Theme.accent : (over ? Theme.TEXT : Theme.TEXT_DIM));
            final Page target = p;
            modalHits.add(new Hit(chipX, chipY, cw, CHIP_H, () -> {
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
            chipX += cw;
        }

        bodyX = modalX + 18f;
        bodyW = modalW - 36f;
        bodyY = modalY + 44f + CHIP_H + 14f;
        bodyH = Math.max(60f, modalY + modalH - 18f - bodyY);
        c.pushClip(bodyX - 2f, bodyY, bodyW + 4f, bodyH);
        float pa = Easing.outCubic(pageIn.get());
        c.pushAlpha(pa);
        c.pushTranslate(0f, (1f - pa) * 8f);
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
            // the page dissolves into the modal instead of being cut by its edge
            float fade = 26f;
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
        c.rect(modalX + modalW - 7f, bodyY, 2f, bodyH, 1f, Colors.alpha(Theme.HAIRLINE, 0.4f));
        c.rect(modalX + modalW - 7f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, 0.6f));
    }

    private float hint(Canvas c, float x, float y, float w, String text) {
        List<String> lines = wrapText(text, SMALL_SIZE, w, 3);
        float cy = y + 7f;
        for (String line : lines) {
            c.text(Fonts.TEXT, line, x, cy, SMALL_SIZE, Theme.TEXT_FAINT);
            cy += 15f;
        }
        return cy - y + 4f;
    }

    // ---- Interface page

    private void drawIfacePage(Canvas c, float mx, float my) {
        float x = bodyX;
        float w = bodyW;
        float cy = bodyY + 6f - modalScroll;
        InterfaceModule iface = ModuleManager.get(InterfaceModule.class);
        Module commands = byName("Commands");
        if (iface != null) {
            cy += section(c, x, cy, w, Icons.LAYERS, t("Material"),
                    t("Applied to the ClickGUI and the HUD"));
            cy += drawSettings(c, iface.materialSettings(), x, cy, w, mx, my, modalHits);
            cy += 10f;
        }
        Module gui = byName("ClickGUI");
        if (gui != null) {
            cy += section(c, x, cy, w, Icons.KEYBOARD, "ClickGUI", t("Opens the ClickGUI on a key"));
            drawBindRow(c, gui.bind(), x, cy, w, mx, my, modalHits);
            cy += METER_H + 6f;
        }
        if (commands != null) {
            cy += section(c, x, cy, w, Icons.CHAT, t("Commands"), t("Chat commands of the client"));
            cy += drawSettings(c, visibleSettings(commands), x, cy, w, mx, my, modalHits);
        }
        finishPage(c, cy);
    }

    /** Section heading of a settings page: icon, title and a quiet one-line note under it. */
    private float section(Canvas c, float x, float y, float w, int icon, String title, String note) {
        c.icon(icon, x + 6f, y + 8f, 10.5f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, title, x + 15f, y + 8f, 12f, Theme.TEXT);
        float cy = y + 20f;
        if (note != null && !note.isEmpty()) {
            cy += hint(c, x, cy, w, note) - 2f;
        }
        // the caller adds this to its own cursor, so hand back the height of the block only
        return cy - y;
    }

    /** Closes a scrolled page: updates the scroll range and draws the bar. */
    private void finishPage(Canvas c, float cy) {
        float content = cy - (bodyY + 8f) + modalScroll + 10f;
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
            case zombie.client.module.impl.visual.Ambience.LAYER_SNOW -> Icons.RAIN;
            case zombie.client.module.impl.visual.Ambience.LAYER_LEAVES -> Icons.SPARKLES;
            case zombie.client.module.impl.visual.Ambience.LAYER_BLOOD -> Icons.FIRE;
            case zombie.client.module.impl.visual.Ambience.LAYER_RAIN -> Icons.DROP;
            case zombie.client.module.impl.visual.Ambience.LAYER_WET -> Icons.DROP;
            case zombie.client.module.impl.visual.Ambience.LAYER_LIGHTNING -> Icons.BOLT;
            case zombie.client.module.impl.visual.Ambience.LAYER_PARTICLES -> Icons.SPARKLES;
            case zombie.client.module.impl.visual.Ambience.LAYER_GRADING -> Icons.CONTRAST;
            case zombie.client.module.impl.visual.Ambience.LAYER_EVENTS -> Icons.FIRE;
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
        float cy = bodyY + 6f - modalScroll;

        // the master switch of the whole atmosphere
        Shape hero = Shape.rect(x, cy, w, 44f, Theme.CARD_RADIUS);
        c.fill(hero, Colors.lerp(cardSurface(), Theme.accent, amb.isEnabled() ? 0.12f : 0.0f));
        c.stroke(hero, 0.9f, amb.isEnabled() ? Colors.alpha(Theme.accent, 0.38f) : Colors.alpha(Theme.HAIRLINE, 0.9f));
        c.icon(Icons.GLOBE, x + 22f, cy + 22f, 14f, amb.isEnabled() ? Theme.accent : Theme.TEXT_DIM);
        c.text(Fonts.TEXT_BOLD, t("World ambience"), x + 40f, cy + 16f, 12.5f, Theme.TEXT);
        c.text(Fonts.TEXT, Fonts.TEXT.trim(amb.displayDescription(), SMALL_SIZE, w - 150f),
                x + 40f, cy + 31f, SMALL_SIZE, Theme.TEXT_FAINT);
        String state = amb.isEnabled() ? t("on") : t("off");
        float swW = 44f, swH = 22f;
        float swX = x + w - 14f - swW;
        float swY = cy + 22f - swH * 0.5f;
        Shape track = Shape.rect(swX, swY, swW, swH, swH * 0.5f);
        c.fill(track, amb.isEnabled() ? Colors.alpha(Theme.accent, 0.85f) : Colors.alpha(Theme.TEXT, 0.10f));
        float knob = 16f;
        float knobX = amb.isEnabled() ? swX + swW - knob - 3f : swX + 3f;
        c.circle(knobX + knob * 0.5f, swY + swH * 0.5f, knob * 0.5f, amb.isEnabled() ? Theme.ON_ACCENT : Theme.KNOB_OFF);
        boolean overHero = inside(mx, my, x, cy, w, 44f);
        if (overHero) {
            cursor = StandardCursors.POINTING_HAND;
        }
        final zombie.client.module.impl.visual.Ambience target = amb;
        modalHits.add(new Hit(x, cy, swX - x + swW, 44f, target::toggle));
        cy += 54f;

        // layers, each with its own switch, reset and settings
        for (int layer : AMBIENCE_LAYERS) {
            Setting<?>[] list = amb.layerSettings(layer);
            if (list.length == 0) {
                continue;
            }
            boolean on = amb.isLayerOn(layer);
            boolean expanded = ambienceOpen.contains(layer);
            Shape row = Shape.rect(x, cy, w, 30f, 9f);
            c.fill(row, Colors.lerp(cardSurface(), Theme.accent, on ? 0.06f : 0f));
            c.stroke(row, 0.8f, Colors.alpha(Theme.HAIRLINE, 0.9f));
            boolean overRow = inside(mx, my, x, cy, w, 30f);
            float mid = cy + 15f;
            c.icon(ambienceLayerIcon(layer), x + 16f, mid, 11f, on ? Theme.accent : Theme.TEXT_DIM);
            c.text(Fonts.TEXT_BOLD, ambienceLayerTitle(layer), x + 30f, mid, 11.5f, on ? Theme.TEXT : Theme.TEXT_DIM);
            c.textRight(Fonts.MONO, list.length + "", x + w - 58f, mid, 8.5f, Theme.TEXT_FAINT);
            // switch
            float lswW = 30f, lswH = 15f;
            float lswX = x + w - 12f - lswW;
            Shape ltrack = Shape.rect(lswX, mid - lswH * 0.5f, lswW, lswH, lswH * 0.5f);
            c.fill(ltrack, on ? Colors.alpha(Theme.accent, 0.85f) : Colors.alpha(Theme.TEXT, 0.10f));
            float lk = 11f;
            c.circle((on ? lswX + lswW - lk - 2f : lswX + 2f) + lk * 0.5f, mid, lk * 0.5f,
                    on ? Theme.ON_ACCENT : Theme.KNOB_OFF);
            // chevron
            c.icon(Icons.CHEVRON_DOWN, x + w - 52f, mid, 8f, expanded ? 3.1415927f : 0f,
                    expanded ? Theme.accent : Theme.TEXT_FAINT);
            if (overRow) {
                cursor = StandardCursors.POINTING_HAND;
            }
            final int lay = layer;
            modalHits.add(new Hit(x, cy, w - 60f, 30f, () -> {
                if (ambienceOpen.contains(lay)) {
                    ambienceOpen.remove(lay);
                } else {
                    ambienceOpen.add(lay);
                }
            }));
            final zombie.client.module.impl.visual.Ambience am = amb;
            modalHits.add(new Hit(lswX - 4f, cy, lswW + 8f, 30f, () -> am.toggleLayer(lay)));
            float unfoldK = 0f;
            Anim layerAnim = ambienceUnfold.get(layer);
            if (expanded) {
                layerAnim = ambienceUnfold.computeIfAbsent(layer, n -> new Anim(0f, 14f));
                unfoldK = Easing.outCubic(layerAnim.update(dt, 1f));
            } else if (layerAnim != null) {
                unfoldK = Easing.outCubic(layerAnim.update(dt, 0f));
                if (unfoldK <= 0.002f) {
                    ambienceUnfold.remove(layer);
                    unfoldK = 0f;
                }
            }
            float k = unfoldK;
            cy += 34f;
            if (k > 0.002f) {
                float blockH = 0f;
                for (Setting<?> st : list) {
                    blockH += settingHeight(st, w) + 4f;
                }
                float shown = blockH * k;
                c.pushClip(x, cy, w, shown);
                float sy = cy;
                for (Setting<?> st : list) {
                    float sh = settingHeight(st, w);
                    drawSetting(c, st, x, sy, w, mx, my, modalHits);
                    sy += sh + 4f;
                }
                c.popClip();
                cy += shown + 4f;
            }
            cy += 6f;
        }
        finishPage(c, cy);
    }

    // ---- Themes page

    private void drawThemesPage(Canvas c, float mx, float my) {
        List<ThemeData> themes = new ArrayList<>(Presets.all());
        themes.addAll(ThemeManager.custom());
        int cols = 4;
        float gap = 8f;
        float cellW = (bodyW - gap * (cols - 1)) / cols;
        float cellH = 86f;
        float top = bodyY + 8f - modalScroll;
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
            Shape card = Shape.rect(cx, cy, cellW, cellH, 9f);
            c.fill(card, Colors.lerp(cardSurface(), Theme.TEXT, over ? 0.08f : 0f));
            c.stroke(card, on ? 1.2f : 0.8f, on ? Theme.accent
                    : (over ? Colors.alpha(Theme.TEXT, 0.24f) : Colors.alpha(Theme.HAIRLINE, 0.9f)));

            float px = cx + 6f;
            float py = cy + 6f;
            float pw = cellW - 12f;
            float ph = 46f;
            Shape prev = Shape.rect(px, py, pw, ph, 6f);
            c.fill(prev, theme.color(ThemeColor.BACKGROUND) | 0xFF000000);
            c.stroke(prev, 0.8f, Colors.alpha(Theme.TEXT, 0.14f));
            c.rect(px + 8f, py + 8f, pw * 0.52f, 3f, 1.5f, theme.color(ThemeColor.TEXT));
            c.rect(px + 8f, py + 17f, pw * 0.32f, 3f, 1.5f, theme.color(ThemeColor.ACCENT_2));
            c.rect(px + 8f, py + ph - 18f, 16f, 10f, 3f, theme.color(ThemeColor.ACCENT));
            c.text(Fonts.TEXT, Fonts.TEXT.trim(t(theme.name), SMALL_SIZE, cellW - 14f), cx + 7f, cy + 68f,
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
        float cy = top + rows * (cellH + gap) - gap + 10f;

        // the cover-accent settings of the Interface module live on the themes page
        Module iface = byName("Interface");
        if (iface instanceof InterfaceModule im) {
            cy += 4f;
            cy += hint(c, bodyX, cy, bodyW, t("Theme: the two accents of the theme. Custom: your own pair"));
            cy += drawSettings(c, im.accentSettings(), bodyX, cy, bodyW, mx, my, modalHits);
        }
        float content = cy - (bodyY + 8f) + modalScroll + 10f;
        modalScrollMax = Math.max(0f, content - bodyH + 8f);
        modalScroll = clamp(modalScroll, 0f, modalScrollMax);
        drawPageScrollbar(c);
    }

    // ---- Configs page

    private void drawConfigsPage(Canvas c, float mx, float my) {
        float x = bodyX;
        float w = bodyW;
        float cy = bodyY + 8f - modalScroll;
        cy += hint(c, x, cy, w, t("Type a name and press Create, or drop .ac files into the folder"));

        float fieldW = Math.max(80f, w - 112f - 8f - 30f - 6f);
        boolean overField = inside(mx, my, x, cy, fieldW, 30f);
        Shape field = Shape.rect(x, cy, fieldW, 30f, 8f);
        c.fill(field, Colors.lerp(Theme.WELL, Theme.SURFACE, overField ? 0.6f : 0f));
        c.stroke(field, overField ? 1f : 0.75f, overField ? Colors.alpha(Theme.TEXT, 0.30f) : Theme.HAIRLINE);
        c.text(Fonts.TEXT, t("New config name"), x + 10f, cy + 15f, BODY_SIZE,
                overField ? Theme.TEXT : Theme.TEXT_FAINT);
        if (overField) {
            cursor = StandardCursors.POINTING_HAND;
        }
        modalHits.add(new Hit(x, cy, fieldW, 30f, this::newConfigPrompt));
        String create = t("Create");
        float addW = Math.max(72f, Fonts.TEXT_BOLD.width(create, SMALL_SIZE) + 24f);
        float ax = x + w - 30f - 6f - addW;
        boolean overAdd = inside(mx, my, ax, cy, addW, 30f);
        c.rect(ax, cy, addW, 30f, 8f, overAdd ? Colors.lerp(Theme.accent, Theme.TEXT, 0.14f) : Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, create, ax + addW * 0.5f, cy + 15f, SMALL_SIZE, Theme.ON_ACCENT);
        if (overAdd) {
            cursor = StandardCursors.POINTING_HAND;
        }
        modalHits.add(new Hit(ax, cy, addW, 30f, this::newConfigPrompt));
        float openX = x + w - 30f;
        boolean overOpen = inside(mx, my, openX, cy, 30f, 30f);
        c.rect(openX, cy, 30f, 30f, 8f, overOpen ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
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
            c.icon(Icons.SAVE, mid, cy + 28f, 18f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.TEXT_BOLD, t("No configs yet"), mid, cy + 50f, 13f, Theme.TEXT_DIM);
            c.textCentered(Fonts.TEXT, t("Type a name and press Create, or drop .ac files into the folder"), mid,
                    cy + 67f, DESC_SIZE, Theme.TEXT_FAINT);
            cy += 100f;
        } else {
            for (ConfigManager.Entry entry : list) {
                boolean isActive = entry.name().equalsIgnoreCase(active);
                boolean over = inside(mx, my, x, cy, w, ROW_H);
                Shape row = Shape.rect(x, cy, w, ROW_H, 8f);
                c.fill(row, isActive ? Colors.lerp(cardSurface(), Theme.accent, 0.10f)
                        : Colors.lerp(cardSurface(), Theme.TEXT, over ? 0.07f : 0f));
                float mid = cy + ROW_H * 0.5f;
                float right = x + w - 10f;
                boolean confirming = entry.name().equals(confirmDelete);
                float delX = right - ICON_BTN;
                float delY = mid - ICON_BTN * 0.5f;
                boolean overDel = inside(mx, my, delX, delY, ICON_BTN, ICON_BTN);
                if (confirming) {
                    c.rect(delX, delY, ICON_BTN, ICON_BTN, 7f, Colors.alpha(Theme.WARN, 0.24f));
                } else if (overDel) {
                    c.rect(delX, delY, ICON_BTN, ICON_BTN, 7f, Theme.SURFACE_ACTIVE);
                }
                c.icon(Icons.DELETE, delX + ICON_BTN * 0.5f, mid, 11f,
                        confirming || overDel ? Theme.WARN : Theme.TEXT_FAINT);
                modalHits.add(new Hit(delX, delY, ICON_BTN, ICON_BTN, () -> onDeleteConfig(entry)));
                right = delX - 4f;
                float rnX = right - ICON_BTN;
                boolean overRn = inside(mx, my, rnX, delY, ICON_BTN, ICON_BTN);
                if (overRn) {
                    c.rect(rnX, delY, ICON_BTN, ICON_BTN, 7f, Theme.SURFACE_ACTIVE);
                }
                c.icon(Icons.EDIT, rnX + ICON_BTN * 0.5f, mid, 10.5f, overRn ? Theme.TEXT : Theme.TEXT_FAINT);
                modalHits.add(new Hit(rnX, delY, ICON_BTN, ICON_BTN, () -> renameConfigPrompt(entry)));
                right = rnX - 8f;
                if (isActive) {
                    String tag = t("Active");
                    float tw = Fonts.TEXT_BOLD.width(tag, 8f) + 14f;
                    drawBadge(c, right - tw, mid, tag, Theme.accent);
                    right -= tw + 10f;
                } else {
                    String label = t("Load");
                    float lw = Math.max(56f, Fonts.TEXT_BOLD.width(label, SMALL_SIZE) + 22f);
                    float lx = right - lw;
                    float ly = mid - SMALL_BTN_H * 0.5f;
                    boolean overLoad = inside(mx, my, lx, ly, lw, SMALL_BTN_H);
                    c.rect(lx, ly, lw, SMALL_BTN_H, 7f, overLoad ? Theme.accent : Theme.SURFACE_HOVER);
                    c.textCentered(Fonts.TEXT_BOLD, label, lx + lw * 0.5f, mid, SMALL_SIZE,
                            overLoad ? Theme.ON_ACCENT : Theme.TEXT);
                    if (overLoad) {
                        cursor = StandardCursors.POINTING_HAND;
                    }
                    modalHits.add(new Hit(lx, ly, lw, SMALL_BTN_H, () -> loadConfig(entry)));
                    right = lx - 10f;
                }
                float tx = x + 12f;
                float textW = Math.max(30f, right - tx);
                c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(entry.name(), ROW_NAME_SIZE, textW), tx, mid - 7f,
                        ROW_NAME_SIZE, isActive ? Theme.accent : Theme.TEXT);
                c.text(Fonts.TEXT, Fonts.TEXT.trim(ConfigManager.describeTime(entry.modified()), ROW_SUB_SIZE, textW),
                        tx, mid + 7f, ROW_SUB_SIZE, Theme.TEXT_FAINT);
                if (over) {
                    cursor = StandardCursors.POINTING_HAND;
                }
                final ConfigManager.Entry ref = entry;
                modalHits.add(new Hit(x, cy, Math.max(20f, right - x), ROW_H, () -> loadConfig(ref)));
                cy += ROW_H + 6f;
            }
        }
        float content = cy - (bodyY + 8f) + modalScroll + 10f;
        modalScrollMax = Math.max(0f, content - bodyH + 8f);
        modalScroll = clamp(modalScroll, 0f, modalScrollMax);
        drawPageScrollbar(c);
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
        modal = Modal.PROMPT;
    }

    private void newConfigPrompt() {
        promptKind = PromptKind.NEW_CONFIG;
        promptInput.setLength(0);
        promptInput.append(ConfigManager.suggestName());
        promptError = "";
        promptCaret = 0f;
        modal = Modal.PROMPT;
    }

    private void drawBadge(Canvas c, float x, float cy, String label, int color) {
        float w = Fonts.TEXT_BOLD.width(label, 8f) + 14f;
        float h = 15f;
        Shape pill = Shape.rect(x, cy - h * 0.5f, w, h, h * 0.5f);
        c.fill(pill, Colors.alpha(color, 0.16f));
        c.stroke(pill, 0.8f, Colors.alpha(color, 0.45f));
        c.textCentered(Fonts.TEXT_BOLD, label, x + w * 0.5f, cy, 8f, color);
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
        float cy = bodyY + 8f - modalScroll;
        cy += hint(c, x, cy, w, t("Binds on mouse buttons and keys. Click a row to rebind"));
        List<Module> bound = new ArrayList<>();
        for (Module m : ModuleManager.all()) {
            if (!m.isSettingsOnly() && m.bind() != null && m.bind().isBound()) {
                bound.add(m);
            }
        }
        if (bound.isEmpty()) {
            float mid = x + w * 0.5f;
            c.icon(Icons.KEYBOARD, mid, cy + 28f, 18f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.TEXT_BOLD, t("No binds yet"), mid, cy + 50f, 13f, Theme.TEXT_DIM);
            c.textCentered(Fonts.TEXT, t("Right-click a card to bind"), mid, cy + 67f, DESC_SIZE, Theme.TEXT_FAINT);
            cy += 100f;
        } else {
            for (Module m : bound) {
                boolean over = inside(mx, my, x, cy, w, ROW_H);
                Shape row = Shape.rect(x, cy, w, ROW_H, 8f);
                c.fill(row, Colors.lerp(cardSurface(), Theme.TEXT, over ? 0.07f : 0f));
                float mid = cy + ROW_H * 0.5f;
                String bind = bindLabel(m);
                float kw = Fonts.MONO.width(bind, KEYCAP_SIZE) + 12f;
                float kx = x + w - 12f - kw;
                c.fill(Shape.rect(kx, mid - KEYCAP_H * 0.5f, kw, KEYCAP_H, 4f), Colors.alpha(Theme.TEXT, 0.10f));
                c.textCentered(Fonts.MONO, bind, kx + kw * 0.5f, mid, KEYCAP_SIZE, Theme.TEXT_DIM);
                float tx = x + 12f;
                float textW = Math.max(30f, kx - 10f - tx);
                c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(m.name(), ROW_NAME_SIZE, textW), tx, mid - 7f,
                        ROW_NAME_SIZE, m.isEnabled() ? Theme.TEXT : Theme.TEXT_DIM);
                c.text(Fonts.TEXT, Fonts.TEXT.trim(t(m.category().title()), ROW_SUB_SIZE, textW), tx, mid + 7f,
                        ROW_SUB_SIZE, Theme.TEXT_FAINT);
                if (over) {
                    cursor = StandardCursors.POINTING_HAND;
                }
                final Module target = m;
                modalHits.add(new Hit(x, cy, w, ROW_H, () -> startBind(target)));
                cy += ROW_H + 6f;
            }
        }
        float content = cy - (bodyY + 8f) + modalScroll + 10f;
        modalScrollMax = Math.max(0f, content - bodyH + 8f);
        modalScroll = clamp(modalScroll, 0f, modalScrollMax);
        drawPageScrollbar(c);
    }

    // ---- Bind modal

    private void startBind(Module m) {
        bindModule = m;
        bindSetting = null;
        modal = Modal.BIND;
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
        Shape box = Shape.rect(modalX, modalY, mw, mh, PANEL_RADIUS);
        Glass.pane(c, box, 28f);
        c.stroke(box, 0.9f, Colors.alpha(Theme.TEXT, 0.16f));
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(bindModalTitle(), 14f, mw - 60f), modalX + 18f, modalY + 23f,
                14f, Theme.TEXT);
        c.icon(Icons.CLOSE, modalX + mw - 22f, modalY + 23f, 11f, Theme.TEXT_FAINT);
        modalHits.add(new Hit(modalX + mw - 34f, modalY + 11f, 24f, 24f, this::closeModal));
        List<String> lines = wrapText(t("Press a mouse button or a key — Esc cancels, the left button is reserved"),
                BODY_SIZE, mw - 36f, 3);
        for (int i = 0; i < lines.size(); i++) {
            c.text(Fonts.TEXT, lines.get(i), modalX + 18f, modalY + 48f + i * 16f, BODY_SIZE, Theme.TEXT_DIM);
        }
        float bw = (mw - 36f - 8f) * 0.5f;
        float by = modalY + mh - 14f - BTN_H;
        float x1 = modalX + 18f;
        boolean over1 = inside(mx, my, x1, by, bw, BTN_H);
        c.rect(x1, by, bw, BTN_H, 8f, over1 ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.TEXT_BOLD, t("Reset"), x1 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(x1, by, bw, BTN_H, this::clearBind));
        float x2 = x1 + bw + 8f;
        boolean over2 = inside(mx, my, x2, by, bw, BTN_H);
        c.rect(x2, by, bw, BTN_H, 8f, over2 ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, t("Cancel"), x2 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.ON_ACCENT);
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
        modal = Modal.PICKER;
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
        Shape box = Shape.rect(modalX, modalY, mw, mh, PANEL_RADIUS);
        Glass.pane(c, box, 28f);
        c.stroke(box, 0.9f, Colors.alpha(Theme.TEXT, 0.16f));
        String title = pickSetting == null ? t("Colour") : pickSetting.label();
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(title, 14f, mw - 90f), modalX + 18f, modalY + 23f, 14f,
                Theme.TEXT);
        c.icon(Icons.CLOSE, modalX + mw - 22f, modalY + 23f, 11f, Theme.TEXT_FAINT);
        modalHits.add(new Hit(modalX + mw - 34f, modalY + 11f, 24f, 24f, this::closeModal));
        String hex = String.format(Locale.ROOT, pickAlphaOn ? "#%08X" : "#%06X", pickArgb());
        c.textRight(Fonts.MONO, hex, modalX + mw - 42f, modalY + 23f, META_SIZE, Theme.TEXT_DIM);

        float pad = 18f;
        float innerW = mw - pad * 2f;
        pickSvX = modalX + pad;
        pickSvY = modalY + 42f;
        pickSvW = innerW;
        pickSvH = 118f;
        c.saturationValueField(Shape.rect(pickSvX, pickSvY, pickSvW, pickSvH, 8f), Colors.hsv(pickHue, 1f, 1f));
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

        // quick colours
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
        c.rect(b1, by, bw, BTN_H, 8f, overReset ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.TEXT_BOLD, t("Reset"), b1 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(b1, by, bw, BTN_H, () -> {
            if (pickSetting != null) {
                pickSetting.reset();
                openPickerRefresh();
            }
        }));
        float b2 = b1 + bw + 8f;
        boolean overDone = inside(mx, my, b2, by, bw, BTN_H);
        c.rect(b2, by, bw, BTN_H, 8f, overDone ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, t("Done"), b2 + bw * 0.5f, by + BTN_H * 0.5f, BODY_SIZE, Theme.ON_ACCENT);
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
        float mh = 148f;
        modalW = mw;
        modalH = mh;
        modalX = (screenW - mw) * 0.5f;
        modalY = (screenH - mh) * 0.5f;
        Shape box = Shape.rect(modalX, modalY, mw, mh, PANEL_RADIUS);
        Glass.pane(c, box, 28f);
        c.stroke(box, 0.9f, Colors.alpha(Theme.TEXT, 0.16f));
        c.text(Fonts.TEXT_BOLD, title, modalX + 18f, modalY + 22f, 14f, Theme.TEXT);
        c.text(Fonts.TEXT, Fonts.TEXT.trim(hint, SMALL_SIZE, mw - 36f), modalX + 18f, modalY + 42f, SMALL_SIZE,
                Theme.TEXT_FAINT);
        float fx = modalX + 18f;
        float fy = modalY + 58f;
        float fw = mw - 36f;
        drawInputField(c, fx, fy, fw, 34f, promptInput, promptCaret % 1f < 0.55f,
                promptError.isEmpty() ? Colors.alpha(Theme.accent, 0.55f) : Colors.alpha(Theme.WARN, 0.8f), mx, my);
        if (!promptError.isEmpty()) {
            c.text(Fonts.TEXT, Fonts.TEXT.trim(promptError, SMALL_SIZE, fw), fx, fy + 47f, SMALL_SIZE, Theme.WARN);
        }
        float bw = (fw - 8f) * 0.5f;
        float by = modalY + mh - 14f - 30f;
        float x1 = fx;
        boolean over1 = inside(mx, my, x1, by, bw, 30f);
        c.rect(x1, by, bw, 30f, 8f, over1 ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.TEXT_BOLD, t("Cancel"), x1 + bw * 0.5f, by + 15f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(x1, by, bw, 30f, this::closeModal));
        float x2 = x1 + bw + 8f;
        boolean over2 = inside(mx, my, x2, by, bw, 30f);
        c.rect(x2, by, bw, 30f, 8f, over2 ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, confirmLabel, x2 + bw * 0.5f, by + 15f, BODY_SIZE, Theme.ON_ACCENT);
        modalHits.add(new Hit(x2, by, bw, 30f, this::submitPrompt));
        if (over1 || over2) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    /** One-line editable field bound to a buffer that takes characters from the prompt. */
    private void drawInputField(Canvas c, float x, float y, float w, float h, StringBuilder buffer, boolean caret,
                                int border, float mx, float my) {
        Shape field = Shape.rect(x, y, w, h, 8f);
        c.fill(field, Theme.WELL);
        c.stroke(field, 1f, border);
        String value = buffer.toString();
        float cy = y + h * 0.5f;
        c.pushClip(x + 8f, y, w - 16f, h);
        float adv = c.text(Fonts.TEXT, value, x + 10f, cy, BODY_SIZE, Theme.TEXT);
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
        modal = Modal.STRING;
        closeMenu();
    }

    private void drawStringModal(Canvas c, float mx, float my) {
        String title = promptSetting == null ? "" : promptSetting.label();
        String hint = promptSetting == null || promptSetting.getDescription() == null
                ? "" : t(promptSetting.getDescription());
        float mw = Math.min(340f, screenW - 24f);
        float mh = 132f;
        modalW = mw;
        modalH = mh;
        modalX = (screenW - mw) * 0.5f;
        modalY = (screenH - mh) * 0.5f;
        Shape box = Shape.rect(modalX, modalY, mw, mh, PANEL_RADIUS);
        Glass.pane(c, box, 28f);
        c.stroke(box, 0.9f, Colors.alpha(Theme.TEXT, 0.16f));
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(title, 14f, mw - 60f), modalX + 18f, modalY + 22f, 14f,
                Theme.TEXT);
        c.icon(Icons.CLOSE, modalX + mw - 22f, modalY + 22f, 11f, Theme.TEXT_FAINT);
        modalHits.add(new Hit(modalX + mw - 34f, modalY + 10f, 24f, 24f, this::closeModal));
        if (!hint.isEmpty()) {
            c.text(Fonts.TEXT, Fonts.TEXT.trim(hint, SMALL_SIZE, mw - 36f), modalX + 18f, modalY + 41f, SMALL_SIZE,
                    Theme.TEXT_FAINT);
        }
        float fx = modalX + 18f;
        float fy = modalY + 54f;
        float fw = mw - 36f;
        drawInputField(c, fx, fy, fw, 32f, promptInput, promptCaret % 1f < 0.55f,
                promptError.isEmpty() ? Colors.alpha(Theme.accent, 0.55f) : Colors.alpha(Theme.WARN, 0.8f), mx, my);
        if (!promptError.isEmpty()) {
            c.text(Fonts.TEXT, Fonts.TEXT.trim(promptError, SMALL_SIZE, fw), fx, fy + 41f, SMALL_SIZE, Theme.WARN);
        }
        float bw = (fw - 8f) * 0.5f;
        float by = modalY + mh - 12f - 28f;
        float x1 = fx;
        boolean over1 = inside(mx, my, x1, by, bw, 28f);
        c.rect(x1, by, bw, 28f, 8f, over1 ? Theme.SURFACE_ACTIVE : Theme.SURFACE_HOVER);
        c.textCentered(Fonts.TEXT_BOLD, t("Cancel"), x1 + bw * 0.5f, by + 14f, BODY_SIZE, Theme.TEXT);
        modalHits.add(new Hit(x1, by, bw, 28f, this::closeModal));
        float x2 = x1 + bw + 8f;
        boolean over2 = inside(mx, my, x2, by, bw, 28f);
        c.rect(x2, by, bw, 28f, 8f, over2 ? Colors.lerp(Theme.accent, Theme.TEXT, 0.12f) : Theme.accent);
        c.textCentered(Fonts.TEXT_BOLD, t("Save"), x2 + bw * 0.5f, by + 14f, BODY_SIZE, Theme.ON_ACCENT);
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

    /** Ends a column drag; a click on a title bar without movement still counts as a promise, not a move. */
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

    /** The row under the pointer, or null. Only rows of panels that are on top of the stack count. */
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
        // a module that has settings folds them out under its row as soon as it is turned on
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
                float rowTop = PANEL_HEAD + 4f + index * PANEL_ROW;
                float rowMid = rowTop + PANEL_ROW * 0.5f;
                down = rowMid + 40f < Math.min(pn.h, panelMaxHeight());
            }
        }
        unfoldDown.put(m.name(), down);
        if (openName != null && !openName.equals(m.name())
                && unfold.get(openName) != null && unfold.get(openName).get() > 0.002f) {
            unfoldOut.add(openName);
        }
        Anim anim = unfold.computeIfAbsent(m.name(), k -> new Anim(0f, 15f));
        anim.snap(0f);
        openName = m.name();
        scrollIntoView(m);
    }

    /** Scrolls the column of an open module so its row and the settings under it stay in view. */
    private void scrollIntoView(Module m) {
        for (Panel pn : panels) {
            if (pn.search || pn.cat != m.category()) {
                continue;
            }
            List<Setting<?>> list = visibleSettings(m);
            float required = categoryRequired(pn, m, list);
            float panelH = Math.min(Math.max(required, PANEL_HEAD + PANEL_ROW * 2f + 8f), panelMaxHeight());
            float view = Math.max(40f, panelH - PANEL_HEAD - 8f);
            float top = 0f;
            for (Module row : pn.list) {
                if (row.name().equals(m.name())) {
                    break;
                }
                top += PANEL_ROW;
            }
            float bottom = top + PANEL_ROW + 4f + 10f;
            for (Setting<?> s : list) {
                bottom += settingHeight(s, pn.w - 12f) + 4f;
            }
            float scroll = pn.scroll;
            if (top < scroll) {
                scroll = top;
            } else if (bottom > scroll + view) {
                // a tall block keeps its row at the top: the rest folds out below the fold
                scroll = bottom - top > view ? top : bottom - view;
            }
            pn.scroll = Math.max(0f, Math.min(scroll, Math.max(0f, required - panelH)));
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

        // ---- 5. the panels, topmost hit first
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
        float dx = mx - lastMx;
        float dy = my - lastMy;
        lastMx = mx;
        lastMy = my;
        if (dragSlider != null) {
            applySlider(dragSlider, mx);
            return true;
        }
        if (dragPanel != null) {
            if (!panelMoved && (Math.abs(mx - dragGrabX) > 2f || Math.abs(my - dragGrabY) > 2f)) {
                panelMoved = true;
            }
            if (panelMoved) {
                dragPanel.custom = true;
                dragPanel.x = clamp(mx - dragGrabX, 4f, Math.max(4f, screenW - dragPanel.w - 4f));
                if (!dragPanel.search) {
                    dragPanel.y = clamp(my - dragGrabY, PANEL_TOP - 6f, Math.max(PANEL_TOP, screenH - 60f));
                }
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
            if (!pn.search && pn.scrollMax > 0.5f) {
                pn.scroll = clamp(pn.scroll - delta, 0f, pn.scrollMax);
                return true;
            }
            if (pn.search) {
                return true;
            }
        }
        // outside the columns the wheel walks the panels: an open module moves along with them
        if (openName != null) {
            walkOpen(verticalAmount > 0 ? -1 : 1);
            return true;
        }
        return false;
    }

    /** Moves the open module to the next or previous one in the same column (or across columns). */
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

        // keyboard navigation works off the columns of the last frame, refreshed for the new query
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
