package zombie.client.ui.clickgui;

import zombie.client.module.ModuleManager;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Native ClickGui tab for {@link Ambience}, mirroring {@code HudPage} and {@code ThemesPage}:
 * clean top title row with master switch, left list of independent layer toggles (one real
 * {@link Widgets#drawSwitch} per layer), and a right pane with minimal palette preset swatches
 * plus standard {@link SettingsCard} controls and per-layer reset.
 */
final class AmbiencePage extends Page {
    private static final float GAP = 5f;
    private static final float HEADER_H = 26f;
    private static final float LIST_W = 186f;
    private static final float ROW_H = 22f;
    private static final float SWATCH_H = 18f;
    private static final float TILE_LABEL_H = 16f;
    private static final float TILE_H = SWATCH_H + TILE_LABEL_H;

    private record LayerRow(String label, int icon, int layerId, String cardTitle) {
    }

    private static final LayerRow[] ROWS = {
            new LayerRow("Общие", Icons.SETTINGS, Ambience.LAYER_PRESET, "Параметры пресета"),
            new LayerRow("Небо", Icons.MOON, Ambience.LAYER_SKY, "Небо"),
            new LayerRow("Звёзды", Icons.STAR, Ambience.LAYER_STARS, "Звёзды"),
            new LayerRow("Туман", Icons.LAYERS, Ambience.LAYER_FOG, "Туман"),
            new LayerRow("Снег", Icons.DROP, Ambience.LAYER_SNOW, "Снег и следы"),
            new LayerRow("Листва", Icons.SPARKLES, Ambience.LAYER_LEAVES, "Листва и сезоны"),
            new LayerRow("3D-дождь", Icons.RAIN, Ambience.LAYER_RAIN, "3D-дождь"),
            new LayerRow("Молнии", Icons.BOLT, Ambience.LAYER_LIGHTNING, "Молнии"),
            new LayerRow("Частицы", Icons.FIRE, Ambience.LAYER_PARTICLES, "Частицы мира"),
            new LayerRow("Цветокор", Icons.CONTRAST, Ambience.LAYER_GRADING, "Цветокор"),
            new LayerRow("События", Icons.EYE, Ambience.LAYER_EVENTS, "Частицы событий")
    };

    private record HitRect(String name, int index, float x, float y, float w, float h) {
        boolean hit(float mx, float my) {
            return mx >= x && mx <= x + w && my >= y && my <= y + h;
        }
    }

    private final Ambience amb;
    private final SettingsCard[] cards;
    private final Anim masterAnim;
    private final Anim masterHover = new Anim(0f, 16f);
    private final Anim resetAllHover = new Anim(0f, 16f);
    private final Anim resetLayerHover = new Anim(0f, 16f);
    private final Anim selectionY = new Anim(-1f, 16f);
    private final Anim[] rowHover = new Anim[ROWS.length];
    private final Anim[] rowState = new Anim[ROWS.length];
    private final Anim[] rowSel = new Anim[ROWS.length];
    private final Map<String, Anim> tileHover = new HashMap<>();
    private final Map<String, Anim> tileSelect = new HashMap<>();
    private final List<HitRect> navRects = new ArrayList<>();
    private final List<HitRect> tileRects = new ArrayList<>();

    private int activeRow;
    private boolean scrollReset;
    private float listX, listW;
    private float masterX, masterY;
    private float resetAllX, resetAllY, resetAllW, resetAllH;
    private float resetLayerX, resetLayerY, resetLayerW, resetLayerH;

    AmbiencePage() {
        this.amb = ModuleManager.get(Ambience.class);
        this.masterAnim = new Anim(amb.isEnabled() ? 1f : 0f, 14f);
        this.cards = new SettingsCard[ROWS.length];
        for (int i = 0; i < ROWS.length; i++) {
            cards[i] = new SettingsCard(ROWS[i].cardTitle, Arrays.asList(amb.layerSettings(ROWS[i].layerId)));
            rowHover[i] = new Anim(0f, 16f);
            rowState[i] = new Anim(amb.isLayerOn(ROWS[i].layerId) ? 1f : 0f, 14f);
            rowSel[i] = new Anim(i == 0 ? 1f : 0f, 14f);
        }
    }

    @Override
    String title() {
        return "Атмосфера";
    }

    @Override
    int icon() {
        return Icons.SPARKLES;
    }

    @Override
    String counter() {
        return amb.isEnabled() ? Ambience.presetDisplayName(amb.currentPreset()) : "Выкл";
    }

    @Override
    boolean takeScrollReset() {
        boolean r = scrollReset;
        scrollReset = false;
        return r;
    }

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        navRects.clear();
        tileRects.clear();

        renderHeader(c, x, y, w, mx, my, dt, live);
        float top = y + HEADER_H + GAP;
        boolean wide = w >= 470f;
        float lw = wide ? Math.min(LIST_W, w * 0.36f) : w;
        float lh = renderList(c, x, top, lw, mx, my, dt, live);
        float dx = wide ? x + lw + GAP : x;
        float dy = wide ? top : top + lh + GAP;
        float dw = wide ? w - lw - GAP : w;
        float dh = activeRow == 0
                ? renderPresetsAndScope(c, dx, dy, dw, mx, my, dt, live)
                : renderLayerDetail(c, dx, dy, dw, mx, my, dt, live);
        return HEADER_H + GAP + (wide ? Math.max(lh, dh) : lh + GAP + dh);
    }

    // ------------------------------------------------------------------ Top row (matches ThemesPage restraint)

    private void renderHeader(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        float on = Easing.inOutCubic(masterAnim.update(dt, amb.isEnabled() ? 1f : 0f));
        String heading = Ambience.presetDisplayName(amb.currentPreset());
        float cy = y + HEADER_H * 0.5f;
        c.text(Fonts.TEXT_BOLD, heading, x + 2f, cy, 12.5f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, on));
        if (!amb.isEnabled()) {
            float hw = Fonts.TEXT_BOLD.width(heading, 12.5f);
            c.text(Fonts.TEXT, "выкл", x + hw + 10f, cy, Widgets.SMALL, Theme.TEXT_FAINT);
        }

        // Master module switch aligned right (exact Widgets.drawSwitch from ModuleCard/HudPage)
        masterX = x + w - Widgets.SWITCH_W - 2f;
        masterY = cy - Widgets.SWITCH_H * 0.5f;
        boolean mHot = live && Widgets.inside(mx, my, masterX - 4f, y, Widgets.SWITCH_W + 8f, HEADER_H);
        float mh = masterHover.update(dt, mHot ? 1f : 0f);
        Widgets.drawSwitch(c, masterX, masterY, on, mh);
    }

    // ------------------------------------------------------------------ Left rail (mirrors HudPage)

    private float renderList(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        listX = x;
        listW = w;
        float h = 6f + ROWS.length * ROW_H + 4f + 6f + 22f + 6f;
        c.rect(x, y, w, h, Theme.CARD_RADIUS, Theme.SURFACE);

        float targetY = y + 6f + activeRow * ROW_H + (activeRow > 0 ? 4f : 0f);
        if (selectionY.get() < 0f) {
            selectionY.snap(targetY);
        }
        float sy = selectionY.update(dt, targetY);
        c.rect(x + 4f, sy, w - 8f, ROW_H, 6f, Colors.alpha(Theme.accent, 0.14f));
        c.rect(x + 4f, sy + 5f, 2.5f, ROW_H - 10f, 1.25f, Theme.accent);

        float ry = y + 6f;
        for (int i = 0; i < ROWS.length; i++) {
            LayerRow row = ROWS[i];
            if (i == 1) {
                c.rect(x + 12f, ry + 1.5f, w - 24f, 1f, 0f, Theme.HAIRLINE);
                ry += 4f;
            }
            boolean over = live && Widgets.inside(mx, my, x + 4f, ry, w - 8f, ROW_H);
            float hv = rowHover[i].update(dt, over ? 1f : 0f);
            float sel = rowSel[i].update(dt, i == activeRow ? 1f : 0f);
            if (hv > 0.01f && i != activeRow) {
                c.rect(x + 4f, ry, w - 8f, ROW_H, 7f, Colors.alpha(Theme.SURFACE_HOVER, hv));
            }
            float cy = ry + ROW_H * 0.5f;
            if (i == 0) {
                c.icon(row.icon, x + 19f, cy, 10.5f, Colors.lerp(Theme.TEXT_DIM, Theme.accent, sel));
                c.text(Fonts.TEXT_BOLD, row.label, x + 33f, cy, Widgets.LABEL, Theme.TEXT);
            } else {
                boolean enabled = amb.isLayerOn(row.layerId);
                float on = rowState[i].update(dt, enabled ? 1f : 0f);
                int iconColor = Colors.lerp(Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, on), Theme.accent, sel);
                c.icon(row.icon, x + 19f, cy, 10.5f, iconColor);
                c.text(Fonts.TEXT, row.label, x + 33f, cy, Widgets.LABEL,
                        Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, Math.max(on, sel)));
                boolean swHot = live && Widgets.inside(mx, my, x + w - 14f - Widgets.SWITCH_W, ry, Widgets.SWITCH_W + 10f, ROW_H);
                Widgets.drawSwitch(c, x + w - 10f - Widgets.SWITCH_W, cy - Widgets.SWITCH_H * 0.5f, on, swHot ? 1f : 0f);
            }
            navRects.add(new HitRect(row.label, i, x + 4f, ry, w - 8f, ROW_H));
            ry += ROW_H;
        }

        resetAllX = x + 6f;
        resetAllY = ry + 6f;
        resetAllW = w - 12f;
        resetAllH = 22f;
        float rh = resetAllHover.update(dt, live && Widgets.inside(mx, my, resetAllX, resetAllY, resetAllW, resetAllH) ? 1f : 0f);
        Widgets.button(c, "Сбросить всё", resetAllX, resetAllY, resetAllW, resetAllH, false, rh);
        return h;
    }

    // ------------------------------------------------------------------ Right pane: Presets (ThemesPage style)

    private float renderPresetsAndScope(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        int cols = w >= 300f ? 3 : 2;
        float tileW = (w - GAP * (cols - 1)) / cols;
        String current = amb.currentPreset();
        for (int i = 0; i < Ambience.PRESETS.length; i++) {
            String id = Ambience.PRESETS[i];
            int col = i % cols;
            int row = i / cols;
            float tx = x + col * (tileW + GAP);
            float ty = y + row * (TILE_H + GAP);
            boolean sel = current.equals(id);
            boolean hot = live && Widgets.inside(mx, my, tx, ty, tileW, TILE_H);
            float hv = tileHover.computeIfAbsent(id, k -> new Anim(0f, 16f)).update(dt, hot ? 1f : 0f);
            float sv = tileSelect.computeIfAbsent(id, k -> new Anim(sel ? 1f : 0f, 14f)).update(dt, sel ? 1f : 0f);

            int cardBg = Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, Math.max(hv * 0.7f, sv * 0.25f));
            c.rect(tx, ty, tileW, TILE_H, 8f, cardBg);

            // Minimal native palette swatch (NO clipart drawings or slogans)
            int[] sw = Ambience.presetSwatches(id);
            float pad = 3f;
            float swW = tileW - pad * 2f;
            Shape swShape = Shape.rect(tx + pad, ty + pad, swW, SWATCH_H - pad, 4f);
            c.gradientV(swShape, sw[0], sw[1]);
            c.rect(tx + pad + 7f, ty + SWATCH_H - 3.5f, Math.min(24f, swW * 0.30f), 1.8f, 0.9f, sw[2]);

            float labelY = ty + SWATCH_H + TILE_LABEL_H * 0.5f;
            c.text(sel ? Fonts.TEXT_BOLD : Fonts.TEXT, Ambience.presetDisplayName(id),
                    tx + 7f, labelY, 8f, sel ? Theme.TEXT : Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, 0.45f));

            if (sv > 0.01f) {
                c.stroke(Shape.rect(tx, ty, tileW, TILE_H, 8f), 1.25f, Colors.alpha(Theme.accent, 0.85f * sv));
                c.icon(Icons.CHECK, tx + tileW - 11f, labelY, 8.5f, Colors.alpha(Theme.accent, sv));
            } else if (hv > 0.01f) {
                c.stroke(Shape.rect(tx, ty, tileW, TILE_H, 8f), 1f, Colors.alpha(0xFFFFFFFF, 0.12f * hv));
            }

            tileRects.add(new HitRect(id, i, tx, ty, tileW, TILE_H));
        }

        int rows = (Ambience.PRESETS.length + cols - 1) / cols;
        float gridH = rows * TILE_H + (rows - 1) * GAP;

        SettingsCard scope = cards[0];
        float sh = scope.layout(w, dt);
        scope.render(c, x, y + gridH + GAP, w, mx, my, dt);
        resetLayerY = -1f;
        return gridH + GAP + sh;
    }

    // ------------------------------------------------------------------ Right pane: Layer SettingsCard

    private float renderLayerDetail(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        SettingsCard card = cards[activeRow];
        float h = card.layout(w, dt);
        card.render(c, x, y, w, mx, my, dt);

        String resetLabel = "Сбросить раздел";
        resetLayerX = x;
        resetLayerY = y + h + GAP;
        resetLayerW = Widgets.buttonWidth(resetLabel);
        resetLayerH = 26f;
        float rh = resetLayerHover.update(dt,
                live && Widgets.inside(mx, my, resetLayerX, resetLayerY, resetLayerW, resetLayerH) ? 1f : 0f);
        Widgets.button(c, resetLabel, resetLayerX, resetLayerY, resetLayerW, resetLayerH, false, rh);
        return h + GAP + resetLayerH;
    }

    // ------------------------------------------------------------------ Input

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button == 0) {
            if (Widgets.inside(mx, my, masterX - 4f, masterY - 8f, Widgets.SWITCH_W + 8f, Widgets.SWITCH_H + 16f)) {
                amb.toggle();
                return true;
            }
            for (HitRect r : navRects) {
                if (r.hit(mx, my)) {
                    boolean onSwitch = r.index > 0 && mx >= listX + listW - 14f - Widgets.SWITCH_W;
                    if (r.index > 0 && (onSwitch || r.index == activeRow)) {
                        amb.toggleLayer(ROWS[r.index].layerId);
                    } else if (activeRow != r.index) {
                        cards[activeRow].mouseReleased();
                        activeRow = r.index;
                        scrollReset = true;
                    }
                    return true;
                }
            }
            if (Widgets.inside(mx, my, resetAllX, resetAllY, resetAllW, resetAllH)) {
                amb.resetDefaults();
                return true;
            }
            if (activeRow == 0) {
                for (HitRect r : tileRects) {
                    if (r.hit(mx, my)) {
                        amb.selectPreset(r.name);
                        if (!amb.isEnabled()) {
                            amb.setEnabled(true);
                        }
                        return true;
                    }
                }
            } else if (resetLayerY >= 0f && Widgets.inside(mx, my, resetLayerX, resetLayerY, resetLayerW, resetLayerH)) {
                amb.resetLayer(ROWS[activeRow].layerId);
                return true;
            }
        }
        SettingsCard card = cards[activeRow];
        if (card.contains(mx, my)) {
            return card.mouseClicked(mx, my, button);
        }
        card.mouseClicked(-1.0e4f, -1.0e4f, button);
        return false;
    }

    @Override
    void mouseDragged(float mx, float my) {
        cards[activeRow].mouseDragged(mx, my);
    }

    @Override
    void mouseReleased() {
        cards[activeRow].mouseReleased();
    }

    @Override
    boolean keyPressed(int key, boolean ctrl) {
        return cards[activeRow].keyPressed(key);
    }

    @Override
    boolean capturesKeys() {
        return cards[activeRow].capturesKeys();
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        if (Widgets.inside(mx, my, masterX - 4f, masterY - 8f, Widgets.SWITCH_W + 8f, Widgets.SWITCH_H + 16f)) {
            return true;
        }
        if (Widgets.inside(mx, my, resetAllX, resetAllY, resetAllW, resetAllH)) {
            return true;
        }
        if (activeRow > 0 && resetLayerY >= 0f && Widgets.inside(mx, my, resetLayerX, resetLayerY, resetLayerW, resetLayerH)) {
            return true;
        }
        for (HitRect r : navRects) {
            if (r.hit(mx, my)) return true;
        }
        if (activeRow == 0) {
            for (HitRect r : tileRects) {
                if (r.hit(mx, my)) return true;
            }
        }
        return false;
    }

    @Override
    void hidden() {
        cards[activeRow].mouseReleased();
    }
}
