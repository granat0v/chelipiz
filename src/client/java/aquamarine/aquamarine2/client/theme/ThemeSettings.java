package aquamarine.aquamarine2.client.theme;

public class ThemeSettings {
    // Backdrop & Panel Blur
    public boolean blur = true;
    public float blurRadius = 11f;
    public float blurOpacity = 0.92f;
    public boolean hudBlur = true;

    // Soft Shadow (SDF Gaussian-like box shadow)
    public boolean shadow = true;
    public float shadowRadius = 18f;
    public float shadowSpread = 1.0f;
    public float shadowOffsetX = 0f;
    public float shadowOffsetY = 5f;
    public float shadowOpacity = 0.46f;
    public boolean shadowAccentTint = false;

    // Button & Control Glow
    public boolean glow = true;
    public float glowRadius = 14f;
    public float glowIntensity = 0.55f;

    // Panel Neon Wave Shader (outline + interior harmonic ribbons, zero fill)
    public boolean neon = true;
    public boolean neonBorder = true;
    public float neonIntensity = 0.42f;
    public float neonSpeed = 1.05f;
    public int neonWaves = 3;

    // Panel Geometry, Header Tone & Typography
    public float cornerRadius = 10f;
    public float panelOpacity = 0.88f;
    public float headerContrast = 0.22f;
    public float fontScale = 1.0f;
    public float dockScale = 1.0f;

    // Motion & Window Layout
    public float animSpeed = 12f;
    public boolean smoothAnimations = true;
    public boolean autoCenterGui = true;
    public float guiWidth = 650f;
    public float guiHeight = 400f;
    public boolean toggleNotifications = true;

    // Live Colour Overrides (null = use active theme)
    public Integer customAccent = null;
    public Integer customWaveA = null;
    public Integer customWaveB = null;
}
