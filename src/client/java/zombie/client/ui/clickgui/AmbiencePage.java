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
 * Dedicated dock tab for {@link Ambience}, designed to match {@code HudPage} and {@code ThemesPage}:
 * tinted live-status top bar with master switch and reset, sleek left rail with live subsystem dots,
 * and a full-height right pane featuring a 3x7 gallery of painted miniature sky previews plus clean
 * Russian settings cards with automatic scroll reset.
 */
final class AmbiencePage extends Page {
    private static final float GAP = 8f;
    private static final float HEADER_H = 40f;
    private static final float LIST_W = 166f;
    private static final float ROW_H = 28f;
    private static final float PREVIEW_H = 54f;
    private static final float TILE_LABEL_H = 29f;
    private static final float TILE_H = PREVIEW_H + TILE_LABEL_H;

    private record NavItem(String label, int icon, int cardIndex) {
    }

    private static final NavItem[] NAV = {
            new NavItem("Пресеты", Icons.GRID, -1),
            new NavItem("Небо", Icons.MOON, 0),
            new NavItem("Туман", Icons.LAYERS, 1),
            new NavItem("Сезоны", Icons.SPARKLES, 2),
            new NavItem("Погода", Icons.RAIN, 3),
            new NavItem("Кино", Icons.CONTRAST, 4),
            new NavItem("События", Icons.BOLT, 5)
    };

    private record HitRect(String name, int index, float x, float y, float w, float h) {
        boolean hit(float mx, float my) {
            return mx >= x && mx <= x + w && my >= y && my <= y + h;
        }
    }

    private final Ambience amb;
    private final SettingsCard[] cards;
    private final Anim toggleAnim;
    private final Anim toggleHover = new Anim(0f, 16f);
    private final Anim resetHover = new Anim(0f, 16f);
    private final Anim selectionY = new Anim(-1f, 16f);
    private final Anim[] rowHover = new Anim[NAV.length];
    private final Map<String, Anim> tileHover = new HashMap<>();
    private final Map<String, Anim> tileSelect = new HashMap<>();
    private final List<HitRect> navRects = new ArrayList<>();
    private final List<HitRect> tileRects = new ArrayList<>();

    private int activeNav;
    private boolean scrollReset;
    private float toggleX, toggleY, toggleW, toggleH;
    private float resetX, resetY, resetW, resetH;

    AmbiencePage() {
        this.amb = ModuleManager.get(Ambience.class);
        this.toggleAnim = new Anim(amb.isEnabled() ? 1f : 0f, 14f);
        this.cards = new SettingsCard[]{
                new SettingsCard("Небо и звёзды", Arrays.asList(amb.skySettings())),
                new SettingsCard("Объёмный туман", Arrays.asList(amb.fogSettings())),
                new SettingsCard("Сезоны, снег и 3D-следы", Arrays.asList(amb.seasonSettings())),
                new SettingsCard("Погода, ветер, дождь и молнии", Arrays.asList(amb.weatherSettings())),
                new SettingsCard("Цветокоррекция и кино", Arrays.asList(amb.cinemaSettings())),
                new SettingsCard("Частицы событий", Arrays.asList(amb.eventSettings()))
        };
        for (int i = 0; i < NAV.length; i++) {
            rowHover[i] = new Anim(0f, 16f);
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
        float lw = wide ? Math.min(LIST_W, w * 0.34f) : w;
        float lh = renderNav(c, x, top, lw, mx, my, dt, live);
        float dx = wide ? x + lw + GAP : x;
        float dy = wide ? top : top + lh + GAP;
        float dw = wide ? w - lw - GAP : w;
        float dh = activeNav == 0
                ? renderGallery(c, dx, dy, dw, mx, my, dt, live)
                : renderCard(c, dx, dy, dw, mx, my, dt);
        return HEADER_H + GAP + (wide ? Math.max(lh, dh) : lh + GAP + dh);
    }

    // ------------------------------------------------------------------ Top live-status header

    private void renderHeader(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        float on = Easing.inOutCubic(toggleAnim.update(dt, amb.isEnabled() ? 1f : 0f));
        c.rect(x, y, w, HEADER_H, Theme.CARD_RADIUS, Colors.alpha(Theme.accent, 0.08f + 0.04f * on));

        // Subtle status dot
        int dotCol = Colors.lerp(Theme.TEXT_DIM, Theme.accent, on);
        c.circle(x + 15f, y + HEADER_H * 0.5f, 3.6f, dotCol);
        if (on > 0.2f) {
            c.circle(x + 15f, y + HEADER_H * 0.5f, 7f, Colors.alpha(Theme.accent, 0.18f * on));
        }
        c.text(Fonts.TEXT_BOLD, "Атмосфера мира", x + 28f, y + 14.5f, Widgets.NAME, Theme.TEXT);
        c.text(Fonts.TEXT, amb.statusSummary(), x + 28f, y + 28.5f, 8.2f, Theme.TEXT_DIM);

        // Master switch on right
        toggleW = 36f;
        toggleH = 19f;
        toggleX = x + w - toggleW - 12f;
        toggleY = y + (HEADER_H - toggleH) * 0.5f;
        boolean tHot = live && mx >= toggleX && mx <= toggleX + toggleW && my >= toggleY && my <= toggleY + toggleH;
        float th = toggleHover.update(dt, tHot ? 1f : 0f);
        c.rect(toggleX, toggleY, toggleW, toggleH, toggleH * 0.5f, Colors.lerp(Theme.CONTROL, Theme.accent, on));
        if (th > 0.01f) {
            c.rect(toggleX, toggleY, toggleW, toggleH, toggleH * 0.5f, Colors.alpha(0xFFFFFFFF, 0.10f * th));
        }
        float knob = toggleH - 5f;
        float kx = toggleX + 2.5f + (toggleW - knob - 5f) * on;
        c.rect(kx, toggleY + 2.5f, knob, knob, knob * 0.5f, Colors.lerp(Theme.KNOB_OFF, Theme.KNOB, on));

        // Reset pill button left of switch
        resetW = 54f;
        resetH = 22f;
        resetX = toggleX - resetW - 8f;
        resetY = y + (HEADER_H - resetH) * 0.5f;
        boolean rHot = live && mx >= resetX && mx <= resetX + resetW && my >= resetY && my <= resetY + resetH;
        float rh = resetHover.update(dt, rHot ? 1f : 0f);
        c.rect(resetX, resetY, resetW, resetH, 6f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, rh));
        c.textCentered(Fonts.TEXT_BOLD, "Сброс", resetX + resetW * 0.5f, resetY + 14f, 8.2f,
                Colors.lerp(Colors.alpha(Theme.TEXT, 0.78f), Theme.TEXT, rh));
    }

    // ------------------------------------------------------------------ Left rail (matches HudPage)

    private float renderNav(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        float h = NAV.length * ROW_H + 12f;
        c.rect(x, y, w, h, Theme.CARD_RADIUS, Theme.SURFACE);

        float targetBarY = y + 6f + activeNav * ROW_H + 5f;
        if (selectionY.get() < 0f) {
            selectionY.snap(targetBarY);
        }
        float barY = selectionY.update(dt, targetBarY);

        for (int i = 0; i < NAV.length; i++) {
            NavItem item = NAV[i];
            float ry = y + 6f + i * ROW_H;
            boolean sel = i == activeNav;
            boolean hot = live && mx >= x + 6f && mx <= x + w - 6f && my >= ry && my <= ry + ROW_H;
            float hv = rowHover[i].update(dt, hot ? 1f : 0f);

            if (sel) {
                c.rect(x + 6f, ry + 1f, w - 12f, ROW_H - 2f, 7f, Colors.alpha(Theme.accent, 0.14f));
            } else if (hv > 0.01f) {
                c.rect(x + 6f, ry + 1f, w - 12f, ROW_H - 2f, 7f, Colors.alpha(0xFFFFFFFF, 0.045f * hv));
            }

            int ic = sel ? Theme.accent : Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv * 0.7f);
            c.icon(item.icon, x + 19f, ry + ROW_H * 0.5f, 11.5f, ic);
            c.text(sel ? Fonts.TEXT_BOLD : Fonts.TEXT, item.label, x + 32f, ry + 17.5f, 9.0f,
                    sel ? Theme.TEXT : Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv * 0.8f));

            if (i == 0) {
                c.textRight(Fonts.TEXT_BOLD, String.valueOf(Ambience.PRESETS.length),
                        x + w - 14f, ry + 17.5f, 7.6f, sel ? Theme.accent : Theme.TEXT_DIM);
            } else {
                boolean subOn = isSectionOn(i) && amb.isEnabled();
                int dCol = subOn ? Theme.accent : Colors.alpha(Theme.TEXT_DIM, 0.35f);
                c.circle(x + w - 16f, ry + ROW_H * 0.5f, 2.7f, dCol);
            }
            navRects.add(new HitRect(item.label, i, x + 6f, ry, w - 12f, ROW_H));
        }

        // Animated left accent indicator pill (exact HudPage signature)
        c.rect(x + 2.5f, barY, 2.6f, ROW_H - 10f, 1.3f, Theme.accent);
        return h;
    }

    private boolean isSectionOn(int navIdx) {
        return switch (navIdx) {
            case 1 -> amb.isSkyOn();
            case 2 -> amb.isFogOn();
            case 3 -> amb.isSeasonOn();
            case 4 -> amb.isWeatherOn();
            case 5 -> amb.isCinemaOn();
            case 6 -> amb.isEventsOn();
            default -> true;
        };
    }

    // ------------------------------------------------------------------ Right pane: 3x7 Sky Preset Gallery

    private float renderGallery(Canvas c, float x, float y, float w, float mx, float my, float dt, boolean live) {
        int cols = w >= 320f ? 3 : 2;
        float tileW = (w - GAP * (cols - 1)) / cols;
        String current = amb.currentPreset();
        for (int i = 0; i < Ambience.PRESETS.length; i++) {
            String id = Ambience.PRESETS[i];
            int col = i % cols;
            int row = i / cols;
            float tx = x + col * (tileW + GAP);
            float ty = y + row * (TILE_H + GAP);
            boolean sel = current.equals(id);
            boolean hot = live && mx >= tx && mx <= tx + tileW && my >= ty && my <= ty + TILE_H;
            float hv = tileHover.computeIfAbsent(id, k -> new Anim(0f, 16f)).update(dt, hot ? 1f : 0f);
            float sv = tileSelect.computeIfAbsent(id, k -> new Anim(sel ? 1f : 0f, 14f)).update(dt, sel ? 1f : 0f);

            int cardBg = Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, Math.max(hv * 0.7f, sv * 0.3f));
            c.rect(tx, ty, tileW, TILE_H, 9f, cardBg);

            // Miniature painted sky window (exact ThemesPage craft DNA)
            float pad = 4f;
            float pw = tileW - pad * 2f;
            float px = tx + pad;
            float py = ty + pad;
            paintSkyPreview(c, id, px, py, pw, PREVIEW_H - pad);

            // Subtle glass rim around preview + active teal outline
            if (sv > 0.01f) {
                c.stroke(Shape.rect(tx, ty, tileW, TILE_H, 9f), 1.35f, Colors.alpha(Theme.accent, 0.85f * sv));
                float bx = px + pw - 11f;
                float by = py + 11f;
                c.circle(bx, by, 7f, Colors.alpha(Theme.accent, sv));
                c.icon(Icons.CHECK, bx, by, 8.5f, Colors.alpha(Theme.ON_ACCENT, sv));
            } else if (hv > 0.01f) {
                c.stroke(Shape.rect(tx, ty, tileW, TILE_H, 9f), 1f, Colors.alpha(0xFFFFFFFF, 0.14f * hv));
            }

            // Clean Russian label + 1-line subtitle
            c.text(sel ? Fonts.TEXT_BOLD : Fonts.TEXT, Ambience.presetDisplayName(id),
                    tx + 7f, ty + PREVIEW_H + 10.5f, 8.5f, sel ? Theme.TEXT : Colors.lerp(Theme.TEXT, Theme.TEXT_DIM, 0.18f));
            c.text(Fonts.TEXT, Ambience.presetSubtitle(id),
                    tx + 7f, ty + PREVIEW_H + 21.5f, 7.1f, Theme.TEXT_DIM);

            tileRects.add(new HitRect(id, i, tx, ty, tileW, TILE_H));
        }
        int rows = (Ambience.PRESETS.length + cols - 1) / cols;
        return rows * TILE_H + (rows - 1) * GAP;
    }

    /** Paints a crisp miniature sky composition matching the real shader for each preset. */
    private void paintSkyPreview(Canvas c, String id, float x, float y, float w, float h) {
        Shape clip = Shape.rect(x, y, w, h, 6f);
        c.pushClip(x, y, w, h);
        float cx = x + w * 0.5f;
        float cy = y + h * 0.46f;

        switch (id) {
            case "Auto" -> {
                c.gradientV(clip, 0xFF1E3A5F, 0xFFD97757);
                c.circle(x + w * 0.28f, y + h * 0.48f, 6.2f, 0x55FDE68A);
                c.circle(x + w * 0.28f, y + h * 0.48f, 3.6f, 0xFFFEF3C7);
                c.circle(x + w * 0.72f, y + h * 0.30f, 3.8f, 0xFFE2E8F0);
                drawStars(c, x + w * 0.48f, y, w * 0.5f, h * 0.58f, 6);
                drawSilhouette(c, x, y, w, h, 0xFF1B3A2D);
            }
            case "Black Hole" -> {
                c.gradientV(clip, 0xFF02030A, 0xFF09070F);
                drawStars(c, x, y, w, h * 0.8f, 9);
                c.circle(cx, cy, 13f, 0x33F97316);
                c.ring(cx, cy, 9.5f, 2.2f, 0xFFFB923C);
                c.line(cx - 24f, cy + 2f, cx + 24f, cy - 2f, 3.0f, 0xCCEA580C);
                c.line(cx - 19f, cy + 1.5f, cx + 19f, cy - 1.5f, 1.3f, 0xFFFFEDD5);
                c.circle(cx, cy, 6.2f, 0xFF000000);
                c.ring(cx, cy, 6.4f, 0.9f, 0xFFFDE68A);
                drawSilhouette(c, x, y, w, h, 0xFF07090F);
            }
            case "Thunderstorm" -> {
                c.gradientV(clip, 0xFF080D1B, 0xFF28354C);
                c.circle(x + w * 0.30f, y + h * 0.26f, 16f, 0x990D1526);
                c.circle(x + w * 0.65f, y + h * 0.22f, 18f, 0xAA0B1120);
                // Crisp zigzag lightning bolt
                c.line(cx + 3f, y + 7f, cx - 3f, y + 18f, 1.6f, 0xFF93C5FD);
                c.line(cx - 3f, y + 18f, cx + 2f, y + 20f, 1.6f, 0xFFF8FAFC);
                c.line(cx + 2f, y + 20f, cx - 4f, y + 36f, 1.3f, 0xFFFFFFFF);
                c.line(cx + 1f, y + 23f, cx + 9f, y + 31f, 0.8f, 0xFFBFDBFE);
                for (int i = 0; i < 6; i++) {
                    float rx = x + 12f + i * (w - 20f) / 6f;
                    c.line(rx, y + 14f + (i % 2) * 9f, rx - 3f, y + 29f + (i % 2) * 9f, 0.7f, 0x66CBD5E1);
                }
                drawSilhouette(c, x, y, w, h, 0xFF0A0F1A);
            }
            case "Deep Space" -> {
                c.gradientV(clip, 0xFF030510, 0xFF0B112B);
                c.line(x - 6f, y + h * 0.76f, x + w + 6f, y + h * 0.08f, 17f, 0x383B82F6);
                c.line(x - 6f, y + h * 0.76f, x + w + 6f, y + h * 0.08f, 9f, 0x44A855F7);
                c.circle(cx - 6f, cy + 4f, 8f, 0x55FDBA74);
                drawStars(c, x, y, w, h * 0.85f, 13);
                drawSilhouette(c, x, y, w, h, 0xFF060913);
            }
            case "Morning Dawn" -> {
                c.gradientV(clip, 0xFF1D4ED8, 0xFFFB923C);
                c.circle(cx, y + h * 0.64f, 13f, 0x44FDE047);
                c.circle(cx, y + h * 0.64f, 5.5f, 0xFFFEF9C3);
                c.circle(x + w * 0.25f, y + h * 0.38f, 8f, 0x55FDBA74);
                c.circle(x + w * 0.74f, y + h * 0.42f, 9f, 0x44FED7AA);
                drawSilhouette(c, x, y, w, h, 0xFF281E2E);
            }
            case "Aurora Borealis" -> {
                c.gradientV(clip, 0xFF040919, 0xFF0B3540);
                drawStars(c, x, y, w, h * 0.55f, 9);
                c.arc(x + w * 0.36f, y + h * 0.92f, 34f, 3.35f, 5.5f, 5.5f, 0x6610B981);
                c.arc(x + w * 0.66f, y + h * 0.98f, 36f, 3.55f, 5.6f, 4.5f, 0x5534D399);
                c.arc(x + w * 0.52f, y + h * 0.88f, 32f, 3.85f, 5.3f, 3.0f, 0x44A78BFA);
                drawSilhouette(c, x, y, w, h, 0xFF06111B);
            }
            case "Blood Eclipse" -> {
                c.gradientV(clip, 0xFF120307, 0xFF6B0E11);
                c.circle(cx, cy, 13f, 0x55EF4444);
                c.ring(cx, cy, 8.2f, 2.0f, 0xFFF97316);
                c.circle(cx, cy, 7.2f, 0xFF050204);
                c.circle(cx - 5.2f, cy - 5.2f, 2.0f, 0xFFFEF08A);
                drawSilhouette(c, x, y, w, h, 0xFF130406);
            }
            case "Sakura Dawn" -> {
                c.gradientV(clip, 0xFF5B63A6, 0xFFF9A8D4);
                c.circle(cx - 4f, y + h * 0.58f, 10f, 0x55FDE68A);
                c.circle(cx - 4f, y + h * 0.58f, 4.8f, 0xFFFFFBEB);
                c.circle(x + 18f, y + 16f, 1.5f, 0xFFFCE7F3);
                c.circle(x + w - 22f, y + 20f, 1.4f, 0xFFFBCFE8);
                c.circle(cx + 18f, y + 30f, 1.3f, 0xFFFCE7F3);
                drawSilhouette(c, x, y, w, h, 0xFF3E2942);
            }
            case "Tokyo Rain" -> {
                c.gradientV(clip, 0xFF07091F, 0xFF28124B);
                c.gradientH(Shape.rect(x, y + h * 0.45f, w, h * 0.35f, 0f), 0x4406B6D4, 0x44EC4899);
                c.line(x, y + h * 0.76f, x + w * 0.55f, y + h * 0.76f, 2.0f, 0xAA22D3EE);
                c.line(x + w * 0.45f, y + h * 0.76f, x + w, y + h * 0.76f, 2.0f, 0xAAEC4899);
                for (int i = 0; i < 8; i++) {
                    float rx = x + 7f + i * (w - 12f) / 8f;
                    c.line(rx, y + 7f + (i % 3) * 6f, rx - 2.5f, y + 21f + (i % 3) * 6f, 0.7f, 0x777DD3FC);
                }
                drawSilhouette(c, x, y, w, h, 0xFF090B1C);
            }
            case "Amber Sunset" -> {
                c.gradientV(clip, 0xFF1F163E, 0xFFEA580C);
                c.circle(cx, y + h * 0.66f, 14f, 0x66FBBF24);
                c.circle(cx, y + h * 0.66f, 5.5f, 0xFFFEF3C7);
                c.rect(x + 8f, y + h * 0.34f, w * 0.42f, 6f, 3f, 0xAA3B1522);
                c.rect(x + w * 0.56f, y + h * 0.40f, w * 0.34f, 5f, 2.5f, 0x993B1522);
                drawSilhouette(c, x, y, w, h, 0xFF1D0B0E);
            }
            case "Supernova" -> {
                c.gradientV(clip, 0xFF040511, 0xFF0E0922);
                drawStars(c, x, y, w, h * 0.85f, 9);
                c.ring(cx, cy, 11f, 3.0f, 0x9906B6D4);
                c.ring(cx, cy, 7.8f, 2.0f, 0x99EC4899);
                c.line(cx - 18f, cy, cx + 18f, cy, 0.8f, 0x88BAE6FD);
                c.line(cx, cy - 15f, cx, cy + 15f, 0.8f, 0x88BAE6FD);
                c.circle(cx, cy, 3.0f, 0xFFFFFFFF);
                drawSilhouette(c, x, y, w, h, 0xFF080714);
            }
            case "Golden Autumn" -> {
                c.gradientV(clip, 0xFF1E3A8A, 0xFFF59E0B);
                c.circle(cx + 8f, y + h * 0.58f, 11f, 0x55FDE68A);
                c.circle(cx + 8f, y + h * 0.58f, 4.8f, 0xFFFFFBEB);
                c.circle(x + 18f, y + 22f, 1.8f, 0xFFEA580C);
                c.circle(x + w - 20f, y + 18f, 1.6f, 0xFFFACC15);
                c.circle(cx - 12f, y + 32f, 1.6f, 0xFFDC2626);
                drawSilhouette(c, x, y, w, h, 0xFF3F1D0B);
            }
            case "Winter Frost" -> {
                c.gradientV(clip, 0xFF1D4ED8, 0xFFDBEAFE);
                c.line(cx, y + 6f, cx, y + h * 0.72f, 1.6f, 0x55FEF3C7);
                c.ring(cx, cy + 2f, 12.5f, 1.1f, 0x88BAE6FD);
                c.circle(cx - 12.5f, cy + 2f, 2.0f, 0xDDFDE68A);
                c.circle(cx + 12.5f, cy + 2f, 2.0f, 0xDDFDE68A);
                c.circle(cx, cy + 2f, 3.5f, 0xFFFFFFFF);
                drawSilhouette(c, x, y, w, h, 0xFFE2EEFA);
            }
            case "Blizzard" -> {
                c.gradientV(clip, 0xFF28374E, 0xFFDCE6F2);
                for (int i = 0; i < 12; i++) {
                    float sx = x + ((i * 19f + 7f) % w);
                    float sy = y + ((i * 13f + 5f) % (h * 0.85f));
                    c.circle(sx, sy, (i % 3 == 0) ? 1.5f : 1.0f, 0xCCFFFFFF);
                }
                drawSilhouette(c, x, y, w, h, 0xFFE2E8F0);
            }
            case "Sandstorm" -> {
                c.gradientV(clip, 0xFF5C2D12, 0xFFD97706);
                c.circle(cx + 14f, y + h * 0.48f, 9f, 0x55FDE68A);
                c.circle(cx + 14f, y + h * 0.48f, 4.2f, 0xFFFFEDD5);
                c.line(x, y + h * 0.65f, x + w, y + h * 0.44f, 5f, 0x44B45309);
                c.line(x, y + h * 0.80f, x + w, y + h * 0.62f, 6f, 0x5592400E);
                drawSilhouette(c, x, y, w, h, 0xFF451A03);
            }
            case "Synthwave Sunset" -> {
                c.gradientV(clip, 0xFF140736, 0xFFEC4899);
                drawStars(c, x, y, w, h * 0.36f, 6);
                c.circle(cx, y + h * 0.56f, 12f, 0x55EC4899);
                c.circle(cx, y + h * 0.56f, 9.2f, 0xFFFACC15);
                c.rect(cx - 10f, y + h * 0.57f, 20f, 1.4f, 0f, 0xFFDB2777);
                c.rect(cx - 10f, y + h * 0.62f, 20f, 1.8f, 0f, 0xFFBE185D);
                c.line(x, y + h * 0.78f, x + w, y + h * 0.78f, 1.2f, 0xAA22D3EE);
                drawSilhouette(c, x, y, w, h, 0xFF110529);
            }
            case "Toxic Haze" -> {
                c.gradientV(clip, 0xFF0A1D0E, 0xFF3F6212);
                c.circle(cx, cy + 4f, 12f, 0x44A3E635);
                c.circle(cx, cy + 4f, 4.5f, 0xFFD9F99D);
                c.circle(x + w * 0.28f, y + h * 0.62f, 11f, 0x554D7C0F);
                c.circle(x + w * 0.72f, y + h * 0.56f, 12f, 0x551A2E05);
                drawSilhouette(c, x, y, w, h, 0xFF0E1D0A);
            }
            case "Emerald Mist" -> {
                c.gradientV(clip, 0xFF0A2A35, 0xFF5EEAD4);
                c.circle(cx - 6f, cy + 2f, 10f, 0x44CCFBF1);
                c.circle(cx - 6f, cy + 2f, 4.2f, 0xFFECFEFF);
                c.rect(x + 4f, y + h * 0.58f, w * 0.60f, 7f, 3.5f, 0x44A7F3D0);
                drawSilhouette(c, x, y, w, h, 0xFF0D2E28);
            }
            case "Clear Night" -> {
                c.gradientV(clip, 0xFF050B1C, 0xFF172554);
                drawStars(c, x, y, w, h * 0.78f, 11);
                c.circle(cx + 12f, y + 17f, 5.2f, 0xFFE0F2FE);
                c.circle(cx + 14.5f, y + 15.5f, 4.6f, 0xFF081229);
                drawSilhouette(c, x, y, w, h, 0xFF091124);
            }
            case "VHS 2004" -> {
                c.gradientV(clip, 0xFF44403C, 0xFFA8A29E);
                c.rect(x, y + 11f, w, 1f, 0f, 0x22FFFFFF);
                c.rect(x, y + 23f, w, 1f, 0f, 0x22FFFFFF);
                c.rect(x, y + 35f, w, 1f, 0f, 0x22FFFFFF);
                c.circle(x + 11f, y + 10f, 2.2f, 0xFFEF4444);
                c.text(Fonts.TEXT_BOLD, "PLAY", x + 16f, y + 13f, 6.2f, 0xCCFDE68A);
                drawSilhouette(c, x, y, w, h, 0xFF292524);
            }
            case "B&W Cinema" -> {
                c.gradientV(clip, 0xFF111113, 0xFFB8B8BE);
                c.circle(cx, y + h * 0.50f, 10f, 0x44FFFFFF);
                c.circle(cx, y + h * 0.50f, 4.5f, 0xFFF4F4F5);
                drawSilhouette(c, x, y, w, h, 0xFF18181B);
            }
            default -> c.gradientV(clip, 0xFF1E293B, 0xFF334155);
        }
        c.popClip();
        c.stroke(clip, 0.7f, Colors.alpha(0xFFFFFFFF, 0.10f));
    }

    private void drawStars(Canvas c, float x, float y, float w, float h, int count) {
        for (int i = 0; i < count; i++) {
            float sx = x + ((i * 37f + 11f) % Math.max(8f, w - 6f)) + 3f;
            float sy = y + ((i * 23f + 7f) % Math.max(8f, h - 6f)) + 3f;
            float r = (i % 4 == 0) ? 1.15f : 0.7f;
            c.circle(sx, sy, r, (i % 3 == 0) ? 0xE6BAE6FD : 0xCCFFFFFF);
        }
    }

    private void drawSilhouette(Canvas c, float x, float y, float w, float h, int col) {
        float base = y + h * 0.78f;
        c.rect(x, base, w, h - (base - y), 0f, col);
        c.rect(x + w * 0.08f, base - 4f, w * 0.18f, 6f, 2f, col);
        c.rect(x + w * 0.62f, base - 5f, w * 0.24f, 7f, 2f, col);
    }

    // ------------------------------------------------------------------ Right pane: Settings card

    private float renderCard(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        SettingsCard card = cards[NAV[activeNav].cardIndex];
        float ch = card.layout(w, dt);
        card.render(c, x, y, w, mx, my, dt);
        return ch;
    }

    // ------------------------------------------------------------------ Input

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button == 0) {
            if (mx >= toggleX && mx <= toggleX + toggleW && my >= toggleY && my <= toggleY + toggleH) {
                amb.toggle();
                return true;
            }
            if (mx >= resetX && mx <= resetX + resetW && my >= resetY && my <= resetY + resetH) {
                amb.resetDefaults();
                return true;
            }
            for (HitRect r : navRects) {
                if (r.hit(mx, my)) {
                    if (activeNav != r.index) {
                        if (activeNav > 0) {
                            cards[NAV[activeNav].cardIndex].mouseReleased();
                        }
                        activeNav = r.index;
                        scrollReset = true;
                    }
                    return true;
                }
            }
            if (activeNav == 0) {
                for (HitRect r : tileRects) {
                    if (r.hit(mx, my)) {
                        amb.selectPreset(r.name);
                        if (!amb.isEnabled()) {
                            amb.setEnabled(true);
                        }
                        return true;
                    }
                }
                return false;
            }
        }
        if (activeNav > 0) {
            SettingsCard card = cards[NAV[activeNav].cardIndex];
            if (card.contains(mx, my)) {
                return card.mouseClicked(mx, my, button);
            }
            card.mouseClicked(-1.0e4f, -1.0e4f, button);
        }
        return false;
    }

    @Override
    void mouseDragged(float mx, float my) {
        if (activeNav > 0) {
            cards[NAV[activeNav].cardIndex].mouseDragged(mx, my);
        }
    }

    @Override
    void mouseReleased() {
        if (activeNav > 0) {
            cards[NAV[activeNav].cardIndex].mouseReleased();
        }
    }

    @Override
    boolean keyPressed(int key, boolean ctrl) {
        if (activeNav > 0) {
            return cards[NAV[activeNav].cardIndex].keyPressed(key);
        }
        return false;
    }

    @Override
    boolean capturesKeys() {
        return activeNav > 0 && cards[NAV[activeNav].cardIndex].capturesKeys();
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        if (mx >= toggleX && mx <= toggleX + toggleW && my >= toggleY && my <= toggleY + toggleH) {
            return true;
        }
        if (mx >= resetX && mx <= resetX + resetW && my >= resetY && my <= resetY + resetH) {
            return true;
        }
        for (HitRect r : navRects) {
            if (r.hit(mx, my)) return true;
        }
        if (activeNav == 0) {
            for (HitRect r : tileRects) {
                if (r.hit(mx, my)) return true;
            }
        }
        return false;
    }

    @Override
    void hidden() {
        if (activeNav > 0) {
            cards[NAV[activeNav].cardIndex].mouseReleased();
        }
    }
}
