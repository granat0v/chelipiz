package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;

/**
 * Chams on players: other players (and yourself in third person, if wanted) are redrawn with a shader, also through
 * walls. Modes: glass, glow, crystals, and four more — galaxy, chrome, circuit and thermal. The work is done by
 * {@link aquamarine.aquamarine2.client.render.chams.PlayerChamsRenderer}; this class holds the settings and turns them into
 * shader parameters.
 */
public final class Chams extends Module {
    public static final int GLASS = 0;
    public static final int GLOW = 1;
    public static final int CRYSTALS = 2;
    public static final int GALAXY = 3;
    public static final int CHROME = 4;
    public static final int CIRCUIT = 5;
    public static final int THERMAL = 6;

    private static Chams instance;

    // ---- common
    private final ModeSetting mode = add(new ModeSetting("Mode", "Glow", "Glass", "Glow", "Crystals", "Galaxy",
            "Chrome", "Circuit", "Thermal")
            .describe("How players are redrawn"));
    private final BoolSetting self = add(new BoolSetting("Self in third person", false)
            .describe("Your own player in the third-person view gets the effect too"));
    private final BoolSetting crystals = add(new BoolSetting("End crystals", false)
            .describe("End crystals get the same effect — easy to spot in crystal PvP"));
    private final BoolSetting walls = add(new BoolSetting("Through walls", true)
            .describe("Players behind blocks show through them"));
    private final NumberSetting wallsOpacity = add(new NumberSetting("Walls opacity", 65, 5, 100, 1).suffix("%")
            .describe("How visible a player behind a wall is")
            .visibleWhen(walls::isEnabled));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 100, 0, 100, 1).suffix("%")
            .describe("How strongly the effect covers a visible player"));
    private final NumberSetting skin = add(new NumberSetting("Keep skin", 0, 0, 100, 1).suffix("%")
            .describe("How much of the skin, armour and items stays visible under the effect"));
    private final NumberSetting speed = add(new NumberSetting("Speed", 1.0, 0.1, 3.0, 0.05).suffix("x")
            .describe("Speed of every animation"));
    private final ModeSetting colours = add(new ModeSetting("Colours", "Theme", "Theme", "Custom")
            .describe("Theme: the two accents of the theme. Custom: your own pair"));
    private final ColorSetting colour1 = add(new ColorSetting("Colour 1", 0xFF4FE3C1, false)
            .visibleWhen(() -> colours.is("Custom")));
    private final ColorSetting colour2 = add(new ColorSetting("Colour 2", 0xFF5B8CFF, false)
            .visibleWhen(() -> colours.is("Custom")));
    private final NumberSetting outline = add(new NumberSetting("Outline", 1.5, 0.0, 5.0, 0.5).suffix("px")
            .describe("Width of the line around the player"));

    // ---- glass
    private final NumberSetting refraction = add(new NumberSetting("Refraction", 55, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Glass")));
    private final NumberSetting frost = add(new NumberSetting("Frost", 25, 0, 100, 1).suffix("%")
            .describe("Blurs what is seen through the glass")
            .visibleWhen(() -> mode.is("Glass")));
    private final NumberSetting tint = add(new NumberSetting("Tint", 30, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Glass")));

    // ---- glow
    private final NumberSetting glowRadius = add(new NumberSetting("Glow radius", 5, 1, 10, 1)
            .visibleWhen(() -> mode.is("Glow")));
    private final NumberSetting glowIntensity = add(new NumberSetting("Glow intensity", 90, 0, 200, 1).suffix("%")
            .visibleWhen(() -> mode.is("Glow")));
    private final BoolSetting glowFilled = add(new BoolSetting("Glow fill", true)
            .describe("On: the body is filled with light. Off: only the glow around the body, the player looks as usual")
            .visibleWhen(() -> mode.is("Glow")));
    private final NumberSetting glowFill = add(new NumberSetting("Body fill", 35, 0, 100, 1).suffix("%")
            .describe("How lit the body itself is")
            .visibleWhen(() -> mode.is("Glow") && glowFilled.isEnabled()));

    // ---- crystals
    private final NumberSetting shardSize = add(new NumberSetting("Shard size", 100, 30, 250, 5).suffix("%")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting sparkle = add(new NumberSetting("Sparkle", 60, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting relief = add(new NumberSetting("Relief", 70, 0, 100, 1).suffix("%")
            .describe("How raised and faceted the shards look")
            .visibleWhen(() -> mode.is("Crystals")));

    // ---- galaxy
    private final NumberSetting stars = add(new NumberSetting("Stars", 70, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Galaxy")));
    private final NumberSetting nebula = add(new NumberSetting("Nebula", 65, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Galaxy")));

    // ---- chrome
    private final NumberSetting shine = add(new NumberSetting("Shine", 70, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Chrome")));
    private final NumberSetting liquid = add(new NumberSetting("Liquid", 50, 0, 100, 1).suffix("%")
            .describe("Ripples flowing over the metal")
            .visibleWhen(() -> mode.is("Chrome")));

    // ---- circuit
    private final NumberSetting density = add(new NumberSetting("Density", 100, 40, 250, 5).suffix("%")
            .visibleWhen(() -> mode.is("Circuit")));
    private final NumberSetting pulses = add(new NumberSetting("Pulses", 60, 0, 100, 1).suffix("%")
            .describe("Light running along the traces")
            .visibleWhen(() -> mode.is("Circuit")));

    // ---- thermal
    private final ModeSetting palette = add(new ModeSetting("Palette", "Heat", "Heat", "Ice", "Toxic", "Colours")
            .visibleWhen(() -> mode.is("Thermal")));
    private final NumberSetting flicker = add(new NumberSetting("Flicker", 40, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Thermal")));

    public Chams() {
        super("Chams", "Players through walls with a shader: glass, glow, crystals, galaxy, chrome, circuit, thermal",
                Category.VISUALS);
        instance = this;
    }

    public static Chams active() {
        Chams c = instance;
        return c != null && c.isEnabled() ? c : null;
    }

    /** Whether the player with this entity id is redrawn. */
    public boolean applies(int entityId) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && entityId == mc.player.getId()) {
            return self.isEnabled();
        }
        return true;
    }

    public boolean endCrystals() {
        return crystals.isEnabled();
    }

    @Override
    public String getSuffix() {
        return mode.get();
    }

    // ================================================================== values for the renderer

    public int mode() {
        return mode.index();
    }

    public boolean throughWalls() {
        return walls.isEnabled();
    }

    public float wallsOpacity() {
        return walls.isEnabled() ? wallsOpacity.getFloat() / 100f : 0f;
    }

    public float opacity() {
        return opacity.getFloat() / 100f;
    }

    public float skin() {
        return skin.getFloat() / 100f;
    }

    public float speed() {
        return speed.getFloat();
    }

    public float outlinePx() {
        return outline.getFloat();
    }

    public int colourA() {
        return colours.is("Custom") ? colour1.getArgb() : Theme.accent;
    }

    public int colourB() {
        return colours.is("Custom") ? colour2.getArgb() : Theme.ACCENT_2;
    }

    /** Blur passes of the coverage mask (the glow around players). */
    public int maskBlur() {
        return mode() == GLOW ? Math.max(1, Math.min(8, glowRadius.getInt())) : 2;
    }

    /** Blur passes of the world (frosted glass, chrome reflections); 0 = none. */
    public int sceneBlur() {
        return switch (mode()) {
            case GLASS -> 1 + Math.round(frost.getFloat() / 100f * 5f);
            case CHROME, CRYSTALS -> 3;
            default -> 0;
        };
    }

    /** Mode parameters for the shader (uP[0..7]). */
    public void params(float[] p) {
        java.util.Arrays.fill(p, 0f);
        switch (mode()) {
            case GLASS -> {
                p[0] = refraction.getFloat() / 100f;
                p[1] = frost.getFloat() / 100f;
                p[2] = tint.getFloat() / 100f;
            }
            case GLOW -> {
                p[0] = glowRadius.getFloat() / 10f;
                p[1] = glowIntensity.getFloat() / 100f;
                p[2] = glowFill.getFloat() / 100f;
                p[3] = glowFilled.isEnabled() ? 0f : 1f;
            }
            case CRYSTALS -> {
                p[0] = shardSize.getFloat() / 100f;
                p[1] = sparkle.getFloat() / 100f;
                p[2] = relief.getFloat() / 100f;
            }
            case GALAXY -> {
                p[0] = stars.getFloat() / 100f;
                p[1] = nebula.getFloat() / 100f;
            }
            case CHROME -> {
                p[0] = shine.getFloat() / 100f;
                p[1] = liquid.getFloat() / 100f;
            }
            case CIRCUIT -> {
                p[0] = density.getFloat() / 100f;
                p[1] = pulses.getFloat() / 100f;
            }
            default -> {
                p[0] = palette.index();
                p[1] = flicker.getFloat() / 100f;
            }
        }
    }
}
