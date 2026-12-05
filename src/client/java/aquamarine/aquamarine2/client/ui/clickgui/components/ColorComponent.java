package aquamarine.aquamarine2.client.ui.clickgui.components;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.settings.ColorSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.render.Shaders;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;

public final class ColorComponent implements Component {

    private final ColorSetting setting;
    private boolean expanded = false;
    private final Anim openAnim = new Anim(0f);

    private float hue;
    private float sat;
    private float bri;
    private float alp;

    private int dragTarget = 0; // 0=none, 1=sv, 2=hue, 3=alpha
    private float svX, svY, svW, svH;
    private float hueX, hueW;

    public ColorComponent(ColorSetting setting) {
        this.setting = setting;
        syncFromSetting();
    }

    private void syncFromSetting() {
        float[] hsb = Color.toHSB(setting.value);
        this.hue = hsb[0];
        this.sat = hsb[1];
        this.bri = hsb[2];
        this.alp = Color.af(setting.value);
    }

    private void applyToSetting() {
        int rgb = Color.hsb(hue, sat, bri);
        int a = setting.allowAlpha ? Math.round(alp * 255f) : 255;
        setting.value = Color.withAlpha(rgb, a);
        Aquamarine.get().config().markDirty();
    }

    @Override
    public float height() {
        float fs = Aquamarine.get().themes().settings().fontScale;
        openAnim.setTarget(expanded ? 1f : 0f);
        float extra = (setting.allowAlpha ? 84f : 72f) * fs * openAnim.value();
        return 22f * fs + extra;
    }

    @Override
    public void render(float x, float y, float w, double mx, double my, float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        float fs = ts.fontScale;

        openAnim.setTarget(expanded ? 1f : 0f);
        float open = openAnim.update(ts.animSpeed * 1.3f);

        float rowH = 22f * fs;
        p.draw(setting.name, x, y + (rowH - p.height(0.86f * fs)) * 0.5f, 0.86f * fs, Color.mulAlpha(t.text2, alpha));

        float swW = 24f * fs, swH = 13f * fs;
        float swX = x + w - swW;
        float swY = y + (rowH - swH) * 0.5f;
        Renderer.roundRectBorder(swX, swY, swW, swH, 4f,
                                 Color.mulAlpha(setting.value, alpha), 1f, Color.mulAlpha(t.border, alpha));

        if (open > 0.02f) {
            float pickH = (setting.allowAlpha ? 80f : 68f) * fs;
            Renderer.pushScissor(x - 2f, y + rowH, w + 4f, pickH * open);

            svX = x;
            svY = y + rowH + 3f * fs;
            svW = w;
            svH = 46f * fs;
            hueX = x;
            hueW = w;

            if (dragTarget != 0) updateDrag(mx, my);

            int pureHue = Color.mulAlpha(Color.hsb(hue, 1f, 1f), alpha * open);
            int white = Color.mulAlpha(0xFFFFFFFF, alpha * open);
            int black = Color.mulAlpha(0xFF000000, alpha * open);
            int transBlack = Color.rgba(0, 0, 0, 0);

            Renderer.quad(svX, svY, svW, svH, white, pureHue, pureHue, white);
            Renderer.flush(Shaders.solid());
            Renderer.quad(svX, svY, svW, svH, transBlack, transBlack, black, black);
            Renderer.flush(Shaders.solid());
            Renderer.roundRectBorder(svX, svY, svW, svH, 3f, 0, 1f, Color.mulAlpha(t.border, alpha * open));

            float cx = svX + sat * svW;
            float cy = svY + (1f - bri) * svH;
            Renderer.circleBorder(cx, cy, 3.4f, Color.mulAlpha(setting.value, alpha * open), 1.2f, white);

            float hy = svY + svH + 6f * fs;
            float hh = 6f * fs;
            int segs = 6;
            float segW = hueW / segs;
            for (int i = 0; i < segs; i++) {
                int c0 = Color.mulAlpha(Color.hsb(i / (float) segs, 1f, 1f), alpha * open);
                int c1 = Color.mulAlpha(Color.hsb((i + 1) / (float) segs, 1f, 1f), alpha * open);
                Renderer.quad(hueX + i * segW, hy, segW + 0.5f, hh, c0, c1, c1, c0);
            }
            Renderer.flush(Shaders.solid());
            Renderer.circleBorder(hueX + hue * hueW, hy + hh * 0.5f, 4f,
                                  Color.mulAlpha(Color.hsb(hue, 1f, 1f), alpha * open), 1.1f, white);

            if (setting.allowAlpha) {
                float ay = hy + hh + 6f * fs;
                int leftA = Color.withAlpha(setting.value, 0);
                int rightA = Color.mulAlpha(Color.withAlpha(setting.value, 255), alpha * open);
                Renderer.quad(hueX, ay, hueW, hh, leftA, rightA, rightA, leftA);
                Renderer.flush(Shaders.solid());
                Renderer.circleBorder(hueX + alp * hueW, ay + hh * 0.5f, 4f, rightA, 1.1f, white);
            }

            Renderer.popScissor();
        }
    }

    private void updateDrag(double mx, double my) {
        if (dragTarget == 1) {
            sat = Maths.clamp((float) ((mx - svX) / Math.max(1f, svW)), 0f, 1f);
            bri = 1f - Maths.clamp((float) ((my - svY) / Math.max(1f, svH)), 0f, 1f);
            applyToSetting();
        } else if (dragTarget == 2) {
            hue = Maths.clamp((float) ((mx - hueX) / Math.max(1f, hueW)), 0f, 1f);
            applyToSetting();
        } else if (dragTarget == 3) {
            alp = Maths.clamp((float) ((mx - hueX) / Math.max(1f, hueW)), 0f, 1f);
            applyToSetting();
        }
    }

    @Override
    public boolean mouseClicked(float x, float y, float w, double mx, double my, int button) {
        float fs = Aquamarine.get().themes().settings().fontScale;
        float rowH = 22f * fs;
        if (Maths.inBounds(mx, my, x, y, w, rowH)) {
            expanded = !expanded;
            if (expanded) syncFromSetting();
            return true;
        }
        if (expanded && button == 0) {
            if (Maths.inBounds(mx, my, svX, svY, svW, svH)) {
                dragTarget = 1;
                updateDrag(mx, my);
                return true;
            }
            float hy = svY + svH + 4f * fs;
            if (Maths.inBounds(mx, my, hueX, hy, hueW, 10f * fs)) {
                dragTarget = 2;
                updateDrag(mx, my);
                return true;
            }
            if (setting.allowAlpha) {
                float ay = hy + 12f * fs;
                if (Maths.inBounds(mx, my, hueX, ay, hueW, 10f * fs)) {
                    dragTarget = 3;
                    updateDrag(mx, my);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void mouseDragged(double mx, double my) {
        if (dragTarget != 0) updateDrag(mx, my);
    }

    @Override
    public void mouseReleased(double mx, double my, int button) {
        dragTarget = 0;
    }
}
