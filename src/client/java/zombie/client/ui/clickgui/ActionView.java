package zombie.client.ui.clickgui;

import zombie.client.module.setting.ActionSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;

/** A button setting: runs its action on click (opens an editor and the like). */
final class ActionView extends SettingView {
    private static final float H = 22f;
    private final ActionSetting action;
    private final Anim hover = new Anim(0f, 16f);

    ActionView(ActionSetting setting) {
        super(setting);
        this.action = setting;
    }

    @Override
    float height(float width, float dt) {
        return H;
    }

    @Override
    void render(Canvas c, float mx, float my, float dt) {
        float hv = hover.update(dt, hovered(mx, my, H) ? 1f : 0f);
        String text = action.isBusy() ? action.busyText() : action.label();
        Widgets.button(c, text, x, y + 1f, w, H - 2f, false, hv);
        if (action.isBusy()) {
            double p = action.progress();
            if (p >= 0.0) {
                // Determinate busy fill: accent grows left to right under the label.
                float fw = w * (float) Math.min(1.0, p);
                c.pushClip(x, y + 1f, fw, H - 2f);
                c.rect(x, y + 1f, w, H - 2f, 8f, Theme.accent);
                c.textCentered(Fonts.TEXT_BOLD, text, x + w * 0.5f, y + H * 0.5f, Widgets.LABEL, Theme.ON_ACCENT);
                c.popClip();
            }
        }
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button == 0 && hovered(mx, my, H) && !action.isBusy()) {
            action.run();
            return true;
        }
        return false;
    }
}
