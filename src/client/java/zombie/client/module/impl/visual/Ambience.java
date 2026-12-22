package zombie.client.module.impl.visual;

import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import org.joml.Vector4f;
import zombie.client.combat.TotemPops;
import zombie.client.module.impl.Optimazer;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.fx.FxEvents;
import zombie.client.render.fx.WorldFx;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;

/**
 * Ambience: photorealistic world atmosphere, procedural 3D sky dome, weather storms,
 * single-pass cinema post-processing and zero-GC 3D world particles.
 *
 * <p>Sky scenes rendered by {@code AmbienceSkyPass} ({@code ambience_sky.fsh}):
 * Black Hole (relativistic Gargantua), Sandstorm, Blizzard, Morning Dawn, Aurora Borealis,
 * Blood Eclipse, Sakura Dawn, Tokyo Rain, Amber Sunset and Supernova.
 * Classic film presets (VHS 2004, B&amp;W Cinema) grade the vanilla sky directly.
 */
public final class Ambience extends VisualModule implements FxEvents.Listener {
    private static Ambience instance;

    private static final int MAX_PARTICLES = 620;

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
    public static final int SKY_SUPERNOVA = 10;

    // Particle simulation modes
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

    private final ModeSetting preset = add(new ModeSetting("Preset", "Auto",
            "Auto", "Black Hole", "Sandstorm", "Blizzard", "Morning Dawn",
            "Aurora Borealis", "Blood Eclipse", "Sakura Dawn", "Tokyo Rain",
            "Amber Sunset", "Supernova", "VHS 2004", "B&W Cinema")
            .describe("Auto shifts smoothly with your biome, dimension, weather and time of day"));
    private final BoolSetting skyDome = add(new BoolSetting("Sky dome", true)
            .describe("Draws procedural 3D skies (Black Hole, Dawn, Aurora, Eclipse, Storms) behind terrain"));
    private final NumberSetting skyYaw = add(new NumberSetting("Sky yaw", 180, 0, 360, 5).suffix("°")
            .visibleWhen(skyDome::isEnabled)
            .describe("Rotates the hero sky feature (black hole, sun, eclipse) around the horizon"));
    private final NumberSetting intensity = add(new NumberSetting("Intensity", 100, 0, 150, 5).suffix("%")
            .describe("Overall strength of the atmosphere color grading"));
    private final BoolSetting fogEnabled = add(new BoolSetting("Atmosphere fog", true)
            .describe("Tints and softens distance fog to match the chosen mood"));
    private final NumberSetting fogDensity = add(new NumberSetting("Fog density", 50, 0, 100, 5).suffix("%")
            .visibleWhen(fogEnabled::isEnabled)
            .describe("How strongly the fog blends toward the atmosphere"));

    private final BoolSetting worldParticles = add(new BoolSetting("World particles", true)
            .describe("Atmospheric 3D particles drifting or storming around you in the world"));
    private final ModeSetting particleMode = add(new ModeSetting("Particle mode", "Auto",
            "Auto", "Fireflies", "Petals", "Snow", "Blizzard snow", "Sandstorm dust",
            "Embers & Ash", "Leaves", "Dust & Orbs", "Sparks")
            .visibleWhen(worldParticles::isEnabled)
            .describe("Auto picks particles matching the active preset, biome and weather"));
    private final NumberSetting particleAmount = add(new NumberSetting("Particle amount", 80, 10, 150, 5).suffix("%")
            .visibleWhen(worldParticles::isEnabled));
    private final NumberSetting particleRadius = add(new NumberSetting("Particle radius", 19, 8, 32, 1).suffix(" бл")
            .visibleWhen(worldParticles::isEnabled));
    private final NumberSetting wind = add(new NumberSetting("Wind", 40, 0, 100, 5).suffix("%")
            .visibleWhen(worldParticles::isEnabled)
            .describe("Gentle swirling drift across all atmospheric particles"));

    private final BoolSetting lightShafts = add(new BoolSetting("Light shafts", true)
            .describe("Soft diagonal atmospheric glow rays in the upper frame"));
    private final NumberSetting vignette = add(new NumberSetting("Vignette", 28, 0, 100, 5).suffix("%")
            .describe("Gentle tinted framing around screen edges"));
    private final NumberSetting grain = add(new NumberSetting("Film grain", 10, 0, 100, 2).suffix("%")
            .describe("Ultra-fine cinema grain that prevents sky and fog banding"));
    private final NumberSetting chromatic = add(new NumberSetting("Chromatic", 0, 0, 100, 5).suffix("%")
            .describe("Edge-only RGB fringe; the center crosshair stays razor sharp"));
    private final BoolSetting impactPulse = add(new BoolSetting("Impact pulse", true)
            .describe("Subtle edge vignette and chromatic kick on big hits, kills and totem pops"));

    /** Mood palette definition (pure primitive data — zero GC while blending). */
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
        final int colA, colB;
        final int particleMode;
        final float grainHint, chromaHint;

        Mood(int skyMode, float sat, float contrast, float fade,
             float shR, float shG, float shB,
             float hiR, float hiG, float hiB,
             float tintR, float tintG, float tintB, float tintAmt,
             float shaftR, float shaftG, float shaftB, float shaftMul,
             float vigR, float vigG, float vigB,
             float fogR, float fogG, float fogB, float fogPush,
             float hazeAmt, float hazeR, float hazeG, float hazeB,
             int colA, int colB, int particleMode,
             float grainHint, float chromaHint) {
            this.skyMode = skyMode;
            this.sat = sat; this.contrast = contrast; this.fade = fade;
            this.shR = shR; this.shG = shG; this.shB = shB;
            this.hiR = hiR; this.hiG = hiG; this.hiB = hiB;
            this.tintR = tintR; this.tintG = tintG; this.tintB = tintB; this.tintAmt = tintAmt;
            this.shaftR = shaftR; this.shaftG = shaftG; this.shaftB = shaftB; this.shaftMul = shaftMul;
            this.vigR = vigR; this.vigG = vigG; this.vigB = vigB;
            this.fogR = fogR; this.fogG = fogG; this.fogB = fogB; this.fogPush = fogPush;
            this.hazeAmt = hazeAmt; this.hazeR = hazeR; this.hazeG = hazeG; this.hazeB = hazeB;
            this.colA = colA; this.colB = colB;
            this.particleMode = particleMode;
            this.grainHint = grainHint; this.chromaHint = chromaHint;
        }
    }

    private static final Mood MOOD_FOREST = new Mood(
            SKY_MORNING_DAWN, 1.06f, 1.05f, 0.015f,
            -0.015f, 0.01f, 0.02f, 0.03f, 0.025f, -0.015f,
            0.46f, 0.62f, 0.50f, 0.07f,
            0.98f, 0.88f, 0.62f, 0.72f,
            0.03f, 0.05f, 0.04f,
            0.55f, 0.65f, 0.62f, 0.35f,
            0f, 0f, 0f, 0f,
            0xFFD9F99D, 0xFF5EEAD4, MODE_FIREFLIES, 0f, 0f);

    private static final Mood MOOD_BLACK_HOLE = new Mood(
            SKY_BLACK_HOLE, 1.06f, 1.15f, 0.01f,
            -0.02f, -0.015f, 0.03f, 0.075f, 0.032f, -0.02f,
            0.22f, 0.16f, 0.28f, 0.12f,
            1.00f, 0.68f, 0.30f, 0.36f,
            0.015f, 0.01f, 0.025f,
            0.045f, 0.038f, 0.068f, 0.92f,
            0f, 0f, 0f, 0f,
            0xFFFDBA74, 0xFFFEF3C7, MODE_EMBERS, 0.05f, 0.08f);

    private static final Mood MOOD_SANDSTORM = new Mood(
            SKY_SANDSTORM, 1.12f, 0.96f, 0.055f,
            0.06f, 0.01f, -0.045f, 0.07f, 0.03f, -0.045f,
            0.84f, 0.52f, 0.24f, 0.28f,
            1.00f, 0.68f, 0.30f, 0.62f,
            0.22f, 0.10f, 0.03f,
            0.78f, 0.48f, 0.24f, 0.95f,
            0.72f, 0.78f, 0.49f, 0.26f,
            0xFFF59E0B, 0xFFB45309, MODE_SANDSTORM, 0.12f, 0f);

    private static final Mood MOOD_BLIZZARD = new Mood(
            SKY_BLIZZARD, 0.72f, 0.97f, 0.055f,
            -0.025f, 0.005f, 0.055f, 0.01f, 0.025f, 0.045f,
            0.76f, 0.84f, 0.94f, 0.26f,
            0.84f, 0.92f, 1.00f, 0.40f,
            0.20f, 0.27f, 0.36f,
            0.78f, 0.85f, 0.93f, 0.95f,
            0.68f, 0.82f, 0.89f, 0.96f,
            0xFFFFFFFF, 0xFFBFDBFE, MODE_BLIZZARD, 0.08f, 0f);

    private static final Mood MOOD_MORNING_DAWN = new Mood(
            SKY_MORNING_DAWN, 1.12f, 1.06f, 0.025f,
            -0.01f, 0.005f, 0.035f, 0.075f, 0.04f, -0.025f,
            0.96f, 0.74f, 0.56f, 0.15f,
            1.00f, 0.82f, 0.52f, 1.15f,
            0.09f, 0.06f, 0.08f,
            0.90f, 0.72f, 0.58f, 0.42f,
            0f, 0f, 0f, 0f,
            0xFFFEF08A, 0xFFFDBA74, MODE_DUST, 0.03f, 0f);

    private static final Mood MOOD_AURORA = new Mood(
            SKY_AURORA, 1.14f, 1.12f, 0.02f,
            -0.03f, 0.02f, 0.055f, 0.01f, 0.06f, 0.055f,
            0.16f, 0.48f, 0.52f, 0.15f,
            0.28f, 0.96f, 0.72f, 0.75f,
            0.01f, 0.05f, 0.07f,
            0.08f, 0.22f, 0.28f, 0.42f,
            0f, 0f, 0f, 0f,
            0xFF6EE7B7, 0xFFA78BFA, MODE_SNOW, 0.06f, 0f);

    private static final Mood MOOD_BLOOD_ECLIPSE = new Mood(
            SKY_BLOOD_ECLIPSE, 1.16f, 1.18f, 0.02f,
            0.07f, -0.02f, -0.025f, 0.085f, 0.01f, -0.035f,
            0.78f, 0.16f, 0.14f, 0.20f,
            1.00f, 0.26f, 0.14f, 0.68f,
            0.11f, 0.01f, 0.01f,
            0.36f, 0.08f, 0.07f, 0.62f,
            0.14f, 0.45f, 0.09f, 0.07f,
            0xFFEF4444, 0xFFFB923C, MODE_EMBERS, 0.09f, 0.12f);

    private static final Mood MOOD_SAKURA_DAWN = new Mood(
            SKY_SAKURA_DAWN, 1.10f, 1.04f, 0.03f,
            0.025f, -0.01f, 0.03f, 0.065f, 0.025f, 0.045f,
            0.98f, 0.74f, 0.84f, 0.15f,
            1.00f, 0.84f, 0.90f, 0.95f,
            0.11f, 0.05f, 0.09f,
            0.92f, 0.76f, 0.82f, 0.36f,
            0f, 0f, 0f, 0f,
            0xFFF9A8D4, 0xFFFDE68A, MODE_PETALS, 0.03f, 0f);

    private static final Mood MOOD_TOKYO_RAIN = new Mood(
            SKY_TOKYO_RAIN, 1.18f, 1.13f, 0.02f,
            -0.025f, -0.01f, 0.085f, 0.06f, -0.005f, 0.065f,
            0.36f, 0.26f, 0.76f, 0.18f,
            0.28f, 0.86f, 1.00f, 0.80f,
            0.03f, 0.02f, 0.10f,
            0.16f, 0.16f, 0.36f, 0.56f,
            0f, 0f, 0f, 0f,
            0xFF38BDF8, 0xFFE879F9, MODE_SPARKS, 0.08f, 0.20f);

    private static final Mood MOOD_AMBER_SUNSET = new Mood(
            SKY_AMBER_SUNSET, 1.15f, 1.09f, 0.025f,
            0.05f, -0.008f, -0.03f, 0.08f, 0.03f, -0.04f,
            0.96f, 0.56f, 0.26f, 0.17f,
            1.00f, 0.68f, 0.32f, 1.15f,
            0.12f, 0.04f, 0.02f,
            0.88f, 0.46f, 0.24f, 0.46f,
            0f, 0f, 0f, 0f,
            0xFFFBBF24, 0xFFFB7185, MODE_DUST, 0.04f, 0f);

    private static final Mood MOOD_SUPERNOVA = new Mood(
            SKY_SUPERNOVA, 1.22f, 1.14f, 0.015f,
            -0.02f, 0.01f, 0.065f, 0.05f, 0.03f, 0.075f,
            0.34f, 0.62f, 0.86f, 0.15f,
            0.50f, 0.90f, 1.00f, 0.85f,
            0.03f, 0.02f, 0.08f,
            0.14f, 0.12f, 0.28f, 0.40f,
            0f, 0f, 0f, 0f,
            0xFF22D3EE, 0xFFE879F9, MODE_SPARKS, 0.06f, 0.16f);

    private static final Mood MOOD_VHS = new Mood(
            SKY_NONE, 0.90f, 1.02f, 0.085f,
            -0.015f, 0.02f, 0.035f, 0.055f, 0.02f, -0.02f,
            0.80f, 0.74f, 0.62f, 0.12f,
            0.98f, 0.88f, 0.72f, 0.50f,
            0.07f, 0.05f, 0.06f,
            0.56f, 0.52f, 0.48f, 0.25f,
            0f, 0f, 0f, 0f,
            0xFFFDE68A, 0xFF93C5FD, MODE_DUST, 0.36f, 0.48f);

    private static final Mood MOOD_BW = new Mood(
            SKY_NONE, 0.0f, 1.24f, 0.035f,
            0f, 0f, 0f, 0f, 0f, 0f,
            0.5f, 0.5f, 0.5f, 0f,
            0.92f, 0.92f, 0.92f, 0.65f,
            0.01f, 0.01f, 0.01f,
            0.52f, 0.52f, 0.52f, 0.28f,
            0f, 0f, 0f, 0f,
            0xFFF8FAFC, 0xFF94A3B8, MODE_DUST, 0.28f, 0f);

    // Smoothly interpolated live mood state (zero allocations per frame)
    private float curSat = 1f, curContrast = 1f, curFade;
    private float curShR, curShG, curShB;
    private float curHiR, curHiG, curHiB;
    private float curTintR, curTintG, curTintB, curTintAmt;
    private float curShaftR, curShaftG, curShaftB, curShaftMul;
    private float curVigR, curVigG, curVigB;
    private float curFogR, curFogG, curFogB, curFogPush;
    private float curHaze, curHazeR, curHazeG, curHazeB;
    private float curGrainHint, curChromaHint;
    private Mood targetMood = MOOD_FOREST;
    private boolean moodInit;
    private long lastBiomeCheckNs;
    private long lastFrameNs;
    private long lastShotPollNs;
    private String lastShotToken = "";
    private float pulse;
    private int activeParticleMode = MODE_FIREFLIES;
    private int lastBuiltMode = -1;
    private net.minecraft.client.world.ClientWorld lastWorld;
    private CloudRenderMode savedClouds;

    // Zero-GC particle pool (fixed primitive arrays)
    private final double[] px = new double[MAX_PARTICLES];
    private final double[] py = new double[MAX_PARTICLES];
    private final double[] pz = new double[MAX_PARTICLES];
    private final float[] vx = new float[MAX_PARTICLES];
    private final float[] vy = new float[MAX_PARTICLES];
    private final float[] vz = new float[MAX_PARTICLES];
    private final float[] pSize = new float[MAX_PARTICLES];
    private final float[] pRot = new float[MAX_PARTICLES];
    private final float[] pSpin = new float[MAX_PARTICLES];
    private final float[] pPhase = new float[MAX_PARTICLES];
    private final float[] pSpeed = new float[MAX_PARTICLES];
    private final float[] pLife = new float[MAX_PARTICLES];
    private final float[] pMaxLife = new float[MAX_PARTICLES];
    private final byte[] pShape = new byte[MAX_PARTICLES];
    private final int[] pColor = new int[MAX_PARTICLES];
    private final Random rng = new Random();
    private boolean poolInit;

    public Ambience() {
        super("Ambience", "Photorealistic sky dome, storms, color grading, fog mood and 3D world particles", false);
        instance = this;
        FxEvents.register(this);
        TotemPops.listen(this::onTotem);
    }

    public static Ambience active() {
        Ambience self = instance;
        return self != null && self.isEnabled() && mc.world != null ? self : null;
    }

    @Override
    public String getSuffix() {
        return isEnabled() ? preset.get() : "";
    }

    @Override
    public boolean wantsEvents() {
        return isEnabled() && impactPulse.isEnabled();
    }

    @Override
    protected void onEnable() {
        moodInit = false;
        poolInit = false;
        lastFrameNs = 0L;
        lastBiomeCheckNs = 0L;
    }

    @Override
    protected void onDisable() {
        poolInit = false;
        pulse = 0f;
        lastBuiltMode = -1;
        restoreVanillaClouds();
    }

    private void syncVanillaClouds() {
        if (mc.options == null) {
            return;
        }
        boolean wantHidden = skyDome.isEnabled() && skyMode() != SKY_NONE && skyStrength() > 0.25f;
        if (wantHidden) {
            CloudRenderMode current = mc.options.getCloudRenderMode().getValue();
            if (current != CloudRenderMode.OFF) {
                if (savedClouds == null) {
                    savedClouds = current;
                }
                mc.options.getCloudRenderMode().setValue(CloudRenderMode.OFF);
            }
        } else {
            restoreVanillaClouds();
        }
    }

    private void restoreVanillaClouds() {
        if (savedClouds != null && mc.options != null) {
            mc.options.getCloudRenderMode().setValue(savedClouds);
        }
        savedClouds = null;
    }

    // ------------------------------------------------------------------ combat pulse hooks

    @Override
    public void onDamage(LivingEntity entity, float amount, boolean ours) {
        if (!impactPulse.isEnabled() || amount < 2f) {
            return;
        }
        if (entity == mc.player) {
            pulse = Math.min(1f, Math.max(pulse, 0.35f + Math.min(0.45f, amount / 14f)));
        } else if (ours && amount >= 6f) {
            pulse = Math.min(1f, Math.max(pulse, 0.42f));
        }
    }

    @Override
    public void onDeath(LivingEntity entity, boolean ours) {
        if (impactPulse.isEnabled() && ours) {
            pulse = 1f;
        }
    }

    private void onTotem(Entity entity) {
        if (isEnabled() && impactPulse.isEnabled()) {
            pulse = Math.max(pulse, entity == mc.player ? 1f : 0.72f);
        }
    }

    // ------------------------------------------------------------------ optional shot-switch hook (inert unless file exists)

    private void pollShotPreset(long now) {
        if (now - lastShotPollNs < 750_000_000L) {
            return;
        }
        lastShotPollNs = now;
        try {
            Path p = mc.runDirectory.toPath().resolve("config/zombie/ambience_shot.txt");
            if (!Files.isRegularFile(p)) {
                return;
            }
            String token = Files.readString(p, StandardCharsets.UTF_8).trim();
            if (token.isEmpty() || token.equals(lastShotToken)) {
                return;
            }
            lastShotToken = token;
            String[] parts = token.split("\\|");
            preset.set(parts[0].trim());
            if (parts.length > 1) {
                String yawToken = parts[1].trim();
                if ("cam".equalsIgnoreCase(yawToken) && mc.player != null) {
                    double yaw = ((mc.player.getYaw() + 180.0) % 360.0 + 360.0) % 360.0;
                    skyYaw.set(yaw);
                } else {
                    try {
                        skyYaw.set(Double.parseDouble(yawToken));
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            targetMood = resolveMood();
            moodInit = false;
            poolInit = false;
            lastBuiltMode = -1;
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ mood resolution & smoothing

    private void updateMood(long now) {
        if (mc.world == null || mc.player == null) {
            return;
        }
        pollShotPreset(now);
        if (now - lastBiomeCheckNs > 1_200_000_000L || !moodInit) {
            lastBiomeCheckNs = now;
            targetMood = resolveMood();
        }
        float dt = lastFrameNs == 0L ? 0.016f : Math.min(0.1f, Math.max(0.001f, (now - lastFrameNs) / 1.0e9f));
        lastFrameNs = now;
        float k = moodInit ? (1f - (float) Math.exp(-dt * 2.6f)) : 1f;
        moodInit = true;

        Mood m = targetMood;
        curSat += (m.sat - curSat) * k;
        curContrast += (m.contrast - curContrast) * k;
        curFade += (m.fade - curFade) * k;
        curShR += (m.shR - curShR) * k;
        curShG += (m.shG - curShG) * k;
        curShB += (m.shB - curShB) * k;
        curHiR += (m.hiR - curHiR) * k;
        curHiG += (m.hiG - curHiG) * k;
        curHiB += (m.hiB - curHiB) * k;
        curTintR += (m.tintR - curTintR) * k;
        curTintG += (m.tintG - curTintG) * k;
        curTintB += (m.tintB - curTintB) * k;
        curTintAmt += (m.tintAmt - curTintAmt) * k;
        curShaftR += (m.shaftR - curShaftR) * k;
        curShaftG += (m.shaftG - curShaftG) * k;
        curShaftB += (m.shaftB - curShaftB) * k;
        curShaftMul += (m.shaftMul - curShaftMul) * k;
        curVigR += (m.vigR - curVigR) * k;
        curVigG += (m.vigG - curVigG) * k;
        curVigB += (m.vigB - curVigB) * k;
        curFogR += (m.fogR - curFogR) * k;
        curFogG += (m.fogG - curFogG) * k;
        curFogB += (m.fogB - curFogB) * k;
        curFogPush += (m.fogPush - curFogPush) * k;
        curHaze += (m.hazeAmt - curHaze) * k;
        curHazeR += (m.hazeR - curHazeR) * k;
        curHazeG += (m.hazeG - curHazeG) * k;
        curHazeB += (m.hazeB - curHazeB) * k;
        curGrainHint += (m.grainHint - curGrainHint) * k;
        curChromaHint += (m.chromaHint - curChromaHint) * k;

        if (pulse > 0f) {
            pulse = Math.max(0f, pulse - dt * 3.4f);
        }

        syncVanillaClouds();

        int wantedMode = switch (particleMode.get()) {
            case "Fireflies" -> MODE_FIREFLIES;
            case "Petals" -> MODE_PETALS;
            case "Snow" -> MODE_SNOW;
            case "Blizzard snow" -> MODE_BLIZZARD;
            case "Sandstorm dust" -> MODE_SANDSTORM;
            case "Embers & Ash" -> MODE_EMBERS;
            case "Leaves" -> MODE_LEAVES;
            case "Dust & Orbs" -> MODE_DUST;
            case "Sparks" -> MODE_SPARKS;
            default -> m.particleMode;
        };
        if (mc.gameRenderer != null && mc.gameRenderer.getCamera().getSubmersionType() == CameraSubmersionType.WATER) {
            wantedMode = MODE_UNDERWATER;
        }
        activeParticleMode = wantedMode;
    }

    private Mood resolveMood() {
        return switch (preset.get()) {
            case "Black Hole" -> MOOD_BLACK_HOLE;
            case "Sandstorm" -> MOOD_SANDSTORM;
            case "Blizzard" -> MOOD_BLIZZARD;
            case "Morning Dawn" -> MOOD_MORNING_DAWN;
            case "Aurora Borealis" -> MOOD_AURORA;
            case "Blood Eclipse" -> MOOD_BLOOD_ECLIPSE;
            case "Sakura Dawn" -> MOOD_SAKURA_DAWN;
            case "Tokyo Rain" -> MOOD_TOKYO_RAIN;
            case "Amber Sunset" -> MOOD_AMBER_SUNSET;
            case "Supernova" -> MOOD_SUPERNOVA;
            case "VHS 2004" -> MOOD_VHS;
            case "B&W Cinema" -> MOOD_BW;
            default -> detectBiomeMood();
        };
    }

    private Mood detectBiomeMood() {
        World world = mc.world;
        if (world == null || mc.player == null) {
            return MOOD_FOREST;
        }
        RegistryKey<World> dim = world.getRegistryKey();
        if (dim == World.NETHER) {
            return MOOD_BLOOD_ECLIPSE;
        }
        if (dim == World.END) {
            return MOOD_BLACK_HOLE;
        }
        BlockPos pos = mc.player.getBlockPos();
        String biome = "";
        try {
            Optional<RegistryKey<Biome>> key = world.getBiome(pos).getKey();
            if (key.isPresent()) {
                biome = key.get().getValue().getPath().toLowerCase(Locale.ROOT);
            }
        } catch (Throwable ignored) {
        }
        boolean raining = world.getRainGradient(1f) > 0.35f;
        long tod = Math.floorMod(world.getTimeOfDay(), 24000L);
        boolean night = tod > 12900L && tod < 22800L;

        if (biome.contains("cherry")) {
            return MOOD_SAKURA_DAWN;
        }
        boolean snowy = biome.contains("snow") || biome.contains("ice") || biome.contains("frozen")
                || biome.contains("peaks") && !biome.contains("stony") || biome.contains("grove");
        if (snowy) {
            if (raining) return MOOD_BLIZZARD;
            return night ? MOOD_AURORA : MOOD_BLIZZARD;
        }
        if (biome.contains("desert") || biome.contains("badlands") || biome.contains("savanna")) {
            return raining ? MOOD_SANDSTORM : MOOD_AMBER_SUNSET;
        }
        if (raining) {
            return MOOD_TOKYO_RAIN;
        }
        if (tod >= 22500L || tod <= 2600L) {
            return MOOD_MORNING_DAWN;
        }
        if (tod >= 11200L && tod <= 13200L) {
            return MOOD_AMBER_SUNSET;
        }
        if (night) {
            return MOOD_AURORA;
        }
        return MOOD_FOREST;
    }

    // ------------------------------------------------------------------ Sky dome API

    public int skyMode() {
        if (!skyDome.isEnabled()) {
            return SKY_NONE;
        }
        return targetMood != null ? targetMood.skyMode : SKY_NONE;
    }

    public float skyStrength() {
        if (!skyDome.isEnabled()) {
            return 0f;
        }
        return Math.min(1f, Math.max(0f, intensity.getFloat() / 100f));
    }

    public float skyYawRad() {
        return (float) Math.toRadians(skyYaw.getFloat());
    }

    // ------------------------------------------------------------------ ScreenPost API (single pass)

    public boolean postActive() {
        return intensity.getFloat() > 0.5f || vignette.getFloat() > 0.5f
                || grain.getFloat() > 0.5f || chromatic.getFloat() > 0.5f
                || lightShafts.isEnabled() || pulse > 0.01f;
    }

    public void tickPost() {
        updateMood(System.nanoTime());
    }

    public float postStrength() {
        return Math.max(0f, Math.min(1.5f, intensity.getFloat() / 100f));
    }

    public float sat() { return curSat; }
    public float contrast() { return curContrast; }
    public float fade() { return curFade; }
    public float shR() { return curShR; }
    public float shG() { return curShG; }
    public float shB() { return curShB; }
    public float hiR() { return curHiR; }
    public float hiG() { return curHiG; }
    public float hiB() { return curHiB; }
    public float tintR() { return curTintR; }
    public float tintG() { return curTintG; }
    public float tintB() { return curTintB; }
    public float tintAmount() { return curTintAmt; }

    public float shafts() {
        return lightShafts.isEnabled() ? curShaftMul * (0.6f + 0.4f * postStrength()) : 0f;
    }

    public float shaftR() { return curShaftR; }
    public float shaftG() { return curShaftG; }
    public float shaftB() { return curShaftB; }

    public float vignette() {
        return Math.min(1.5f, vignette.getFloat() / 100f + pulse * 0.55f);
    }

    public float vigR() { return curVigR; }
    public float vigG() { return curVigG; }
    public float vigB() { return curVigB; }

    public float grain() {
        return Math.min(1f, grain.getFloat() / 100f + curGrainHint * postStrength());
    }

    public float chromatic() {
        return Math.min(1f, chromatic.getFloat() / 100f + curChromaHint * 0.55f * postStrength() + pulse * 0.6f);
    }

    public float haze() {
        return Math.min(1f, curHaze * Math.min(1f, postStrength()));
    }

    public float hazeR() { return curHazeR; }
    public float hazeG() { return curHazeG; }
    public float hazeB() { return curHazeB; }

    // ------------------------------------------------------------------ Fog hook

    public void tintFog(Vector4f color, boolean customFogActive) {
        if (!fogEnabled.isEnabled() || !moodInit) {
            return;
        }
        float k = (fogDensity.getFloat() / 100f) * Math.min(1f, postStrength())
                * (customFogActive ? 0.35f : Math.min(0.95f, 0.58f + curFogPush * 0.38f));
        if (k <= 0.005f) {
            return;
        }
        color.x += (curFogR - color.x) * k;
        color.y += (curFogG - color.y) * k;
        color.z += (curFogB - color.z) * k;
    }

    public float fogStart(float value) {
        if (!fogEnabled.isEnabled() || value > 1.0e30f) {
            return value;
        }
        float d = (fogDensity.getFloat() / 100f) * (0.4f + curFogPush * 0.6f);
        return value * Math.max(0.08f, 1f - d * 0.80f);
    }

    public float fogEnd(float value) {
        if (!fogEnabled.isEnabled() || value > 1.0e30f) {
            return value;
        }
        float d = (fogDensity.getFloat() / 100f) * (0.35f + curFogPush * 0.65f);
        return value * Math.max(0.28f, 1f - d * 0.58f);
    }

    // ------------------------------------------------------------------ WorldFx 3D ambient & storm particles

    @Override
    public boolean fxActive() {
        return super.fxActive() && worldParticles.isEnabled() && mc.player != null && !mc.getWindow().isMinimized();
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.world == null || mc.player == null) {
            poolInit = false;
            return;
        }
        if (mc.world != lastWorld) {
            lastWorld = mc.world;
            poolInit = false;
            moodInit = false;
        }
        long now = System.nanoTime();
        float dt = lastFrameNs == 0L ? 0.016f : Math.min(0.08f, Math.max(0.001f, (now - lastFrameNs) / 1.0e9f));
        updateMood(now);

        float radius = particleRadius.getFloat();
        float height = Math.max(8f, radius * 0.62f);
        float windAmt = wind.getFloat() / 100f;
        int mode = activeParticleMode;

        // Higher density for true storm feel (Sandstorm / Blizzard), scaled down automatically by Optimazer
        boolean isStorm = mode == MODE_SANDSTORM || mode == MODE_BLIZZARD;
        float baseBudget = isStorm ? MAX_PARTICLES : 320f;
        float scale = Optimazer.fxScale();
        int activeCount = Math.max(16, Math.min(MAX_PARTICLES,
                Math.round(baseBudget * (particleAmount.getFloat() / 110f) * scale)));

        double cx = WorldFx.cameraX();
        double cy = WorldFx.cameraY();
        double cz = WorldFx.cameraZ();
        float time = WorldFx.time();

        if (!poolInit || lastBuiltMode != mode) {
            for (int i = 0; i < MAX_PARTICLES; i++) {
                respawnParticle(i, mode, cx, cy, cz, radius, height, true);
            }
            poolInit = true;
            lastBuiltMode = mode;
        }

        // Dynamic wind vector (howling crosswind in Sandstorm & Blizzard!)
        float gust = 0.65f + 0.35f * (float) Math.sin(time * (isStorm ? 0.9f : 0.27f));
        float windMul = isStorm ? 7.5f : 1.45f;
        float windX = (isStorm ? 1.0f : (float) Math.cos(time * 0.09f)) * (0.4f + windAmt) * windMul * gust;
        float windZ = (isStorm ? 0.35f : (float) Math.sin(time * 0.09f)) * (0.4f + windAmt) * windMul * gust;

        long tod = Math.floorMod(mc.world.getTimeOfDay(), 24000L);
        float nightBoost = (tod > 12500L && tod < 23200L) ? 1.25f : 0.92f;

        boolean useGlow = mode == MODE_FIREFLIES || mode == MODE_EMBERS || mode == MODE_SPARKS || mode == MODE_DUST;
        if (useGlow) {
            WorldFx.glow(mode == MODE_FIREFLIES ? 1.15f : mode == MODE_SPARKS ? 1.0f : 0.65f);
        }

        double maxR2 = (radius + 3.0) * (radius + 3.0);
        double minFadeR = isStorm ? 0.9 : 1.25;
        double outerFade = radius * 0.72;
        double spanX = radius * 2.0;
        double spanY = height * 2.0;

        for (int i = 0; i < activeCount; i++) {
            pLife[i] += dt;
            if (pLife[i] >= pMaxLife[i]) {
                respawnParticle(i, mode, cx, cy, cz, radius, height, false);
                continue;
            }

            float ph = pPhase[i];
            float swirlAmp = mode == MODE_FIREFLIES ? 0.55f : isStorm ? 0.95f : 0.28f;
            float swirlX = (float) Math.sin(time * pSpeed[i] + ph) * swirlAmp;
            float swirlY = (float) Math.cos(time * pSpeed[i] * 0.8f + ph * 1.3f) * (mode == MODE_FIREFLIES ? 0.34f : 0.24f);
            float swirlZ = (float) Math.cos(time * pSpeed[i] * 0.9f + ph * 0.7f) * swirlAmp;

            float wx = (mode == MODE_FIREFLIES) ? windX * 0.20f : windX;
            float wz = (mode == MODE_FIREFLIES) ? windZ * 0.20f : windZ;

            px[i] += (vx[i] + wx + swirlX) * dt;
            py[i] += (vy[i] + swirlY) * dt;
            pz[i] += (vz[i] + wz + swirlZ) * dt;
            pRot[i] += pSpin[i] * dt;

            // Smooth wrap around the camera
            double dx = px[i] - cx;
            double dy = py[i] - cy;
            double dz = pz[i] - cz;
            if (dx > radius) px[i] -= spanX;
            else if (dx < -radius) px[i] += spanX;
            if (dz > radius) pz[i] -= spanX;
            else if (dz < -radius) pz[i] += spanX;
            if (dy > height) py[i] -= spanY;
            else if (dy < -height) py[i] += spanY;

            dx = px[i] - cx;
            dy = py[i] - cy;
            dz = pz[i] - cz;
            double d2 = dx * dx + dy * dy + dz * dz;
            if (d2 > maxR2) {
                continue;
            }
            double dist = Math.sqrt(d2);
            if (dist < 0.75) {
                continue;
            }

            float lifeT = pLife[i] / pMaxLife[i];
            float lifeFade = lifeT < 0.12f ? lifeT / 0.12f : (lifeT > 0.82f ? (1f - lifeT) / 0.18f : 1f);
            float nearFade = (float) Math.max(0.0, Math.min(1.0, (dist - minFadeR) / 1.6));
            float farFade = (float) Math.max(0.0, Math.min(1.0, 1.0 - (dist - outerFade) / Math.max(1.0, radius - outerFade)));
            float a = lifeFade * nearFade * farFade;
            if (a <= 0.015f) {
                continue;
            }

            int shape = pShape[i];
            float sz = pSize[i];
            int col = pColor[i];

            switch (mode) {
                case MODE_FIREFLIES -> {
                    float blink = 0.35f + 0.65f * (0.5f + 0.5f * (float) Math.sin(time * (1.8f + pSpeed[i]) + ph * 3.1f));
                    float fa = a * blink * nightBoost;
                    WorldFx.billboard(true, WorldFx.GLOW, px[i], py[i], pz[i], sz * 3.4f, 0f, alpha(col, fa * 0.42f));
                    WorldFx.billboard(true, WorldFx.ORB, px[i], py[i], pz[i], sz * 0.85f, 0f, alpha(col, Math.min(1f, fa * 0.92f)));
                }
                case MODE_SANDSTORM -> {
                    WorldFx.glow(0f);
                    if (shape == WorldFx.SMOKE) {
                        WorldFx.billboard(false, WorldFx.SMOKE, px[i], py[i], pz[i], sz * 4.4f, pRot[i], alpha(col, a * 0.42f));
                    } else if (shape == WorldFx.SPARK) {
                        double len = sz * 11.5;
                        double mvx = vx[i] + wx + swirlX;
                        double mvy = vy[i] + swirlY;
                        double mvz = vz[i] + wz + swirlZ;
                        double l = Math.sqrt(mvx * mvx + mvy * mvy + mvz * mvz) + 1e-4;
                        WorldFx.streak(false, WorldFx.SPARK,
                                px[i] - mvx / l * len, py[i] - mvy / l * len, pz[i] - mvz / l * len,
                                px[i], py[i], pz[i], sz * 0.72f, alpha(col, a * 0.88f), alpha(col, 0.06f));
                    } else {
                        WorldFx.billboard(false, WorldFx.ORB, px[i], py[i], pz[i], sz * 0.42f, 0f, alpha(col, a * 0.48f));
                    }
                }
                case MODE_BLIZZARD -> {
                    WorldFx.glow(0f);
                    if (shape == WorldFx.SMOKE) {
                        WorldFx.billboard(false, WorldFx.SMOKE, px[i], py[i], pz[i], sz * 4.0f, pRot[i], alpha(col, a * 0.34f));
                    } else if (shape == WorldFx.SPARK) {
                        double len = sz * 9.5;
                        double mvx = vx[i] + wx + swirlX;
                        double mvy = vy[i] + swirlY;
                        double mvz = vz[i] + wz + swirlZ;
                        double l = Math.sqrt(mvx * mvx + mvy * mvy + mvz * mvz) + 1e-4;
                        WorldFx.streak(false, WorldFx.SPARK,
                                px[i] - mvx / l * len, py[i] - mvy / l * len, pz[i] - mvz / l * len,
                                px[i], py[i], pz[i], sz * 0.75f, alpha(col, a * 0.94f), alpha(col, 0.14f));
                    } else {
                        float flutter = 0.72f + 0.28f * Math.abs((float) Math.cos(pRot[i] * 0.55f + ph));
                        WorldFx.billboard(false, WorldFx.FLAKE, px[i], py[i], pz[i], sz * 1.45f * flutter, sz * 1.45f, pRot[i], alpha(col, a * 0.96f));
                    }
                }
                case MODE_EMBERS -> {
                    if (shape == WorldFx.SMOKE) {
                        WorldFx.glow(0f);
                        WorldFx.billboard(false, WorldFx.SMOKE, px[i], py[i], pz[i], sz * 2.2f, pRot[i], alpha(col, a * 0.24f));
                    } else if (shape == WorldFx.SPARK) {
                        WorldFx.glow(0.95f);
                        double len = sz * 2.8;
                        double mvx = vx[i] + wx + swirlX;
                        double mvy = vy[i] + swirlY;
                        double mvz = vz[i] + wz + swirlZ;
                        double l = Math.sqrt(mvx * mvx + mvy * mvy + mvz * mvz) + 1e-4;
                        WorldFx.streak(true, WorldFx.SPARK,
                                px[i] - mvx / l * len, py[i] - mvy / l * len, pz[i] - mvz / l * len,
                                px[i], py[i], pz[i], sz * 0.65f, alpha(col, a * 0.85f), alpha(col, a * 0.1f));
                    } else {
                        WorldFx.glow(0.85f);
                        WorldFx.billboard(true, WorldFx.GLOW, px[i], py[i], pz[i], sz * 2.2f, 0f, alpha(col, a * 0.35f));
                        WorldFx.billboard(true, WorldFx.EMBER, px[i], py[i], pz[i], sz * 0.9f, pRot[i], alpha(col, a * 0.9f));
                    }
                }
                case MODE_SPARKS -> {
                    double len = sz * 3.2;
                    double mvx = vx[i] + wx + swirlX;
                    double mvy = vy[i] + swirlY;
                    double mvz = vz[i] + wz + swirlZ;
                    double l = Math.sqrt(mvx * mvx + mvy * mvy + mvz * mvz) + 1e-4;
                    WorldFx.streak(true, WorldFx.SPARK,
                            px[i] - mvx / l * len, py[i] - mvy / l * len, pz[i] - mvz / l * len,
                            px[i], py[i], pz[i], sz * 0.6f, alpha(col, a * 0.82f), alpha(col, 0f));
                    if ((i & 3) == 0) {
                        WorldFx.billboard(true, WorldFx.SPARKLE, px[i], py[i], pz[i], sz * 1.1f, pRot[i], alpha(col, a * 0.65f));
                    }
                }
                case MODE_DUST -> {
                    float twinkle = 0.55f + 0.45f * (float) Math.sin(time * 1.5f + ph * 2.3f);
                    WorldFx.billboard(true, shape, px[i], py[i], pz[i], sz, pRot[i], alpha(col, a * 0.62f * twinkle));
                }
                case MODE_SNOW -> {
                    float flutter = 0.72f + 0.28f * Math.abs((float) Math.cos(pRot[i] * 0.55f + ph));
                    WorldFx.billboard(false, shape, px[i], py[i], pz[i], sz * flutter, sz, pRot[i], alpha(col, a * 0.78f));
                }
                case MODE_UNDERWATER -> WorldFx.billboard(true, shape, px[i], py[i], pz[i], sz * 0.9f, 0f, alpha(col, a * 0.45f));
                default -> { // Petals & Leaves — real 3D tumbling flutter via varying width
                    float flutter = 0.40f + 0.60f * Math.abs((float) Math.cos(pRot[i] * 0.68f + ph));
                    WorldFx.billboard(false, shape, px[i], py[i], pz[i], sz * flutter, sz, pRot[i], alpha(col, a * 0.88f));
                }
            }
        }
        WorldFx.glow(0f);
    }

    private void respawnParticle(int i, int mode, double cx, double cy, double cz,
                                 float radius, float height, boolean scatter) {
        px[i] = cx + (rng.nextDouble() * 2.0 - 1.0) * radius;
        pz[i] = cz + (rng.nextDouble() * 2.0 - 1.0) * radius;
        py[i] = cy + (rng.nextDouble() * 2.0 - 1.0) * height;
        pPhase[i] = rng.nextFloat() * 6.283f;
        pSpeed[i] = 0.55f + rng.nextFloat() * 1.15f;
        pRot[i] = rng.nextFloat() * 6.283f;
        pMaxLife[i] = 4.5f + rng.nextFloat() * 8.5f;
        pLife[i] = scatter ? rng.nextFloat() * pMaxLife[i] : 0f;

        Mood m = targetMood != null ? targetMood : MOOD_FOREST;
        float t = rng.nextFloat();

        switch (mode) {
            case MODE_SANDSTORM -> {
                vx[i] = 2.0f + rng.nextFloat() * 3.8f;
                vy[i] = -0.35f + (rng.nextFloat() - 0.5f) * 0.85f;
                vz[i] = (rng.nextFloat() - 0.5f) * 1.8f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 2.2f;
                int r = rng.nextInt(5);
                if (r == 0) {
                    pShape[i] = (byte) WorldFx.SMOKE;
                    pSize[i] = 0.45f + rng.nextFloat() * 0.55f;
                    pColor[i] = lerpRgb(0xFFC27A40, 0xFF9C5425, t);
                } else if (r <= 2) {
                    pShape[i] = (byte) WorldFx.SPARK;
                    pSize[i] = 0.14f + rng.nextFloat() * 0.12f;
                    pColor[i] = lerpRgb(0xFFF3BA76, 0xFFD07A39, t);
                } else {
                    pShape[i] = (byte) WorldFx.ORB;
                    pSize[i] = 0.08f + rng.nextFloat() * 0.09f;
                    pColor[i] = lerpRgb(0xFFE7A960, 0xFFBA6A30, t);
                }
            }
            case MODE_BLIZZARD -> {
                vx[i] = 1.6f + rng.nextFloat() * 3.4f;
                vy[i] = -(2.2f + rng.nextFloat() * 2.1f);
                vz[i] = (rng.nextFloat() - 0.5f) * 1.6f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 3.8f;
                int r = rng.nextInt(6);
                if (r == 0) {
                    pShape[i] = (byte) WorldFx.SMOKE;
                    pSize[i] = 0.55f + rng.nextFloat() * 0.55f;
                    pColor[i] = 0xFFDCE7F2;
                } else if (r == 1 || r == 2) {
                    pShape[i] = (byte) WorldFx.SPARK;
                    pSize[i] = 0.12f + rng.nextFloat() * 0.10f;
                    pColor[i] = lerpRgb(0xFFFFFFFF, 0xFFCBD5E1, t);
                } else {
                    pShape[i] = (byte) WorldFx.FLAKE;
                    pSize[i] = 0.10f + rng.nextFloat() * 0.14f;
                    pColor[i] = lerpRgb(0xFFFFFFFF, 0xFFDBEAFE, t);
                }
            }
            case MODE_FIREFLIES -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.25f;
                vy[i] = (rng.nextFloat() - 0.5f) * 0.14f;
                vz[i] = (rng.nextFloat() - 0.5f) * 0.25f;
                pSize[i] = 0.08f + rng.nextFloat() * 0.08f;
                pSpin[i] = 0f;
                pShape[i] = (byte) WorldFx.ORB;
                pColor[i] = lerpRgb(m.colA, m.colB, t);
            }
            case MODE_PETALS -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.42f;
                vy[i] = -(0.55f + rng.nextFloat() * 0.55f);
                vz[i] = (rng.nextFloat() - 0.5f) * 0.42f;
                pSize[i] = 0.22f + rng.nextFloat() * 0.18f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 2.6f;
                pShape[i] = (byte) (rng.nextInt(3) == 0 ? WorldFx.BLOSSOM : WorldFx.PETAL);
                pColor[i] = lerpRgb(0xFFFCE7F3, 0xFFF472B6, t);
            }
            case MODE_SNOW -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.22f;
                vy[i] = -(0.70f + rng.nextFloat() * 0.65f);
                vz[i] = (rng.nextFloat() - 0.5f) * 0.22f;
                pSize[i] = 0.08f + rng.nextFloat() * 0.11f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 1.8f;
                pShape[i] = (byte) (rng.nextInt(4) == 0 ? WorldFx.ORB : WorldFx.FLAKE);
                pColor[i] = lerpRgb(0xFFFFFFFF, 0xFFDBEAFE, t);
            }
            case MODE_EMBERS -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.35f;
                vy[i] = 0.45f + rng.nextFloat() * 1.15f;
                vz[i] = (rng.nextFloat() - 0.5f) * 0.35f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 3.0f;
                int r = rng.nextInt(6);
                if (r == 0) {
                    pShape[i] = (byte) WorldFx.SMOKE;
                    pSize[i] = 0.16f + rng.nextFloat() * 0.18f;
                    pColor[i] = 0xFF4B3A36;
                } else if (r == 1) {
                    pShape[i] = (byte) WorldFx.SPARK;
                    pSize[i] = 0.09f + rng.nextFloat() * 0.08f;
                    pColor[i] = lerpRgb(0xFFFDE047, 0xFFFB923C, t);
                } else {
                    pShape[i] = (byte) WorldFx.EMBER;
                    pSize[i] = 0.08f + rng.nextFloat() * 0.09f;
                    pColor[i] = lerpRgb(0xFFF97316, 0xFFEF4444, t);
                }
            }
            case MODE_LEAVES -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.4f;
                vy[i] = -(0.50f + rng.nextFloat() * 0.55f);
                vz[i] = (rng.nextFloat() - 0.5f) * 0.4f;
                pSize[i] = 0.15f + rng.nextFloat() * 0.14f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 3.2f;
                int pick = rng.nextInt(3);
                pShape[i] = (byte) (pick == 0 ? WorldFx.MAPLE : pick == 1 ? WorldFx.OAK : WorldFx.BIRCH);
                pColor[i] = pick == 0 ? lerpRgb(0xFFEA580C, 0xFFF59E0B, t)
                        : pick == 1 ? lerpRgb(0xFF65A30D, 0xFFA3E635, t)
                        : lerpRgb(0xFFFACC15, 0xFFD97706, t);
            }
            case MODE_SPARKS -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.7f;
                vy[i] = 0.25f + (rng.nextFloat() - 0.35f) * 0.8f;
                vz[i] = (rng.nextFloat() - 0.5f) * 0.7f;
                pSize[i] = 0.08f + rng.nextFloat() * 0.07f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 2.5f;
                pShape[i] = (byte) WorldFx.SPARK;
                pColor[i] = lerpRgb(m.colA, m.colB, t);
            }
            case MODE_UNDERWATER -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.15f;
                vy[i] = 0.18f + rng.nextFloat() * 0.35f;
                vz[i] = (rng.nextFloat() - 0.5f) * 0.15f;
                pSize[i] = 0.07f + rng.nextFloat() * 0.07f;
                pSpin[i] = 0f;
                pShape[i] = (byte) WorldFx.ORB;
                pColor[i] = lerpRgb(0xFF7DD3FC, 0xFFCCFBF1, t);
            }
            default -> {
                vx[i] = (rng.nextFloat() - 0.5f) * 0.18f;
                vy[i] = (rng.nextFloat() - 0.5f) * 0.12f;
                vz[i] = (rng.nextFloat() - 0.5f) * 0.18f;
                pSize[i] = 0.07f + rng.nextFloat() * 0.09f;
                pSpin[i] = (rng.nextFloat() - 0.5f) * 1.4f;
                pShape[i] = (byte) (rng.nextInt(4) == 0 ? WorldFx.SPARKLE : WorldFx.ORB);
                pColor[i] = lerpRgb(m.colA, m.colB, t);
            }
        }
    }

    private static int lerpRgb(int a, int b, float t) {
        int ar = (a >> 16) & 0xFF, ag = (a >> 8) & 0xFF, ab = a & 0xFF;
        int br = (b >> 16) & 0xFF, bg = (b >> 8) & 0xFF, bb = b & 0xFF;
        return 0xFF000000
                | ((int) (ar + (br - ar) * t) << 16)
                | ((int) (ag + (bg - ag) * t) << 8)
                | (int) (ab + (bb - ab) * t);
    }
}
