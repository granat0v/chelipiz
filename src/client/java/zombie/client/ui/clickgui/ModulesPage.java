package zombie.client.ui.clickgui;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/** Module cards of one category, or the search results, in a three column masonry. */
final class ModulesPage extends Page {
    private static final float GAP = 8f;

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
        int columns = w >= 520f ? 3 : w >= 340f ? 2 : 1;
        float colW = (w - GAP * (columns - 1)) / columns;
        float[] heights = new float[columns];
        for (int i = 0; i < modules.size(); i++) {
            ModuleCard card = cards.computeIfAbsent(modules.get(i), ModuleCard::new);
            int col = 0;
            for (int k = 1; k < columns; k++) {
                if (heights[k] < heights[col]) {
                    col = k;
                }
            }
            float ch = card.layout(colW, dt);
            if (card == ModuleCard.peeked) {
                // shown alone over the world right now: keep its place, the screen draws it
                heights[col] += ch + GAP;
                continue;
            }
            float cardX = x + col * (colW + GAP);
            float cardY = y + heights[col];
            if (live && entering && enterAge < 2.5f) {
                // crystal entrance: each card assembles from a small shard, staggered by index
                float local = Easing.clamp01((enterAge - i * 0.05f) / 0.45f);
                if (local < 1f) {
                    float e = Easing.outCubic(local);
                    float pop = Easing.outBack(local);
                    c.pushAlpha(Easing.clamp01(local * 1.7f));
                    c.pushScale(cardX + colW * 0.5f, cardY, 0.78f + 0.22f * pop);
                    c.pushClip(cardX - 5f, cardY - 14f * (1f - e), colW + 10f, ch + 20f);
                    card.render(c, cardX, cardY + (1f - e) * 7f, colW, mx, my, dt);
                    c.popClip();
                    c.popTransform();
                    c.popAlpha();
                } else {
                    card.render(c, cardX, cardY, colW, mx, my, dt);
                }
            } else {
                card.render(c, cardX, cardY, colW, mx, my, dt);
            }
            heights[col] += ch + GAP;
            if (live) {
                shown.add(card);
            }
        }
        float content = 0f;
        for (float value : heights) {
            content = Math.max(content, value - GAP);
        }
        return content;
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
