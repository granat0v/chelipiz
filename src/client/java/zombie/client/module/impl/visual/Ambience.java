package zombie.client.module.impl.visual;

import net.minecraft.block.BlockState;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import org.joml.Vector4f;
import zombie.client.combat.TotemPops;
import zombie.client.module.impl.Optimazer;
import zombie.client.module.setting.*;
import zombie.client.render.fx.BloodFlowersPass;
import zombie.client.render.fx.FxEvents;
import zombie.client.render.fx.SnowSurfacePass;
import zombie.client.render.fx.Tubes;
import zombie.client.render.fx.WorldFx;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Unified atmosphere engine combining sky domes, night sky (stars/nebula/meteors),
 * depth-aware volumetric height fog, dynamic seasons (autumn falling/fallen leaves &amp; winter
 * procedural snow with true 3D footprints), 3D rain, dynamic wind, sky-to-ground branching
 * lightning, cinema color grading and event burst particles (formerly Particles, CustomFog &amp; NightSky).
 *
 * <p>Settings are organized into 6 clean groups rendered solely on the dedicated {@code AmbiencePage}
 * ClickGUI tab — zero duplicated sliders on the {@code VISUALS} module card.
 */
public final class Ambience extends VisualModule implements FxEvents.Listener {
    private static Ambience instance;

    /** Callback registered by {@code ClickGuiScreen} to jump directly to the Ambience dock tab. */
    public static Runnable openPageAction = () -> {
    };

    // Sky shader modes (must match ambience_sky.fsh)
    public static final int SKY_NONE = 0;
    public static final int SKY_BLACK_HOLE = 1;
    public static final int SKY_SANDSTORM = 2;
    public static final int SKY_BLIZZARD = 3;
    public static final int SKY_MORNING_DAWN = 4;
    public static final int SKY_AURORA = 5;
    public static final int SKY_BLOOD_ECLIPSE = 6;
    public static final int SKY_SAKURA_DAWN = 7;
    public static final int SKY_TOKYO_RAIN = 8;
    public static final int SKY_AMBER_SUNSET = 9;
    public static final int SKY_THUNDERSTORM = 11;
    public static final int SKY_GOLDEN_AUTUMN = 13;
    public static final int SKY_WINTER_FROST = 14;
    public static final int SKY_SYNTHWAVE = 15;
    public static final int SKY_TOXIC_HAZE = 16;
    public static final int SKY_EMERALD_MIST = 17;
    /** Bloody Sun: huge blood-red sun low over a crimson horizon. */
    public static final int SKY_BLOODY_SUN = 21;
    public static final int SKY_RADIANT_WHITE = 19;
    /** Unified realistic sky: one dome whose sun, colours, clouds, stars & moon all follow the time of day. */
    public static final int SKY_REALISTIC = 20;

    // Preset names (shared with AmbiencePage quick-picker tiles)
    public static final String[] PRESETS = {
            "Auto", "Black Hole", "Thunderstorm",
            "Morning Dawn", "Aurora Borealis", "Blood Eclipse", "Sakura Dawn",
            "Tokyo Rain", "Amber Sunset", "Golden Autumn",
            "Winter Frost", "Blizzard", "Sandstorm", "Synthwave Sunset",
            "Toxic Haze", "Emerald Mist", "Radiant White", "Bloody Sun",
            "Clear Night", "VHS 2004", "B&W Cinema"
    };

    // Atmospheric particle modes
    private static final int MODE_FIREFLIES = 0;
    private static final int MODE_PETALS = 1;
    private static final int MODE_SNOW = 2;
    private static final int MODE_EMBERS = 3;
    private static final int MODE_LEAVES = 4;
    private static final int MODE_DUST = 5;
    private static final int MODE_SPARKS = 6;
    private static final int MODE_UNDERWATER = 7;
    private static final int MODE_SANDSTORM = 8;
    private static final int MODE_BLIZZARD = 9;

    // Season IDs
    public static final int SEASON_OFF = 0;
    public static final int SEASON_SPRING = 1;
    public static final int SEASON_SUMMER = 2;
    public static final int SEASON_AUTUMN = 3;
    public static final int SEASON_WINTER = 4;
    public static final int SEASON_SAKURA = 5;
    public static final int SEASON_BLOOD_FLOWERS = 6;

    private static final int MAX_PARTICLES = 620;
    private static final int MAX_FALLEN_LEAVES = 160;
    private static final int MAX_EVENTS = 1400;

    private static final List<String> EVENT_TYPES = List.of(
            "Stars", "Hearts", "Sparks", "Orbs", "Snowflakes", "Embers",
            "Petals", "Shards", "Bubbles", "Crosses", "Spikes");

    private static final List<String> PRESET_SCOPES = List.of(
            "Sky", "Fog", "Season", "Weather", "Grading", "Particles");
    private static final String[] SKY_OVERRIDES = {
            "Preset", "Realistic Sky", "Black Hole", "Sandstorm", "Blizzard", "Morning Dawn", "Aurora Borealis",
            "Blood Eclipse", "Sakura Dawn", "Tokyo Rain", "Amber Sunset",
            "Thunderstorm", "Golden Autumn", "Winter Frost", "Synthwave Sunset",
            "Toxic Haze", "Emerald Mist", "Radiant White", "Bloody Sun"
    };

    // ------------------------------------------------------------------ card button (shown in VISUALS)
    private final ActionSetting openTab = add(new ActionSetting("Открыть вкладку Атмосферы",
            zombie.client.render.font.Icons.MOON,
            () -> openPageAction.run())
            .describe("Настройка пресетов, неба, тумана, сезонов, снега, дождя, молний и цветокора"));

    // ------------------------------------------------------------------ Group 0: Preset Control
    private final ModeSetting preset = add(new ModeSetting("Preset", "Auto", PRESETS)
            .describe("Auto adapts smoothly to biome, season, weather and time of day"));
    private final MultiSetting presetApplies = add(new MultiSetting("Preset applies", PRESET_SCOPES,
            "Sky", "Fog", "Season", "Weather", "Grading", "Particles")
            .describe("Choose which layers follow the selected preset; unchecked layers stay strictly manual"));
    private final BoolSetting hideVanillaClouds = add(new BoolSetting("Hide vanilla clouds", true)
            .describe("Hides vanilla Minecraft clouds while a procedural sky shader is active"));

    // ------------------------------------------------------------------ Group 1: Sky & Night Sky
    private final BoolSetting skyDome = add(new BoolSetting("Sky dome", true)
            .describe("Draws procedural 3D skies (Black Hole, Storm, Frost Halo, Aurora, etc.) behind terrain"));
    private final ModeSetting skyOverride = add(new ModeSetting("Sky shader", "Preset", SKY_OVERRIDES)
            .visibleWhen(skyDome::isEnabled)
            .describe("Pick any sky shader independently of the active preset"));
    private final NumberSetting skyOpacity = add(new NumberSetting("Sky opacity", 100, 0, 100, 5).suffix("%")
            .visibleWhen(skyDome::isEnabled));
    private final NumberSetting skyYaw = add(new NumberSetting("Sky yaw", 180, 0, 360, 5).suffix(" град")
            .visibleWhen(skyDome::isEnabled));
    // Sun glare (lens halo + anamorphic streak in post, forward-scatter halo in fog & sky)
    private final BoolSetting sunGlare = add(new BoolSetting("Sun glare", true)
            .visibleWhen(skyDome::isEnabled)
            .describe("Bright halo, anamorphic streak and ghost flare when you look toward the sun"));
    private final NumberSetting sunGlareStrength = add(new NumberSetting("Glare strength", 100, 0, 200, 5).suffix("%")
            .visibleWhen(() -> skyDome.isEnabled() && sunGlare.isEnabled()));
    // Former standalone Weather module, now living here: forced precipitation + own time of day.
    // In "Realistic Sky" the slider below drives the whole dome (sun path, dawn/day/dusk/night, moon & stars).
    private final ModeSetting weatherOverride = add(new ModeSetting("Weather", "Server",
            "Server", "Clear", "Rain", "Thunderstorm")
            .describe("Force clear skies, rain or a thunderstorm for this client only (server weather untouched)"));
    private final BoolSetting ownTime = add(new BoolSetting("Own time of day", false)
            .describe("Freeze the client clock at the slider below; the realistic sky, sun glare, fog and stars follow it"));
    private final NumberSetting ownTimeTicks = add(new NumberSetting("Time of day", 6000, 0, 24000, 100).suffix(" тик")
            .visibleWhen(ownTime::isEnabled)
            .describe("0 = dawn, 6000 = noon, 12000 = sunset, 18000 = midnight"));
    private final BoolSetting nightSky = add(new BoolSetting("Night sky", true)
            .describe("Twinkling 3D stars, nebula band and meteors when no opaque sky dome replaces the sky"));
    private final NumberSetting nsStars = add(new NumberSetting("Stars", 100, 0, 250, 5).suffix("%")
            .visibleWhen(nightSky::isEnabled));
    private final NumberSetting nsDensity = add(new NumberSetting("Star density", 65, 10, 100, 5).suffix("%")
            .visibleWhen(nightSky::isEnabled));
    private final BoolSetting nsTwinkle = add(new BoolSetting("Twinkle", true)
            .visibleWhen(nightSky::isEnabled));
    private final NumberSetting nsNebula = add(new NumberSetting("Nebula", 65, 0, 150, 5).suffix("%")
            .visibleWhen(nightSky::isEnabled));
    private final NumberSetting nsMeteors = add(new NumberSetting("Meteors", 5, 0, 20, 1).suffix("/min")
            .visibleWhen(nightSky::isEnabled));
    private final ModeSetting nsWhen = add(new ModeSetting("Stars when", "Night", "Night", "Always")
            .visibleWhen(nightSky::isEnabled));

    // ------------------------------------------------------------------ Group 2: Volumetric Fog
    private final BoolSetting fogEnabled = add(new BoolSetting("Atmosphere fog", true)
            .describe("Replaces old flat CustomFog with mood-synced vanilla fog & optional volumetric shader fog"));
    private final BoolSetting fogShader = add(new BoolSetting("Volumetric shader fog", true)
            .visibleWhen(fogEnabled::isEnabled)
            .describe("Height-based Beer-Lambert mist with drifting 3D fBM banks, Mie sun scatter and lightning glow"));
    private final ModeSetting fogStyle = add(new ModeSetting("Fog style", "Morning mist",
            "Morning mist", "Dense valley", "Autumn haze", "Swamp fog", "Silent Hill",
            "Atmospheric", "Golden hour", "Storm bank", "Night shroud", "Custom")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled())
            .describe("Built-in atmospheric fog presets; fine-tune every aspect with the sliders below"));
    private final ModeSetting fogQualityMode = add(new ModeSetting("Fog quality", "Auto",
            "Auto", "Performance", "Balanced", "Ultra")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled())
            .describe("Controls volumetric raymarch steps (half-res upsampled for maximum FPS)"));
    private final BoolSetting fogFollowGround = add(new BoolSetting("Follow ground", true)
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled())
            .describe("Anchors volumetric mist height to the terrain beneath you so it works at any altitude (flat world, valleys, mountains)"));
    private final NumberSetting fogHeight = add(new NumberSetting("Fog height", 70, -40, 220, 2).suffix(" Y")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled()));
    private final NumberSetting fogFalloff = add(new NumberSetting("Fog thickness", 22, 6, 90, 2).suffix(" бл")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled()));
    private final NumberSetting fogDensity = add(new NumberSetting("Fog density", 80, 0, 100, 5).suffix("%")
            .visibleWhen(fogEnabled::isEnabled));
    private final NumberSetting fogDistance = add(new NumberSetting("Fog distance", 60, 15, 100, 1).suffix("%")
            .visibleWhen(fogEnabled::isEnabled));
    private final NumberSetting fogSoftness = add(new NumberSetting("Fog softness", 48, 5, 100, 1).suffix("%")
            .visibleWhen(fogEnabled::isEnabled));
    private final NumberSetting fogContrast = add(new NumberSetting("Fog contrast", 65, 5, 150, 5).suffix("%")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled()));
    private final NumberSetting fogDrift = add(new NumberSetting("Fog drift", 80, 0, 100, 5).suffix("%")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled()));
    private final NumberSetting fogWindSpeed = add(new NumberSetting("Fog wind speed", 100, 0, 250, 10).suffix("%")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled()));
    private final NumberSetting fogRays = add(new NumberSetting("Fog scatter rays", 55, 0, 100, 5).suffix("%")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled()));
    private final NumberSetting fogSunWarmth = add(new NumberSetting("Fog sun warmth", 85, 0, 150, 5).suffix("%")
            .visibleWhen(() -> fogEnabled.isEnabled() && fogShader.isEnabled()));
    private final ModeSetting fogColorMode = add(new ModeSetting("Fog color mode", "Preset", "Preset", "Theme", "Custom")
            .visibleWhen(fogEnabled::isEnabled));
    private final ColorSetting fogCustomColor = add(new ColorSetting("Fog custom color", 0xFF93C5FD)
            .visibleWhen(() -> fogEnabled.isEnabled() && fogColorMode.is("Custom")));
    private final NumberSetting fogMix = add(new NumberSetting("Fog color mix", 65, 0, 100, 5).suffix("%")
            .visibleWhen(fogEnabled::isEnabled));

    // ------------------------------------------------------------------ Group 3: Seasons, Snow & Autumn
    private final ModeSetting season = add(new ModeSetting("Season", "Auto",
            "Off", "Auto", "Spring", "Summer", "Autumn", "Sakura", "Blood flowers", "Winter")
            .describe("Drives autumn foliage/ground colouring & curled leaves, sakura blossoms, blood spider lilies, winter snow & 3D prints"));
    private final BoolSetting seasonTint = add(new BoolSetting("Season foliage tint", true)
            .describe("Instantly recolours grass and tree canopies for Autumn (yellow/orange/red/dry) and Sakura (pink)"));
    private final NumberSetting seasonTintStrength = add(new NumberSetting("Tint strength", 85, 10, 100, 5).suffix("%")
            .visibleWhen(seasonTint::isEnabled));
    private final BoolSetting snowCover = add(new BoolSetting("Shader snow cover", true)
            .describe("Procedural wind-carved snow blanket with crystal glints on block tops (Winter/Blizzard/Frost)"));
    private final ModeSetting snowMode = add(new ModeSetting("Snow mode", "Season", "Season", "Always")
            .visibleWhen(snowCover::isEnabled)
            .describe("Season limits snow to winter/frost presets; Always lays snow everywhere"));
    private final NumberSetting snowAmount = add(new NumberSetting("Snow amount", 75, 0, 100, 5).suffix("%")
            .visibleWhen(snowCover::isEnabled));
    private final BoolSetting snowFootprints = add(new BoolSetting("3D snow footprints", true)
            .visibleWhen(snowCover::isEnabled)
            .describe("True parallax/normal-mapped 3D boot prints left by you and nearby entities on snow"));
    private final NumberSetting footprintDepth = add(new NumberSetting("Footprint depth", 1.0, 0.3, 1.8, 0.05).suffix("x")
            .visibleWhen(() -> snowCover.isEnabled() && snowFootprints.isEnabled()));
    private final NumberSetting footprintFade = add(new NumberSetting("Footprint fade", 22, 6, 60, 2).suffix(" s")
            .visibleWhen(() -> snowCover.isEnabled() && snowFootprints.isEnabled()));
    private final NumberSetting snowSparkle = add(new NumberSetting("Snow sparkle", 65, 0, 100, 5).suffix("%")
            .visibleWhen(snowCover::isEnabled));
    private final NumberSetting frostEdges = add(new NumberSetting("Frost edges", 70, 0, 100, 5).suffix("%")
            .visibleWhen(snowCover::isEnabled)
            .describe("Delicate hoarfrost, hanging icicle fringe and rim ice along shaded block edges in winter"));
    private final BoolSetting breathSteam = add(new BoolSetting("Breath steam", true)
            .visibleWhen(snowCover::isEnabled)
            .describe("Soft translucent puffs of frosty breath exhaled by you and nearby living entities in cold weather"));
    private final BoolSetting autumnLeaves = add(new BoolSetting("Autumn leaves", true)
            .describe("Tumbling 3D maple, oak & birch leaves plus wind-drifted piles on ground blocks"));
    private final ModeSetting leafMode = add(new ModeSetting("Leaf mode", "Season", "Season", "Always", "Sakura")
            .visibleWhen(autumnLeaves::isEnabled)
            .describe("Season spawns leaves/petals matching active season; Always autumn leaves; Sakura pink petals"));
    private final NumberSetting leafAmount = add(new NumberSetting("Leaf amount", 70, 10, 150, 5).suffix("%")
            .visibleWhen(autumnLeaves::isEnabled));
    private final BoolSetting fallenLeaves = add(new BoolSetting("Fallen ground leaves", true)
            .visibleWhen(autumnLeaves::isEnabled));

    // ------------------------------------------------------------------ Group 4: Rain, Wind & Lightning
    private final NumberSetting wind = add(new NumberSetting("Wind", 40, 0, 100, 5).suffix("%"));
    private final NumberSetting windDirection = add(new NumberSetting("Wind direction", 35, 0, 360, 5).suffix(" град")
            .describe("Compass direction for wind-driven rain, snow, fog, leaves and particles"));
    private final BoolSetting dynamicWind = add(new BoolSetting("Dynamic wind gusts", true)
            .describe("Gently oscillates wind gusts and direction around the chosen wind angle"));
    private final BoolSetting worldParticles = add(new BoolSetting("World particles", false));
    private final ModeSetting particleMode = add(new ModeSetting("Particle mode", "Fireflies",
            "Auto", "Fireflies", "Petals", "Snow", "Blizzard snow", "Sandstorm dust",
            "Embers & Ash", "Leaves", "Dust & Orbs", "Sparks")
            .visibleWhen(worldParticles::isEnabled));
    private final NumberSetting particleAmount = add(new NumberSetting("Particle amount", 80, 10, 150, 5).suffix("%")
            .visibleWhen(worldParticles::isEnabled));
    private final NumberSetting particleRadius = add(new NumberSetting("Particle radius", 19, 8, 32, 1).suffix(" бл")
            .visibleWhen(worldParticles::isEnabled));
    private final BoolSetting rain3d = add(new BoolSetting("3D rain", true)
            .describe("Refractive 3D raindrops & splashes replacing flat vanilla rain"));
    private final ModeSetting rainTrigger = add(new ModeSetting("Rain trigger", "Auto", "Auto", "Always")
            .visibleWhen(rain3d::isEnabled)
            .describe("Auto rains in storm presets and vanilla rain; Always keeps rain falling anywhere"));
    private final NumberSetting rainAmount = add(new NumberSetting("Rain amount", 65, 5, 100, 5).suffix("%")
            .visibleWhen(rain3d::isEnabled));
    private final NumberSetting dropLength = add(new NumberSetting("Drop length", 1.0, 0.4, 2.0, 0.05).suffix("x")
            .visibleWhen(rain3d::isEnabled));
    private final BoolSetting splashes = add(new BoolSetting("Splashes", true)
            .visibleWhen(rain3d::isEnabled));
    private final BoolSetting rainMist = add(new BoolSetting("Rain mist spray", true)
            .visibleWhen(rain3d::isEnabled)
            .describe("Fine ground spray that blooms where drops strike wet earth and puddles"));
    private final BoolSetting lightningEnabled = add(new BoolSetting("Lightning enabled", true)
            .describe("Enables sky-to-ground branching volumetric bolts and lightning sky flashes"));
    private final ModeSetting lightningMode = add(new ModeSetting("Lightning", "Storm",
            "Storm", "Often", "Constant")
            .visibleWhen(lightningEnabled::isEnabled)
            .describe("Sky-to-ground branching volumetric bolts with re-strike flashes & ground light pool"));
    private final NumberSetting lightningRate = add(new NumberSetting("Lightning rate", 60, 10, 150, 5).suffix("%")
            .visibleWhen(lightningEnabled::isEnabled));
    private final BoolSetting lightningFlash = add(new BoolSetting("Lightning flash", true)
            .visibleWhen(lightningEnabled::isEnabled)
            .describe("Illuminates clouds, volumetric fog, snow and world exposure during a strike"));
    private final NumberSetting boltThickness = add(new NumberSetting("Bolt thickness", 1.0, 0.4, 2.2, 0.05).suffix("x")
            .visibleWhen(lightningEnabled::isEnabled));

    // ------------------------------------------------------------------ Group 5: Cinema Grading
    private final BoolSetting postEnabled = add(new BoolSetting("Post processing", true)
            .describe("Master toggle for color grading, shafts, storm haze, vignette, grain, aberration and impact pulse"));
    private final NumberSetting intensity = add(new NumberSetting("Intensity", 100, 0, 150, 5).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final NumberSetting satShift = add(new NumberSetting("Saturation shift", 0, -100, 100, 5).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final NumberSetting contrastShift = add(new NumberSetting("Contrast shift", 0, -50, 50, 5).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final NumberSetting fadeAmount = add(new NumberSetting("Fade lift", 0, 0, 60, 2).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final BoolSetting lightShafts = add(new BoolSetting("Light shafts", true)
            .visibleWhen(postEnabled::isEnabled));
    private final NumberSetting shaftStrength = add(new NumberSetting("Shaft strength", 100, 0, 150, 5).suffix("%")
            .visibleWhen(() -> postEnabled.isEnabled() && lightShafts.isEnabled()));
    private final NumberSetting hazeStrength = add(new NumberSetting("Haze strength", 100, 0, 150, 5).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final NumberSetting vignette = add(new NumberSetting("Vignette", 28, 0, 100, 5).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final NumberSetting grain = add(new NumberSetting("Film grain", 10, 0, 100, 2).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final NumberSetting chromatic = add(new NumberSetting("Chromatic", 0, 0, 100, 5).suffix("%")
            .visibleWhen(postEnabled::isEnabled));
    private final BoolSetting impactPulse = add(new BoolSetting("Impact pulse", true)
            .visibleWhen(postEnabled::isEnabled));

    // ------------------------------------------------------------------ Group 6: Event Particles (migrated from Particles)
    private final BoolSetting eventParticles = add(new BoolSetting("Event particles", false)
            .describe("Bursts on hits, walking steps, jumps and totem pops (formerly standalone Particles module)"));
    private final MultiSetting eventTypes = add(new MultiSetting("Event types", EVENT_TYPES, "Stars", "Sparks")
            .visibleWhen(eventParticles::isEnabled));
    private final MultiSetting eventTriggers = add(new MultiSetting("Event triggers",
            List.of("Hits", "Walking", "Jumps"), "Hits")
            .visibleWhen(eventParticles::isEnabled));
    private final ModeSetting hitSource = add(new ModeSetting("Hit source", "My hits", "My hits", "Any damage")
            .visibleWhen(() -> eventParticles.isEnabled() && eventTriggers.isEnabled("Hits")));
    private final NumberSetting hitAmount = add(new NumberSetting("Hit amount", 14, 2, 40, 1)
            .visibleWhen(() -> eventParticles.isEnabled() && eventTriggers.isEnabled("Hits")));
    private final NumberSetting stepAmount = add(new NumberSetting("Step amount", 3, 1, 12, 1)
            .visibleWhen(() -> eventParticles.isEnabled() && eventTriggers.isEnabled("Walking")));
    private final NumberSetting jumpAmount = add(new NumberSetting("Jump amount", 16, 4, 40, 1)
            .visibleWhen(() -> eventParticles.isEnabled() && eventTriggers.isEnabled("Jumps")));
    private final NumberSetting eventSize = add(new NumberSetting("Event size", 0.22, 0.08, 0.6, 0.01).suffix(" bl")
            .visibleWhen(eventParticles::isEnabled));
    private final NumberSetting eventRandom = add(new NumberSetting("Randomness", 60, 0, 100, 5).suffix("%")
            .visibleWhen(eventParticles::isEnabled));
    private final NumberSetting eventSpeed = add(new NumberSetting("Event speed", 1.0, 0.3, 2.5, 0.05).suffix("x")
            .visibleWhen(eventParticles::isEnabled));
    private final NumberSetting eventLife = add(new NumberSetting("Event life", 1.4, 0.4, 4.0, 0.1).suffix(" s")
            .visibleWhen(eventParticles::isEnabled));
    private final BoolSetting eventGravity = add(new BoolSetting("Gravity", true)
            .visibleWhen(eventParticles::isEnabled));
    private final BoolSetting eventGlow = add(new BoolSetting("Glow", true)
            .visibleWhen(eventParticles::isEnabled));
    private final BoolSetting fromTotem = add(new BoolSetting("From totem", true)
            .describe("Replaces vanilla totem particles with green/gold glowing crosses and spikes"));

    // ------------------------------------------------------------------ Group 7: Wet World (merged from WetGround)
    private final BoolSetting wetEnabled = add(new BoolSetting("Wet world", true)
            .describe("Rain-soaked glossy blocks, screen-space puddle reflections, leaf drips and foot splashes"));
    private final ModeSetting wetMode = add(new ModeSetting("Wet weather", "After rain", "After rain", "Always")
            .visibleWhen(wetEnabled::isEnabled));
    private final NumberSetting wetLevel = add(new NumberSetting("Wetness", 80, 0, 100, 1).suffix("%")
            .visibleWhen(wetEnabled::isEnabled));
    private final NumberSetting wetSpread = add(new NumberSetting("Puddle spread", 48, 0, 100, 1).suffix("%")
            .visibleWhen(wetEnabled::isEnabled));
    private final ModeSetting wetSize = add(new ModeSetting("Puddle size", "Medium", "Small", "Medium", "Large")
            .visibleWhen(wetEnabled::isEnabled));
    private final BoolSetting wetWalls = add(new BoolSetting("Wet walls", true)
            .visibleWhen(wetEnabled::isEnabled));
    private final BoolSetting wetLeafDrips = add(new BoolSetting("Leaf drips", true)
            .visibleWhen(wetEnabled::isEnabled));
    private final BoolSetting wetPhysics = add(new BoolSetting("Water physics", true)
            .visibleWhen(wetEnabled::isEnabled));
    private final BoolSetting wetParticles = add(new BoolSetting("Splash particles", true)
            .visibleWhen(wetEnabled::isEnabled));
    private final BoolSetting walkSplash = add(new BoolSetting("Walk splashes", true)
            .visibleWhen(wetEnabled::isEnabled)
            .describe("Custom smooth droplets and expanding rings kicked up when walking through puddles (and fainter spray on wet ground)"));
    private final NumberSetting walkSplashStrength = add(new NumberSetting("Splash strength", 110, 20, 220, 5).suffix("%")
            .visibleWhen(() -> wetEnabled.isEnabled() && walkSplash.isEnabled()));
    private final BoolSetting wetSounds = add(new BoolSetting("Splash sounds", true)
            .visibleWhen(() -> wetEnabled.isEnabled() && wetPhysics.isEnabled()));
    private final BoolSetting wetOthers = add(new BoolSetting("Mobs and players", true)
            .visibleWhen(() -> wetEnabled.isEnabled() && wetPhysics.isEnabled()));
    private final ModeSetting wetQuality = add(new ModeSetting("Wet quality", "Medium", "Low", "Medium", "High", "Ultra")
            .visibleWhen(wetEnabled::isEnabled));
    private final ModeSetting wetReflections = add(new ModeSetting("Wet reflections", "Screen space",
            "Screen space", "Sky only", "Off")
            .visibleWhen(wetEnabled::isEnabled));
    private final NumberSetting wetRadius = add(new NumberSetting("Wet radius", 64, 32, 128, 16)
            .visibleWhen(wetEnabled::isEnabled));

    // ------------------------------------------------------------------ Group 8: Blood Flowers (Lycoris radiata)
    private final BoolSetting bloodFlowers = add(new BoolSetting("Blood flowers", true)
            .describe("Dense 3D Tokyo Ghoul spider lily meadow: porcelain-white buds sway and part underfoot, blooming vivid crimson behind you"));
    private final ModeSetting bloodMode = add(new ModeSetting("Flower mode", "Season", "Season", "Always")
            .visibleWhen(bloodFlowers::isEnabled)
            .describe("Season shows blood flowers in the Blood flowers season; Always keeps the meadow active anywhere"));
    private final NumberSetting bloodDensity = add(new NumberSetting("Flower density", 100, 40, 100, 5).suffix("%")
            .visibleWhen(bloodFlowers::isEnabled));
    private final NumberSetting bloodHeight = add(new NumberSetting("Flower height", 100, 60, 150, 5).suffix("%")
            .visibleWhen(bloodFlowers::isEnabled));
    private final NumberSetting bloodFade = add(new NumberSetting("Bloom fade", 28, 8, 90, 2).suffix(" s")
            .visibleWhen(bloodFlowers::isEnabled));
    private final NumberSetting bloodRadius = add(new NumberSetting("Bloom radius", 2.4, 1.0, 5.0, 0.2).suffix(" бл")
            .visibleWhen(bloodFlowers::isEnabled));
    private final NumberSetting bloodWind = add(new NumberSetting("Flower sway", 100, 0, 200, 10).suffix("%")
            .visibleWhen(bloodFlowers::isEnabled));
    private final BoolSetting bloodGround = add(new BoolSetting("Meadow cover", true)
            .visibleWhen(bloodFlowers::isEnabled)
            .describe("Thick porcelain-to-crimson lily undergrowth bed hiding bare grass and dirt across the meadow"));
    private final BoolSetting bloodPetals = add(new BoolSetting("Crimson petals", true)
            .visibleWhen(bloodFlowers::isEnabled)
            .describe("Soft drifting crimson and white spider-lily petals lifted from the wake as you walk"));

    // ------------------------------------------------------------------ Layer index constants (matches AmbiencePage left rail)
    public static final int LAYER_PRESET = 0;
    public static final int LAYER_SKY = 1;
    public static final int LAYER_STARS = 2;
    public static final int LAYER_FOG = 3;
    public static final int LAYER_SNOW = 4;
    public static final int LAYER_LEAVES = 5;
    public static final int LAYER_RAIN = 6;
    public static final int LAYER_WET = 7;
    public static final int LAYER_LIGHTNING = 8;
    public static final int LAYER_PARTICLES = 9;
    public static final int LAYER_GRADING = 10;
    public static final int LAYER_EVENTS = 11;
    public static final int LAYER_BLOOD = 12;

    // ------------------------------------------------------------------ Group accessors for AmbiencePage
    public Setting<?>[] presetSettings() {
        return new Setting<?>[]{presetApplies};
    }

    public Setting<?>[] skySettings() {
        return new Setting<?>[]{skyDome, skyOverride, skyOpacity, skyYaw, hideVanillaClouds,
                sunGlare, sunGlareStrength, weatherOverride, ownTime, ownTimeTicks};
    }

    public Setting<?>[] starsSettings() {
        return new Setting<?>[]{nightSky, nsStars, nsDensity, nsTwinkle, nsNebula, nsMeteors, nsWhen};
    }

    public Setting<?>[] fogSettings() {
        return new Setting<?>[]{fogEnabled, fogShader, fogStyle, fogQualityMode, fogFollowGround, fogHeight, fogFalloff,
                fogDensity, fogDistance, fogSoftness, fogContrast, fogDrift, fogWindSpeed, fogRays, fogSunWarmth,
                fogColorMode, fogCustomColor, fogMix};
    }

    public Setting<?>[] snowSettings() {
        return new Setting<?>[]{snowCover, snowMode, snowAmount, snowSparkle, frostEdges, breathSteam,
                snowFootprints, footprintDepth, footprintFade};
    }

    public Setting<?>[] leavesSettings() {
        return new Setting<?>[]{autumnLeaves, season, seasonTint, seasonTintStrength, leafMode, leafAmount, fallenLeaves};
    }

    public Setting<?>[] rainSettings() {
        return new Setting<?>[]{rain3d, rainTrigger, rainAmount, dropLength, splashes, rainMist,
                wind, windDirection, dynamicWind};
    }

    public Setting<?>[] wetSettings() {
        return new Setting<?>[]{wetEnabled, wetMode, wetLevel, wetSpread, wetSize, wetWalls, wetLeafDrips,
                wetPhysics, wetParticles, walkSplash, walkSplashStrength, wetSounds, wetOthers, wetQuality, wetReflections, wetRadius};
    }

    public Setting<?>[] lightningSettings() {
        return new Setting<?>[]{lightningEnabled, lightningMode, lightningRate, lightningFlash, boltThickness};
    }

    public Setting<?>[] particlesSettings() {
        return new Setting<?>[]{worldParticles, particleMode, particleAmount, particleRadius};
    }

    public Setting<?>[] gradingSettings() {
        return new Setting<?>[]{postEnabled, intensity, satShift, contrastShift, fadeAmount,
                lightShafts, shaftStrength, hazeStrength, vignette, grain, chromatic, impactPulse};
    }

    public Setting<?>[] eventSettings() {
        return new Setting<?>[]{eventParticles, eventTypes, eventTriggers, hitSource, hitAmount,
                stepAmount, jumpAmount, eventSize, eventRandom, eventSpeed, eventLife, eventGravity, eventGlow, fromTotem};
    }

    public Setting<?>[] bloodSettings() {
        return new Setting<?>[]{bloodFlowers, bloodMode, bloodDensity, bloodHeight,
                bloodFade, bloodRadius, bloodWind, bloodGround, bloodPetals};
    }

    public Setting<?>[] layerSettings(int layer) {
        return switch (layer) {
            case LAYER_SKY -> skySettings();
            case LAYER_STARS -> starsSettings();
            case LAYER_FOG -> fogSettings();
            case LAYER_SNOW -> snowSettings();
            case LAYER_LEAVES -> leavesSettings();
            case LAYER_BLOOD -> bloodSettings();
            case LAYER_RAIN -> rainSettings();
            case LAYER_WET -> wetSettings();
            case LAYER_LIGHTNING -> lightningSettings();
            case LAYER_PARTICLES -> particlesSettings();
            case LAYER_GRADING -> gradingSettings();
            case LAYER_EVENTS -> eventSettings();
            default -> presetSettings();
        };
    }

    public boolean isLayerOn(int layer) {
        return switch (layer) {
            case LAYER_SKY -> skyDome.isEnabled();
            case LAYER_STARS -> nightSky.isEnabled();
            case LAYER_FOG -> fogEnabled.isEnabled();
            case LAYER_SNOW -> snowCover.isEnabled();
            case LAYER_LEAVES -> autumnLeaves.isEnabled();
            case LAYER_BLOOD -> bloodFlowers.isEnabled();
            case LAYER_RAIN -> rain3d.isEnabled();
            case LAYER_WET -> wetEnabled.isEnabled();
            case LAYER_LIGHTNING -> lightningEnabled.isEnabled();
            case LAYER_PARTICLES -> worldParticles.isEnabled();
            case LAYER_GRADING -> postEnabled.isEnabled();
            case LAYER_EVENTS -> eventParticles.isEnabled();
            default -> isEnabled();
        };
    }

    public void toggleLayer(int layer) {
        switch (layer) {
            case LAYER_SKY -> { skyDome.set(!skyDome.isEnabled()); syncVanillaClouds(); }
            case LAYER_STARS -> nightSky.set(!nightSky.isEnabled());
            case LAYER_FOG -> fogEnabled.set(!fogEnabled.isEnabled());
            case LAYER_SNOW -> {
                snowCover.set(!snowCover.isEnabled());
                if (!snowCover.isEnabled()) SnowSurfacePass.clear();
            }
            case LAYER_LEAVES -> {
                autumnLeaves.set(!autumnLeaves.isEnabled());
                if (!autumnLeaves.isEnabled()) { fallenCount = 0; fallenHead = 0; }
            }
            case LAYER_BLOOD -> {
                bloodFlowers.set(!bloodFlowers.isEnabled());
                if (!bloodFlowers.isEnabled()) BloodFlowersPass.clear();
            }
            case LAYER_RAIN -> rain3d.set(!rain3d.isEnabled());
            case LAYER_WET -> {
                wetEnabled.set(!wetEnabled.isEnabled());
                if (!wetEnabled.isEnabled()) zombie.client.module.impl.render.WetGround.tickFromAmbienceReset();
            }
            case LAYER_LIGHTNING -> {
                lightningEnabled.set(!lightningEnabled.isEnabled());
                if (!lightningEnabled.isEnabled()) { bolts.clear(); flashStrength = 0f; }
            }
            case LAYER_PARTICLES -> {
                worldParticles.set(!worldParticles.isEnabled());
                poolInit = false;
            }
            case LAYER_GRADING -> postEnabled.set(!postEnabled.isEnabled());
            case LAYER_EVENTS -> eventParticles.set(!eventParticles.isEnabled());
            default -> toggle();
        }
    }

    public void resetLayer(int layer) {
        for (Setting<?> s : layerSettings(layer)) {
            s.reset();
        }
        if (layer == LAYER_PRESET || layer == LAYER_SKY) syncVanillaClouds();
        if (layer == LAYER_SNOW) SnowSurfacePass.clear();
        if (layer == LAYER_LEAVES) { fallenCount = 0; fallenHead = 0; }
        if (layer == LAYER_BLOOD) BloodFlowersPass.clear();
        if (layer == LAYER_WET) zombie.client.module.impl.render.WetGround.tickFromAmbienceReset();
        if (layer == LAYER_LIGHTNING) { bolts.clear(); flashStrength = 0f; }
        if (layer == LAYER_PARTICLES) poolInit = false;
    }

    public Setting<?>[] cardOnlySettings() {
        return new Setting<?>[]{openTab};
    }

    public String currentPreset() {
        return preset.get();
    }

    public void selectPreset(String name) {
        if (name == null || name.isEmpty()) {
            return;
        }
        String prev = preset.get();
        preset.set(name);
        if (!name.equals(prev)) {
            moodInit = false;
            poolInit = false;
            fallenCount = 0;
            fallenHead = 0;
            bolts.clear();
            flashStrength = 0f;
            if (!name.equals("Winter Frost") && !name.equals("Blizzard") && !name.equals("Aurora Borealis")
                    && !season.is("Winter")) {
                SnowSurfacePass.clear();
            }
            syncVanillaClouds();
        }
    }

    public void resetDefaults() {
        for (Setting<?> s : getSettings()) {
            s.reset();
        }
        moodInit = false;
        poolInit = false;
        fallenCount = 0;
        fallenHead = 0;
        bolts.clear();
        flashStrength = 0f;
        SnowSurfacePass.clear();
        BloodFlowersPass.clear();
        syncVanillaClouds();
    }

    public boolean isSkyOn() { return skyDome.isEnabled() || nightSky.isEnabled(); }
    public boolean isFogOn() { return fogEnabled.isEnabled(); }
    public boolean isSeasonOn() { return !season.is("Off") || snowCover.isEnabled() || autumnLeaves.isEnabled() || bloodFlowersActive(); }
    public boolean isWeatherOn() { return worldParticles.isEnabled() || rainActive() || lightningEnabled.isEnabled() || weatherForced(); }
    public boolean isCinemaOn() { return postEnabled.isEnabled(); }
    public boolean isEventsOn() { return eventParticles.isEnabled() || fromTotem.isEnabled(); }

    public int activeSeasonId() {
        return activeSeason;
    }

    public static String presetDisplayName(String id) {
        return switch (id) {
            case "Auto" -> "Авто";
            case "Black Hole" -> "Чёрная дыра";
            case "Thunderstorm" -> "Гроза";
            case "Morning Dawn" -> "Рассвет";
            case "Aurora Borealis" -> "Сияние";
            case "Blood Eclipse" -> "Затмение";
            case "Sakura Dawn" -> "Сакура";
            case "Tokyo Rain" -> "Токио";
            case "Amber Sunset" -> "Закат";
            case "Golden Autumn" -> "Осень";
            case "Winter Frost" -> "Иней";
            case "Blizzard" -> "Метель";
            case "Sandstorm" -> "Буря";
            case "Synthwave Sunset" -> "Синтвейв";
            case "Toxic Haze" -> "Дымка";
            case "Emerald Mist" -> "Изумруд";
            case "Radiant White" -> "Белый свет";
            case "Bloody Sun" -> "Кровавое солнце";
            case "Clear Night" -> "Ночь";
            case "VHS 2004" -> "VHS";
            case "B&W Cinema" -> "Ч/Б";
            default -> id;
        };
    }

    /** Real palette swatches [zenith, horizon, accent] used for native ThemesPage-style preset cards. */
    public static int[] presetSwatches(String id) {
        return switch (id) {
            case "Auto" -> new int[]{0xFF1E3A5F, 0xFFD08C60, 0xFF60D5B8};
            case "Black Hole" -> new int[]{0xFF04050B, 0xFF1E1210, 0xFFFB923C};
            case "Thunderstorm" -> new int[]{0xFF080D1B, 0xFF28354C, 0xFF93C5FD};
            case "Morning Dawn" -> new int[]{0xFF1D4ED8, 0xFFF49D6E, 0xFFFDE68A};
            case "Aurora Borealis" -> new int[]{0xFF050D1E, 0xFF0C3A45, 0xFF34D399};
            case "Blood Eclipse" -> new int[]{0xFF140407, 0xFF6B0E11, 0xFFF97316};
            case "Sakura Dawn" -> new int[]{0xFF5B63A6, 0xFFF5A9CE, 0xFFFCE7F3};
            case "Tokyo Rain" -> new int[]{0xFF090B26, 0xFF2F1754, 0xFF22D3EE};
            case "Amber Sunset" -> new int[]{0xFF21173E, 0xFFD95B26, 0xFFFBBF24};
            case "Golden Autumn" -> new int[]{0xFF1E3A8A, 0xFFEA9A3E, 0xFFF59E0B};
            case "Winter Frost" -> new int[]{0xFF22519E, 0xFFD8E8F8, 0xFFFFFFFF};
            case "Blizzard" -> new int[]{0xFF2D3C52, 0xFFC8D6E6, 0xFFE2E8F0};
            case "Sandstorm" -> new int[]{0xFF5C2D12, 0xFFC9782E, 0xFFFCD34D};
            case "Synthwave Sunset" -> new int[]{0xFF160836, 0xFFDC3A8A, 0xFFFACC15};
            case "Toxic Haze" -> new int[]{0xFF131A12, 0xFF4F5526, 0xFFA3B848};
            case "Emerald Mist" -> new int[]{0xFF0D2D36, 0xFF4EA697, 0xFF99F6E4};
            case "Radiant White" -> new int[]{0xFFD8E2EE, 0xFFF8FAFC, 0xFFFFFFFF};
            case "Bloody Sun" -> new int[]{0xFF1A0507, 0xFFDC2626, 0xFFFF7A33};
            case "Clear Night" -> new int[]{0xFF060D21, 0xFF182957, 0xFFBAE6FD};
            case "VHS 2004" -> new int[]{0xFF3F3B36, 0xFF8C847A, 0xFFE7D3A4};
            case "B&W Cinema" -> new int[]{0xFF121215, 0xFF8C8C94, 0xFFF4F4F5};
            default -> new int[]{0xFF1E293B, 0xFF475569, 0xFF94A3B8};
        };
    }

    // ------------------------------------------------------------------ Mood table
    private static final class Mood {
        final int skyMode;
        final float sat, contrast, fade;
        final float shR, shG, shB;
        final float hiR, hiG, hiB;
        final float tintR, tintG, tintB, tintAmt;
        final float shaftR, shaftG, shaftB, shaftMul;
        final float vigR, vigG, vigB;
        final float fogR, fogG, fogB, fogPush;
        final float hazeAmt, hazeR, hazeG, hazeB;
        final int pColA, pColB;
        final int pMode;
        final float grainHint, chromaHint;

        Mood(int skyMode, float sat, float contrast, float fade,
             float shR, float shG, float shB, float hiR, float hiG, float hiB,
             float tintR, float tintG, float tintB, float tintAmt,
             float shaftR, float shaftG, float shaftB, float shaftMul,
             float vigR, float vigG, float vigB,
             float fogR, float fogG, float fogB, float fogPush,
             float hazeAmt, float hazeR, float hazeG, float hazeB,
             int pColA, int pColB, int pMode, float grainHint, float chromaHint) {
            this.skyMode = skyMode;
            this.sat = sat; this.contrast = contrast; this.fade = fade;
            this.shR = shR; this.shG = shG; this.shB = shB;
            this.hiR = hiR; this.hiG = hiG; this.hiB = hiB;
            this.tintR = tintR; this.tintG = tintG; this.tintB = tintB; this.tintAmt = tintAmt;
            this.shaftR = shaftR; this.shaftG = shaftG; this.shaftB = shaftB; this.shaftMul = shaftMul;
            this.vigR = vigR; this.vigG = vigG; this.vigB = vigB;
            this.fogR = fogR; this.fogG = fogG; this.fogB = fogB; this.fogPush = fogPush;
            this.hazeAmt = hazeAmt; this.hazeR = hazeR; this.hazeG = hazeG; this.hazeB = hazeB;
            this.pColA = pColA; this.pColB = pColB; this.pMode = pMode;
            this.grainHint = grainHint; this.chromaHint = chromaHint;
        }
    }

    private static final Mood MOOD_FOREST = new Mood(SKY_REALISTIC, 1.06f, 1.05f, 0.015f, -0.015f, 0.01f, 0.02f, 0.03f, 0.025f, -0.015f, 0.46f, 0.62f, 0.50f, 0.07f, 0.98f, 0.88f, 0.62f, 0.72f, 0.03f, 0.05f, 0.04f, 0.55f, 0.65f, 0.62f, 0.35f, 0f, 0f, 0f, 0f, 0xFFD9F99D, 0xFF5EEAD4, MODE_FIREFLIES, 0f, 0f);
    private static final Mood MOOD_BLACK_HOLE = new Mood(SKY_BLACK_HOLE, 1.06f, 1.15f, 0.01f, -0.02f, -0.015f, 0.03f, 0.075f, 0.032f, -0.02f, 0.22f, 0.16f, 0.28f, 0.12f, 1.00f, 0.68f, 0.30f, 0.36f, 0.015f, 0.01f, 0.025f, 0.045f, 0.038f, 0.068f, 0.92f, 0f, 0f, 0f, 0f, 0xFFFDBA74, 0xFFFEF3C7, MODE_EMBERS, 0.05f, 0.08f);
    private static final Mood MOOD_THUNDERSTORM = new Mood(SKY_THUNDERSTORM, 0.88f, 1.14f, 0.02f, -0.03f, -0.01f, 0.045f, 0.02f, 0.035f, 0.06f, 0.22f, 0.28f, 0.42f, 0.22f, 0.66f, 0.78f, 1.0f, 0.45f, 0.03f, 0.04f, 0.08f, 0.15f, 0.18f, 0.25f, 0.76f, 0.22f, 0.16f, 0.20f, 0.28f, 0xFFB8CEFF, 0xFF64748B, MODE_SPARKS, 0.08f, 0.06f);
    private static final Mood MOOD_SANDSTORM = new Mood(SKY_SANDSTORM, 1.12f, 0.96f, 0.055f, 0.06f, 0.01f, -0.045f, 0.07f, 0.03f, -0.045f, 0.84f, 0.52f, 0.24f, 0.28f, 1.00f, 0.68f, 0.30f, 0.62f, 0.22f, 0.10f, 0.03f, 0.78f, 0.48f, 0.24f, 0.95f, 0.72f, 0.78f, 0.49f, 0.26f, 0xFFF59E0B, 0xFFB45309, MODE_SANDSTORM, 0.12f, 0f);
    private static final Mood MOOD_BLIZZARD = new Mood(SKY_BLIZZARD, 0.72f, 0.97f, 0.055f, -0.025f, 0.005f, 0.055f, 0.01f, 0.025f, 0.045f, 0.76f, 0.84f, 0.94f, 0.26f, 0.84f, 0.92f, 1.00f, 0.40f, 0.20f, 0.27f, 0.36f, 0.78f, 0.85f, 0.93f, 0.95f, 0.68f, 0.82f, 0.89f, 0.96f, 0xFFFFFFFF, 0xFFBFDBFE, MODE_BLIZZARD, 0.08f, 0f);
    private static final Mood MOOD_MORNING_DAWN = new Mood(SKY_MORNING_DAWN, 1.12f, 1.06f, 0.025f, -0.01f, 0.005f, 0.035f, 0.075f, 0.04f, -0.025f, 0.96f, 0.74f, 0.56f, 0.15f, 1.00f, 0.82f, 0.52f, 1.15f, 0.09f, 0.06f, 0.08f, 0.90f, 0.72f, 0.58f, 0.42f, 0f, 0f, 0f, 0f, 0xFFFEF08A, 0xFFFDBA74, MODE_DUST, 0.03f, 0f);
    private static final Mood MOOD_AURORA = new Mood(SKY_AURORA, 1.14f, 1.12f, 0.02f, -0.03f, 0.02f, 0.055f, 0.01f, 0.06f, 0.055f, 0.16f, 0.48f, 0.52f, 0.15f, 0.28f, 0.96f, 0.72f, 0.75f, 0.01f, 0.05f, 0.07f, 0.08f, 0.22f, 0.28f, 0.42f, 0f, 0f, 0f, 0f, 0xFF6EE7B7, 0xFFA78BFA, MODE_SNOW, 0.06f, 0f);
    private static final Mood MOOD_BLOOD_ECLIPSE = new Mood(SKY_BLOOD_ECLIPSE, 1.16f, 1.18f, 0.02f, 0.07f, -0.02f, -0.025f, 0.085f, 0.01f, -0.035f, 0.78f, 0.16f, 0.14f, 0.20f, 1.00f, 0.26f, 0.14f, 0.68f, 0.11f, 0.01f, 0.01f, 0.36f, 0.08f, 0.07f, 0.62f, 0.14f, 0.45f, 0.09f, 0.07f, 0xFFEF4444, 0xFFFB923C, MODE_EMBERS, 0.09f, 0.12f);
    private static final Mood MOOD_SAKURA_DAWN = new Mood(SKY_SAKURA_DAWN, 1.10f, 1.04f, 0.03f, 0.025f, -0.01f, 0.03f, 0.065f, 0.025f, 0.045f, 0.98f, 0.74f, 0.84f, 0.15f, 1.00f, 0.84f, 0.90f, 0.95f, 0.11f, 0.05f, 0.09f, 0.92f, 0.76f, 0.82f, 0.36f, 0f, 0f, 0f, 0f, 0xFFF9A8D4, 0xFFFDE68A, MODE_PETALS, 0.03f, 0f);
    private static final Mood MOOD_TOKYO_RAIN = new Mood(SKY_TOKYO_RAIN, 1.18f, 1.13f, 0.02f, -0.025f, -0.01f, 0.085f, 0.06f, -0.005f, 0.065f, 0.36f, 0.26f, 0.76f, 0.18f, 0.28f, 0.86f, 1.00f, 0.80f, 0.03f, 0.02f, 0.10f, 0.16f, 0.16f, 0.36f, 0.56f, 0f, 0f, 0f, 0f, 0xFF38BDF8, 0xFFE879F9, MODE_SPARKS, 0.08f, 0.20f);
    private static final Mood MOOD_AMBER_SUNSET = new Mood(SKY_AMBER_SUNSET, 1.15f, 1.09f, 0.025f, 0.05f, -0.008f, -0.03f, 0.08f, 0.03f, -0.04f, 0.96f, 0.56f, 0.26f, 0.17f, 1.00f, 0.68f, 0.32f, 1.15f, 0.12f, 0.04f, 0.02f, 0.88f, 0.46f, 0.24f, 0.46f, 0f, 0f, 0f, 0f, 0xFFFBBF24, 0xFFFB7185, MODE_DUST, 0.04f, 0f);
    private static final Mood MOOD_GOLDEN_AUTUMN = new Mood(SKY_GOLDEN_AUTUMN, 1.14f, 1.08f, 0.02f, 0.04f, 0.01f, -0.035f, 0.07f, 0.038f, -0.03f, 0.92f, 0.62f, 0.30f, 0.16f, 1.0f, 0.78f, 0.40f, 0.98f, 0.10f, 0.05f, 0.02f, 0.84f, 0.58f, 0.34f, 0.45f, 0f, 0f, 0f, 0f, 0xFFEA580C, 0xFFFACC15, MODE_LEAVES, 0.03f, 0f);
    private static final Mood MOOD_WINTER_FROST = new Mood(SKY_WINTER_FROST, 0.86f, 1.06f, 0.025f, -0.02f, 0.01f, 0.045f, 0.02f, 0.03f, 0.04f, 0.74f, 0.86f, 0.96f, 0.14f, 0.88f, 0.94f, 1.0f, 0.82f, 0.12f, 0.18f, 0.28f, 0.74f, 0.84f, 0.94f, 0.55f, 0f, 0f, 0f, 0f, 0xFFF8FAFC, 0xFFBAE6FD, MODE_SNOW, 0.03f, 0f);
    private static final Mood MOOD_SYNTHWAVE = new Mood(SKY_SYNTHWAVE, 1.24f, 1.16f, 0.018f, 0.03f, -0.02f, 0.08f, 0.08f, -0.01f, 0.06f, 0.82f, 0.24f, 0.62f, 0.18f, 1.0f, 0.32f, 0.72f, 0.90f, 0.08f, 0.02f, 0.10f, 0.46f, 0.14f, 0.44f, 0.52f, 0f, 0f, 0f, 0f, 0xFFF472B6, 0xFF22D3EE, MODE_SPARKS, 0.06f, 0.22f);
    private static final Mood MOOD_TOXIC_HAZE = new Mood(SKY_TOXIC_HAZE, 1.10f, 1.12f, 0.035f, -0.03f, 0.05f, -0.03f, 0.02f, 0.06f, -0.025f, 0.30f, 0.68f, 0.26f, 0.22f, 0.55f, 1.0f, 0.32f, 0.72f, 0.04f, 0.10f, 0.03f, 0.24f, 0.48f, 0.22f, 0.68f, 0.28f, 0.28f, 0.54f, 0.20f, 0xFF84CC16, 0xFF22C55E, MODE_EMBERS, 0.08f, 0.10f);
    private static final Mood MOOD_EMERALD_MIST = new Mood(SKY_EMERALD_MIST, 1.08f, 1.06f, 0.02f, -0.025f, 0.03f, 0.03f, 0.02f, 0.055f, 0.035f, 0.32f, 0.68f, 0.60f, 0.14f, 0.62f, 0.96f, 0.84f, 0.86f, 0.03f, 0.09f, 0.08f, 0.36f, 0.62f, 0.56f, 0.48f, 0f, 0f, 0f, 0f, 0xFF34D399, 0xFF5EEAD4, MODE_FIREFLIES, 0.03f, 0f);
    private static final Mood MOOD_RADIANT_WHITE = new Mood(SKY_RADIANT_WHITE, 0.78f, 1.04f, 0.035f, -0.005f, 0.002f, 0.025f, 0.055f, 0.055f, 0.065f, 0.90f, 0.93f, 0.98f, 0.14f, 1.0f, 0.99f, 0.96f, 1.15f, 0.04f, 0.05f, 0.08f, 0.90f, 0.92f, 0.95f, 0.42f, 0f, 0f, 0f, 0f, 0xFFFFFFFF, 0xFFE0F2FE, MODE_DUST, 0f, 0f);
    private static final Mood MOOD_BLOODY_SUN = new Mood(SKY_BLOODY_SUN, 1.18f, 1.12f, 0.02f, 0.06f, -0.01f, -0.02f, 0.08f, 0.005f, -0.03f, 0.85f, 0.18f, 0.12f, 0.20f, 1.0f, 0.38f, 0.22f, 0.95f, 0.14f, 0.02f, 0.02f, 0.62f, 0.14f, 0.11f, 0.55f, 0.18f, 0.55f, 0.16f, 0.12f, 0xFFFF6B4A, 0xFFB91C1C, MODE_EMBERS, 0.06f, 0.08f);
    private static final Mood MOOD_CLEAR_NIGHT = new Mood(SKY_REALISTIC, 1.02f, 1.08f, 0.015f, -0.02f, 0.005f, 0.04f, 0.02f, 0.025f, 0.04f, 0.18f, 0.26f, 0.44f, 0.10f, 0.68f, 0.80f, 1.0f, 0.35f, 0.01f, 0.02f, 0.05f, 0.06f, 0.09f, 0.18f, 0.36f, 0f, 0f, 0f, 0f, 0xFFBFDBFE, 0xFFE0E7FF, MODE_FIREFLIES, 0.02f, 0f);
    private static final Mood MOOD_VHS = new Mood(SKY_NONE, 0.90f, 1.02f, 0.085f, -0.015f, 0.02f, 0.035f, 0.055f, 0.02f, -0.02f, 0.80f, 0.74f, 0.62f, 0.12f, 0.98f, 0.88f, 0.72f, 0.50f, 0.07f, 0.05f, 0.06f, 0.56f, 0.52f, 0.48f, 0.25f, 0f, 0f, 0f, 0f, 0xFFFDE68A, 0xFF93C5FD, MODE_DUST, 0.36f, 0.48f);
    private static final Mood MOOD_BW = new Mood(SKY_NONE, 0.0f, 1.24f, 0.035f, 0f, 0f, 0f, 0f, 0f, 0f, 0.5f, 0.5f, 0.5f, 0f, 0.92f, 0.92f, 0.92f, 0.65f, 0.01f, 0.01f, 0.01f, 0.52f, 0.52f, 0.52f, 0.28f, 0f, 0f, 0f, 0f, 0xFFF8FAFC, 0xFF94A3B8, MODE_DUST, 0.28f, 0f);

    // ------------------------------------------------------------------ blended live mood state
    private boolean moodInit;
    private Mood targetMood = MOOD_FOREST;
    private int lastSkyFadeMode = -1;
    private long skyFadeStartNs;
    private long lastMoodNs;
    private long lastShotPollNs;
    private String shotOverride;
    private boolean shotFireflies;
    private boolean shotBlood;
    private long shotTimeTicks = -1L;
    private int shotFogStyle = -1;
    private String shotWeather = "";
    private int activeSeason = SEASON_SUMMER;

    private float curSat = 1f, curContrast = 1f, curFade;
    private float curShR, curShG, curShB, curHiR, curHiG, curHiB;
    private float curTintR, curTintG, curTintB, curTintAmt;
    private float curShaftR = 1f, curShaftG = 0.9f, curShaftB = 0.7f, curShaftMul = 0.5f;
    private float curVigR, curVigG, curVigB;
    private float curFogR = 0.5f, curFogG = 0.6f, curFogB = 0.7f, curFogPush = 0.35f;
    private float curHaze, curHazeR, curHazeG, curHazeB;
    private float curGrainHint, curChromaHint;
    private int curPColA = 0xFFD9F99D, curPColB = 0xFF5EEAD4;
    private int curPMode = MODE_FIREFLIES;
    private float pulse;

    // Vanilla cloud sync
    private boolean savedClouds;
    private CloudRenderMode prevCloudMode = CloudRenderMode.FANCY;

    // Wind & Lightning state
    private float windAngle = 0.6f;
    private float windDirX = 0.82f;
    private float windDirZ = 0.56f;
    private float windStrengthNow = 0.4f;
    private float flashStrength;
    private float nextBoltTimer = 3.5f;
    private final List<Bolt> bolts = new ArrayList<>();

    private static final class Bolt {
        final List<double[]> channels = new ArrayList<>();
        final List<Integer> counts = new ArrayList<>();
        final double x, y, z;
        final float seed, life;
        float age;

        Bolt(double x, double y, double z, float seed, float life) {
            this.x = x; this.y = y; this.z = z; this.seed = seed; this.life = life;
        }
    }

    // Atmospheric world particles pool (zero GC)
    private final double[] px = new double[MAX_PARTICLES];
    private final double[] py = new double[MAX_PARTICLES];
    private final double[] pz = new double[MAX_PARTICLES];
    private final float[] pvx = new float[MAX_PARTICLES];
    private final float[] pvy = new float[MAX_PARTICLES];
    private final float[] pvz = new float[MAX_PARTICLES];
    private final float[] pSize = new float[MAX_PARTICLES];
    private final float[] pAge = new float[MAX_PARTICLES];
    private final float[] pLife = new float[MAX_PARTICLES];
    private final float[] pRot = new float[MAX_PARTICLES];
    private final float[] pSpin = new float[MAX_PARTICLES];
    private final float[] pPhase = new float[MAX_PARTICLES];
    private static final int FIREFLY_TRAIL = 6;
    private final int[] pShape = new int[MAX_PARTICLES];
    private final int[] pColor = new int[MAX_PARTICLES];
    private final double[] pTrail = new double[MAX_PARTICLES * FIREFLY_TRAIL * 3];
    private final int[] pTrailHead = new int[MAX_PARTICLES];
    private final int[] pTrailLen = new int[MAX_PARTICLES];
    private final float[] pTrailTimer = new float[MAX_PARTICLES];
    private final int[] pGroundBx = new int[MAX_PARTICLES];
    private final int[] pGroundBz = new int[MAX_PARTICLES];
    private final int[] pGroundY = new int[MAX_PARTICLES];
    private final double[] trailPtsBuf = new double[FIREFLY_TRAIL * 3];
    private final float[] trailWidthsBuf = new float[FIREFLY_TRAIL];
    private int curTrailHead;
    private int curTrailTail;
    private float curTrailFade;
    private final WorldFx.Gradient trailGrad = u ->
            alpha(lerpColor(curTrailTail, curTrailHead, u), curTrailFade * (0.02f + 0.24f * u * u * u));
    private static final boolean SHOT_POLL_ENABLED =
            "true".equals(System.getenv("GITHUB_ACTIONS")) || Boolean.getBoolean("zombie.ambienceShot");
    private boolean poolInit;
    private int lastPoolMode = -1;
    private long lastFrameNs;
    private ClientWorld lastWorld;

    // Fallen autumn leaves on top of ground blocks
    private final double[] fx = new double[MAX_FALLEN_LEAVES];
    private final double[] fy = new double[MAX_FALLEN_LEAVES];
    private final double[] fz = new double[MAX_FALLEN_LEAVES];
    private final float[] fRot = new float[MAX_FALLEN_LEAVES];
    private final float[] fSize = new float[MAX_FALLEN_LEAVES];
    private final int[] fShape = new int[MAX_FALLEN_LEAVES];
    private final int[] fColor = new int[MAX_FALLEN_LEAVES];
    private int fallenHead;
    private int fallenCount;

    // Event particles pool (migrated from Particles)
    private final double[] epos = new double[MAX_EVENTS * 3];
    private final double[] evel = new double[MAX_EVENTS * 3];
    private final double[] efloor = new double[MAX_EVENTS];
    private final float[] erot = new float[MAX_EVENTS * 2];
    private final float[] eage = new float[MAX_EVENTS * 3];
    private final int[] ekind = new int[MAX_EVENTS];
    private final int[] ecolor = new int[MAX_EVENTS];
    private final boolean[] eheavy = new boolean[MAX_EVENTS];
    private final long[] ecell = new long[MAX_EVENTS];
    private final float[] ebox = new float[MAX_EVENTS * 6];
    private int ecount;
    private int[] activeShapes = new int[0];
    private int activeShapeCount;
    private int activeShapeMask = -1;
    private double stepX, stepZ;
    private boolean wasOnGround = true;
    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private final Random random = new Random();

    public Ambience() {
        super("Ambience", "Unified sky, night sky, volumetric fog, seasons, 3D snow prints, rain, lightning & FX");
        instance = this;
        FxEvents.register(this);
        TotemPops.listen(this::onTotem);
        WorldFx.register(WeatherFx.INSTANCE);
    }

    public static Ambience active() {
        Ambience self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    public static boolean hidesVanillaTotem() {
        Ambience self = instance;
        return self != null && self.isEnabled() && self.fromTotem.isEnabled();
    }

    @Override
    public String getSuffix() {
        return preset.get();
    }

    @Override
    public boolean wantsEvents() {
        return isEnabled();
    }

    @Override
    protected void onEnable() {
        moodInit = false;
        poolInit = false;
        lastMoodNs = 0L;
        lastFrameNs = 0L;
        fallenCount = 0;
        ecount = 0;
        bolts.clear();
        SnowSurfacePass.clear();
        BloodFlowersPass.clear();
        syncVanillaClouds();
    }

    @Override
    protected void onDisable() {
        poolInit = false;
        fallenCount = 0;
        ecount = 0;
        bolts.clear();
        pulse = 0f;
        flashStrength = 0f;
        SnowSurfacePass.clear();
        BloodFlowersPass.clear();
        restoreVanillaClouds();
    }

    private void syncVanillaClouds() {
        if (mc.options == null) {
            return;
        }
        boolean replacing = isEnabled() && hideVanillaClouds.isEnabled() && skyMode() != SKY_NONE;
        if (replacing) {
            if (!savedClouds) {
                prevCloudMode = mc.options.getCloudRenderMode().getValue();
                savedClouds = true;
            }
            if (mc.options.getCloudRenderMode().getValue() != CloudRenderMode.OFF) {
                mc.options.getCloudRenderMode().setValue(CloudRenderMode.OFF);
            }
        } else {
            restoreVanillaClouds();
        }
    }

    private void restoreVanillaClouds() {
        if (savedClouds && mc.options != null) {
            mc.options.getCloudRenderMode().setValue(prevCloudMode);
            savedClouds = false;
        }
    }

    // ------------------------------------------------------------------ Combat & totem events

    @Override
    public void onDamage(LivingEntity entity, float amount, boolean ours) {
        if (!isEnabled() || entity == null || mc.player == null) {
            return;
        }
        if (impactPulse.isEnabled() && (ours || entity == mc.player)) {
            pulse = Math.min(1f, pulse + (ours ? 0.35f : 0.48f));
        }
        if (eventParticles.isEnabled() && eventTriggers.isEnabled("Hits") && entity != mc.player
                && (!hitSource.is("My hits") || ours)) {
            burstEvent(entity);
        }
    }

    @Override
    public void onDeath(LivingEntity entity, boolean ours) {
        if (impactPulse.isEnabled() && ours) {
            pulse = Math.min(1f, pulse + 0.7f);
        }
    }

    private void onTotem(Entity entity) {
        if (!isEnabled() || entity == null || mc.world == null) {
            return;
        }
        if (impactPulse.isEnabled() && (entity == mc.player || mc.player != null && entity.squaredDistanceTo(mc.player) < 196.0)) {
            pulse = Math.min(1f, pulse + 0.85f);
        }
        if (fromTotem.isEnabled() && entity != mc.player && WorldFx.worldVisible() && !mc.getWindow().isMinimized()) {
            double cx = entity.getX();
            double cy = entity.getY() + entity.getHeight() * 0.55;
            double cz = entity.getZ();
            for (int i = 0; i < 64; i++) {
                int p = eslot();
                double u = random.nextDouble() * 2 - 1;
                double a = random.nextDouble() * Math.PI * 2;
                double ring = Math.sqrt(1 - u * u);
                double dx = Math.cos(a) * ring;
                double dz = Math.sin(a) * ring;
                double v = 0.14 + random.nextDouble() * 0.26;
                eset(p, cx + dx * 0.25, cy + u * entity.getHeight() * 0.3, cz + dz * 0.25,
                        dx * v, u * v, dz * v, entity.getY() + 0.05);
                eage[p * 3 + 1] = 1.0f + random.nextFloat() * 1.2f;
                eage[p * 3 + 2] = 0.4f + random.nextFloat() * 0.5f;
                ekind[p] = random.nextBoolean() ? WorldFx.CROSS : WorldFx.SPIKE;
                erot[p * 2] = random.nextFloat() * 6.28f;
                erot[p * 2 + 1] = (random.nextFloat() - 0.5f) * 2.4f;
                float k = random.nextFloat();
                int r, g, b;
                if (random.nextInt(4) == 0) {
                    r = (int) ((0.6f + k * 0.2f) * 255f);
                    g = (int) ((0.6f + k * 0.3f) * 255f);
                    b = (int) (k * 0.2f * 255f);
                } else {
                    r = (int) ((0.1f + k * 0.2f) * 255f);
                    g = (int) ((0.4f + k * 0.3f) * 255f);
                    b = (int) (k * 0.2f * 255f);
                }
                ecolor[p] = 0xFF000000 | (r << 16) | (g << 8) | b;
                eheavy[p] = true;
            }
        }
    }

    @Override
    public void onTick() {
        ClientPlayerEntity player = mc.player;
        if (player == null || mc.world == null) {
            ecount = 0;
            bolts.clear();
            SnowSurfacePass.clear();
            zombie.client.module.impl.render.WetGround.tickFromAmbienceReset();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            ecount = 0;
            fallenCount = 0;
            bolts.clear();
            SnowSurfacePass.clear();
            zombie.client.module.impl.render.WetGround.tickFromAmbienceReset();
            poolInit = false;
            moodInit = false;
            lastWorld = mc.world;
        }
        SnowSurfacePass.tick(mc, this);
        BloodFlowersPass.tick(mc, this);
        zombie.client.module.impl.render.WetGround.tickFromAmbience(this, rainActive());

        if (eventParticles.isEnabled() && WorldFx.worldVisible() && !mc.getWindow().isMinimized()) {
            boolean onGround = player.isOnGround();
            if (eventTriggers.isEnabled("Walking") && onGround && !player.isSneaking()) {
                double dx = player.getX() - stepX;
                double dz = player.getZ() - stepZ;
                if (dx * dx + dz * dz > 0.85 * 0.85) {
                    stepX = player.getX();
                    stepZ = player.getZ();
                    spawnSteps(player);
                }
            } else if (!onGround) {
                stepX = player.getX();
                stepZ = player.getZ();
            }
            if (eventTriggers.isEnabled("Jumps") && wasOnGround && !onGround && player.getVelocity().y > 0.2) {
                spawnJumpRing(player);
            }
            wasOnGround = onGround;
        }
    }

    // ------------------------------------------------------------------ Mood, Season & CI preset override

    private void pollShotPreset(long now) {
        if (!SHOT_POLL_ENABLED || now - lastShotPollNs < 250_000_000L) {
            return;
        }
        lastShotPollNs = now;
        try {
            Path p = Path.of("config/zombie/ambience_shot.txt");
            if (Files.isRegularFile(p)) {
                String raw = Files.readString(p, StandardCharsets.UTF_8).trim();
                int bar = raw.indexOf('|');
                String s = (bar >= 0 ? raw.substring(0, bar) : raw).trim();
                shotOverride = s.isEmpty() ? null : s;
                shotFireflies = raw.contains("|ff");
                shotBlood = raw.contains("|blood");
                shotTimeTicks = -1L;
                shotWeather = "";
                shotFogStyle = -1;
                for (String tok : raw.split("\\|")) {
                    String tkn = tok.trim().toLowerCase(Locale.ROOT);
                    if (tkn.startsWith("t") && tkn.length() > 1 && Character.isDigit(tkn.charAt(1))) {
                        try { shotTimeTicks = Long.parseLong(tkn.substring(1)); } catch (NumberFormatException ignored) { }
                    } else if (tkn.equals("wrain")) shotWeather = "Rain";
                    else if (tkn.equals("wthunder")) shotWeather = "Thunderstorm";
                    else if (tkn.equals("wclear")) shotWeather = "Clear";
                    else if (tkn.startsWith("fog") && tkn.length() > 3 && Character.isDigit(tkn.charAt(3))) {
                        try {
                            int f = Integer.parseInt(tkn.substring(3));
                            if (f >= 0 && f <= 8) shotFogStyle = f;
                        } catch (NumberFormatException ignored) { }
                    }
                }
            } else {
                shotOverride = null;
                shotFireflies = false;
                shotBlood = false;
                shotTimeTicks = -1L;
                shotWeather = "";
                shotFogStyle = -1;
            }
        } catch (Throwable ignored) {
            shotOverride = null;
            shotFireflies = false;
            shotBlood = false;
            shotTimeTicks = -1L;
            shotWeather = "";
            shotFogStyle = -1;
        }
    }

    private void updateMood(long now) {
        pollShotPreset(now);
        float dt = lastMoodNs == 0L ? 0.016f : Math.min(0.15f, Math.max(0.001f, (now - lastMoodNs) / 1.0e9f));
        lastMoodNs = now;

        // User-controlled wind direction & optional organic gusts
        float baseWind = wind.getFloat() / 100f;
        float baseRad = (float) Math.toRadians(windDirection.getFloat());
        if (dynamicWind.isEnabled()) {
            float t = WorldFx.time();
            // Gently oscillate around the user's chosen compass direction (~+-18 deg)
            windAngle = baseRad + (float) (Math.sin(t * 0.14) * 0.22 + Math.sin(t * 0.31) * 0.10);
            float gust = 0.72f + 0.28f * (float) (Math.sin(t * 0.37) * 0.6 + Math.sin(t * 0.91) * 0.4);
            float stormBoost = (targetMood == MOOD_THUNDERSTORM || targetMood == MOOD_BLIZZARD || targetMood == MOOD_SANDSTORM) ? 1.45f : 1f;
            windStrengthNow = Math.max(0f, Math.min(1.5f, baseWind * gust * stormBoost));
        } else {
            windAngle = baseRad;
            windStrengthNow = baseWind;
        }
        windDirX = (float) Math.cos(windAngle);
        windDirZ = (float) Math.sin(windAngle);

        String choice = shotOverride != null ? shotOverride : preset.get();
        Mood next = pickMood(choice);
        int beforeMood = targetMood != null ? targetMood.skyMode : -1;
        int beforeSeason = activeSeason;
        targetMood = next;
        activeSeason = resolveSeason(choice);
        if (next.skyMode != beforeMood || activeSeason != beforeSeason) {
            poolInit = false;
            if (activeSeason != beforeSeason
                    || (!leafMode.is("Always") && !leafMode.is("Sakura")
                    && activeSeason != SEASON_AUTUMN && activeSeason != SEASON_SAKURA)) {
                fallenCount = 0;
                fallenHead = 0;
            }
            if (!snowMode.is("Always") && activeSeason != SEASON_WINTER
                    && next != MOOD_BLIZZARD && next != MOOD_WINTER_FROST) {
                SnowSurfacePass.clear();
            }
            if (lightningMode.is("Storm") && next != MOOD_THUNDERSTORM
                    && (mc.world == null || !mc.world.isThundering())) {
                bolts.clear();
                flashStrength = 0f;
            }
        }
        syncVanillaClouds();

        // Slower grading/fog blend (~1.5 s): preset and auto-mood changes melt instead of snapping
        float k = moodInit ? Math.min(1f, dt * 2.2f) : 1f;
        moodInit = true;
        curSat += (next.sat - curSat) * k;
        curContrast += (next.contrast - curContrast) * k;
        curFade += (next.fade - curFade) * k;
        curShR += (next.shR - curShR) * k;
        curShG += (next.shG - curShG) * k;
        curShB += (next.shB - curShB) * k;
        curHiR += (next.hiR - curHiR) * k;
        curHiG += (next.hiG - curHiG) * k;
        curHiB += (next.hiB - curHiB) * k;
        curTintR += (next.tintR - curTintR) * k;
        curTintG += (next.tintG - curTintG) * k;
        curTintB += (next.tintB - curTintB) * k;
        curTintAmt += (next.tintAmt - curTintAmt) * k;
        curShaftR += (next.shaftR - curShaftR) * k;
        curShaftG += (next.shaftG - curShaftG) * k;
        curShaftB += (next.shaftB - curShaftB) * k;
        curShaftMul += (next.shaftMul - curShaftMul) * k;
        curVigR += (next.vigR - curVigR) * k;
        curVigG += (next.vigG - curVigG) * k;
        curVigB += (next.vigB - curVigB) * k;
        curFogR += (next.fogR - curFogR) * k;
        curFogG += (next.fogG - curFogG) * k;
        curFogB += (next.fogB - curFogB) * k;
        curFogPush += (next.fogPush - curFogPush) * k;
        curHaze += (next.hazeAmt - curHaze) * k;
        curHazeR += (next.hazeR - curHazeR) * k;
        curHazeG += (next.hazeG - curHazeG) * k;
        curHazeB += (next.hazeB - curHazeB) * k;
        curGrainHint += (next.grainHint - curGrainHint) * k;
        curChromaHint += (next.chromaHint - curChromaHint) * k;
        curPColA = next.pColA;
        curPColB = next.pColB;
        curPMode = next.pMode;

        pulse = Math.max(0f, pulse - dt * 2.1f);
        flashStrength = Math.max(0f, flashStrength - dt * 2.8f);
    }

    private Mood pickMood(String choice) {
        return switch (choice) {
            case "Black Hole" -> MOOD_BLACK_HOLE;
            case "Thunderstorm" -> MOOD_THUNDERSTORM;
            case "Sandstorm" -> MOOD_SANDSTORM;
            case "Blizzard" -> MOOD_BLIZZARD;
            case "Morning Dawn" -> MOOD_MORNING_DAWN;
            case "Aurora Borealis" -> MOOD_AURORA;
            case "Blood Eclipse" -> MOOD_BLOOD_ECLIPSE;
            case "Sakura Dawn" -> MOOD_SAKURA_DAWN;
            case "Tokyo Rain" -> MOOD_TOKYO_RAIN;
            case "Amber Sunset" -> MOOD_AMBER_SUNSET;
            case "Golden Autumn" -> MOOD_GOLDEN_AUTUMN;
            case "Winter Frost" -> MOOD_WINTER_FROST;
            case "Synthwave Sunset" -> MOOD_SYNTHWAVE;
            case "Toxic Haze" -> MOOD_TOXIC_HAZE;
            case "Emerald Mist" -> MOOD_EMERALD_MIST;
            case "Radiant White" -> MOOD_RADIANT_WHITE;
            case "Bloody Sun" -> MOOD_BLOODY_SUN;
            case "Clear Night" -> MOOD_CLEAR_NIGHT;
            case "VHS 2004" -> MOOD_VHS;
            case "B&W Cinema" -> MOOD_BW;
            default -> autoMood();
        };
    }

    private Mood autoMood() {
        if (mc.world == null || mc.player == null) {
            return MOOD_FOREST;
        }
        RegistryKey<World> dim = mc.world.getRegistryKey();
        if (dim == World.NETHER) {
            return MOOD_BLOOD_ECLIPSE;
        }
        if (dim == World.END) {
            return MOOD_BLACK_HOLE;
        }
        BlockPos pos = mc.player.getBlockPos();
        Biome biome = mc.world.getBiome(pos).value();
        float temp = biome.getTemperature();
        String bName = mc.world.getBiome(pos).getIdAsString().toLowerCase(Locale.ROOT);
        long tod = Math.floorMod(mc.world.getTimeOfDay(), 24000L);
        boolean night = tod >= 13200L && tod <= 22500L;
        if (mc.world.isThundering()) {
            return MOOD_THUNDERSTORM;
        }
        if (mc.world.isRaining()) {
            return temp <= 0.15f ? MOOD_BLIZZARD : MOOD_TOKYO_RAIN;
        }
        if (bName.contains("cherry")) {
            return MOOD_SAKURA_DAWN;
        }
        if (bName.contains("desert") || bName.contains("badlands")) {
            return MOOD_SANDSTORM;
        }
        if (temp <= 0.15f || bName.contains("snow") || bName.contains("ice")) {
            return night ? MOOD_AURORA : MOOD_WINTER_FROST;
        }
        if (tod >= 22500L || tod <= 2600L) {
            return MOOD_MORNING_DAWN;
        }
        if (tod >= 11200L && tod <= 13200L) {
            return MOOD_AMBER_SUNSET;
        }
        if (night) {
            return MOOD_CLEAR_NIGHT;
        }
        return MOOD_FOREST;
    }

    private int resolveSeason(String choice) {
        if (shotBlood) return SEASON_BLOOD_FLOWERS;
        String s = season.get();
        if (s.equals("Off")) return SEASON_OFF;
        if (s.equals("Spring")) return SEASON_SPRING;
        if (s.equals("Summer")) return SEASON_SUMMER;
        if (s.equals("Autumn")) return SEASON_AUTUMN;
        if (s.equals("Sakura")) return SEASON_SAKURA;
        if (s.equals("Blood flowers")) return SEASON_BLOOD_FLOWERS;
        if (s.equals("Winter")) return SEASON_WINTER;
        // Auto season follows the active preset cleanly so non-winter skies never inherit stale snow
        if (choice.equals("Blizzard") || choice.equals("Winter Frost") || choice.equals("Aurora Borealis")) {
            return SEASON_WINTER;
        }
        if (choice.equals("Golden Autumn") || choice.equals("Amber Sunset")) {
            return SEASON_AUTUMN;
        }
        if (choice.equals("Sakura Dawn")) {
            return SEASON_SAKURA;
        }
        if (!choice.equals("Auto")) {
            return SEASON_SUMMER;
        }
        if (mc.world != null && mc.player != null) {
            float temp = mc.world.getBiome(mc.player.getBlockPos()).value().getTemperature();
            if (temp <= 0.2f) return SEASON_WINTER;
            String b = mc.world.getBiome(mc.player.getBlockPos()).getIdAsString().toLowerCase(Locale.ROOT);
            if (b.contains("cherry")) return SEASON_SAKURA;
            long dayCycle = Math.floorMod(mc.world.getTimeOfDay() / 24000L, 12L);
            if (dayCycle < 3) return SEASON_SPRING;
            if (dayCycle < 6) return SEASON_SUMMER;
            if (dayCycle < 9) return SEASON_AUTUMN;
            return SEASON_WINTER;
        }
        return SEASON_SUMMER;
    }

    // ------------------------------------------------------------------ Sky Dome & Night Sky API

    public int skyMode() {
        if (!skyDome.isEnabled()) {
            return SKY_NONE;
        }
        String ov = skyOverride.get();
        if (!ov.equals("Preset")) {
            return skyModeForName(ov);
        }
        if (!presetApplies.isEnabled("Sky")) {
            return SKY_NONE;
        }
        return targetMood != null ? targetMood.skyMode : SKY_NONE;
    }

    private static int skyModeForName(String name) {
        return switch (name) {
            case "Black Hole" -> SKY_BLACK_HOLE;
            case "Sandstorm" -> SKY_SANDSTORM;
            case "Blizzard" -> SKY_BLIZZARD;
            case "Morning Dawn" -> SKY_MORNING_DAWN;
            case "Aurora Borealis" -> SKY_AURORA;
            case "Blood Eclipse" -> SKY_BLOOD_ECLIPSE;
            case "Sakura Dawn" -> SKY_SAKURA_DAWN;
            case "Tokyo Rain" -> SKY_TOKYO_RAIN;
            case "Amber Sunset" -> SKY_AMBER_SUNSET;
            case "Thunderstorm" -> SKY_THUNDERSTORM;
            case "Golden Autumn" -> SKY_GOLDEN_AUTUMN;
            case "Winter Frost" -> SKY_WINTER_FROST;
            case "Synthwave Sunset" -> SKY_SYNTHWAVE;
            case "Toxic Haze" -> SKY_TOXIC_HAZE;
            case "Emerald Mist" -> SKY_EMERALD_MIST;
            case "Radiant White" -> SKY_RADIANT_WHITE;
            case "Bloody Sun" -> SKY_BLOODY_SUN;
            case "Realistic Sky" -> SKY_REALISTIC;
            default -> SKY_NONE;
        };
    }

    public float skyStrength() {
        float base = skyDome.isEnabled() ? Math.min(1f, Math.max(0f, skyOpacity.getFloat() / 100f)) : 0f;
        int mode = skyMode();
        long now = System.nanoTime();
        if (mode != lastSkyFadeMode) {
            lastSkyFadeMode = mode;
            skyFadeStartNs = now;
        }
        // Dynamics: a fresh dome (preset switch, first load, override change) eases in over
        // ~0.55 s from 55% instead of popping in one frame. Starting at 0.55 keeps vanilla
        // sky from bleeding through mid-transition (Black Hole stays solid black).
        float t = Math.min(1f, Math.max(0f, (now - skyFadeStartNs) / 550_000_000f));
        float env = 0.55f + 0.45f * t * t * (3f - 2f * t);
        return base * env;
    }

    public float skyYawRad() {
        return (float) Math.toRadians(skyYaw.getFloat());
    }

    // ------------------------------------------------------------------ Unified sky time & weather (ex-Weather)
    /** Effective client time of day in ticks: capture token > own-time slider > world clock. */
    public long effectiveTimeOfDayTicks() {
        if (shotTimeTicks >= 0L) return Math.floorMod(shotTimeTicks, 24000L);
        if (isEnabled() && ownTime.isEnabled()) return Math.floorMod(ownTimeTicks.get().longValue(), 24000L);
        return mc.world != null ? Math.floorMod(mc.world.getTimeOfDay(), 24000L) : 6000L;
    }

    /** 0..1 day phase (0 dawn, 0.25 noon, 0.5 sunset, 0.75 midnight) driving the Realistic Sky dome. */
    public float skyDayPhase() { return effectiveTimeOfDayTicks() / 24000f; }

    private boolean weatherIsClear() { return "Clear".equals(shotWeather) || (shotWeather.isEmpty() && weatherOverride.is("Clear")); }
    private boolean weatherIsRain() { return "Rain".equals(shotWeather) || (shotWeather.isEmpty() && weatherOverride.is("Rain")); }
    private boolean weatherIsThunder() { return "Thunderstorm".equals(shotWeather) || (shotWeather.isEmpty() && weatherOverride.is("Thunderstorm")); }
    public boolean weatherForced() { return isEnabled() && (!shotWeather.isEmpty() || !weatherOverride.is("Server")); }

    /** Cloud cover 0..1 for the Realistic Sky dome and fog mood. */
    public float skyCloudCover() {
        if (weatherIsThunder()) return 1f;
        if (weatherIsRain()) return 0.88f;
        // Living sky: coverage breathes slowly over absolute world time and peaks near
        // dawn/dusk, so even clear weather never reads as a flat empty gradient.
        float phase = skyDayPhase();
        float dawnDusk = (float) Math.exp(-Math.pow(Math.min(phase, 1f - phase) / 0.07, 2.0))
                + (float) Math.exp(-Math.pow((phase - 0.5f) / 0.045, 2.0));
        dawnDusk = Math.min(1f, dawnDusk);
        long driftTicks = mc.world != null ? mc.world.getTime() : effectiveTimeOfDayTicks();
        float drift = 0.5f + 0.5f * (float) Math.sin(driftTicks * 0.0007);
        // Faster gust breathing on top: coverage visibly thickens/thins over ~30-90 s cloudscape cycles
        float gust = 0.5f + 0.5f * (float) Math.sin(driftTicks * 0.0017 + Math.sin(driftTicks * 0.00043) * 1.7);
        drift = Math.max(0f, Math.min(1f, drift * 0.72f + gust * 0.28f));
        if (weatherIsClear()) {
            return Math.max(0f, Math.min(1f, 0.30f + 0.16f * drift + 0.14f * dawnDusk));
        }
        float c = 0.34f + 0.10f * drift + 0.10f * dawnDusk;
        if (mc.world != null) c += mc.world.getRainGradient(zombie.client.render.world.WorldProjection.tickDelta()) * 0.50f;
        if (targetMood == MOOD_THUNDERSTORM || targetMood == MOOD_TOKYO_RAIN) c = Math.max(c, 0.82f);
        else if (targetMood == MOOD_BLIZZARD || targetMood == MOOD_SANDSTORM) c = Math.max(c, 0.72f);
        return Math.max(0f, Math.min(1f, c));
    }

    /** Sun glare strength 0..2 (0 when disabled), shared by sky dome, fog forward-scatter and screen post. */
    public float sunGlareStrength() {
        return isEnabled() && sunGlare.isEnabled() ? sunGlareStrength.getFloat() / 100f : 0f;
    }

    // Static bridges read from WorldMixin (former standalone Weather module API).
    public static float weatherRainOverride() {
        Ambience a = instance;
        if (a == null || !a.isEnabled()) return Float.NaN;
        if (a.weatherIsClear()) return 0f;
        if (a.weatherIsRain() || a.weatherIsThunder()) return 1f;
        return Float.NaN;
    }

    public static float weatherThunderOverride() {
        Ambience a = instance;
        if (a == null || !a.isEnabled()) return Float.NaN;
        if (a.weatherIsThunder()) return 1f;
        if (a.weatherIsClear() || a.weatherIsRain()) return 0f;
        return Float.NaN;
    }

    public static long ambienceTimeOverride() {
        Ambience a = instance;
        return a != null && a.isEnabled() && a.ownTime.isEnabled()
                ? Math.floorMod(a.ownTimeTicks.get().longValue(), 24000L) : -1L;
    }

    public boolean nightSkyActive() {
        return nightSky.isEnabled() && mc.world != null && mc.world.getRegistryKey() == World.OVERWORLD;
    }

    public float nightSkyFactor(float tickDelta, float envFogEnd) {
        if (!nightSkyActive()) {
            return 0f;
        }
        long tod = Math.floorMod(mc.world.getTimeOfDay(), 24000L);
        float k = smooth(12300f, 13600f, tod) * (1f - smooth(22300f, 23600f, tod));
        if (nsWhen.is("Always") || preset.is("Clear Night")) {
            k = Math.max(k, preset.is("Clear Night") ? 0.92f : 0.35f);
        }
        k *= 1f - mc.world.getRainGradient(tickDelta) * 0.85f;
        k *= smooth(12f, 80f, envFogEnd);
        return k;
    }

    public float nsStars() { return nsStars.getFloat() / 100f; }
    public float nsDensity() { return nsDensity.getFloat() / 100f; }
    public float nsTwinkle() { return nsTwinkle.isEnabled() ? 1f : 0f; }
    public float nsNebula() { return nsNebula.getFloat() / 100f; }
    public float nsMeteors() { return nsMeteors.getFloat(); }
    public float nsRotation() {
        return mc.world == null ? 0f : (float) (Math.floorMod(mc.world.getTimeOfDay(), 24000L) / 24000.0 * Math.PI * 2.0);
    }
    public int nsColorA() { return curPColA; }
    public int nsColorB() { return curPColB; }

    // ------------------------------------------------------------------ Volumetric Fog API

    private float smoothGroundY = Float.NaN;

    public boolean volumetricFogActive() {
        return fogEnabled.isEnabled() && fogShader.isEnabled() && fogDensity.getFloat() > 1f;
    }

    public boolean volumetricShaderOwnsFog() {
        return isEnabled() && volumetricFogActive();
    }

    public float volumetricFogStrength() {
        float d = fogDensity.getFloat() / 100f;
        if (d <= 0.005f) return 0f;
        float s = 0.52f + d * 0.60f;
        // Living fog: breathes slowly, thickens with rain and pools at dawn.
        if (mc.world != null) {
            s += mc.world.getRainGradient(zombie.client.render.world.WorldProjection.tickDelta()) * 0.22f;
            long tod = Math.floorMod(mc.world.getTimeOfDay(), 24000L);
            float distDawn = Math.min(tod, 24000L - tod);
            s += (float) Math.exp(-Math.pow(distDawn / 2600.0, 2.0)) * 0.16f;
            s *= 0.94f + 0.06f * (float) Math.sin(mc.world.getTime() * 0.0011);
        }
        return Math.min(1f, s);
    }

    public float fogStartDist() {
        float far = fogEndDist();
        return far * Math.max(0.05f, 1f - fogSoftness.getFloat() / 100f);
    }

    public float fogEndDist() {
        if (mc.options == null) return 120f;
        return mc.options.getClampedViewDistance() * 16f * (fogDistance.getFloat() / 100f);
    }

    public float fogBaseHeight() {
        if (fogFollowGround.isEnabled() && mc.player != null && mc.world != null) {
            float target = (float) mc.player.getY() - 0.5f + (fogHeight.getFloat() - 70f);
            if (Float.isNaN(smoothGroundY) || Math.abs(target - smoothGroundY) > 48f) {
                smoothGroundY = target;
            } else {
                smoothGroundY += (target - smoothGroundY) * 0.05f;
            }
            return smoothGroundY;
        }
        return fogHeight.getFloat();
    }
    public float fogThickness() { return fogFalloff.getFloat(); }
    public float fogDensity() { return Math.max(0.08f, (fogDensity.getFloat() / 100f) * (0.85f + curFogPush * 1.1f)); }
    public float fogDrift() { return fogDrift.getFloat() / 100f; }
    public float fogContrast() { return fogContrast.getFloat() / 100f; }
    public float fogWindSpeed() { return fogWindSpeed.getFloat() / 100f; }
    public float fogRays() { return fogRays.getFloat() / 100f; }
    public float fogSunWarmth() { return fogSunWarmth.getFloat() / 100f; }
    public int effectiveFogQuality(int autoQuality) {
        return switch (fogQualityMode.get()) {
            case "Performance" -> 0;
            case "Balanced" -> 1;
            case "Ultra" -> 2;
            default -> autoQuality;
        };
    }
    public int fogStyleIndex() {
        if (shotFogStyle >= 0) return shotFogStyle;
        return switch (fogStyle.get()) {
            case "Dense valley" -> 1;
            case "Atmospheric" -> 2;
            case "Storm bank" -> 3;
            case "Autumn haze" -> 4;
            case "Swamp fog" -> 5;
            case "Silent Hill" -> 6;
            case "Golden hour" -> 7;
            case "Night shroud" -> 8;
            case "Custom" -> 2;
            default -> 0; // Morning mist
        };
    }
    public int seasonTintMode() {
        if (!isEnabled()) return 0;
        if (bloodFlowersActive() && bloodGround.isEnabled()) return 3;
        if (!seasonTint.isEnabled()) return 0;
        if (activeSeason == SEASON_AUTUMN) return 1;
        if (activeSeason == SEASON_SAKURA) return 2;
        return 0;
    }
    public float seasonTintStrength() {
        if (bloodFlowersActive() && bloodGround.isEnabled()) return 1f;
        return seasonTintStrength.getFloat() / 100f;
    }
    public float windAngle() { return windAngle; }
    public float windDirX() { return windDirX; }
    public float windDirZ() { return windDirZ; }
    public float windStrength() { return windStrengthNow; }

    private int resolveFogHex() {
        if (fogColorMode.is("Theme")) {
            return colorA();
        }
        if (fogColorMode.is("Custom")) {
            return fogCustomColor.get();
        }
        return (Math.round(curFogR * 255f) << 16) | (Math.round(curFogG * 255f) << 8) | Math.round(curFogB * 255f);
    }

    public float fogR() {
        return fogColorMode.is("Preset") ? curFogR : ((resolveFogHex() >> 16) & 0xFF) / 255f;
    }

    public float fogG() {
        return fogColorMode.is("Preset") ? curFogG : ((resolveFogHex() >> 8) & 0xFF) / 255f;
    }

    public float fogB() {
        return fogColorMode.is("Preset") ? curFogB : (resolveFogHex() & 0xFF) / 255f;
    }

    public float scatterR() { return curShaftR; }
    public float scatterG() { return curShaftG; }
    public float scatterB() { return curShaftB; }

    public void tintFog(Vector4f color) {
        if (!fogEnabled.isEnabled() || !moodInit) {
            return;
        }
        if (fogColorMode.is("Preset") && !presetApplies.isEnabled("Fog")) {
            return;
        }
        float k = (fogMix.getFloat() / 100f) * Math.min(1f, postStrength() + 0.1f)
                * (fogColorMode.is("Preset") ? Math.min(0.95f, 0.58f + curFogPush * 0.38f) : 0.85f);
        if (k <= 0.005f) {
            return;
        }
        float r = fogR(), g = fogG(), b = fogB();
        if (!fogColorMode.is("Preset")) {
            float lum = 0.2126f * color.x + 0.7152f * color.y + 0.0722f * color.z;
            float cl = Math.max(0.05f, 0.2126f * r + 0.7152f * g + 0.0722f * b);
            float sc = Math.min(2.5f, (0.25f + lum) / cl * 0.8f);
            r = Math.min(1f, r * sc);
            g = Math.min(1f, g * sc);
            b = Math.min(1f, b * sc);
        }
        color.x += (r - color.x) * k;
        color.y += (g - color.y) * k;
        color.z += (b - color.z) * k;
    }

    public float fogStart(float value) {
        if (!fogEnabled.isEnabled() || value > 1.0e30f) {
            return value;
        }
        if (fogShader.isEnabled()) {
            // Push vanilla flat fog far out so our raymarched volumetric shader fog completely owns the scene
            return Math.max(value * 2.8f, fogEndDist() * 1.8f);
        }
        return fogStartDist();
    }

    public float fogEnd(float value) {
        if (!fogEnabled.isEnabled() || value > 1.0e30f) {
            return value;
        }
        if (fogShader.isEnabled()) {
            return Math.max(value * 4.2f, fogEndDist() * 2.6f);
        }
        return fogEndDist();
    }

    // ------------------------------------------------------------------ Snow cover & 3D footprints API

    public boolean snowCoverActive() {
        if (!snowCover.isEnabled()) {
            return false;
        }
        if (snowMode.is("Always")) {
            return true;
        }
        return presetApplies.isEnabled("Season") && (activeSeason == SEASON_WINTER
                || targetMood == MOOD_BLIZZARD || targetMood == MOOD_WINTER_FROST);
    }

    public boolean snowFootprintsActive() {
        return snowFootprints.isEnabled() && snowCoverActive();
    }

    public float snowCoverStrength() {
        if (!snowCoverActive()) return 0f;
        return Math.max(0f, Math.min(1f, snowAmount.getFloat() / 100f));
    }

    public float footprintDepth() { return footprintDepth.getFloat(); }
    public float footprintFadeSeconds() { return footprintFade.getFloat(); }
    public float snowSparkle() { return snowSparkle.getFloat() / 100f; }
    public float frostEdges() { return frostEdges.getFloat() / 100f; }

    private final float[] sunBuf = new float[3];
    private final float[] sunProjBuf = new float[3];
    private final org.joml.Vector4f tmpVec = new org.joml.Vector4f();

    /** True on dark/space/night skies where volumetric fog must never wash a bright veil across the sky dome. */
    public boolean keepsDarkSky() {
        int m = skyMode();
        if (m == SKY_REALISTIC) {
            return effectiveSunDirection(mc.world, 0f)[1] < 0.06f;
        }
        return m == SKY_BLACK_HOLE
                || m == SKY_BLOOD_ECLIPSE || m == SKY_AURORA || m == SKY_THUNDERSTORM
                || m == SKY_TOKYO_RAIN || m == SKY_SYNTHWAVE
                || preset.is("Clear Night");
    }

    /** Real direction toward the sun/celestial light source of the active sky preset (or vanilla sun). */
    public float[] effectiveSunDirection(ClientWorld world, float tickDelta) {
        int m = skyMode();
        if (m == SKY_NONE) {
            return WorldFx.sunDir(world.getTimeOfDay());
        }
        float sx = 0f, sy = 0.25f, sz = -0.97f;
        if (m == SKY_REALISTIC) {
            // True sun path from the unified clock: dawn east horizon -> noon zenith -> sunset -> below horizon (moon rises opposite)
            double a = skyDayPhase() * Math.PI * 2.0;
            sx = (float) Math.cos(a);
            sy = (float) Math.sin(a);
            sz = 0.22f;
            float len0 = (float) Math.sqrt(sx * sx + sy * sy + sz * sz);
            if (len0 > 1e-4f) { sx /= len0; sy /= len0; sz /= len0; }
            float ay = -skyYawRad();
            float cy2 = (float) Math.cos(ay), sy2 = (float) Math.sin(ay);
            sunBuf[0] = sx * cy2 + sz * sy2;
            sunBuf[1] = sy;
            sunBuf[2] = -sx * sy2 + sz * cy2;
            return sunBuf;
        }
        switch (m) {
            case SKY_BLACK_HOLE -> { sx = 0f; sy = 0.34f; sz = -0.94f; }
            case SKY_SANDSTORM -> { sx = 0.24f; sy = 0.24f; sz = -0.94f; }
            case SKY_BLIZZARD -> { sx = -0.20f; sy = 0.38f; sz = -0.90f; }
            case SKY_MORNING_DAWN -> { sx = 0.04f; sy = 0.175f; sz = -0.984f; }
            case SKY_BLOOD_ECLIPSE -> { sx = 0f; sy = 0.32f; sz = -0.947f; }
            case SKY_SAKURA_DAWN -> { sx = -0.10f; sy = 0.22f; sz = -0.97f; }
            case SKY_AMBER_SUNSET -> { sx = 0f; sy = 0.115f; sz = -0.993f; }
            case SKY_GOLDEN_AUTUMN -> { sx = 0.08f; sy = 0.21f; sz = -0.974f; }
            case SKY_WINTER_FROST -> { sx = 0f; sy = 0.29f; sz = -0.957f; }
            case SKY_SYNTHWAVE -> { sx = 0f; sy = 0.155f; sz = -0.988f; }
            case SKY_TOXIC_HAZE -> { sx = 0.06f; sy = 0.22f; sz = -0.97f; }
            case SKY_EMERALD_MIST -> { sx = -0.06f; sy = 0.23f; sz = -0.97f; }
            case SKY_BLOODY_SUN -> { sx = 0f; sy = 0.145f; sz = -0.989f; }
            case SKY_RADIANT_WHITE -> { sx = 0.08f; sy = 0.42f; sz = -0.90f; }
            default -> {
                return WorldFx.sunDir(world.getTimeOfDay());
            }
        }
        // Apply inverse yaw so world direction matches rotY(rawDir, uYaw) inside ambience_sky.fsh
        float a = -skyYawRad();
        float c = (float) Math.cos(a), s = (float) Math.sin(a);
        sunBuf[0] = sx * c + sz * s;
        sunBuf[1] = sy;
        sunBuf[2] = -sx * s + sz * c;
        float len = (float) Math.sqrt(sunBuf[0] * sunBuf[0] + sunBuf[1] * sunBuf[1] + sunBuf[2] * sunBuf[2]);
        if (len > 1e-4f) {
            sunBuf[0] /= len;
            sunBuf[1] /= len;
            sunBuf[2] /= len;
        }
        return sunBuf;
    }

    /** Screen UV (x,y) and facing/visibility gate (z) for real outdoor god-rays (0 in caves or facing away). */
    public float[] projectedSun(ClientWorld world, float tickDelta) {
        sunProjBuf[2] = 0f;
        int m = skyMode();
        if (world == null || mc.player == null || !zombie.client.render.world.WorldProjection.isReady()
                || m == SKY_BLACK_HOLE
                || m == SKY_THUNDERSTORM || m == SKY_AURORA || m == SKY_TOKYO_RAIN
                || targetMood == MOOD_BW || targetMood == MOOD_VHS) {
            return sunProjBuf;
        }
        BlockPos eye = BlockPos.ofFloored(mc.player.getEyePos());
        if (!world.isSkyVisible(eye)) {
            return sunProjBuf;
        }
        float[] sd = effectiveSunDirection(world, tickDelta);
        tmpVec.set(sd[0], sd[1], sd[2], 0f);
        zombie.client.render.world.WorldProjection.view().transform(tmpVec);
        // Camera looks down -Z in view space; zero shafts smoothly when sun is behind camera
        float facing = smooth(0.10f, 0.55f, -tmpVec.z);
        if (facing <= 0.005f) {
            return sunProjBuf;
        }
        tmpVec.set(sd[0] * 100f, sd[1] * 100f, sd[2] * 100f, 1f);
        zombie.client.render.world.WorldProjection.view().transform(tmpVec);
        zombie.client.render.world.WorldProjection.projection().transform(tmpVec);
        if (tmpVec.w <= 1e-4f) {
            return sunProjBuf;
        }
        float ux = (tmpVec.x / tmpVec.w) * 0.5f + 0.5f;
        float uy = (tmpVec.y / tmpVec.w) * 0.5f + 0.5f;
        float offEdge = Math.max(Math.abs(ux - 0.5f), Math.abs(uy - 0.5f));
        sunProjBuf[0] = ux;
        sunProjBuf[1] = uy;
        sunProjBuf[2] = facing * (1f - smooth(0.65f, 1.35f, offEdge));
        return sunProjBuf;
    }

    public float[] sunDirection(ClientWorld world, float tickDelta) {
        return effectiveSunDirection(world, tickDelta);
    }

    public float daylightFactor(ClientWorld world, float tickDelta) {
        long tod = effectiveTimeOfDayTicks();
        float night = smooth(12300f, 13800f, tod) * (1f - smooth(22200f, 23700f, tod));
        return Math.max(0.28f, 1.0f - night * 0.62f);
    }

    /** Spawns crisp powder snow puff kicked out of a 3D footprint. */
    public void spawnSnowKick(double x, double y, double z, boolean sprint) {
        if (!WorldFx.worldVisible()) return;
        int n = sprint ? 6 : 3;
        for (int i = 0; i < n; i++) {
            int p = eslot();
            double a = random.nextDouble() * Math.PI * 2;
            double v = (sprint ? 0.045 : 0.02) + random.nextDouble() * 0.03;
            eset(p, x, y, z, Math.cos(a) * v, 0.04 + random.nextDouble() * 0.05, Math.sin(a) * v, y - 0.02);
            ekind[p] = WorldFx.FLAKE;
            ecolor[p] = 0xFFEAF4FF;
            eage[p * 3 + 1] = 0.35f + random.nextFloat() * 0.3f;
            eage[p * 3 + 2] = 0.35f + random.nextFloat() * 0.25f;
            eheavy[p] = true;
        }
    }

    // ------------------------------------------------------------------ Blood Flowers bridge (Lycoris radiata)

    public boolean bloodFlowersActive() {
        return isEnabled() && bloodFlowers.isEnabled()
                && (bloodMode.is("Always") || activeSeason == SEASON_BLOOD_FLOWERS || shotBlood);
    }

    public float bloodDensity() { return bloodDensity.getFloat() / 100f; }
    public float bloodHeight() { return bloodHeight.getFloat() / 100f; }
    public float bloodFadeSeconds() { return bloodFade.getFloat(); }
    public float bloodBloomRadius() { return bloodRadius.getFloat(); }
    public float bloodSway() { return bloodWind.getFloat() / 100f; }
    public boolean bloodGroundActive() { return bloodGround.isEnabled(); }
    public boolean bloodPetalsActive() { return bloodPetals.isEnabled(); }

    /** Spawns delicate drifting crimson/ivory spider-lily petals from the player's blooming wake. */
    public void spawnBloodPetal(double x, double y, double z, boolean sprint) {
        if (!WorldFx.worldVisible()) return;
        int n = sprint ? 4 : 2;
        for (int i = 0; i < n; i++) {
            int p = eslot();
            double a = random.nextDouble() * Math.PI * 2;
            double off = 0.15 + random.nextDouble() * 0.55;
            double v = (sprint ? 0.026 : 0.015) + random.nextDouble() * 0.018;
            eset(p, x + Math.cos(a) * off, y + random.nextDouble() * 0.35, z + Math.sin(a) * off,
                    Math.cos(a) * v + windDirX * 0.018, 0.024 + random.nextDouble() * 0.026,
                    Math.sin(a) * v + windDirZ * 0.018, y - 0.36);
            ekind[p] = WorldFx.PETAL;
            float roll = random.nextFloat();
            ecolor[p] = roll < 0.72f ? 0xFFD01626 : (roll < 0.90f ? 0xFF8C0D1A : 0xFFF2F5FA);
            eage[p * 3 + 1] = 1.4f + random.nextFloat() * 1.1f;
            eage[p * 3 + 2] = 0.32f + random.nextFloat() * 0.24f;
            eheavy[p] = false;
        }
    }

    // ------------------------------------------------------------------ Wet World bridge (merged from WetGround)

    public boolean wetWorldActive() { return isEnabled() && wetEnabled.isEnabled(); }
    public boolean wetAfterRain() { return wetMode.is("After rain"); }
    public double wetLevelPct() { return wetLevel.get(); }
    public double wetPuddlePct() { return wetSpread.get(); }
    public String wetPuddleSize() { return wetSize.get(); }
    public boolean wetWallsOn() { return wetWalls.isEnabled(); }
    public boolean wetLeafDripsOn() { return wetLeafDrips.isEnabled(); }
    public boolean wetPhysicsOn() { return wetPhysics.isEnabled(); }
    public boolean wetParticlesOn() { return wetParticles.isEnabled(); }
    public boolean wetSoundsOn() { return wetSounds.isEnabled(); }
    public boolean wetOthersOn() { return wetOthers.isEnabled(); }
    public String wetQuality() { return wetQuality.get(); }
    public String wetReflections() { return wetReflections.get(); }
    public double wetRadius() { return wetRadius.get(); }

    // ------------------------------------------------------------------ WeatherFx bridge (3D rain & snow)

    boolean rainActive() {
        if (!rain3d.isEnabled()) {
            return false;
        }
        if (weatherIsClear()) {
            return false;
        }
        if (weatherIsRain() || weatherIsThunder()) {
            return true;
        }
        if (rainTrigger.is("Always")) {
            return true;
        }
        boolean moodRain = presetApplies.isEnabled("Weather")
                && (targetMood == MOOD_THUNDERSTORM || targetMood == MOOD_TOKYO_RAIN);
        return moodRain || (mc.world != null && mc.world.isRaining());
    }

    private long lastColdCheckNs;
    private boolean cachedColdBiome;

    public boolean snowfallForced() {
        return snowCover.isEnabled() && (snowMode.is("Always")
                || (presetApplies.isEnabled("Season")
                && (activeSeason == SEASON_WINTER || targetMood == MOOD_BLIZZARD || targetMood == MOOD_WINTER_FROST)));
    }

    /** True when the GPU-instanced 3D falling snow + 3D crystalline snowflake pass should render. */
    public boolean snow3dActive() {
        if (!isEnabled()) {
            return false;
        }
        if (snowfallForced()) {
            return true;
        }
        if (worldParticles.isEnabled()) {
            int pm = pickParticleMode();
            if (pm == MODE_SNOW || pm == MODE_BLIZZARD) {
                return true;
            }
        }
        if (rainActive() && mc.world != null && mc.player != null) {
            long now = System.nanoTime();
            if (now - lastColdCheckNs > 750_000_000L) {
                lastColdCheckNs = now;
                BlockPos pos = mc.player.getBlockPos();
                cachedColdBiome = mc.world.getBiome(pos).value()
                        .getPrecipitation(pos, mc.world.getSeaLevel()) == net.minecraft.world.biome.Biome.Precipitation.SNOW;
            }
            return cachedColdBiome;
        }
        return false;
    }

    public boolean snowBlizzard() {
        return targetMood == MOOD_BLIZZARD
                || (worldParticles.isEnabled() && pickParticleMode() == MODE_BLIZZARD);
    }

    public float snowDensity() {
        float base = Math.max(0.45f, Math.min(1.45f, Math.max(rainAmount.getFloat(), particleAmount.getFloat()) / 100f));
        return snowBlizzard() ? Math.min(1.65f, base * 1.45f) : base;
    }

    float rainAmount() {
        if (targetMood == MOOD_THUNDERSTORM) return Math.max(0.75f, rainAmount.getFloat() / 100f);
        if (targetMood == MOOD_TOKYO_RAIN) return Math.max(0.60f, rainAmount.getFloat() / 100f);
        return rainAmount.getFloat() / 100f;
    }

    float dropLength() { return dropLength.getFloat(); }
    float rainWind() { return windStrengthNow; }
    boolean splashesOn() { return splashes.isEnabled(); }

    /**
     * Realistic rain impact splash: expanding flat water ring on the surface plus a crown of translucent
     * silver water droplets. Significantly amplified inside real WetWorld puddles so pools visibly splash!
     */
    void puddleSplash(double x, double y, double z, float puddleDepth) {
        boolean inPuddle = puddleDepth > 0.22f;
        float k = inPuddle ? (1.0f + puddleDepth * 0.95f) : 0.72f;
        // Expanding water surface ripple ring inside puddles, and a much fainter one on merely wet ground
        if (puddleDepth > 0.12f) {
            int r = eslot();
            eset(r, x, y + 0.022, z, 0, 0, 0, y);
            erot[r * 2] = 0f;
            erot[r * 2 + 1] = 0f;
            eage[r * 3] = 0f;
            eage[r * 3 + 1] = 0.38f + random.nextFloat() * 0.20f;
            eage[r * 3 + 2] = (0.72f + puddleDepth * 0.45f);
            ekind[r] = WorldFx.RING;
            ecolor[r] = inPuddle ? 0x52D8ECFF : 0x2ED8ECFF;
            eheavy[r] = false;
        }

        // Fine silver water crown micro-droplets jumping upward out of the puddle
        int drops = inPuddle ? (2 + random.nextInt(3)) : (random.nextInt(2));
        for (int i = 0; i < drops; i++) {
            int p = eslot();
            double a = random.nextDouble() * Math.PI * 2;
            double v = (0.015 + random.nextDouble() * 0.028) * k;
            eset(p, x, y + 0.025, z, Math.cos(a) * v, (0.055 + random.nextDouble() * 0.062) * k, Math.sin(a) * v, y);
            erot[p * 2] = 0f;
            erot[p * 2 + 1] = 0f;
            eage[p * 3] = 0f;
            eage[p * 3 + 1] = 0.22f + random.nextFloat() * 0.14f;
            eage[p * 3 + 2] = (0.085f + random.nextFloat() * 0.075f) * k;
            ekind[p] = WorldFx.DROP;
            ecolor[p] = inPuddle ? 0x98E4F1FF : 0x70D8E6F5;
            eheavy[p] = true;
        }
    }

    void snowLandPuff(double x, double y, double z) {
        int p = eslot();
        eset(p, x, y + 0.03, z,
                (random.nextDouble() - 0.5) * 0.012,
                0.01 + random.nextDouble() * 0.018,
                (random.nextDouble() - 0.5) * 0.012, y);
        erot[p * 2] = random.nextFloat() * 6.283f;
        erot[p * 2 + 1] = 0f;
        eage[p * 3] = 0f;
        eage[p * 3 + 1] = 0.35f + random.nextFloat() * 0.25f;
        eage[p * 3 + 2] = 0.22f + random.nextFloat() * 0.18f;
        ekind[p] = WorldFx.WIND_MIST;
        ecolor[p] = 0x48F0F6FF;
        eheavy[p] = false;
    }

    void splashDroplet(double x, double y, double z) {
        puddleSplash(x, y, z, 0.35f);
    }

    boolean rainMistOn() { return rainMist.isEnabled(); }

    /** A leaf drip released from rest: falls under real gravity and dies into a tiny wet spray. */
    public void leafDrip(double x, double y, double z) {
        if (!WorldFx.worldVisible()) return;
        int p = eslot();
        eset(p, x, y, z, windDirX * windStrengthNow * 0.004, -0.012, windDirZ * windStrengthNow * 0.004, y - 6.0);
        erot[p * 2] = 0f;
        erot[p * 2 + 1] = 0f;
        eage[p * 3] = 0f;
        eage[p * 3 + 1] = 0.85f;
        eage[p * 3 + 2] = 0.11f;
        ekind[p] = WorldFx.DROP;
        ecolor[p] = 0xB8DCEFF5;
        eheavy[p] = true;
    }
    public boolean walkSplashOn() { return isEnabled() && walkSplash.isEnabled(); }

    /** Fine rebound spray where a raindrop strikes wet earth: tiny mist wisps plus 1-2 micro droplets. */
    void rainMistPuff(double x, double y, double z) {
        if (!WorldFx.worldVisible()) return;
        int p = eslot();
        eset(p, x, y + 0.04, z, windDirX * windStrengthNow * 0.012, 0.02 + random.nextDouble() * 0.02,
                windDirZ * windStrengthNow * 0.012, y);
        erot[p * 2] = random.nextFloat() * 6.283f;
        erot[p * 2 + 1] = 0f;
        eage[p * 3] = 0f;
        eage[p * 3 + 1] = 0.30f + random.nextFloat() * 0.22f;
        eage[p * 3 + 2] = 0.16f + random.nextFloat() * 0.14f;
        ekind[p] = WorldFx.WIND_MIST;
        ecolor[p] = 0x55DCEAF8;
        eheavy[p] = false;
    }

    /**
     * Splash kicked up by walking/landing in a puddle (called from WetGround physics):
     * an expanding surface ring plus a forward-leaning crown of silver droplets. On merely wet
     * ground it degrades to a sparse faint spray, so dry-looking ground never sprouts cartoon splashes.
     */
    public void puddleStepSplash(double x, double y, double z, double dirX, double dirZ, double speed, float puddle, boolean sprint) {
        if (!walkSplashOn() || !wetParticles.isEnabled() || !WorldFx.worldVisible()) return;
        float k = walkSplashStrength.getFloat() / 100f;
        boolean inPuddle = puddle > 0.30f;
        if (inPuddle) {
            int r = eslot();
            eset(r, x, y + 0.025, z, 0, 0, 0, y);
            erot[r * 2] = 0f;
            erot[r * 2 + 1] = 0f;
            eage[r * 3] = 0f;
            eage[r * 3 + 1] = (0.45f + random.nextFloat() * 0.20f) * k;
            eage[r * 3 + 2] = (float) ((0.55f + puddle * 0.55f + speed * 0.5) * k);
            ekind[r] = WorldFx.RING;
            ecolor[r] = 0x63D8ECFF;
            eheavy[r] = false;
        }
        int drops = inPuddle
                ? (int) Math.round((sprint ? 7 + random.nextInt(4) : 4 + random.nextInt(3)) * k)
                : (random.nextFloat() < 0.5f ? 1 : 0);
        for (int i = 0; i < drops; i++) {
            int p = eslot();
            double a = random.nextDouble() * Math.PI * 2;
            double v = (0.02 + random.nextDouble() * 0.035 + speed * 0.10) * k;
            eset(p, x + Math.cos(a) * 0.14, y + 0.03, z + Math.sin(a) * 0.14,
                    Math.cos(a) * v + dirX * speed * 0.22 * k,
                    (0.06 + random.nextDouble() * 0.075 + speed * 0.08) * k,
                    Math.sin(a) * v + dirZ * speed * 0.22 * k, y);
            erot[p * 2] = 0f;
            erot[p * 2 + 1] = 0f;
            eage[p * 3] = 0f;
            eage[p * 3 + 1] = 0.24f + random.nextFloat() * 0.16f;
            eage[p * 3 + 2] = (0.085f + random.nextFloat() * 0.07f) * k;
            ekind[p] = WorldFx.DROP;
            ecolor[p] = inPuddle ? 0xA8E4F1FF : 0x70D8E6F5;
            eheavy[p] = true;
        }
    }

    // ------------------------------------------------------------------ ScreenPost API

    public boolean postActive() {
        return postEnabled.isEnabled() && (intensity.getFloat() > 0.5f || vignette.getFloat() > 0.5f
                || grain.getFloat() > 0.5f || chromatic.getFloat() > 0.5f
                || Math.abs(satShift.getFloat()) > 0.5f || Math.abs(contrastShift.getFloat()) > 0.5f
                || fadeAmount.getFloat() > 0.5f || lightShafts.isEnabled()
                || pulse > 0.01f || flashStrength > 0.01f);
    }

    public void tickPost() {
        updateMood(System.nanoTime());
    }

    private boolean gradingFromPreset() {
        return presetApplies.isEnabled("Grading");
    }

    public float postStrength() { return postEnabled.isEnabled() ? Math.max(0f, Math.min(1.5f, intensity.getFloat() / 100f)) : 0f; }
    public float sat() {
        float base = gradingFromPreset() ? curSat : 1f;
        return Math.max(0f, Math.min(2f, base + satShift.getFloat() / 100f));
    }
    public float contrast() {
        float base = gradingFromPreset() ? curContrast : 1f;
        return Math.max(0.4f, Math.min(1.8f, base + contrastShift.getFloat() / 100f));
    }
    public float fade() {
        float base = gradingFromPreset() ? curFade : 0f;
        return Math.max(0f, Math.min(0.6f, base + fadeAmount.getFloat() / 100f));
    }
    public float shR() { return gradingFromPreset() ? curShR : 0f; }
    public float shG() { return gradingFromPreset() ? curShG : 0f; }
    public float shB() { return gradingFromPreset() ? curShB : 0f; }
    public float hiR() { return gradingFromPreset() ? curHiR : 0f; }
    public float hiG() { return gradingFromPreset() ? curHiG : 0f; }
    public float hiB() { return gradingFromPreset() ? curHiB : 0f; }
    public float tintR() { return curTintR; }
    public float tintG() { return curTintG; }
    public float tintB() { return curTintB; }
    public float tintAmount() { return gradingFromPreset() ? curTintAmt : 0f; }
    public float shafts() {
        if (!postEnabled.isEnabled() || !lightShafts.isEnabled()) return 0f;
        float base = gradingFromPreset() ? curShaftMul : 0.4f;
        return base * (shaftStrength.getFloat() / 100f) * (0.6f + 0.4f * postStrength());
    }
    public float shaftR() { return curShaftR; }
    public float shaftG() { return curShaftG; }
    public float shaftB() { return curShaftB; }
    public float vignette() { return postEnabled.isEnabled() ? Math.min(1.5f, vignette.getFloat() / 100f + pulse * 0.55f) : 0f; }
    public float vigR() { return curVigR; }
    public float vigG() { return curVigG; }
    public float vigB() { return curVigB; }
    public float grain() {
        if (!postEnabled.isEnabled()) return 0f;
        float base = gradingFromPreset() ? curGrainHint * postStrength() : 0f;
        return Math.min(1f, grain.getFloat() / 100f + base);
    }
    public float chromatic() {
        if (!postEnabled.isEnabled()) return 0f;
        float base = gradingFromPreset() ? curChromaHint * 0.55f * postStrength() : 0f;
        return Math.min(1f, chromatic.getFloat() / 100f + base + pulse * 0.6f);
    }
    public float haze() {
        if (!postEnabled.isEnabled()) return 0f;
        float base = gradingFromPreset() ? curHaze : 0f;
        return Math.min(1.5f, base * (hazeStrength.getFloat() / 100f) * Math.min(1f, postStrength()));
    }
    public float hazeR() { return curHazeR; }
    public float hazeG() { return curHazeG; }
    public float hazeB() { return curHazeB; }
    public float flashStrength() { return (lightningEnabled.isEnabled() && lightningFlash.isEnabled()) ? flashStrength : 0f; }

    // ------------------------------------------------------------------ WorldFx render loop

    @Override
    public boolean fxActive() {
        return super.fxActive() && mc.player != null && !mc.getWindow().isMinimized();
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.world == null || mc.player == null) {
            poolInit = false;
            return;
        }
        long now = System.nanoTime();
        float dt = lastFrameNs == 0L ? 0.016f : Math.min(0.08f, Math.max(0.001f, (now - lastFrameNs) / 1.0e9f));
        lastFrameNs = now;
        updateMood(now);

        float scale = Optimazer.fxScale();
        double cx = WorldFx.cameraX();
        double cy = WorldFx.cameraY();
        double cz = WorldFx.cameraZ();

        // 1) Sky-to-ground branching volumetric lightning bolts
        tickAndRenderLightning(dt, cx, cy, cz);

        // 2) Atmospheric & seasonal world particles (autumn 3D curled leaves & sakura petals!)
        boolean sakuraNow = autumnLeaves.isEnabled() && (leafMode.is("Sakura") || activeSeason == SEASON_SAKURA);
        boolean leavesNow = sakuraNow || (autumnLeaves.isEnabled() && (leafMode.is("Always") || activeSeason == SEASON_AUTUMN));
        if (worldParticles.isEnabled() || shotFireflies || leavesNow) {
            int pMode = shotFireflies ? MODE_FIREFLIES : pickParticleMode();
            float radius = particleRadius.getFloat();
            float height = Math.max(8f, radius * 0.62f);
            float amountK = (leavesNow ? leafAmount.getFloat() : particleAmount.getFloat()) / 100f;
            int cap = (pMode == MODE_FIREFLIES) ? (Optimazer.isLowPower() ? 36 : 64) : MAX_PARTICLES;
            int target = Math.max(16, Math.min(cap, Math.round(MAX_PARTICLES * 0.30f * amountK * scale)));

            if (!poolInit || lastPoolMode != pMode) {
                lastPoolMode = pMode;
                poolInit = true;
                for (int i = 0; i < target; i++) {
                    respawnParticle(i, pMode, cx, cy, cz, radius, height, true);
                }
            }

            float wx = windDirX * windStrengthNow * (pMode == MODE_SANDSTORM || pMode == MODE_BLIZZARD ? 9.5f : 2.1f);
            float wz = windDirZ * windStrengthNow * (pMode == MODE_SANDSTORM || pMode == MODE_BLIZZARD ? 9.5f : 2.1f);
            float time = WorldFx.time();
            if (pMode == MODE_FIREFLIES) {
                // Thick organic glowing fireflies drifting smoothly on 3D Lissajous paths with tapering luminous trails
                for (int i = 0; i < target; i++) {
                    pAge[i] += dt;
                    float ph = pPhase[i];
                    double ffx = Math.sin(time * 0.85f + ph * 1.3f) * 1.15 + Math.cos(time * 0.42f + ph * 0.7f) * 0.55;
                    double ffy = Math.sin(time * 1.35f + ph * 2.1f) * 0.58;
                    double ffz = Math.cos(time * 0.78f + ph * 1.7f) * 1.15 + Math.sin(time * 0.39f + ph * 0.5f) * 0.55;
                    px[i] += (pvx[i] + wx * 0.28 + ffx) * dt;
                    py[i] += (pvy[i] * 0.45 + ffy) * dt;
                    pz[i] += (pvz[i] + wz * 0.28 + ffz) * dt;
                    // Keep fireflies softly hugging grass/tree canopy height (cached per XZ block!)
                    if (mc.world != null) {
                        int gbx = (int) Math.floor(px[i]);
                        int gbz = (int) Math.floor(pz[i]);
                        int g;
                        if (pGroundBx[i] == gbx && pGroundBz[i] == gbz) {
                            g = pGroundY[i];
                        } else {
                            g = groundY(mc.world, gbx, gbz, (int) Math.floor(cy) + 20);
                            pGroundBx[i] = gbx;
                            pGroundBz[i] = gbz;
                            pGroundY[i] = g;
                        }
                        if (g > mc.world.getBottomY()) {
                            double minY = g + 0.55;
                            double maxY = g + 5.2;
                            if (py[i] < minY) py[i] += (minY - py[i]) * Math.min(1f, dt * 2.5f);
                            else if (py[i] > maxY) py[i] -= (py[i] - maxY) * Math.min(1f, dt * 1.6f);
                        }
                    }

                    double dx = px[i] - cx;
                    double dz = pz[i] - cz;
                    boolean out = pAge[i] >= pLife[i] || dx * dx + dz * dz > (radius + 3f) * (radius + 3f)
                            || py[i] < cy - height || py[i] > cy + height * 1.3;
                    if (out) {
                        respawnParticle(i, pMode, cx, cy, cz, radius, height, false);
                    }

                    // Sample ring buffer trail history every ~0.028s (short delicate wake)
                    pTrailTimer[i] += dt;
                    if (pTrailTimer[i] >= 0.028f || pTrailLen[i] == 0) {
                        pTrailTimer[i] = 0f;
                        int h = (pTrailHead[i] + 1) % FIREFLY_TRAIL;
                        pTrailHead[i] = h;
                        int ti = (i * FIREFLY_TRAIL + h) * 3;
                        pTrail[ti] = px[i];
                        pTrail[ti + 1] = py[i];
                        pTrail[ti + 2] = pz[i];
                        if (pTrailLen[i] < FIREFLY_TRAIL) pTrailLen[i]++;
                    }

                    float t = Math.max(0f, Math.min(1f, pAge[i] / Math.max(0.1f, pLife[i])));
                    float lifeFade = Math.max(0f, Math.min(1f, Math.min(t / 0.12f, (1f - t) / 0.22f)));
                    float pulse = 0.58f + 0.42f * (float) Math.sin(time * 2.4f + ph);
                    float fade = lifeFade * pulse;
                    int headCol = pColor[i];
                    int tailCol = lerpColor(headCol, 0xFF65A30D, 0.55f);

                    // 1) Short, subtle tapering 3D trail (keeps the glowing firefly head crisp, never smeared comets)
                    int lenPts = pTrailLen[i];
                    if (lenPts >= 2) {
                        int head = pTrailHead[i];
                        for (int k = 0; k < lenPts; k++) {
                            int idx = (head - lenPts + 1 + k + FIREFLY_TRAIL * 2) % FIREFLY_TRAIL;
                            int src = (i * FIREFLY_TRAIL + idx) * 3;
                            trailPtsBuf[k * 3] = (k == lenPts - 1) ? px[i] : pTrail[src];
                            trailPtsBuf[k * 3 + 1] = (k == lenPts - 1) ? py[i] : pTrail[src + 1];
                            trailPtsBuf[k * 3 + 2] = (k == lenPts - 1) ? pz[i] : pTrail[src + 2];
                            float u = (float) k / (float) (lenPts - 1); // 0 = old tail tip, 1 = firefly head
                            trailWidthsBuf[k] = pSize[i] * (0.02f + 0.30f * u * u);
                        }
                        curTrailFade = fade;
                        curTrailHead = headCol;
                        curTrailTail = tailCol;
                        WorldFx.glow(0.28f);
                        WorldFx.ribbonCross(true, WorldFx.STRIP, trailPtsBuf, lenPts, trailWidthsBuf, trailGrad);
                    }

                    // 2) Thick, warm, balanced glowing firefly body (never blows out into white comets)
                    float s = pSize[i] * (0.92f + 0.20f * pulse);
                    WorldFx.glow(0.80f);
                    WorldFx.billboard(true, WorldFx.GLOW, px[i], py[i], pz[i], s * 2.4f, 0f, alpha(tailCol, fade * 0.24f));
                    WorldFx.glow(1.05f);
                    WorldFx.billboard(true, WorldFx.LENS, px[i], py[i], pz[i], s * 1.15f, 0f, alpha(headCol, fade * 0.72f));
                    WorldFx.glow(0.75f);
                    WorldFx.billboard(true, WorldFx.ORB, px[i], py[i], pz[i], s * 0.56f, 0f, alpha(0xFFFFFBEB, fade * 0.88f));
                }
                WorldFx.glow(0f);
            } else if (pMode == MODE_SNOW || pMode == MODE_BLIZZARD) {
                // Rendered as GPU-instanced tiny 3D snow & 3D dendritic crystals by Snow3DPass
            } else {
                boolean isLeafOrPetal = (pMode == MODE_LEAVES || pMode == MODE_PETALS);
                for (int i = 0; i < target; i++) {
                    pAge[i] += dt;
                    float ph = pPhase[i];
                    if (isLeafOrPetal) {
                        // Realistic fluttering/curling spiral glide (pendulum sway + gust tumble + wind drift)
                        double flutterX = Math.sin(time * 1.45f + ph * 1.7f) * 1.15
                                + Math.cos(time * 0.62f + ph * 0.9f) * 0.55;
                        double flutterZ = Math.cos(time * 1.28f + ph * 1.3f) * 1.05
                                + Math.sin(time * 0.58f + ph * 1.1f) * 0.55;
                        double lift = Math.sin(time * 2.6f + ph * 2.2f) * 0.24; // catches air briefly while curling
                        px[i] += (pvx[i] + wx * 0.85 + flutterX) * dt;
                        py[i] += (pvy[i] + lift) * dt;
                        pz[i] += (pvz[i] + wz * 0.85 + flutterZ) * dt;
                        pRot[i] += pSpin[i] * (0.75f + 0.55f * (float) Math.sin(time * 1.9f + ph)) * dt;
                    } else {
                        double swirl = Math.sin(time * 0.9f + ph) * 0.65;
                        px[i] += (pvx[i] + wx + swirl * 0.45) * dt;
                        py[i] += pvy[i] * dt;
                        pz[i] += (pvz[i] + wz + Math.cos(time * 0.8f + ph) * 0.45) * dt;
                        pRot[i] += pSpin[i] * dt;
                    }

                    double dx = px[i] - cx;
                    double dz = pz[i] - cz;
                    boolean out = pAge[i] >= pLife[i] || dx * dx + dz * dz > (radius + 3f) * (radius + 3f)
                            || py[i] < cy - height || py[i] > cy + height * 1.3;
                    // Huge CPU win: cache groundY per XZ block and only query near ground height!
                    if (isLeafOrPetal && fallenLeaves.isEnabled() && !out && py[i] <= cy + 4.5 && mc.world != null) {
                        int gbx = (int) Math.floor(px[i]);
                        int gbz = (int) Math.floor(pz[i]);
                        int top;
                        if (pGroundBx[i] == gbx && pGroundBz[i] == gbz) {
                            top = pGroundY[i];
                        } else {
                            top = groundY(mc.world, gbx, gbz, (int) Math.floor(cy) + 12);
                            pGroundBx[i] = gbx;
                            pGroundBz[i] = gbz;
                            pGroundY[i] = top;
                        }
                        if (top > mc.world.getBottomY() && py[i] <= top + 0.05) {
                            addFallenLeaf(px[i], top + 0.025, pz[i], pRot[i], pSize[i], pShape[i], pColor[i]);
                            out = true;
                        }
                    }
                    if (out) {
                        respawnParticle(i, pMode, cx, cy, cz, radius, height, false);
                    }
                    float t = Math.max(0f, Math.min(1f, pAge[i] / Math.max(0.1f, pLife[i])));
                    float fade = Math.max(0f, Math.min(1f, Math.min(t / 0.12f, (1f - t) / 0.2f)));
                    int col = alpha(pColor[i], fade);
                    boolean add = pMode == MODE_EMBERS || pMode == MODE_SPARKS;
                    if (isLeafOrPetal) {
                        // Drive curl seed & gentle front/back tumbling side shade in world_fx.fsh
                        float flip = 0.5f + 0.5f * (float) Math.cos(time * 2.3f + ph * 2.0f);
                        WorldFx.param(1f, ph * 17.3f, flip);
                    }
                    WorldFx.billboard(add, pShape[i], px[i], py[i], pz[i], pSize[i], pRot[i], col);
                }
            }
        }

        // 3) Fallen autumn leaves / sakura petals lying flat on ground blocks (fast squared distance cull!)
        if (autumnLeaves.isEnabled() && fallenLeaves.isEnabled()
                && (leafMode.is("Always") || leafMode.is("Sakura")
                || activeSeason == SEASON_AUTUMN || activeSeason == SEASON_SAKURA) && fallenCount > 0) {
            for (int i = 0; i < fallenCount; i++) {
                double d2 = (fx[i] - cx) * (fx[i] - cx) + (fz[i] - cz) * (fz[i] - cz);
                if (d2 > 24.0 * 24.0) continue;
                float fade = (float) Math.max(0.0, Math.min(1.0, (24.0 - Math.sqrt(d2)) / 5.5));
                WorldFx.ground(false, fShape[i], fx[i], fy[i], fz[i], fSize[i], fRot[i], alpha(fColor[i], fade * 0.92f));
            }
        }

        // 4) Event particles (hits, steps, jumps, totem pops, snow kicks, splash droplets)
        renderEventParticles(dt);

        // 5) Frosty breath steam exhaled by player & nearby living entities in winter / cold biomes
        tickAndRenderBreathSteam(dt, cx, cy, cz);
        WorldFx.glow(0f);
    }

    // ------------------------------------------------------------------ Frosty breath steam (zero-GC ring buffer)
    private static final int MAX_BREATH = 160;
    private final double[] bX = new double[MAX_BREATH];
    private final double[] bY = new double[MAX_BREATH];
    private final double[] bZ = new double[MAX_BREATH];
    private final float[] bVx = new float[MAX_BREATH];
    private final float[] bVy = new float[MAX_BREATH];
    private final float[] bVz = new float[MAX_BREATH];
    private final float[] bAge = new float[MAX_BREATH];
    private final float[] bLife = new float[MAX_BREATH];
    private final float[] bSize = new float[MAX_BREATH];
    private final float[] bRot = new float[MAX_BREATH];
    private final float[] bSeed = new float[MAX_BREATH];
    private int bHead;
    private int bCount;
    private final WeakHashMap<Entity, Float> breathTimers = new WeakHashMap<>();

    private void spawnBreathBurst(double mx, double my, double mz, double fwdX, double fwdZ, boolean sprinting) {
        int puffs = sprinting ? 4 : 3;
        for (int k = 0; k < puffs; k++) {
            int idx = bHead;
            bHead = (bHead + 1) % MAX_BREATH;
            if (bCount < MAX_BREATH) bCount++;
            double jx = (random.nextDouble() - 0.5) * 0.06;
            double jy = (random.nextDouble() - 0.5) * 0.04;
            double jz = (random.nextDouble() - 0.5) * 0.06;
            float fwdSpd = (sprinting ? 0.58f : 0.42f) + random.nextFloat() * 0.22f + k * 0.09f;
            bX[idx] = mx + fwdX * (k * 0.055) + jx;
            bY[idx] = my + jy;
            bZ[idx] = mz + fwdZ * (k * 0.055) + jz;
            bVx[idx] = (float) (fwdX * fwdSpd) + (random.nextFloat() - 0.5f) * 0.09f;
            bVy[idx] = -0.04f + random.nextFloat() * 0.07f;
            bVz[idx] = (float) (fwdZ * fwdSpd) + (random.nextFloat() - 0.5f) * 0.09f;
            bAge[idx] = 0f;
            bLife[idx] = (sprinting ? 0.95f : 1.35f) + random.nextFloat() * 0.55f;
            bSize[idx] = (sprinting ? 0.16f : 0.135f) + random.nextFloat() * 0.05f;
            bRot[idx] = random.nextFloat() * 6.283f;
            bSeed[idx] = random.nextFloat() * 50f;
        }
    }

    private void tickAndRenderBreathSteam(float dt, double cx, double cy, double cz) {
        boolean active = breathSteam.isEnabled() && snowCover.isEnabled() && snow3dActive()
                && mc.world != null && mc.player != null;
        if (!active && bCount == 0) {
            breathTimers.clear();
            return;
        }

        if (active && dt > 0f) {
            int maxEntities = Optimazer.isLowPower() ? 6 : 12;
            int emitted = 0;
            for (Entity e : mc.world.getEntities()) {
                if (!(e instanceof LivingEntity) || !e.isAlive() || e.isRemoved()) continue;
                boolean isSelf = e == mc.player;
                double ex = e.getX();
                double ez = e.getZ();
                double dx = ex - cx;
                double dz = ez - cz;
                if (!isSelf && dx * dx + dz * dz > 18.0 * 18.0) continue;
                if (!isSelf && emitted >= maxEntities) continue;
                emitted++;

                Float prev = breathTimers.get(e);
                float timer = prev == null ? (0.4f + random.nextFloat() * 1.4f) : prev - dt;
                if (timer <= 0f) {
                    boolean sprint = e.isSprinting();
                    double radYaw = Math.toRadians(e.getYaw());
                    double fwdX = -Math.sin(radYaw);
                    double fwdZ = Math.cos(radYaw);
                    double camDistSq = (cx - ex) * (cx - ex) + (cz - ez) * (cz - ez);
                    double ahead = (isSelf && camDistSq < 0.72) ? 0.46 : 0.28;
                    double mouthY = e.getY() + e.getHeight() * (isSelf && camDistSq < 0.72 ? 0.80 : 0.84);
                    spawnBreathBurst(ex + fwdX * ahead, mouthY, ez + fwdZ * ahead, fwdX, fwdZ, sprint);
                    timer = (sprint ? 1.25f : 2.35f) + random.nextFloat() * 0.65f;
                }
                breathTimers.put(e, timer);
            }
        }

        if (bCount == 0) return;

        float daylight = mc.world != null
                ? daylightFactor(mc.world, zombie.client.render.world.WorldProjection.tickDelta())
                : 0.8f;
        float bright = 0.72f + 0.28f * daylight;
        int cr = Math.round(224f * bright);
        int cg = Math.round(238f * bright);
        int cb = Math.round(255f * bright);
        int rgb = (cr << 16) | (cg << 8) | cb;

        float windX = windDirX * windStrengthNow * 0.85f;
        float windZ = windDirZ * windStrengthNow * 0.85f;
        float drag = (float) Math.pow(0.28, dt);

        WorldFx.glow(0f);
        int start = (bHead - bCount + MAX_BREATH) % MAX_BREATH;
        int aliveCount = 0;
        for (int n = 0; n < bCount; n++) {
            int i = (start + n) % MAX_BREATH;
            float age = bAge[i] + dt;
            float life = bLife[i];
            if (age >= life) {
                bAge[i] = life;
                continue;
            }
            aliveCount++;
            bAge[i] = age;
            bVx[i] *= drag;
            bVz[i] *= drag;
            bVy[i] = bVy[i] * drag + 0.30f * dt;
            bX[i] += (bVx[i] + windX) * dt;
            bY[i] += bVy[i] * dt;
            bZ[i] += (bVz[i] + windZ) * dt;
            bRot[i] += dt * 0.35f;

            float t = age / life;
            float fadeIn = Math.min(1f, t / 0.14f);
            float fadeOut = (1f - t) * (1f - t);
            float a = fadeIn * fadeOut * 0.32f;
            if (a <= 0.008f) continue;

            float size = bSize[i] * (0.42f + 1.65f * t);
            WorldFx.param(1f, bSeed[i], 1f);
            WorldFx.billboard(false, WorldFx.SMOKE, bX[i], bY[i], bZ[i], size, bRot[i], alpha(rgb, a));
        }
        WorldFx.resetParam();
        if (aliveCount == 0) {
            bCount = 0;
        }
    }

    private void addFallenLeaf(double x, double y, double z, float rot, float size, int shape, int color) {
        int i = fallenHead;
        fx[i] = x;
        fy[i] = y;
        fz[i] = z;
        fRot[i] = rot;
        fSize[i] = size * 0.95f;
        fShape[i] = shape;
        fColor[i] = color;
        fallenHead = (fallenHead + 1) % MAX_FALLEN_LEAVES;
        if (fallenCount < MAX_FALLEN_LEAVES) {
            fallenCount++;
        }
    }

    private int pickParticleMode() {
        if (!worldParticles.isEnabled() && autumnLeaves.isEnabled()) {
            if (leafMode.is("Sakura") || activeSeason == SEASON_SAKURA) {
                return MODE_PETALS;
            }
            if (leafMode.is("Always") || activeSeason == SEASON_AUTUMN) {
                return MODE_LEAVES;
            }
        }
        String pm = particleMode.get();
        if (!pm.equals("Auto")) {
            return switch (pm) {
                case "Fireflies" -> MODE_FIREFLIES;
                case "Petals" -> MODE_PETALS;
                case "Snow" -> MODE_SNOW;
                case "Blizzard snow" -> MODE_BLIZZARD;
                case "Sandstorm dust" -> MODE_SANDSTORM;
                case "Embers & Ash" -> MODE_EMBERS;
                case "Leaves" -> MODE_LEAVES;
                case "Sparks" -> MODE_SPARKS;
                default -> MODE_DUST;
            };
        }
        if (mc.player != null && mc.gameRenderer != null
                && mc.gameRenderer.getCamera().getSubmersionType() == CameraSubmersionType.WATER) {
            return MODE_UNDERWATER;
        }
        if (autumnLeaves.isEnabled() && (leafMode.is("Always") || activeSeason == SEASON_AUTUMN)) {
            return MODE_LEAVES;
        }
        if (!presetApplies.isEnabled("Particles")) {
            return MODE_DUST;
        }
        if (activeSeason == SEASON_WINTER && targetMood == MOOD_FOREST) {
            return MODE_SNOW;
        }
        if (activeSeason == SEASON_SPRING && targetMood == MOOD_FOREST) {
            return MODE_PETALS;
        }
        return curPMode;
    }

    private void respawnParticle(int i, int mode, double cx, double cy, double cz, float r, float h, boolean spread) {
        // Dynamic frame budget: a deterministic per-slot gate keeps a stable subset of the pool alive
        float budget = zombie.client.render.fx.FrameGovernor.particleBudget();
        if (budget < 0.999f) {
            float gate = ((i * 1103515245 + 12345) & 0xFFFF) / 65535f;
            if (gate >= budget) {
                pAge[i] = pLife[i] + 1f;
                return;
            }
        }
        double ang = random.nextDouble() * Math.PI * 2;
        double rad = Math.sqrt(random.nextDouble()) * r;
        px[i] = cx + Math.cos(ang) * rad;
        pz[i] = cz + Math.sin(ang) * rad;
        py[i] = spread ? cy + (random.nextDouble() * 2 - 1) * h : cy + h * (mode == MODE_EMBERS ? -0.7 : 0.85);
        pGroundBx[i] = Integer.MIN_VALUE;
        pGroundBz[i] = Integer.MIN_VALUE;
        if (mode == MODE_FIREFLIES && mc.world != null) {
            int gbx = (int) Math.floor(px[i]);
            int gbz = (int) Math.floor(pz[i]);
            int g = groundY(mc.world, gbx, gbz, (int) Math.floor(cy) + 20);
            pGroundBx[i] = gbx;
            pGroundBz[i] = gbz;
            pGroundY[i] = g;
            if (g > mc.world.getBottomY()) {
                py[i] = g + 0.7 + random.nextDouble() * 3.8;
            }
        }
        pPhase[i] = random.nextFloat() * 6.283f;
        pAge[i] = spread ? random.nextFloat() * 4f : 0f;
        pRot[i] = random.nextFloat() * 6.283f;
        pSpin[i] = (random.nextFloat() - 0.5f) * (mode == MODE_LEAVES ? 4.2f : 1.6f);
        switch (mode) {
            case MODE_LEAVES -> {
                pShape[i] = switch (random.nextInt(3)) {
                    case 0 -> WorldFx.MAPLE;
                    case 1 -> WorldFx.OAK;
                    default -> WorldFx.BIRCH;
                };
                // Rich realistic autumn palette: golden yellow, fiery orange, crimson red, dried amber-brown
                pColor[i] = switch (random.nextInt(6)) {
                    case 0 -> 0xFFEAB308; // golden yellow
                    case 1 -> 0xFFEA580C; // fiery orange
                    case 2 -> 0xFFC22B1E; // crimson maple
                    case 3 -> 0xFFD97706; // warm amber
                    case 4 -> 0xFF9C7238; // dried leaf tan
                    default -> 0xFF7D5A2D; // crisp dry brown
                };
                pSize[i] = 0.16f + random.nextFloat() * 0.13f;
                pvy[i] = -0.68f - random.nextFloat() * 0.45f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.7f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.7f;
                pLife[i] = 9f + random.nextFloat() * 5.5f;
            }
            case MODE_PETALS -> {
                // 75% notched sakura petals, 25% full 5-petal cherry blossoms (richer visible size)
                pShape[i] = random.nextInt(4) == 0 ? WorldFx.BLOSSOM : WorldFx.PETAL;
                pColor[i] = lerpColor(0xFFEC4899, 0xFFFFE4EE, random.nextFloat() * 0.78f);
                pSize[i] = pShape[i] == WorldFx.BLOSSOM
                        ? (0.20f + random.nextFloat() * 0.11f)
                        : (0.14f + random.nextFloat() * 0.09f);
                pvy[i] = -0.65f - random.nextFloat() * 0.4f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.5f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.5f;
                pLife[i] = 7f + random.nextFloat() * 4f;
            }
            case MODE_SNOW, MODE_BLIZZARD -> {
                pShape[i] = WorldFx.FLAKE;
                pColor[i] = lerpColor(0xFFFFFFFF, 0xFFDBEAFE, random.nextFloat());
                pSize[i] = 0.06f + random.nextFloat() * 0.07f;
                pvy[i] = mode == MODE_BLIZZARD ? -2.4f - random.nextFloat() * 1.4f : -1.0f - random.nextFloat() * 0.6f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.4f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.4f;
                pLife[i] = 6f + random.nextFloat() * 4f;
            }
            case MODE_EMBERS -> {
                pShape[i] = WorldFx.EMBER;
                pColor[i] = lerpColor(curPColA, curPColB, random.nextFloat());
                pSize[i] = 0.07f + random.nextFloat() * 0.06f;
                pvy[i] = 0.65f + random.nextFloat() * 0.9f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.4f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.4f;
                pLife[i] = 4f + random.nextFloat() * 3.5f;
            }
            case MODE_SANDSTORM -> {
                pShape[i] = WorldFx.MOTE;
                pColor[i] = lerpColor(0xFFF59E0B, 0xFFD97706, random.nextFloat());
                pSize[i] = 0.08f + random.nextFloat() * 0.14f;
                pvy[i] = -0.35f - random.nextFloat() * 0.35f;
                pvx[i] = 1.6f;
                pvz[i] = 0.4f;
                pLife[i] = 3.5f + random.nextFloat() * 2.5f;
            }
            case MODE_SPARKS -> {
                pShape[i] = WorldFx.SPARKLE;
                pColor[i] = lerpColor(curPColA, curPColB, random.nextFloat());
                pSize[i] = 0.07f + random.nextFloat() * 0.06f;
                pvy[i] = -0.3f + random.nextFloat() * 0.6f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.5f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.5f;
                pLife[i] = 4.5f + random.nextFloat() * 3f;
            }
            case MODE_UNDERWATER -> {
                pShape[i] = WorldFx.BUBBLE;
                pColor[i] = 0xFFA5F3FC;
                pSize[i] = 0.08f + random.nextFloat() * 0.07f;
                pvy[i] = 0.45f + random.nextFloat() * 0.5f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.2f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.2f;
                pLife[i] = 5f + random.nextFloat() * 4f;
            }
            case MODE_FIREFLIES -> {
                pShape[i] = WorldFx.ORB;
                // Warm golden-lime luminous fireflies (larger & richer than generic dust motes)
                pColor[i] = lerpColor(0xFFFDE047, 0xFFA3E635, random.nextFloat() * 0.72f);
                pSize[i] = 0.095f + random.nextFloat() * 0.075f;
                pvy[i] = (random.nextFloat() - 0.5f) * 0.18f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.35f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.35f;
                pLife[i] = 7.5f + random.nextFloat() * 5.0f;
                pTrailHead[i] = 0;
                pTrailLen[i] = 1;
                pTrailTimer[i] = 0f;
                int base = i * FIREFLY_TRAIL * 3;
                pTrail[base] = px[i];
                pTrail[base + 1] = py[i];
                pTrail[base + 2] = pz[i];
            }
            default -> {
                pShape[i] = WorldFx.MOTE;
                pColor[i] = lerpColor(curPColA, curPColB, random.nextFloat());
                pSize[i] = 0.06f + random.nextFloat() * 0.06f;
                pvy[i] = (random.nextFloat() - 0.5f) * 0.22f;
                pvx[i] = (random.nextFloat() - 0.5f) * 0.25f;
                pvz[i] = (random.nextFloat() - 0.5f) * 0.25f;
                pLife[i] = 6f + random.nextFloat() * 4f;
            }
        }
    }

    // ------------------------------------------------------------------ Sky-to-ground branching lightning

    private void tickAndRenderLightning(float dt, double cx, double cy, double cz) {
        if (!lightningEnabled.isEnabled()) {
            if (!bolts.isEmpty()) bolts.clear();
            flashStrength = 0f;
            return;
        }
        String mode = lightningMode.get();
        boolean activeWeather = weatherIsThunder() || mode.equals("Constant") || mode.equals("Often")
                || (presetApplies.isEnabled("Weather") && targetMood == MOOD_THUNDERSTORM)
                || (mc.world != null && mc.world.isThundering());
        if (activeWeather && mc.world != null) {
            nextBoltTimer -= dt;
            if (nextBoltTimer <= 0f) {
                float rate = Math.max(0.15f, lightningRate.getFloat() / 100f);
                float baseGap = switch (mode) {
                    case "Constant" -> 1.8f;
                    case "Often" -> 3.6f;
                    default -> 6.2f;
                };
                nextBoltTimer = (baseGap + random.nextFloat() * baseGap * 0.75f) / rate;
                double a = random.nextDouble() * Math.PI * 2;
                double dist = 22.0 + random.nextDouble() * 54.0;
                double tx = cx + Math.cos(a) * dist;
                double tz = cz + Math.sin(a) * dist;
                int topY = groundY(mc.world, (int) Math.floor(tx), (int) Math.floor(tz), (int) Math.floor(cy) + 32);
                spawnSkyBolt(tx, Math.max(cy - 12, topY), tz);
            }
        }

        float thick = boltThickness.getFloat();
        for (int b = bolts.size() - 1; b >= 0; b--) {
            Bolt bolt = bolts.get(b);
            bolt.age += dt;
            if (bolt.age >= bolt.life) {
                bolts.remove(b);
                continue;
            }
            float t = bolt.age;
            float bright;
            if (t < 0.06f) bright = 1f;
            else if (t < 0.11f) bright = 0.22f;
            else if (t < 0.19f) bright = 0.96f;
            else {
                float k = (t - 0.19f) / Math.max(0.05f, bolt.life - 0.19f);
                bright = (1f - k) * (1f - k) * (0.78f + 0.22f * (float) Math.sin(t * 95f + bolt.seed * 18f));
            }
            final float a = Math.max(0f, Math.min(1f, bright));
            for (int ch = 0; ch < bolt.channels.size(); ch++) {
                final int fch = ch;
                double[] pts = bolt.channels.get(ch);
                int n = bolt.counts.get(ch);
                float w = (ch == 0 ? 0.11f : ch <= 3 ? 0.062f : 0.032f) * thick;
                // 3-layer physical plasma discharge: razor white core, cyan-blue arc sheath, soft wide corona
                WorldFx.glow(2.8f);
                Tubes.tube(pts, n, false, w, 6, k -> alpha(0xFFFFFFFF, a * (fch == 0 ? 1f : 0.88f - 0.38f * k)), false);
                WorldFx.glow(1.9f);
                Tubes.tube(pts, n, false, w * 2.8f, 7, k -> alpha(0xFF7CB4FF, a * 0.42f * (fch == 0 ? 1f : 0.72f - 0.4f * k)), false);
                WorldFx.glow(1.3f);
                Tubes.tube(pts, n, false, w * 6.8f, 8, k -> alpha(0xFF4B7BFF, a * 0.13f * (fch == 0 ? 1f : 0.6f - 0.4f * k)), false);
            }
            WorldFx.glow(0f);
            WorldFx.ground(true, WorldFx.LIGHT_POOL, bolt.x, bolt.y + 0.05, bolt.z, 13.5f, 0f, alpha(0xFFB9CEFF, 0.78f * a));
        }
    }

    private void spawnSkyBolt(double tx, double ty, double tz) {
        double topY = ty + 74.0 + random.nextDouble() * 26.0;
        double sx = tx + (random.nextDouble() - 0.5) * 20.0;
        double sz = tz + (random.nextDouble() - 0.5) * 20.0;
        Bolt bolt = new Bolt(tx, ty, tz, random.nextFloat(), 0.52f + random.nextFloat() * 0.24f);
        double[] trunk = channel(sx, topY, sz, tx, ty, tz, 5, 1.45);
        int trunkCount = trunk.length / 3;
        bolt.channels.add(trunk);
        bolt.counts.add(trunkCount);

        // 3..4 primary forked branches + secondary hair-thin sub-twigs (real forked storm lightning)
        int branches = 3 + random.nextInt(2);
        for (int i = 0; i < branches; i++) {
            int idx = 4 + random.nextInt(Math.max(1, trunkCount - 12));
            double bx = trunk[idx * 3];
            double by = trunk[idx * 3 + 1];
            double bz = trunk[idx * 3 + 2];
            double ex = bx + (random.nextDouble() - 0.5) * 20.0;
            double ey = by - 14.0 - random.nextDouble() * 20.0;
            double ez = bz + (random.nextDouble() - 0.5) * 20.0;
            double[] br = channel(bx, by, bz, ex, ey, ez, 4, 1.32);
            int brCount = br.length / 3;
            bolt.channels.add(br);
            bolt.counts.add(brCount);
            if (brCount > 8 && i < 2) {
                int sidx = 3 + random.nextInt(Math.max(1, brCount - 6));
                double sbx = br[sidx * 3];
                double sby = br[sidx * 3 + 1];
                double sbz = br[sidx * 3 + 2];
                double[] twig = channel(sbx, sby, sbz,
                        sbx + (random.nextDouble() - 0.5) * 10.0,
                        sby - 7.0 - random.nextDouble() * 9.0,
                        sbz + (random.nextDouble() - 0.5) * 10.0, 3, 1.25);
                bolt.channels.add(twig);
                bolt.counts.add(twig.length / 3);
            }
        }
        bolts.add(bolt);
        if (lightningFlash.isEnabled()) {
            flashStrength = Math.min(1f, flashStrength + 0.92f);
        }
        // Subtle ionized strike sparks + ozone vapour (clean realism, no spammy shapes)
        for (int i = 0; i < 14; i++) {
            int p = eslot();
            double a = random.nextDouble() * Math.PI * 2;
            double v = 0.09 + random.nextDouble() * 0.24;
            eset(p, tx, ty + 0.22, tz, Math.cos(a) * v, 0.14 + random.nextDouble() * 0.26, Math.sin(a) * v, ty + 0.05);
            ekind[p] = i < 10 ? WorldFx.SPARK : WorldFx.WIND_MIST;
            ecolor[p] = i < 10 ? (random.nextBoolean() ? 0xFFF4F8FF : 0xFF93B4FF) : 0x60CFE2FF;
            eage[p * 3 + 1] = i < 10 ? (0.42f + random.nextFloat() * 0.45f) : (1.1f + random.nextFloat() * 0.6f);
            eheavy[p] = i < 10;
        }
        if (wetWorldActive()) {
            zombie.client.render.world.WetRipples.add(tx, tz, 1.4f);
        }
    }

    private double[] channel(double x0, double y0, double z0, double x1, double y1, double z1, int levels, double rough) {
        int n = (1 << levels) + 1;
        double[] p = new double[n * 3];
        p[0] = x0; p[1] = y0; p[2] = z0;
        p[(n - 1) * 3] = x1; p[(n - 1) * 3 + 1] = y1; p[(n - 1) * 3 + 2] = z1;
        double len = Math.sqrt((x1 - x0) * (x1 - x0) + (y1 - y0) * (y1 - y0) + (z1 - z0) * (z1 - z0));
        double offset = len * 0.11 * rough;
        for (int step = n - 1; step > 1; step /= 2) {
            for (int i = 0; i + step < n; i += step) {
                int m = i + step / 2;
                for (int k = 0; k < 3; k++) {
                    p[m * 3 + k] = (p[i * 3 + k] + p[(i + step) * 3 + k]) * 0.5
                            + (random.nextDouble() - 0.5) * offset * (k == 1 ? 0.5 : 1.0);
                }
            }
            offset *= 0.55;
        }
        return p;
    }

    // ------------------------------------------------------------------ Event particles simulation & rendering

    private void burstEvent(Entity entity) {
        int n = hitAmount.getInt();
        double cx = entity.getX();
        double cy = entity.getY() + entity.getHeight() * 0.6;
        double cz = entity.getZ();
        float sp = eventSpeed.getFloat();
        for (int i = 0; i < n; i++) {
            int p = eslot();
            double yaw = random.nextDouble() * Math.PI * 2;
            double up = 0.15 + random.nextDouble() * 0.8;
            double v = (0.05 + random.nextDouble() * 0.12) * sp * jitter(0.5f);
            eset(p, cx + (random.nextDouble() - 0.5) * entity.getWidth(),
                    cy + (random.nextDouble() - 0.5) * entity.getHeight() * 0.5,
                    cz + (random.nextDouble() - 0.5) * entity.getWidth(),
                    Math.cos(yaw) * v, up * v * 1.6, Math.sin(yaw) * v, entity.getY() + 0.05);
        }
    }

    private void spawnSteps(Entity player) {
        int n = stepAmount.getInt();
        float sp = eventSpeed.getFloat();
        for (int i = 0; i < n; i++) {
            int p = eslot();
            double a = random.nextDouble() * Math.PI * 2;
            double v = (0.01 + random.nextDouble() * 0.03) * sp;
            eset(p, player.getX() + Math.cos(a) * 0.25, player.getY() + 0.05, player.getZ() + Math.sin(a) * 0.25,
                    Math.cos(a) * v, 0.04 + random.nextDouble() * 0.06 * sp, Math.sin(a) * v, player.getY() + 0.02);
            eage[p * 3 + 1] *= 0.6f;
            eage[p * 3 + 2] *= 0.6f;
        }
    }

    private void spawnJumpRing(Entity player) {
        int n = jumpAmount.getInt();
        float sp = eventSpeed.getFloat();
        double phase = random.nextDouble() * Math.PI * 2;
        for (int i = 0; i < n; i++) {
            int p = eslot();
            double a = phase + i * Math.PI * 2 / n + (random.nextDouble() - 0.5) * 0.3;
            double v = (0.07 + random.nextDouble() * 0.04) * sp;
            eset(p, player.getX() + Math.cos(a) * 0.3, player.getY() + 0.05, player.getZ() + Math.sin(a) * 0.3,
                    Math.cos(a) * v, 0.02 + random.nextDouble() * 0.04, Math.sin(a) * v, player.getY() + 0.02);
            eage[p * 3 + 1] *= 0.7f;
            eage[p * 3 + 2] *= 0.75f;
        }
    }

    private void renderEventParticles(float dt) {
        if (ecount == 0) return;
        float k = dt * 20f;
        double drag = Math.pow(0.94, k);
        boolean gravOn = eventGravity.isEnabled();
        float base = eventSize.getFloat();
        boolean addGlow = eventGlow.isEnabled();
        if (addGlow) WorldFx.glow(0.8f);
        for (int i = 0; i < ecount; i++) {
            eage[i * 3] += dt;
            if (eage[i * 3] >= eage[i * 3 + 1]) {
                ecount--;
                ecopy(ecount, i);
                i--;
                continue;
            }
            int j = i * 3;
            if (gravOn || eheavy[i]) {
                // Water droplets fall at full gravity (~9.6 b/s^2 in velocity units); sparks/dust drift far lighter
                evel[j + 1] -= (ekind[i] == WorldFx.DROP ? 0.024 : 0.012) * k;
            }
            evel[j] *= drag;
            evel[j + 1] *= drag;
            evel[j + 2] *= drag;
            double nx = epos[j] + evel[j] * k;
            double ny = epos[j + 1] + evel[j + 1] * k;
            double nz = epos[j + 2] + evel[j + 2] * k;
            if (blockSolid(i, nx, ny, nz)) {
                // Droplets splash to rest on impact (tiny rebound only); dry particles bounce as before
                evel[j + 1] = Math.abs(evel[j + 1]) * (ekind[i] == WorldFx.DROP ? 0.16 : 0.42);
                evel[j] *= 0.65;
                evel[j + 2] *= 0.65;
                ny = epos[j + 1];
            } else {
                epos[j] = nx;
                epos[j + 1] = ny;
                epos[j + 2] = nz;
            }
            erot[i * 2] += erot[i * 2 + 1] * dt;
            float t = eage[i * 3] / Math.max(0.05f, eage[i * 3 + 1]);
            float fade = t < 0.08f ? t / 0.08f : 1f - Math.max(0f, (t - 0.55f) / 0.45f);
            float s = base * eage[i * 3 + 2] * (1f - 0.35f * t);
            int c = alpha(ecolor[i], fade);
            int kd = ekind[i];
            if (kd == WorldFx.RING) {
                // Delicate translucent water ripple ring lying flat inside WetWorld puddles
                float grow = base * eage[i * 3 + 2] * (0.30f + 1.65f * t);
                float ringAlpha = (1f - t) * (1f - t);
                WorldFx.ground(false, WorldFx.RING, epos[j], epos[j + 1], epos[j + 2], grow, 0f, alpha(ecolor[i], ringAlpha));
            } else if (kd == WorldFx.SPARK) {
                double len = 2.4 * s;
                double vx = evel[j], vy = evel[j + 1], vz = evel[j + 2];
                double l = Math.max(1e-4, Math.sqrt(vx * vx + vy * vy + vz * vz));
                WorldFx.streak(true, WorldFx.SPARK,
                        epos[j] - vx / l * len, epos[j + 1] - vy / l * len, epos[j + 2] - vz / l * len,
                        epos[j], epos[j + 1], epos[j + 2], s * 0.6f, c, c);
            } else if (kd == WorldFx.BUBBLE) {
                WorldFx.refract(true);
                WorldFx.param(t > 0.9f ? (t - 0.9f) / 0.1f : 0f, eage[i * 3 + 2] * 37f, 1f);
                WorldFx.billboard(false, kd, epos[j], epos[j + 1], epos[j + 2], s * 1.15f, 0f, c);
                WorldFx.resetParam();
                WorldFx.refract(false);
            } else {
                boolean add = addGlow || kd == WorldFx.ORB || kd == WorldFx.EMBER || kd == WorldFx.CROSS || kd == WorldFx.SPIKE;
                WorldFx.billboard(add, kd, epos[j], epos[j + 1], epos[j + 2], s, erot[i * 2], c);
            }
        }
        WorldFx.glow(0f);
    }

    private float jitter(float range) {
        return 1f + (random.nextFloat() * 2f - 1f) * (eventRandom.getFloat() / 100f * range);
    }

    private int eslot() {
        int p = ecount < MAX_EVENTS ? ecount++ : random.nextInt(MAX_EVENTS);
        ecell[p] = Long.MIN_VALUE;
        return p;
    }

    private void eset(int p, double x, double y, double z, double vx, double vy, double vz, double floorY) {
        epos[p * 3] = x; epos[p * 3 + 1] = y; epos[p * 3 + 2] = z;
        evel[p * 3] = vx; evel[p * 3 + 1] = vy; evel[p * 3 + 2] = vz;
        efloor[p] = floorY;
        erot[p * 2] = random.nextFloat() * 6.283f;
        erot[p * 2 + 1] = (random.nextFloat() - 0.5f) * 8f * jitter(0.9f);
        eage[p * 3] = 0f;
        eage[p * 3 + 1] = eventLife.getFloat() * jitter(0.45f);
        eage[p * 3 + 2] = Math.max(0.25f, jitter(0.6f));
        ekind[p] = pickEventShape();
        ecolor[p] = gradient(random.nextFloat());
        eheavy[p] = false;
    }

    private int pickEventShape() {
        int mask = 0;
        for (int i = 0; i < EVENT_TYPES.size(); i++) {
            if (eventTypes.isEnabled(EVENT_TYPES.get(i))) mask |= 1 << i;
        }
        if (mask != activeShapeMask) {
            activeShapeMask = mask;
            if (activeShapes.length < EVENT_TYPES.size()) activeShapes = new int[EVENT_TYPES.size()];
            activeShapeCount = 0;
            for (int i = 0; i < EVENT_TYPES.size(); i++) {
                if ((mask & (1 << i)) == 0) continue;
                activeShapes[activeShapeCount++] = switch (EVENT_TYPES.get(i)) {
                    case "Hearts" -> WorldFx.HEART;
                    case "Sparks" -> WorldFx.SPARK;
                    case "Orbs" -> WorldFx.ORB;
                    case "Snowflakes" -> WorldFx.FLAKE;
                    case "Embers" -> WorldFx.EMBER;
                    case "Petals" -> WorldFx.PETAL;
                    case "Shards" -> WorldFx.DIAMOND;
                    case "Bubbles" -> WorldFx.BUBBLE;
                    case "Crosses" -> WorldFx.CROSS;
                    case "Spikes" -> WorldFx.SPIKE;
                    default -> WorldFx.STAR;
                };
            }
        }
        return activeShapeCount == 0 ? WorldFx.SPARK : activeShapes[random.nextInt(activeShapeCount)];
    }

    private boolean blockSolid(int i, double x, double y, double z) {
        int bx = (int) Math.floor(x), by = (int) Math.floor(y), bz = (int) Math.floor(z);
        long key = BlockPos.asLong(bx, by, bz);
        int b = i * 6;
        if (ecell[i] != key) {
            ecell[i] = key;
            ebox[b] = 1f;
            ebox[b + 3] = 0f;
            cursor.set(bx, by, bz);
            BlockState state = mc.world.getBlockState(cursor);
            if (!state.isAir()) {
                VoxelShape shape = state.getCollisionShape(mc.world, cursor);
                if (!shape.isEmpty()) {
                    ebox[b] = (float) shape.getMin(Direction.Axis.X);
                    ebox[b + 1] = (float) shape.getMin(Direction.Axis.Y);
                    ebox[b + 2] = (float) shape.getMin(Direction.Axis.Z);
                    ebox[b + 3] = (float) shape.getMax(Direction.Axis.X);
                    ebox[b + 4] = (float) shape.getMax(Direction.Axis.Y);
                    ebox[b + 5] = (float) shape.getMax(Direction.Axis.Z);
                }
            }
        }
        if (ebox[b] > ebox[b + 3]) return false;
        double lx = x - bx, ly = y - by, lz = z - bz;
        return lx >= ebox[b] && lx <= ebox[b + 3] && ly >= ebox[b + 1] && ly <= ebox[b + 4]
                && lz >= ebox[b + 2] && lz <= ebox[b + 5];
    }

    private void ecopy(int from, int to) {
        if (from == to) return;
        System.arraycopy(epos, from * 3, epos, to * 3, 3);
        System.arraycopy(evel, from * 3, evel, to * 3, 3);
        System.arraycopy(eage, from * 3, eage, to * 3, 3);
        System.arraycopy(erot, from * 2, erot, to * 2, 2);
        efloor[to] = efloor[from];
        ekind[to] = ekind[from];
        ecolor[to] = ecolor[from];
        eheavy[to] = eheavy[from];
        ecell[to] = ecell[from];
        System.arraycopy(ebox, from * 6, ebox, to * 6, 6);
    }

    // Avoid per-frame full-res groundY thrashing when particles are far above ground
    private int groundY(ClientWorld world, int x, int z, int maxY) {
        int start = Math.min(world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z), maxY);
        int minY = Math.max(world.getBottomY(), start - 16);
        for (int y = start; y >= minY; y--) {
            cursor.set(x, y - 1, z);
            BlockState st = world.getBlockState(cursor);
            if (!st.isAir() && !st.getCollisionShape(world, cursor).isEmpty()) {
                return y - 1 + (int) Math.round(st.getCollisionShape(world, cursor).getMax(Direction.Axis.Y));
            }
        }
        return start;
    }

    private static float smooth(float a, float b, float x) {
        float t = Math.max(0f, Math.min(1f, (x - a) / (b - a)));
        return t * t * (3f - 2f * t);
    }

    private static int lerpColor(int a, int b, float t) {
        t = Math.max(0f, Math.min(1f, t));
        int ar = (a >> 16) & 0xFF, ag = (a >> 8) & 0xFF, ab = a & 0xFF;
        int br = (b >> 16) & 0xFF, bg = (b >> 8) & 0xFF, bb = b & 0xFF;
        return 0xFF000000 | ((int) (ar + (br - ar) * t) << 16)
                | ((int) (ag + (bg - ag) * t) << 8) | (int) (ab + (bb - ab) * t);
    }
}
