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
 * Clean, tight, zero-slop KeyBinds:
 * - "Строки" (default): cascading fit-content Liquid Glass key pills hugging each bind tightly
 *   (no glued-on header tag, no hollow empty gap between keycap and label, no decorative dots).
 *   Active binds shine crisp white with a tactile keycap; inactive binds sit calm and recessed.
 * - "Карточка": compact unified glass list with snug spacing.
 * - Clicking any live row in open chat immediately toggles that module.
 */
public final class KeyBindsElement extends HudElement {
    private static final String STYLE_PILLS = "Строки";
    private static final String STYLE_CARD = "Карточка";

    private static final float HEAD_H = 17f;
    private static final float ROW_H = 17.5f;
    private static final float PILL_GAP = 3.0f;
    private static final float PAD_X = 6.5f;
    private static final float KEY_GAP = 6.0f;
    private static final float NAME_SIZE = 7.6f;

    private static final Sample[] SAMPLES = {
            new Sample("AutoTotem", "V", true),
            new Sample("KillAura", "R", true),
            new Sample("Flight", "G", false),
            new Sample("Scaffold", "B", false)
    };

    private final ModeSetting shown = add(new ModeSetting("Показывать", "Все с клавишей", "Все с клавишей", "Только включённые"));
    private final ModeSetting layout = add(new ModeSetting("Вид списка", STYLE_PILLS, STYLE_PILLS, STYLE_CARD));
    private final BoolSetting sortOn = add(new BoolSetting("Включённые сверху", true));
    private final BoolSetting showState = add(new BoolSetting("Статус ON/OFF", false));
    private final NumberSetting maxRows = add(new NumberSetting("Макс. строк", 8, 3, 16, 1));

    private final Map<Object, Row> rows = new IdentityHashMap<>();
    private final List<Row> visible = new ArrayList<>();
    private final Anim boxW = new Anim(86f, 14f);
    private final Anim boxH = new Anim(ROW_H, 14f);
    private int activeCount;
    private int totalCount;

    public KeyBindsElement() {
        super("keybinds", "KeyBinds", Icons.KEY, 1f, 0.36f);
        headerSetting(false).visibleWhen(() -> layout.is(STYLE_CARD));
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !visible.isEmpty();
    }

    private boolean pills() {
        return layout.is(STYLE_PILLS);
    }

    private float headOffset() {
        return (!pills() && header.enabled()) ? HEAD_H : 0f;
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
            row.key = has ? module.bind().label() : "";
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
        if (sortOn.enabled()) {
            visible.sort((a, b) -> {
                int c = Boolean.compare(b.on, a.on);
                return c != 0 ? c : Float.compare(rowWidth(b), rowWidth(a));
            });
        } else {
            visible.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        }
        while (visible.size() > cap) {
            visible.remove(visible.size() - 1);
        }

        float gap = pills() ? PILL_GAP : 0f;
        float targetW = 54f;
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
            targetW = Math.max(targetW, rowWidth(row));
        }
        width = boxW.update(dt, targetW);
        float bodyH = pills() ? Math.max(ROW_H, offset - gap) : Math.max(ROW_H, offset + 4f);
        height = boxH.update(dt, headOffset() + bodyH);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        if (pills()) {
            for (Row row : visible) {
                float p = Easing.outCubic(row.presence.get());
                if (p < 0.02f) {
                    continue;
                }
                float rw = rowWidth(row);
                float rx = (right ? x + width - rw : x) + (1f - p) * (right ? 10f : -10f);
                float ry = y + row.offset.get();
                float on = row.lit.get();
                c.pushAlpha(p * (0.76f + 0.24f * on));
                Shape pill = Shape.rect(rx, ry, rw, ROW_H, Math.min(6.0f, ROW_H * 0.36f));
                HudChrome.plate(c, pill, true);
                if (on > 0.08f && Theme.DARK) {
                    // Subtle extra crisp top edge for enabled binds — no neon glow or dots
                    c.stroke(pill, 0.65f, Colors.alpha(0xFFFFFFFF, 0.14f * on));
                }
                drawTightRow(c, row, rx, ry, rw, right, on);
                c.popAlpha();
            }
            return;
        }

        HudChrome.frame(c, x, y, width, height, 0, right);
        float bodyY = y + 2f;
        if (header.enabled()) {
            HudChrome.titleRow(c, x, y, width, HEAD_H, Icons.KEY, "Keybinds",
                    activeCount + "/" + totalCount, right);
            bodyY = y + HEAD_H;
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
            // [Module]  [KEY] hugging right screen edge snugly
            float kx = x + w - PAD_X - kw;
            HudChrome.keycap(c, row.key, kx, cy, on);
            float txRight = kx - KEY_GAP;
            c.textRight(on > 0.4f ? Fonts.TEXT_BOLD : Fonts.TEXT, row.name, txRight, cy + 0.08f, NAME_SIZE, nameCol);
            if (showState.enabled()) {
                String tag = row.on ? "ON" : "OFF";
                float tw = HudChrome.chipWidth(tag);
                HudChrome.chip(c, tag, x + PAD_X, cy,
                        row.on ? Colors.alpha(Theme.accent, 0.22f) : (Theme.DARK ? 0x16FFFFFF : 0x12000000),
                        row.on ? Theme.accent : Theme.TEXT_DIM);
            }
        } else {
            // [KEY]  [Module] hugging left edge snugly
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
