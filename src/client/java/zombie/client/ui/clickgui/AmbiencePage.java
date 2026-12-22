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
 * Dedicated dock tab for the unified {@link Ambience} engine.
 * <p>
 * Shows a live status header with master switch, a visual swatch picker for all 21 sky/mood presets,
 * and 6 clean category tabs (Sky, Fog, Seasons, Weather, Cinema, Particles) with zero duplication
 * on the {@code VISUALS} module card.
 */
final class AmbiencePage extends Page {
    private static final float GAP = 8f;
    private static final float HEADER_H = 44f;
    private static final float SWATCH_H = 26f;
    private static final float TAB_H = 24f;

    private static final String[] SECTIONS = {
            "Небо", "Туман", "Сезоны", "Погода", "Кино", "Частицы"
    };

    private static final Map<String, int[]> PRESET_SWATCH = new HashMap<>();

    static {
        PRESET_SWATCH.put("Auto", new int[]{0xFF38BDF8, 0xFF34D399});
        PRESET_SWATCH.put("Black Hole", new int[]{0xFF1E1B2E, 0xFFFDBA74});
        PRESET_SWATCH.put("Thunderstorm", new int[]{0xFF1E293B, 0xFF93C5FD});
        PRESET_SWATCH.put("Deep Space", new int[]{0xFF0F172A, 0xFFC084FC});
        PRESET_SWATCH.put("Morning Dawn", new int[]{0xFF3B82F6, 0xFFFDBA74});
        PRESET_SWATCH.put("Aurora Borealis", new int[]{0xFF0F766E, 0xFFA78BFA});
        PRESET_SWATCH.put("Blood Eclipse", new int[]{0xFF450A0A, 0xFFEF4444});
        PRESET_SWATCH.put("Sakura Dawn", new int[]{0xFFF472B6, 0xFFFDE68A});
        PRESET_SWATCH.put("Tokyo Rain", new int[]{0xFF1D4ED8, 0xFFE879F9});
        PRESET_SWATCH.put("Amber Sunset", new int[]{0xFF9A3412, 0xFFFBBF24});
        PRESET_SWATCH.put("Supernova", new int[]{0xFF06B6D4, 0xFFE879F9});
        PRESET_SWATCH.put("Golden Autumn", new int[]{0xFF9A3412, 0xFFFACC15});
        PRESET_SWATCH.put("Winter Frost", new int[]{0xFF1D4ED8, 0xFFE0F2FE});
        PRESET_SWATCH.put("Blizzard", new int[]{0xFF64748B, 0xFFF8FAFC});
        PRESET_SWATCH.put("Sandstorm", new int[]{0xFF78350F, 0xFFF59E0B});
        PRESET_SWATCH.put("Synthwave Sunset", new int[]{0xFF4C1D95, 0xFFEC4899});
        PRESET_SWATCH.put("Toxic Haze", new int[]{0xFF14532D, 0xFF84CC16});
        PRESET_SWATCH.put("Emerald Mist", new int[]{0xFF065F46, 0xFF5EEAD4});
        PRESET_SWATCH.put("Clear Night", new int[]{0xFF0F172A, 0xFF93C5FD});
        PRESET_SWATCH.put("VHS 2004", new int[]{0xFF57534E, 0xFFFDE68A});
        PRESET_SWATCH.put("B&W Cinema", new int[]{0xFF18181B, 0xFFE4E4E7});
    }

    private final Ambience amb;
    private final SettingsCard[] cards;
    private final Anim toggleAnim;
    private final Anim toggleHover = new Anim(0f, 16f);
    private final Map<String, Anim> presetHover = new HashMap<>();
    private final Anim[] tabHover = new Anim[SECTIONS.length];
    private final List<Rect> presetRects = new ArrayList<>();
    private final List<Rect> tabRects = new ArrayList<>();
    private float toggleX, toggleY, toggleW, toggleH;
    private int activeSection;

    private record Rect(String name, int index, float x, float y, float w, float h) {
        boolean hit(float mx, float my) {
            return mx >= x && mx <= x + w && my >= y && my <= y + h;
        }
    }

    AmbiencePage() {
        this.amb = ModuleManager.get(Ambience.class);
        this.toggleAnim = new Anim(amb.isEnabled() ? 1f : 0f, 14f);
        this.cards = new SettingsCard[]{
                new SettingsCard("Небо и ночное небо", Arrays.asList(amb.skySettings())),
                new SettingsCard("Объёмный шейдерный туман", Arrays.asList(amb.fogSettings())),
                new SettingsCard("Сезоны, снег и 3D-следы", Arrays.asList(amb.seasonSettings())),
                new SettingsCard("Погода, ветер, дождь и молнии", Arrays.asList(amb.weatherSettings())),
                new SettingsCard("Цветокоррекция и кино", Arrays.asList(amb.cinemaSettings())),
                new SettingsCard("Частицы событий", Arrays.asList(amb.eventSettings()))
        };
        for (int i = 0; i < SECTIONS.length; i++) {
            tabHover[i] = new Anim(0f, 16f);
        }
    }

    @Override
    String title() {
        return "Ambience";
    }

    @Override
    int icon() {
        return Icons.SPARKLES;
    }

    @Override
    String counter() {
        return amb.isEnabled() ? "ON" : "OFF";
    }

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        float startY = y;
        presetRects.clear();
        tabRects.clear();

        // 1) Status header + master switch
        c.rect(x, y, w, HEADER_H, Theme.CARD_RADIUS, Theme.SURFACE);
        float tState = Easing.inOutCubic(toggleAnim.update(dt, amb.isEnabled() ? 1f : 0f));
        c.text(Fonts.TEXT_BOLD, "Ambience Studio", x + 13f, y + 16f, Widgets.NAME, Theme.TEXT);
        c.text(Fonts.TEXT, amb.statusSummary(), x + 13f, y + 31f, 8.6f, Theme.TEXT_DIM);

        toggleW = 36f;
        toggleH = 19f;
        toggleX = x + w - toggleW - 13f;
        toggleY = y + (HEADER_H - toggleH) * 0.5f;
        boolean tHot = live && mx >= toggleX && mx <= toggleX + toggleW && my >= toggleY && my <= toggleY + toggleH;
        float th = toggleHover.update(dt, tHot ? 1f : 0f);
        int track = Colors.lerp(Theme.CONTROL, Theme.accent, tState);
        c.rect(toggleX, toggleY, toggleW, toggleH, toggleH * 0.5f, track);
        if (th > 0.01f) {
            c.rect(toggleX, toggleY, toggleW, toggleH, toggleH * 0.5f, Colors.alpha(0xFFFFFFFF, 0.09f * th));
        }
        float knob = toggleH - 5f;
        float kx = toggleX + 2.5f + (toggleW - knob - 5f) * tState;
        c.rect(kx, toggleY + 2.5f, knob, knob, knob * 0.5f, Colors.lerp(Theme.KNOB_OFF, Theme.KNOB, tState));
        y += HEADER_H + GAP;

        // 2) Preset swatch quick-picker (2–4 compact columns depending on width)
        int cols = w >= 420f ? 4 : w >= 290f ? 3 : 2;
        float cellW = (w - GAP * (cols - 1)) / cols;
        String current = amb.currentPreset();
        float py = y;
        for (int i = 0; i < Ambience.PRESETS.length; i++) {
            String name = Ambience.PRESETS[i];
            int col = i % cols;
            int row = i / cols;
            float cx = x + col * (cellW + GAP);
            float cy = py + row * (SWATCH_H + 5f);
            boolean sel = current.equals(name);
            boolean hot = live && mx >= cx && mx <= cx + cellW && my >= cy && my <= cy + SWATCH_H;
            float h = presetHover.computeIfAbsent(name, k -> new Anim(0f, 16f)).update(dt, hot ? 1f : 0f);
            int bg = sel ? Colors.alpha(Theme.accent, 0.24f)
                    : Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, h * 0.7f);
            c.rect(cx, cy, cellW, SWATCH_H, 7f, bg);
            if (sel) {
                c.stroke(Shape.rect(cx, cy, cellW, SWATCH_H, 7f), 1.1f, Colors.alpha(Theme.accent, 0.75f));
            }
            int[] sw = PRESET_SWATCH.getOrDefault(name, new int[]{Theme.accent, Theme.TEXT_DIM});
            c.rect(cx + 6f, cy + 7f, 6f, 12f, 3f, sw[0]);
            c.rect(cx + 10f, cy + 7f, 6f, 12f, 3f, sw[1]);
            c.text(sel ? Fonts.TEXT_BOLD : Fonts.TEXT, name, cx + 21f, cy + 16.5f, 8.2f,
                    sel ? Theme.TEXT : Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, h * 0.8f));
            presetRects.add(new Rect(name, i, cx, cy, cellW, SWATCH_H));
        }
        int rows = (Ambience.PRESETS.length + cols - 1) / cols;
        y += rows * (SWATCH_H + 5f) + 5f;

        // 3) Section pill tabs (6 clean categories — zero repeated settings)
        float tw = (w - 5f * (SECTIONS.length - 1)) / SECTIONS.length;
        for (int i = 0; i < SECTIONS.length; i++) {
            float tx = x + i * (tw + 5f);
            boolean sel = i == activeSection;
            boolean hot = live && mx >= tx && mx <= tx + tw && my >= y && my <= y + TAB_H;
            float h = tabHover[i].update(dt, hot ? 1f : 0f);
            int bg = sel ? Theme.accent : Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, h * 0.8f);
            c.rect(tx, y, tw, TAB_H, 7f, bg);
            c.textCentered(Fonts.TEXT_BOLD, SECTIONS[i], tx + tw * 0.5f, y + 15.5f, 8.5f,
                    sel ? Theme.ON_ACCENT : Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, h * 0.7f));
            tabRects.add(new Rect(SECTIONS[i], i, tx, y, tw, TAB_H));
        }
        y += TAB_H + GAP;

        // 4) Active section SettingsCard
        SettingsCard card = cards[activeSection];
        float ch = card.layout(w, dt);
        card.render(c, x, y, w, mx, my, dt);
        y += ch;

        return y - startY;
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button == 0) {
            if (mx >= toggleX && mx <= toggleX + toggleW && my >= toggleY && my <= toggleY + toggleH) {
                amb.toggle();
                return true;
            }
            for (Rect r : presetRects) {
                if (r.hit(mx, my)) {
                    amb.selectPreset(r.name);
                    if (!amb.isEnabled()) {
                        amb.setEnabled(true);
                    }
                    return true;
                }
            }
            for (Rect r : tabRects) {
                if (r.hit(mx, my)) {
                    activeSection = r.index;
                    return true;
                }
            }
        }
        return cards[activeSection].mouseClicked(mx, my, button);
    }

    @Override
    void mouseDragged(float mx, float my) {
        cards[activeSection].mouseDragged(mx, my);
    }

    @Override
    void mouseReleased() {
        cards[activeSection].mouseReleased();
    }

    @Override
    boolean keyPressed(int key, boolean ctrl) {
        return cards[activeSection].keyPressed(key);
    }

    @Override
    boolean capturesKeys() {
        return cards[activeSection].capturesKeys();
    }

    @Override
    boolean wantsPointer(float mx, float my) {
        if (mx >= toggleX && mx <= toggleX + toggleW && my >= toggleY && my <= toggleY + toggleH) {
            return true;
        }
        for (Rect r : presetRects) {
            if (r.hit(mx, my)) return true;
        }
        for (Rect r : tabRects) {
            if (r.hit(mx, my)) return true;
        }
        return false;
    }

    @Override
    void hidden() {
        cards[activeSection].mouseReleased();
    }
}
