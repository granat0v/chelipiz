package aquamarine.aquamarine2.client.ui.clickgui.components;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.settings.NumberSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;
import aquamarine.aquamarine2.client.util.RollingCounter;

public final class NumberComponent implements Component {

    private final NumberSetting setting;
    private final Anim fillAnim;
    private final RollingCounter valueCounter = new RollingCounter(5);
    private boolean dragging = false;
    private float lastTrackX = 0f, lastTrackW = 1f;

    public NumberComponent(NumberSetting setting) {
        this.setting = setting;
        float frac = (setting.value - setting.min) / Math.max(0.0001f, setting.max - setting.min);
        this.fillAnim = new Anim(Maths.clamp(frac, 0f, 1f));
    }

    @Override
    public float height() {
        return 30f * Aquamarine.get().themes().settings().fontScale;
    }

    @Override
    public void render(float x, float y, float w, double mx, double my, float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        lastTrackX = x;
        lastTrackW = Math.max(1f, w);

        if (dragging) {
            updateFromMouse(mx);
        }

        float frac = (setting.value - setting.min) / Math.max(0.0001f, setting.max - setting.min);
        fillAnim.setTarget(Maths.clamp(frac, 0f, 1f));
        float k = fillAnim.update(ts.animSpeed * 1.5f);

        p.draw(setting.name, x, y + 3f * fs, 0.86f * fs, Color.mulAlpha(t.text2, alpha));

        String valStr = setting.formatted();
        float vw = valueCounter.width(s, valStr, 0.86f * fs);
        valueCounter.draw(s, valStr, x + w - vw, y + 3f * fs, 0.86f * fs, Color.mulAlpha(tm.accent(), alpha), 16f);

        float trackY = y + 20.5f * fs;
        float trackH = 4.2f * fs;
        Renderer.roundRect(x, trackY, w, trackH, trackH * 0.5f, Color.mulAlpha(t.surface, alpha));

        float fillW = Math.max(trackH, w * k);
        if (k > 0.005f) {
            if (ts.glow) {
                Renderer.glow(x, trackY, fillW, trackH, trackH * 0.5f, ts.glowRadius * 0.45f,
                              Color.mulAlpha(tm.accent(), 0.30f * ts.glowIntensity * alpha));
            }
            Renderer.roundRect(x, trackY, fillW, trackH, trackH * 0.5f, Color.mulAlpha(tm.accent(), alpha));
        }

        float knobX = x + w * k;
        float knobY = trackY + trackH * 0.5f;
        float knobR = (dragging ? 4.8f : 4.0f) * fs;
        Renderer.circleBorder(knobX, knobY, knobR, Color.mulAlpha(0xFFFFFFFF, alpha),
                              1.2f, Color.mulAlpha(tm.accent(), alpha));
    }

    private void updateFromMouse(double mx) {
        float t = Maths.clamp((float) ((mx - lastTrackX) / lastTrackW), 0f, 1f);
        setting.setValue(setting.min + t * (setting.max - setting.min));
        Aquamarine.get().config().markDirty();
    }

    @Override
    public boolean mouseClicked(float x, float y, float w, double mx, double my, int button) {
        if (button == 0 && Maths.inBounds(mx, my, x, y, w, height())) {
            lastTrackX = x;
            lastTrackW = Math.max(1f, w);
            dragging = true;
            updateFromMouse(mx);
            return true;
        }
        return false;
    }

    @Override
    public void mouseDragged(double mx, double my) {
        if (dragging) updateFromMouse(mx);
    }

    @Override
    public void mouseReleased(double mx, double my, int button) {
        dragging = false;
    }
}
