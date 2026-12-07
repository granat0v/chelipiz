package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.anim.Anim;

/**
 * Visual representation of one setting inside a module card.
 * Layout is done during rendering; input handlers use the rectangle of the last frame.
 */
abstract class SettingView {
    final Setting<?> setting;
    final Anim visibility;
    float x;
    float y;
    float w;

    SettingView(Setting<?> setting) {
        this.setting = setting;
        this.visibility = new Anim(setting.isVisible() ? 1f : 0f, 14f);
    }

    static SettingView of(Setting<?> setting) {
        if (setting instanceof BoolSetting s) {
            return new BoolView(s);
        }
        if (setting instanceof NumberSetting s) {
            return new NumberView(s);
        }
        if (setting instanceof ModeSetting s) {
            return new ChoiceView(s);
        }
        if (setting instanceof MultiSetting s) {
            return new ChoiceView(s);
        }
        if (setting instanceof ColorSetting s) {
            return new ColorView(s);
        }
        if (setting instanceof BindSetting s) {
            return new BindView(s);
        }
        if (setting instanceof aquamarine.aquamarine2.client.module.setting.ActionSetting s) {
            return new ActionView(s);
        }
        if (setting instanceof aquamarine.aquamarine2.client.module.setting.StringSetting s) {
            return new StringView(s);
        }
        throw new IllegalArgumentException("No view for " + setting.getClass().getSimpleName());
    }

    /** Full height for the given width, before the visibility animation is applied. */
    abstract float height(float width, float dt);

    abstract void render(Canvas c, float mx, float my, float dt);

    boolean mouseClicked(float mx, float my, int button) {
        return false;
    }

    void mouseDragged(float mx, float my) {
    }

    void mouseReleased() {
    }

    boolean keyPressed(int key) {
        return false;
    }

    boolean charTyped(String text) {
        return false;
    }

    /** True while this view takes every key press (binding a key, typing text). */
    boolean capturesKeys() {
        return false;
    }

    boolean hovered(float mx, float my, float h) {
        return Widgets.inside(mx, my, x, y, w, h);
    }
}
