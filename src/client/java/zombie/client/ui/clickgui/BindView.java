package zombie.client.ui.clickgui;

import zombie.client.module.ModuleManager;
import zombie.client.module.impl.ClickGuiModule;
import zombie.client.module.setting.BindSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import org.lwjgl.glfw.GLFW;

final class BindView extends SettingView {
    private static final float H = 20f;
    private static final float PILL_H = 16f;

    private final BindSetting bind;
    private final Anim pillWidth = new Anim(-1f, 16f);
    private final Anim hover = new Anim(0f, 16f);
    private final Anim listen = new Anim(0f, 14f);
    private boolean listening;
    private float pillX;

    BindView(BindSetting setting) {
        super(setting);
        this.bind = setting;
    }

    boolean listening() {
        return listening;
    }

    @Override
    float height(float width, float dt) {
        return H;
    }

    @Override
    void render(Canvas c, float mx, float my, float dt) {
        String label = listening ? "Клавиша / мышь" : (bind.isBound() ? KeyNames.name(bind.key()) : "Не назначена");
        float target = Fonts.TEXT.width(label, Widgets.SMALL) + 16f;
        if (pillWidth.get() < 0f) {
            pillWidth.snap(target);
        }
        float pw = pillWidth.update(dt, target);
        pillX = x + w - pw;
        float py = y + (H - PILL_H) * 0.5f;
        float hv = hover.update(dt, Widgets.inside(mx, my, pillX, py, pw, PILL_H) ? 1f : 0f);
        float ls = listen.update(dt, listening ? 1f : 0f);

        c.text(Fonts.TEXT, bind.label(), x, y + H * 0.5f, Widgets.LABEL, Theme.TEXT_DIM);
        int idle = Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, hv);
        c.rect(pillX, py, pw, PILL_H, PILL_H * 0.5f, Colors.lerp(idle, Colors.withAlpha(Theme.accent, 0x2C), ls));
        int fg = Colors.lerp(bind.isBound() ? Theme.TEXT : Theme.TEXT_FAINT, Theme.accent, ls);
        c.pushClip(pillX, py, pw, PILL_H);
        c.textCentered(Fonts.TEXT, label, pillX + pw * 0.5f, py + PILL_H * 0.5f, Widgets.SMALL, fg);
        c.popClip();
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        boolean over = Widgets.inside(mx, my, pillX, y, x + w - pillX, H);
        if (listening) {
            listening = false;
            if (button >= 2 || (over && button >= 0)) {
                if (button == 0 && bind == ModuleManager.get(ClickGuiModule.class).bind()) {
                    // Prevent locking out clicks inside ClickGui
                    return true;
                }
                if (button <= GLFW.GLFW_MOUSE_BUTTON_LAST) {
                    bind.set(BindSetting.mouseCode(button));
                    ModuleManager.save();
                }
                return true;
            }
            return over;
        }
        if (over && (button == 0 || button == 1)) {
            listening = true;
            return true;
        }
        return false;
    }

    @Override
    boolean keyPressed(int key) {
        if (!listening) {
            return false;
        }
        listening = false;
        if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_BACKSPACE || key == GLFW.GLFW_KEY_DELETE) {
            bind.set(BindSetting.NONE);
        } else {
            bind.set(key);
        }
        ModuleManager.save();
        return true;
    }
}
