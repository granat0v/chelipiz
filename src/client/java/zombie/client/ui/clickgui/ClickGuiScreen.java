package zombie.client.ui.clickgui;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.ClickGuiModule;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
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
 * right, underlined by a fine static divider. Resizing runs on springs, so the panel and its pages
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
    private static final float SIDEBAR_W = 176f;
    private static final float BAR_W = 84f;
    private static final float BAR_STEP = 54f;
    /** Vertical offset of the first icon slot below the zombie logo block at the top. */
    private static final float BAR_BASE = 96f;
    /** Space reserved at the bottom of the bar for the pinned Discord profile. */
    private static final float BAR_PROFILE_RESERVE = 76f;
    private static final float SIDEBAR_ROW = 38f;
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
    private final Anim[] iconFx;
    private boolean pageOpen = true;
    private float barOpenVal = 1f;
    private final Anim handleHover = new Anim(0f, 16f);
    private final Anim barOpen = new Anim(1f, 9f);
    private final Anim searchFocus = new Anim(0f, 14f);
    private final Anim searchHover = new Anim(0f, 16f);
    private final Anim clearHover = new Anim(0f, 16f);
    private final Anim searching = new Anim(0f, 10f);
    private final FadeText counter = new FadeText();
    private String layoutMode = "Рейл";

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
        iconFx = new Anim[dock.size()];
        for (int i = 0; i < dockHover.length; i++) {
            dockHover[i] = new Anim(0f, 16f);
            iconFx[i] = new Anim(0f, 7f);
        }
    }

    // ------------------------------------------------------------------ geometry

    private boolean titles() {
        return ModuleManager.get(ClickGuiModule.class).titles.enabled();
    }

    private boolean isBar() {
        return "Боковой бар".equals(layoutMode);
    }

    private boolean isDock() {
        return "Док".equals(layoutMode);
    }

    private boolean isSidebar() {
        return "Сайдбар".equals(layoutMode);
    }

    private boolean isTabs() {
        return "Табы".equals(layoutMode);
    }

    private boolean isPalette() {
        return "Палитра".equals(layoutMode);
    }

    /** Width of the left navigation column (rail, sidebar), or 0 when navigation lives elsewhere. */
    private float navLeftW() {
        if (isBar()) {
            return BAR_W;
        }
        return isSidebar() ? SIDEBAR_W : isDock() || isTabs() || isPalette() ? 0f : RAIL_W;
    }

    private float slotStep() {
        if (isBar()) {
            // Keep every page reachable between the zombie block at the top and the
            // pinned Discord profile below. The divider is part of the layout.
            float divider = categoryCount > 0 && categoryCount < dock.size() ? DIVIDER_GAP : 0f;
            float available = ph() - BAR_BASE - BAR_PROFILE_RESERVE - divider - 8f;
            return Math.max(10f, Math.min(BAR_STEP, available / Math.max(1, dock.size())));
        }
        return isSidebar() ? SIDEBAR_ROW : slotH();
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
        float base = isBar() ? BAR_BASE : isSidebar() ? 70f : 58f;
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
        if (isBar()) {
            return panelX() + BAR_W + 16f + 178f;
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
        String requestedLayout = ModuleManager.get(ClickGuiModule.class).layout.get();
        if (!requestedLayout.equals(layoutMode)) {
            // The folded state belongs to the side bar, not to the whole screen.
            layoutMode = requestedLayout;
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
        dropAge += dt;
        drop.target(active);
        drop.update(dt);
        barOpenVal = barOpen.update(dt, pageOpen || query.length() > 0 ? 1f : 0f);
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
        if (isBar()) {
            renderBarSidebar(c, px, py, pmx, pmy, dt);
        } else if (isSidebar()) {
            renderSidebar(c, px, py, pmx, pmy, dt);
        } else if (!isDock() && !isTabs() && !isPalette()) {
            renderRail(c, px, py, pmx, pmy, dt);
        }
        renderHeader(c, px, py, pmx, pmy, dt);
        if (isTabs()) {
            renderTabStrip(c, px, py, pmx, pmy, dt);
        }
        if (titles()) {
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
        c.text(Fonts.SECONDARY, Fonts.SECONDARY.trim(status, 7f, maxW), tx, cy + 5f, 7f, Theme.TEXT_FAINT);
    }

    /** Header row: Discord identity left, search capsule right, fine divider underneath. */
    private void renderHeader(Canvas c, float px, float py, float mx, float my, float dt) {
        if (isBar()) {
            String title = query.length() > 0 ? "поиск"
                    : current.title().toLowerCase(java.util.Locale.ROOT);
            int col = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, barOpenVal);
            float titleX = contentX() + 2f;
            float titleMax = Math.max(40f, searchX() - titleX - 18f);
            c.text(Fonts.DISPLAY, Fonts.DISPLAY.trim(title, 14f, titleMax),
                    titleX, py + HEADER_H * 0.5f, 14f, col);
            renderSearch(c, mx, my, dt);
            c.rect(contentX(), py + HEADER_H - 0.5f, pw() - navLeftW() - 28f, 1f, 0f,
                    Colors.alpha(Theme.HAIRLINE, 0.55f));
            return;
        }
        if (isSidebar()) {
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
        c.rect(x0, wy, x1 - x0, 0.5f, 0f, Colors.alpha(Theme.HAIRLINE, 0.65f));
    }


    // ------------------------------------------------------------------ side bar

    /* Full-body PvZ-style zombie logo, drawn with smooth vector shapes so it stays
       crisp and detailed at any size. Faithful to the classic Lawnwalker: a big
       green head with heavy eyes and an open toothy mouth, a brown coat over a
       white shirt with a red tie, blue trousers and brown shoes, outstretched
       arms and a two-frame walking gait with a gentle bob. Bold dark outlines
       give the cartoon read; the skin follows the active theme accent while the
       clothing keeps the recognisable PvZ palette. */
    private void drawZombie(Canvas c, float x, float y, float w, float h, float t) {
        int skin = Theme.accent;
        int skinShade = Colors.lerp(skin, 0xFF000000, 0.50f);
        int outline = Colors.lerp(skin, 0xFF000000, 0.68f);
        int coat = 0xFF7A5230;
        int coatShade = 0xFF4A2E18;
        int shirt = 0xFFF2F2EE;
        int tie = 0xFFD23B3B;
        int pants = 0xFF3A5BBF;
        int shoe = 0xFF5A3A22;
        int eyeWhite = 0xFFFFFFFF;
        int pupil = 0xFF1A1A1A;
        int mouth = 0xFF331010;
        int tongue = 0xFFC84A6A;

        float bob = (float) Math.sin(t * 15f) * 0.6f;
        float cx = x + w * 0.5f;
        float cy = y + bob;
        int frame = ((int) Math.floor(t * 2.4f) & 1);
        float armSway = (float) Math.sin(t * 15f) * w * 0.012f;

        // proportions
        float headR = w * 0.235f;
        float headCy = cy + h * 0.145f;
        float torsoTop = headCy + headR * 0.80f;
        float torsoW = w * 0.52f;
        float torsoH = h * 0.30f;
        float torsoX = cx - torsoW * 0.5f;
        float legTop = torsoTop + torsoH * 0.90f;
        float legH = h * 0.22f;
        float legW = w * 0.115f;
        float armW = w * 0.105f;
        float armH = h * 0.24f;
        float armTop = torsoTop + h * 0.02f;

        // ---- legs (behind the body), two walk frames
        float backX = cx - w * 0.12f;
        float frontX = cx + w * 0.12f;
        drawZombieLeg(c, backX + (frame == 0 ? 0f : w * 0.05f),
                legTop + (frame == 0 ? 0f : -h * 0.02f), legW, legH, pants, shoe, outline);
        drawZombieLeg(c, frontX - (frame == 0 ? w * 0.05f : 0f),
                legTop, legW, legH, pants, shoe, outline);

        // ---- back arm
        drawZombieArm(c, cx - w * 0.24f + armSway, armTop, armW, armH, skin, skinShade, outline, true);

        // ---- coat torso
        fillRRect(c, torsoX, torsoTop, torsoW, torsoH, w * 0.10f, coat, outline);
        // coat lapels (shaded)
        fillRRect(c, torsoX + torsoW * 0.10f, torsoTop + h * 0.02f, torsoW * 0.10f, torsoH * 0.50f,
                w * 0.03f, coatShade, 0);
        fillRRect(c, torsoX + torsoW * 0.80f, torsoTop + h * 0.02f, torsoW * 0.10f, torsoH * 0.50f,
                w * 0.03f, coatShade, 0);
        // white shirt on the upper chest
        fillRRect(c, cx - torsoW * 0.18f, torsoTop + h * 0.04f, torsoW * 0.36f, torsoH * 0.34f,
                w * 0.04f, shirt, outline);
        // red tie down the shirt
        fillRRect(c, cx - w * 0.022f, torsoTop + h * 0.05f, w * 0.044f, torsoH * 0.42f,
                w * 0.02f, tie, 0);

        // ---- front arm
        drawZombieArm(c, cx + w * 0.24f - armSway, armTop, armW, armH, skin, skinShade, outline, false);

        // ---- neck
        fillRRect(c, cx - w * 0.045f, headCy + headR * 0.68f, w * 0.09f, h * 0.05f,
                w * 0.02f, skin, 0);

        // ---- head
        fillCircle(c, cx, headCy, headR, skin, outline);
        // jaw / chin shading
        fillRRect(c, cx - headR * 0.70f, headCy + headR * 0.30f, headR * 1.40f, headR * 0.50f,
                headR * 0.30f, skinShade, 0);

        // ---- heavy eyes
        float eyeR = w * 0.075f;
        fillCircle(c, cx - w * 0.098f, headCy - h * 0.018f, eyeR, eyeWhite, outline);
        fillCircle(c, cx + w * 0.085f, headCy - h * 0.026f, eyeR * 0.92f, eyeWhite, outline);
        fillCircle(c, cx - w * 0.098f + eyeR * 0.24f, headCy - h * 0.018f, eyeR * 0.42f, pupil, 0);
        fillCircle(c, cx + w * 0.085f + eyeR * 0.22f, headCy - h * 0.026f, eyeR * 0.40f, pupil, 0);

        // ---- open mouth with teeth and tongue
        float mw = w * 0.20f;
        float mh = h * 0.075f;
        float mTop = headCy + headR * 0.34f;
        fillRRect(c, cx - mw * 0.5f, mTop, mw, mh, mh * 0.4f, mouth, outline);
        for (int i = -1; i <= 1; i++) {
            fillRRect(c, cx + i * mw * 0.28f - mw * 0.05f, mTop + 0.5f,
                    mw * 0.10f, mh * 0.42f, mw * 0.02f, shirt, 0);
        }
        fillRRect(c, cx - mw * 0.22f, mTop + mh * 0.55f, mw * 0.44f, mh * 0.50f,
                mh * 0.2f, tongue, 0);
    }

    private void drawZombieArm(Canvas c, float x, float y, float w, float h,
                               int fill, int shade, int outline, boolean back) {
        int col = back ? shade : fill;
        float rad = w * 0.5f;
        fillRRect(c, x, y + rad, w, h - rad, rad, col, outline);
        fillCircle(c, x + w * 0.5f, y, rad, col, outline);
        fillCircle(c, x + w * 0.5f, y + h, rad * 1.2f, fill, outline);
    }

    private void drawZombieLeg(Canvas c, float x, float y, float w, float h,
                               int pants, int shoe, int outline) {
        float rad = w * 0.5f;
        float shoeH = h * 0.34f;
        fillRRect(c, x, y + rad, w, h - shoeH - rad, rad, pants, outline);
        fillCircle(c, x + w * 0.5f, y, rad, pants, outline);
        fillRRect(c, x - w * 0.15f, y + h - shoeH, w * 1.30f, shoeH, shoeH * 0.4f, shoe, outline);
    }

    private void fillCircle(Canvas c, float cx, float cy, float r, int fill, int outline) {
        c.circle(cx, cy, r, fill);
        if (outline != 0) {
            c.stroke(Shape.circle(cx, cy, r), 1.0f, outline);
        }
    }

    private void fillRRect(Canvas c, float x, float y, float w, float h, float rad, int fill, int outline) {
        c.rect(x, y, w, h, rad, fill);
        if (outline != 0) {
            c.stroke(Shape.rect(x, y, w, h, rad), 1.0f, outline);
        }
    }

    /** Text with manual letter tracking, centered on {@code cx}. */
    private void drawTracked(Canvas c, SdfFont font, String text, float cx, float cy, float size,
                             float tracking, int argb) {
        float total = tracking * (text.length() - 1);
        for (int i = 0; i < text.length(); i++) {
            total += font.width(text.substring(i, i + 1), size);
        }
        float x = cx - total * 0.5f;
        for (int i = 0; i < text.length(); i++) {
            String ch = text.substring(i, i + 1);
            c.text(font, ch, x, cy, size, argb);
            x += font.width(ch, size) + tracking;
        }
    }

    /** One soft crystal sparkle: a plus of two strokes. */
    private void drawSparkle(Canvas c, float x, float y, float r, int argb) {
        c.line(x - r, y, x + r, y, 1.1f, argb);
        c.line(x, y - r, x, y + r, 1.1f, argb);
    }

    /**
     * The selected page's little signature motion, played once on select and reversed on
     * deselect/close (driven by the per-icon {@code fx} value, never looping): the atmosphere
     * cloud sheds drops while a sun rises behind it, movement streaks, the sword swings a hint,
     * the eye glints — everything else gets quiet crystal sparkles.
     */
    private void drawIconFx(Canvas c, int icon, float cx, float cy, float fx) {
        if (fx <= 0.01f) {
            return;
        }
        int col = Colors.alpha(Theme.accent, 0.85f * fx);
        if (icon == Icons.RAIN || icon == Icons.SUN) {
            for (int k = 0; k < 3; k++) {
                float p = Easing.clamp01(fx * 1.5f - k * 0.2f);
                float dy = cy + 8f + p * 5f;
                c.line(cx - 5f + k * 5f, dy, cx - 5f + k * 5f, dy + 3f, 1.3f,
                        Colors.alpha(Theme.accent, 0.75f * p));
            }
            float sx = cx + 9.5f;
            float sy = cy - 10.5f + (1f - fx) * 5f;
            c.circle(sx, sy, 2.4f, col);
            for (int k = 0; k < 4; k++) {
                double a = Math.PI * 0.25 + k * Math.PI * 0.5;
                float len = 2.6f * fx;
                c.line(sx + (float) Math.cos(a) * 3.6f, sy + (float) Math.sin(a) * 3.6f,
                        sx + (float) Math.cos(a) * (3.6f + len), sy + (float) Math.sin(a) * (3.6f + len),
                        1.1f, col);
            }
        } else if (icon == Icons.RUN) {
            for (int k = -1; k <= 1; k++) {
                float len = (3f + 4.5f * fx) * (k == 0 ? 1.25f : 1f);
                c.line(cx - 8f - len, cy + k * 4.5f, cx - 8f, cy + k * 4.5f, 1.2f,
                        Colors.alpha(Theme.accent, 0.6f * fx));
            }
        } else if (icon == Icons.SWORD) {
            drawSparkle(c, cx + 9f, cy - 9f, 2.5f + 1.5f * fx, col);
            drawSparkle(c, cx - 9f, cy + 8f, 1.8f + fx, Colors.alpha(Theme.accent, 0.55f * fx));
        } else if (icon == Icons.EYE) {
            drawSparkle(c, cx + 10f, cy - 8f, 2.2f + 1.4f * fx, col);
            drawSparkle(c, cx - 10f, cy + 7f, 1.6f + fx, Colors.alpha(Theme.accent, 0.55f * fx));
        } else {
            drawSparkle(c, cx + 9.5f, cy - 9f, 2f + 1.3f * fx, col);
        }
    }

    /**
     * The side bar: walking zombie logo and the tracked lowercase wordmark on top, icon slots
     * (the active one grown, with a bump swelling out of the bar edge and its signature fx),
     * hairline dividers between the game and client groups, Discord identity pinned below.
     */
    private void renderBarSidebar(Canvas c, float px, float py, float mx, float my, float dt) {
        Shape side = Shape.rect(px, py, BAR_W, ph()).radii(Theme.RADIUS, 0f, 0f, Theme.RADIUS);
        c.pushClip(px, py, pw(), ph());
        c.fill(side, Theme.WELL);
        c.popClip();
        c.rect(px + BAR_W - 1f, py + 10f, 1f, ph() - 20f, 0.5f, Colors.alpha(Theme.HAIRLINE, 0.8f));

        float zw = 54f;
        drawZombie(c, px + (BAR_W - zw) * 0.5f, py + 6f, zw, 66f, caretTime);
        drawTracked(c, Fonts.BRAND, "zombie", px + BAR_W * 0.5f, py + 80f, 12.5f, 1.7f, Theme.TEXT);
        c.rect(px + 18f, py + 88f, BAR_W - 36f, 1f, 0.5f, Theme.HAIRLINE);

        float dropCY = slotCY(drop.get());
        float bump = barOpenVal;
        if (bump > 0.01f) {
            Shape bumpShape = Shape.rect(px + BAR_W - 20f, dropCY - 21f, 20f + 14f * bump, 42f, 13f);
            c.fill(bumpShape, Colors.alpha(Theme.accent, 0.15f * bump));
            c.stroke(bumpShape, 1f, Colors.alpha(Theme.accent, 0.38f * bump));
        }

        if (categoryCount > 0 && categoryCount < dock.size()) {
            float dy = slotY(categoryCount) - DIVIDER_GAP * 0.5f;
            c.rect(px + 18f, dy, BAR_W - 36f, 1f, 0.5f, Theme.HAIRLINE);
        }

        float iconCx = px + BAR_W * 0.5f;
        for (int i = 0; i < dock.size(); i++) {
            float cy = slotY(i) + slotStep() * 0.5f;
            boolean over = Widgets.inside(mx, my, px, slotY(i), BAR_W, slotStep());
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            float cover = Easing.clamp01(1f - Math.abs(cy - dropCY) / (BAR_STEP * 0.75f));
            float fx = iconFx[i].update(dt, i == active && (pageOpen || query.length() > 0) ? 1f : 0f);
            float hv = dockHover[i].update(dt, over && i != active ? 1f : 0f);
            if (hv > 0.01f) {
                c.fill(Shape.rect(px + 10f, cy - 16f, BAR_W - 20f, 32f, 10f),
                        Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - cover)));
            }
            int col = Colors.lerp(Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv), Theme.accent,
                    cover * (0.4f + 0.6f * barOpenVal));
            drawIconFx(c, dock.get(i).icon(), iconCx, cy, fx);
            float size = 14.5f + 4.5f * cover * (0.4f + 0.6f * barOpenVal) + 1.5f * hv;
            if (dock.get(i).icon() == Icons.SWORD) {
                float swing = (float) Math.sin(fx * Math.PI) * 0.65f;
                c.icon(dock.get(i).icon(), iconCx, cy, size, swing, col);
            } else {
                c.icon(dock.get(i).icon(), iconCx, cy, size, col);
            }
        }

        float profY = py + ph() - 68f;
        c.rect(px + 18f, profY, BAR_W - 36f, 1f, 0.5f, Theme.HAIRLINE);
        String name = discordName();
        float cx = px + BAR_W * 0.5f;
        drawAvatarCircle(c, cx, profY + 21f, 11f, name, discordOnline());
        c.textCentered(Fonts.NICK, Fonts.NICK.trim(name, 9f, BAR_W - 14f), cx, profY + 42f, 9f, Theme.TEXT);
        String status = discordOnline() ? "в сети" : "не в сети";
        c.textCentered(Fonts.TEXT, status, cx, profY + 55f, 6.8f, Theme.TEXT_FAINT);
    }

    /** Wide left sidebar: logo + wordmark, labeled category rows, Discord profile pinned at the bottom. */
    private void renderSidebar(Canvas c, float px, float py, float mx, float my, float dt) {
        Shape side = Shape.rect(px, py, SIDEBAR_W, ph()).radii(Theme.RADIUS, 0f, 0f, Theme.RADIUS);
        c.pushClip(px, py, pw(), ph());
        c.fill(side, Theme.WELL);
        c.popClip();
        c.rect(px + SIDEBAR_W - 1f, py + 10f, 1f, ph() - 20f, 0.5f, Colors.alpha(Theme.HAIRLINE, 0.8f));

        float tile = 26f;
        c.fill(Shape.rect(px + 14f, py + 12f, tile, tile, 8f), Colors.alpha(Theme.accent, 0.16f));
        c.icon(Icons.LOGO, px + 14f + tile * 0.5f, py + 12f + tile * 0.5f, 15f, Theme.accent);
        c.text(Fonts.BRAND, "Zombie", px + 14f + tile + 9f, py + 25f, 11.5f, Theme.TEXT);

        float search = searching.update(dt, query.length() > 0 ? 1f : 0f);
        float dropAlpha = 1f - search * 0.65f;
        float dropCY = slotCY(drop.get());
        Shape activePill = Shape.rect(px + 8f, dropCY - 15f, SIDEBAR_W - 16f, 30f, 9f);
        c.fill(activePill, Colors.alpha(Theme.accent, 0.16f * dropAlpha));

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
            float cover = Easing.clamp01(1f - Math.abs(cy - dropCY) / 27f) * dropAlpha;
            float hv = dockHover[i].update(dt, over && i != active ? 1f : 0f);
            if (hv > 0.01f) {
                c.fill(Shape.rect(px + 8f, cy - 15f, SIDEBAR_W - 16f, 30f, 9f),
                        Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - cover)));
            }
            int base = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv);
            int col = Colors.lerp(base, Theme.accent, cover);
            c.icon(dock.get(i).icon(), px + 27f, cy, 12f, col);
            String label = Fonts.TEXT_BOLD.trim(dock.get(i).title(), 9.5f, SIDEBAR_W - 62f);
            c.text(Fonts.TEXT_BOLD, label, px + 44f, cy + 0.2f, 9.5f, col);
        }

        float profY = py + ph() - 52f;
        c.rect(px + 14f, profY, SIDEBAR_W - 28f, 1f, 0.5f, Theme.HAIRLINE);
        String name = discordName();
        float cx = px + 28f;
        float cy = py + ph() - 26f;
        drawAvatarCircle(c, cx, cy, 12f, name, discordOnline());
        float maxW = SIDEBAR_W - 56f;
        c.text(Fonts.NICK, Fonts.NICK.trim(name, 10f, maxW), cx + 18f, cy - 4f, 10f, Theme.TEXT);
        String status = discordOnline() ? "Discord · в сети" : "Discord не в сети";
        c.text(Fonts.SECONDARY, Fonts.SECONDARY.trim(status, 7f, maxW), cx + 18f, cy + 5f, 7f, Theme.TEXT_FAINT);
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
            c.text(Fonts.SECONDARY, isBar() ? "поиск" : "Поиск", textX, cy, Widgets.LABEL, Theme.TEXT_FAINT);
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
        boolean contentOpen = pageInputOpen();
        float contentAlpha = isBar() ? barOpenVal : 1f;
        boolean inBody = contentOpen && Widgets.inside(mx, my, bx, by, bw, bh);
        float cmx = inBody ? mx : -1.0e4f;
        float cmy = inBody ? my : -1.0e4f;

        c.pushClip(bx - 2f, by, bw + 4f, bh);
        // Closing and opening are a crossfade: the empty state never appears on top of a live page.
        if (isBar() && !contentOpen && contentAlpha < 0.999f) {
            float empty = Easing.outCubic(1f - contentAlpha);
            if (empty > 0.01f) {
                float cx = bx + bw * 0.5f;
                float cy = by + bh * 0.42f;
                c.pushAlpha(empty);
                c.pushScale(cx, cy, 0.94f + 0.06f * empty);
                c.textCentered(Fonts.DISPLAY, ":p", cx, cy, 42f, Theme.TEXT);
                c.popTransform();
                c.popAlpha();
            }
        }
        if (contentAlpha > 0.001f) {
            float e = Easing.outCubic(pageT);
            c.pushAlpha(contentAlpha);
            if (previous != null) {
                c.pushAlpha(1f - e);
                drawPage(c, previous, bx - pageDir * 22f * e, by, bw, bh, -1.0e4f, -1.0e4f, dt, false);
                c.popAlpha();
            }
            c.pushAlpha(previous != null ? e : 1f);
            drawPage(c, current, bx + (previous != null ? pageDir * 22f * (1f - e) : 0f), by, bw, bh,
                    cmx, cmy, dt, contentOpen);
            c.popAlpha();
            c.popAlpha();
        }
        c.popClip();
        // Hairline outline around the live page area so the content reads as a distinct surface.
        c.stroke(Shape.rect(bx, by, bw, bh, 6f), 0.5f, Colors.alpha(Theme.HAIRLINE, 0.6f));
        if (inBody && current.wantsPointer(mx, my)) {
            cursor = StandardCursors.POINTING_HAND;
        }

        float content = contentHeight.getOrDefault(current, 0f);
        if (contentOpen && contentAlpha > 0.99f && content > bh) {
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
        current.mouseReleased();
        current.hidden();
        next.resetAnimation();
        // a page switch in the middle of another one starts from what is visible now
        previous = current;
        current = next;
        pageDir = direction == 0 ? 1 : direction;
        pageT = 0f;
    }

    private void selectDock(int index) {
        if (index != active) {
            zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.PAGE);
            dropFrom = drop.get();
            dropAge = 0f;
            int dir = Integer.signum(index - active);
            active = index;
            lastPage = index;
            if (isBar()) {
                // Choosing another icon always opens its page, even after the previous one was folded.
                pageOpen = true;
            }
            if (query.length() > 0) {
                query.setLength(0);
                searchFocused = false;
            }
            showPage(dock.get(index), dir);
        } else if (query.length() > 0) {
            query.setLength(0);
            searchFocused = false;
            if (isBar()) {
                pageOpen = true;
            }
            showPage(dock.get(index), -1);
        } else if (isBar()) {
            // Clicking the active slot folds/unfolds only the side-bar page.
            pageOpen = !pageOpen;
            if (pageOpen) {
                current.resetAnimation();
            } else {
                current.mouseReleased();
                current.hidden();
            }
            zombie.client.module.impl.Sounds.menu(pageOpen
                    ? zombie.client.sound.UiSounds.Sfx.PAGE : zombie.client.sound.UiSounds.Sfx.CLOSE);
        }
    }

    private void onQueryChanged() {
        scrollAnim(searchPage).snap(0f);
        showPage(query.length() > 0 ? searchPage : dock.get(active), 0);
    }

    /** Hidden side-bar pages must not keep capturing mouse, keyboard or scroll input. */
    private boolean pageInputOpen() {
        return !isBar() || pageOpen || query.length() > 0;
    }

    // ------------------------------------------------------------------ input

    private void requestClose() {
        if (!closing) {
            zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.CLOSE);
        }
        endPeek();
        closing = true;
        searchFocused = false;
        resizing = false;
        current.mouseReleased();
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
        if (button >= 2 && pageInputOpen() && current.capturesKeys()) {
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

        boolean inBody = pageInputOpen()
                && Widgets.inside(mx, my, contentX(), contentTop(), contentW(), contentH());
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
        if (pageInputOpen()) {
            current.mouseDragged(mx, my);
        }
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
        if (pageInputOpen() && Widgets.inside(mx, my, panelX(), panelY(), pw(), ph())) {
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
        if (pageInputOpen() && current.capturesKeys()) {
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
        if (pageInputOpen() && current.keyPressed(key, input.hasCtrl())) {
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
        if (pageInputOpen() && current.capturesKeys()) {
            return current.charTyped(input.asString());
        }
        if (pageInputOpen() && !searchFocused && current.charTyped(input.asString())) {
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
