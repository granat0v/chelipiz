package zombie.client.ui.clickgui;

import zombie.client.module.ModuleManager;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Clean native ClickGui tab for {@link Ambience}: pure sky &amp; atmosphere layer customization
 * with zero presets, swatches, banners or filler imagery. Mirrors {@code HudPage} directly:
 * left rail of independent layer toggles with real {@link Widgets#drawSwitch}, right pane with
 * standard {@link SettingsCard} controls and per-layer reset.
 */
final class AmbiencePage extends Page {
    private static final float GAP = 5f;
    private static final float HEADER_H = 26f;
    private static final float LIST_W = 186f;
    private static final float ROW_H = 22f;

    private record LayerRow(String label, int icon, int layerId, String cardTitle) {
    }

    // Every row gets its own fitting icon — no repeats: sun=sky/time, star=stars, layers=fog banks,
    // diamond=snow crystal, sparkles=falling leaves/petals, heart=blood lilies, rain=rain+wind,
    // drop=puddles, bolt=lightning, globe=world particles, palette=grading, target=hit/step events.
    private static final LayerRow[] ROWS = {
            new LayerRow("Небо и время", Icons.SUN, Ambience.LAYER_SKY, "Небо, погода и время"),
            new LayerRow("Звёзды", Icons.STAR, Ambience.LAYER_STARS, "Звёзды и метеоры"),
            new LayerRow("Туман", Icons.LAYERS, Ambience.LAYER_FOG, "Объёмный туман"),
            new LayerRow("Снег и следы", Icons.DIAMOND, Ambience.LAYER_SNOW, "3D-снег и следы"),
            new LayerRow("Листва и сезоны", Icons.SPARKLES, Ambience.LAYER_LEAVES, "Листва и сезоны"),
            new LayerRow("Кровавые цветы", Icons.HEART, Ambience.LAYER_BLOOD, "Кровавые цветы (ликорис)"),
            new LayerRow("Дождь и ветер", Icons.RAIN, Ambience.LAYER_RAIN, "3D-дождь и ветер"),
            new LayerRow("Мокрый мир", Icons.DROP, Ambience.LAYER_WET, "Мокрый мир и лужи"),
            new LayerRow("Молнии", Icons.BOLT, Ambience.LAYER_LIGHTNING, "Молнии"),
            new LayerRow("Частицы мира", Icons.GLOBE, Ambience.LAYER_PARTICLES, "Частицы мира"),
            new LayerRow("Цветокор", Icons.PALETTE, Ambience.LAYER_GRADING, "Цветокор и лучи"),
            new LayerRow("События", Icons.TARGET, Ambience.LAYER_EVENTS, "Частицы событий")
    };

    private record HitRect(int index, float x, float y, float w, float h) {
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
    private final List<HitRect> navRects = new ArrayList<>();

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
        return Icons.SUN;
    }

    @Override
    String counter() {
        int active = 0;
        for (LayerRow r : ROWS) {
            if (amb.isLayerOn(r.layerId)) active++;
        }
        return amb.isEnabled() ? (active + "/" + ROWS.length) : "Выкл";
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

        renderHeader(c, x, y, w, mx, my, dt, live);
        float top = y + HEADER_H + GAP;
        boolean wide = w >= 470f;
        float lw = wide ? Math.min(LIST_W, w * 0.36f) : w;
        float lh = renderList(c, x, top, lw, mx, my, dt, live);
        float dx = wide ? x + lw + GAP : x;
        float dy = wide ? top : top + lh + GAP;
        float dw = wide ? w - lw - GAP : w;
        float dh = renderLayerDetail(c, dx, dy, dw, mx, my, dt, live);
        return HEADER_H + GAP + (wide ? Math.max(lh, dh) : lh + GAP + dh);
    }

    private void renderHeader(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        float on = Easing.inOutCubic(masterAnim.update(dt, amb.isEnabled() ? 1f : 0f));
        String heading = "Атмосфера";
        float cy = y + HEADER_H * 0.5f;
        c.text(Fonts.TEXT_BOLD, heading, x + 2f, cy, 12.5f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, on));
        if (!amb.isEnabled()) {
            float hw = Fonts.TEXT_BOLD.width(heading, 12.5f);
            c.text(Fonts.TEXT, "выкл", x + hw + 10f, cy, Widgets.SMALL, Theme.TEXT_FAINT);
        }

        masterX = x + w - Widgets.SWITCH_W - 2f;
        masterY = cy - Widgets.SWITCH_H * 0.5f;
        boolean mHot = live && Widgets.inside(mx, my, masterX - 4f, y, Widgets.SWITCH_W + 8f, HEADER_H);
        float mh = masterHover.update(dt, mHot ? 1f : 0f);
        Widgets.drawSwitch(c, masterX, masterY, on, mh);
    }

    private float renderList(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        listX = x;
        listW = w;
        float h = 6f + ROWS.length * ROW_H + 6f + 22f + 6f;
        c.rect(x, y, w, h, Theme.CARD_RADIUS, Theme.SURFACE);

        float targetY = y + 6f + activeRow * ROW_H;
        if (selectionY.get() < 0f) {
            selectionY.snap(targetY);
        }
        float sy = selectionY.update(dt, targetY);
        c.rect(x + 4f, sy, w - 8f, ROW_H, 6f, Colors.alpha(Theme.accent, 0.14f));
        c.rect(x + 4f, sy + 5f, 2.5f, ROW_H - 10f, 1.25f, Theme.accent);

        float ry = y + 6f;
        for (int i = 0; i < ROWS.length; i++) {
            LayerRow row = ROWS[i];
            boolean over = live && Widgets.inside(mx, my, x + 4f, ry, w - 8f, ROW_H);
            float hv = rowHover[i].update(dt, over ? 1f : 0f);
            float sel = rowSel[i].update(dt, i == activeRow ? 1f : 0f);
            if (hv > 0.01f && i != activeRow) {
                c.rect(x + 4f, ry, w - 8f, ROW_H, 7f, Colors.alpha(Theme.SURFACE_HOVER, hv));
            }
            float cy = ry + ROW_H * 0.5f;
            boolean enabled = amb.isLayerOn(row.layerId);
            float on = rowState[i].update(dt, enabled ? 1f : 0f);
            int iconColor = Colors.lerp(Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, on), Theme.accent, sel);
            c.icon(row.icon, x + 19f, cy, 10.5f, iconColor);
            c.text(i == activeRow ? Fonts.TEXT_BOLD : Fonts.TEXT, row.label, x + 33f, cy, Widgets.LABEL,
                    Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, Math.max(on, sel)));
            boolean swHot = live && Widgets.inside(mx, my, x + w - 14f - Widgets.SWITCH_W, ry, Widgets.SWITCH_W + 10f, ROW_H);
            Widgets.drawSwitch(c, x + w - 10f - Widgets.SWITCH_W, cy - Widgets.SWITCH_H * 0.5f, on, swHot ? 1f : 0f);
            navRects.add(new HitRect(i, x + 4f, ry, w - 8f, ROW_H));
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

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button == 0) {
            if (Widgets.inside(mx, my, masterX - 4f, masterY - 8f, Widgets.SWITCH_W + 8f, Widgets.SWITCH_H + 16f)) {
                amb.toggle();
                return true;
            }
            for (HitRect r : navRects) {
                if (r.hit(mx, my)) {
                    boolean onSwitch = mx >= listX + listW - 14f - Widgets.SWITCH_W;
                    if (onSwitch || r.index == activeRow) {
                        amb.toggleLayer(ROWS[r.index].layerId);
                    } else {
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
            if (resetLayerY >= 0f && Widgets.inside(mx, my, resetLayerX, resetLayerY, resetLayerW, resetLayerH)) {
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
        if (resetLayerY >= 0f && Widgets.inside(mx, my, resetLayerX, resetLayerY, resetLayerW, resetLayerH)) {
            return true;
        }
        for (HitRect r : navRects) {
            if (r.hit(mx, my)) return true;
        }
        return false;
    }

    @Override
    void hidden() {
        cards[activeRow].mouseReleased();
    }
}
