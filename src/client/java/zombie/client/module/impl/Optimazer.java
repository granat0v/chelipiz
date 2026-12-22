package zombie.client.module.impl;

import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.mob.AmbientEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL11;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.fx.AmbienceSkyPass;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Single unified adaptive performance engine — zero manual mode presets.
 * <p>
 * Profiles the user's PC or laptop once (CPU threads, heap/RAM, GPU vendor &amp; renderer, software GL,
 * integrated vs dedicated, battery status on Linux laptops, display refresh rate and framebuffer resolution),
 * then tracks a 120-frame rolling frametime ring (EMA, P95, spike jitter) alongside live game context
 * (PvP combat, fast movement, open GUI, minimized window, heap pressure) to smoothly steer:
 * <ul>
 *   <li>Vanilla {@link GameOptions} tuned to hardware &amp; battery (restored cleanly on disable; view distance
 *       is never changed mid-fight).</li>
 *   <li>Continuous {@code qualityFactor} (0.22..1.0) driving Ambience volumetric fog octaves, snow footprints
 *       budget, weather/ambient particle density, and flicker-free Dual Kawase blur depth.</li>
 *   <li>Smart entity culling (never hides players, bosses, crystals or projectiles) &amp; particle throttling.</li>
 *   <li>Safe preventive GC strictly outside combat when JVM heap pressure climbs high.</li>
 * </ul>
 */
public final class Optimazer extends Module {
    private static final Logger LOG = LoggerFactory.getLogger("Zombie/Optimazer");
    private static final int RING_SIZE = 120;
    private static Optimazer instance;

    private final NumberSetting targetFps = add(new NumberSetting("Target FPS", 0, 0, 360, 15).suffix(" FPS")
            .describe("0 follows your monitor refresh rate automatically"));
    private final BoolSetting applyOptions = add(new BoolSetting("Apply game options", true)
            .describe("Continuously picks optimal Minecraft video settings for this PC/laptop and restores them on disable"));
    private final BoolSetting adaptiveEngine = add(new BoolSetting("Adaptive engine", true)
            .describe("Dynamically adjusts limits using frametime EMA, P95 spikes, combat and battery state"));
    private final BoolSetting smartCulling = add(new BoolSetting("Smart culling", true)
            .describe("Skips distant clutter entities; never hides players, crystals, bosses or projectiles"));
    private final BoolSetting particleLimiter = add(new BoolSetting("Particle limiter", true)
            .describe("Smoothly thins vanilla particles when frame pressure rises"));
    private final BoolSetting blurScaling = add(new BoolSetting("Blur scaling", true)
            .describe("Lowers glass blur pyramid depth under heavy GPU load without ever skipping frames or flickering"));
    private final BoolSetting memoryGuard = add(new BoolSetting("Memory guard", true)
            .describe("Monitors heap pressure and runs preventive GC strictly outside combat"));

    // Hardware profile (filled once on render thread)
    private volatile boolean profiled;
    private int cpuThreads = 4;
    private long maxRamMb = 2048L;
    private int refreshHz = 60;
    private String gpuName = "";
    private String gpuVendor = "";
    private boolean softwareGl;
    private boolean integratedGpu;
    private boolean dedicatedGpu;
    private boolean laptopHint;
    private boolean onBattery;
    private long lastBatteryCheckNs;
    private float hwPower = 0.5f; // continuous 0.0 (weak/software/low-power) .. 1.0 (flagship desktop)

    // Saved vanilla options for complete restore on disable
    private boolean optionsSaved;
    private int origViewDistance;
    private int origSimDistance;
    private double origEntityScale;
    private ParticlesMode origParticles;
    private CloudRenderMode origClouds;
    private int origCloudDistance;
    private boolean origEntityShadows;
    private boolean origAo;
    private int origBiomeBlend;
    private boolean origCutoutLeaves;
    private boolean origVignette;
    private int origMaxFps;
    private boolean origVsync;

    // Frame telemetry ring (120 frames, zero allocations)
    private static final float[] FRAME_RING = new float[RING_SIZE];
    private static final float[] SORT_SCRATCH = new float[RING_SIZE];
    private static int ringIndex;
    private static int ringFill;
    private static long lastFrameNs;
    private static float emaMs = 16.67f;
    private static float p95Ms = 16.67f;
    private static float smoothFps = 60f;
    private static int spikeCount;
    private long lastStatsNs;

    // Adaptive state: continuous pressure 0..1, quality 0.22..1.0, discrete tier 0..4
    private float pressure;
    private float qualityFactor = 1f;
    private int tier;
    private boolean optionsAppliedOnce;
    private long lastTierChangeNs;
    private long lastChunkAdjustNs;
    private long lastCombatNs;
    private long lastGcNs;
    private long lastJoinNs;
    private net.minecraft.client.world.ClientWorld lastWorld;
    private boolean inCombat;
    private boolean movingFast;
    private int lastHurtTime;
    private int baseViewDistance = 10;
    private int baseSimDistance = 8;
    private int appliedView = -1;
    private int appliedSim = -1;
    private float heapRatio;
    private MemoryMXBean memoryBean;

    public Optimazer() {
        super("Optimazer", "Unified self-adapting FPS engine tuned to your PC/laptop and live load",
                Category.PLAYER);
        instance = this;
    }

    public static Optimazer active() {
        Optimazer self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    @Override
    public String getSuffix() {
        if (!isEnabled()) {
            return "";
        }
        int fps = Math.round(smoothFps);
        if (onBattery) {
            return fps + " FPS · Eco";
        }
        return switch (tier) {
            case 4, 3 -> fps + " FPS · Boost";
            case 2, 1 -> fps + " FPS · Auto";
            default -> fps + " FPS";
        };
    }

    @Override
    protected void onEnable() {
        tier = 0;
        pressure = 0f;
        qualityFactor = 1f;
        spikeCount = 0;
        optionsAppliedOnce = false;
        appliedView = -1;
        appliedSim = -1;
        long now = System.nanoTime();
        lastTierChangeNs = now;
        lastChunkAdjustNs = now;
        lastJoinNs = now;
        if (memoryBean == null) {
            try {
                memoryBean = ManagementFactory.getMemoryMXBean();
            } catch (Throwable ignored) {
            }
        }
        if (mc.options != null) {
            saveOriginalOptions(mc.options);
        }
    }

    @Override
    protected void onDisable() {
        tier = 0;
        pressure = 0f;
        qualityFactor = 1f;
        restoreOriginalOptions();
        optionsAppliedOnce = false;
    }

    // ------------------------------------------------------------------ per-frame hook

    /** Called once per frame on the render thread from {@code GameRendererMixin}. */
    public static void onFrame() {
        long now = System.nanoTime();
        if (lastFrameNs != 0L) {
            float dtMs = (now - lastFrameNs) / 1_000_000f;
            if (dtMs > 0.25f && dtMs < 500f) {
                FRAME_RING[ringIndex] = dtMs;
                ringIndex = (ringIndex + 1) % RING_SIZE;
                if (ringFill < RING_SIZE) {
                    ringFill++;
                }
                emaMs += (dtMs - emaMs) * 0.085f;
                smoothFps = emaMs > 0.1f ? Math.min(999f, 1000f / emaMs) : smoothFps;
                if (dtMs > emaMs * 1.65f && dtMs > 24f) {
                    spikeCount = Math.min(24, spikeCount + 1);
                } else if (spikeCount > 0 && dtMs < Math.max(18f, emaMs * 1.15f)) {
                    spikeCount--;
                }
            }
        }
        lastFrameNs = now;

        Optimazer self = active();
        if (self == null) {
            return;
        }
        if (!self.profiled) {
            self.inspectHardware();
        }
        if (now - self.lastBatteryCheckNs > 10_000_000_000L) {
            self.lastBatteryCheckNs = now;
            self.pollBattery();
        }
        if (now - self.lastStatsNs > 250_000_000L && ringFill >= 8) {
            self.lastStatsNs = now;
            self.recomputeP95();
            self.updateHeapRatio();
        }
        if (self.applyOptions.isEnabled()) {
            if (!self.optionsAppliedOnce) {
                self.computeBaseDistances();
                self.applyUnifiedOptions();
                self.optionsAppliedOnce = true;
            }
        } else if (self.optionsSaved) {
            self.restoreOriginalOptions();
            self.optionsAppliedOnce = false;
        }
        self.updateAdaptiveState(now);
    }

    private void recomputeP95() {
        int n = ringFill;
        System.arraycopy(FRAME_RING, 0, SORT_SCRATCH, 0, n);
        Arrays.sort(SORT_SCRATCH, 0, n);
        int idx = Math.min(n - 1, Math.max(0, (int) Math.floor(n * 0.95)));
        p95Ms = SORT_SCRATCH[idx];
    }

    private void updateHeapRatio() {
        try {
            if (memoryBean != null) {
                MemoryUsage u = memoryBean.getHeapMemoryUsage();
                if (u.getMax() > 0L) {
                    heapRatio = (float) (u.getUsed() / (double) u.getMax());
                    return;
                }
            }
        } catch (Throwable ignored) {
        }
        Runtime rt = Runtime.getRuntime();
        long max = rt.maxMemory();
        heapRatio = max > 0L ? (float) ((rt.totalMemory() - rt.freeMemory()) / (double) max) : 0f;
    }

    // ------------------------------------------------------------------ tick hook

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) {
            lastWorld = null;
            return;
        }
        long now = System.nanoTime();
        if (mc.world != lastWorld) {
            lastWorld = mc.world;
            lastJoinNs = now;
        }
        if (detectCombat()) {
            lastCombatNs = now;
        }
        inCombat = now - lastCombatNs < 5_000_000_000L;
        Vec3d vel = mc.player.getVelocity();
        double hSpeedSq = vel.x * vel.x + vel.z * vel.z;
        movingFast = mc.player.isGliding() || hSpeedSq > 0.095;

        // Safe view/simulation distance tuning strictly outside combat & after world warmup
        if (adaptiveEngine.isEnabled() && applyOptions.isEnabled()
                && !inCombat && mc.currentScreen == null && !mc.getWindow().isMinimized()
                && now - lastJoinNs > 6_000_000_000L
                && now - lastChunkAdjustNs > 9_000_000_000L) {
            adjustDistancesCalmly(now);
        }

        // Preventive GC strictly outside combat when heap gets tight
        if (memoryGuard.isEnabled()
                && (now - lastCombatNs > 8_000_000_000L || mc.currentScreen != null)
                && now - lastGcNs > 40_000_000_000L
                && heapRatio > (maxRamMb <= 3072L ? 0.78f : 0.84f)) {
            lastGcNs = now;
            System.gc();
        }
    }

    private boolean detectCombat() {
        if (mc.player == null || mc.world == null) {
            return false;
        }
        int hurt = mc.player.hurtTime;
        boolean hit = hurt > lastHurtTime;
        lastHurtTime = hurt;
        if (hit || hurt > 0 || (mc.player.handSwinging && mc.targetedEntity instanceof PlayerEntity)) {
            return true;
        }
        if (mc.options.attackKey.isPressed() && mc.targetedEntity != null) {
            return true;
        }
        for (PlayerEntity other : mc.world.getPlayers()) {
            if (other != mc.player && !other.isSpectator() && other.squaredDistanceTo(mc.player) < 15.0 * 15.0) {
                return true;
            }
        }
        return false;
    }

    private void updateAdaptiveState(long now) {
        if (!adaptiveEngine.isEnabled()) {
            pressure = 0f;
            qualityFactor = 1f;
            tier = 0;
            return;
        }
        Window win = mc.getWindow();
        if (win != null && win.isMinimized()) {
            pressure = 1f;
            qualityFactor = 0.2f;
            tier = 4;
            return;
        }

        float goalFps = effectiveTargetFps();
        float goalMs = 1000f / Math.max(30f, goalFps);
        float avgRatio = emaMs / goalMs;
        float p95Ratio = p95Ms / (goalMs * 1.35f);
        float spikeTerm = Math.min(0.45f, spikeCount * 0.032f);
        float ramTerm = Math.max(0f, (heapRatio - 0.72f) * 1.4f);
        float contextTerm = (inCombat ? 0.14f : 0f) + (onBattery ? 0.16f : 0f)
                + (movingFast ? 0.07f : 0f) + (softwareGl ? 0.28f : 0f);
        float resScale = resolutionPressure();

        float rawPressure = Math.max(0f, Math.min(1f,
                Math.max(0f, (avgRatio - 0.85f) * 0.85f)
                        + Math.max(0f, (p95Ratio - 0.9f) * 0.45f)
                        + spikeTerm + ramTerm + contextTerm + resScale));

        // Fast attack on drops, slow smooth release on recovery (prevents oscillation)
        float alpha = rawPressure > pressure ? 0.22f : 0.035f;
        pressure += (rawPressure - pressure) * alpha;

        float baseCap = softwareGl ? 0.65f : onBattery ? 0.78f : (0.58f + 0.42f * hwPower);
        float targetQuality = Math.max(0.22f, Math.min(1f, baseCap * (1f - pressure * 0.68f)));
        qualityFactor += (targetQuality - qualityFactor) * (targetQuality < qualityFactor ? 0.16f : 0.04f);

        int wanted;
        if (pressure > 0.80f || smoothFps < 26f) {
            wanted = 4;
        } else if (pressure > 0.60f || smoothFps < goalFps * 0.52f) {
            wanted = 3;
        } else if (pressure > 0.40f || smoothFps < goalFps * 0.72f) {
            wanted = 2;
        } else if (pressure > 0.20f || smoothFps < goalFps * 0.90f) {
            wanted = 1;
        } else {
            wanted = 0;
        }

        long cooldown = wanted > tier ? 550_000_000L : 3_200_000_000L;
        if (wanted != tier && now - lastTierChangeNs > cooldown) {
            tier = wanted;
            lastTierChangeNs = now;
            applyInstantToggles();
        }
    }

    private float resolutionPressure() {
        Window win = mc.getWindow();
        if (win == null) {
            return 0f;
        }
        long pixels = (long) win.getFramebufferWidth() * win.getFramebufferHeight();
        if (dedicatedGpu) {
            return pixels > 3_800_000L ? 0.08f : 0f;
        }
        if (pixels > 3_800_000L) return 0.22f;
        if (pixels > 2_200_000L) return 0.10f;
        return 0f;
    }

    private void applyInstantToggles() {
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        // Instant zero-stall toggles (never modifying viewDistance here)
        if (tier >= 2 || onBattery || softwareGl) {
            setIfDiff(o.getEntityShadows(), false);
        } else if (applyOptions.isEnabled() && hwPower >= 0.72f && !inCombat) {
            setIfDiff(o.getEntityShadows(), origEntityShadows);
        }
        if (applyOptions.isEnabled() && !AmbienceSkyPass.replacesSky()) {
            CloudRenderMode wantCloud = (tier >= 2 || onBattery || hwPower < 0.65f)
                    ? CloudRenderMode.OFF : CloudRenderMode.FAST;
            setIfDiff(o.getCloudRenderMode(), wantCloud);
        }
        if (applyOptions.isEnabled()) {
            double scale = Math.max(0.5, Math.min(1.0,
                    (0.58 + 0.42 * hwPower) - tier * 0.08 - (inCombat ? 0.06 : 0.0)));
            double snapped = Math.round(scale * 20.0) / 20.0;
            setIfDiff(o.getEntityDistanceScaling(), snapped);
        }
    }

    private void adjustDistancesCalmly(long now) {
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        int curView = o.getViewDistance().getValue();
        int curSim = o.getSimulationDistance().getValue();
        int minView = Math.max(5, Math.min(baseViewDistance, Math.round(baseViewDistance * 0.62f)));
        int minSim = Math.max(4, Math.min(baseSimDistance, Math.round(baseSimDistance * 0.65f)));

        if (tier >= 2 && curView > minView) {
            int nextView = curView - 1;
            int nextSim = Math.max(minSim, curSim - (curSim > minSim ? 1 : 0));
            setIfDiff(o.getViewDistance(), nextView);
            setIfDiff(o.getSimulationDistance(), nextSim);
            appliedView = nextView;
            appliedSim = nextSim;
            lastChunkAdjustNs = now;
        } else if (tier == 0 && pressure < 0.14f && !onBattery && curView < baseViewDistance) {
            int nextView = curView + 1;
            int nextSim = Math.min(baseSimDistance, curSim + (curSim < baseSimDistance ? 1 : 0));
            setIfDiff(o.getViewDistance(), nextView);
            setIfDiff(o.getSimulationDistance(), nextSim);
            appliedView = nextView;
            appliedSim = nextSim;
            lastChunkAdjustNs = now;
        }
    }

    private float effectiveTargetFps() {
        int custom = targetFps.getInt();
        if (custom > 0) {
            return custom;
        }
        if (onBattery) {
            return Math.max(45f, Math.min(60f, refreshHz));
        }
        if (softwareGl) {
            return 30f;
        }
        return Math.max(60f, Math.min(240f, refreshHz));
    }

    // ------------------------------------------------------------------ hardware profiler

    private void inspectHardware() {
        profiled = true;
        cpuThreads = Math.max(1, Runtime.getRuntime().availableProcessors());
        maxRamMb = Math.max(512L, Runtime.getRuntime().maxMemory() / (1024L * 1024L));
        try {
            long monitor = GLFW.glfwGetPrimaryMonitor();
            if (monitor != 0L) {
                GLFWVidMode mode = GLFW.glfwGetVideoMode(monitor);
                if (mode != null && mode.refreshRate() > 0) {
                    refreshHz = mode.refreshRate();
                }
            }
        } catch (Throwable ignored) {
            refreshHz = 60;
        }
        try {
            String r = GL11.glGetString(GL11.GL_RENDERER);
            String v = GL11.glGetString(GL11.GL_VENDOR);
            gpuName = r == null ? "" : r.trim();
            gpuVendor = v == null ? "" : v.trim();
        } catch (Throwable ignored) {
            gpuName = "";
            gpuVendor = "";
        }
        String g = (gpuVendor + " " + gpuName).toLowerCase(Locale.ROOT);
        softwareGl = g.contains("llvmpipe") || g.contains("swiftshader") || g.contains("softpipe")
                || g.contains("software") || g.contains("microsoft basic");
        integratedGpu = softwareGl || g.contains("intel") && !g.contains("arc a") && !g.contains("arc b")
                || g.contains("uhd") || g.contains("iris") || g.contains("hd graphics")
                || g.contains("radeon(tm) graphics")
                || (g.contains("vega") && !g.contains("rx vega"))
                || g.contains("adreno") || g.contains("mali");
        dedicatedGpu = !softwareGl && (g.contains("rtx") || g.contains("gtx") || g.contains("geforce")
                || g.contains("radeon rx") || g.contains("rx vega") || g.contains("arc a")
                || g.contains("arc b") || g.contains("apple m"));

        laptopHint = g.contains("laptop") || g.contains("mobile") || g.contains("max-q")
                || (integratedGpu && !softwareGl && cpuThreads <= 12)
                || hasBatterySysfs();
        pollBattery();

        float cpuScore = Math.max(0f, Math.min(1f, (cpuThreads - 2f) / 14f));
        float ramScore = Math.max(0f, Math.min(1f, (maxRamMb - 1536f) / 6656f));
        float gpuScore = softwareGl ? 0.0f : dedicatedGpu ? 0.92f : g.contains("apple") ? 0.85f : 0.35f;
        if (g.contains("rtx 40") || g.contains("rtx 50") || g.contains("rx 79") || g.contains("rx 8")) {
            gpuScore = 1.0f;
        }
        hwPower = Math.max(0.05f, Math.min(1f, gpuScore * 0.55f + cpuScore * 0.25f + ramScore * 0.20f));
        computeBaseDistances();
        LOG.info("Optimazer hardware: {} ({}), {} thr, {} MB, {} Hz, laptop={}, battery={}, hwPower={}",
                gpuName, gpuVendor, cpuThreads, maxRamMb, refreshHz, laptopHint, onBattery,
                String.format(Locale.ROOT, "%.2f", hwPower));
    }

    private static boolean hasBatterySysfs() {
        try {
            return Files.exists(Path.of("/sys/class/power_supply/BAT0/status"))
                    || Files.exists(Path.of("/sys/class/power_supply/BAT1/status"));
        } catch (Throwable ignored) {
            return false;
        }
    }

    private void pollBattery() {
        boolean bat = false;
        try {
            for (String name : new String[]{"BAT0", "BAT1"}) {
                Path p = Path.of("/sys/class/power_supply/" + name + "/status");
                if (Files.isReadable(p)) {
                    String s = Files.readString(p).trim().toLowerCase(Locale.ROOT);
                    if (s.contains("discharging")) {
                        bat = true;
                        break;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        onBattery = bat;
    }

    private void computeBaseDistances() {
        float eff = onBattery ? hwPower * 0.72f : hwPower;
        baseViewDistance = Math.max(6, Math.min(16, Math.round(6f + eff * 10f)));
        baseSimDistance = Math.max(5, Math.min(10, Math.round(5f + eff * 5f)));
    }

    private void saveOriginalOptions(GameOptions o) {
        if (optionsSaved) {
            return;
        }
        origViewDistance = o.getViewDistance().getValue();
        origSimDistance = o.getSimulationDistance().getValue();
        origEntityScale = o.getEntityDistanceScaling().getValue();
        origParticles = o.getParticles().getValue();
        origClouds = o.getCloudRenderMode().getValue();
        origCloudDistance = o.getCloudRenderDistance().getValue();
        origEntityShadows = o.getEntityShadows().getValue();
        origAo = o.getAo().getValue();
        origBiomeBlend = o.getBiomeBlendRadius().getValue();
        origCutoutLeaves = o.getCutoutLeaves().getValue();
        origVignette = o.getVignette().getValue();
        origMaxFps = o.getMaxFps().getValue();
        origVsync = o.getEnableVsync().getValue();
        optionsSaved = true;
    }

    private void applyUnifiedOptions() {
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        saveOriginalOptions(o);

        boolean high = hwPower >= 0.72f && !onBattery;
        boolean mid = hwPower >= 0.42f && !softwareGl;

        setIfDiff(o.getViewDistance(), baseViewDistance);
        setIfDiff(o.getSimulationDistance(), baseSimDistance);
        setIfDiff(o.getEntityDistanceScaling(), high ? 0.9 : mid ? 0.75 : 0.6);
        setIfDiff(o.getParticles(), high ? ParticlesMode.DECREASED : ParticlesMode.MINIMAL);
        if (!AmbienceSkyPass.replacesSky()) {
            setIfDiff(o.getCloudRenderMode(), high ? CloudRenderMode.FAST : CloudRenderMode.OFF);
        }
        setIfDiff(o.getCloudRenderDistance(), high ? 24 : 6);
        setIfDiff(o.getEntityShadows(), high && hwPower >= 0.85f);
        setIfDiff(o.getAo(), mid);
        setIfDiff(o.getBiomeBlendRadius(), high ? 1 : 0);
        setIfDiff(o.getCutoutLeaves(), high && hwPower >= 0.85f);
        setIfDiff(o.getVignette(), false);
        int cap = onBattery ? Math.min(90, Math.max(60, refreshHz))
                : Math.min(260, Math.max(120, refreshHz * 2));
        setIfDiff(o.getMaxFps(), cap);
        setIfDiff(o.getEnableVsync(), false);
        appliedView = baseViewDistance;
        appliedSim = baseSimDistance;
    }

    private void restoreOriginalOptions() {
        if (!optionsSaved || mc.options == null) {
            return;
        }
        GameOptions o = mc.options;
        setIfDiff(o.getViewDistance(), origViewDistance);
        setIfDiff(o.getSimulationDistance(), origSimDistance);
        setIfDiff(o.getEntityDistanceScaling(), origEntityScale);
        setIfDiff(o.getParticles(), origParticles);
        setIfDiff(o.getCloudRenderMode(), origClouds);
        setIfDiff(o.getCloudRenderDistance(), origCloudDistance);
        setIfDiff(o.getEntityShadows(), origEntityShadows);
        setIfDiff(o.getAo(), origAo);
        setIfDiff(o.getBiomeBlendRadius(), origBiomeBlend);
        setIfDiff(o.getCutoutLeaves(), origCutoutLeaves);
        setIfDiff(o.getVignette(), origVignette);
        setIfDiff(o.getMaxFps(), origMaxFps);
        setIfDiff(o.getEnableVsync(), origVsync);
        optionsSaved = false;
    }

    private static <T> void setIfDiff(net.minecraft.client.option.SimpleOption<T> opt, T value) {
        if (opt != null && value != null && !value.equals(opt.getValue())) {
            opt.setValue(value);
        }
    }

    // ------------------------------------------------------------------ live hooks

    /** Smart entity culling called from {@code FxEntityRenderManagerMixin}. */
    public static boolean cullEntity(Entity entity) {
        Optimazer self = active();
        if (self == null || !self.smartCulling.isEnabled() || entity == null || mc.player == null) {
            return false;
        }
        if (entity == mc.player || entity instanceof PlayerEntity || entity instanceof ProjectileEntity
                || entity instanceof EndCrystalEntity || entity instanceof EnderDragonEntity
                || entity instanceof WitherEntity || entity instanceof WardenEntity) {
            return false;
        }
        double d2 = entity.squaredDistanceTo(mc.player);
        if (d2 < 121.0) {
            return false;
        }
        float q = self.qualityFactor;
        boolean pvp = self.inCombat;

        if (entity instanceof ArmorStandEntity || entity instanceof ItemFrameEntity || entity instanceof AmbientEntity) {
            double max = (pvp ? 16.0 : 14.0 + 28.0 * q);
            return d2 > max * max;
        }
        if (entity instanceof ExperienceOrbEntity) {
            double max = pvp ? 12.0 : 10.0 + 20.0 * q;
            return d2 > max * max;
        }
        if (entity instanceof ItemEntity) {
            double max = pvp ? 20.0 : 14.0 + 28.0 * q;
            return d2 > max * max;
        }
        if (entity instanceof PassiveEntity) {
            double max = 16.0 + 44.0 * q;
            if (d2 > max * max) {
                return true;
            }
            if (d2 > 22.0 * 22.0 && self.tier >= 2 && !inFront(entity)) {
                return true;
            }
        }
        if (entity instanceof Monster && self.tier >= 2) {
            double max = 22.0 + 28.0 * q;
            if (d2 > max * max && !inFront(entity)) {
                return true;
            }
        }
        return false;
    }

    private static boolean inFront(Entity entity) {
        Vec3d look = mc.player.getRotationVec(1f);
        Vec3d delta = entity.getBoundingBox().getCenter().subtract(mc.player.getEyePos());
        double len = delta.length();
        return len < 0.001 || look.dotProduct(delta) / len > 0.12;
    }

    /** Vanilla particle throttling called from {@code FxFuckTrashParticleMixin}. */
    public static boolean dropParticle() {
        Optimazer self = active();
        if (self == null || !self.particleLimiter.isEnabled()) {
            return false;
        }
        float dropChance = Math.max(0f, Math.min(0.92f,
                self.pressure * 0.88f + (self.inCombat ? 0.16f : 0f) - (self.hwPower >= 0.8f ? 0.12f : 0f)));
        return dropChance > 0.02f && ThreadLocalRandom.current().nextFloat() < dropChance;
    }

    /** Continuous FX budget scale (0.22..1.0) for Ambience particles, leaves, rain and snow. */
    public static float fxScale() {
        Optimazer self = active();
        if (self == null || !self.adaptiveEngine.isEnabled()) {
            return 1f;
        }
        return self.qualityFactor;
    }

    /** Shader fog octave/quality level (0 = low/fast, 1 = balanced, 2 = ultra). */
    public static int fogQuality() {
        Optimazer self = active();
        if (self == null || !self.adaptiveEngine.isEnabled()) {
            return 2;
        }
        if (self.softwareGl || self.tier >= 3 || self.qualityFactor < 0.42f) {
            return 0;
        }
        return self.tier >= 1 || self.qualityFactor < 0.75f ? 1 : 2;
    }

    /** Max active 3D snow footprints evaluated per pixel (16..64). */
    public static int maxSnowFootprints() {
        Optimazer self = active();
        if (self == null || !self.adaptiveEngine.isEnabled()) {
            return 48;
        }
        if (self.softwareGl || self.tier >= 3) {
            return 16;
        }
        if (self.tier >= 1 || self.onBattery || self.qualityFactor < 0.72f) {
            return 32;
        }
        return 64;
    }

    /**
     * Blur quality reduction shift (0 = full pyramid, 1 = skip full-res up-sample, 2 = light pyramid).
     * Never skips frames, eliminating the old glass strobing/flicker completely.
     */
    public static int blurQualityShift() {
        Optimazer self = active();
        if (self == null || !self.blurScaling.isEnabled()) {
            return 0;
        }
        if (self.tier >= 3 || self.softwareGl) {
            return 2;
        }
        if (self.tier >= 1 || self.onBattery || self.integratedGpu || self.inCombat) {
            return 1;
        }
        return 0;
    }

    public static boolean isLowPower() {
        Optimazer self = active();
        return self != null && (self.onBattery || self.softwareGl || self.hwPower < 0.35f);
    }

    /** Current hardware &amp; live telemetry summary. */
    public String summary() {
        if (!profiled) {
            return "Определение железа…";
        }
        String kind = softwareGl ? "Software GL"
                : laptopHint ? (onBattery ? "Ноутбук (батарея)" : "Ноутбук (сеть)")
                : hwPower >= 0.78f ? "Мощный ПК"
                : hwPower >= 0.45f ? "Средний ПК" : "Эконом ПК";
        return kind + " · " + cpuThreads + " пот. · " + maxRamMb + " МБ · " + refreshHz + " Hz"
                + " · EMA " + Math.round(emaMs) + "мс / P95 " + Math.round(p95Ms) + "мс"
                + " · Q " + Math.round(qualityFactor * 100f) + "%";
    }
}
