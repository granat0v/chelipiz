package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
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
        String label = listening ? "Нажмите клавишу" : (bind.isBound() ? KeyNames.name(bind.key()) : "Нет");
        float target = Fonts.TEXT.width(label, Widgets.SMALL) + 16f;
        if (pillWidth.get() < 0f) {
            pillWidth.snap(target);
        }
        float pw = pillWidth.update(dt, target);
        pillX = x + w - pw;
        float py = y + (H - PILL_H) * 0.5f;
        float hv = hover.update(dt, Widgets.inside(mx, my, pillX, py, pw, PILL_H) ? 1f : 0f);
        float ls = listen.update(dt, listening ? 1f : 0f);

        c.text(Fonts.TEXT, bind.name(), x, y + H * 0.5f, Widgets.LABEL, Theme.TEXT_DIM);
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
            return over;
        }
        if (over && button == 0) {
            listening = true;
            return true;
        }
        if (over && button == 1) {
            bind.set(-1);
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
        if (key == GLFW.GLFW_KEY_BACKSPACE || key == GLFW.GLFW_KEY_DELETE) {
            bind.set(-1);
        } else if (key != GLFW.GLFW_KEY_ESCAPE) {
            bind.set(key);
        }
        return true;
    }
}
