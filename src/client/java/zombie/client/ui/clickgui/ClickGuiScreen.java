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
import java.util.Locale;
import java.util.Map;

/**
 * ClickGui shell, written from scratch around a single layout: the side bar.
 * <p>
 * Left column, top to bottom: the little walking zombie logo (looping, in the theme accent)
 * over the lowercase tracked wordmark, then the page icons in one column — the four game
 * categories, a hairline, then the client pages — and the Discord identity pinned at the
 * bottom. The active icon grows, a bump swells out of the bar edge behind it on a spring,
 * and the icon plays its one-shot signature (the atmosphere cloud sheds drops under a rising
 * sun, the runner streaks, the sword swings a hint, the eye glints); closing the page plays
 * every signature backwards. Clicking the active icon again folds the page away to the
 * ":p / пустенько…" state in the middle of the content area.
 * <p>
 * The header sits at the zombie's level: the page name in lowercase on the left, the search
 * capsule on the right (typing anywhere starts a search). Pages themselves, module cards and
 * setting views are the kept functionality from before — this class is only the shell:
 * routing, navigation, scrolling and transitions. Drawing goes through the Zombie renderer
 * via {@link UiLayer}.
 */
public final class ClickGuiScreen extends Screen implements UiLayer {

    // ------------------------------------------------------------------ geometry
    private static final float BAR_W = 84f;
    private static final float BAR_STEP = 39f;
    private static final float BAR_BASE = 66f;
    private static final float DIVIDER_GAP = 10f;
    private static final float HEADER_H = 48f;
    private static final float SEARCH_W = 216f;
    private static final float SEARCH_H = 30f;
    private static final float INSET = 14f;
    private static final float PAGE_TIME = 0.3f;
    private static final float MIN_W = 540f;
    private static final float MIN_H = 300f;
    private static final float OFFSCREEN = -1.0e4f;

    private static int lastPage;
    private static float panelW = 800f;
    private static float panelH = 480f;

    // ------------------------------------------------------------------ state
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
    private final Anim barOpen = new Anim(1f, 9f);
    private final Anim[] dockHover;
    private final Anim[] iconFx;
    private boolean pageOpen = true;
    private float barOpenVal = 1f;
    private boolean closing;
    private boolean sized;

    private final Anim searchFocus = new Anim(0f, 14f);
    private final Anim searchHover = new Anim(0f, 16f);
    private final Anim clearHover = new Anim(0f, 16f);
    private final StringBuilder query = new StringBuilder();
    private boolean searchFocused;
    private boolean swallowChar;
    private float caretTime;

    private int active;
    private Page current;
    private Page previous;
    private float pageT = 1f;
    private int pageDir = 1;

    private float screenW;
    private float screenH;
    private Cursor cursor = StandardCursors.ARROW;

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
        int ambienceIdx = dock.size();
        dock.add(new AmbiencePage());
        zombie.client.module.impl.visual.Ambience.openPageAction = () -> openDockPage(ambienceIdx);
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
        iconFx = new Anim[dock.size()];
        for (int i = 0; i < dock.size(); i++) {
            dockHover[i] = new Anim(0f, 16f);
            iconFx[i] = new Anim(i == active ? 1f : 0f, 7f);
        }
    }

    // ------------------------------------------------------------------ geometry helpers

    private float panelX() {
        return (screenW - shownW.get()) * 0.5f;
    }

    private float panelY() {
        return (screenH - shownH.get()) * 0.5f;
    }

    private float pw() {
        return shownW.get();
    }

    private float ph() {
        return shownH.get();
    }

    /** Top edge of bar slot {@code i}; a divider gap sits between game and client groups. */
    private float slotY(int i) {
        return panelY() + BAR_BASE + i * BAR_STEP + (i >= categoryCount ? DIVIDER_GAP : 0f);
    }

    /** Center Y of slot {@code index} under the travelling spring. */
    private float slotCY(float index) {
        int i = (int) Math.floor(index);
        float frac = index - i;
        float y0 = slotY(Math.max(0, Math.min(i, dock.size() - 1))) + BAR_STEP * 0.5f;
        float y1 = slotY(Math.max(0, Math.min(i + 1, dock.size() - 1))) + BAR_STEP * 0.5f;
        return i >= dock.size() - 1 ? y0 : y0 + (y1 - y0) * frac;
    }

    private float searchX() {
        return panelX() + BAR_W + 16f + 178f;
    }

    private float searchY() {
        return panelY() + (HEADER_H - SEARCH_H) * 0.5f;
    }

    private float contentX() {
        return panelX() + BAR_W + 16f;
    }

    private float contentW() {
        return pw() - BAR_W - 32f;
    }

    private float contentTop() {
        return panelY() + HEADER_H + 6f;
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
        ModuleCard.peekHandler = card -> {
        };
        zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.OPEN);
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public void renderBackdrop(Canvas c, float dt) {
        // No backdrop dim: the world stays visible behind the menu material.
    }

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
            panelW = Math.max(MIN_W, panelW);
            panelH = Math.max(MIN_H, panelH);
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
            mx = OFFSCREEN;
            my = OFFSCREEN;
        }
        cursor = StandardCursors.ARROW;

        float eo = Easing.outCubic(o);
        float px = panelX();
        float py = panelY();
        c.pushScale(0f, 0f, scale);
        c.pushAlpha(eo);
        c.pushScale(screenW * 0.5f, py + ph() * 0.5f, 0.96f + 0.04f * eo);

        Glass.pane(c, Shape.rect(px, py, pw(), ph(), Theme.RADIUS), 34f);
        renderBar(c, px, py, mx, my, dt);
        renderHeader(c, px, py, mx, my, dt);
        renderBody(c, mx, my, dt);

        c.popTransform();
        c.pushAlpha(eo);
        renderToast(c, dt);
        c.popAlpha();
        c.popTransform();
    }

    // ------------------------------------------------------------------ the side bar

    private static final String[] ZOMBIE_TOP = {
            "..HHHH......",
            ".HHHHHHH....",
            ".HHHHHEH....",
            ".HHHHHHH....",
            "..HHHH......",
            "...TT.......",
            "..BBBBBB....",
            ".BBBBBBBBAAA",
            ".BBBBBBBBAAA",
            "..BBBBBB....",
    };
    private static final String[] ZOMBIE_LEGS_A = {
            "..LLL.LL....",
            "..LL...LL...",
            ".LL.....LL..",
            ".LLL.....LLL",
    };
    private static final String[] ZOMBIE_LEGS_B = {
            "...LLLL.....",
            "....LL......",
            "...LL..LL...",
            "...LLL..LLL.",
    };

    /** Looping walk of the little zombie logo, drawn as pixels in the theme accent. */
    private void drawZombie(Canvas c, float x, float y, float w, float h, float t) {
        int headC = Theme.accent;
        int coatC = Colors.lerp(Theme.accent, 0xFF000000, 0.34f);
        int darkC = Colors.lerp(Theme.accent, 0xFF000000, 0.58f);
        int eyeC = Colors.lerp(Theme.accent, 0xFF000000, 0.78f);
        float u = w / 12f;
        float uy = h / 14f;
        float bob = (float) Math.sin(t * 15f) * 0.6f;
        String[] legs = ((int) Math.floor(t * 2.4f) & 1) == 0 ? ZOMBIE_LEGS_A : ZOMBIE_LEGS_B;
        for (int r = 0; r < ZOMBIE_TOP.length; r++) {
            drawZombieRow(c, ZOMBIE_TOP[r], x, y + bob + r * uy, u, uy, headC, coatC, darkC, eyeC);
        }
        for (int r = 0; r < legs.length; r++) {
            drawZombieRow(c, legs[r], x, y + bob + (10 + r) * uy, u, uy, headC, coatC, darkC, eyeC);
        }
    }

    private void drawZombieRow(Canvas c, String row, float x, float y, float u, float uy,
                               int headC, int coatC, int darkC, int eyeC) {
        for (int i = 0; i < row.length(); i++) {
            int col = switch (row.charAt(i)) {
                case 'H', 'A' -> headC;
                case 'B' -> coatC;
                case 'T', 'L' -> darkC;
                case 'E' -> eyeC;
                default -> 0;
            };
            if (col != 0) {
                c.rect(x + i * u, y, u * 1.05f, uy * 1.05f, u * 0.18f, col);
            }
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
        if (icon == Icons.RAIN) {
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
     * a hairline divider between the game and client groups, Discord identity pinned below.
     */
    private void renderBar(Canvas c, float px, float py, float mx, float my, float dt) {
        Shape side = Shape.rect(px, py, BAR_W, ph()).radii(Theme.RADIUS, 0f, 0f, Theme.RADIUS);
        c.pushClip(px, py, pw(), ph());
        c.fill(side, Theme.WELL);
        c.popClip();
        c.rect(px + BAR_W - 1f, py + 10f, 1f, ph() - 20f, 0.5f, Colors.alpha(Theme.HAIRLINE, 0.8f));

        float zw = 30f;
        drawZombie(c, px + (BAR_W - zw) * 0.5f, py + 7f, zw, 30f, caretTime);
        drawTracked(c, Fonts.BRAND, "zombie", px + BAR_W * 0.5f, py + 46f, 12.5f, 1.7f, Theme.TEXT);
        c.rect(px + 18f, py + 56f, BAR_W - 36f, 1f, 0.5f, Theme.HAIRLINE);

        float dropCY = slotCY(drop.get());
        float bump = barOpenVal;
        if (bump > 0.01f) {
            Shape bumpShape = Shape.rect(px + BAR_W - 20f, dropCY - 17f, 20f + 14f * bump, 34f, 12f);
            c.fill(bumpShape, Colors.alpha(Theme.accent, 0.15f * bump));
            c.stroke(bumpShape, 1f, Colors.alpha(Theme.accent, 0.38f * bump));
        }

        if (categoryCount > 0 && categoryCount < dock.size()) {
            float dy = slotY(categoryCount) - DIVIDER_GAP * 0.5f;
            c.rect(px + 18f, dy, BAR_W - 36f, 1f, 0.5f, Theme.HAIRLINE);
        }

        float iconCx = px + BAR_W * 0.5f;
        for (int i = 0; i < dock.size(); i++) {
            float cy = slotY(i) + BAR_STEP * 0.5f;
            boolean over = Widgets.inside(mx, my, px, slotY(i), BAR_W, BAR_STEP);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            float cover = Easing.clamp01(1f - Math.abs(cy - dropCY) / (BAR_STEP * 0.75f));
            float fx = iconFx[i].update(dt, i == active && pageOpen ? 1f : 0f);
            float hv = dockHover[i].update(dt, over && i != active ? 1f : 0f);
            if (hv > 0.01f) {
                c.fill(Shape.rect(px + 10f, cy - 14f, BAR_W - 20f, 28f, 9f),
                        Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - cover)));
            }
            int col = Colors.lerp(Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv), Theme.accent,
                    cover * (0.4f + 0.6f * barOpenVal));
            drawIconFx(c, dock.get(i).icon(), iconCx, cy, fx);
            float size = 13.5f + 4f * cover * (0.4f + 0.6f * barOpenVal) + 1.5f * hv;
            if (dock.get(i).icon() == Icons.SWORD) {
                float swing = (float) Math.sin(fx * Math.PI) * 0.65f;
                c.icon(dock.get(i).icon(), iconCx, cy, size, swing, col);
            } else {
                c.icon(dock.get(i).icon(), iconCx, cy, size, col);
            }
        }

        float profY = py + ph() - 54f;
        c.rect(px + 18f, profY, BAR_W - 36f, 1f, 0.5f, Theme.HAIRLINE);
        String name = discordName();
        float cx = px + BAR_W * 0.5f;
        drawAvatarCircle(c, cx, profY + 17f, 10f, name, discordOnline());
        c.textCentered(Fonts.NICK, Fonts.NICK.trim(name, 9f, BAR_W - 14f), cx, profY + 34f, 9f, Theme.TEXT);
        c.textCentered(Fonts.TEXT, discordOnline() ? "в сети" : "не в сети", cx, profY + 45f, 6.8f, Theme.TEXT_FAINT);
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
        String name = DiscordIpc.discordName();
        return DiscordIpc.isConnected() && name != null && !name.isEmpty();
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
            c.textCentered(Fonts.TEXT_BOLD, name.substring(0, 1).toUpperCase(Locale.ROOT),
                    cx, cy, r * 0.85f, Theme.ON_ACCENT);
        }
        if (online) {
            c.circle(cx + r * 0.72f, cy + r * 0.72f, 3f, 0xFF57F287);
        }
    }

    // ------------------------------------------------------------------ header

    /** At the zombie's level: the page name in lowercase, the search capsule beside it. */
    private void renderHeader(Canvas c, float px, float py, float mx, float my, float dt) {
        String title = query.length() > 0 ? "поиск"
                : current.title().toLowerCase(Locale.ROOT);
        int col = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, barOpenVal);
        c.text(Fonts.DISPLAY, title, contentX() + 2f, py + HEADER_H * 0.5f, 14f, col);
        renderSearch(c, mx, my, dt);
        c.rect(contentX(), py + HEADER_H - 0.5f, pw() - BAR_W - 28f, 1f, 0f,
                Colors.alpha(Theme.HAIRLINE, 0.55f));
    }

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

    // ------------------------------------------------------------------ body

    private void renderBody(Canvas c, float mx, float my, float dt) {
        float bx = contentX();
        float by = contentTop();
        float bw = contentW();
        float bh = contentH();
        boolean inBody = Widgets.inside(mx, my, bx, by, bw, bh);
        float cmx = inBody ? mx : OFFSCREEN;
        float cmy = inBody ? my : OFFSCREEN;

        float e = Easing.outCubic(pageT);
        c.pushClip(bx - 2f, by, bw + 4f, bh);
        if (!pageOpen && query.length() == 0) {
            float a = 1f - barOpenVal;
            if (a > 0.01f) {
                float cx = bx + bw * 0.5f;
                float cy = by + bh * 0.42f;
                c.pushAlpha(a);
                c.pushScale(cx, cy, 0.92f + 0.08f * a);
                c.textCentered(Fonts.DISPLAY, ":p", cx, cy, 42f, Theme.TEXT);
                c.textCentered(Fonts.TEXT, "пустенько…", cx, cy + 32f, 11.5f, Theme.TEXT_FAINT);
                c.popTransform();
                c.popAlpha();
            }
            c.popClip();
            return;
        }
        if (previous != null) {
            c.pushAlpha(1f - e);
            drawPage(c, previous, bx - pageDir * 22f * e, by, bw, bh, OFFSCREEN, OFFSCREEN, dt, false);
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

    private Anim scrollAnim(Page page) {
        return scroll.computeIfAbsent(page, k -> new Anim(0f, 14f));
    }

    // ------------------------------------------------------------------ undo / redo toast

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

    // ------------------------------------------------------------------ navigation

    private void showPage(Page next, int direction) {
        if (next == current) {
            return;
        }
        current.hidden();
        previous = current;
        current = next;
        pageDir = direction == 0 ? 1 : direction;
        pageT = 0f;
    }

    /** Opens a page from outside the bar (never folds it away, even if already active). */
    private void openDockPage(int index) {
        pageOpen = true;
        if (index != active) {
            selectDock(index);
        }
    }

    private void selectDock(int index) {
        if (index != active) {
            pageOpen = true;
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
            // clicking the active slot again folds the page away ("пустенько…"), once more reopens
            pageOpen = !pageOpen;
            zombie.client.module.impl.Sounds.menu(pageOpen
                    ? zombie.client.sound.UiSounds.Sfx.PAGE : zombie.client.sound.UiSounds.Sfx.CLOSE);
            if (!pageOpen) {
                current.hidden();
            }
        }
    }

    private void onQueryChanged() {
        scrollAnim(searchPage).snap(0f);
        showPage(query.length() > 0 ? searchPage : dock.get(active), 0);
    }

    // ------------------------------------------------------------------ lifecycle

    private void requestClose() {
        if (!closing) {
            zombie.client.module.impl.Sounds.menu(zombie.client.sound.UiSounds.Sfx.CLOSE);
        }
        closing = true;
        searchFocused = false;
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

    // ------------------------------------------------------------------ input

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        zombie.client.module.impl.Sounds.userInput();
        if (closing) {
            return true;
        }
        float mx = toGuiX(click.x());
        float my = toGuiY(click.y());
        int button = click.button();
        if (button >= 2 && current.capturesKeys()) {
            current.mouseClicked(mx, my, button);
            return true;
        }
        if (button >= 2 && zombie.client.module.setting.BindSetting.mouseCode(button)
                == ModuleManager.get(ClickGuiModule.class).bind().key()) {
            requestClose();
            return true;
        }

        float sx = searchX();
        float sy = searchY();
        if (Widgets.inside(mx, my, sx, sy, SEARCH_W, SEARCH_H)) {
            boolean onClear = query.length() > 0 && mx >= sx + SEARCH_W - 22f && mx <= sx + SEARCH_W - 6f;
            if (onClear || button == 1) {
                query.setLength(0);
                onQueryChanged();
            }
            searchFocused = true;
            caretTime = 0f;
            current.mouseClicked(OFFSCREEN, OFFSCREEN, button);
            return true;
        }
        searchFocused = false;

        for (int i = 0; i < dock.size(); i++) {
            if (Widgets.inside(mx, my, panelX(), slotY(i), BAR_W, BAR_STEP)) {
                current.mouseClicked(OFFSCREEN, OFFSCREEN, button);
                selectDock(i);
                return true;
            }
        }

        boolean inBody = Widgets.inside(mx, my, contentX(), contentTop(), contentW(), contentH());
        if (!pageOpen && query.length() == 0) {
            inBody = false;
        }
        current.mouseClicked(inBody ? mx : OFFSCREEN, inBody ? my : OFFSCREEN, button);
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        zombie.client.module.impl.Sounds.userInput();
        current.mouseDragged(toGuiX(click.x()), toGuiY(click.y()));
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        current.mouseReleased();
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        zombie.client.module.impl.Sounds.userInput();
        float mx = toGuiX(mouseX);
        float my = toGuiY(mouseY);
        if (Widgets.inside(mx, my, panelX(), panelY(), pw(), ph())) {
            Anim s = scrollAnim(current);
            s.target(s.target() - (float) verticalAmount * 42f);
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        zombie.client.module.impl.Sounds.userInput();
        int key = input.key();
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
