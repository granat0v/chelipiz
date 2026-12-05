package aquamarine.aquamarine2.client.ui.clickgui.components;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.settings.ModeSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;

public final class ModeComponent implements Component {

    private final ModeSetting setting;
    private final Anim hoverAnim = new Anim(0f);

    public ModeComponent(ModeSetting setting) {
        this.setting = setting;
    }

    @Override
    public float height() {
        return 24f * Aquamarine.get().themes().settings().fontScale;
    }

    @Override
    public void render(float x, float y, float w, double mx, double my, float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;
        float h = height();

        p.draw(setting.name, x, y + (h - p.height(0.86f * fs)) * 0.5f, 0.86f * fs, Color.mulAlpha(t.text2, alpha));

        String modeText = setting.get();
        float pillW = Math.max(54f * fs, s.width(modeText, 0.84f * fs) + 18f * fs);
        float pillH = 16.5f * fs;
        float px = x + w - pillW;
        float py = y + (h - pillH) * 0.5f;

        boolean hov = Maths.inBounds(mx, my, px, py, pillW, pillH);
        hoverAnim.setTarget(hov ? 1f : 0f);
        float hv = hoverAnim.update(ts.animSpeed * 1.4f);

        int bg = Color.lerp(t.surface, Color.withAlpha(tm.accent(), 52), hv);
        int border = Color.lerp(t.border, Color.withAlpha(tm.accent(), 165), hv);
        if (ts.glow && hv > 0.03f) {
            Renderer.glow(px, py, pillW, pillH, 5f, ts.glowRadius * 0.45f,
                          Color.mulAlpha(tm.accent(), 0.25f * hv * alpha));
        }
        Renderer.roundRectBorder(px, py, pillW, pillH, 5f,
                                 Color.mulAlpha(bg, alpha), 1f, Color.mulAlpha(border, alpha));
        s.drawCentered(modeText, px + pillW * 0.5f, py + (pillH - s.height(0.84f * fs)) * 0.5f,
                       0.84f * fs, Color.mulAlpha(tm.accent(), alpha));
    }

    @Override
    public boolean mouseClicked(float x, float y, float w, double mx, double my, int button) {
        if (Maths.inBounds(mx, my, x, y, w, height()) && (button == 0 || button == 1)) {
            setting.cycle(button == 0 ? 1 : -1);
            Aquamarine.get().config().markDirty();
            return true;
        }
        return false;
    }
}
