package aquamarine.aquamarine2.client.gui.theme;

import aquamarine.aquamarine2.client.util.Color;

/**
 * A named palette + shading parameters used by the GUI and HUD.
 */
public class Theme {
    public final String id;
    public final String title;

    // Core palette
    public final Color bg;          // panel base
    public final Color bgHeader;    // header tint (slightly darker)
    public final Color border;
    public final Color text;
    public final Color textSecondary;
    public final Color accent;      // waves + highlights
    public final Color accent2;     // secondary accent for gradients/waves
    public final Color enabled;     // module enabled state
    public final Color checkbox;    // toggle knob track
    public final Color slider;

    // Panel shading
    public float bgAlpha = 190;
    public float bgHeaderAlpha = 210;
    public float borderAlpha = 90;
    public float radius = 10;

    // Waves
    public int waveCount = 3;
    public float waveSpeed = 1.0f;
    public float waveAmplitude = 0.30f;
    public float waveAlpha = 0.55f;

    // Shadow
    public boolean shadowEnabled = true;
    public float shadowAlpha = 150;
    public float shadowSigma = 10;
    public float shadowOffsetX = 0;
    public float shadowOffsetY = 6;

    // Accent glow on interactive controls
    public boolean glowEnabled = true;
    public float glowIntensity = 1.0f;

    public Theme(String id, String title,
                 Color bg, Color bgHeader, Color border,
                 Color text, Color textSecondary,
                 Color accent, Color accent2,
                 Color enabled, Color checkbox, Color slider) {
        this.id = id;
        this.title = title;
        this.bg = bg;
        this.bgHeader = bgHeader;
        this.border = border;
        this.text = text;
        this.textSecondary = textSecondary;
        this.accent = accent;
        this.accent2 = accent2;
        this.enabled = enabled;
        this.checkbox = checkbox;
        this.slider = slider;
    }

    /** Builder-style copy for presets that tweak shading parameters. */
    public Theme shade(float bgAlpha, float bgHeaderAlpha, float borderAlpha, float radius) {
        this.bgAlpha = bgAlpha;
        this.bgHeaderAlpha = bgHeaderAlpha;
        this.borderAlpha = borderAlpha;
        this.radius = radius;
        return this;
    }

    public Theme waves(int count, float speed, float amplitude, float alpha) {
        this.waveCount = count;
        this.waveSpeed = speed;
        this.waveAmplitude = amplitude;
        this.waveAlpha = alpha;
        return this;
    }

    public Theme shadow(boolean enabled, float alpha, float sigma, float offsetX, float offsetY) {
        this.shadowEnabled = enabled;
        this.shadowAlpha = alpha;
        this.shadowSigma = sigma;
        this.shadowOffsetX = offsetX;
        this.shadowOffsetY = offsetY;
        return this;
    }

    public Theme glow(boolean enabled, float intensity) {
        this.glowEnabled = enabled;
        this.glowIntensity = intensity;
        return this;
    }

    public Theme copy(String id, String title) {
        Theme t = new Theme(id, title,
            bg.copy(), bgHeader.copy(), border.copy(),
            text.copy(), textSecondary.copy(),
            accent.copy(), accent2.copy(),
            enabled.copy(), checkbox.copy(), slider.copy());
        t.shade(bgAlpha, bgHeaderAlpha, borderAlpha, radius);
        t.waves(waveCount, waveSpeed, waveAmplitude, waveAlpha);
        t.shadow(shadowEnabled, shadowAlpha, shadowSigma, shadowOffsetX, shadowOffsetY);
        t.glow(glowEnabled, glowIntensity);
        return t;
    }
}
