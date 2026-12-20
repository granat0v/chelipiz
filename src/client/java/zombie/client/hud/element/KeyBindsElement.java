package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clean keybinds list: soft smoked glass, calm title header, luminous status orbs
 * and smooth glowing keycap badges — no boxy grids or loud uppercase stamps.
 */
public final class KeyBindsElement extends HudElement {
    private static final float HEAD_H = 19f;
    private static final float ROW_H = 18.5f;
    private static final float PAD_X = 9f;
    private static final float ORB = 5f;
    private static final float NAME_SIZE = 8.7f;

    private final ModeSetting shown = add(new ModeSetting("Показывать", "Все с клавишей", "Все с клавишей", "Только включённые"));
    private final BoolSetting sortOn = add(new BoolSetting("Включённые сверху", false));

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private final Map<Module, Anim> state = new HashMap<>();
    private final List<Module> rows = new ArrayList<>();
    private final List<String> keys = new ArrayList<>();
    private boolean sample;
    private float keyW;

    public KeyBindsElement() {
        super("keybinds", "KeyBinds", Icons.KEY, 1f, 0.36f);
        headerSetting(true);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !collect().isEmpty();
    }

    private List<Module> collect() {
        List<Module> result = new ArrayList<>();
        boolean onlyOn = shown.is("Только включённые");
        for (Module module : ModuleManager.all()) {
            if (module.category() == Category.CLIENT || !module.bind().isBound()) {
                continue;
            }
            if (onlyOn && !module.isEnabled()) {
                continue;
            }
            result.add(module);
        }
        if (sortOn.enabled()) {
            result.sort((a, b) -> Boolean.compare(b.isEnabled(), a.isEnabled()));
        }
        return result;
    }

    @Override
    protected void layout(HudFrame frame) {
        rows.clear();
        keys.clear();
        rows.addAll(collect());
        sample = rows.isEmpty() && frame.editing;
        float nameW = 0f;
        keyW = 0f;
        for (Module m : rows) {
            String k = m.bind().label();
            keys.add(k);
            nameW = Math.max(nameW, Fonts.TEXT_BOLD.width(m.name(), NAME_SIZE));
            keyW = Math.max(keyW, HudChrome.keycapWidth(k));
        }
        if (sample) {
            nameW = Fonts.TEXT_BOLD.width("Нет назначенных", NAME_SIZE);
            keyW = HudChrome.keycapWidth("—");
        }
        int count = sample ? 1 : rows.size();
        String meta = sample ? "0" : String.valueOf(count);
        float headW = headerOn() ? HudChrome.titleMinWidth("KeyBinds", meta) : 0f;
        float rowW = PAD_X * 2f + ORB + 7f + nameW + 14f + keyW;
        float tw = Math.max(headW, rowW);
        float th = (headerOn() ? HEAD_H : 3f) + count * ROW_H + 5f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(96f, panelW.update(frame.dt, tw));
        height = Math.max(24f, panelH.update(frame.dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty() && !sample) {
            return;
        }
        boolean right = alignRight();
        int active = 0;
        for (Module m : rows) {
            if (m.isEnabled()) {
                active++;
            }
        }
        float rowY = y;
        if (headerOn()) {
            String meta = sample ? "" : active > 0 ? active + "/" + rows.size() : String.valueOf(rows.size());
            float tw = Math.min(width, HudChrome.tabWidth("KeyBinds", meta));
            HudChrome.tab(c, right ? x + width - tw : x, rowY, tw, HEAD_H - 1.5f, Icons.KEY, "KeyBinds", meta, right);
            rowY += HEAD_H + 2f;
        } else {
            rowY += 2f;
        }
        if (sample) {
            float rh = ROW_H - 2f;
            Shape chipRow = right ? HudChrome.petalR(x, rowY + 1f, width, rh, 6.5f, 2f)
                    : HudChrome.petal(x, rowY + 1f, width, rh, 6.5f, 2f);
            HudChrome.plate(c, chipRow, true);
            float cy = rowY + ROW_H * 0.5f;
            if (right) {
                c.textRight(Fonts.TEXT, "Нет назначенных", x + width - PAD_X, cy, 8.0f, Theme.TEXT_DIM);
            } else {
                c.text(Fonts.TEXT, "Нет назначенных", x + PAD_X, cy, 8.0f, Theme.TEXT_DIM);
            }
            return;
        }
        for (int i = 0; i < rows.size(); i++) {
            Module m = rows.get(i);
            String key = keys.get(i);
            Anim a = state.computeIfAbsent(m, k -> new Anim(k.isEnabled() ? 1f : 0f, 12f));
            float t = Easing.outCubic(a.update(frame.dt, m.isEnabled() ? 1f : 0f));
            float rh = ROW_H - 2f;
            Shape chipRow = right ? HudChrome.petalR(x, rowY + 1f, width, rh, 6.5f, 2f)
                    : HudChrome.petal(x, rowY + 1f, width, rh, 6.5f, 2f);
            HudChrome.plate(c, chipRow, true);
            if (t > 0.05f) {
                HudChrome.spine(c, right ? x + width - 1.5f : x + 1.5f, rowY + 1f + rh * 0.5f, rh - 6f, 2f,
                        Colors.alpha(Theme.accent, t), Colors.alpha(Theme.ACCENT_2, t));
            }
            float cy = rowY + ROW_H * 0.5f;
            float kw = HudChrome.keycapWidth(key);
            int nameCol = Colors.lerp(Theme.TEXT_DIM, 0xFFFFFFFF, t);
            // Keycap sits on the leading anchor side for instant scanning!
            if (right) {
                HudChrome.keycap(c, key, x + width - PAD_X - kw + 1f, cy, t);
                c.textRight(Fonts.TEXT_BOLD, m.name(), x + width - PAD_X - kw - 6f, cy + 0.1f, NAME_SIZE, nameCol);
                HudChrome.orb(c, x + PAD_X + ORB * 0.5f, cy, ORB, Theme.accent, t);
            } else {
                HudChrome.keycap(c, key, x + PAD_X - 1f, cy, t);
                c.text(Fonts.TEXT_BOLD, m.name(), x + PAD_X + kw + 6f, cy + 0.1f, NAME_SIZE, nameCol);
                HudChrome.orb(c, x + width - PAD_X - ORB * 0.5f, cy, ORB, Theme.accent, t);
            }
            rowY += ROW_H;
        }
    }
}
