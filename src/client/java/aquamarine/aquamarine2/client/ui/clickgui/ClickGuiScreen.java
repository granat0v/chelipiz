package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.hud.HudEditorScreen;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;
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
 * Main menu of the client. The screen itself only routes input; all drawing goes through
 * the Aquamarine renderer via {@link UiLayer}. The world stays visible: there is no dimming,
 * only the panel blurs what is behind it. Page buttons live in a rail inside the panel.
 */
public final class ClickGuiScreen extends Screen implements UiLayer {
    private static final float RADIUS = 16f;
    private static final float HEADER = 52f;
    private static final float INSET = 14f;
    private static final float CARD_GAP = 8f;
    /** Width of the page rail on the left edge of the panel. */
    private static final float RAIL = 52f;
    private static final float DOCK_R = 14f;
    private static final float DOCK_STEP = 34f;
    private static final float MERGE = 24f;
    private static final float WELL_R = 12f;
    private static final float WELL_PAD = 8f;
    private static final float MIN_W = 460f;
    private static final float MIN_H = 316f;
    private static final float HANDLE = 16f;
    private static final String SEARCH_PAGE = "search";

    private static Category lastCategory = Category.COMBAT;
    private static float panelW = 640f;
    private static float panelH = 380f;

    private final Category[] categories = Category.values();
    private final Map<Module, ModuleCard> cards = new IdentityHashMap<>();
    private final Map<Object, Anim> scroll = new HashMap<>();
    private final Map<Object, Float> contentHeight = new HashMap<>();
    private final List<ModuleCard> interactive = new ArrayList<>();

    private final Anim open = new Anim(0f, 9f);
    private final Anim page = new Anim(1f, 8.5f);
    private final Spring bubble;
    private final Spring posX = new Spring(0f, 170f, 21f);
    private final Spring posY = new Spring(0f, 170f, 21f);
    private final Anim[] dockHover = new Anim[Category.values().length];
    private final Anim handleHover = new Anim(0f, 16f);
    private final Anim editorHover = new Anim(0f, 16f);
    private final Anim searchFocus = new Anim(0f, 14f);
    private final Anim searchHover = new Anim(0f, 16f);
    private final Odometer counter = new Odometer();

    private Category category;
    private Object currentPage;
    private Object previousPage;
    private int pageDir;
    private boolean closing;
    private boolean positioned;

    private boolean resizing;
    private float anchorX;
    private float anchorY;
    private float grabX;
    private float grabY;

    private final StringBuilder query = new StringBuilder();
    private boolean searchFocused;
    private float caretTime;

    private float screenW;
    private float screenH;
    private Cursor cursor = StandardCursors.ARROW;

    public ClickGuiScreen() {
        super(Text.literal("Aquamarine"));
        ClickGuiModule module = ModuleManager.get(ClickGuiModule.class);
        category = module.rememberPage.enabled() ? lastCategory : Category.COMBAT;
        currentPage = category;
        bubble = new Spring(category.ordinal(), 210f, 23f);
        for (int i = 0; i < dockHover.length; i++) {
            dockHover[i] = new Anim(0f, 16f);
        }
    }

    // ------------------------------------------------------------------ geometry

    private float panelX() {
        return posX.get();
    }

    private float panelY() {
        return posY.get();
    }

    private float centerX() {
        return (screenW - panelW) * 0.5f;
    }

    private float centerY() {
        return (screenH - panelH) * 0.5f;
    }

    private float railX() {
        return panelX() + RAIL * 0.5f;
    }

    private float railY(int index) {
        return panelY() + HEADER + DOCK_R + 2f + index * DOCK_STEP;
    }

    private float editorY() {
        return panelY() + panelH - INSET - DOCK_R;
    }

    private float wellX() {
        return panelX() + RAIL;
    }

    private float wellY() {
        return panelY() + HEADER;
    }

    private float wellW() {
        return panelW - RAIL - INSET;
    }

    private float wellH() {
        return panelH - HEADER - INSET;
    }

    private float searchW() {
        return Math.min(160f, panelW * 0.3f);
    }

    private void clampSize() {
        float maxW = Math.max(MIN_W, screenW - 24f);
        float maxH = Math.max(MIN_H, screenH - 24f);
        panelW = Math.max(MIN_W, Math.min(maxW, panelW));
        panelH = Math.max(MIN_H, Math.min(maxH, panelH));
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        ClickGuiModule settings = ModuleManager.get(ClickGuiModule.class);
        Theme.accent = settings.accent.argb() | 0xFF000000;
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();
        clampSize();

        if (!positioned) {
            posX.snap(centerX());
            posY.snap(centerY());
            positioned = true;
        }
        if (resizing) {
            posX.snap(anchorX);
            posY.snap(anchorY);
        } else {
            posX.target(centerX());
            posY.target(centerY());
        }
        posX.update(dt);
        posY.update(dt);
        bubble.target(category.ordinal());
        bubble.update(dt);
        caretTime += dt;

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
        float px = panelX();
        float py = panelY();
        float scale = 0.95f + 0.05f * eo;

        c.pushAlpha(eo);
        c.pushScale(px + panelW * 0.5f, py + panelH * 0.5f, scale);

        Shape panel = Shape.rect(px, py, panelW, panelH, RADIUS);
        c.shadow(panel, 34f, Theme.SHADOW, true);
        int tintAlpha = Math.round(settings.tint.get().floatValue() * 2.55f);
        if (settings.blur.enabled()) {
            c.backdrop(panel, Colors.withAlpha(Theme.PANEL_TINT, tintAlpha));
        } else {
            c.fill(panel, Colors.withAlpha(Theme.PANEL_TINT, Math.max(tintAlpha, 0xE6)));
        }
        c.stroke(panel, 1f, Theme.HAIRLINE);

        renderRail(c, o, mx, my, dt);
        renderHeader(c, px, py, mx, my, dt);
        renderBody(c, px, py, mx, my, dt);
        renderHandle(c, px, py, mx, my, dt);
        c.popTransform();
        c.popAlpha();
    }

    /**
     * Page rail inside the panel. The content well and the bubble of the active page are one
     * smooth-unioned shape, so the bubble flows along the well edge when the page changes.
     */
    private void renderRail(Canvas c, float o, float mx, float my, float dt) {
        float rx = railX();
        float by = railY(0) + bubble.get() * DOCK_STEP;

        // monogram: the wordmark's capital, scaled so its flourishes stay inside the rail
        float size = 24f;
        float[] ink = Fonts.SCRIPT.inkBounds("A", size);
        float fit = Math.min(1f, (RAIL - 14f) / Math.max(1f, ink[1] - ink[0]));
        size *= fit;
        ink = Fonts.SCRIPT.inkBounds("A", size);
        c.text(Fonts.SCRIPT, "A", rx - (ink[0] + ink[1]) * 0.5f, panelY() + 27f - (ink[2] + ink[3]) * 0.5f, size, Theme.TEXT);

        Shape well = Shape.rect(wellX(), wellY(), wellW(), wellH(), WELL_R)
                .merge(rx - DOCK_R, by - DOCK_R, DOCK_R * 2f, DOCK_R * 2f, DOCK_R, MERGE);
        c.fill(well, Theme.WELL);

        // the only glow in the interface: behind the active category icon
        c.shadow(Shape.circle(rx, by, 6f), 15f, Colors.withAlpha(Theme.accent, 0x8C), false);
        for (int i = 0; i < categories.length; i++) {
            float cy = railY(i);
            float appear = Easing.outCubic(Easing.clamp01(o * 1.6f - i * 0.08f));
            float hidden = Easing.clamp01(1f - Math.abs(cy - by) / (DOCK_R * 2.2f));
            boolean over = categories[i] != category && Widgets.inside(mx, my, rx - DOCK_R, cy - DOCK_R, DOCK_R * 2f, DOCK_R * 2f);
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
            float hv = dockHover[i].update(dt, over ? 1f : 0f);
            float shift = (1f - appear) * -6f;
            if (hv > 0.01f) {
                c.circle(rx + shift, cy, DOCK_R - 1f, Colors.alpha(Theme.SURFACE_HOVER, hv * (1f - hidden)));
            }
            c.pushAlpha(appear * (1f - hidden));
            c.icon(categories[i].icon(), rx + shift, cy, 12f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, hv));
            c.popAlpha();
            // the bubble carries the accent copy of whichever icon it is passing,
            // so no icon is ever visible twice while it moves
            if (hidden > 0.01f) {
                c.pushAlpha(hidden * appear);
                c.icon(categories[i].icon(), rx, by, 13f, Theme.accent);
                c.popAlpha();
            }
        }

        float ey = editorY();
        boolean overEditor = Widgets.inside(mx, my, rx - DOCK_R, ey - DOCK_R, DOCK_R * 2f, DOCK_R * 2f);
        if (overEditor) {
            cursor = StandardCursors.POINTING_HAND;
        }
        float ev = editorHover.update(dt, overEditor ? 1f : 0f);
        c.circle(rx, ey, DOCK_R - 1f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, ev));
        c.icon(Icons.LAYOUT, rx, ey, 11f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, ev));
        if (ev > 0.01f) {
            float tw = Fonts.TEXT.width("Редактор HUD", Widgets.SMALL);
            float tx = rx + DOCK_R + 8f;
            c.pushAlpha(ev);
            c.rect(tx, ey - 9f, tw + 14f, 18f, 9f, Theme.CONTROL);
            c.text(Fonts.TEXT, "Редактор HUD", tx + 7f, ey, Widgets.SMALL, Theme.TEXT);
            c.popAlpha();
        }
    }

    private void renderHeader(Canvas c, float px, float py, float mx, float my, float dt) {
        float cy = py + 27f;
        float e = Easing.outCubic(page.get());
        float titleX = px + RAIL + 6f;
        if (previousPage != null && e < 1f) {
            c.pushAlpha(1f - e);
            c.text(Fonts.DISPLAY, pageTitle(previousPage), titleX, cy - 6f * e, Widgets.TITLE, Theme.TEXT);
            c.popAlpha();
        }
        c.pushAlpha(previousPage != null ? e : 1f);
        float tw = c.text(Fonts.DISPLAY, pageTitle(currentPage), titleX, cy + 6f * (1f - (previousPage != null ? e : 1f)),
                Widgets.TITLE, Theme.TEXT);
        c.popAlpha();
        if (previousPage != null && e < 1f) {
            // follow the cross-fading title instead of jumping to the new width
            float pw = Fonts.DISPLAY.width(pageTitle(previousPage), Widgets.TITLE);
            tw = pw + (tw - pw) * e;
        }
        String count = String.valueOf(modulesOf(currentPage).size());
        float countRight = titleX + tw + 8f + Fonts.TEXT.digitAdvance() * Widgets.LABEL / Fonts.TEXT.base() * count.length();
        counter.draw(c, Fonts.TEXT, count, countRight, cy + 0.5f, Widgets.LABEL, Theme.TEXT_FAINT, dt);

        float sw = searchW();
        float sh = 24f;
        float sx = px + panelW - 16f - sw;
        float sy = cy - sh * 0.5f;
        boolean over = Widgets.inside(mx, my, sx, sy, sw, sh);
        if (over) {
            cursor = StandardCursors.IBEAM;
        }
        float hv = searchHover.update(dt, over ? 1f : 0f);
        float f = searchFocus.update(dt, searchFocused ? 1f : 0f);
        int bg = Colors.lerp(Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, hv), Theme.SURFACE_ACTIVE, f);
        c.rect(sx, sy, sw, sh, sh * 0.5f, bg);
        c.icon(Icons.SEARCH, sx + 13f, cy, 10f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, Math.max(hv, f)));

        float textX = sx + 25f;
        float textW = sw - 25f - 10f;
        c.pushClip(textX - 1f, sy, textW + 2f, sh);
        String text = query.toString();
        if (text.isEmpty()) {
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
    }

    private void renderBody(Canvas c, float px, float py, float mx, float my, float dt) {
        float bx = wellX() + WELL_PAD;
        float by = wellY() + WELL_PAD;
        float bw = wellW() - WELL_PAD * 2f;
        float bh = wellH() - WELL_PAD * 2f;
        boolean inBody = Widgets.inside(mx, my, bx, by, bw, bh);
        float cmx = inBody ? mx : -1.0e4f;
        float cmy = inBody ? my : -1.0e4f;

        float e = Easing.outCubic(page.update(dt, 1f));
        interactive.clear();
        c.pushClip(bx, by, bw, bh);
        if (previousPage != null && e < 1f) {
            float shift = pageDir * 26f * e;
            c.pushAlpha(1f - e);
            renderPage(c, previousPage, bx - shift, by, bw, bh, -1.0e4f, -1.0e4f, dt, false);
            c.popAlpha();
        } else {
            previousPage = null;
        }
        float shift = pageDir * 26f * (1f - e);
        c.pushAlpha(previousPage != null ? e : 1f);
        renderPage(c, currentPage, bx + shift, by, bw, bh, cmx, cmy, dt, true);
        c.popAlpha();
        c.popClip();

        float content = contentHeight.getOrDefault(currentPage, 0f);
        if (content > bh) {
            float scrollValue = scrollAnim(currentPage).get();
            float barH = Math.max(24f, bh * bh / content);
            float barY = by + (bh - barH) * (scrollValue / (content - bh));
            c.rect(wellX() + wellW() - 4.5f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, inBody ? 0.8f : 0.35f));
        }
    }

    private void renderPage(Canvas c, Object key, float x, float y, float w, float h, float mx, float my, float dt,
                            boolean interactiveLayer) {
        List<Module> modules = modulesOf(key);
        if (modules.isEmpty()) {
            c.textCentered(Fonts.TEXT, "Ничего не найдено", x + w * 0.5f, y + h * 0.4f, Widgets.LABEL, Theme.TEXT_FAINT);
            contentHeight.put(key, 0f);
            return;
        }
        int columns = w >= 470f ? 2 : 1;
        float colW = (w - CARD_GAP * (columns - 1)) / columns;
        float[] heights = new float[columns];
        float[][] layout = new float[modules.size()][];
        for (int i = 0; i < modules.size(); i++) {
            ModuleCard card = card(modules.get(i));
            int col = i % columns;
            float ch = card.layout(colW, dt);
            layout[i] = new float[]{col, heights[col]};
            heights[col] += ch + CARD_GAP;
        }
        float content = 0f;
        for (float value : heights) {
            content = Math.max(content, value - CARD_GAP);
        }
        contentHeight.put(key, content);

        Anim s = scrollAnim(key);
        float max = Math.max(0f, content - h);
        s.target(Math.max(0f, Math.min(max, s.target())));
        float offset = s.update(dt);

        for (int i = 0; i < modules.size(); i++) {
            ModuleCard card = card(modules.get(i));
            float cx = x + layout[i][0] * (colW + CARD_GAP);
            float cy = y - offset + layout[i][1];
            card.render(c, cx, cy, colW, mx, my, dt);
            if (interactiveLayer) {
                interactive.add(card);
                if (Widgets.inside(mx, my, cx, cy, colW, ModuleCard.HEADER)) {
                    cursor = StandardCursors.POINTING_HAND;
                }
            }
        }
    }

    private void renderHandle(Canvas c, float px, float py, float mx, float my, float dt) {
        boolean over = Widgets.inside(mx, my, px + panelW - HANDLE - 2f, py + panelH - HANDLE - 2f, HANDLE, HANDLE);
        if (over || resizing) {
            cursor = StandardCursors.RESIZE_ALL;
        }
        float hv = handleHover.update(dt, over || resizing ? 1f : 0f);
        float size = 9f + hv;
        c.triangle(px + panelW - 8f - size, py + panelH - 8f - size, size, size, 1.6f,
                Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, hv));
    }

    // ------------------------------------------------------------------ data

    private ModuleCard card(Module module) {
        return cards.computeIfAbsent(module, ModuleCard::new);
    }

    private Anim scrollAnim(Object key) {
        return scroll.computeIfAbsent(key, k -> new Anim(0f, 14f));
    }

    private List<Module> modulesOf(Object key) {
        if (key instanceof Category cat) {
            return ModuleManager.byCategory(cat);
        }
        String q = query.toString().trim().toLowerCase(Locale.ROOT);
        List<Module> result = new ArrayList<>();
        for (Module module : ModuleManager.all()) {
            if (module.name().toLowerCase(Locale.ROOT).contains(q)
                    || module.description().toLowerCase(Locale.ROOT).contains(q)) {
                result.add(module);
            }
        }
        return result;
    }

    private String pageTitle(Object key) {
        return key instanceof Category cat ? cat.title() : "Поиск";
    }

    private void showPage(Object key, int direction) {
        if (key.equals(currentPage)) {
            return;
        }
        previousPage = currentPage;
        currentPage = key;
        pageDir = direction;
        page.snap(0f);
    }

    private void selectCategory(Category next) {
        int dir = Integer.signum(next.ordinal() - category.ordinal());
        category = next;
        lastCategory = next;
        if (query.length() > 0) {
            query.setLength(0);
            searchFocused = false;
        }
        showPage(next, dir == 0 ? 1 : dir);
    }

    private void onQueryChanged() {
        scrollAnim(SEARCH_PAGE).snap(0f);
        showPage(query.length() > 0 ? SEARCH_PAGE : category, 0);
    }

    // ------------------------------------------------------------------ input

    private void requestClose() {
        closing = true;
        searchFocused = false;
        resizing = false;
    }

    @Override
    public void close() {
        requestClose();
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
        if (closing) {
            return true;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        int button = click.button();
        float px = panelX();
        float py = panelY();

        float sw = searchW();
        float sx = px + panelW - 16f - sw;
        float sy = py + 27f - 12f;
        boolean onSearch = Widgets.inside(mx, my, sx, sy, sw, 24f);
        if (onSearch) {
            if (button == 1 && query.length() > 0) {
                query.setLength(0);
                onQueryChanged();
            }
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        searchFocused = false;

        float rx = railX();
        for (int i = 0; i < categories.length; i++) {
            float dx = mx - rx;
            float dy = my - railY(i);
            if (dx * dx + dy * dy <= (DOCK_R + 2f) * (DOCK_R + 2f)) {
                if (categories[i] != category || query.length() > 0) {
                    selectCategory(categories[i]);
                }
                return true;
            }
        }
        float ex = mx - rx;
        float ey = my - editorY();
        if (ex * ex + ey * ey <= (DOCK_R + 2f) * (DOCK_R + 2f)) {
            if (client != null) {
                client.setScreen(new HudEditorScreen(this));
            }
            return true;
        }

        if (button == 0 && Widgets.inside(mx, my, px + panelW - HANDLE - 2f, py + panelH - HANDLE - 2f, HANDLE, HANDLE)) {
            resizing = true;
            anchorX = px;
            anchorY = py;
            grabX = px + panelW - mx;
            grabY = py + panelH - my;
            return true;
        }

        boolean inBody = Widgets.inside(mx, my, wellX() + WELL_PAD, wellY() + WELL_PAD, wellW() - WELL_PAD * 2f, wellH() - WELL_PAD * 2f);
        boolean handled = false;
        for (ModuleCard card : interactive) {
            if (!handled && inBody && card.contains(mx, my)) {
                handled = card.mouseClicked(mx, my, button);
            } else {
                card.mouseClicked(-1.0e4f, -1.0e4f, button);
            }
        }
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        if (resizing) {
            // while dragging the panel is anchored at its top-left corner, so the far edges
            // must stay on screen relative to that anchor, not to the center
            float edge = 12f;
            panelW = Math.min(mx + grabX - anchorX, screenW - edge - anchorX);
            panelH = Math.min(my + grabY - anchorY, screenH - edge - anchorY);
            clampSize();
            return true;
        }
        for (ModuleCard card : interactive) {
            card.mouseDragged(mx, my);
        }
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        resizing = false;
        for (ModuleCard card : cards.values()) {
            card.mouseReleased();
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        float mx = AquaRenderer.fromGuiScaled(mouseX);
        float my = AquaRenderer.fromGuiScaled(mouseY);
        if (Widgets.inside(mx, my, panelX(), panelY(), panelW, panelH)) {
            Anim s = scrollAnim(currentPage);
            s.target(s.target() - (float) verticalAmount * 42f);
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        for (ModuleCard card : cards.values()) {
            if (card.capturesKeys()) {
                card.keyPressed(key);
                return true;
            }
        }
        if (searchFocused) {
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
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
        if (key == GLFW.GLFW_KEY_ESCAPE || key == ModuleManager.get(ClickGuiModule.class).bind().key()) {
            requestClose();
            return true;
        }
        if (key == GLFW.GLFW_KEY_F && input.hasCtrl()) {
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        return true;
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (!searchFocused || !input.isValidChar()) {
            return false;
        }
        if (query.length() < 32) {
            query.append(input.asString());
            caretTime = 0f;
            onQueryChanged();
        }
        return true;
    }
}
