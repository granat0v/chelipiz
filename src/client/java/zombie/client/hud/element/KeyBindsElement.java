package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Quiet Stealth Wave KeyBinds panel:
 * Matches concept #30 with crisp smoked matte glass, soft volumetric shadows, macOS-style
 * refined keycap badges, optional split-chip layout, active counter badge, Toggle/Hold tag,
 * and realistic preview binds inside the HUD editor.
 */
public final class KeyBindsElement extends HudElement {
    private static final String STYLE_CARD = "Карточка";
    private static final String STYLE_CHIPS = "Раздельные чипы";
    private static final String STYLE_MINIMAL = "Без шапки";

    private static final float HEAD_H = 19f;
    private static final float ROW_H = 17.5f;
    private static final float CHIP_GAP = 3f;
    private static final float PAD_X = 8f;
    private static final float NAME_SIZE = 7.8f;

    private static final Sample[] SAMPLES = {
            new Sample("KillAura", "R", true),
            new Sample("Flight", "G", false),
            new Sample("AutoTotem", "V", true),
            new Sample("Scaffold", "B", false)
    };

    private final ModeSetting shown = add(new ModeSetting("Показывать", "Все с клавишей", "Все с клавишей", "Только включённые"));
    private final ModeSetting layout = add(new ModeSetting("Вид списка", STYLE_CARD, STYLE_CARD, STYLE_CHIPS, STYLE_MINIMAL));
    private final BoolSetting sortOn = add(new BoolSetting("Включённые сверху", true));
    private final BoolSetting showState = add(new BoolSetting("Статус ON/OFF", false));
    private final BoolSetting showCount = add(new BoolSetting("Счётчик активных", true));
    private final BoolSetting dot = add(new BoolSetting("Индикатор состояния", true));
    private final NumberSetting maxRows = add(new NumberSetting("Макс. строк", 8, 3, 16, 1));

    private final Map<Object, Row> rows = new IdentityHashMap<>();
    private final List<Row> visible = new ArrayList<>();
    private final Anim boxW = new Anim(116f, 14f);
    private final Anim boxH = new Anim(HEAD_H + ROW_H, 14f);
    private int activeCount;
    private int totalCount;

    public KeyBindsElement() {
        super("keybinds", "KeyBinds", Icons.KEY, 1f, 0.36f);
        headerSetting(true);
        showCount.visibleWhen(() -> !layout.is(STYLE_MINIMAL));
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !visible.isEmpty();
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        boolean onlyOn = shown.is("Только включённые");
        int cap = (int) Math.round(maxRows.get());
        boolean anyReal = false;
        activeCount = 0;
        totalCount = 0;

        for (Module module : ModuleManager.all()) {
            if (module.category() == zombie.client.module.Category.CLIENT) {
                continue;
            }
            boolean has = module.bind().isBound();
            boolean want = has && (!onlyOn || module.isEnabled());
            if (has) {
                totalCount++;
                if (module.isEnabled()) {
                    activeCount++;
                }
            }
            if (want) {
                anyReal = true;
            }
            Row row = rows.get(module);
            if (row == null && !want) {
                continue;
            }
            if (row == null) {
                row = new Row(module.name());
                rows.put(module, row);
            }
            row.name = module.name();
            row.key = has ? module.bind().label() : "";
            row.on = module.isEnabled();
            row.wanted = want;
        }

        // Realistic preview binds inside the editor when user has no bound modules yet
        for (Sample s : SAMPLES) {
            Row row = rows.computeIfAbsent(s, k -> new Row(s.name));
            row.name = s.name;
            row.key = s.key;
            row.on = s.on;
            row.wanted = frame.editing && !anyReal && (!onlyOn || s.on);
        }
        if (frame.editing && !anyReal) {
            activeCount = 2;
            totalCount = onlyOn ? 2 : SAMPLES.length;
        }

        visible.clear();
        for (Row row : rows.values()) {
            row.presence.update(dt, row.wanted ? 1f : 0f);
            row.lit.update(dt, row.on ? 1f : 0f);
            if (row.wanted || row.presence.get() > 0.004f) {
                visible.add(row);
            }
        }
        if (sortOn.enabled()) {
            visible.sort((a, b) -> {
                int c = Boolean.compare(b.on, a.on);
                return c != 0 ? c : a.name.compareToIgnoreCase(b.name);
            });
        } else {
            visible.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        }
        while (visible.size() > cap) {
            visible.remove(visible.size() - 1);
        }

        boolean showHead = header.enabled() && !layout.is(STYLE_MINIMAL);
        boolean chips = layout.is(STYLE_CHIPS);
        String meta = showCount.enabled() ? activeCount + "/" + totalCount : "";
        float targetW = showHead ? HudChrome.tabWidth("Keybinds", meta) : 92f;
        float offset = 0f;
        for (Row row : visible) {
            float p = Easing.outCubic(row.presence.get());
            row.offset.target(offset);
            if (row.fresh) {
                row.offset.snap(offset);
                row.fresh = false;
            }
            row.offset.update(dt);
            offset += (ROW_H + (chips ? CHIP_GAP : 0f)) * p;
            float rw = PAD_X * 2f + (dot.enabled() ? 10f : 0f) + Fonts.TEXT.width(row.name, NAME_SIZE)
                    + (showState.enabled() ? 22f : 0f) + 12f + HudChrome.keycapWidth(row.key);
            targetW = Math.max(targetW, rw);
        }
        width = boxW.update(dt, Math.max(106f, targetW));
        float bodyH = chips ? Math.max(0f, offset - CHIP_GAP) : offset + 3f;
        height = boxH.update(dt, (showHead ? HEAD_H + (chips ? 4f : 1f) : 0f) + Math.max(ROW_H, bodyH));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        boolean chips = layout.is(STYLE_CHIPS);
        boolean showHead = header.enabled() && !layout.is(STYLE_MINIMAL);
        String meta = showCount.enabled() ? activeCount + "/" + totalCount : "";

        float bodyY = y;
        if (chips) {
            if (showHead) {
                float tw = Math.min(width, HudChrome.tabWidth("Keybinds", meta));
                HudChrome.tab(c, right ? x + width - tw : x, y, tw, HEAD_H, Icons.KEY, "Keybinds", meta, right);
                bodyY = y + HEAD_H + 4f;
            }
            for (Row row : visible) {
                float p = Easing.outCubic(row.presence.get());
                if (p < 0.02f) {
                    continue;
                }
                float ry = bodyY + row.offset.get();
                float rw = Math.max(82f, PAD_X * 2f + (dot.enabled() ? 10f : 0f) + Fonts.TEXT.width(row.name, NAME_SIZE)
                        + (showState.enabled() ? 22f : 0f) + 12f + HudChrome.keycapWidth(row.key));
                float rx = (right ? x + width - rw : x) + (1f - p) * (right ? 10f : -10f);
                c.pushAlpha(p);
                HudChrome.frame(c, rx, ry, rw, ROW_H, row.on ? Theme.accent : 0, right);
                drawRowContent(c, row, rx, ry, rw, right);
                c.popAlpha();
            }
            return;
        }

        // Unified quiet Stealth Matte card
        HudChrome.frame(c, x, y, width, height, activeCount > 0 ? Theme.accent : 0, right);
        if (showHead) {
            HudChrome.titleRow(c, x, y, width, HEAD_H, Icons.KEY, "Keybinds", meta, right);
            HudChrome.softLine(c, x + PAD_X, y + HEAD_H, width - PAD_X * 2f, 0.85f);
            bodyY = y + HEAD_H + 1f;
        }
        for (int i = 0; i < visible.size(); i++) {
            Row row = visible.get(i);
            float p = Easing.outCubic(row.presence.get());
            if (p < 0.02f) {
                continue;
            }
            float ry = bodyY + row.offset.get();
            c.pushAlpha(p);
            if (i > 0) {
                HudChrome.softLine(c, x + PAD_X, ry, width - PAD_X * 2f, 0.35f);
            }
            drawRowContent(c, row, x, ry, width, right);
            c.popAlpha();
        }
    }

    private void drawRowContent(Canvas c, Row row, float x, float y, float w, boolean right) {
        float cy = y + ROW_H * 0.5f;
        float on = row.lit.get();
        int nameCol = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, 0.35f + 0.65f * on);
        float kw = HudChrome.keycapWidth(row.key);

        if (right) {
            float kx = x + PAD_X;
            HudChrome.keycap(c, row.key, kx, cy, on);
            float nx = x + w - PAD_X;
            if (dot.enabled()) {
                HudChrome.orb(c, nx - 2.6f, cy, 4.2f, Theme.accent, on);
                nx -= 9.5f;
            }
            c.textRight(on > 0.4f ? Fonts.TEXT_BOLD : Fonts.TEXT, row.name, nx, cy + 0.1f, NAME_SIZE, nameCol);
            if (showState.enabled()) {
                float nameW = Fonts.TEXT_BOLD.width(row.name, NAME_SIZE);
                String tag = row.on ? "ON" : "OFF";
                int tagBg = row.on ? Colors.alpha(Theme.accent, 0.24f) : (Theme.DARK ? 0x16FFFFFF : 0x12000000);
                int tagFg = row.on ? Theme.accent : Theme.TEXT_DIM;
                float chipX = nx - nameW - 5f - HudChrome.chipWidth(tag);
                if (chipX > kx + kw + 3f) {
                    HudChrome.chip(c, tag, chipX, cy, tagBg, tagFg);
                }
            }
        } else {
            float nx = x + PAD_X;
            if (dot.enabled()) {
                HudChrome.orb(c, nx + 2.6f, cy, 4.2f, Theme.accent, on);
                nx += 9.5f;
            }
            c.text(on > 0.4f ? Fonts.TEXT_BOLD : Fonts.TEXT, row.name, nx, cy + 0.1f, NAME_SIZE, nameCol);
            float kx = x + w - PAD_X - kw;
            if (showState.enabled()) {
                float nameW = Fonts.TEXT_BOLD.width(row.name, NAME_SIZE);
                String tag = row.on ? "ON" : "OFF";
                int tagBg = row.on ? Colors.alpha(Theme.accent, 0.24f) : (Theme.DARK ? 0x16FFFFFF : 0x12000000);
                int tagFg = row.on ? Theme.accent : Theme.TEXT_DIM;
                float chipX = nx + nameW + 5f;
                if (chipX + HudChrome.chipWidth(tag) < kx - 3f) {
                    HudChrome.chip(c, tag, chipX, cy, tagBg, tagFg);
                }
            }
            HudChrome.keycap(c, row.key, kx, cy, on);
        }
    }

    private record Sample(String name, String key, boolean on) {
    }

    private static final class Row {
        String name;
        String key = "";
        boolean on;
        boolean wanted;
        boolean fresh = true;
        final Anim presence = new Anim(0f, 12f);
        final Anim lit = new Anim(0f, 12f);
        final Spring offset = new Spring(0f, 250f, 24f);

        Row(String name) {
            this.name = name;
        }
    }
}
