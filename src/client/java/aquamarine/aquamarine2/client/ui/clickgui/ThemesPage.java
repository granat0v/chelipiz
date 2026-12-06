package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.theme.Presets;
import aquamarine.aquamarine2.client.ui.theme.ThemeColor;
import aquamarine.aquamarine2.client.ui.theme.ThemeData;
import aquamarine.aquamarine2.client.ui.theme.ThemeManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Theme gallery: every theme as a small mockup of the interface, painted in its own colors. */
final class ThemesPage extends Page {
    private static final float MIN_TILE = 112f;
    private static final float GAP = 8f;
    private static final float PREVIEW_H = 70f;
    private static final float TILE_H = PREVIEW_H + 24f;

    private final Map<ThemeData, Anim> hover = new HashMap<>();
    private final Map<ThemeData, Anim> selected = new HashMap<>();
    private final List<Object[]> hits = new ArrayList<>();

    @Override
    String title() {
        return "Темы";
    }

    @Override
    int icon() {
        return Icons.PALETTE;
    }

    @Override
    String counter() {
        return String.valueOf(Presets.all().size() + ThemeManager.custom().size());
    }

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        hits.clear();
        int columns = Math.max(2, (int) ((w + GAP) / (MIN_TILE + GAP)));
        float tileW = (w - GAP * (columns - 1)) / columns;
        float cy = y;
        List<ThemeData> dark = new ArrayList<>();
        List<ThemeData> light = new ArrayList<>();
        for (ThemeData theme : Presets.all()) {
            (theme.dark ? dark : light).add(theme);
        }
        if (!ThemeManager.custom().isEmpty()) {
            cy = section(c, "Свои", ThemeManager.custom(), x, cy, tileW, columns, mx, my, dt);
        }
        cy = section(c, "Тёмные", dark, x, cy, tileW, columns, mx, my, dt);
        cy = section(c, "Светлые", light, x, cy, tileW, columns, mx, my, dt);
        return cy - y - 14f;
    }

    private float section(Canvas c, String label, List<ThemeData> themes, float x, float y, float tileW, int columns,
                          float mx, float my, float dt) {
        c.text(Fonts.TEXT_BOLD, label, x + 2f, y + 7f, Widgets.LABEL, Theme.TEXT_DIM);
        float top = y + 20f;
        for (int i = 0; i < themes.size(); i++) {
            ThemeData theme = themes.get(i);
            float tx = x + (i % columns) * (tileW + GAP);
            float ty = top + (i / columns) * (TILE_H + GAP);
            tile(c, theme, tx, ty, tileW, mx, my, dt);
        }
        int rows = (themes.size() + columns - 1) / columns;
        return top + rows * (TILE_H + GAP) + 14f;
    }

    private void tile(Canvas c, ThemeData theme, float x, float y, float w, float mx, float my, float dt) {
        boolean over = Widgets.inside(mx, my, x, y, w, TILE_H);
        float hv = hover.computeIfAbsent(theme, t -> new Anim(0f, 16f)).update(dt, over ? 1f : 0f);
        boolean current = ThemeManager.current() == theme;
        float sel = selected.computeIfAbsent(theme, t -> new Anim(current ? 1f : 0f, 12f)).update(dt, current ? 1f : 0f);
        hits.add(new Object[]{theme, x, y, w});

        c.rect(x, y, w, TILE_H, Theme.CARD_RADIUS, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, hv));
        float px = x + 5f;
        float py = y + 5f;
        float pw = w - 10f;
        mockup(c, theme, px, py, pw, PREVIEW_H - 5f);
        if (sel > 0.01f) {
            c.stroke(Shape.rect(x, y, w, TILE_H, Theme.CARD_RADIUS), 1.5f, Colors.alpha(Theme.accent, sel));
        }
        float ny = y + PREVIEW_H + 12f;
        String name = Fonts.TEXT.trim(theme.name, Widgets.LABEL, w - 30f);
        c.text(Fonts.TEXT, name, x + 9f, ny, Widgets.LABEL, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, Math.max(hv, sel)));
        if (sel > 0.01f) {
            c.icon(Icons.CHECK, x + w - 13f, ny, 10f, Colors.alpha(Theme.accent, sel));
        }
    }

    /** Miniature of the menu: panel, two cards with switches, a dock with the active page. */
    static void mockup(Canvas c, ThemeData t, float x, float y, float w, float h) {
        int bg = t.color(ThemeColor.BACKGROUND) | 0xFF000000;
        int text = t.color(ThemeColor.TEXT);
        int dim = t.color(ThemeColor.TEXT_DIM);
        int accent = t.color(ThemeColor.ACCENT);
        int surface = t.color(ThemeColor.SURFACE);
        int control = t.color(ThemeColor.CONTROL);
        int knob = t.color(ThemeColor.KNOB);
        float r = Math.max(3f, t.param(aquamarine.aquamarine2.client.ui.theme.ThemeParam.RADIUS) * 0.4f);
        c.rect(x, y, w, h, r, bg);
        c.stroke(Shape.rect(x, y, w, h, r), 1f, t.color(ThemeColor.HAIRLINE));

        float cardW = (w - 14f) * 0.5f;
        float cardH = h - 26f;
        for (int i = 0; i < 2; i++) {
            float cx = x + 5f + i * (cardW + 4f);
            float cy = y + 6f;
            c.rect(cx, cy, cardW, cardH, Math.max(2f, r * 0.6f), surface);
            c.rect(cx + 5f, cy + 6f, cardW * 0.46f, 3f, 1.5f, text);
            c.rect(cx + 5f, cy + 12f, cardW * 0.62f, 2f, 1f, dim);
            float sw = 11f;
            float sx = cx + cardW - sw - 4f;
            boolean on = i == 0;
            c.rect(sx, cy + 5f, sw, 6f, 3f, on ? accent : control);
            c.circle(on ? sx + sw - 3f : sx + 3f, cy + 8f, 2f, on ? knob : dim);
            c.rect(cx + 5f, cy + cardH - 7f, cardW * 0.35f, 2f, 1f, dim);
        }
        float dw = Math.min(w * 0.6f, 64f);
        float dx = x + (w - dw) * 0.5f;
        float dy = y + h - 14f;
        c.rect(dx, dy, dw, 9f, 4.5f, t.color(ThemeColor.SURFACE_ACTIVE));
        for (int i = 0; i < 5; i++) {
            float ix = dx + 8f + i * (dw - 16f) / 4f;
            if (i == 1) {
                c.circle(ix, dy + 4.5f, 3.5f, Colors.withAlpha(accent, 0x55));
                c.circle(ix, dy + 4.5f, 1.6f, accent);
            } else {
                c.circle(ix, dy + 4.5f, 1.4f, dim);
            }
        }
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button != 0) {
            return false;
        }
        for (Object[] hit : hits) {
            float x = (float) hit[1];
            float y = (float) hit[2];
            float w = (float) hit[3];
            if (Widgets.inside(mx, my, x, y, w, TILE_H)) {
                ThemeManager.select((ThemeData) hit[0]);
                return true;
            }
        }
        return false;
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        for (Object[] hit : hits) {
            if (Widgets.inside(mx, my, (float) hit[1], (float) hit[2], (float) hit[3], TILE_H)) {
                return true;
            }
        }
        return false;
    }
}
