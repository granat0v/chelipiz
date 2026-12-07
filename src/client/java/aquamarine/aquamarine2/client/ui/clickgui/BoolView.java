package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;

final class BoolView extends SettingView {
    private static final float H = 20f;
    private final BoolSetting bool;
    private final Anim state;
    private final Anim hover = new Anim(0f, 16f);

    BoolView(BoolSetting setting) {
        super(setting);
        this.bool = setting;
        this.state = new Anim(setting.enabled() ? 1f : 0f, 14f);
    }

    @Override
    float height(float width, float dt) {
        return H;
    }

    @Override
    void render(Canvas c, float mx, float my, float dt) {
        float t = state.update(dt, bool.enabled() ? 1f : 0f);
        float hv = hover.update(dt, hovered(mx, my, H) ? 1f : 0f);
        c.text(Fonts.TEXT, bool.label(), x, y + H * 0.5f, Widgets.LABEL, Theme.TEXT_DIM);
        Widgets.drawSwitch(c, x + w - Widgets.SWITCH_W, y + (H - Widgets.SWITCH_H) * 0.5f, t, hv);
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button == 0 && hovered(mx, my, H)) {
            bool.toggle();
            return true;
        }
        return false;
    }
}
