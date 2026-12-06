package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.util.Locale;

/** Color row with a swatch; clicking it unfolds a saturation/value field with hue and alpha bars. */
final class ColorView extends SettingView {
    private static final float ROW = 20f;
    private static final float SV_H = 72f;
    private static final float BAR_H = 8f;
    private static final float GAP = 8f;
    /** Swatches are small rounded squares, so they never read as switches. */
    private static final float SWATCH_R = 3.5f;

    private static final int NONE = 0;
    private static final int SV = 1;
    private static final int HUE = 2;
    private static final int ALPHA = 3;

    private final ColorSetting color;
    private final Anim open = new Anim(0f, 13f);
    private final Anim hover = new Anim(0f, 16f);
    private boolean expanded;
    private int dragging = NONE;
    private float hue;
    private float sat;
    private float val;
    private float alpha;
    private int synced;

    ColorView(ColorSetting setting) {
        super(setting);
        this.color = setting;
        sync();
    }

    private void sync() {
        int argb = color.argb();
        float[] hsv = Colors.toHsv(argb);
        if (hsv[1] > 0f && hsv[2] > 0f) {
            hue = hsv[0];
        }
        sat = hsv[1];
        val = hsv[2];
        alpha = ((argb >>> 24) & 0xFF) / 255f;
        synced = argb;
    }

    private float pickerHeight() {
        float h = GAP + SV_H + GAP + BAR_H;
        if (color.hasAlpha()) {
            h += GAP + BAR_H;
        }
        return h + 4f;
    }

    @Override
    float height(float width, float dt) {
        float t = Easing.inOutCubic(open.update(dt, expanded ? 1f : 0f));
        return ROW + pickerHeight() * t;
    }

    @Override
    void render(Canvas c, float mx, float my, float dt) {
        if (color.argb() != synced) {
            sync();
        }
        int argb = color.argb();
        float t = open.get();
        float swatchW = 22f;
        float swatchH = 12f;
        float sx = x + w - swatchW;
        float sy = y + (ROW - swatchH) * 0.5f;
        float hv = hover.update(dt, Widgets.inside(mx, my, x, y, w, ROW) ? 1f : 0f);

        c.text(Fonts.TEXT, color.name(), x, y + ROW * 0.5f, Widgets.LABEL, Theme.TEXT_DIM);
        String hex = String.format(Locale.ROOT, "%06X", argb & 0xFFFFFF);
        if (color.hasAlpha() && (argb >>> 24) != 0xFF) {
            hex += String.format(Locale.ROOT, " %d%%", Math.round(alpha * 100f));
        }
        c.textRight(Fonts.TEXT, hex, sx - 7f, y + ROW * 0.5f, Widgets.SMALL, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, Math.max(hv, t)));
        // translucent colors: the right half shows the real alpha over a well, the left half the pure hue
        boolean translucent = (argb >>> 24) != 0xFF;
        if (translucent) {
            c.rect(sx, sy, swatchW, swatchH, SWATCH_R, Theme.WELL);
            c.rect(sx, sy, swatchW, swatchH, SWATCH_R, argb);
            c.pushClip(sx, sy, swatchW * 0.5f, swatchH);
        }
        c.rect(sx, sy, swatchW, swatchH, SWATCH_R, Colors.withAlpha(argb, 0xFF));
        if (translucent) {
            c.popClip();
        }
        c.stroke(Shape.rect(sx, sy, swatchW, swatchH, SWATCH_R), 1f, Theme.HAIRLINE);

        if (t <= 0.001f) {
            return;
        }
        float visible = (height(w, 0f) - ROW);
        c.pushClip(x - 6f, y + ROW, w + 12f, visible);
        c.pushAlpha(Easing.clamp01(t * 1.4f - 0.2f));

        float top = y + ROW + GAP;
        Shape field = Shape.rect(x, top, w, SV_H, 7f);
        c.saturationValueField(field, Colors.hsv(hue, 1f, 1f));
        float kx = x + sat * w;
        float ky = top + (1f - val) * SV_H;
        c.circle(kx, ky, 5f, Theme.KNOB);
        c.circle(kx, ky, 3.6f, Colors.hsv(hue, sat, val));

        float hueY = top + SV_H + GAP;
        c.hueBar(Shape.rect(x, hueY, w, BAR_H, BAR_H * 0.5f));
        knob(c, barX(hue), hueY + BAR_H * 0.5f, Colors.hsv(hue, 1f, 1f));

        if (color.hasAlpha()) {
            float alphaY = hueY + BAR_H + GAP;
            int rgb = Colors.hsv(hue, sat, val) & 0xFFFFFF;
            c.alphaBar(Shape.rect(x, alphaY, w, BAR_H, BAR_H * 0.5f), rgb, 4f);
            knob(c, barX(alpha), alphaY + BAR_H * 0.5f, Colors.withAlpha(rgb, 0xFF));
        }
        c.popAlpha();
        c.popClip();
    }

    /** Thumb travel stays inside the rounded bar caps so the knob never sticks out at 0 or 1. */
    private float barX(float value) {
        float r = BAR_H * 0.5f;
        return x + r + value * (w - 2f * r);
    }

    private float barValue(float mx) {
        float r = BAR_H * 0.5f;
        return Easing.clamp01((mx - x - r) / (w - 2f * r));
    }

    private static void knob(Canvas c, float cx, float cy, int fill) {
        c.circle(cx, cy, 5.5f, Theme.KNOB);
        c.circle(cx, cy, 4f, fill);
    }

    @Override
    boolean mouseClicked(float mx, float my, int button) {
        if (Widgets.inside(mx, my, x, y, w, ROW)) {
            if (button == 0) {
                expanded = !expanded;
            } else if (button == 1) {
                color.reset();
            }
            return true;
        }
        if (!expanded || open.get() < 0.9f || button != 0) {
            return false;
        }
        float top = y + ROW + GAP;
        float hueY = top + SV_H + GAP;
        float alphaY = hueY + BAR_H + GAP;
        if (Widgets.inside(mx, my, x - 3f, top - 3f, w + 6f, SV_H + 6f)) {
            dragging = SV;
        } else if (Widgets.inside(mx, my, x - 4f, hueY - 4f, w + 8f, BAR_H + 8f)) {
            dragging = HUE;
        } else if (color.hasAlpha() && Widgets.inside(mx, my, x - 4f, alphaY - 4f, w + 8f, BAR_H + 8f)) {
            dragging = ALPHA;
        } else {
            return false;
        }
        mouseDragged(mx, my);
        return true;
    }

    @Override
    void mouseDragged(float mx, float my) {
        if (dragging == NONE) {
            return;
        }
        float px = Easing.clamp01((mx - x) / w);
        float top = y + ROW + GAP;
        switch (dragging) {
            case SV -> {
                sat = px;
                val = 1f - Easing.clamp01((my - top) / SV_H);
            }
            case HUE -> hue = Math.min(barValue(mx), 0.9999f);
            case ALPHA -> alpha = barValue(mx);
            default -> {
            }
        }
        int a = color.hasAlpha() ? Math.round(alpha * 255f) : 0xFF;
        int argb = (a << 24) | (Colors.hsv(hue, sat, val) & 0xFFFFFF);
        color.set(argb);
        synced = argb;
    }

    @Override
    void mouseReleased() {
        dragging = NONE;
    }
}
