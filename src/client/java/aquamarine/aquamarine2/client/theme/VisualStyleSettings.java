package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.util.ColorUtil;
import aquamarine.aquamarine2.client.util.I18nClient;

/**
 * Rich visual, glass/blur, header neon wave, and analytical soft-shadow settings.
 */
public final class VisualStyleSettings {
    public enum ShadowTintMode {
        DEEP_BLACK("Глубокий чёрный", "Deep Black"),
        ACCENT_AMBIENT("Оттенок темы", "Theme Ambient"),
        CUSTOM("Свой цвет", "Custom Color");

        private final String ru;
        private final String en;

        ShadowTintMode(String ru, String en) {
            this.ru = ru;
            this.en = en;
        }

        public String label() {
            return I18nClient.tr(ru, en);
        }
    }

    // Frosted Glass & Blur
    public boolean blurEnabled = true;
    public float blurRadius = 11.0f;       // 1..24
    public float glassOpacity = 0.56f;     // 0.20..0.95 (no solid dark background, clean frosted glass)
    public float headerToneExtra = 0.18f;  // Slightly deeper toned header over panel body
    public float cornerRadius = 14.0f;     // 6..24
    public float borderOpacity = 0.11f;    // 0.03..0.30 (unslop hairline 6-12%)

    // Header Neon Wave Shader (unfilled ribbons)
    public boolean wavesEnabled = true;
    public float waveIntensity = 0.58f;    // 0.05..1.00 (rich but never eye-searing)
    public float waveSpeed = 0.85f;        // 0.0..2.5
    public int waveStrands = 4;            // 2..6
    public float waveHarmonics = 0.68f;    // 0.15..1.00
    public float waveShimmer = 0.52f;      // 0.0..1.00
    public boolean wavesOnCards = true;    // Subtle micro-waves on active module/HUD headers
    public boolean wavesOnHud = true;

    // Analytical Soft Shadow (fixed interior cutout + smooth erf falloff)
    public boolean shadowEnabled = true;
    public float shadowBlur = 20.0f;       // 2..48
    public float shadowSpread = 0.0f;      // -6..12
    public float shadowOpacity = 0.42f;    // 0.05..0.85
    public float shadowOffsetY = 5.0f;     // 0..18
    public ShadowTintMode shadowTintMode = ShadowTintMode.DEEP_BLACK;
    public int customShadowColor = ColorUtil.rgb(6, 10, 14);

    // Dock & Window Behavior
    public float dockGlowStrength = 0.72f; // 0.0..1.0 (glow on bottom circular icon buttons)
    public boolean autoCenterWindow = true;
    public float guiScale = 1.0f;          // 0.75..1.30

    public int resolveShadowColor(ClientTheme theme) {
        int baseRgb = switch (shadowTintMode) {
            case DEEP_BLACK -> ColorUtil.rgb(3, 5, 8);
            case ACCENT_AMBIENT -> ColorUtil.lerp(ColorUtil.rgb(4, 7, 11), theme.accent1(), 0.28f);
            case CUSTOM -> customShadowColor;
        };
        return ColorUtil.withAlphaF(baseRgb, shadowOpacity);
    }

    public void resetDefaults() {
        blurEnabled = true;
        blurRadius = 11.0f;
        glassOpacity = 0.56f;
        headerToneExtra = 0.18f;
        cornerRadius = 14.0f;
        borderOpacity = 0.11f;

        wavesEnabled = true;
        waveIntensity = 0.58f;
        waveSpeed = 0.85f;
        waveStrands = 4;
        waveHarmonics = 0.68f;
        waveShimmer = 0.52f;
        wavesOnCards = true;
        wavesOnHud = true;

        shadowEnabled = true;
        shadowBlur = 20.0f;
        shadowSpread = 0.0f;
        shadowOpacity = 0.42f;
        shadowOffsetY = 5.0f;
        shadowTintMode = ShadowTintMode.DEEP_BLACK;
        customShadowColor = ColorUtil.rgb(6, 10, 14);

        dockGlowStrength = 0.72f;
        autoCenterWindow = true;
        guiScale = 1.0f;
    }
}
