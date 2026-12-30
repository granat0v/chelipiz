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
import zombie.client.ui.Switch;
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
    private static final float WIN_W = 660f;
    private static final float WIN_H = 504f;
    private static final float WIN_TOP = 18f;
    /** Window left edge: on its own, with the settings panel on the left, or on the right. */
    private static final float WIN_CENTER = 150f;
    private static final float WIN_POP_LEFT = 260f;
    private static final float WIN_POP_RIGHT = 8f;
    private static final float POP_W = 244f;
    private static final float POP_LEFT = 8f;
    private static final float POP_TOP = 12f;

    private static final float TOP_H = 46f;
    private static final float TABS_H = 38f;
    private static final float TOOLS_H = 30f;
    private static final float TAB_H = 30f;
    private static final float TAB_H_ON = 33f;
    private static final float CARD_H = 96f;
    private static final float CARD_GAP = 8f;
    private static final float GRID_PAD = 10f;
    private static final int COLS = 3;

    private static final float FIELD_H = 28f;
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
    private static final float POP_HEAD_H = 62f;
    private static final float POP_BODY_PAD = 8f;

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
    private static final float DOUBLE_CLICK_SECONDS = 0.30f;
    private static final float TOAST_TIME = 2.0f;
    private static final float CONFIRM_TIME = 2.6f;
    private static final float WHEEL_TAB_GAP = 0.16f;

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

    private enum Modal {NONE, PAGES, BIND, PICKER, PROMPT, STRING}

    private enum Page {IFACE, THEMES, CONFIGS, ACCOUNTS, KEYS}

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

    private Category category = Category.VISUALS;
    private final StringBuilder query = new StringBuilder();
    private boolean searchFocused;
    private float caretTime;

    private String openName;
    private String cursorName;
    /** Module under the pointer on the grid: feeds the description line above the window. */
    private Module hoverModule;
    /** A setting under the pointer (popup or the pages modal): its description wins over the card. */
    private String hoverSetting;
    /** Hover description line: the text on screen and its fade. */
    private String hoverHint = "";
    private float hoverHintX;
    private float hoverHintW;
    private final Anim hoverHintAnim = new Anim(0f, 13f);
    private float openMix;
    private float openKick;
    private boolean openOnLeft;
    private float popScroll;
    private float popScrollMax;
    private float gridScroll;
    private float gridScrollMax;
    private float modalScroll;
    private float modalScrollMax;
    private float wheelCooldown;

    private final Anim windowX = new Anim(WIN_CENTER, 16f);
    /** Soft fade at the bottom of the card grid: content dissolves instead of cutting off. */
    private final Anim gridFade = new Anim(0f, 10f);
    private final Anim windowIn = new Anim(0f, 12f);
    private final Anim searchGlow = new Anim(0f, 16f);
    private final Anim gearGlow = new Anim(0f, 16f);
    private final Anim closeGlow = new Anim(0f, 16f);

    private float toastAge = TOAST_TIME;
    private String toast = "";
    private int toastColor;
    private boolean toastBright;
    private String confirmDelete;
    private float confirmAge;
    private String lastClickedName;
    private float lastClickAge = 99f;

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
    private final List<Hit> popHits = new ArrayList<>();
    private final List<Hit> modalHits = new ArrayList<>();
    private final List<Hit> menuHits = new ArrayList<>();
    private final List<Category> tabOrder = new ArrayList<>();
    private final List<Float> tabLeft = new ArrayList<>();
    private final List<Float> tabWidth = new ArrayList<>();

    private NumberSetting dragSlider;
    private float dragX;
    private float dragW;

    // layout of this pass (logical units)
    private float winX = WIN_CENTER;
    private float winY = WIN_TOP;
    private float winW = WIN_W;
    private float winH = WIN_H;
    private float tabsY;
    private float toolsY;
    private float gridX;
    private float gridY;
    private float gridW;
    private float gridH;
    private float cardW;
    private float searchX;
    private float searchY;
    private float searchW;
    private float gearX;
    private float gearY;
    private float popX;
    private float popY;
    private float popH;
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
                category = m.category();
                openMix = 1f;
                openKick = 1f;
                openOnLeft = cardIsOnLeft(m);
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
        Memory.setOpen(openName);
        accounts.hidden();
        ModuleManager.save();
        if (this.client != null) {
            this.client.setScreen(parent);
        }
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
        c.fill(Shape.rect(0f, 0f, w, h), Colors.alpha(scrimColor(), 0.5f * enter));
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
        say(String.format(t("%s reset to defaults"), t(m.name())), Theme.TEXT_DIM);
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
            openPopup(null);
            return true;
        }
        if (searchFocused || query.length() > 0) {
            query.setLength(0);
            searchFocused = false;
            gridScroll = 0f;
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
        if (m.name().toLowerCase(Locale.ROOT).contains(q) || t(m.name()).toLowerCase(Locale.ROOT).contains(q)) {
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

    private List<Module> listed() {
        String q = query.toString().trim().toLowerCase(Locale.ROOT);
        List<Module> out = new ArrayList<>();
        for (Module m : folderModules(category)) {
            if (hit(m, q)) {
                out.add(m);
            }
        }
        return out;
    }

    private String settingHit(Module m, String q) {
        if (q.isEmpty()) {
            return "";
        }
        if (m.name().toLowerCase(Locale.ROOT).contains(q) || t(m.name()).toLowerCase(Locale.ROOT).contains(q)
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
        if (m == null) {
            return out;
        }
        for (Setting<?> s : m.settings()) {
            if (s.isVisible()) {
                out.add(s);
            }
        }
        return out;
    }

    /** Card centre of a module against the rested window, to choose the side of its panel. */
    private boolean cardIsOnLeft(Module m) {
        float restW = WIN_W;
        float gx = clamp(WIN_CENTER, 0f, Math.max(0f, screenW - restW)) + GRID_PAD;
        float gw = restW - GRID_PAD * 2f;
        float cw = (gw - CARD_GAP * (COLS - 1)) / COLS;
        List<Module> mods = listed();
        int index = -1;
        for (int i = 0; i < mods.size(); i++) {
            if (mods.get(i) == m) {
                index = i;
                break;
            }
        }
        if (index < 0) {
            return false;
        }
        int col = index % COLS;
        float centre = gx + col * (cw + CARD_GAP) + cw * 0.5f;
        return centre <= screenW * 0.5f;
    }

    // ---------------------------------------------------------------- frame render

    @Override
    public void renderUi(Canvas c, float mx, float my, float deltaSeconds) {
        dt = Math.min(Math.max(deltaSeconds, 0f), 0.05f);
        caretTime += dt;
        promptCaret += dt;
        lastClickAge += dt;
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

        float enter = Easing.outCubic(windowIn.update(dt, 1f));
        gridFade.update(dt, modal == Modal.NONE ? 1f : 0f);

        // window position: centred on its own, or shifted to give the settings panel its side
        float extra = (screenW - DESIGN_W) * 0.5f;
        winW = WIN_W;
        winH = Math.min(WIN_H, Math.max(200f, screenH - 12f));
        winY = clamp(WIN_TOP + (screenH - DESIGN_H) * 0.5f, 6f, Math.max(6f, screenH - winH - 6f));
        float targetX = WIN_CENTER + extra;
        if (openName != null) {
            targetX = (openOnLeft ? WIN_POP_LEFT : WIN_POP_RIGHT) + extra;
        }
        winX = windowX.update(dt, clamp(targetX, 6f, Math.max(6f, screenW - winW - 6f)));

        if (openName != null) {
            openMix = Math.min(1f, openMix + dt / 0.16f);
            openKick = Math.min(1f, openKick + dt / 0.16f);
        } else {
            openMix = Math.max(0f, openMix - dt / 0.16f);
            openKick = openMix;
        }

        hits.clear();
        popHits.clear();
        modalHits.clear();
        menuHits.clear();
        hoverModule = null;
        hoverSetting = null;

        c.pushAlpha(enter);
        c.pushTranslate(0f, (1f - enter) * 12f);

        if (modal != Modal.NONE) {
            // the frame stays visible under the scrim but takes no input
            drawFrame(c, mx, my);
            popHits.clear();
            modalHits.clear();
            drawModal(c, mx, my);
            drawHoverHint(c, null);
        } else {
            drawFrame(c, mx, my);
            drawPopup(c, mx, my);
            drawMenu(c, mx, my);
            drawHoverHint(c, menuOpen() ? null : hoverModule);
            drawToast(c);
        }

        c.popAlpha();
        c.popTransform();
    }

    /**
     * The description of the module under the pointer, on one line above the window. It fades in
     * fast at the pointer, fades out and drains to a faint grey when the pointer leaves.
     */
    private void drawHoverHint(Canvas c, Module target) {
        String want = hoverSetting != null ? t(hoverSetting)
                : (target == null || target.description() == null ? "" : target.displayDescription());
        // with the pointer off the cards the line still describes the open module, pinned to the right
        boolean pinned = false;
        if (want.isEmpty()) {
            Module open = openModule();
            if (open != null && open.description() != null && !open.description().isEmpty()) {
                want = open.displayDescription();
                pinned = true;
            }
        }
        if (!want.isEmpty() && !want.equals(hoverHint)) {
            hoverHint = Fonts.TEXT.trim(want, SMALL_SIZE, Math.max(80f, winW - 48f));
            hoverHintW = Fonts.TEXT.width(hoverHint, SMALL_SIZE);
            hoverHintAnim.snap(0f);
        }
        float k = Easing.outCubic(hoverHintAnim.update(dt, want.isEmpty() ? 0f : 1f));
        if (k <= 0.004f || hoverHint.isEmpty()) {
            return;
        }
        if (pinned) {
            hoverHintX = winX + winW - GRID_PAD - hoverHintW * 0.5f - 8f;
        } else {
            hoverHintX = clamp(lastMx, winX + 14f + hoverHintW * 0.5f,
                    Math.max(winX + 14f + hoverHintW * 0.5f, winX + winW - 14f - hoverHintW * 0.5f));
        }
        float cy = Math.max(11f, winY - 7f) - 3f * k;
        float padW = hoverHintW + 18f;
        float padH = 19f;
        Shape chip = Shape.rect(hoverHintX - padW * 0.5f, cy - padH * 0.5f, padW, padH, 5f);
        c.pushAlpha(k);
        // a quiet pane keeps the line readable over the world
        c.fill(chip, Colors.lerp(opaquePanel(), Theme.TEXT, 0.04f));
        c.stroke(chip, 0.75f, Colors.alpha(Theme.TEXT, 0.14f));
        c.textCentered(Fonts.TEXT, hoverHint, hoverHintX, cy, SMALL_SIZE,
                Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, k));
        c.popAlpha();
    }

    private void drawFrame(Canvas c, float mx, float my) {
        Shape win = Shape.rect(winX, winY, winW, winH, Theme.RADIUS);
        Glass.pane(c, win, 30f);
        c.pushClip(winX, winY, winW, winH);

        // ---- top bar: logo, wordmark, search, gear
        float topCy = winY + TOP_H * 0.5f;
        float brandX = winX + GRID_PAD + 2f;
        c.icon(Icons.LOGO, brandX + 6f, topCy, 16f, Theme.accent);
        float brandW = c.text(Fonts.TEXT_BOLD, "Zombie", brandX + 19f, topCy, BRAND_SIZE, Theme.TEXT);
        float tailX = brandX + 19f + brandW;

        gearX = winX + winW - GRID_PAD - FIELD_H;
        gearY = topCy - FIELD_H * 0.5f;
        boolean overGear = inside(mx, my, gearX, gearY, FIELD_H, FIELD_H);
        float gg = gearGlow.update(dt, overGear ? 1f : 0f);
        if (gg > 0.01f) {
            c.rect(gearX, gearY, FIELD_H, FIELD_H, 8f, Colors.alpha(Theme.SURFACE_HOVER, gg));
        }
        c.icon(Icons.SETTINGS, gearX + FIELD_H * 0.5f, topCy, 13f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, gg));
        if (overGear) {
            cursor = StandardCursors.POINTING_HAND;
        }
        hits.add(new Hit(gearX, gearY, FIELD_H, FIELD_H, () -> openPages(Page.IFACE)));

        searchW = Math.min(196f, Math.max(100f, gearX - 9f - (tailX + 14f)));
        searchX = gearX - 9f - searchW;
        searchY = topCy - FIELD_H * 0.5f;
        drawSearch(c, mx, my);

        // ---- folder: the body is one sheet that starts under the tab row, and the active tab is
        // the tongue that rises out of its top edge — same colour, no seam between them
        tabsY = winY + TOP_H;
        float bodyTop = tabsY + TABS_H;
        Shape sheet = Shape.rect(winX + 1f, bodyTop, winW - 2f, winY + winH - bodyTop - 1f, 0f)
                .radii(0f, 0f, Theme.RADIUS - 1f, Theme.RADIUS - 1f);
        c.fill(sheet, folderSheet());
        drawTabs(c, mx, my);

        // ---- tools strip while searching
        String q = query.toString().trim();
        toolsY = tabsY + TABS_H;
        List<Module> mods = listed();
        float gridTop = toolsY;
        if (!q.isEmpty()) {
            float tCy = toolsY + TOOLS_H * 0.5f;
            c.text(Fonts.TEXT, String.format(t("%d found"), mods.size()), winX + GRID_PAD + 2f, tCy, SMALL_SIZE,
                    Theme.TEXT_FAINT);
            String clear = t("Reset");
            float cw = Fonts.TEXT_BOLD.width(clear, SMALL_SIZE) + 14f;
            float cx0 = winX + winW - GRID_PAD - cw;
            boolean overClear = inside(mx, my, cx0, toolsY + 4f, cw, TOOLS_H - 8f);
            if (overClear) {
                c.rect(cx0, toolsY + 4f, cw, TOOLS_H - 8f, 6f, Theme.SURFACE_HOVER);
                cursor = StandardCursors.POINTING_HAND;
            }
            c.textCentered(Fonts.TEXT_BOLD, clear, cx0 + cw * 0.5f, tCy, SMALL_SIZE,
                    overClear ? Theme.TEXT : Theme.TEXT_DIM);
            hits.add(new Hit(cx0, toolsY + 4f, cw, TOOLS_H - 8f, () -> {
                query.setLength(0);
                gridScroll = 0f;
            }));
            c.rect(winX + GRID_PAD, toolsY + TOOLS_H - 1f, winW - GRID_PAD * 2f, 1f, 0f, Theme.HAIRLINE);
            gridTop += TOOLS_H;
        }

        // ---- card grid
        gridX = winX + GRID_PAD;
        gridW = winW - GRID_PAD * 2f;
        gridY = gridTop;
        gridH = Math.max(40f, winY + winH - gridY);
        cardW = (gridW - CARD_GAP * (COLS - 1)) / COLS;
        int rowsN = (mods.size() + COLS - 1) / COLS;
        float content = rowsN > 0 ? rowsN * (CARD_H + CARD_GAP) - CARD_GAP + 24f : 0f;
        gridScrollMax = Math.max(0f, content - gridH);
        gridScroll = clamp(gridScroll, 0f, gridScrollMax);
        drawCards(c, mods, q, mx, my);
        if (gridScrollMax > 0.5f) {
            // the last row dissolves into the sheet instead of being cut by its edge
            float fade = 28f * gridFade.get();
            int sheetCol = folderSheet();
            c.gradientV(Shape.rect(gridX, gridY + gridH - fade, gridW, fade, 0f),
                    Colors.alpha(sheetCol, 0f), Colors.alpha(sheetCol, 0.95f));
        }

        c.popClip();
        c.stroke(win, 0.75f, Colors.alpha(Theme.TEXT, 0.10f));
    }

    private void drawSearch(Canvas c, float mx, float my) {
        boolean focused = searchFocused && modal == Modal.NONE && openName == null;
        boolean over = inside(mx, my, searchX, searchY, searchW, FIELD_H) && modal == Modal.NONE && !menuOpen();
        float glow = searchGlow.update(dt, over || focused ? 1f : 0f);
        Shape field = Shape.rect(searchX, searchY, searchW, FIELD_H, 8f);
        c.fill(field, Colors.lerp(folderSheet(), 0xFF000000, Theme.DARK ? 0.35f : 0f));
        if (Theme.DARK) {
            c.fill(field, Colors.alpha(Theme.TEXT, 0.03f + glow * 0.04f));
        }
        if (focused) {
            c.stroke(field, 1f, Colors.alpha(Theme.accent, 0.55f));
        } else if (glow > 0.01f) {
            c.stroke(field, 0.8f, Colors.alpha(Theme.TEXT, 0.14f * glow));
        }
        float cy = searchY + FIELD_H * 0.5f;
        c.icon(Icons.SEARCH, searchX + 13f, cy, 10f, focused ? Theme.accent : Theme.TEXT_FAINT);
        String text = query.toString();
        float tx = searchX + 25f;
        float clipW = Math.max(10f, searchW - (text.isEmpty() ? 34f : 48f));
        c.pushClip(tx, searchY, clipW, FIELD_H);
        if (text.isEmpty()) {
            c.text(Fonts.TEXT, t("Search..."), tx, cy, SMALL_SIZE, Theme.TEXT_FAINT);
        }
        float adv = c.text(Fonts.TEXT, text, tx, cy, SMALL_SIZE, Theme.TEXT);
        if (focused && (caretTime % 1f) < 0.55f) {
            c.rect(tx + adv + 1f, cy - 5.5f, 1f, 11f, 0.5f, Theme.accent);
        }
        c.popClip();
        hits.add(new Hit(searchX, searchY, searchW - (text.isEmpty() ? 0f : 22f), FIELD_H, () -> {
            searchFocused = true;
            caretTime = 0f;
        }));
        if (!text.isEmpty()) {
            float clX = searchX + searchW - 22f;
            boolean overClear = inside(mx, my, clX, searchY, 22f, FIELD_H);
            c.icon(Icons.CLOSE, clX + 11f, cy, 9.5f, overClear ? Theme.TEXT : Theme.TEXT_FAINT);
            if (overClear) {
                cursor = StandardCursors.POINTING_HAND;
            }
            hits.add(new Hit(clX, searchY, 22f, FIELD_H, () -> {
                query.setLength(0);
                gridScroll = 0f;
            }));
        }
        if (over) {
            cursor = StandardCursors.IBEAM;
        }
    }

    /**
     * Folder tabs. The strip is opaque across the whole width, so nothing from behind shows
     * through the empty tail; the active tab is a tongue that rises out of the body's top edge,
     * and the strip and the body are the same sheet, so the tongue joins it without a seam.
     */
    private void drawTabs(Canvas c, float mx, float my) {
        tabOrder.clear();
        tabLeft.clear();
        tabWidth.clear();
        float x = winX + GRID_PAD;
        float bottom = tabsY + TABS_H;
        float labelSize = 11.5f;
        int sheet = folderSheet();
        c.rect(winX + 1f, tabsY, winW - 2f, TABS_H + 1f, 0f, sheet);
        for (Category cat : Category.values()) {
            String title = t(cat.title());
            float tw = Math.max(84f, Fonts.TEXT_BOLD.width(title, labelSize) + 40f);
            if (x + tw > winX + winW - GRID_PAD) {
                break;
            }
            boolean active = cat == category;
            float th = active ? TAB_H_ON : TAB_H;
            float ty = bottom - th;
            boolean over = inside(mx, my, x, ty, tw, TAB_H + 4f);
            Shape tab = Shape.rect(x, ty, tw, th, 0f).radii(8f, 8f, 0f, 0f);
            if (active) {
                c.fill(tab, sheet);
                // fill the body edge in the tongue's column so the two sheets meet
                c.rect(x, bottom - 1f, tw, 2f, 0f, sheet);
            } else if (over) {
                c.fill(tab, Colors.lerp(sheet, Theme.TEXT, Theme.DARK ? 0.06f : 0.03f));
            }
            float cy = ty + th * 0.5f;
            c.icon(cat.icon(), x + 15f, cy, 12f, active ? Theme.accent : (over ? Theme.TEXT : Theme.TEXT_DIM));
            c.text(Fonts.TEXT_BOLD, title, x + 26f, cy, labelSize, active || over ? Theme.TEXT : Theme.TEXT_DIM);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            tabOrder.add(cat);
            tabLeft.add(x);
            tabWidth.add(tw);
            final Category target = cat;
            hits.add(new Hit(x, ty, tw, TAB_H + 4f, () -> selectCategory(target)));
            x += tw + 2f;
        }
    }

    private void selectCategory(Category target) {
        if (target == category) {
            return;
        }
        category = target;
        gridScroll = 0f;
        closeMenu();
        Module m = openModule();
        if (m != null && m.category() != target) {
            openPopup(null);
        }
    }

    private Category tabAt(float mx, float my) {
        for (int i = 0; i < tabOrder.size(); i++) {
            if (inside(mx, my, tabLeft.get(i), tabsY, tabWidth.get(i), TABS_H + 4f)) {
                return tabOrder.get(i);
            }
        }
        return null;
    }

    private void drawCards(Canvas c, List<Module> mods, String q, float mx, float my) {
        c.pushClip(gridX - 2f, gridY, gridW + 4f, gridH);
        if (mods.isEmpty()) {
            float cx = gridX + gridW * 0.5f;
            float cy = gridY + Math.min(gridH, 210f) * 0.5f;
            boolean searching = !q.isEmpty();
            c.icon(searching ? Icons.SEARCH : Icons.FOLDER, cx, cy - 22f, 20f, Theme.TEXT_FAINT);
            c.textCentered(Fonts.TEXT_BOLD, searching ? t("Nothing found") : t("No modules here yet"), cx, cy,
                    13f, Theme.TEXT_DIM);
            c.textCentered(Fonts.TEXT,
                    searching ? t("Check the query or reset it") : t("Right-click the folder tab: hidden modules come back from there"),
                    cx, cy + 17f, DESC_SIZE, Theme.TEXT_FAINT);
            c.popClip();
            return;
        }
        String low = q.toLowerCase(Locale.ROOT);
        float y0 = gridY + 10f - gridScroll;
        for (int i = 0; i < mods.size(); i++) {
            int col = i % COLS;
            int row = i / COLS;
            float x = gridX + col * (cardW + CARD_GAP);
            float y = y0 + row * (CARD_H + CARD_GAP);
            if (y + CARD_H < gridY - 6f || y > gridY + gridH + 6f) {
                continue;
            }
            drawCard(c, mods.get(i), x, y, mx, my, low);
        }
        c.popClip();

        if (gridScrollMax > 0.5f) {
            float barH = Math.max(24f, gridH * (gridH / (gridH + gridScrollMax)));
            float barY = gridY + (gridH - barH) * (gridScroll / gridScrollMax);
            boolean overGrid = inside(mx, my, gridX, gridY, gridW, gridH);
            c.rect(winX + winW - 4f, gridY, 2f, gridH, 1f, Colors.alpha(Theme.HAIRLINE, 0.4f));
            c.rect(winX + winW - 4f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, overGrid ? 0.85f : 0.45f));
        }
    }

    /**
     * One entry of the folder: a quiet panel on the sheet. No outline until the pointer is on it
     * or the module is open, so a column of cards reads as a list of files rather than boxes.
     * Rows share one rhythm: 12 above the name, 12 below the footer, the description between.
     */
    private void drawCard(Canvas c, Module m, float x, float y, float mx, float my, String low) {
        boolean on = m.isEnabled();
        boolean opened = m.name().equals(openName);
        boolean over = inside(mx, my, x, y, cardW, CARD_H) && modal == Modal.NONE && !menuOpen();
        int base = cardSurface();
        int bg = base;
        if (on) {
            bg = Colors.lerp(base, Theme.accent, over ? 0.15f : 0.11f);
        } else if (over) {
            bg = Colors.lerp(base, Theme.TEXT, 0.045f);
        }
        Shape card = Shape.rect(x, y, cardW, CARD_H, 8f);
        c.fill(card, bg);
        if (opened) {
            c.stroke(card, 1f, Colors.alpha(Theme.accent, 0.85f));
        } else if (over) {
            c.stroke(card, 0.85f, Colors.alpha(Theme.TEXT, 0.18f));
        }
        if (m.name().equals(cursorName)) {
            c.stroke(card, 1f, Colors.alpha(Theme.TEXT, 0.30f));
        }

        float pad = 12f;
        float topCy = y + 21f;
        float swW = 24f;
        float swH = 14f;
        float swX = x + cardW - pad - swW;
        float swY = topCy - swH * 0.5f;
        String name = Fonts.TEXT_BOLD.trim(t(m.name()), NAME_SIZE, Math.max(24f, swX - 10f - (x + pad)));
        c.text(Fonts.TEXT_BOLD, name, x + pad, topCy, NAME_SIZE, on || over || opened ? Theme.TEXT : Theme.TEXT_DIM);
        Switch.draw(c, swX, swY, swW, swH, on ? 1f : 0f, over ? 1f : 0f);

        List<String> lines = wrapText(m.displayDescription(), DESC_SIZE, cardW - pad * 2f, 2);
        float descCy = y + 42f;
        for (int i = 0; i < lines.size(); i++) {
            c.text(Fonts.TEXT, lines.get(i), x + pad, descCy + i * 13.5f, DESC_SIZE, Theme.TEXT_DIM);
        }

        float footCy = y + CARD_H - 20f;
        String bind = bindLabel(m);
        float right = x + cardW - pad;
        if (!bind.isEmpty()) {
            float kw = Fonts.MONO.width(bind, KEYCAP_SIZE) + 10f;
            float kx = right - kw;
            c.fill(Shape.rect(kx, footCy - KEYCAP_H * 0.5f, kw, KEYCAP_H, 4f), Colors.alpha(Theme.TEXT, 0.10f));
            c.textCentered(Fonts.MONO, bind, kx + kw * 0.5f, footCy, KEYCAP_SIZE, Theme.TEXT_DIM);
            right = kx - 6f;
        }
        String matched = settingHit(m, low);
        if (!matched.isEmpty()) {
            float metaW = Math.max(20f, right - (x + pad));
            c.text(Fonts.TEXT, Fonts.TEXT.trim(matched, META_SIZE, metaW), x + pad, footCy, META_SIZE,
                    Theme.accent);
        }

        if (over) {
            cursor = StandardCursors.POINTING_HAND;
            hoverModule = m;
        }
        final float fSwX = swX;
        final float fSwY = swY;
        hits.add(new Hit(x, y, cardW, CARD_H, () -> onCardPress(m, fSwX, fSwY, swW, swH)));
    }

    private void onCardPress(Module m, float swX, float swY, float swW, float swH) {
        if (inside(lastMx, lastMy, swX - 4f, swY - 6f, swW + 8f, swH + 12f)) {
            toggleModule(m, !m.isEnabled());
            return;
        }
        boolean same = m.name().equals(lastClickedName) && lastClickAge <= DOUBLE_CLICK_SECONDS;
        lastClickedName = m.name();
        lastClickAge = 0f;
        if (same) {
            toggleModule(m, !m.isEnabled());
            return;
        }
        if (m.name().equals(openName)) {
            openPopup(null);
        } else {
            openPopup(m.name());
        }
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

    private static int cardSurface() {
        return Theme.DARK ? Colors.withAlpha(Colors.lerp(folderSheet(), Theme.TEXT, 0.075f), 0xFF)
                : Theme.SURFACE;
    }

    /**
     * The folder sheet: the recessed surface the tabs and the cards sit on. Opaque on purpose —
     * a translucent sheet let the world show through the body while the top bar stayed solid.
     */
    private static int folderSheet() {
        return Theme.DARK ? Colors.withAlpha(Colors.lerp(Theme.WELL, 0xFF000000, 0.25f), 0xFF)
                : Theme.SURFACE;
    }

    // ---------------------------------------------------------------- settings panel (popup)

    private void openPopup(String name) {
        if (name == null) {
            openName = null;
            openKick = 0f;
            popScroll = 0f;
            Memory.setOpen(null);
            return;
        }
        Module m = byName(name);
        if (m == null || !inFolder(m)) {
            return;
        }
        boolean changed = !name.equals(openName);
        if (changed) {
            openKick = 0f;
            popScroll = 0f;
        }
        openName = name;
        openOnLeft = cardIsOnLeft(m);
        Memory.setOpen(name);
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

    private float settingsBodyHeight(Module m, float w) {
        List<Setting<?>> list = visibleSettings(m);
        if (list.isEmpty()) {
            return 52f;
        }
        float h = POP_BODY_PAD;
        for (int i = 0; i < list.size(); i++) {
            h += settingHeight(list.get(i), w) + (i < list.size() - 1 ? 5f : 0f);
        }
        return h + 8f;
    }

    private void drawPopup(Canvas c, float mx, float my) {
        Module m = openModule();
        if (m == null || openMix <= 0.001f) {
            return;
        }
        float extra = (screenW - DESIGN_W) * 0.5f;
        float bodyH = settingsBodyHeight(m, POP_W - 20f);
        float maxH = Math.min(screenH - POP_TOP * 2f, 516f);
        popH = Math.min(maxH, POP_HEAD_H + bodyH);
        popX = openOnLeft ? POP_LEFT + extra : Math.max(POP_LEFT, screenW - 8f - POP_W - extra);
        popY = clamp(winY - 4f, POP_TOP, Math.max(POP_TOP, screenH - popH - POP_TOP));

        float viewH = Math.max(0f, popH - POP_HEAD_H);
        popScrollMax = Math.max(0f, bodyH - viewH);
        popScroll = clamp(popScroll, 0f, popScrollMax);

        float alpha = Easing.outCubic(openMix);
        float kick = Easing.outCubic(openKick);
        float slide = (1f - kick) * (openOnLeft ? -8f : 8f);

        c.pushAlpha(alpha);
        c.pushTranslate(slide, 0f);
        Shape panel = Shape.rect(popX, popY, POP_W, popH, Theme.RADIUS);
        // the settings panel replaces the window's width, so it reads as its own surface
        c.shadow(panel, 28f, Theme.SHADOW, true);
        c.fill(panel, opaquePanel());
        c.stroke(panel, 0.8f, Colors.alpha(Theme.TEXT, 0.13f));

        c.pushClip(popX, popY, POP_W, popH);

        // head: name, switch, close
        float hx = popX + 12f;
        float hcy = popY + 19f;
        float closeX = popX + POP_W - 10f - 22f;
        float closeY = hcy - 11f;
        float swX = closeX - 6f - 24f;
        float swY = hcy - 7f;
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(t(m.name()), POP_NAME_SIZE, Math.max(20f, swX - 8f - hx)), hx,
                hcy, POP_NAME_SIZE, Theme.TEXT);
        boolean overSw = inside(mx, my, swX - 4f, swY - 5f, 32f, 24f) && modal == Modal.NONE;
        Switch.draw(c, swX, swY, 24f, 14f, m.isEnabled() ? 1f : 0f, overSw ? 1f : 0f);
        popHits.add(new Hit(swX - 4f, swY - 5f, 32f, 24f, () -> toggleModule(m, !m.isEnabled())));
        boolean overClose = inside(mx, my, closeX, closeY, 22f, 22f);
        float cg = closeGlow.update(dt, overClose ? 1f : 0f);
        if (cg > 0.01f) {
            c.rect(closeX, closeY, 22f, 22f, 6f, Colors.alpha(Theme.SURFACE_HOVER, cg));
        }
        c.icon(Icons.CLOSE, closeX + 11f, hcy, 10f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, cg));
        if (overClose) {
            cursor = StandardCursors.POINTING_HAND;
        }
        popHits.add(new Hit(closeX, closeY, 22f, 22f, () -> openPopup(null)));

        // actions: bind, reset
        float ay = popY + 43f;
        String bind = bindLabel(m);
        String bindText = bind.isEmpty() ? t("Bind key") : bind;
        float bw = Fonts.TEXT_BOLD.width(bindText, SMALL_SIZE);
        boolean overBind = inside(mx, my, hx, ay - 10f, bw + 6f, 20f);
        c.text(Fonts.TEXT_BOLD, bindText, hx, ay, SMALL_SIZE,
                overBind ? Theme.TEXT : (bind.isEmpty() ? Theme.TEXT_FAINT : Theme.TEXT_DIM));
        c.rect(hx, ay + 8f, bw, 1f, 0.5f, overBind ? Colors.alpha(Theme.TEXT, 0.36f) : Theme.HAIRLINE);
        if (overBind) {
            cursor = StandardCursors.POINTING_HAND;
        }
        popHits.add(new Hit(hx, ay - 10f, bw + 6f, 20f, () -> startBind(m)));

        String reset = t("Reset");
        float rw = Fonts.TEXT_BOLD.width(reset, SMALL_SIZE);
        float rx = hx + bw + 14f;
        boolean overReset = inside(mx, my, rx, ay - 10f, rw + 6f, 20f);
        c.text(Fonts.TEXT_BOLD, reset, rx, ay, SMALL_SIZE, overReset ? Theme.TEXT : Theme.TEXT_DIM);
        c.rect(rx, ay + 8f, rw, 1f, 0.5f, overReset ? Colors.alpha(Theme.TEXT, 0.36f) : Theme.HAIRLINE);
        if (overReset) {
            cursor = StandardCursors.POINTING_HAND;
        }
        popHits.add(new Hit(rx, ay - 10f, rw + 6f, 20f, () -> resetModule(m)));

        c.rect(popX + 12f, popY + 58f, POP_W - 24f, 1f, 0f, Theme.HAIRLINE);

        // body
        float bodyTop = popY + POP_HEAD_H;
        c.pushClip(popX + 1f, bodyTop, POP_W - 2f, Math.max(0f, viewH));
        drawSettings(c, visibleSettings(m), popX + 10f, bodyTop + POP_BODY_PAD - popScroll, POP_W - 20f, mx, my, popHits);
        c.popClip();
        if (popScrollMax > 0.5f) {
            float barH = Math.max(24f, viewH * (viewH / (viewH + popScrollMax)));
            float barY = bodyTop + (viewH - barH) * (popScroll / popScrollMax);
            boolean over = inside(mx, my, popX, popY, POP_W, popH);
            c.rect(popX + POP_W - 4f, bodyTop, 2f, viewH, 1f, Colors.alpha(Theme.HAIRLINE, 0.4f));
            c.rect(popX + POP_W - 4f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, over ? 0.85f : 0.45f));
        }
        c.popClip();
        c.popTransform();
        c.popAlpha();
    }

    /** Draws the visible settings; returns the height consumed. Hits go to {@code out}. */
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
        Shape row = Shape.rect(x, y, w, METER_H, 8f);
        c.fill(row, Colors.lerp(cardSurface(), Theme.TEXT, hover * 0.09f));
        c.stroke(row, 0.75f, Colors.alpha(Theme.HAIRLINE, 0.9f));
    }

    private void drawNumber(Canvas c, NumberSetting num, float x, float y, float w, float mx, float my, List<Hit> out) {
        boolean over = inside(mx, my, x, y, w, METER_H);
        meterBase(c, x, y, w, over ? 1f : 0f);
        float cy = y + METER_H * 0.5f;
        String value = num.format() + num.suffix();
        float valW = Fonts.MONO.width(value, METER_NAME_SIZE);
        c.text(Fonts.TEXT, Fonts.TEXT.trim(num.label(), METER_NAME_SIZE, w - 20f - valW - 8f), x + 10f, cy,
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
            c.fill(Shape.rect(x, y, w, METER_H, 8f), Colors.alpha(Theme.accent, 0.10f));
        }
        float cy = y + METER_H * 0.5f;
        c.text(Fonts.TEXT, Fonts.TEXT.trim(bool.label(), METER_NAME_SIZE, w - 20f - 42f), x + 10f, cy,
                METER_NAME_SIZE, on || over ? Theme.TEXT : Theme.TEXT_DIM);
        c.textRight(Fonts.TEXT_BOLD, on ? t("on") : t("off"), x + w - 10f, cy, METER_NAME_SIZE,
                on ? Theme.accent : Theme.TEXT_FAINT);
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
        float valW = Fonts.TEXT_BOLD.width(value, METER_NAME_SIZE) + 10f;
        c.text(Fonts.TEXT, Fonts.TEXT.trim(mode.label(), METER_NAME_SIZE, w - 20f - valW - 12f), x + 10f, cy,
                METER_NAME_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
        c.textRight(Fonts.TEXT_BOLD, value, x + w - 10f, cy, METER_NAME_SIZE, over ? Theme.TEXT : Theme.TEXT_DIM);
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
        Shape row = Shape.rect(x, y, w, h, 8f);
        c.fill(row, cardSurface());
        c.stroke(row, 0.75f, Colors.alpha(Theme.HAIRLINE, 0.9f));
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
            Shape chip = Shape.rect(cx, cy - CHIP_H * 0.5f, cw, CHIP_H, 6f);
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
        Shape swatch = Shape.rect(sx, cy - sw * 0.5f, sw, sw, 4f);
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
        Shape row = Shape.rect(x, y, w, METER_H + 4f, 8f);
        c.fill(row, busy ? Colors.alpha(Theme.accent, 0.16f)
                : Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, over ? 1f : 0f));
        c.stroke(row, 0.8f, busy ? Colors.alpha(Theme.accent, 0.45f) : Theme.HAIRLINE);
        float cy = y + (METER_H + 4f) * 0.5f;
        String label = busy ? t(action.busyText()) : action.label();
        float tw = Fonts.TEXT_BOLD.width(label, BODY_SIZE);
        float tx = x + (w - (tw + 16f)) * 0.5f;
        c.icon(action.icon(), tx + 5f, cy, 11f, busy ? Theme.accent : Theme.TEXT_DIM);
        c.text(Fonts.TEXT_BOLD, label, tx + 15f, cy, BODY_SIZE, busy ? Theme.accent : Theme.TEXT);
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
        float rise = (1f - Easing.outCubic(Easing.clamp01(toastAge * 6f))) * 6f;
        float w = Fonts.TEXT_BOLD.width(toast, SMALL_SIZE) + 24f;
        float x = (screenW - w) * 0.5f;
        float y = screenH - 48f + rise;
        c.pushAlpha(a);
        Shape pill = Shape.rect(x, y, w, BTN_H, 8f);
        Glass.pane(c, pill, 16f);
        c.textCentered(Fonts.TEXT_BOLD, toast, screenW * 0.5f, y + BTN_H * 0.5f, SMALL_SIZE,
                toastBright ? Theme.TEXT : toastColor);
        c.popAlpha();
    }

    private void drawMenu(Canvas c, float mx, float my) {
        if (!menuOpen()) {
            return;
        }
        // the menu sits over the cards: lift it with a shadow and an opaque body, not more glass
        Shape box = Shape.rect(menuX, menuY, menuW, menuH, 9f);
        c.shadow(box, 18f, Theme.SHADOW, true);
        c.fill(box, opaquePanel());
        c.stroke(box, 0.8f, Colors.alpha(Theme.TEXT, 0.16f));
        float y = menuY + 5f;
        for (int i = 0; i < menuItems.size(); i++) {
            MenuItem item = menuItems.get(i);
            if (item.separator) {
                c.rect(menuX + 4f, y + 5f, menuW - 8f, 1f, 0f, Theme.HAIRLINE);
                y += 11f;
                continue;
            }
            boolean over = inside(mx, my, menuX + 5f, y, menuW - 10f, MENU_ITEM_H - 2f) && !item.disabled;
            if (over) {
                c.rect(menuX + 5f, y, menuW - 10f, MENU_ITEM_H - 2f, 6f, Theme.SURFACE_HOVER);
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
                say(t(m.name()) + " — " + t("Show in folder"));
            }));
        } else {
            items.add(MenuItem.of(t("Hide from folder"), () -> {
                Memory.setHidden(m.name(), true);
                if (m.name().equals(openName)) {
                    openPopup(null);
                }
                say(t(m.name()) + " — " + t("Hide from folder"));
            }));
        }
        openMenu(mx, my, items);
    }

    private void folderMenu(Category cat, float mx, float my) {
        List<Module> mods = folderModules(cat);
        List<Module> hiddenHere = hiddenModules(cat);
        if (mods.isEmpty() && hiddenHere.isEmpty()) {
            return;
        }
        boolean anyOn = false;
        for (Module m : mods) {
            if (m.isEnabled()) {
                anyOn = true;
                break;
            }
        }
        List<MenuItem> items = new ArrayList<>();
        items.add(MenuItem.of(t("Enable all"), () -> {
            for (Module m : mods) {
                toggleModule(m, true);
            }
            say(t(cat.title()) + " — " + t("on"));
        }));
        if (!mods.isEmpty()) {
            items.add(MenuItem.off(t("Disable all"), !anyOn, () -> {
                for (Module m : mods) {
                    toggleModule(m, false);
                }
                say(t(cat.title()) + " — " + t("off"));
            }));
        }
        if (!hiddenHere.isEmpty()) {
            items.add(MenuItem.of(String.format(t("Show hidden (%d)"), hiddenHere.size()), () -> {
                for (Module m : hiddenHere) {
                    Memory.setHidden(m.name(), false);
                }
                say(String.format(t("Back in the folder: %d"), hiddenHere.size()));
            }));
        }
        openMenu(mx, my, items);
    }

    // ---------------------------------------------------------------- modal dispatch

    private void openPages(Page p) {
        closeMenu();
        modal = Modal.PAGES;
        page = p;
        modalScroll = 0f;
        promptError = "";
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

        Shape box = Shape.rect(modalX, modalY, modalW, modalH, Theme.RADIUS);
        c.shadow(box, 32f, Theme.SHADOW, true);
        c.fill(box, opaquePanel());
        c.stroke(box, 0.9f, Colors.alpha(Theme.TEXT, 0.16f));
        c.pushClip(modalX, modalY, modalW, modalH);

        c.text(Fonts.TEXT_BOLD, t("Settings"), modalX + 18f, modalY + 25f, TITLE_SIZE, Theme.TEXT);
        float clX = modalX + modalW - 12f - ICON_BTN;
        float clY = modalY + 12f;
        boolean overClose = inside(mx, my, clX, clY, ICON_BTN, ICON_BTN);
        if (overClose) {
            c.rect(clX, clY, ICON_BTN, ICON_BTN, 7f, Theme.SURFACE_HOVER);
            cursor = StandardCursors.POINTING_HAND;
        }
        c.icon(Icons.CLOSE, clX + ICON_BTN * 0.5f, clY + ICON_BTN * 0.5f, 11f,
                overClose ? Theme.TEXT : Theme.TEXT_FAINT);
        modalHits.add(new Hit(clX, clY, ICON_BTN, ICON_BTN, this::closeModal));

        // pages: one segmented strip under the title — the current page sits on a raised segment
        float chipX = modalX + 18f;
        float chipY = modalY + 45f;
        float segTotal = 0f;
        for (Page p : Page.values()) {
            segTotal += Fonts.TEXT_BOLD.width(t(pageTitle(p)), SMALL_SIZE) + 30f;
        }
        Shape strip = Shape.rect(chipX, chipY, segTotal, CHIP_H, 8f);
        c.fill(strip, Colors.lerp(opaquePanel(), 0xFF000000, Theme.DARK ? 0.35f : 0f));
        c.stroke(strip, 0.75f, Colors.alpha(Theme.TEXT, 0.10f));
        for (Page p : Page.values()) {
            String label = t(pageTitle(p));
            float cw = Fonts.TEXT_BOLD.width(label, SMALL_SIZE) + 30f;
            boolean on = p == page;
            boolean over = inside(mx, my, chipX, chipY, cw, CHIP_H);
            if (on) {
                c.fill(Shape.rect(chipX + 2f, chipY + 2f, cw - 4f, CHIP_H - 4f, 6f),
                        Colors.lerp(opaquePanel(), Theme.accent, 0.16f));
            } else if (over) {
                c.fill(Shape.rect(chipX + 2f, chipY + 2f, cw - 4f, CHIP_H - 4f, 6f), Colors.alpha(Theme.TEXT, 0.06f));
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
                if (target != Page.ACCOUNTS) {
                    accounts.hidden();
                }
            }));
            chipX += cw;
        }

        bodyX = modalX + 18f;
        bodyW = modalW - 36f;
        bodyY = modalY + 45f + CHIP_H + 14f;
        bodyH = Math.max(60f, modalY + modalH - 18f - bodyY);
        c.pushClip(bodyX - 2f, bodyY, bodyW + 4f, bodyH);
        switch (page) {
            case IFACE -> drawIfacePage(c, mx, my);
            case THEMES -> drawThemesPage(c, mx, my);
            case CONFIGS -> drawConfigsPage(c, mx, my);
            case ACCOUNTS -> drawAccountsPage(c, mx, my);
            case KEYS -> drawKeysPage(c, mx, my);
        }
        if (modalScrollMax > 0.5f) {
            // the page dissolves into the modal instead of being cut by its edge
            float fade = 26f * gridFade.get();
            c.gradientV(Shape.rect(bodyX - 2f, bodyY + bodyH - fade, bodyW + 4f, fade, 0f),
                    Colors.alpha(opaquePanel(), 0f), Colors.alpha(opaquePanel(), 1f));
        }
        c.popClip();
        c.popClip();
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

    private String pageTitle(Page p) {
        return switch (p) {
            case IFACE -> "Interface";
            case THEMES -> "Themes";
            case CONFIGS -> "Configs";
            case ACCOUNTS -> "Accounts";
            case KEYS -> "Keys";
        };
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
        float cy = bodyY + 8f - modalScroll;
        Module iface = byName("Interface");
        Module commands = byName("Commands");
        if (iface != null) {
            cy += hint(c, x, cy, w, t("Applied to the ClickGUI and the HUD"));
            cy += drawSettings(c, visibleSettings(iface), x, cy, w, mx, my, modalHits);
            cy += 8f;
        }
        Module gui = byName("ClickGUI");
        if (gui != null) {
            cy += hint(c, x, cy, w, t("Opens the ClickGUI on a key"));
            drawBindRow(c, gui.bind(), x, cy, w, mx, my, modalHits);
            cy += METER_H + 8f;
        }
        if (commands != null) {
            cy += hint(c, x, cy, w, t("Chat commands of the client"));
            cy += drawSettings(c, visibleSettings(commands), x, cy, w, mx, my, modalHits);
        }
        float content = cy - (bodyY + 8f) + modalScroll + 10f;
        modalScrollMax = Math.max(0f, content - bodyH + 8f);
        modalScroll = clamp(modalScroll, 0f, modalScrollMax);
        drawPageScrollbar(c);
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
                c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(t(m.name()), ROW_NAME_SIZE, textW), tx, mid - 7f,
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
            return t("Mouse button") + " — " + t(bindModule.name());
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
            say(t(bindModule.name()) + " → " + KeyNames.name(code), Theme.accent);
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
            say(String.format(t("Removed bind from %s"), t(bindModule.name())), Theme.TEXT_DIM);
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
        Shape box = Shape.rect(modalX, modalY, mw, mh, Theme.RADIUS);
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
        Shape box = Shape.rect(modalX, modalY, mw, mh, Theme.RADIUS);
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
        Shape box = Shape.rect(modalX, modalY, mw, mh, Theme.RADIUS);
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
                ? "" : promptSetting.getDescription();
        float mw = Math.min(340f, screenW - 24f);
        float mh = 132f;
        modalW = mw;
        modalH = mh;
        modalX = (screenW - mw) * 0.5f;
        modalY = (screenH - mh) * 0.5f;
        Shape box = Shape.rect(modalX, modalY, mw, mh, Theme.RADIUS);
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

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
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
                // the left button belongs to the interface: refuse it in the modal title area, buttons act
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
                            return true;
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

        // ---- 3. the right button: module menu on a card, folder menu on a tab
        if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
            Module card = cardAt(mx, my);
            if (card != null) {
                moduleMenu(card, mx, my);
                return true;
            }
            Category tab = tabAt(mx, my);
            if (tab != null) {
                folderMenu(tab, mx, my);
                return true;
            }
            return true;
        }

        // ---- 4. other mouse buttons: a module bound to this button toggles inside the frame
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            toggleByMouseBind(button);
            return true;
        }

        // ---- 5. the settings panel over the frame
        if (openName != null) {
            for (int i = popHits.size() - 1; i >= 0; i--) {
                Hit h = popHits.get(i);
                if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                    h.action.run();
                    return true;
                }
            }
        }

        // ---- 6. the frame itself
        for (int i = hits.size() - 1; i >= 0; i--) {
            Hit h = hits.get(i);
            if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                h.action.run();
                return true;
            }
        }

        // ---- 7. empty space: closes the panel, drops the search focus
        if (openName != null && !inside(mx, my, popX, popY, POP_W, popH)) {
            openPopup(null);
            return true;
        }
        if (!inside(mx, my, searchX, searchY, searchW, FIELD_H)) {
            searchFocused = false;
        }
        return true;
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
                say(t(m.name()) + " — " + (m.isEnabled() ? t("on") : t("off")),
                        m.isEnabled() ? Theme.accent : Theme.TEXT_DIM);
                return;
            }
        }
    }

    private Module cardAt(float mx, float my) {
        if (!inside(mx, my, gridX, gridY, gridW, gridH)) {
            return null;
        }
        List<Module> mods = listed();
        float y0 = gridY + 10f - gridScroll;
        for (int i = 0; i < mods.size(); i++) {
            int col = i % COLS;
            int row = i / COLS;
            float x = gridX + col * (cardW + CARD_GAP);
            float y = y0 + row * (CARD_H + CARD_GAP);
            if (inside(mx, my, x, y, cardW, CARD_H)) {
                return mods.get(i);
            }
        }
        return null;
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
        if (openName != null && inside(mx, my, popX, popY, POP_W, popH)) {
            popScroll = clamp(popScroll - delta, 0f, popScrollMax);
            return true;
        }
        if (tabAt(mx, my) != null) {
            cycleCategory(verticalAmount > 0 ? 1 : -1);
            return true;
        }
        if (inside(mx, my, gridX, gridY, gridW, gridH)) {
            gridScroll = clamp(gridScroll - delta, 0f, gridScrollMax);
            return true;
        }
        if (inside(mx, my, winX, winY, winW, winH)) {
            cycleCategory(verticalAmount > 0 ? 1 : -1);
            return true;
        }
        return false;
    }

    private void cycleCategory(int dir) {
        if (wheelCooldown > 0f) {
            return;
        }
        wheelCooldown = WHEEL_TAB_GAP;
        Category[] cats = Category.values();
        int index = category.ordinal();
        Category next = cats[((index + dir) % cats.length + cats.length) % cats.length];
        category = next;
        gridScroll = 0f;
        closeMenu();
        Module m = openModule();
        if (m != null && m.category() != next) {
            openPopup(null);
        }
    }

    // ---------------------------------------------------------------- input: keyboard

    private static boolean isModifierKey(int key) {
        return key == GLFW.GLFW_KEY_LEFT_SHIFT || key == GLFW.GLFW_KEY_RIGHT_SHIFT
                || key == GLFW.GLFW_KEY_LEFT_CONTROL || key == GLFW.GLFW_KEY_RIGHT_CONTROL
                || key == GLFW.GLFW_KEY_LEFT_ALT || key == GLFW.GLFW_KEY_RIGHT_ALT
                || key == GLFW.GLFW_KEY_LEFT_SUPER || key == GLFW.GLFW_KEY_RIGHT_SUPER;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        boolean ctrl = input.hasCtrl();
        Sounds.userInput();
        promptCaret = 0f;

        // ---- 1. bind capture: Esc cancels, a key binds just like a mouse button
        if (modal == Modal.BIND) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                closeModal();
            } else if (key >= 0 && !isModifierKey(key)) {
                assignBind(key);
            }
            return true;
        }

        // ---- 2. other modals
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

        // ---- 4. the search field
        if (searchFocused) {
            if (key == GLFW.GLFW_KEY_BACKSPACE) {
                if (ctrl) {
                    query.setLength(0);
                } else if (query.length() > 0) {
                    query.setLength(query.offsetByCodePoints(query.length(), -1));
                }
                gridScroll = 0f;
                return true;
            }
            if (key == GLFW.GLFW_KEY_V && ctrl) {
                appendQuery(clipboard());
                return true;
            }
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                List<Module> mods = listed();
                if (!mods.isEmpty()) {
                    openPopup(mods.get(0).name());
                }
                return true;
            }
            if (key == GLFW.GLFW_KEY_TAB) {
                searchFocused = false;
                return true;
            }
            if (key == GLFW.GLFW_KEY_DOWN || key == GLFW.GLFW_KEY_UP) {
                searchFocused = false;
            } else {
                return true;
            }
        }

        // ---- 5. folders by number, search by slash, cards by arrows
        if (key >= GLFW.GLFW_KEY_1 && key <= GLFW.GLFW_KEY_9) {
            int index = key - GLFW.GLFW_KEY_1;
            Category[] cats = Category.values();
            if (index >= 0 && index < cats.length) {
                selectCategory(cats[index]);
                return true;
            }
        }
        if (key == GLFW.GLFW_KEY_SLASH) {
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_DOWN
                || key == GLFW.GLFW_KEY_LEFT || key == GLFW.GLFW_KEY_RIGHT) {
            moveCursor(key);
            return true;
        }
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE) {
            Module m = openModule();
            if (m == null && cursorName != null) {
                m = byName(cursorName);
            }
            if (m == null) {
                List<Module> mods = listed();
                if (!mods.isEmpty()) {
                    m = mods.get(0);
                }
            }
            if (m != null) {
                toggleModule(m, !m.isEnabled());
            }
            return true;
        }
        return super.keyPressed(input);
    }

    private void moveCursor(int key) {
        List<Module> mods = listed();
        if (mods.isEmpty()) {
            return;
        }
        int index = 0;
        for (int i = 0; i < mods.size(); i++) {
            if (mods.get(i).name().equals(cursorName) || mods.get(i).name().equals(openName)) {
                index = i;
                break;
            }
        }
        if (key == GLFW.GLFW_KEY_RIGHT) {
            index++;
        } else if (key == GLFW.GLFW_KEY_LEFT) {
            index--;
        } else if (key == GLFW.GLFW_KEY_DOWN) {
            index += COLS;
        } else {
            index -= COLS;
        }
        index = Math.max(0, Math.min(mods.size() - 1, index));
        cursorName = mods.get(index).name();
        searchFocused = false;
        // keep the cursor card in view
        float y0 = gridY + 10f - gridScroll;
        float y = y0 + (index / COLS) * (CARD_H + CARD_GAP);
        if (y < gridY + 10f) {
            gridScroll = Math.max(0f, gridScroll - (gridY + 10f - y));
        } else if (y + CARD_H > gridY + gridH - 10f) {
            gridScroll = Math.min(gridScrollMax, gridScroll + (y + CARD_H - (gridY + gridH - 10f)));
        }
        if (openName != null) {
            openPopup(cursorName);
        }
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
        gridScroll = 0f;
        // when nothing matches in this folder but something matches in another, open that folder
        String q = query.toString().trim().toLowerCase(Locale.ROOT);
        if (q.isEmpty() || !listed().isEmpty()) {
            return;
        }
        for (Category cat : Category.values()) {
            if (cat == category) {
                continue;
            }
            for (Module m : folderModules(cat)) {
                if (hit(m, q)) {
                    category = cat;
                    closeMenu();
                    Module open = openModule();
                    if (open != null && open.category() != cat) {
                        openPopup(null);
                    }
                    return;
                }
            }
        }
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
