package zombie.client.ui.clickgui;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Theme;
import zombie.client.ui.Colors;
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
    private float animTime;
    private boolean wasLive;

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
        if (live) {
            if (!wasLive) {
                animTime = 0f;
            }
            animTime += dt;
            wasLive = true;
        } else {
            wasLive = false;
        }
        List<Module> modules = source.get();
        shown.clear();
        if (modules.isEmpty()) {
            c.textCentered(Fonts.SECONDARY, "Ничего не найдено", x + w * 0.5f, y + viewH * 0.4f, Widgets.LABEL, Theme.TEXT_FAINT);
            return 0f;
        }
        int columns = w >= 520f ? 3 : w >= 340f ? 2 : 1;
        float colW = (w - GAP * (columns - 1)) / columns;
        float[] heights = new float[columns];
        int[] rows = new int[columns];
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
                rows[col]++;
                continue;
            }
            float cardX = x + col * (colW + GAP);
            float cardY = y + heights[col];
            // crystal cascade: cards crystallize in column by column, tiny sparkles at the corners
            float delay = col * 0.09f + rows[col] * 0.07f;
            float p = live ? Easing.clamp01((animTime - delay) / 0.55f) : 1f;
            if (p < 1f) {
                float e = Easing.outCubic(p);
                float pop = Easing.outBack(p);
                float ccx = cardX + colW * 0.5f;
                float ccy = cardY + ch * 0.5f;
                c.pushAlpha(e);
                c.pushScale(ccx, ccy, 0.93f + 0.07f * pop);
                c.pushTranslate(0f, (1f - e) * 10f);
                card.render(c, cardX, cardY, colW, mx, my, dt);
                c.popTransform();
                c.popTransform();
                c.popAlpha();
                float spark = (float) Math.sin(p * Math.PI);
                if (spark > 0.02f) {
                    int scol = Colors.alpha(Theme.accent, 0.8f * spark);
                    float r = 2.5f + 2.5f * spark;
                    crystal(c, cardX + 4f, cardY + 4f, r, scol);
                    crystal(c, cardX + colW - 4f, cardY + 4f, r * 0.8f, scol);
                    crystal(c, cardX + 4f, cardY + ch - 4f, r * 0.8f, scol);
                    crystal(c, cardX + colW - 4f, cardY + ch - 4f, r, scol);
                }
            } else {
                card.render(c, cardX, cardY, colW, mx, my, dt);
            }
            heights[col] += ch + GAP;
            rows[col]++;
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

    private void crystal(Canvas c, float x, float y, float r, int argb) {
        // A tiny faceted diamond, not a generic sparkle/star: four edges and one inner facet.
        c.line(x, y - r, x + r * 0.72f, y, 1f, argb);
        c.line(x + r * 0.72f, y, x, y + r, 1f, argb);
        c.line(x, y + r, x - r * 0.72f, y, 1f, argb);
        c.line(x - r * 0.72f, y, x, y - r, 1f, argb);
        c.line(x, y - r * 0.72f, x, y + r * 0.72f, 0.8f, argb);
    }

    @Override
    void resetAnimation() {
        animTime = 0f;
        wasLive = false;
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
        for (ModuleCard card : cards.values()) {
            card.cancelListening();
        }
    }
}
