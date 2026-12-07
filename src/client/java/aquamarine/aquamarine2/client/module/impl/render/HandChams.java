package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.ui.Theme;

/**
 * Redraws the first-person hand with a shader: gradient with borders, glow, flame, liquid glass, shattered crystal,
 * a deep-space hologram or smoke. The work is done by
 * {@link aquamarine.aquamarine2.client.render.hand.HandChamsRenderer}; this class holds the settings and turns them into
 * shader parameters.
 */
public final class HandChams extends Module {
    public static final int GRADIENT = 0;
    public static final int GLOW = 1;
    public static final int FLAME = 2;
    public static final int GLASS = 3;
    public static final int CRYSTALS = 4;
    public static final int HOLOGRAM = 5;
    public static final int SMOKE = 6;

    private static HandChams instance;

    // ---- common
    private final ModeSetting mode = add(new ModeSetting("Mode", "Glow", "Gradient", "Glow", "Flame", "Glass",
            "Crystals", "Hologram", "Smoke")
            .describe("How the hand is redrawn"));
    private final ModeSetting target = add(new ModeSetting("Apply to", "Hand and items", "Hand and items",
            "Hand only", "Items only")
            .describe("Which part of the first-person view changes. The arm is only visible with an empty hand"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 100, 0, 100, 1).suffix("%")
            .describe("How visible the changed hand is. Lower lets the world show through"));
    private final NumberSetting speed = add(new NumberSetting("Speed", 1.0, 0.1, 3.0, 0.05).suffix("x")
            .describe("Speed of every animation"));
    private final ModeSetting colours = add(new ModeSetting("Colours", "Theme", "Theme", "Custom")
            .describe("Theme: the two accents of the theme. Custom: your own pair"));
    private final ColorSetting colour1 = add(new ColorSetting("Colour 1", 0xFF4FE3C1, false)
            .visibleWhen(() -> colours.is("Custom")));
    private final ColorSetting colour2 = add(new ColorSetting("Colour 2", 0xFF5B8CFF, false)
            .visibleWhen(() -> colours.is("Custom")));
    private final ModeSetting quality = add(new ModeSetting("Quality", "Medium", "Low", "Medium", "High")
            .describe("Resolution of the glow, flame and smoke buffers. Lower is faster"));

    // ---- gradient
    private final NumberSetting fill = add(new NumberSetting("Fill", 85, 0, 100, 1).suffix("%")
            .describe("How strongly the gradient covers the hand")
            .visibleWhen(() -> mode.is("Gradient")));
    private final NumberSetting outline = add(new NumberSetting("Outline", 2.0, 0.0, 6.0, 0.5).suffix("px")
            .describe("Width of the border around the hand. Faces get thin borders too")
            .visibleWhen(() -> mode.is("Gradient")));
    private final NumberSetting outlineGlow = add(new NumberSetting("Outline glow", 40, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Gradient")));
    private final NumberSetting texture = add(new NumberSetting("Texture", 60, 0, 100, 1).suffix("%")
            .describe("How much of the skin or item texture stays visible under the colour")
            .visibleWhen(() -> mode.is("Gradient")));
    private final NumberSetting gradientScale = add(new NumberSetting("Gradient scale", 1.0, 0.3, 3.0, 0.05)
            .visibleWhen(() -> mode.is("Gradient")));

    // ---- glow
    private final ModeSetting glowColour = add(new ModeSetting("Glow colour", "Colours", "Colours", "Item colour",
            "Custom")
            .describe("Colours: the pair above. Item colour: taken from the held item and the hand. "
                    + "Custom: a colour of your own")
            .visibleWhen(() -> mode.is("Glow")));
    private final ColorSetting glowCustom = add(new ColorSetting("Glow custom", 0xFF4FE3C1, false)
            .visibleWhen(() -> mode.is("Glow") && glowColour.is("Custom")));
    private final NumberSetting glowRadius = add(new NumberSetting("Glow radius", 6, 1, 10, 1)
            .visibleWhen(() -> mode.is("Glow")));
    private final NumberSetting glowIntensity = add(new NumberSetting("Glow intensity", 70, 0, 200, 1).suffix("%")
            .visibleWhen(() -> mode.is("Glow")));
    private final NumberSetting innerGlow = add(new NumberSetting("Inner glow", 50, 0, 100, 1).suffix("%")
            .describe("Light along the inner edges of the hand")
            .visibleWhen(() -> mode.is("Glow")));
    private final NumberSetting handTint = add(new NumberSetting("Hand fill", 45, 0, 100, 1).suffix("%")
            .describe("Brightness of the hand itself: from a dark core to a fully lit one. No texture is kept")
            .visibleWhen(() -> mode.is("Glow")));
    private final NumberSetting core = add(new NumberSetting("Bright core", 40, 0, 100, 1).suffix("%")
            .describe("A whiter, hotter line right at the edge")
            .visibleWhen(() -> mode.is("Glow")));
    private final BoolSetting pulse = add(new BoolSetting("Pulse", true)
            .describe("The glow slowly breathes")
            .visibleWhen(() -> mode.is("Glow")));

    // ---- flame
    private final ModeSetting flameColour = add(new ModeSetting("Flame colour", "Natural", "Natural", "Blue",
            "Soul", "Colours", "Item colour", "Custom")
            .describe("Colours: the pair above. Item colour: taken from the held item and the hand. "
                    + "Custom: a colour of your own")
            .visibleWhen(() -> mode.is("Flame")));
    private final ColorSetting flameCustom = add(new ColorSetting("Flame custom", 0xFFFF7A1A, false)
            .visibleWhen(() -> mode.is("Flame") && flameColour.is("Custom")));
    private final NumberSetting flameLength = add(new NumberSetting("Flame length", 55, 10, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Flame")));
    private final NumberSetting softness = add(new NumberSetting("Softness", 35, 0, 100, 1).suffix("%")
            .describe("How blurry and smooth the flames are")
            .visibleWhen(() -> mode.is("Flame")));
    private final NumberSetting turbulence = add(new NumberSetting("Turbulence", 55, 0, 100, 1).suffix("%")
            .describe("How much the flames swirl and flicker")
            .visibleWhen(() -> mode.is("Flame")));
    private final NumberSetting flameIntensity = add(new NumberSetting("Flame intensity", 90, 10, 200, 1)
            .suffix("%")
            .visibleWhen(() -> mode.is("Flame")));
    private final NumberSetting handHeat = add(new NumberSetting("Hand heat", 60, 0, 100, 1).suffix("%")
            .describe("How hot the hand glows: a smooth, untextured glowing body")
            .visibleWhen(() -> mode.is("Flame")));
    private final NumberSetting heatHaze = add(new NumberSetting("Heat haze", 50, 0, 100, 1).suffix("%")
            .describe("Hot air bends the world above the flames")
            .visibleWhen(() -> mode.is("Flame")));

    // ---- glass
    private final NumberSetting refraction = add(new NumberSetting("Refraction", 50, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Glass")));
    private final NumberSetting frosting = add(new NumberSetting("Frosting", 25, 0, 100, 1).suffix("%")
            .describe("Blur of the world seen through the glass")
            .visibleWhen(() -> mode.is("Glass")));
    private final NumberSetting dispersion = add(new NumberSetting("Dispersion", 35, 0, 100, 1).suffix("%")
            .describe("Rainbow edges where light splits in the glass")
            .visibleWhen(() -> mode.is("Glass")));
    private final NumberSetting reflections = add(new NumberSetting("Reflections", 60, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Glass")));
    private final NumberSetting liquid = add(new NumberSetting("Liquid motion", 50, 0, 100, 1).suffix("%")
            .describe("The surface ripples and flows like liquid")
            .visibleWhen(() -> mode.is("Glass")));
    private final NumberSetting tint = add(new NumberSetting("Tint", 20, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Glass")));

    // ---- crystals
    private final NumberSetting shardSize = add(new NumberSetting("Shard size", 1.0, 0.4, 2.5, 0.05)
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting cracks = add(new NumberSetting("Cracks", 70, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting crystalFrosting = add(new NumberSetting("Crystal frosting", 55, 0, 100, 1)
            .suffix("%")
            .describe("Matte, frosted shards")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting crystalRefraction = add(new NumberSetting("Crystal refraction", 45, 0, 100, 1)
            .suffix("%")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting metallic = add(new NumberSetting("Metallic", 25, 0, 100, 1).suffix("%")
            .describe("Reflections take the colour, like tinted metal")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting sparkle = add(new NumberSetting("Sparkle", 60, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting relief = add(new NumberSetting("Relief", 65, 0, 100, 1).suffix("%")
            .describe("How raised and three-dimensional the shards look")
            .visibleWhen(() -> mode.is("Crystals")));

    // ---- hologram
    private final NumberSetting depth = add(new NumberSetting("Depth", 60, 0, 100, 1).suffix("%")
            .describe("Parallax between the layers of space")
            .visibleWhen(() -> mode.is("Hologram")));
    private final NumberSetting stars = add(new NumberSetting("Stars", 60, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Hologram")));
    private final NumberSetting nebula = add(new NumberSetting("Nebula", 50, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Hologram")));
    private final NumberSetting rim = add(new NumberSetting("Rim light", 60, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Hologram")));
    private final NumberSetting scanlines = add(new NumberSetting("Scanlines", 25, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Hologram")));
    private final NumberSetting glitch = add(new NumberSetting("Glitch", 20, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Hologram")));

    // ---- smoke
    private final ModeSetting smokeColour = add(new ModeSetting("Smoke colour", "Natural", "Natural", "Colours")
            .visibleWhen(() -> mode.is("Smoke")));
    private final NumberSetting smokeDensity = add(new NumberSetting("Smoke density", 70, 10, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Smoke")));
    private final NumberSetting smokeLength = add(new NumberSetting("Smoke length", 55, 10, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Smoke")));
    private final NumberSetting smokeTurbulence = add(new NumberSetting("Smoke turbulence", 60, 0, 100, 1)
            .suffix("%")
            .visibleWhen(() -> mode.is("Smoke")));
    private final NumberSetting dissolve = add(new NumberSetting("Dissolve", 25, 0, 100, 1).suffix("%")
            .describe("The hand breaks up into smoke")
            .visibleWhen(() -> mode.is("Smoke")));
    private final NumberSetting smokyHand = add(new NumberSetting("Smoky hand", 45, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Smoke")));
    private final BoolSetting smokeRises = add(new BoolSetting("Rises from hand", true)
            .describe("On: smoke pours out of the hand and rises. Off: it only swirls over the hand")
            .visibleWhen(() -> mode.is("Smoke")));

    public HandChams() {
        super("HandChams", "Redraws your hand with a shader: gradient, glow, flame, glass, crystals, hologram or smoke",
                Category.VISUALS);
        instance = this;
    }

    public static HandChams active() {
        HandChams self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    @Override
    public String getSuffix() {
        return mode.get();
    }

    // ================================================================== values for the renderer

    public int mode() {
        return mode.index();
    }

    /** 0 hand and items, 1 hand only, 2 items only. */
    public int target() {
        return target.index();
    }

    public float opacity() {
        return opacity.getFloat() / 100f;
    }

    public float speed() {
        return speed.getFloat();
    }

    public int colourA() {
        if (mode() == GLOW && glowColour.is("Custom")) {
            return glowCustom.getArgb();
        }
        if (mode() == FLAME && flameColour.is("Custom")) {
            return flameCustom.getArgb();
        }
        return colours.is("Custom") ? colour1.getArgb() : Theme.accent;
    }

    public int colourB() {
        if (mode() == GLOW && glowColour.is("Custom")) {
            return lighter(glowCustom.getArgb(), 0.3f);
        }
        if (mode() == FLAME && flameColour.is("Custom")) {
            return lighter(flameCustom.getArgb(), 0.45f);
        }
        return colours.is("Custom") ? colour2.getArgb() : Theme.ACCENT_2;
    }

    /** Glow and flame can take their colour from the held item and the hand (averaged on the GPU). */
    public boolean itemColour() {
        return mode() == GLOW && glowColour.is("Item colour") || mode() == FLAME && flameColour.is("Item colour");
    }

    private static int lighter(int argb, float k) {
        int r = (argb >> 16) & 0xFF;
        int g = (argb >> 8) & 0xFF;
        int b = argb & 0xFF;
        r = Math.round(r + (255 - r) * k);
        g = Math.round(g + (255 - g) * k);
        b = Math.round(b + (255 - b) * k);
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    /** Divisor of the effect buffers. */
    public int divisor() {
        return quality.is("Low") ? 4 : quality.is("High") ? 2 : 3;
    }

    public boolean usesFluid() {
        int m = mode();
        return m == FLAME || m == SMOKE && smokeRises.isEnabled();
    }

    /** Kawase strength of the blurred coverage (glow) or the blurred world (glass, crystals); 0 when unused. */
    public int blurStrength() {
        return switch (mode()) {
            case GRADIENT, HOLOGRAM -> 4;
            case GLOW -> glowRadius.getInt();
            case GLASS -> 2 + Math.round(frosting.getFloat() / 100f * 6f);
            case CRYSTALS -> 3 + Math.round(crystalFrosting.getFloat() / 100f * 5f);
            default -> 0;
        };
    }

    public boolean blursWorld() {
        return mode() == GLASS || mode() == CRYSTALS;
    }

    /** Fluid parameters: rise (screen heights/s), life (s), turbulence, spread (texels), emission. */
    public float[] fluid() {
        if (mode() == FLAME) {
            float len = flameLength.getFloat() / 100f;
            return new float[]{0.32f + 0.55f * len, 0.12f + 0.55f * len, turbulence.getFloat() / 100f,
                    0.4f + 2.2f * softness.getFloat() / 100f, 1.0f};
        }
        float len = smokeLength.getFloat() / 100f;
        return new float[]{0.07f + 0.16f * len, 0.5f + 2.6f * len, smokeTurbulence.getFloat() / 100f,
                1.2f + 1.6f * len, 0.85f};
    }

    /** Mode parameters uP[0..7]; {@code outlineScale} converts pixels at 1080p to framebuffer pixels. */
    public void params(float[] p, float outlineScale) {
        java.util.Arrays.fill(p, 0f);
        switch (mode()) {
            case GRADIENT -> {
                p[0] = fill.getFloat() / 100f;
                p[1] = outline.getFloat() * outlineScale;
                p[2] = outlineGlow.getFloat() / 100f;
                p[3] = texture.getFloat() / 100f;
                p[4] = gradientScale.getFloat();
            }
            case GLOW -> {
                p[0] = glowRadius.getFloat();
                p[1] = glowIntensity.getFloat() / 100f;
                p[2] = innerGlow.getFloat() / 100f;
                p[3] = pulse.isEnabled() ? 1f : 0f;
                p[4] = handTint.getFloat() / 100f;
                p[5] = core.getFloat() / 100f;
            }
            case FLAME -> {
                p[0] = flameIntensity.getFloat() / 100f;
                p[1] = handHeat.getFloat() / 100f;
                p[2] = Math.min(3, flameColour.index());
                p[3] = softness.getFloat() / 100f;
                p[4] = heatHaze.getFloat() / 100f;
            }
            case GLASS -> {
                p[0] = refraction.getFloat() / 100f;
                p[1] = frosting.getFloat() / 100f;
                p[2] = dispersion.getFloat() / 100f;
                p[3] = reflections.getFloat() / 100f;
                p[4] = liquid.getFloat() / 100f;
                p[5] = tint.getFloat() / 100f;
            }
            case CRYSTALS -> {
                p[0] = shardSize.getFloat();
                p[1] = cracks.getFloat() / 100f;
                p[2] = crystalFrosting.getFloat() / 100f;
                p[3] = crystalRefraction.getFloat() / 100f;
                p[4] = metallic.getFloat() / 100f;
                p[5] = sparkle.getFloat() / 100f;
                p[6] = relief.getFloat() / 100f;
            }
            case HOLOGRAM -> {
                p[0] = depth.getFloat() / 100f;
                p[1] = stars.getFloat() / 100f;
                p[2] = nebula.getFloat() / 100f;
                p[3] = rim.getFloat() / 100f;
                p[4] = scanlines.getFloat() / 100f;
                p[5] = glitch.getFloat() / 100f;
            }
            default -> {
                p[0] = smokeDensity.getFloat() / 100f;
                p[1] = dissolve.getFloat() / 100f;
                p[2] = 0.8f;
                p[3] = smokeColour.index();
                p[4] = smokyHand.getFloat() / 100f;
                p[5] = smokeRises.isEnabled() ? 1f : 0f;
            }
        }
    }
}
