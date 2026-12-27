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
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Glass;
import zombie.client.ui.Odometer;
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
import java.util.Map;

/**
 * Main menu of the client, always centered: the search capsule above, the glass panel below.
 * The dock lives inside the panel: a recessed tab rising from the bottom edge, joined to it with
 * plain rounded fillets. The active page is marked by a drop in the dock that tears off, travels
 * and settles on the next icon. Resizing runs on springs, so the panel and its pages reflow
 * smoothly. The screen only routes input; drawing goes through the Zombie renderer via
 * {@link UiLayer}.
 */
public final class ClickGuiScreen extends Screen implements UiLayer {
    private static final float INSET = 14f;
    private static final float TITLE_H = 52f;
    private static final float SEARCH_H = 28f;
    private static final float SEARCH_GAP = 10f;
    private static final float DOCK_H = 40f;
    /** Corner radius of the dock tab and of the fillets where it meets the bottom edge. */
    private static final float DOCK_R = 15f;
    private static final float DOCK_FILLET = 10f;
    private static final float DOCK_STEP = 34f;
    private static final float DOCK_PAD = 8f;
    private static final float DIVIDER = 14f;
    private static final float DROP_R = 14f;
    private static final float MIN_W = 460f;
    private static final float MIN_H = 300f;
    private static final float HANDLE = 16f;
    private static final float PAGE_TIME = 0.3f;

    private static int lastPage;
    private static float panelW = 640f;
    private static float panelH = 380f;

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
    private final Odometer counter = new Odometer();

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
        for (int i = 0; i < dockHover.length; i++) {
            dockHover[i] = new Anim(0f, 16f);
        }
    }

    // ------------------------------------------------------------------ geometry

    private boolean titles() {
        return ModuleManager.get(ClickGuiModule.class).titles.enabled();
    }

    private float stackHeight() {
        return SEARCH_H + SEARCH_GAP + shownH.get();
    }

    private float searchY() {
        return (screenH - stackHeight()) * 0.5f;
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
        return searchY() + SEARCH_H + SEARCH_GAP;
    }

    private float dockY() {
        return panelY() + ph() - DOCK_H;
    }

    private float dockW() {
        return DOCK_PAD * 2f + dock.size() * DOCK_STEP + DIVIDER;
    }

    private float dockX() {
        return (screenW - dockW()) * 0.5f;
    }

    /** Center of the dock slot at a fractional index; the divider sits between the two groups. */
    private float slotX(float index) {
        float gap = DIVIDER * Easing.clamp01(index - (categoryCount - 1));
        return dockX() + DOCK_PAD + DOCK_STEP * (index + 0.5f) + gap;
    }

    private float searchW() {
        return Math.min(240f, pw() * 0.5f);
    }

    private float contentTop() {
        return panelY() + (titles() ? TITLE_H : INSET);
    }

    private float contentX() {
        return panelX() + INSET;
    }

    private float contentW() {
        return pw() - INSET * 2f;
    }

    private float contentH() {
        return dockY() - 8f - contentTop();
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

    private void clampSize() {
        float maxW = Math.max(MIN_W, screenW - 24f);
        float maxH = Math.max(MIN_H, screenH - 24f - (SEARCH_H + SEARCH_GAP));
        panelW = Math.max(MIN_W, Math.min(maxW, panelW));
        panelH = Math.max(MIN_H, Math.min(maxH, panelH));
    }

    private float clampedTargetW() {
        float maxW = Math.max(MIN_W, screenW - 24f);
        return Math.max(MIN_W, Math.min(maxW, panelW));
    }

    private float clampedTargetH() {
        float maxH = Math.max(MIN_H, screenH - 24f - (SEARCH_H + SEARCH_GAP));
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
            y = panelY() - h - 12f - SEARCH_H - SEARCH_GAP;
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
        renderDockTab(c, px, py);

        renderSearch(c, pmx, pmy, dt);
        renderDock(c, pmx, pmy, dt);
        if (titles()) {
            renderTitle(c, px, py, dt);
        }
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

    /** Player chip at the right of the search row: skin head avatar plus the session name. */
    private void drawProfileChip(Canvas c) {
        String name = "";
        java.util.UUID uuid = null;
        try {
            net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
            name = mc.getSession().getUsername();
            if (mc.player != null) {
                uuid = mc.player.getUuid();
            } else if (mc.getNetworkHandler() != null) {
                var selfEntry = mc.getNetworkHandler().getPlayerListEntry(name);
                if (selfEntry != null) {
                    uuid = selfEntry.getProfile().id();
                }
            }
        } catch (Throwable ignored) {
        }
        if (name == null || name.isEmpty()) {
            name = "Игрок";
        }
        float chipH = 24f;
        float nameW = Fonts.TEXT_BOLD.width(name, 9.5f);
        float chipW = 16f + nameW + 24f;
        float cx = panelX() + pw() - chipW;
        float cy = searchY() + (SEARCH_H - chipH) * 0.5f;
        float avR = 8f;
        float avX = cx + chipW - 10f - avR;
        float avY = cy + chipH * 0.5f;
        boolean drawn = false;
        if (uuid != null) {
            try {
                net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
                var entry = mc.getNetworkHandler() != null ? mc.getNetworkHandler().getPlayerListEntry(uuid) : null;
                var skin = entry != null ? entry.getSkinTextures()
                        : net.minecraft.client.util.DefaultSkinHelper.getSkinTextures(uuid);
                var view = skin != null ? mc.getTextureManager().getTexture(skin.body().texturePath()).getGlTextureView() : null;
                if (view != null) {
                    Shape av = Shape.rect(avX - avR, avY - avR, avR * 2f, avR * 2f, 6f);
                    c.image(av, view, 8f / 64f, 8f / 64f, 16f / 64f, 16f / 64f, 0xFFFFFFFF, true);
                    c.image(av, view, 40f / 64f, 8f / 64f, 48f / 64f, 16f / 64f, 0xFFFFFFFF, true);
                    drawn = true;
                }
            } catch (Throwable ignored) {
            }
        }
        if (!drawn) {
            c.circle(avX, avY, avR, Theme.accent);
            c.textCentered(Fonts.TEXT_BOLD, name.substring(0, 1).toUpperCase(java.util.Locale.ROOT), avX, avY, 9f, Theme.ON_ACCENT);
        }
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(name, 9.5f, nameW + 30f), cx + 10f, cy + chipH * 0.5f, 9.5f, Theme.TEXT);
    }

    private void renderSearch(Canvas c, float mx, float my, float dt) {
        float sw = searchW();
        float sx = (screenW - sw) * 0.5f;
        float sy = searchY();
        float cy = sy + SEARCH_H * 0.5f;
        boolean over = Widgets.inside(mx, my, sx, sy, sw, SEARCH_H);
        float hv = searchHover.update(dt, over ? 1f : 0f);
        float f = searchFocus.update(dt, searchFocused ? 1f : 0f);
        Shape capsule = Shape.rect(sx, sy, sw, SEARCH_H, SEARCH_H * 0.5f);
        Glass.pane(c, capsule, 18f);
        if (hv > 0.01f || f > 0.01f) {
            c.fill(capsule, Colors.alpha(Theme.SURFACE, Math.max(hv, f)));
        }
        c.icon(Icons.SEARCH, sx + 16f, cy, 11f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, Math.max(hv, f)));

        boolean hasText = query.length() > 0;
        float textX = sx + 31f;
        float textW = sw - 31f - (hasText ? 26f : 12f);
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
            float bx = sx + sw - 15f;
            boolean overClear = Widgets.inside(mx, my, bx - 9f, sy, 18f, SEARCH_H);
            float ch = clearHover.update(dt, overClear ? 1f : 0f);
            c.icon(Icons.CLOSE, bx, cy, 10f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, ch));
            if (overClear) {
                cursor = StandardCursors.POINTING_HAND;
            }
        } else if (over) {
            cursor = StandardCursors.IBEAM;
        }
        if (over && !hasText) {
            cursor = StandardCursors.IBEAM;
        }
        drawProfileChip(c);
    }

    /**
     * The recessed tab of the dock: a rounded rectangle standing on the bottom edge, joined to the
     * edge by circular fillets so its outline turns into the panel's bottom line without a kink.
     */
    private void renderDockTab(Canvas c, float px, float py) {
        float bottom = py + ph();
        float dx = dockX();
        float dw = dockW();
        float dy = dockY();
        Shape tab = Shape.rect(dx, dy, dw, DOCK_H + 20f).radii(DOCK_R, DOCK_R, 0f, 0f)
                .fillet(dx - DOCK_FILLET - 6f, bottom, dw + DOCK_FILLET * 2f + 12f, 30f, 0f, DOCK_FILLET);
        c.pushClip(px, py, pw(), bottom - 1f - py);
        c.fill(tab, Theme.WELL);
        c.stroke(tab, 1f, Theme.HAIRLINE);
        c.popClip();
    }

    /**
     * Dock icons with the drop. The drop is a circle riding a spring through the slots; it shrinks
     * on the way and stretches a little along its path with speed. The slot it left keeps a
     * shrinking circle smooth-unioned with it, so the drop visibly tears off and flows over.
     */
    private void renderDock(Canvas c, float mx, float my, float dt) {
        float cy = dockY() + DOCK_H * 0.5f;
        float search = searching.update(dt, query.length() > 0 ? 1f : 0f);

        // divider between the game categories and the client pages
        float divX = (slotX(categoryCount - 1) + slotX(categoryCount)) * 0.5f;
        c.rect(divX - 0.5f, cy - 9f, 1f, 18f, 0.5f, Theme.HAIRLINE);

        float pos = drop.get();
        float span = Math.max(0.001f, Math.abs(active - dropFrom));
        float travel = Easing.clamp01(1f - Math.abs(active - pos) / span);
        float shrink = (float) Math.sin(Math.PI * travel) * (span > 0.01f ? 1f : 0f);
        float r = DROP_R * (1f - 0.5f * shrink);
        float speed = Math.abs(drop.velocity()) * DOCK_STEP;
        // a capsule as tall as the circle, so the drop never squares off
        float stretch = Math.min(r * 0.9f, speed * 0.012f);
        float dropX = slotX(pos);
        Shape blob = Shape.rect(dropX - r - stretch * 0.5f, cy - r, r * 2f + stretch, r * 2f, r);
        float trail = DROP_R * (1f - Easing.clamp01(dropAge / 0.32f));
        trail = trail * trail / DROP_R;
        if (trail > 0.6f) {
            float tx = slotX(dropFrom);
            blob.merge(tx - trail, cy - trail, trail * 2f, trail * 2f, trail, Math.min(r, trail) * 1.1f);
        }
        float dropAlpha = 1f - search * 0.7f;
        c.fill(blob, Colors.alpha(Colors.withAlpha(Theme.accent, 0x30), dropAlpha));

        int hovered = -1;
        for (int i = 0; i < dock.size(); i++) {
            float x = slotX(i);
            boolean over = Widgets.inside(mx, my, x - DOCK_STEP * 0.5f, dockY(), DOCK_STEP, DOCK_H);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
                hovered = i;
            }
            float cover = Easing.clamp01(1f - Math.abs(x - dropX) / (DROP_R * 1.1f)) * (r / DROP_R) * dropAlpha;
            float hv = dockHover[i].update(dt, over && i != active ? 1f : 0f);
            if (hv > 0.01f) {
                c.circle(x, cy, DROP_R - 1f, Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - cover)));
            }
            int base = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv);
            c.icon(dock.get(i).icon(), x, cy, 12.5f, Colors.lerp(base, Theme.accent, cover));
        }
        // the name of the hovered page floats just above the dock
        for (int i = 0; i < dock.size(); i++) {
            float hv = dockHover[i].get();
            if (hv <= 0.01f || (i != hovered && hv < 0.05f)) {
                continue;
            }
            String name = dock.get(i).title();
            float tw = Fonts.TEXT.width(name, Widgets.SMALL) + 14f;
            float tx = slotX(i) - tw * 0.5f;
            float ty = dockY() - 22f + 3f * (1f - hv);
            c.pushAlpha(hv);
            Shape tip = Shape.rect(tx, ty, tw, 17f, 8.5f);
            c.fill(tip, Theme.solidPanel());
            c.stroke(tip, 1f, Theme.HAIRLINE);
            c.textCentered(Fonts.TEXT, name, slotX(i), ty + 8.5f, Widgets.SMALL, Theme.TEXT_DIM);
            c.popAlpha();
        }
    }

    /**
     * Optional page title: large and heavy on the left, the item count set small against the
     * top of the capitals, like an index. Old and new titles cross over with a short vertical move.
     */
    private void renderTitle(Canvas c, float px, float py, float dt) {
        float e = Easing.inOutCubic(pageT);
        float x = px + INSET + 4f;
        float cy = py + 29f;
        if (previous != null) {
            c.pushAlpha(1f - e);
            drawTitle(c, previous, x, cy - 7f * e, null, dt);
            c.popAlpha();
        }
        c.pushAlpha(previous != null ? e : 1f);
        drawTitle(c, current, x, cy + 7f * (1f - (previous != null ? e : 1f)), counter, dt);
        c.popAlpha();
    }

    private void drawTitle(Canvas c, Page page, float x, float cy, Odometer odometer, float dt) {
        float w = c.text(Fonts.DISPLAY, page.title(), x, cy, Widgets.TITLE, Theme.TEXT);
        String count = page.counter();
        if (count == null) {
            return;
        }
        float capTop = cy - Widgets.TITLE * 0.36f;
        float size = 8.5f;
        float cx = x + w + 5f;
        if (odometer != null) {
            float digits = Fonts.TEXT_BOLD.digitAdvance() * size / Fonts.TEXT_BOLD.base() * count.length();
            odometer.draw(c, Fonts.TEXT_BOLD, count, cx + digits, capTop + 3f, size, Theme.TEXT_FAINT, dt);
        } else {
            c.text(Fonts.TEXT_BOLD, count, cx, capTop + 3f, size, Theme.TEXT_FAINT);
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
        c.pushClip(bx - 2f, by, bw + 4f, bh);
        if (previous != null) {
            c.pushAlpha(1f - e);
            drawPage(c, previous, bx - pageDir * 22f * e, by, bw, bh, -1.0e4f, -1.0e4f, dt, false);
            c.popAlpha();
        }
        c.pushAlpha(previous != null ? e : 1f);
        drawPage(c, current, bx + (previous != null ? pageDir * 22f * (1f - e) : 0f), by, bw, bh, cmx, cmy, dt, true);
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

        float sw = searchW();
        float sx = (screenW - sw) * 0.5f;
        float sy = searchY();
        if (Widgets.inside(mx, my, sx, sy, sw, SEARCH_H)) {
            boolean onClear = query.length() > 0 && mx >= sx + sw - 24f;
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

        float dy = dockY();
        for (int i = 0; i < dock.size(); i++) {
            float x = slotX(i);
            if (Widgets.inside(mx, my, x - DOCK_STEP * 0.5f, dy, DOCK_STEP, DOCK_H)) {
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
