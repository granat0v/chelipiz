package zombie.client.ui.clickgui;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.ClickGuiModule;
import zombie.client.module.impl.Sounds;
import zombie.client.sound.UiSounds;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Glass;
import zombie.client.ui.FadeText;
import zombie.client.ui.Theme;
import zombie.client.discord.DiscordAvatar;
import zombie.client.discord.DiscordIpc;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;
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
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Main menu of the client, always centered. A slim icon rail on the left carries the logo and the
 * page slots (the active slot marked by a pill travelling on a spring); the content column opens
 * with a header holding the Discord avatar + nickname on the left and the search capsule on the
 * right, underlined by a fine rule. Resizing runs on springs, so the panel and its pages
 * reflow smoothly. The screen only routes input; drawing goes through the Zombie renderer via
 * {@link UiLayer}.
 */
public final class ClickGuiScreen extends Screen implements UiLayer {
    private static final float INSET = 14f;
    private static final float RAIL_W = 64f;
    private static final float HEADER_H = 48f;
    private static final float SEARCH_W = 216f;
    private static final float SEARCH_H = 30f;
    private static final float SLOT_H = 44f;
    private static final float SLOT_H_ICON = 36f;
    private static final float DIVIDER_GAP = 10f;
    private static final float SIDEBAR_W = 72f;
    private static final float SIDEBAR_ROW = 34f;
    private static final float TAB_H = 34f;
    private static final float DOCKBAR_H = 40f;
    private static final float DOCKBAR_STEP = 56f;
    private static final float PALETTE_W = 430f;
    private static final float MIN_W = 540f;
    private static final float MIN_H = 300f;
    private static final float HANDLE = 16f;
    private static final float PAGE_TIME = 0.3f;

    private static int lastPage;
    private static float panelW = 800f;
    private static float panelH = 480f;

    private final Map<Module, ModuleCard> cards = new IdentityHashMap<>();
    private final List<Page> dock = new ArrayList<>();
    private final int categoryCount;
    private final Page searchPage;
    private final Map<Page, Anim> scroll = new HashMap<>();
    private final Map<Page, Float> contentHeight = new HashMap<>();

    private final Anim open = new Anim(0f, 9f);
    private final Anim shownScale = new Anim(-1f, 14f);
    private final Spring shownW = new Spring(panelW, 260f, 27f);
    private final Spring shownH = new Spring(panelH, 260f, 27f);
    private final Spring drop;
    private final Anim[] dockHover;
    private final Anim handleHover = new Anim(0f, 16f);
    private final Anim searchFocus = new Anim(0f, 14f);
    private final Anim searchHover = new Anim(0f, 16f);
    private final Anim clearHover = new Anim(0f, 16f);
    private final Anim searching = new Anim(0f, 10f);
    private final Anim brandHover = new Anim(0f, 12f);
    private final Anim pageVisibility = new Anim(1f, 12f);
    private final FadeText counter = new FadeText();
    private String layoutMode = "Сайдбар";
    private boolean pageOpen = true;
    private Anim[] iconActive;
    private float[] iconPulseAge;
    private int[] iconPulseDirection;

    private int active;
    private float dropFrom;
    private float dropAge = 10f;
    private Page current;
    private Page previous;
    private float pageT = 1f;
    private int pageDir = 1;
    private boolean closing;

    private boolean sized;
    private boolean resizing;
    private float resizeW;
    private float resizeH;
    private float resizeMx;
    private float resizeMy;

    private final StringBuilder query = new StringBuilder();
    private boolean searchFocused;
    private float caretTime;

    private float screenW;
    private float screenH;
    private Cursor cursor = StandardCursors.ARROW;

    // live preview: one card alone over the world, the rest of the menu steps aside
    private ModuleCard peek;
    private final Anim peekShown = new Anim(0f, 9f);
    private final Anim peekScroll = new Anim(0f, 14f);
    private final Anim peekBackHover = new Anim(0f, 16f);
    private float peekX;
    private float peekY;
    private float peekW;
    private float peekH;
    private static final float PEEK_HINT = 30f;

    // undo / redo toast
    private String toastTitle = "";
    private String toastText = "";
    private float toastAge = 10f;

    public ClickGuiScreen() {
        super(Text.literal("Zombie"));
        for (Category category : Category.values()) {
            if (category != Category.CLIENT) {
                dock.add(ModulesPage.of(category, cards));
            }
        }
        categoryCount = dock.size();
        AmbiencePage ambiencePage = new AmbiencePage();
        int ambienceIdx = dock.size();
        dock.add(ambiencePage);
        zombie.client.module.impl.visual.Ambience.openPageAction = () -> selectDock(ambienceIdx);
        dock.add(new ClientPages.HudPage(this));
        dock.add(new ThemesPage());
        dock.add(new ConfigsPage());
        dock.add(new ClientPages.SettingsPage());
        searchPage = ModulesPage.search(query::toString, cards);

        ClickGuiModule module = ModuleManager.get(ClickGuiModule.class);
        active = module.rememberPage.enabled() ? Math.min(lastPage, dock.size() - 1) : 0;
        current = dock.get(active);
        drop = new Spring(active, 150f, 17f);
        dropFrom = active;
        dockHover = new Anim[dock.size()];
        iconActive = new Anim[dock.size()];
        iconPulseAge = new float[dock.size()];
        iconPulseDirection = new int[dock.size()];
        for (int i = 0; i < dockHover.length; i++) {
            dockHover[i] = new Anim(0f, 16f);
            iconActive[i] = new Anim(i == active ? 1f : 0f, 14f);
            iconPulseAge[i] = 10f;
            iconPulseDirection[i] = 1;
        }
    }

    // ------------------------------------------------------------------ geometry

    private boolean titles() {
        return ModuleManager.get(ClickGuiModule.class).titles.enabled();
    }

    private boolean isDock() {
        return "Док".equals(layoutMode);
    }

    private boolean isSidebar() {
        // "Рейл" is kept as a config-compatible alias for the redesigned sidebar.
        return "Сайдбар".equals(layoutMode) || "Рейл".equals(layoutMode);
    }

    private boolean isTabs() {
        return "Табы".equals(layoutMode);
    }

    private boolean isPalette() {
        return "Палитра".equals(layoutMode);
    }

    /** Width of the left navigation column (rail, sidebar), or 0 when navigation lives elsewhere. */
    private float navLeftW() {
        return isSidebar() ? SIDEBAR_W : isDock() || isTabs() || isPalette() ? 0f : RAIL_W;
    }

    private float slotStep() {
        if (!isSidebar()) {
            return slotH();
        }
        float base = sidebarBase();
        float available = ph() - base - 58f - DIVIDER_GAP;
        return Math.max(18f, Math.min(SIDEBAR_ROW, available / Math.max(1, dock.size())));
    }

    private float sidebarBase() {
        float compact = Easing.clamp01((380f - ph()) / 80f);
        return 64f - 12f * compact;
    }

    private float panelX() {
        return (screenW - shownW.get()) * 0.5f;
    }

    private float pw() {
        return shownW.get();
    }

    private float ph() {
        return shownH.get();
    }

    private float panelY() {
        return (screenH - shownH.get()) * 0.5f;
    }

    private float slotH() {
        return titles() ? SLOT_H : SLOT_H_ICON;
    }

    /** Top edge of rail slot {@code i}; a divider gap sits between the game and client groups. */
    private float slotY(int i) {
        float base = isSidebar() ? sidebarBase() : 58f;
        return panelY() + base + i * slotStep() + (i >= categoryCount ? DIVIDER_GAP : 0f);
    }

    /** Center Y of rail slot {@code i}. */
    private float slotCY(float index) {
        int i = (int) Math.floor(index);
        float frac = index - i;
        float y0 = slotY(Math.max(0, Math.min(i, dock.size() - 1))) + slotStep() * 0.5f;
        float y1 = slotY(Math.max(0, Math.min(i + 1, dock.size() - 1))) + slotStep() * 0.5f;
        if (i >= dock.size() - 1) {
            return y0;
        }
        return y0 + (y1 - y0) * frac;
    }

    private float searchX() {
        if (isSidebar()) {
            float x = panelX() + navLeftW() + 18f;
            float right = panelX() + pw() - INSET - SEARCH_W;
            if (pageOpen || query.length() > 0) {
                String title = current.title().toLowerCase(java.util.Locale.ROOT);
                title = Fonts.DISPLAY.trim(title, 14f, Math.max(0f, right - x - 18f));
                x += Fonts.DISPLAY.width(title, 14f) + 18f;
            }
            return Math.min(x, right);
        }
        float right = panelX() + pw() - INSET - (isDock() ? 48f : 0f);
        return right - SEARCH_W;
    }

    /** Hit rect of navigation slot {@code i} for the current layout, or null when outside. */
    private float navHitX(int i) {
        if (isDock()) {
            return dockBarX() + 8f + i * DOCKBAR_STEP;
        }
        if (isTabs()) {
            return panelX() + INSET + i * tabStep();
        }
        return panelX();
    }

    private float navHitY(int i) {
        if (isDock()) {
            return dockBarY();
        }
        if (isTabs()) {
            return panelY() + HEADER_H;
        }
        return slotY(i);
    }

    private float navHitW(int i) {
        if (isDock()) {
            return DOCKBAR_STEP;
        }
        if (isTabs()) {
            return tabStep();
        }
        return navLeftW();
    }

    private float navHitH(int i) {
        if (isDock()) {
            return DOCKBAR_H;
        }
        if (isTabs()) {
            return TAB_H;
        }
        return slotStep();
    }

    private float tabStep() {
        return (pw() - INSET * 2f) / Math.max(1, dock.size());
    }

    private float dockBarW() {
        return dock.size() * DOCKBAR_STEP + 16f;
    }

    private float dockBarX() {
        return (screenW - dockBarW()) * 0.5f;
    }

    private float dockBarY() {
        return Math.min(panelY() + ph() + 8f, Math.max(panelY(), screenH - DOCKBAR_H - 4f));
    }

    /** Center X of slot {@code index} for horizontal layouts (dock bar / tab strip). */
    private float slotCX(float index) {
        if (isDock()) {
            return dockBarX() + 8f + (index + 0.5f) * DOCKBAR_STEP;
        }
        return panelX() + INSET + (index + 0.5f) * tabStep();
    }

    private float searchY() {
        return panelY() + (HEADER_H - SEARCH_H) * 0.5f;
    }

    private float contentTop() {
        float extra = isTabs() ? TAB_H : 0f;
        return panelY() + HEADER_H + extra + (titles() ? 30f : 6f);
    }

    private float contentX() {
        float nav = navLeftW();
        return panelX() + nav + (nav > 0f ? 16f : INSET);
    }

    private float contentW() {
        float nav = navLeftW();
        return pw() - nav - (nav > 0f ? 32f : INSET * 2f);
    }

    private float contentH() {
        return panelY() + ph() - INSET - contentTop();
    }

    private float guiScaleTarget() {
        return ModuleManager.get(ClickGuiModule.class).scaleFactor();
    }

    private float currentGuiScale() {
        float s = shownScale.get();
        return s > 0f ? s : guiScaleTarget();
    }

    private float toGuiX(double guiScaledX) {
        return AquaRenderer.fromGuiScaled(guiScaledX) / currentGuiScale();
    }

    private float toGuiY(double guiScaledY) {
        return AquaRenderer.fromGuiScaled(guiScaledY) / currentGuiScale();
    }

    /**
     * Enforces only the minimums on the stored size. The screen maximum is applied at display
     * time by {@link #clampedTargetW()}/{@link #clampedTargetH()} — never baked into the stored
     * size, or a transient first-frame screen size would shrink the panel for good.
     */
    private void clampSize() {
        panelW = Math.max(MIN_W, panelW);
        panelH = Math.max(MIN_H, panelH);
    }

    private float clampedTargetW() {
        float maxW = Math.max(MIN_W, screenW - 24f);
        if (isPalette()) {
            maxW = Math.min(maxW, PALETTE_W);
        }
        return Math.max(Math.min(MIN_W, maxW), Math.min(maxW, panelW));
    }

    private float clampedTargetH() {
        float maxH = Math.max(MIN_H, screenH - 24f);
        return Math.max(MIN_H, Math.min(maxH, panelH));
    }

    private void initOnce() {
        SettingsHistory.install();
        current.revealProgress(0f);
        ModuleCard.peeked = null;
        ModuleCard.peekHandler = this::startPeek;
        zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.OPEN);
    }

    // ------------------------------------------------------------------ live preview

    private void startPeek(ModuleCard card) {
        peek = card;
        ModuleCard.peeked = card;
        peekScroll.snap(0f);
        searchFocused = false;
        zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.PAGE);
    }

    private void endPeek() {
        if (peek != null) {
            peek.cancelListening();
            peek.mouseReleased();
        }
        peek = null;
        ModuleCard.peeked = null;
    }

    /** The card alone at the right edge, inside a small glass panel with a "back" line on top. */
    private void renderPeek(Canvas c, float mx, float my, float dt, float shown) {
        ModuleCard card = peek;
        if (card == null) {
            return;
        }
        float e = Easing.outCubic(shown);
        peekW = Math.min(300f, Math.max(240f, screenW * 0.3f));
        float cardH = card.layout(peekW - 16f, 0f);
        float maxH = screenH - 40f;
        float fullH = cardH + PEEK_HINT + 16f;
        peekH = Math.min(fullH, maxH);
        peekX = screenW - peekW - 18f + (1f - e) * 40f;
        peekY = (screenH - peekH) * 0.5f;
        float overflow = Math.max(0f, fullH - peekH);
        peekScroll.target(Math.max(0f, Math.min(overflow, peekScroll.target())));
        float scroll = peekScroll.update(dt, peekScroll.target());

        c.pushAlpha(e);
        Shape pane = Shape.rect(peekX, peekY, peekW, peekH, Theme.RADIUS);
        Glass.pane(c, pane, 26f);
        // header: eye, title, back
        float hy = peekY + PEEK_HINT * 0.5f + 3f;
        c.icon(Icons.EYE, peekX + 18f, hy, 11f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, "Предпросмотр", peekX + 30f, hy, Widgets.LABEL, Theme.TEXT);
        String back = "Esc — назад";
        float bw = Fonts.TEXT.width(back, Widgets.SMALL) + 14f;
        float bx = peekX + peekW - 10f - bw;
        boolean overBack = Widgets.inside(mx, my, bx, hy - 8f, bw, 16f);
        float bh = peekBackHover.update(dt, overBack ? 1f : 0f);
        c.rect(bx, hy - 8f, bw, 16f, 8f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, bh));
        c.textCentered(Fonts.TEXT, back, bx + bw * 0.5f, hy, Widgets.SMALL, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, bh));
        if (overBack) {
            cursor = StandardCursors.POINTING_HAND;
        }
        float top = peekY + PEEK_HINT + 6f;
        c.pushClip(peekX, top, peekW, peekH - PEEK_HINT - 8f);
        card.render(c, peekX + 8f, top - scroll, peekW - 16f, mx, my, dt);
        c.popClip();
        if (overflow > 0f) {
            float viewH = peekH - PEEK_HINT - 8f;
            float barH = Math.max(20f, viewH * viewH / (viewH + overflow));
            float barY = top + (viewH - barH) * (scroll / overflow);
            c.rect(peekX + peekW - 5f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, 0.6f));
        }
        c.popAlpha();
        if (!card.expanded()) {
            endPeek();
        }
    }

    private boolean insidePeek(float mx, float my) {
        return Widgets.inside(mx, my, peekX, peekY, peekW, peekH);
    }

    // ------------------------------------------------------------------ undo / redo

    private void undo(boolean forward) {
        SettingsHistory.Entry e = forward ? SettingsHistory.redo() : SettingsHistory.undo();
        if (e == null) {
            toast(forward ? "Нечего повторять" : "Нечего отменять", "");
            return;
        }
        zombie.client.module.impl.Sounds.undo();
        toast((forward ? "Повторено · " : "Отменено · ") + e.owner(), e.what());
    }

    private void toast(String title, String text) {
        toastTitle = title;
        toastText = text;
        toastAge = 0f;
    }

    private void renderToast(Canvas c, float dt) {
        toastAge += dt;
        float life = 2.2f;
        if (toastAge >= life) {
            return;
        }
        float in = Easing.outCubic(Easing.clamp01(toastAge / 0.18f));
        float out = Easing.clamp01((life - toastAge) / 0.35f);
        float a = in * out;
        float tw = Math.max(Fonts.TEXT_BOLD.width(toastTitle, Widgets.LABEL),
                Fonts.TEXT.width(toastText, Widgets.SMALL));
        float w = tw + 46f;
        float h = toastText.isEmpty() ? 26f : 36f;
        float x = (screenW - w) * 0.5f;
        float y = panelY() + ph() + 12f + (1f - in) * 8f;
        if (y + h > screenH - 6f) {
            y = panelY() - h - 12f;
        }
        c.pushAlpha(a);
        Shape pill = Shape.rect(x, y, w, h, h * 0.5f);
        c.shadow(pill, 14f, Theme.SHADOW, true);
        c.fill(pill, Theme.solidPanel());
        c.stroke(pill, 1f, Theme.HAIRLINE);
        c.icon(Icons.REFRESH, x + 17f, y + h * 0.5f, 10f, Theme.accent);
        if (toastText.isEmpty()) {
            c.text(Fonts.TEXT_BOLD, toastTitle, x + 30f, y + h * 0.5f, Widgets.LABEL, Theme.TEXT);
        } else {
            c.text(Fonts.TEXT_BOLD, toastTitle, x + 30f, y + 12f, Widgets.LABEL, Theme.TEXT);
            c.text(Fonts.TEXT, toastText, x + 30f, y + 25f, Widgets.SMALL, Theme.TEXT_DIM);
        }
        c.popAlpha();
    }

    // ------------------------------------------------------------------ backdrop

    @Override
    public void renderBackdrop(Canvas c, float dt) {
        // Backdrops intentionally removed for a clean view of the game world behind the glass menu.
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        float baseW = c.width() / AquaRenderer.uiScale();
        float baseH = c.height() / AquaRenderer.uiScale();
        layoutMode = ModuleManager.get(ClickGuiModule.class).layout.get();
        if (!isSidebar()) {
            pageOpen = true;
        }
        float targetScale = guiScaleTarget();
        if (shownScale.get() < 0f) {
            shownScale.snap(targetScale);
        }
        float scale = shownScale.update(dt, targetScale);
        screenW = baseW / scale;
        screenH = baseH / scale;
        mx /= scale;
        my /= scale;
        if (!sized) {
            sized = true;
            initOnce();
            clampSize();
            shownW.snap(clampedTargetW());
            shownH.snap(clampedTargetH());
        }
        shownW.target(clampedTargetW());
        shownH.target(clampedTargetH());
        shownW.update(dt);
        shownH.update(dt);
        caretTime += dt;
        pageVisibility.update(dt, pageOpen && !closing ? 1f : 0f);
        for (int i = 0; i < iconPulseAge.length; i++) {
            iconPulseAge[i] += dt;
            iconActive[i].update(dt, i == active && pageOpen && !closing ? 1f : 0f);
        }
        dropAge += dt;
        drop.target(active);
        drop.update(dt);
        if (pageT < 1f) {
            pageT = Math.min(1f, pageT + dt / PAGE_TIME);
            if (pageT >= 1f) {
                previous = null;
            }
        }

        float o = open.update(dt, closing ? 0f : 1f);
        if (o <= 0.002f) {
            return;
        }
        boolean live = !closing && o > 0.6f;
        if (!live) {
            mx = -1.0e4f;
            my = -1.0e4f;
        }
        cursor = StandardCursors.ARROW;

        float eo = Easing.outCubic(o);
        float pk = peekShown.update(dt, peek != null && !closing ? 1f : 0f);
        float pmx = mx;
        float pmy = my;
        if (peek != null) {
            pmx = -1.0e4f;
            pmy = -1.0e4f;
        }
        float px = panelX();
        float py = panelY();
        c.pushScale(0f, 0f, scale);
        c.pushAlpha(eo * (1f - 0.93f * Easing.inOutCubic(pk)));
        c.pushScale(screenW * 0.5f, py + ph() * 0.5f, 0.96f + 0.04f * eo);

        Glass.pane(c, Shape.rect(px, py, pw(), ph(), Theme.RADIUS), 34f);
        if (isSidebar()) {
            renderSidebar(c, px, py, pmx, pmy, dt);
        } else if (!isDock() && !isTabs() && !isPalette()) {
            renderRail(c, px, py, pmx, pmy, dt);
        }
        renderHeader(c, px, py, pmx, pmy, dt);
        if (isTabs()) {
            renderTabStrip(c, px, py, pmx, pmy, dt);
        }
        if (titles() && !isSidebar()) {
            renderTitle(c, px, py, dt);
        }
        renderBody(c, pmx, pmy, dt);
        if (isDock()) {
            renderDockBar(c, pmx, pmy, dt);
        }
        renderHandle(c, px, py, pmx, pmy, dt);
        c.popTransform();
        c.popAlpha();
        if (pk > 0.005f && peek != null) {
            c.pushAlpha(eo);
            renderPeek(c, mx, my, dt, pk);
            c.popAlpha();
        }
        c.pushAlpha(eo);
        renderToast(c, dt);
        c.popAlpha();
        c.popTransform();
    }

    /** Discord nickname with the session name as fallback. */
    private String discordName() {
        String name = DiscordIpc.discordName();
        if (name != null && !name.isEmpty()) {
            return name;
        }
        try {
            var mc = net.minecraft.client.MinecraftClient.getInstance();
            name = mc.getSession() != null ? mc.getSession().getUsername() : "";
        } catch (Throwable ignored) {
        }
        return name == null || name.isEmpty() ? "Игрок" : name;
    }

    private boolean discordOnline() {
        return DiscordIpc.isConnected() && !DiscordIpc.discordName().isEmpty();
    }

    /** Round Discord avatar (or accent disc with initial) plus the presence dot. */
    private void drawAvatarCircle(Canvas c, float cx, float cy, float r, String name, boolean online) {
        DiscordAvatar.ensure();
        DiscordAvatar.update();
        boolean drawn = false;
        var view = DiscordAvatar.view();
        if (view != null) {
            Shape av = Shape.rect(cx - r, cy - r, r * 2f, r * 2f, r);
            c.image(av, view, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
            drawn = true;
        }
        if (!drawn) {
            c.circle(cx, cy, r, Theme.accent);
            c.textCentered(Fonts.TEXT_BOLD, name.substring(0, 1).toUpperCase(java.util.Locale.ROOT),
                    cx, cy, r * 0.85f, Theme.ON_ACCENT);
        }
        if (online) {
            c.circle(cx + r * 0.72f, cy + r * 0.72f, 3f, 0xFF57F287);
        }
    }

    /** Discord identity of the header: avatar disc, nickname in its own face, presence line. */
    private void drawDiscordHeader(Canvas c, float px, float py) {
        String name = discordName();
        boolean online = discordOnline();
        float cx = px + navLeftW() + 26f;
        float cy = py + HEADER_H * 0.5f;
        float r = 12f;
        drawAvatarCircle(c, cx, cy, r, name, online);
        float tx = cx + r + 9f;
        float maxW = Math.max(60f, searchX() - tx - 14f);
        // nickname: its own face, small and raised above the centre line
        c.text(Fonts.NICK, Fonts.NICK.trim(name, 10.5f, maxW), tx, cy - 4f, 10.5f, Theme.TEXT);
        String status = online ? "Discord · в сети" : "Discord не в сети";
        c.text(Fonts.TEXT, Fonts.TEXT.trim(status, 7f, maxW), tx, cy + 5f, 7f, Theme.TEXT_FAINT);
    }

    /** Header row: Discord identity left, search capsule right, quiet rule underneath. */
    private void renderHeader(Canvas c, float px, float py, float mx, float my, float dt) {
        if (isSidebar()) {
            if (pageOpen || query.length() > 0) {
                float titleX = px + navLeftW() + 18f;
                float titleRight = px + pw() - INSET - SEARCH_W - 18f;
                String title = current.title().toLowerCase(java.util.Locale.ROOT);
                title = Fonts.DISPLAY.trim(title, 14f, Math.max(0f, titleRight - titleX));
                c.text(Fonts.DISPLAY, title, titleX, py + 25f, 14f, Theme.TEXT);
            }
            renderSearch(c, mx, my, dt);
            return;
        }
        if (isDock()) {
            float tile = 26f;
            float tx = px + INSET;
            float ty = py + (HEADER_H - tile) * 0.5f;
            c.fill(Shape.rect(tx, ty, tile, tile, 8f), Colors.alpha(Theme.accent, 0.16f));
            c.icon(Icons.LOGO, tx + tile * 0.5f, ty + tile * 0.5f, 15f, Theme.accent);
            c.text(Fonts.BRAND, "Zombie", tx + tile + 9f, py + HEADER_H * 0.5f, 12f, Theme.TEXT);
            renderSearch(c, mx, my, dt);
            String name = discordName();
            float cx = px + pw() - INSET - 13f;
            float cy = py + HEADER_H * 0.5f;
            drawAvatarCircle(c, cx, cy, 12f, name, discordOnline());
            String nick = Fonts.NICK.trim(name, 10f, 120f);
            c.textRight(Fonts.NICK, nick, cx - 19f, cy + 0.2f, 10f, Theme.TEXT);
            return;
        }
        drawDiscordHeader(c, px, py);
        renderSearch(c, mx, my, dt);
        if (isTabs() || isPalette()) {
            return;
        }
        float x0 = px + navLeftW() + 14f;
        float x1 = px + pw() - 14f;
        float wy = py + HEADER_H - 4f;
        c.rect(x0, wy, x1 - x0, 0.6f, 0.3f, Colors.alpha(Theme.HAIRLINE, 0.65f));
    }

    /** Icon-only sidebar with the walking mark, one-shot icon responses and Discord identity. */
    private void renderSidebar(Canvas c, float px, float py, float mx, float my, float dt) {
        float search = searching.update(dt, query.length() > 0 ? 1f : 0f);
        float dropAlpha = pageVisibility.get() * (1f - search * 0.65f);
        float dropCY = slotCY(drop.get());
        float activePulse = iconPulseAge[active] < 0.42f
                ? (float) Math.sin(Math.PI * iconPulseAge[active] / 0.42f) : 0f;
        float pillH = Math.max(10f, Math.min(28f, slotStep() - 4f));
        float bump = dropAlpha * (0.35f + activePulse * 0.65f);
        Shape side = Shape.rect(px, py, SIDEBAR_W, ph()).radii(Theme.RADIUS, 0f, 0f, Theme.RADIUS);
        if (bump > 0.01f) {
            // A circular fillet, not a liquid-glass blend: the selected row makes a small bump.
            float bumpH = pillH + 6f;
            side.fillet(px + SIDEBAR_W - 3f, dropCY - bumpH * 0.5f,
                    9f + 5f * bump, bumpH, 9f, 3f);
        }
        c.pushClip(px, py, pw(), ph());
        c.fill(side, Theme.WELL);
        c.stroke(side, 0.6f, Colors.alpha(Theme.HAIRLINE, 0.8f));

        boolean brandOver = Widgets.inside(mx, my, px + 7f, py + 7f, SIDEBAR_W - 14f, 50f);
        float brandMix = brandHover.update(dt, brandOver ? 1f : 0f);
        if (brandOver) {
            cursor = StandardCursors.POINTING_HAND;
        }
        float brandCX = px + SIDEBAR_W * 0.5f;
        if (brandMix < 0.999f) {
            c.pushAlpha(1f - brandMix);
            float badgeSize = 46f;
            float badgeY = py + 8f;
            Shape badge = Shape.rect(brandCX - badgeSize * 0.5f, badgeY, badgeSize, badgeSize, 12f);
            c.gradientH(badge, Colors.alpha(Theme.accent, 0.95f), Colors.alpha(Theme.ACCENT_2, 0.95f));
            var brandTexture = ZombieBrandArt.view();
            if (brandTexture != null) {
                float spriteSize = 34f;
                Shape sprite = Shape.rect(brandCX - spriteSize * 0.5f, badgeY + 6f,
                        spriteSize, spriteSize, 0f);
                c.image(sprite, brandTexture, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
            } else {
                ClickGuiEffects.zombie(c, brandCX, badgeY + badgeSize * 0.5f, 26f, Theme.ON_ACCENT);
            }
            c.popAlpha();
        }
        if (brandMix > 0.001f) {
            c.pushAlpha(brandMix);
            String word = "zombie";
            float wordSize = 14f;
            float tracking = -0.9f;
            float wordW = c.trackedWidth(Fonts.TEXT_BOLD, word, wordSize, tracking);
            float wordX = brandCX - wordW * 0.5f;
            float wordCY = py + 31f;
            c.beginGradient(wordX, wordCY, wordX + wordW, wordCY, Theme.ACCENT_2);
            c.textTracked(Fonts.TEXT_BOLD, word, wordX, wordCY, wordSize, tracking, Theme.accent);
            c.endGradient();
            c.popAlpha();
        }

        Shape activePill = Shape.rect(px + 7f, dropCY - pillH * 0.5f,
                SIDEBAR_W - 14f + 4f * activePulse, pillH, 8f);
        c.fill(activePill, Colors.alpha(Theme.accent, 0.13f * dropAlpha));
        c.stroke(activePill, 0.6f, Colors.alpha(Theme.accent, 0.24f * dropAlpha));

        if (categoryCount > 0 && categoryCount < dock.size()) {
            float dy = slotY(categoryCount) - DIVIDER_GAP * 0.5f;
            c.rect(px + 14f, dy, SIDEBAR_W - 28f, 1f, 0.5f, Theme.HAIRLINE);
        }
        for (int i = 0; i < dock.size(); i++) {
            float cy = slotY(i) + slotStep() * 0.5f;
            boolean over = Widgets.inside(mx, my, px, slotY(i), SIDEBAR_W, slotStep());
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            boolean selected = i == active && pageOpen;
            float cover = Easing.clamp01(1f - Math.abs(cy - dropCY) / 24f) * dropAlpha;
            float hv = dockHover[i].update(dt, over && !selected ? 1f : 0f);
            if (hv > 0.01f) {
                c.fill(Shape.rect(px + 7f, cy - pillH * 0.5f, SIDEBAR_W - 14f, pillH, 8f),
                        Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - cover)));
            }
            float activeValue = iconActive[i].get();
            int base = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv);
            int col = Colors.lerp(base, Theme.accent, Math.max(cover, activeValue * dropAlpha));
            float iconBase = Math.min(13f, slotStep() * 0.55f);
            float iconSize = iconBase + 2f * activeValue + (i == active ? activePulse * 1.5f : 0f);
            float iconX = px + SIDEBAR_W * 0.5f;
            c.icon(dock.get(i).icon(), iconX, cy, iconSize, col);
            ClickGuiEffects.iconEffect(c, dock.get(i).icon(), iconX, cy, iconSize,
                    iconPulseAge[i], iconPulseDirection[i], Theme.accent);

            if (over && pageOpen && !closing) {
                String label = dock.get(i).title();
                float tooltipW = Fonts.TEXT.width(label, 8f) + 12f;
                float tooltipX = px + SIDEBAR_W + 8f;
                c.rect(tooltipX, cy - 8f, tooltipW, 16f, 4f, Theme.solidPanel());
                c.text(Fonts.TEXT, label, tooltipX + 6f, cy, 8f, Theme.TEXT_DIM);
            }
        }

        float profY = py + ph() - 48f;
        c.rect(px + 14f, profY, SIDEBAR_W - 28f, 1f, 0.5f, Theme.HAIRLINE);
        String name = discordName();
        float cx = px + SIDEBAR_W * 0.5f;
        float cy = py + ph() - 24f;
        drawAvatarCircle(c, cx, cy, 11f, name, discordOnline());
        c.popClip();
    }

    /** Floating dock bar below the panel: icons with tiny labels, travelling active pill. */
    private void renderDockBar(Canvas c, float mx, float my, float dt) {
        float bx = dockBarX();
        float by = dockBarY();
        float bw = dockBarW();
        Shape bar = Shape.rect(bx, by, bw, DOCKBAR_H, 20f);
        c.fill(bar, Theme.solidPanel());
        c.stroke(bar, 1f, Theme.HAIRLINE);

        float search = searching.update(dt, query.length() > 0 ? 1f : 0f);
        float dropAlpha = 1f - search * 0.65f;
        float dropX = slotCX(drop.get());
        c.fill(Shape.rect(dropX - 24f, by + 5f, 48f, DOCKBAR_H - 10f, 15f),
                Colors.alpha(Theme.accent, 0.16f * dropAlpha));
        if (categoryCount > 0 && categoryCount < dock.size()) {
            float divX = bx + 8f + categoryCount * DOCKBAR_STEP;
            c.rect(divX - 0.5f, by + 9f, 1f, DOCKBAR_H - 18f, 0.5f, Theme.HAIRLINE);
        }
        for (int i = 0; i < dock.size(); i++) {
            float cx = slotCX(i);
            boolean over = Widgets.inside(mx, my, bx + 8f + i * DOCKBAR_STEP, by, DOCKBAR_STEP, DOCKBAR_H);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            float cover = Easing.clamp01(1f - Math.abs(cx - dropX) / 44f) * dropAlpha;
            float hv = dockHover[i].update(dt, over && i != active ? 1f : 0f);
            if (hv > 0.01f) {
                c.fill(Shape.rect(cx - 24f, by + 5f, 48f, DOCKBAR_H - 10f, 15f),
                        Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - cover)));
            }
            int base = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv);
            int col = Colors.lerp(base, Theme.accent, cover);
            c.icon(dock.get(i).icon(), cx, by + DOCKBAR_H * 0.5f - 5f, 12f, col);
            c.textCentered(Fonts.TEXT_BOLD, dock.get(i).title(), cx, by + DOCKBAR_H * 0.5f + 9f, 6.5f, col);
        }
    }

    /** Top tab strip under the header: icon + label tabs, travelling accent underline. */
    private void renderTabStrip(Canvas c, float px, float py, float mx, float my, float dt) {
        float y0 = py + HEADER_H;
        float step = tabStep();
        c.rect(px + INSET, y0 + TAB_H - 0.5f, pw() - INSET * 2f, 1f, 0f, Theme.HAIRLINE);
        float search = searching.update(dt, query.length() > 0 ? 1f : 0f);
        float dropAlpha = 1f - search * 0.65f;
        float dropX = slotCX(drop.get());
        c.rect(dropX - 20f, y0 + TAB_H - 2f, 40f, 2f, 1f, Colors.alpha(Theme.accent, dropAlpha));
        for (int i = 0; i < dock.size(); i++) {
            float cx = px + INSET + (i + 0.5f) * step;
            boolean over = Widgets.inside(mx, my, px + INSET + i * step, y0, step, TAB_H);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            float cover = Easing.clamp01(1f - Math.abs(cx - dropX) / (step * 0.55f)) * dropAlpha;
            float hv = dockHover[i].update(dt, over && i != active ? 1f : 0f);
            int base = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv);
            int col = Colors.lerp(base, Theme.accent, cover);
            String label = dock.get(i).title();
            float lw = Fonts.TEXT_BOLD.width(label, 9f);
            float groupW = 12f + 5f + lw;
            float sx = cx - groupW * 0.5f;
            c.icon(dock.get(i).icon(), sx + 6f, y0 + TAB_H * 0.5f, 11f, col);
            c.text(Fonts.TEXT_BOLD, label, sx + 17f, y0 + TAB_H * 0.5f + 0.2f, 9f, col);
        }
        if (categoryCount > 0 && categoryCount < dock.size()) {
            float divX = px + INSET + categoryCount * step;
            c.rect(divX - 0.5f, y0 + 8f, 1f, TAB_H - 16f, 0.5f, Theme.HAIRLINE);
        }
    }

    /** Compact search capsule inside the header. */
    private void renderSearch(Canvas c, float mx, float my, float dt) {
        float sx = searchX();
        float sy = searchY();
        float sw = SEARCH_W;
        float cy = sy + SEARCH_H * 0.5f;
        boolean over = Widgets.inside(mx, my, sx, sy, sw, SEARCH_H);
        float hv = searchHover.update(dt, over ? 1f : 0f);
        float f = searchFocus.update(dt, searchFocused ? 1f : 0f);
        Shape capsule = Shape.rect(sx, sy, sw, SEARCH_H, SEARCH_H * 0.5f);
        c.fill(capsule, Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, Math.max(hv, f) * 0.6f));
        c.stroke(capsule, 1f, Colors.alpha(Theme.HAIRLINE, 0.7f + f * 0.3f));
        c.icon(Icons.SEARCH, sx + 14f, cy, 10f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, Math.max(hv, f)));

        boolean hasText = query.length() > 0;
        float textX = sx + 29f;
        float textW = sw - 29f - 14f - (hasText ? 22f : 0f);
        c.pushClip(textX - 1f, sy, textW + 2f, SEARCH_H);
        String text = query.toString();
        if (!hasText) {
            c.text(Fonts.TEXT, "Поиск", textX, cy, Widgets.LABEL, Theme.TEXT_FAINT);
        }
        float width = Fonts.TEXT.width(text, Widgets.LABEL);
        float shift = Math.max(0f, width - textW + 3f);
        c.text(Fonts.TEXT, text, textX - shift, cy, Widgets.LABEL, Theme.TEXT);
        if (searchFocused) {
            float blink = 0.5f + 0.5f * (float) Math.cos(caretTime * 5.5f);
            c.rect(textX - shift + width + 1f, cy - 5.5f, 1f, 11f, 0f, Colors.alpha(Theme.TEXT, 0.25f + blink * 0.75f));
        }
        c.popClip();
        if (hasText) {
            float bx = sx + sw - 14f;
            boolean overClear = Widgets.inside(mx, my, bx - 8f, sy, 16f, SEARCH_H);
            float ch = clearHover.update(dt, overClear ? 1f : 0f);
            c.icon(Icons.CLOSE, bx, cy, 9f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, ch));
            if (overClear) {
                cursor = StandardCursors.POINTING_HAND;
            }
        } else if (over) {
            cursor = StandardCursors.IBEAM;
        }
    }

    /**
     * Left rail: logo tile on top, page slots below with a travelling active pill (a spring rides
     * the slots, stretching a little with speed), a hairline divider between the game categories
     * and the client pages, and the whole rail separated from the content by a hairline.
     */
    private void renderRail(Canvas c, float px, float py, float mx, float my, float dt) {
        Shape rail = Shape.rect(px, py, RAIL_W, ph()).radii(Theme.RADIUS, 0f, 0f, Theme.RADIUS);
        c.pushClip(px, py, pw(), ph());
        c.fill(rail, Theme.WELL);
        c.popClip();
        c.rect(px + RAIL_W - 1f, py + 10f, 1f, ph() - 20f, 0.5f, Colors.alpha(Theme.HAIRLINE, 0.8f));

        // logo tile
        float tile = 30f;
        float tx = px + (RAIL_W - tile) * 0.5f;
        float ty = py + 12f;
        Shape tileShape = Shape.rect(tx, ty, tile, tile, 9f);
        c.fill(tileShape, Colors.alpha(Theme.accent, 0.16f));
        c.icon(Icons.LOGO, tx + tile * 0.5f, ty + tile * 0.5f, 17f, Theme.accent);

        float search = searching.update(dt, query.length() > 0 ? 1f : 0f);
        float dropAlpha = 1f - search * 0.65f;
        float pillW = RAIL_W - 16f;
        float pillH = Math.min(34f, slotH() - 8f);
        float dropCY = slotCY(drop.get());
        Shape activePill = Shape.rect(px + 8f, dropCY - pillH * 0.5f, pillW, pillH, 10f);
        c.fill(activePill, Colors.alpha(Theme.accent, 0.16f * dropAlpha));

        // divider between the game categories and the client pages
        if (categoryCount > 0 && categoryCount < dock.size()) {
            float dy = slotY(categoryCount) - DIVIDER_GAP * 0.5f;
            c.rect(px + 14f, dy, RAIL_W - 28f, 1f, 0.5f, Theme.HAIRLINE);
        }

        boolean showLabels = titles();
        for (int i2 = 0; i2 < dock.size(); i2++) {
            float cy = slotY(i2) + slotH() * 0.5f;
            boolean over = Widgets.inside(mx, my, px, slotY(i2), RAIL_W, slotH());
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            float dist = Math.abs(cy - dropCY);
            float cover = Easing.clamp01(1f - dist / (pillH * 0.9f)) * dropAlpha;
            float hv = dockHover[i2].update(dt, over && i2 != active ? 1f : 0f);
            if (hv > 0.01f) {
                Shape pill = Shape.rect(px + 8f, cy - pillH * 0.5f, pillW, pillH, 10f);
                c.fill(pill, Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - cover)));
            }
            int base = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv);
            float iconY = showLabels ? cy - 7f : cy;
            c.icon(dock.get(i2).icon(), px + RAIL_W * 0.5f, iconY, 13f, Colors.lerp(base, Theme.accent, cover));
            if (showLabels) {
                c.textCentered(Fonts.TEXT_BOLD, dock.get(i2).title(), px + RAIL_W * 0.5f, cy + 10f, 7f,
                        Colors.lerp(Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, hv), Theme.accent, cover));
            }
        }
    }

    /**
     * Optional page title: large and heavy on the left, the item count set small against the
     * top of the capitals, like an index. Old and new titles cross over with a short vertical move.
     */
    private void renderTitle(Canvas c, float px, float py, float dt) {
        float e = Easing.inOutCubic(pageT);
        float x = contentX() + 2f;
        float cy = contentTop() - 12f;
        if (previous != null) {
            c.pushAlpha(1f - e);
            drawTitle(c, previous, x, cy - 7f * e, null, dt);
            c.popAlpha();
        }
        c.pushAlpha(previous != null ? e : 1f);
        drawTitle(c, current, x, cy + 7f * (1f - (previous != null ? e : 1f)), counter, dt);
        c.popAlpha();
    }

    private void drawTitle(Canvas c, Page page, float x, float cy, FadeText fade, float dt) {
        float titleSize = 15f;
        float w = c.text(Fonts.DISPLAY, page.title(), x, cy, titleSize, Theme.TEXT);
        String count = page.counter();
        if (count == null) {
            return;
        }
        float capTop = cy - titleSize * 0.36f;
        float size = 8f;
        float cx = x + w + 6f;
        if (fade != null) {
            float digits = Fonts.TEXT_BOLD.digitAdvance() * size / Fonts.TEXT_BOLD.base() * count.length();
            fade.drawRight(c, Fonts.TEXT_BOLD, count, cx + digits, capTop + 3.5f, size, Theme.TEXT_FAINT, dt);
        } else {
            c.text(Fonts.TEXT_BOLD, count, cx, capTop + 3.5f, size, Theme.TEXT_FAINT);
        }
    }

    private void renderBody(Canvas c, float mx, float my, float dt) {
        float bx = contentX();
        float by = contentTop();
        float bw = contentW();
        float bh = contentH();
        boolean inBody = Widgets.inside(mx, my, bx, by, bw, bh);
        float cmx = inBody ? mx : -1.0e4f;
        float cmy = inBody ? my : -1.0e4f;

        float e = Easing.outCubic(pageT);
        float crystal = current.revealProgress();
        current.updateReveal(dt);
        if (isSidebar() && !pageOpen) {
            float visibility = pageVisibility.get();
            float emptyAlpha = Easing.clamp01((0.05f - visibility) / 0.05f);
            c.pushAlpha(emptyAlpha);
            drawEmpty(c, bx, by, bw, bh);
            c.popAlpha();
            if (visibility <= 0.001f) {
                return;
            }
            c.pushClip(bx - 2f, by, bw + 4f, bh);
            c.pushAlpha(visibility);
            drawPage(c, current, bx, by, bw, bh, -1.0e4f, -1.0e4f, dt, false);
            c.popAlpha();
            c.popClip();
            return;
        }
        c.pushClip(bx - 2f, by, bw + 4f, bh);
        if (previous != null) {
            c.pushAlpha(1f - e);
            drawPage(c, previous, bx - pageDir * 22f * e, by, bw, bh, -1.0e4f, -1.0e4f, dt, false);
            c.popAlpha();
        }
        c.pushAlpha(previous != null ? e * crystal : crystal);
        if (isSidebar()) {
            ClickGuiEffects.crystalBurst(c, bx + bw * 0.5f, by + bh * 0.38f,
                    Math.min(bw, bh) * 0.35f, crystal, Theme.accent);
        }
        drawPage(c, current, bx + (previous != null ? pageDir * 22f * (1f - e) : 0f)
                + (!isSidebar() ? 0f : (1f - Easing.outCubic(crystal)) * 14f), by, bw, bh, cmx, cmy, dt, true);
        c.popAlpha();
        c.popClip();
        if (inBody && current.wantsPointer(mx, my)) {
            cursor = StandardCursors.POINTING_HAND;
        }

        float content = contentHeight.getOrDefault(current, 0f);
        if (content > bh) {
            float value = scrollAnim(current).get();
            float barH = Math.max(24f, bh * bh / content);
            float barY = by + (bh - barH) * (value / (content - bh));
            c.rect(panelX() + pw() - 6f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, inBody ? 0.8f : 0.35f));
        }
    }

    private void drawPage(Canvas c, Page page, float x, float y, float w, float h, float mx, float my, float dt, boolean live) {
        Anim s = scrollAnim(page);
        if (page.takeScrollReset()) {
            s.snap(0f);
        }
        float content = contentHeight.getOrDefault(page, 0f);
        s.target(Math.max(0f, Math.min(Math.max(0f, content - h), s.target())));
        float offset = s.update(dt);
        float measured = page.render(c, x, y - offset, w, h, mx, my, dt, live);
        contentHeight.put(page, measured);
    }

    private void drawEmpty(Canvas c, float bx, float by, float bw, float bh) {
        float cy = by + bh * 0.47f;
        float markWidth = c.trackedWidth(Fonts.DISPLAY, ":p", 42f, 1.8f);
        c.textTracked(Fonts.DISPLAY, ":p", bx + bw * 0.5f - markWidth * 0.5f,
                cy, 42f, 1.8f, Colors.alpha(Theme.TEXT_DIM, 0.72f));
        c.textCentered(Fonts.TEXT, "тута пусто", bx + bw * 0.5f, cy + 32f, 10f,
                Colors.alpha(Theme.TEXT_FAINT, 0.85f));
    }

    private void renderHandle(Canvas c, float px, float py, float mx, float my, float dt) {
        boolean over = Widgets.inside(mx, my, px + pw() - HANDLE - 2f, py + ph() - HANDLE - 2f, HANDLE, HANDLE);
        if (over || resizing) {
            cursor = StandardCursors.RESIZE_ALL;
        }
        float hv = handleHover.update(dt, over || resizing ? 1f : 0f);
        float size = 8f + hv;
        c.triangle(px + pw() - 8f - size, py + ph() - 8f - size, size, size, 1.6f,
                Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, hv));
    }

    private Anim scrollAnim(Page page) {
        return scroll.computeIfAbsent(page, k -> new Anim(0f, 14f));
    }

    // ------------------------------------------------------------------ navigation

    private void showPage(Page next, int direction) {
        endPeek();
        if (next == current) {
            return;
        }
        current.hidden();
        if (isSidebar()) {
            pageOpen = true;
            next.revealProgress(0f);
        }
        // a page switch in the middle of another one starts from what is visible now
        previous = current;
        current = next;
        pageDir = direction == 0 ? 1 : direction;
        pageT = 0f;
    }

    private void selectDock(int index) {
        if (index == active && isSidebar()) {
            if (query.length() > 0) {
                query.setLength(0);
                searchFocused = false;
                showPage(dock.get(index), -1);
                return;
            }
            pageOpen = !pageOpen;
            iconPulseAge[index] = 0f;
            iconPulseDirection[index] = pageOpen ? 1 : -1;
            if (pageOpen) {
                current.revealProgress(0f);
                dropFrom = drop.get();
                dropAge = 0f;
            }
            Sounds.menu(UiSounds.Sfx.CLICK);
            return;
        }
        if (index != active) {
            zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.PAGE);
            dropFrom = drop.get();
            dropAge = 0f;
            int dir = Integer.signum(index - active);
            iconPulseAge[active] = 0f;
            iconPulseDirection[active] = -1;
            active = index;
            iconPulseAge[active] = 0f;
            iconPulseDirection[active] = 1;
            lastPage = index;
            if (query.length() > 0) {
                query.setLength(0);
                searchFocused = false;
            }
            showPage(dock.get(index), dir);
        } else if (query.length() > 0) {
            query.setLength(0);
            searchFocused = false;
            showPage(dock.get(index), -1);
        }
    }

    private void onQueryChanged() {
        scrollAnim(searchPage).snap(0f);
        showPage(query.length() > 0 ? searchPage : dock.get(active), 0);
    }

    // ------------------------------------------------------------------ input

    private void requestClose() {
        if (!closing) {
            zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.CLOSE);
        }
        endPeek();
        closing = true;
        if (isSidebar()) {
            iconPulseAge[active] = 0f;
            iconPulseDirection[active] = -1;
        }
        searchFocused = false;
        resizing = false;
        current.hidden();
    }

    @Override
    public void close() {
        requestClose();
    }

    @Override
    public void removed() {
        ModuleManager.save();
    }

    @Override
    public void tick() {
        if (closing && open.get() < 0.03f && client != null) {
            client.setScreen(null);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        context.setCursor(cursor);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        zombie.client.module.impl.Sounds.userInput();
        if (closing) {
            return true;
        }
        float mx = toGuiX(click.x());
        float my = toGuiY(click.y());
        int button = click.button();
        if (peek != null) {
            if (button >= 2 && peek.capturesKeys()) {
                peek.mouseClicked(mx, my, button);
                return true;
            }
            if (insidePeek(mx, my)) {
                float hy = peekY + PEEK_HINT * 0.5f + 3f;
                if (my < hy + 9f && mx > peekX + peekW * 0.5f) {
                    endPeek();
                } else {
                    peek.mouseClicked(mx, my, button);
                }
            } else {
                endPeek();
            }
            return true;
        }
        if (button >= 2 && current.capturesKeys()) {
            current.mouseClicked(mx, my, button);
            return true;
        }
        if (button >= 2 && zombie.client.module.setting.BindSetting.mouseCode(button)
                == ModuleManager.get(ClickGuiModule.class).bind().key()) {
            requestClose();
            return true;
        }

        float sw = SEARCH_W;
        float sx = searchX();
        float sy = searchY();
        if (Widgets.inside(mx, my, sx, sy, sw, SEARCH_H)) {
            boolean onClear = query.length() > 0 && mx >= sx + sw - 22f && mx <= sx + sw - 6f;
            if (onClear || button == 1) {
                query.setLength(0);
                onQueryChanged();
            }
            searchFocused = true;
            caretTime = 0f;
            current.mouseClicked(-1.0e4f, -1.0e4f, button);
            return true;
        }
        searchFocused = false;

        for (int i = 0; i < dock.size(); i++) {
            if (Widgets.inside(mx, my, navHitX(i), navHitY(i), navHitW(i), navHitH(i))) {
                current.mouseClicked(-1.0e4f, -1.0e4f, button);
                selectDock(i);
                return true;
            }
        }

        float px = panelX();
        float py = panelY();
        if (button == 0 && Widgets.inside(mx, my, px + pw() - HANDLE - 2f, py + ph() - HANDLE - 2f, HANDLE, HANDLE)) {
            resizing = true;
            resizeW = panelW;
            resizeH = panelH;
            resizeMx = mx;
            resizeMy = my;
            return true;
        }

        boolean inBody = Widgets.inside(mx, my, contentX(), contentTop(), contentW(), contentH());
        current.mouseClicked(inBody ? mx : -1.0e4f, inBody ? my : -1.0e4f, button);
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        zombie.client.module.impl.Sounds.userInput();
        float mx = toGuiX(click.x());
        float my = toGuiY(click.y());
        if (resizing) {
            // the panel stays centered, so the corner moves half as fast as the size changes
            panelW = resizeW + (mx - resizeMx) * 2f;
            panelH = resizeH + (my - resizeMy) * 2f;
            clampSize();
            return true;
        }
        if (peek != null) {
            peek.mouseDragged(mx, my);
            return true;
        }
        current.mouseDragged(mx, my);
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        resizing = false;
        if (peek != null) {
            peek.mouseReleased();
        }
        current.mouseReleased();
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        zombie.client.module.impl.Sounds.userInput();
        float mx = toGuiX(mouseX);
        float my = toGuiY(mouseY);
        if (peek != null) {
            peekScroll.target(peekScroll.target() - (float) verticalAmount * 36f);
            return true;
        }
        if (Widgets.inside(mx, my, panelX(), panelY(), pw(), ph())) {
            Anim s = scrollAnim(current);
            s.target(s.target() - (float) verticalAmount * 42f);
        }
        return true;
    }

    private boolean swallowChar;

    @Override
    public boolean keyPressed(KeyInput input) {
        zombie.client.module.impl.Sounds.userInput();
        int key = input.key();
        if (peek != null) {
            if (peek.capturesKeys()) {
                peek.keyPressed(key);
                swallowChar = !peek.capturesKeys();
                return true;
            }
            if (input.hasCtrl() && (key == GLFW.GLFW_KEY_Z || key == GLFW.GLFW_KEY_Y)) {
                undo(key == GLFW.GLFW_KEY_Y || input.hasShift());
                return true;
            }
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                endPeek();
            } else {
                peek.keyPressed(key);
            }
            return true;
        }
        if (current.capturesKeys()) {
            current.keyPressed(key, input.hasCtrl());
            // the character event of this key arrives right after; it must not start a search
            swallowChar = !current.capturesKeys();
            return true;
        }
        swallowChar = false;
        if (searchFocused) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                if (query.length() > 0) {
                    query.setLength(0);
                    onQueryChanged();
                } else {
                    searchFocused = false;
                }
            } else if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                searchFocused = false;
            } else if (key == GLFW.GLFW_KEY_BACKSPACE && query.length() > 0) {
                if (input.hasCtrl()) {
                    query.setLength(0);
                } else {
                    query.setLength(query.offsetByCodePoints(query.length(), -1));
                }
                onQueryChanged();
            }
            caretTime = 0f;
            return true;
        }
        if (input.hasCtrl() && (key == GLFW.GLFW_KEY_Z || key == GLFW.GLFW_KEY_Y)) {
            undo(key == GLFW.GLFW_KEY_Y || input.hasShift());
            swallowChar = true;
            return true;
        }
        if (current.keyPressed(key, input.hasCtrl())) {
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE || key == ModuleManager.get(ClickGuiModule.class).bind().key()) {
            requestClose();
            return true;
        }
        if (key == GLFW.GLFW_KEY_F && input.hasCtrl()) {
            searchFocused = true;
            caretTime = 0f;
        }
        return true;
    }

    @Override
    public boolean charTyped(CharInput input) {
        zombie.client.module.impl.Sounds.userInput();
        if (!input.isValidChar()) {
            return false;
        }
        if (swallowChar) {
            swallowChar = false;
            return true;
        }
        if (peek != null) {
            peek.charTyped(input.asString());
            return true;
        }
        if (current.capturesKeys()) {
            return current.charTyped(input.asString());
        }
        if (!searchFocused && current.charTyped(input.asString())) {
            return true;
        }
        // typing anywhere starts a search
        searchFocused = true;
        if (query.length() < 32) {
            query.append(input.asString());
            caretTime = 0f;
            onQueryChanged();
        }
        return true;
    }
}
