package zombie.client.ui.clickgui;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Master-detail module browser, in the spirit of Rockstar but drawn our way.
 *
 * <p>Left: a plain list of the category's modules (or the search results) — name, bind chip,
 * state dot. Click selects, a repeat click (or Enter, or the dot, or right click) toggles,
 * middle click waits for a key. Arrow keys move the selection.
 *
 * <p>Right: the selected module's own pane — its category caption, the name in the loud display
 * face, a description and the big switch, then every setting, scrolling on its own. The page
 * itself never scrolls; the wheel over a column scrolls that column.
 */
final class ModulesPage extends Page {
    private static final float LIST_W = 218f;
    private static final float COL_GAP = 14f;
    private static final float ROW_H = 27f;
    private static final float ROW_GAP = 2f;
    private static final float STEP = ROW_H + ROW_GAP;
    private static final float PANE_PAD = 14f;
    private static final float FOOTER_H = 20f;

    private final String title;
    private final int icon;
    private final Supplier<List<Module>> source;
    private final Map<Module, ModuleCard> cards;
    private final Map<Module, Anim> rowHovers = new IdentityHashMap<>();

    private Module selected;
    private List<Module> lastList = List.of();
    private float enterAge = 10f;
    private boolean entering;
    private boolean navToSelected;

    private final Anim listScroll = new Anim(0f, 16f);
    private final Anim settingsScroll = new Anim(0f, 16f);
    private final Anim selFade = new Anim(1f, 12f);

    // geometry of the last render, for hit tests
    private float gListX;
    private float gListTop;
    private float gListW = LIST_W;
    private float gListH;
    private float gListScroll;
    private float gMaxList;
    private float gPaneX;
    private float gPaneY;
    private float gPaneW;
    private float gPaneH;
    private float gSettingsTop;
    private float gMaxSettings;

    private ModulesPage(String title, int icon, Supplier<List<Module>> source, Map<Module, ModuleCard> cards) {
        this.title = title;
        this.icon = icon;
        this.source = source;
        this.cards = cards;
    }

    static ModulesPage of(Category category, Map<Module, ModuleCard> cards) {
        return new ModulesPage(category.title(), category.icon(), () -> ModuleManager.byCategory(category), cards);
    }

    static ModulesPage search(Supplier<String> query, Map<Module, ModuleCard> cards) {
        return new ModulesPage("Поиск", Icons.SEARCH, () -> {
            String q = query.get().trim().toLowerCase(Locale.ROOT);
            List<Module> result = new ArrayList<>();
            for (Module module : ModuleManager.all()) {
                if (module.isSettingsOnly() || module.category() == Category.CLIENT) {
                    continue;
                }
                if (module.name().toLowerCase(Locale.ROOT).contains(q)
                        || module.description().toLowerCase(Locale.ROOT).contains(q)) {
                    result.add(module);
                }
            }
            return result;
        }, cards);
    }

    @Override
    String title() {
        return title;
    }

    @Override
    int icon() {
        return icon;
    }

    @Override
    String counter() {
        return String.valueOf(source.get().size());
    }

    private void ensureSelected(List<Module> modules) {
        if (selected != null && modules.contains(selected)) {
            return;
        }
        Module next = null;
        for (Module module : modules) {
            if (module.isEnabled()) {
                next = module;
                break;
            }
        }
        if (next == null && !modules.isEmpty()) {
            next = modules.get(0);
        }
        selected = next;
        selFade.snap(0f);
        settingsScroll.snap(0f);
    }

    private void select(Module module) {
        if (module != selected) {
            selected = module;
            selFade.snap(0f);
            settingsScroll.snap(0f);
        }
    }

    private ModuleCard selectedCard() {
        return selected == null ? null : cards.computeIfAbsent(selected, ModuleCard::new);
    }

    private ModuleCard listeningCard() {
        for (ModuleCard card : cards.values()) {
            if (card.listening()) {
                return card;
            }
        }
        return null;
    }

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        List<Module> modules = source.get();
        lastList = modules;
        ensureSelected(modules);
        selFade.update(dt, 1f);
        if (live) {
            if (!entering) {
                entering = true;
                enterAge = 0f;
            }
            enterAge += dt;
        }

        float listW = Math.min(LIST_W, w * 0.36f);
        float paneX = x + listW + COL_GAP;
        float paneW = w - listW - COL_GAP;
        float listTop = y + 2f;
        float listH = Math.max(40f, viewH - FOOTER_H - 4f);

        gListX = x;
        gListTop = listTop;
        gListW = listW;
        gListH = listH;
        gPaneX = paneX;
        gPaneY = y;
        gPaneW = paneW;
        gPaneH = viewH;

        // divider between the columns
        c.rect(x + listW + COL_GAP * 0.5f - 0.5f, y + 2f, 1f, Math.max(0f, viewH - 4f), 0f,
                Colors.alpha(Theme.HAIRLINE, 0.7f));

        // ------------------------------------------------------------ left: module list
        float contentH = modules.size() * STEP;
        gMaxList = Math.max(0f, contentH - listH);
        listScroll.target(Math.max(0f, Math.min(gMaxList, listScroll.target())));
        if (navToSelected && selected != null) {
            int idx = modules.indexOf(selected);
            if (idx >= 0) {
                float rowTop = idx * STEP;
                if (rowTop < listScroll.target()) {
                    listScroll.target(rowTop);
                } else if (rowTop + ROW_H > listScroll.target() + listH) {
                    listScroll.target(rowTop + ROW_H - listH);
                }
            }
            navToSelected = false;
        }
        float scroll = listScroll.update(dt);
        gListScroll = scroll;

        c.pushClip(x - 2f, listTop, listW + 4f, listH);
        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            float rowY = listTop - scroll + i * STEP;
            if (rowY + ROW_H < listTop || rowY > listTop + listH) {
                continue;
            }
            float dy = 0f;
            float alpha = 1f;
            if (live && entering && enterAge < 1.2f) {
                float local = Easing.clamp01((enterAge - i * 0.03f) / 0.35f);
                if (local < 1f) {
                    float e = Easing.outCubic(local);
                    alpha = e;
                    dy = (1f - e) * 5f;
                }
            }
            float drawY = rowY + dy;
            boolean over = Widgets.inside(mx, my, x, drawY, listW, ROW_H);
            Anim hovAnim = rowHovers.computeIfAbsent(module, k -> new Anim(0f, 16f));
            float hov = hovAnim.update(dt, over ? 1f : 0f);
            boolean sel = module == selected;
            ModuleCard card = cards.get(module);
            boolean listening = card != null && card.listening();

            if (alpha < 1f) {
                c.pushAlpha(alpha);
            }
            if (sel) {
                c.fill(Shape.rect(x, drawY, listW, ROW_H, 8f), Colors.alpha(Theme.SURFACE_ACTIVE, 0.85f));
                c.rect(x + 2f, drawY + 6f, 2.5f, ROW_H - 12f, 1.25f, Theme.accent);
            } else if (hov > 0.01f) {
                c.fill(Shape.rect(x, drawY, listW, ROW_H, 8f), Colors.alpha(Theme.SURFACE, hov * 0.55f));
            }

            float cy = drawY + ROW_H * 0.5f;
            String key = module.bind().isBound() ? KeyNames.name(module.bind().key()) : "";
            float nameMaxW = listW - 11f - 30f - (!key.isEmpty() && !listening ? Widgets.keycapWidth(key) + 6f : 0f);
            int nameCol;
            if (listening) {
                nameCol = Theme.accent;
            } else if (module.isEnabled()) {
                nameCol = Theme.TEXT;
            } else {
                nameCol = Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, Math.max(hov, sel ? 0.7f : 0f));
            }
            c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(module.name(), 9.5f, Math.max(30f, nameMaxW)),
                    x + 11f, cy, 9.5f, nameCol);

            if (listening) {
                for (int d = 0; d < 3; d++) {
                    c.circle(x + listW - 20f + d * 5f, cy, 1.4f, Theme.accent);
                }
            } else {
                if (!key.isEmpty()) {
                    Widgets.keycap(c, key, x + listW - 24f, cy, Theme.SURFACE_ACTIVE, Theme.TEXT_DIM);
                }
                c.circle(x + listW - 11f, cy, 2.6f,
                        module.isEnabled() ? Theme.accent : Colors.alpha(Theme.TEXT_FAINT, 0.45f));
            }
            if (alpha < 1f) {
                c.popAlpha();
            }
        }
        c.popClip();

        if (modules.isEmpty()) {
            c.textCentered(Fonts.TEXT, "Ничего не найдено", x + listW * 0.5f, listTop + listH * 0.4f,
                    Widgets.LABEL, Theme.TEXT_FAINT);
        } else {
            c.text(Fonts.TEXT, Fonts.TEXT.trim("↑↓ выбор · Enter вкл/выкл · СКМ бинд", 8f, listW),
                    x + 2f, y + viewH - 6f, 8f, Colors.alpha(Theme.TEXT_FAINT, 0.8f));
        }

        // ------------------------------------------------------------ right: detail pane
        Shape pane = Shape.rect(paneX, y, paneW, viewH, 12f);
        c.fill(pane, Colors.alpha(Theme.SURFACE, 0.45f));
        c.stroke(pane, 1f, Colors.alpha(Theme.HAIRLINE, 0.6f));

        ModuleCard card = selectedCard();
        if (card == null) {
            c.textCentered(Fonts.TEXT, "Выберите модуль слева", paneX + paneW * 0.5f, y + viewH * 0.45f,
                    Widgets.LABEL, Theme.TEXT_FAINT);
            gSettingsTop = y;
            gMaxSettings = 0f;
            return viewH;
        }

        float innerX = paneX + PANE_PAD;
        float innerW = paneW - PANE_PAD * 2f;
        float settingsContent = card.detailSettingsHeight(innerW, dt);
        float settingsTop = y + 10f + ModuleCard.DETAIL_H + 10f;
        float settingsH = Math.max(20f, y + viewH - 10f - settingsTop);
        gSettingsTop = settingsTop;
        gMaxSettings = Math.max(0f, settingsContent - settingsH);
        settingsScroll.target(Math.max(0f, Math.min(gMaxSettings, settingsScroll.target())));
        float sScroll = settingsScroll.update(dt);

        c.pushAlpha(Math.max(0f, Math.min(1f, selFade.get())));
        card.renderDetailHeader(c, innerX, y + 10f, innerW, mx, my, dt);
        c.rect(innerX, y + 10f + ModuleCard.DETAIL_H + 2f, innerW, 1f, 0f,
                Colors.alpha(Theme.HAIRLINE, 0.7f));
        c.pushClip(innerX - 2f, settingsTop, innerW + 4f, settingsH);
        if (!card.hasSettings()) {
            c.text(Fonts.TEXT, "У модуля нет настроек", innerX + 2f, settingsTop + 10f,
                    Widgets.LABEL, Theme.TEXT_FAINT);
        } else {
            card.renderSettingsList(c, innerX, settingsTop - sScroll, innerW, mx, my, dt);
        }
        c.popClip();
        c.popAlpha();
        return viewH;
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        ModuleCard lc = listeningCard();
        if (lc != null) {
            return lc.bindClick(button);
        }
        if (button >= 2) {
            ModuleCard sc = selectedCard();
            if (sc != null && sc.capturesKeys()) {
                return sc.detailMouseClicked(mx, my, button);
            }
        }
        // left list
        if (Widgets.inside(mx, my, gListX, gListTop, gListW, gListH)) {
            float rel = my - (gListTop - gListScroll);
            int idx = (int) Math.floor(rel / STEP);
            if (idx >= 0 && idx < lastList.size() && rel - idx * STEP < ROW_H) {
                Module module = lastList.get(idx);
                if (button == 2) {
                    select(module);
                    ModuleCard card = selectedCard();
                    if (card != null) {
                        card.startListening();
                    }
                } else if (button == 0) {
                    boolean dotZone = mx >= gListX + gListW - 24f;
                    if (dotZone) {
                        select(module);
                        module.toggle();
                    } else if (module == selected) {
                        module.toggle();
                    } else {
                        select(module);
                    }
                } else if (button == 1) {
                    select(module);
                    module.toggle();
                }
            }
            return true;
        }
        // right pane
        if (Widgets.inside(mx, my, gPaneX, gPaneY, gPaneW, gPaneH)) {
            ModuleCard card = selectedCard();
            if (card != null) {
                if (card.detailHeaderClicked(mx, my, button)) {
                    return true;
                }
                return card.detailMouseClicked(mx, my, button);
            }
            return true;
        }
        for (ModuleCard card : cards.values()) {
            card.cancelListening();
        }
        return false;
    }

    @Override
    void mouseDragged(float mx, float my) {
        ModuleCard card = selectedCard();
        if (card != null) {
            card.mouseDragged(mx, my);
        }
    }

    @Override
    void mouseReleased() {
        for (ModuleCard card : cards.values()) {
            card.mouseReleased();
        }
    }

    @Override
    boolean mouseScrolled(float mx, float my, float amount) {
        if (Widgets.inside(mx, my, gListX, gListTop, gListW, gListH)) {
            listScroll.target(Math.max(0f, Math.min(gMaxList, listScroll.target() - amount * 36f)));
            return true;
        }
        if (Widgets.inside(mx, my, gPaneX, gPaneY, gPaneW, gPaneH) && my >= gSettingsTop - 4f) {
            settingsScroll.target(Math.max(0f, Math.min(gMaxSettings, settingsScroll.target() - amount * 42f)));
            return true;
        }
        return false;
    }

    @Override
    boolean keyPressed(int key, boolean ctrl) {
        ModuleCard lc = listeningCard();
        if (lc != null) {
            lc.keyPressed(key);
            return true;
        }
        ModuleCard card = selectedCard();
        if (card != null && card.capturesKeys()) {
            card.keyPressed(key);
            return true;
        }
        if (ctrl) {
            return false;
        }
        if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_DOWN) {
            if (selected == null || lastList.isEmpty()) {
                return false;
            }
            int idx = lastList.indexOf(selected);
            int next = key == GLFW.GLFW_KEY_UP ? Math.max(0, idx - 1) : Math.min(lastList.size() - 1, idx + 1);
            if (next != idx) {
                select(lastList.get(next));
                navToSelected = true;
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE) {
            if (selected != null) {
                selected.toggle();
                return true;
            }
        }
        return false;
    }

    @Override
    boolean charTyped(String text) {
        ModuleCard card = selectedCard();
        if (card != null && card.charTyped(text)) {
            return true;
        }
        // the space character of the toggle key press must not start a search
        return " ".equals(text);
    }

    @Override
    boolean capturesKeys() {
        if (listeningCard() != null) {
            return true;
        }
        ModuleCard card = selectedCard();
        return card != null && card.capturesKeys();
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        return Widgets.inside(mx, my, gListX, gListTop, gListW, gListH)
                || Widgets.inside(mx, my, gPaneX, gPaneY, gPaneW, gPaneH);
    }

    @Override
    void hidden() {
        entering = false;
        enterAge = 10f;
        for (ModuleCard card : cards.values()) {
            card.cancelListening();
        }
    }
}
