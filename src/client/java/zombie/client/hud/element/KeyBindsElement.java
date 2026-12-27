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
import zombie.client.ui.clickgui.KeyNames;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Canopy-header KeyBinds with descending-length cascading key pills:
 * - Wide sleek Liquid Glass header bar ("Keybinds  2/4") anchoring the top width.
 * - Individual compact fit-content pills strictly sorted longest-to-shortest underneath so they
 *   form a crisp staircase against the screen edge (always narrower than the header).
 * - Clicking any live row in open chat immediately toggles its module.
 */
public final class KeyBindsElement extends HudElement {
    private static final String STYLE_PILLS = "Строки";
    private static final String STYLE_CARD = "Карточка";

    private static final float HEAD_H = 18.0f;
    private static final float HEAD_GAP = 3.0f;
    private static final float MIN_HEAD_W = 118f;
    private static final float ROW_H = 17.0f;
    private static final float PILL_GAP = 2.5f;
    private static final float PAD_X = 6.5f;
    private static final float KEY_GAP = 6.0f;
    private static final float NAME_SIZE = 7.6f;

    private static final Sample[] SAMPLES = {
            new Sample("FakePlayer", "V", true),
            new Sample("Scaffold", "B", false),
            new Sample("FakePlayer", "R", true),
            new Sample("Flight", "G", false)
    };

    private final ModeSetting shown = add(new ModeSetting("Показывать", "Все с клавишей", "Все с клавишей", "Только включённые"));
    private final ModeSetting layout = add(new ModeSetting("Вид списка", STYLE_PILLS, STYLE_PILLS, STYLE_CARD));
    private final BoolSetting sortOn = add(new BoolSetting("Включённые сверху", false));
    private final BoolSetting showCount = add(new BoolSetting("Счётчик", false));
    private final BoolSetting showState = add(new BoolSetting("Статус ON/OFF", false));
    private final NumberSetting maxRows = add(new NumberSetting("Макс. строк", 8, 3, 16, 1));

    private final Map<Object, Row> rows = new IdentityHashMap<>();
    private final List<Row> visible = new ArrayList<>();
    private final Anim boxW = new Anim(MIN_HEAD_W, 14f);
    private final Anim boxH = new Anim(HEAD_H + HEAD_GAP + ROW_H, 14f);
    private int activeCount;
    private int totalCount;

    public KeyBindsElement() {
        super("keybinds", "KeyBinds", Icons.KEY, 1f, 0.24f);
        headerSetting(true);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !visible.isEmpty();
    }

    private boolean pills() {
        return layout.is(STYLE_PILLS);
    }

    private float headOffset() {
        return headerOn() ? HEAD_H + (pills() ? HEAD_GAP : 0f) : 0f;
    }

    private float rowWidth(Row row) {
        float stateW = showState.enabled() ? 5f + HudChrome.chipWidth(row.on ? "ON" : "OFF") : 0f;
        return PAD_X + HudChrome.keycapWidth(row.key) + KEY_GAP
                + Fonts.TEXT_BOLD.width(row.name, NAME_SIZE) + stateW + PAD_X + 2f;
    }

    @Override
    protected boolean overControl(float lx, float ly) {
        return rowAt(lx, ly) != null;
    }

    @Override
    protected boolean click(float lx, float ly) {
        Row row = rowAt(lx, ly);
        if (row != null && row.module != null) {
            row.module.toggle();
            return true;
        }
        return false;
    }

    private Row rowAt(float lx, float ly) {
        if (lx < 0f || lx > width) {
            return null;
        }
        float bodyY = headOffset() + (pills() ? 0f : 2f);
        for (Row row : visible) {
            if (row.module == null || row.presence.get() < 0.5f) {
                continue;
            }
            float ry = bodyY + row.offset.get();
            if (ly >= ry && ly <= ry + ROW_H) {
                return row;
            }
        }
        return null;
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
                row = new Row(module.name(), module);
                rows.put(module, row);
            }
            row.name = module.name();
            row.key = has ? KeyNames.name(module.bind().key()) : "";
            row.on = module.isEnabled();
            row.wanted = want;
        }

        for (Sample s : SAMPLES) {
            Row row = rows.computeIfAbsent(s, k -> new Row(s.name, null));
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
        // Strictly longest-to-shortest cascade by default (forming a clean visual staircase under the wide header)
        if (sortOn.enabled()) {
            visible.sort((a, b) -> {
                int c = Boolean.compare(b.on, a.on);
                return c != 0 ? c : Float.compare(rowWidth(b), rowWidth(a));
            });
        } else {
            visible.sort((a, b) -> Float.compare(rowWidth(b), rowWidth(a)));
        }
        while (visible.size() > cap) {
            visible.remove(visible.size() - 1);
        }

        float gap = pills() ? PILL_GAP : 0f;
        float maxRowW = 0f;
        float offset = 0f;
        for (Row row : visible) {
            float p = Easing.outCubic(row.presence.get());
            row.offset.target(offset);
            if (row.fresh) {
                row.offset.snap(offset);
                row.fresh = false;
            }
            row.offset.update(dt);
            offset += (ROW_H + gap) * p;
            maxRowW = Math.max(maxRowW, rowWidth(row));
        }
        // Header is always comfortably wider than the longest row underneath
        float targetW = headerOn() ? Math.max(MIN_HEAD_W, maxRowW + 18f) : Math.max(54f, maxRowW);
        width = boxW.update(dt, targetW);
        float bodyH = pills() ? Math.max(ROW_H, offset - gap) : Math.max(ROW_H, offset + 4f);
        height = boxH.update(dt, headOffset() + bodyH);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        String meta = showCount.enabled() ? activeCount + "/" + totalCount : "";
        if (pills()) {
            float bodyY = y;
            if (headerOn()) {
                HudChrome.canopyHeader(c, x, y, width, HEAD_H, Icons.KEY, "Keybinds", meta, right);
                bodyY = y + HEAD_H + HEAD_GAP;
            }
            for (Row row : visible) {
                float p = Easing.outCubic(row.presence.get());
                if (p < 0.02f) {
                    continue;
                }
                float rw = rowWidth(row);
                float rx = (right ? x + width - rw : x) + (1f - p) * (right ? 10f : -10f);
                float ry = bodyY + row.offset.get();
                float on = row.lit.get();
                c.pushAlpha(p * (0.76f + 0.24f * on));
                Shape pill = Shape.rect(rx, ry, rw, ROW_H, Math.min(5.8f, ROW_H * 0.35f));
                HudChrome.plate(c, pill, true);
                if (on > 0.08f && Theme.DARK) {
                    c.stroke(pill, 0.65f, Colors.alpha(0xFFFFFFFF, 0.14f * on));
                }
                drawTightRow(c, row, rx, ry, rw, right, on);
                c.popAlpha();
            }
            return;
        }

        HudChrome.frame(c, x, y, width, height, 0, right);
        float bodyY = y + 2f;
        if (headerOn()) {
            HudChrome.titleRow(c, x, y, width, HEAD_H, Icons.KEY, "Keybinds", meta, right);
            HudChrome.softLine(c, x + 8f, y + HEAD_H, width - 16f, 0.65f);
            bodyY = y + HEAD_H + 1f;
        }
        for (Row row : visible) {
            float p = Easing.outCubic(row.presence.get());
            if (p < 0.02f) {
                continue;
            }
            c.pushAlpha(p);
            drawTightRow(c, row, x, bodyY + row.offset.get(), width, right, row.lit.get());
            c.popAlpha();
        }
    }

    private void drawTightRow(Canvas c, Row row, float x, float y, float w, boolean right, float on) {
        float cy = y + ROW_H * 0.5f;
        int nameCol = Colors.lerp(Colors.alpha(Theme.TEXT_DIM, 0.88f), Theme.TEXT, on);
        float kw = HudChrome.keycapWidth(row.key);
        if (right) {
            float kx = x + w - PAD_X - kw;
            HudChrome.keycap(c, row.key, kx, cy, on);
            c.textRight(on > 0.4f ? Fonts.TEXT_BOLD : Fonts.TEXT, row.name, kx - KEY_GAP, cy + 0.08f, NAME_SIZE, nameCol);
            if (showState.enabled()) {
                String tag = row.on ? "ON" : "OFF";
                HudChrome.chip(c, tag, x + PAD_X, cy,
                        row.on ? Colors.alpha(Theme.accent, 0.22f) : (Theme.DARK ? 0x16FFFFFF : 0x12000000),
                        row.on ? Theme.accent : Theme.TEXT_DIM);
            }
        } else {
            float kx = x + PAD_X;
            HudChrome.keycap(c, row.key, kx, cy, on);
            float tx = kx + kw + KEY_GAP;
            float adv = c.text(on > 0.4f ? Fonts.TEXT_BOLD : Fonts.TEXT, row.name, tx, cy + 0.08f, NAME_SIZE, nameCol);
            if (showState.enabled()) {
                String tag = row.on ? "ON" : "OFF";
                HudChrome.chip(c, tag, tx + adv + 5f, cy,
                        row.on ? Colors.alpha(Theme.accent, 0.22f) : (Theme.DARK ? 0x16FFFFFF : 0x12000000),
                        row.on ? Theme.accent : Theme.TEXT_DIM);
            }
        }
    }

    private record Sample(String name, String key, boolean on) {
    }

    private static final class Row {
        final Module module;
        String name;
        String key = "";
        boolean on;
        boolean wanted;
        boolean fresh = true;
        final Anim presence = new Anim(0f, 12f);
        final Anim lit = new Anim(0f, 12f);
        final Spring offset = new Spring(0f, 250f, 24f);

        Row(String name, Module module) {
            this.name = name;
            this.module = module;
        }
    }
}
