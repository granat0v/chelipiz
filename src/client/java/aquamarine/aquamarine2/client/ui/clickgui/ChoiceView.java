package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;

import java.util.List;

/** Chips for a single choice (mode) or several independent choices (multi). */
final class ChoiceView extends SettingView {
    private static final float LABEL_H = 17f;
    private static final float CHIP_H = 18f;
    private static final float GAP = 4f;
    private static final float PAD = 8f;

    private final ModeSetting mode;
    private final MultiSetting multi;
    private final List<String> options;
    private final Anim[] selected;
    private final Anim[] hover;
    private final float[] chipX;
    private final float[] chipY;
    private final float[] chipW;
    private float layoutWidth = -1f;
    private float contentHeight;

    ChoiceView(ModeSetting setting) {
        this(setting, setting, null, setting.modes());
    }

    ChoiceView(MultiSetting setting) {
        this(setting, null, setting, setting.options());
    }

    private ChoiceView(Setting<?> setting, ModeSetting mode, MultiSetting multi, List<String> options) {
        super(setting);
        this.mode = mode;
        this.multi = multi;
        this.options = options;
        int n = options.size();
        selected = new Anim[n];
        hover = new Anim[n];
        chipX = new float[n];
        chipY = new float[n];
        chipW = new float[n];
        for (int i = 0; i < n; i++) {
            selected[i] = new Anim(isSelected(i) ? 1f : 0f, 14f);
            hover[i] = new Anim(0f, 16f);
        }
    }

    private boolean isSelected(int i) {
        return mode != null ? mode.is(options.get(i)) : multi.has(options.get(i));
    }

    private void layout(float width) {
        if (width == layoutWidth) {
            return;
        }
        layoutWidth = width;
        float cx = 0f;
        float cy = 0f;
        for (int i = 0; i < options.size(); i++) {
            float cw = Fonts.TEXT.width(ModeSetting.label(options.get(i)), Widgets.SMALL) + PAD * 2f;
            if (cx > 0f && cx + cw > width) {
                cx = 0f;
                cy += CHIP_H + GAP;
            }
            chipX[i] = cx;
            chipY[i] = cy;
            chipW[i] = cw;
            cx += cw + GAP;
        }
        contentHeight = cy + CHIP_H;
    }

    @Override
    float height(float width, float dt) {
        layout(width);
        return LABEL_H + contentHeight + 2f;
    }

    @Override
    void render(Canvas c, float mx, float my, float dt) {
        layout(w);
        c.text(Fonts.TEXT, setting.label(), x, y + 7f, Widgets.LABEL, Theme.TEXT_DIM);
        for (int i = 0; i < options.size(); i++) {
            float bx = x + chipX[i];
            float by = y + LABEL_H + chipY[i];
            float s = selected[i].update(dt, isSelected(i) ? 1f : 0f);
            float h = hover[i].update(dt, Widgets.inside(mx, my, bx, by, chipW[i], CHIP_H) ? 1f : 0f);
            int idle = Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, h);
            int bg;
            int fg;
            if (mode != null) {
                bg = Colors.lerp(idle, Theme.accent, s);
                fg = Colors.lerp(Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, h), Theme.ON_ACCENT, s);
            } else {
                bg = Colors.lerp(idle, Colors.withAlpha(Theme.accent, 0x30), s);
                fg = Colors.lerp(Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, h), Theme.accent, s);
            }
            c.rect(bx, by, chipW[i], CHIP_H, CHIP_H * 0.5f, bg);
            c.textCentered(Fonts.TEXT, ModeSetting.label(options.get(i)), bx + chipW[i] * 0.5f, by + CHIP_H * 0.5f, Widgets.SMALL, fg);
        }
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button != 0) {
            return false;
        }
        for (int i = 0; i < options.size(); i++) {
            if (Widgets.inside(mx, my, x + chipX[i], y + LABEL_H + chipY[i], chipW[i], CHIP_H)) {
                if (mode != null) {
                    mode.set(options.get(i));
                } else {
                    multi.toggle(options.get(i));
                }
                return true;
            }
        }
        return false;
    }
}
