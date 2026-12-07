package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.ListBlock;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.clickgui.KeyNames;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The client's key binds: every module with a key, its name and the key in a small keycap. Enabled
 * modules light up (icon, name and keycap ease to the accent), so the block doubles as a quick
 * status list. Laid out as a {@link ListBlock}, mirrored on the right side of the screen.
 */
public final class KeyBindsElement extends HudElement {
    private static final float NAME = 9f;
    private static final float KEY = 7.5f;

    private final ModeSetting shownModules = add(new ModeSetting("Показывать", "Все с биндом", "Все с биндом", "Только включённые"));
    private final BoolSetting categoryIcons = add(new BoolSetting("Иконки категорий", true));

    private final ListBlock block = new ListBlock();
    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Map<Module, Anim> state = new HashMap<>();
    private final List<Module> rows = new ArrayList<>();
    private final List<String> keys = new ArrayList<>();
    private boolean sample;

    public KeyBindsElement() {
        super("keybinds", "KeyBinds", Icons.KEYBOARD, 1f, 0.34f);
        views(true, VIEW_FULL);
        iconSideSetting();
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

    private float keyWidth(String key) {
        return Fonts.TEXT_BOLD.width(key, KEY) + 9f;
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        block.rowH = view() == View.FULL ? 17f : 19f;
        block.update(view(), headerOn(), iconsRight(alignRight()), frame.dt);
        float nameW = 0f;
        float keyW = 0f;
        for (int i = 0; i < rows.size(); i++) {
            nameW = Math.max(nameW, Fonts.TEXT.width(rows.get(i).name(), NAME));
            keyW = Math.max(keyW, keyWidth(keys.get(i)));
        }
        if (sample) {
            nameW = Fonts.TEXT.width("Нет биндов", NAME);
        }
        float tw = block.width(nameW + 14f + keyW, title());
        float th = block.height(sample ? 1 : rows.size());
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(70f, panelW.update(frame.dt, tw));
        height = Math.max(20f, panelH.update(frame.dt, th));
        for (Module module : rows) {
            state.computeIfAbsent(module, m -> new Anim(m.isEnabled() ? 1f : 0f, 12f)).update(frame.dt, module.isEnabled() ? 1f : 0f);
        }
    }

    private float on(int index) {
        Anim a = state.get(rows.get(index));
        return a == null ? 0f : a.get();
    }

    private final ListBlock.Rows lines = new ListBlock.Rows() {
        @Override
        public int count() {
            return sample ? 1 : rows.size();
        }

        @Override
        public void icon(Canvas c, int index, float cx, float cy) {
            if (sample) {
                c.icon(Icons.KEY, cx, cy, 10f, Theme.TEXT_FAINT);
                return;
            }
            float t = on(index);
            int icon = categoryIcons.enabled() ? rows.get(index).category().icon() : Icons.KEY;
            c.icon(icon, cx, cy, 10f, Colors.lerp(Theme.TEXT_FAINT, Theme.accent, t));
        }

        @Override
        public void content(Canvas c, int index, float x, float right, float cy) {
            if (sample) {
                c.text(Fonts.TEXT, "Нет биндов", x, cy, NAME, Theme.TEXT_DIM);
                return;
            }
            float t = on(index);
            String name = rows.get(index).name();
            String key = keys.get(index);
            float kw = keyWidth(key);
            float kh = 12f;
            int nameColor = Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, t);
            int capFill = Colors.lerp(Theme.CONTROL, Colors.alpha(Theme.accent, 0.22f), t);
            int capText = Colors.lerp(Theme.TEXT_DIM, Theme.accent, t);
            float kx;
            if (block.mirrored()) {
                c.textRight(Fonts.TEXT, name, right, cy, NAME, nameColor);
                kx = x;
            } else {
                c.text(Fonts.TEXT, name, x, cy, NAME, nameColor);
                kx = right - kw;
            }
            c.rect(kx, cy - kh * 0.5f, kw, kh, 4f, capFill);
            c.textCentered(Fonts.TEXT_BOLD, key, kx + kw * 0.5f, cy, KEY, capText);
        }
    };

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        block.render(c, frame, x, y, width, height, headerView, icon(), title(), lines, frame.dt);
        if (state.size() > 64) {
            state.keySet().retainAll(rows);
        }
    }

    // ------------------------------------------------------------------ the icon column (semi-split)

    @Override
    protected boolean hold(float lx, float ly) {
        return true && view() == View.SEMI && block.grabSpine(lx, ly, width, height);
    }

    @Override
    protected void clickDrag(float lx, float ly) {
        block.dragSpine(lx);
    }

    @Override
    protected void clickRelease(float lx, float ly) {
        dropIconSide(block.releaseSpine(lx));
    }

    @Override
    protected boolean overControl(float lx, float ly) {
        return block.draggingSpine();
    }
}
