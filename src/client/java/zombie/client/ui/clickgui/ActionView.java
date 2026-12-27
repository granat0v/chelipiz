package zombie.client.ui.clickgui;

import zombie.client.module.setting.ActionSetting;
import zombie.client.render.Canvas;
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
