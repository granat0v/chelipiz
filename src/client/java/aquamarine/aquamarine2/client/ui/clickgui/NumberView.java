package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;

final class NumberView extends SettingView {
    private static final float H = 32f;
    private static final float TRACK_Y = 23f;

    private final NumberSetting number;
    private final Odometer odometer = new Odometer();
    private final Anim fill;
    private final Anim hover = new Anim(0f, 16f);
    private boolean dragging;

    NumberView(NumberSetting setting) {
        super(setting);
        this.number = setting;
        this.fill = new Anim(setting.progress(), 20f);
    }

    @Override
    float height(float width, float dt) {
        return H;
    }

    @Override
    void render(Canvas c, float mx, float my, float dt) {
        boolean over = Widgets.inside(mx, my, x - 4f, y + TRACK_Y - 8f, w + 8f, 16f);
        float hv = hover.update(dt, over || dragging ? 1f : 0f);
        float p = fill.update(dt, number.progress());

        float labelY = y + 9f;
        c.text(Fonts.TEXT, number.name(), x, labelY, Widgets.LABEL, Theme.TEXT_DIM);
        float right = x + w;
        if (!number.suffix().isEmpty()) {
            right -= c.textRight(Fonts.TEXT, number.suffix(), right, labelY, Widgets.LABEL, Theme.TEXT_FAINT);
        }
        odometer.draw(c, Fonts.TEXT_BOLD, number.format(), right, labelY, Widgets.LABEL, Theme.TEXT, dt);

        float trackY = y + TRACK_Y;
        c.rect(x, trackY - 2f, w, 4f, 2f, Theme.CONTROL);
        if (p > 0f) {
            c.rect(x, trackY - 2f, Math.max(4f, w * p), 4f, 2f, Theme.accent);
        }
        float knobX = x + Math.max(2f, Math.min(w - 2f, w * p));
        c.circle(knobX, trackY, 4.5f + hv * 1.2f, Colors.lerp(Colors.alpha(Theme.KNOB, 0.9f), Theme.KNOB, hv));
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (button == 0 && Widgets.inside(mx, my, x - 4f, y + TRACK_Y - 9f, w + 8f, 18f)) {
            dragging = true;
            apply(mx);
            return true;
        }
        return false;
    }

    @Override
    void mouseDragged(float mx, float my) {
        if (dragging) {
            apply(mx);
        }
    }

    @Override
    void mouseReleased() {
        dragging = false;
    }

    private void apply(float mx) {
        double t = Math.max(0.0, Math.min(1.0, (mx - x) / w));
        number.set(number.min() + (number.max() - number.min()) * t);
    }
}
