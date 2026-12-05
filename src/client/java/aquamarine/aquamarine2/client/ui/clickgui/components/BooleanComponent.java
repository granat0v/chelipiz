package aquamarine.aquamarine2.client.ui.clickgui.components;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;

public final class BooleanComponent implements Component {

    private final BooleanSetting setting;
    private final Anim anim;

    public BooleanComponent(BooleanSetting setting) {
        this.setting = setting;
        this.anim = new Anim(setting.value ? 1f : 0f);
    }

    @Override
    public float height() {
        return 22f * Aquamarine.get().themes().settings().fontScale;
    }

    @Override
    public void render(float x, float y, float w, double mx, double my, float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        float fs = ts.fontScale;
        float h = height();

        anim.setTarget(setting.value ? 1f : 0f);
        float k = anim.update(ts.animSpeed * 1.35f);

        boolean hov = Maths.inBounds(mx, my, x, y, w, h);
        int labelCol = Color.mulAlpha(hov ? t.text : Color.lerp(t.text2, t.text, k * 0.6f), alpha);
        p.draw(setting.name, x, y + (h - p.height(0.88f * fs)) * 0.5f, 0.88f * fs, labelCol);

        float sw = 28f * fs;
        float sh = 14f * fs;
        float sx = x + w - sw;
        float sy = y + (h - sh) * 0.5f;

        int trackOff = Color.withAlpha(t.surface, 210);
        int trackOn = Color.withAlpha(tm.accent(), 225);
        int track = Color.mulAlpha(Color.lerp(trackOff, trackOn, k), alpha);

        if (ts.glow && k > 0.02f) {
            Renderer.glow(sx, sy, sw, sh, sh * 0.5f, ts.glowRadius * 0.55f,
                          Color.mulAlpha(tm.accent(), 0.36f * ts.glowIntensity * k * alpha));
        }
        Renderer.roundRectBorder(sx, sy, sw, sh, sh * 0.5f, track, 1f, Color.mulAlpha(t.border, alpha));

        float knobR = sh * 0.5f - 2.2f * fs;
        float knobX = sx + sh * 0.5f + k * (sw - sh);
        float knobY = sy + sh * 0.5f;
        Renderer.circle(knobX, knobY, knobR, Color.mulAlpha(0xFFFFFFFF, alpha));
    }

    @Override
    public boolean mouseClicked(float x, float y, float w, double mx, double my, int button) {
        if (button == 0 && Maths.inBounds(mx, my, x, y, w, height())) {
            setting.toggle();
            Aquamarine.get().config().markDirty();
            return true;
        }
        return false;
    }
}
