package zombie.client.ui.clickgui;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Module rows of one category, or the search results: a single numbered ledger list.
 * Rows rise a few pixels and fade in, staggered by index, once per visit.
 */
final class ModulesPage extends Page {
    private static final float ROW_GAP = 2f;
    private static final float NUM_W = 30f;

    private final String title;
    private final int icon;
    private final Supplier<List<Module>> source;
    private final Map<Module, ModuleCard> cards;
    private final List<ModuleCard> shown = new ArrayList<>();
    private float enterAge = 10f;
    private boolean entering;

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

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        List<Module> modules = source.get();
        shown.clear();
        if (live) {
            if (!entering) {
                entering = true;
                enterAge = 0f;
            }
            enterAge += dt;
        }
        if (modules.isEmpty()) {
            c.textCentered(Fonts.TEXT, "Ничего не найдено", x + w * 0.5f, y + viewH * 0.4f, Widgets.LABEL, Theme.TEXT_FAINT);
            return 0f;
        }
        float yOff = 0f;
        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            ModuleCard card = cards.computeIfAbsent(module, ModuleCard::new);
            float ch = card.layout(w - NUM_W, dt);
            if (card == ModuleCard.peeked) {
                // shown alone over the world right now: keep its place, the screen draws it
                yOff += ch + ROW_GAP;
                continue;
            }
            float dy = 0f;
            float alpha = 1f;
            if (live && entering && enterAge < 1.6f) {
                float local = Easing.clamp01((enterAge - i * 0.045f) / 0.38f);
                if (local < 1f) {
                    float e = Easing.outCubic(local);
                    alpha = e;
                    dy = (1f - e) * 8f;
                }
            }
            int numCol = module.isEnabled()
                    ? Colors.alpha(Theme.accent, 0.85f)
                    : Colors.alpha(Theme.TEXT_FAINT, 0.85f);
            String num = (i < 9 ? "0" : "") + (i + 1);
            if (alpha < 1f) {
                c.pushAlpha(alpha);
            }
            c.text(Fonts.TEXT_BOLD, num, x + 2f, y + yOff + dy + ModuleCard.HEADER * 0.5f, 8.5f, numCol);
            card.render(c, x + NUM_W, y + yOff + dy, w - NUM_W, mx, my - dy, dt);
            if (alpha < 1f) {
                c.popAlpha();
            }
            yOff += ch + ROW_GAP;
            if (live) {
                shown.add(card);
            }
        }
        return Math.max(0f, yOff - ROW_GAP);
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button >= 2) {
            for (ModuleCard card : shown) {
                if (card.capturesKeys()) {
                    return card.mouseClicked(mx, my, button);
                }
            }
        }
        boolean handled = false;
        for (ModuleCard card : shown) {
            if (!handled && card.contains(mx, my)) {
                handled = card.mouseClicked(mx, my, button);
            } else {
                card.cancelListening();
                if (!handled) {
                    card.mouseClicked(-1.0e4f, -1.0e4f, button);
                }
            }
        }
        return handled;
    }

    @Override
    void mouseDragged(float mx, float my) {
        for (ModuleCard card : shown) {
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
    boolean keyPressed(int key, boolean ctrl) {
        for (ModuleCard card : shown) {
            if (card.capturesKeys()) {
                card.keyPressed(key);
                return true;
            }
        }
        return false;
    }

    @Override
    boolean charTyped(String text) {
        for (ModuleCard card : shown) {
            if (card.capturesKeys()) {
                return card.charTyped(text);
            }
        }
        return false;
    }

    @Override
    boolean capturesKeys() {
        for (ModuleCard card : shown) {
            if (card.capturesKeys()) {
                return true;
            }
        }
        return false;
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        for (ModuleCard card : shown) {
            if (card.contains(mx, my)) {
                return true;
            }
        }
        return false;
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
