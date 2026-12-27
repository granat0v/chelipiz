package zombie.client.ui.clickgui;

import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.FadeText;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;

final class NumberView extends SettingView {
    private static final float H = 32f;
    private static final float TRACK_Y = 23f;
    private static final float KNOB_R = 5.5f;

    private final NumberSetting number;
    private final FadeText fade = new FadeText();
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
        c.text(Fonts.TEXT, number.label(), x, labelY, Widgets.LABEL, Theme.TEXT_DIM);
        float right = x + w;
        if (!number.suffix().isEmpty()) {
            right -= c.textRight(Fonts.TEXT, number.suffix(), right, labelY, Widgets.LABEL, Theme.TEXT_FAINT);
        }
        fade.drawRight(c, Fonts.TEXT_BOLD, number.format(), right, labelY, Widgets.LABEL, Theme.TEXT, dt);

        float trackY = y + TRACK_Y;
        float knobX = x + Math.max(KNOB_R, Math.min(w - KNOB_R, w * p));
        float trackL = x + KNOB_R;
        float trackR = x + w - KNOB_R;
        // inactive track
        c.rect(trackL, trackY - 1.5f, Math.max(0f, trackR - trackL), 3f, 1.5f, Theme.CONTROL);
        // filled part up to the knob centre
        if (knobX > trackL) {
            c.rect(trackL, trackY - 1.5f, knobX - trackL, 3f, 1.5f, Theme.accent);
        }
        // round knob: accent disc with a quiet centre dot, grows a touch on hover/drag
        float r = KNOB_R + hv * 1.1f;
        c.circle(knobX, trackY, r + 1.5f, Colors.alpha(Theme.accent, 0.18f + hv * 0.12f));
        c.circle(knobX, trackY, r, Colors.lerp(Colors.alpha(Theme.accent, 0.92f), Theme.accent, hv));
        c.circle(knobX, trackY, Math.max(1.2f, r * 0.34f), Theme.ON_ACCENT);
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
