package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.clickgui.KeyNames;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Key binds rendered from scratch as a crisp mechanical matrix: inlaid BINDS tag + count,
 * tactile 3D-skirt keycaps, module names and square LED status indicators inside a faceted glass frame.
 */
public final class KeyBindsElement extends HudElement {
    private static final float HEAD_H = 16.5f;
    private static final float ROW_H = 18.5f;
    private static final float PAD_X = 7f;
    private static final float NAME = 8.8f;
    private static final float LED = 5f;

    private final ModeSetting shownModules = add(new ModeSetting("Показывать", "Все с биндом", "Все с биндом", "Только включённые"));
    private final BoolSetting categoryIcons = add(new BoolSetting("Иконки категорий", false));

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);
    private final Map<Module, Anim> state = new HashMap<>();
    private final List<Module> rows = new ArrayList<>();
    private final List<String> keys = new ArrayList<>();
    private boolean sample;

    public KeyBindsElement() {
        super("keybinds", "KeyBinds", Icons.KEYBOARD, 1f, 0.34f);
        headerSetting(true);
    }

    private void collect(HudFrame frame) {
        rows.clear();
        keys.clear();
        boolean onlyOn = shownModules.is("Только включённые");
        for (Module module : ModuleManager.all()) {
            if (!module.bind().isBound() || onlyOn && !module.isEnabled()) {
                continue;
            }
            rows.add(module);
            keys.add(KeyNames.name(module.bind().key()));
        }
        sample = rows.isEmpty() && frame.editing;
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return !rows.isEmpty() || frame.editing;
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        float nameW = 0f;
        float keyW = 0f;
        for (int i = 0; i < rows.size(); i++) {
            nameW = Math.max(nameW, Fonts.TEXT_BOLD.width(rows.get(i).name(), NAME));
            keyW = Math.max(keyW, HudChrome.keycapWidth(keys.get(i)));
        }
        if (sample) {
            nameW = Fonts.TEXT.width("Нет биндов", NAME);
            keyW = HudChrome.keycapWidth("—");
        }
        float headW = headerOn() ? HudChrome.tagWidth("BINDS") + 32f : 0f;
        float iconW = categoryIcons.enabled() ? 13f : 0f;
        float rowW = PAD_X * 2f + keyW + 7f + iconW + nameW + 12f + LED;
        float tw = Math.max(headW, rowW);
        int count = sample ? 1 : rows.size();
        float th = (headerOn() ? HEAD_H : 0f) + count * ROW_H + 2f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(90f, panelW.update(frame.dt, tw));
        height = Math.max(22f, panelH.update(frame.dt, th));
        for (Module module : rows) {
            state.computeIfAbsent(module, m -> new Anim(m.isEnabled() ? 1f : 0f, 12f))
                    .update(frame.dt, module.isEnabled() ? 1f : 0f);
        }
    }

    private float on(int index) {
        Anim a = state.get(rows.get(index));
        return a == null ? 0f : a.get();
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean right = alignRight();
        int activeCount = 0;
        for (Module m : rows) {
            if (m.isEnabled()) {
                activeCount++;
            }
        }
        HudChrome.frame(c, x, y, width, height, 0, true);
        c.pushClip(x, y, width, height);
        float rowY = y;
        if (headerOn()) {
            String meta = sample ? "00" : String.format("%02d/%02d", activeCount, rows.size());
            HudChrome.headerBand(c, x, y, width, HEAD_H, "BINDS", meta, Theme.accent, Theme.ON_ACCENT, right);
            rowY += HEAD_H;
        }
        int n = sample ? 1 : rows.size();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                HudChrome.gridH(c, x + 5f, rowY, width - 10f, Theme.DARK ? 0x12FFFFFF : 0x12000000);
            }
            float cy = rowY + ROW_H * 0.5f + 0.5f;
            if (sample) {
                c.textCentered(Fonts.TEXT, "Нет биндов", x + width * 0.5f, cy, NAME, Theme.TEXT_DIM);
                rowY += ROW_H;
                continue;
            }
            Module m = rows.get(i);
            String key = keys.get(i);
            float t = on(i);
            float kw = HudChrome.keycapWidth(key);
            if (t > 0.05f) {
                c.rect(x + 1f, rowY + 1f, width - 2f, ROW_H - 1.5f, 0f, Colors.alpha(Theme.accent, 0.09f * t));
            }
            int nameCol = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, t);
            if (right) {
                // mirror: [LED]  name  [icon]  [KEYCAP]
                HudChrome.led(c, x + PAD_X + LED * 0.5f, cy, LED, Theme.accent, t);
                float kx = x + width - PAD_X - kw;
                HudChrome.keycap(c, key, kx, cy, t);
                float nameRight = kx - 7f;
                if (categoryIcons.enabled()) {
                    c.icon(m.category().icon(), nameRight - 4.5f, cy, 8.8f, Colors.lerp(Theme.TEXT_FAINT, Theme.accent, t));
                    nameRight -= 13f;
                }
                c.textRight(Fonts.TEXT_BOLD, m.name(), nameRight, cy, NAME, nameCol);
            } else {
                // [KEYCAP]  [icon]  name  [LED]
                float kx = x + PAD_X;
                HudChrome.keycap(c, key, kx, cy, t);
                float nameX = kx + kw + 7f;
                if (categoryIcons.enabled()) {
                    c.icon(m.category().icon(), nameX + 4.5f, cy, 8.8f, Colors.lerp(Theme.TEXT_FAINT, Theme.accent, t));
                    nameX += 13f;
                }
                c.text(Fonts.TEXT_BOLD, m.name(), nameX, cy, NAME, nameCol);
                HudChrome.led(c, x + width - PAD_X - LED * 0.5f, cy, LED, Theme.accent, t);
            }
            rowY += ROW_H;
        }
        c.popClip();
        if (state.size() > 64) {
            state.keySet().retainAll(rows);
        }
    }
}
