package zombie.client.ui.clickgui;

import zombie.client.discord.DiscordAvatar;
import zombie.client.discord.DiscordIpc;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.ClickGuiModule;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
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
import java.util.Locale;
import java.util.Map;

/**
 * Main menu of the client, always centered: a flat equipment plate over the live game.
 * A top bar carries the wordmark on the left and the search field plus the Discord identity
 * on the right. Under it runs an index strip: every page is a quiet numbered tab, and a short
 * accent bar rides the dividing hairline on a spring. The page title stands over the content;
 * module pages are master-detail — a plain catalogue list on the left, the selected module's
 * settings on the right, and a status readout along the bottom. The screen only routes input;
 * drawing goes through the Zombie renderer via {@link UiLayer}.
 *
 * <p>Redesigned following the unslop skill by Damir Sokolovsky (heydamir/unslop, CC BY 4.0):
 * quiet neutral chrome, one accent kept for state, sentence-case type, 4px spacing grid.
 */
 */
public final class ClickGuiScreen extends Screen implements UiLayer {
    private static final float INSET = 16f;
    private static final float TOP_H = 48f;
    private static final float STRIP_H = 32f;
    private static final float TITLE_H = 36f;
    private static final float SEARCH_W = 200f;
    private static final float SEARCH_H = 28f;
    private static final float MIN_W = 560f;
    private static final float MIN_H = 320f;
    private static final float HANDLE = 16f;
    private static final float PAGE_TIME = 0.3f;

    // tab metrics: [pad][index][gap][icon][gap][title][pad]
    private static final float TAB_PAD = 8f;
    private static final float TAB_NUM_W = 13f;
    private static final float TAB_GAP_NUM = 4f;
    private static final float TAB_ICON = 11f;
    private static final float TAB_GAP_ICON = 5f;
    private static final float GROUP_GAP = 14f;

    private static int lastPage;
    private static float panelW = 820f;
    private static float panelH = 470f;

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

    private int active;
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
    private boolean swallowChar;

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
        dockHover = new Anim[dock.size()];
        for (int i = 0; i < dockHover.length; i++) {
            dockHover[i] = new Anim(0f, 16f);
        }
    }

    // ------------------------------------------------------------------ geometry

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

    private float contentTop() {
        return panelY() + TOP_H + STRIP_H + TITLE_H + 4f;
    }

    private float contentX() {
        return panelX() + INSET;
    }

    private float contentW() {
        return pw() - INSET * 2f;
    }

    private float contentH() {
        return panelY() + ph() - INSET - contentTop();
    }

    private float searchY() {
        return panelY() + (TOP_H - SEARCH_H) * 0.5f;
    }

    /** Width of the Discord identity block at the right of the top bar. */
    private float discordBlockW() {
        String name = discordName();
        float nickW = Fonts.NICK.width(Fonts.NICK.trim(name, 10f, 110f), 10f);
        float statusW = Fonts.MONO.width(discordStatus(), 7f);
        return 20f + 8f + Math.max(nickW, statusW);
    }

    private String discordStatus() {
        return discordOnline() ? "Discord · в сети" : "Discord не в сети";
    }

    private float searchX() {
        return panelX() + pw() - INSET - discordBlockW() - 12f - SEARCH_W;
    }

    // ------------------------------------------------------------------ index strip geometry

    private float tabWidth(String title, float size) {
        return TAB_PAD * 2f + TAB_NUM_W + TAB_GAP_NUM + TAB_ICON + TAB_GAP_ICON
                + Fonts.TEXT_BOLD.width(title, size);
    }

    private float tabsTotal(float size) {
        float total = GROUP_GAP;
        for (Page page : dock) {
            total += tabWidth(page.title(), size);
        }
        return total;
    }

    /** Tab title size, shrunk just enough for the whole index to fit the panel width. */
    private float tabTitleSize(float avail) {
        float size = 9.5f;
        float total = tabsTotal(size);
        if (total > avail && total > 0f) {
            size = Math.max(7.5f, size * avail / total);
        }
        return size;
    }

    /** Left edges and widths of every tab at the current panel width. */
    private float[][] tabGeometry() {
        float avail = pw() - INSET * 2f;
        float size = tabTitleSize(avail);
        float[] lefts = new float[dock.size()];
        float[] widths = new float[dock.size()];
        float x = panelX() + INSET;
        for (int i = 0; i < dock.size(); i++) {
            if (i == categoryCount) {
                x += GROUP_GAP;
            }
            widths[i] = tabWidth(dock.get(i).title(), size);
            lefts[i] = x;
            x += widths[i];
        }
        return new float[][]{lefts, widths};
    }

    private float interp(float[] a, float index) {
        int i = (int) Math.floor(index);
        float frac = index - i;
        i = Math.max(0, Math.min(i, a.length - 1));
        if (i >= a.length - 1) {
            return a[i];
        }
        return a[i] + (a[i + 1] - a[i]) * frac;
    }

    // ------------------------------------------------------------------ scale and size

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
            peek.setExpanded(false);
        }
        peek = null;
        ModuleCard.peeked = null;
    }

    /** The card alone at the right edge, inside a small panel with a "back" line on top. */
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
        Shape pane = Shape.rect(peekX, peekY, peekW, peekH, 2f);
        c.fill(pane, Theme.solidPanel());
        c.stroke(pane, 1f, Colors.alpha(Theme.HAIRLINE, 0.9f));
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
        // Backdrops intentionally removed for a clean view of the game world behind the panel.
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        float baseW = c.width() / AquaRenderer.uiScale();
        float baseH = c.height() / AquaRenderer.uiScale();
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

        Shape plate = Shape.rect(px, py, pw(), ph(), 2f);
        c.fill(plate, Theme.solidPanel());
        c.stroke(plate, 1f, Colors.alpha(Theme.HAIRLINE, 0.9f));
        renderTopbar(c, px, py, pmx, pmy, dt);
        renderTabStrip(c, px, py, pmx, pmy, dt);
        renderPageTitle(c, px, py, dt);
        renderBody(c, pmx, pmy, dt);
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
            Shape av = Shape.rect(cx - r, cy - r, r * 2f, r * 2f, 4f);
            c.image(av, view, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
            drawn = true;
        }
        if (!drawn) {
            c.circle(cx, cy, r, Theme.accent);
            c.textCentered(Fonts.TEXT_BOLD, name.substring(0, 1).toUpperCase(java.util.Locale.ROOT),
                    cx, cy, r * 0.85f, Theme.ON_ACCENT);
        }
        if (online) {
            c.rect(cx + r * 0.72f - 2.5f, cy + r * 0.72f - 2.5f, 5f, 5f, 1f, 0xFF57F287);
        }
    }

    /** Top bar: wordmark left, search capsule and the Discord identity right-aligned. */
    private void renderTopbar(Canvas c, float px, float py, float mx, float my, float dt) {
        float cy = py + TOP_H * 0.5f;
        float tile = 26f;
        float tx = px + INSET;
        c.fill(Shape.rect(tx, cy - tile * 0.5f, tile, tile, 2f), Colors.alpha(Theme.accent, 0.10f));
        c.icon(Icons.LOGO, tx + tile * 0.5f, cy, 15f, Theme.accent);
        c.text(Fonts.BRAND, "zombie", tx + tile + 10f, cy, 12.5f, Theme.TEXT);

        float blockW = discordBlockW();
        float right = px + pw() - INSET;
        float bx = right - blockW;
        float r = 10f;
        String name = discordName();
        drawAvatarCircle(c, bx + r, cy, r, name, discordOnline());
        float textX = bx + r * 2f + 8f;
        float maxW = Math.max(40f, right - textX);
        c.text(Fonts.NICK, Fonts.NICK.trim(name, 10f, maxW), textX, cy - 4.5f, 10f, Theme.TEXT);
        c.text(Fonts.MONO, Fonts.MONO.trim(discordStatus(), 7f, maxW), textX, cy + 5f, 7f, Theme.TEXT_FAINT);

        renderSearch(c, mx, my, dt);
    }

    /** Search capsule in the top bar, left of the Discord identity. */
    private void renderSearch(Canvas c, float mx, float my, float dt) {
        float sx = searchX();
        float sy = searchY();
        float sw = SEARCH_W;
        float cy = sy + SEARCH_H * 0.5f;
        boolean over = Widgets.inside(mx, my, sx, sy, sw, SEARCH_H);
        float hv = searchHover.update(dt, over ? 1f : 0f);
        float f = searchFocus.update(dt, searchFocused ? 1f : 0f);
        float lineA = Math.max(hv, f);
        c.rect(sx, sy + SEARCH_H - 1f, sw, 1f, 0f,
                f > 0.05f ? Colors.lerp(Colors.alpha(Theme.HAIRLINE, 0.9f), Theme.accent, f)
                        : Colors.alpha(Theme.HAIRLINE, 0.55f + hv * 0.35f));
        c.icon(Icons.SEARCH, sx + 8f, cy, 10f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, lineA));

        boolean hasText = query.length() > 0;
        float textX = sx + 22f;
        float textW = sw - 22f - 10f - (hasText ? 22f : 0f);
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

    /** Index strip: one numbered tab per page over a hairline; the accent bar rides on a spring. */
    private void renderTabStrip(Canvas c, float px, float py, float mx, float my, float dt) {
        float searchingA = searching.update(dt, query.length() > 0 ? 1f : 0f);
        float[][] g = tabGeometry();
        float[] lefts = g[0];
        float[] widths = g[1];
        float size = tabTitleSize(pw() - INSET * 2f);
        float yTop = py + TOP_H;
        float cy = yTop + STRIP_H * 0.5f - 1f;
        float dim = 1f - searchingA * 0.45f;

        for (int i = 0; i < dock.size(); i++) {
            Page page = dock.get(i);
            boolean sel = i == active;
            boolean over = Widgets.inside(mx, my, lefts[i], yTop, widths[i], STRIP_H);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            float hv = dockHover[i].update(dt, over ? 1f : 0f);
            int titleCol = sel ? Theme.TEXT : Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv);
            int numCol = sel ? Theme.accent : Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, hv);
            c.pushAlpha(dim);
            float tx = lefts[i] + TAB_PAD;
            c.text(Fonts.MONO, (i < 9 ? "0" : "") + (i + 1), tx, cy, 8f, numCol);
            tx += TAB_NUM_W + TAB_GAP_NUM;
            c.icon(page.icon(), tx + TAB_ICON * 0.5f, cy, TAB_ICON, titleCol);
            tx += TAB_ICON + TAB_GAP_ICON;
            c.text(Fonts.TEXT_BOLD, page.title(), tx, cy, size, titleCol);
            c.popAlpha();
        }

        float divY = yTop + STRIP_H - 1f;
        c.rect(px + INSET, divY, pw() - INSET * 2f, 1f, 0f, Colors.alpha(Theme.HAIRLINE, 0.85f));
        float barA = 1f - searchingA;
        if (barA > 0.01f) {
            float bx = interp(lefts, drop.get());
            float bw = interp(widths, drop.get());
            c.rect(bx + TAB_PAD * 0.5f, divY - 0.5f, Math.max(12f, bw - TAB_PAD), 2f, 1f,
                    Colors.alpha(Theme.accent, barA));
        }
    }

    /** Page title in the wide face over the content, with its counter; old title fades up and out. */
    private void renderPageTitle(Canvas c, float px, float py, float dt) {
        Page shown = query.length() > 0 ? searchPage : current;
        if (shown == null) {
            return;
        }
        float x = px + INSET;
        float cy = py + TOP_H + STRIP_H + TITLE_H * 0.5f - 2f;
        float e = Easing.outCubic(pageT);
        if (previous != null && previous != shown) {
            c.pushAlpha(1f - e);
            c.text(Fonts.DISPLAY, previous.title(), x, cy - 4f * e, 19f, Theme.TEXT_DIM);
            c.popAlpha();
        }
        c.pushAlpha(previous != null ? e : 1f);
        float w = c.text(Fonts.DISPLAY, shown.title(), x, cy + (previous != null ? 4f * (1f - e) : 0f), 19f, Theme.TEXT);
        String count = shown.counter();
        if (count != null) {
            c.text(Fonts.MONO, count, x + w + 10f, cy - 2f, 10f, Colors.alpha(Theme.accent, 0.9f));
        }
        c.popAlpha();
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
        c.pushClip(bx - 2f, by, bw + 4f, bh);
        if (previous != null) {
            c.pushAlpha(1f - e);
            drawPage(c, previous, bx - pageDir * 22f * e, by, bw, bh, -1.0e4f, -1.0e4f, dt);
            c.popAlpha();
        }
        c.pushAlpha(previous != null ? e : 1f);
        drawPage(c, current, bx + (previous != null ? pageDir * 22f * (1f - e) : 0f), by, bw, bh, cmx, cmy, dt);
        c.popAlpha();
        c.popClip();
        if (inBody && current != null && current.wantsPointer(mx, my)) {
            cursor = StandardCursors.POINTING_HAND;
        }

        float content = current == null ? 0f : contentHeight.getOrDefault(current, 0f);
        if (content > bh) {
            float value = scrollAnim(current).get();
            float barH = Math.max(24f, bh * bh / content);
            float barY = by + (bh - barH) * (value / (content - bh));
            c.rect(panelX() + pw() - 9f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, inBody ? 0.8f : 0.35f));
        }
    }

    private void drawPage(Canvas c, Page page, float x, float y, float w, float h, float mx, float my, float dt) {
        if (page == null) {
            return;
        }
        Anim s = scrollAnim(page);
        if (page.takeScrollReset()) {
            s.snap(0f);
        }
        float content = contentHeight.getOrDefault(page, 0f);
        s.target(Math.max(0f, Math.min(Math.max(0f, content - h), s.target())));
        float offset = s.update(dt);
        float measured = page.render(c, x, y - offset, w, h, mx, my, dt, true);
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
        if (current != null) {
            current.hidden();
        }
        // a page switch in the middle of another one starts from what is visible now
        previous = current;
        current = next;
        pageDir = direction == 0 ? 1 : direction;
        pageT = 0f;
    }

    private void selectDock(int index) {
        if (index != active) {
            zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.PAGE);
            int dir = Integer.signum(index - active);
            active = index;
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
        } else {
            // clicking the open tab again returns to the top of its page
            scrollAnim(dock.get(index)).snap(0f);
        }
    }

    private void onQueryChanged() {
        scrollAnim(searchPage).snap(0f);
        if (query.length() > 0) {
            showPage(searchPage, 0);
        } else {
            showPage(dock.get(active), 0);
        }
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
        if (current != null) {
            current.hidden();
        }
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
        if (button >= 2 && current != null && current.capturesKeys()) {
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
            if (current != null) {
                current.mouseClicked(-1.0e4f, -1.0e4f, button);
            }
            return true;
        }
        searchFocused = false;

        float[][] g = tabGeometry();
        float[] lefts = g[0];
        float[] widths = g[1];
        for (int i = 0; i < dock.size(); i++) {
            if (Widgets.inside(mx, my, lefts[i], panelY() + TOP_H, widths[i], STRIP_H)) {
                if (current != null) {
                    current.mouseClicked(-1.0e4f, -1.0e4f, button);
                }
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
        if (current != null) {
            current.mouseClicked(inBody ? mx : -1.0e4f, inBody ? my : -1.0e4f, button);
        }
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
        if (current != null) {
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
        if (current != null) {
            current.mouseReleased();
        }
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
        if (current != null && Widgets.inside(mx, my, panelX(), panelY(), pw(), ph())) {
            Anim s = scrollAnim(current);
            s.target(s.target() - (float) verticalAmount * 42f);
        }
        return true;
    }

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
        if (current != null && current.capturesKeys()) {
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
        if (current != null && current.keyPressed(key, input.hasCtrl())) {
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
        if (current != null && current.capturesKeys()) {
            return current.charTyped(input.asString());
        }
        if (!searchFocused && current != null && current.charTyped(input.asString())) {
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
