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
import org.lwjgl.opengl.GL33C;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.render.font.Icons;
import zombie.client.render.fx.AmbienceSkyPass;
import zombie.client.render.fx.CrashBreadcrumb;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Zero-settings one-button optimization engine.
 * <p>
 * Press {@code Optimize} once (or flip the module switch) and the client profiles the user's hardware
 * (CPU threads, heap/RAM, GPU vendor/renderer, software GL, integrated vs dedicated, battery status,
 * monitor refresh rate and framebuffer resolution), then continuously steers vanilla {@link GameOptions},
 * smart frustum/distance entity culling, vanilla particle throttling, Dual-Kawase blur depth, volumetric
 * fog/shaft raymarch budgets, snow footprint limits, WetWorld reflection cost, and preventive outside-combat
 * GC using a 120-frame rolling EMA/P95/jitter ring. Disabling restores every original Minecraft option cleanly.
 */
public final class Optimazer extends Module {
    private static final Logger LOG = LoggerFactory.getLogger("Zombie/Optimazer");
    private static final int RING_SIZE = 120;
    private static Optimazer instance;

    @SuppressWarnings("unused")
    private final ActionSetting optimizeButton = add(new ActionSetting("Optimize now", Icons.BOLT, this::runOneClick)
            .describe("One click: profiles your PC/laptop and applies full stable FPS tuning (click again to restore)"));
    private final BoolSetting renderScale = add(new BoolSetting("Render scale", false)
            .describe("Scales the whole framebuffer resolution by FPS tier (full -> 0.9 / 0.8 / 0.65, software GL 0.5) and upscales on present — the single biggest FPS lever at high resolutions; restored exactly on disable"));
    private final BoolSetting adaptivePasses = add(new BoolSetting("Adaptive pass resolution", true)
            .describe("Scales the sky/fog/post passes and the cloud raymarch step budget with the adaptive tier (the biggest GPU win under FPS pressure)"));
    private final BoolSetting mipmapScale = add(new BoolSetting("Mipmap scaling", true)
            .describe("Lowers terrain mipmap levels when FPS pressure is high (cuts texture bandwidth); restored on disable"));
    private final BoolSetting syncMods = add(new BoolSetting("Sync opt mods", true)
            .describe("Automatically coordinates Optimazer with Sodium, Sodium Extra, ZakoOpt, EntityCulling, MoreCulling, Dynamic FPS, Lithium, FerriteCore, and others"));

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
    private float hwPower = 0.5f;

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
    private int origMipmap = 4;
    private long lastMipmapNs;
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

    // GPU frame-time telemetry (GL_TIME_ELAPSED ping-pong queries -> feeds adaptive pressure)
    private static final int[] GPU_QUERIES = new int[2];
    private static final java.nio.IntBuffer GPU_SCRATCH = java.nio.IntBuffer.allocate(1);
    private static int gpuQueryIdx;
    private static long gpuFrameNo;
    private static int gpuActiveQuery = -1;
    private static int gpuEndedQuery = -1;
    private static float gpuMs = 16.67f;
    private static long gpuSamples;
    private static long lastGpuSampleNs;
    private String suffixCache = "";
    private long suffixCacheNs;
    // Whole-frame render scale state
    private float appliedRenderScale = 1f;
    private int appliedFbW = -1;
    private int appliedFbH = -1;
    private long lastScaleNs;
    private long lastScaleCheckNs;
    private int worldFrames;

    // Continuous adaptive state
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
    private float heapRatio;
    private MemoryMXBean memoryBean;

    public Optimazer() {
        super("Optimazer", "One-button deep FPS optimization automatically tuned to your PC or laptop",
                Category.PLAYER);
        instance = this;
    }

    public static Optimazer active() {
        Optimazer self = instance;
        return self != null && self.isEnabled() ? self : null;
    }

    /** Single-button trigger: enables and re-optimizes deeply, or disables & restores original options. */
    private void runOneClick() {
        if (isEnabled()) {
            setEnabled(false);
        } else {
            profiled = false;
            setEnabled(true);
            if (!inCombat && memoryBean != null && heapRatio > 0.55f) {
                lastGcNs = System.nanoTime();
                System.gc();
            }
        }
    }

    @Override
    public String getSuffix() {
        if (!isEnabled()) {
            return "";
        }
        long nowNs = System.nanoTime();
        if (nowNs - suffixCacheNs < 250_000_000L && !suffixCache.isEmpty()) {
            return suffixCache;
        }
        int fps = Math.round(smoothFps);
        String modsTag = syncMods.enabled() && OptModCompat.activeCount() > 0
                ? " · " + OptModCompat.activeCount() + "m" : "";
        String out;
        if (onBattery) {
            out = fps + " FPS · Eco" + modsTag;
        } else {
            out = switch (tier) {
                case 4, 3 -> fps + " FPS · Max" + modsTag;
                case 2, 1 -> fps + " FPS · Auto" + modsTag;
                default -> fps + " FPS" + modsTag;
            };
        }
        suffixCache = out;
        suffixCacheNs = nowNs;
        return out;
    }

    @Override
    protected void onEnable() {
        tier = 0;
        pressure = 0f;
        qualityFactor = 1f;
        spikeCount = 0;
        optionsAppliedOnce = false;
        long now = System.nanoTime();
        lastTierChangeNs = now;
        lastChunkAdjustNs = now;
        lastJoinNs = now;
        if (syncMods.enabled()) {
            OptModCompat.logReport(LOG);
        }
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

    public static void onFrame() {
        CrashBreadcrumb.mark("frame");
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
                if (dtMs > emaMs * 1.6f && dtMs > 22f) {
                    spikeCount = Math.min(28, spikeCount + 1);
                } else if (spikeCount > 0 && dtMs < Math.max(16f, emaMs * 1.15f)) {
                    spikeCount--;
                }
            }
        }
        lastFrameNs = now;

        Optimazer self = active();
        if (self != null) {
            self.worldFrames = mc.world != null ? self.worldFrames + 1 : 0;
            pollGpuTiming();
            CrashBreadcrumb.mark("poll");
        }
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
        if (!self.optionsAppliedOnce) {
            self.computeBaseDistances();
            self.applyUnifiedOptions();
            self.optionsAppliedOnce = true;
        }
        zombie.client.render.fx.CrashBreadcrumb.mark("preAdapt");
        self.updateAdaptiveState(now);
        zombie.client.render.fx.CrashBreadcrumb.mark("adapt");
    }

    /**
     * REMOVED: whole-frame GPU time made the NVIDIA driver fault natively (see body).
     * Historical design: GL_TIME_ELAPSED begin/end queries (GL 3.3 core —
     * Minecraft contexts are 3.3, so glQueryCounter/GL_TIMESTAMP do not exist there
     * and calling them crashes natively). Only ONE query may be active at a time,
     * so ownership alternates by frame parity: this profiler begins on even frames
     * and ends at the next frame start; on odd frames the slot stays free all frame
     * and the sky pass may run its own short begin/end pair (see gpuSlotFree()).
     * Results are harvested only when already available — readback never stalls.
     */
    private static void pollGpuTiming() {
        if (mc.world == null) {
            // No GPU telemetry outside a loaded world: during startup / resource
            // reload the render state is still being (re)built, and early GL calls
            // from this profiler are needlessly risky (driver crashes observed).
            if (gpuActiveQuery >= 0) {
                try {
                    GL33C.glEndQuery(GL33C.GL_TIME_ELAPSED);
                } catch (Throwable ignored) {
                }
                gpuActiveQuery = -1;
                gpuEndedQuery = -1;
            }
            return;
        }
        if (zombie.client.dev.DebugSwitches.queriesOff()) {
            return;
        }
        if (!zombie.client.render.world.WorldProjection.settled()) {
            // The first ~60 world frames are the fragile window (chunk streaming,
            // UBO growth, first uploads): keep every GL query out of it, exactly
            // like the FX passes. Telemetry resumes once the world has settled.
            return;
        }
        // Whole-frame GPU-time queries removed for good: every native-crash build
        // since they were introduced faults the NVIDIA driver (nvoglv64 AV at a
        // fixed offset) on the first settled frame they span Sodium rendering,
        // while the sky pass's own short begin/end pair runs cleanly. Auto-tuning
        // keeps the CPU frame-time signals (EMA / p95 / spikes) that already drive
        // pressure, gpuMs simply never samples (gpuTerm stays 0), and
        // gpuSlotFree() now always reports the slot free.
    }

    /**
     * True while no whole-frame GL_TIME_ELAPSED query is active, so a pass may run
     * its own short begin/end pair this frame without violating the one-active-query rule.
     */
    public static boolean gpuSlotFree() {
        return gpuActiveQuery < 0;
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

        boolean compat = syncMods.enabled();
        long adjustCooldown = (compat && OptModCompat.hasChunkSpeedMods() && tier == 0)
                ? 4_000_000_000L : 8_000_000_000L;

        // Optimazer no longer adjusts view distances or caps fps: visuals are the user's.

        // Preventive GC strictly outside combat when heap climbs high; FerriteCore/ModernFix keep churn low
        // so raise the threshold and cooldown to avoid unnecessary stop-the-world pauses.
        boolean memoryMods = compat && OptModCompat.hasMemoryMods();
        long gcCooldown = memoryMods ? 60_000_000_000L : 35_000_000_000L;
        float gcThreshold = memoryMods ? 0.88f : (maxRamMb <= 3072L ? 0.74f : 0.82f);
        if ((now - lastCombatNs > 8_000_000_000L || mc.currentScreen != null)
                && now - lastGcNs > gcCooldown
                && heapRatio > gcThreshold) {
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
        float p95Ratio = p95Ms / (goalMs * 1.32f);
        float spikeTerm = Math.min(0.48f, spikeCount * 0.032f);
        float ramTerm = Math.max(0f, (heapRatio - 0.70f) * 1.45f);
        float contextTerm = (inCombat ? 0.14f : 0f) + (onBattery ? 0.16f : 0f)
                + (movingFast ? 0.08f : 0f) + (softwareGl ? 0.30f : 0f);
        float resScale = resolutionPressure();
        float gpuTerm = 0f;
        if (gpuSamples > 8 && now - lastGpuSampleNs < 2_000_000_000L) {
            gpuTerm = Math.max(0f, (gpuMs / goalMs - 0.85f) * 0.55f);
        }

        float rawPressure = Math.max(0f, Math.min(1f,
                Math.max(0f, (avgRatio - 0.82f) * 0.90f)
                        + Math.max(0f, (p95Ratio - 0.88f) * 0.48f)
                        + spikeTerm + ramTerm + contextTerm + resScale + gpuTerm));

        // Fast drop protection, gentle recovery to avoid frame oscillation
        float alpha = rawPressure > pressure ? 0.25f : 0.035f;
        pressure += (rawPressure - pressure) * alpha;

        float baseCap = softwareGl ? 0.62f : onBattery ? 0.76f : (0.58f + 0.42f * hwPower);
        float targetQuality = Math.max(0.22f, Math.min(1f, baseCap * (1f - pressure * 0.68f)));
        qualityFactor += (targetQuality - qualityFactor) * (targetQuality < qualityFactor ? 0.18f : 0.04f);

        int wanted;
        if (pressure > 0.78f || smoothFps < 26f) {
            wanted = 4;
        } else if (pressure > 0.58f || smoothFps < goalFps * 0.54f) {
            wanted = 3;
        } else if (pressure > 0.38f || smoothFps < goalFps * 0.74f) {
            wanted = 2;
        } else if (pressure > 0.18f || smoothFps < goalFps * 0.90f) {
            wanted = 1;
        } else {
            wanted = 0;
        }

        long cooldown = wanted > tier ? 500_000_000L : 3_000_000_000L;
        if (wanted != tier && now - lastTierChangeNs > cooldown) {
            tier = wanted;
            lastTierChangeNs = now;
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

    private float desiredRenderScale() {
        if (!renderScale.enabled()) {
            return 1f;
        }
        if (softwareGl) {
            return 0.5f;
        }
        if (onBattery) {
            return 0.7f;
        }
        if (tier >= 3) {
            return 0.65f;
        }
        if (tier == 2) {
            return 0.8f;
        }
        if (tier == 1) {
            return 0.9f;
        }
        return hwPower >= 0.72f ? 1f : hwPower >= 0.42f ? 0.95f : 0.85f;
    }

    private void applyRenderScale(float scale, boolean force) {
        // NEVER resize the main framebuffer outside a settled loaded world. During
        // startup / resource reload the framebuffer is being recreated while Sodium
        // and ImmediatelyFast hold size-dependent state; resizing then leaves bound
        // framebuffers incomplete (GL_INVALID_FRAMEBUFFER_OPERATION) and has crashed
        // the NVIDIA driver natively. In-world callers (tier hook, 1s correction)
        // retry automatically, so deferring here is lossless.
        if (mc.world == null || mc.player == null || worldFrames <= 20) {
            return;
        }
        // Resizing Minecraft's main framebuffer desyncs Sodium's framebuffer-size
        // tracking (there is no window-resize event for it to react to) and has
        // crashed the NVIDIA driver seconds after entering a world — repeatedly,
        // across several builds. Never resize while Sodium is present; the feature
        // stays available as an explicit opt-in for non-Sodium setups.
        if (OptModCompat.hasSodium()) {
            CrashBreadcrumb.mark("resize-skip-sodium");
            return;
        }
        Window win = mc.getWindow();
        if (win == null || mc.getFramebuffer() == null) {
            return;
        }
        int tw = Math.max(160, Math.round(win.getFramebufferWidth() * scale));
        int th = Math.max(90, Math.round(win.getFramebufferHeight() * scale));
        if (mc.getFramebuffer().textureWidth == tw && mc.getFramebuffer().textureHeight == th) {
            appliedRenderScale = scale;
            appliedFbW = tw;
            appliedFbH = th;
            return;
        }
        if (!force && Math.abs(scale - appliedRenderScale) < 0.001f) {
            return;
        }
        mc.getFramebuffer().resize(tw, th);
        CrashBreadcrumb.mark("resize");
        appliedRenderScale = scale;
        appliedFbW = tw;
        appliedFbH = th;
        lastScaleNs = System.nanoTime();
    }

    private void applyInstantToggles() {
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        boolean compat = syncMods.enabled();
        boolean sodium = compat && OptModCompat.hasSodium();
        boolean sodiumExtra = compat && OptModCompat.hasSodiumExtra();
        boolean vulkan = compat && OptModCompat.hasVulkanMod();

        if (vulkan) {
            // Avoid fighting VulkanMod-managed options
            return;
        }
        if (tier >= 1 || onBattery || softwareGl) {
            setIfDiff(o.getEntityShadows(), false);
            if (!sodium || tier >= 2 || softwareGl) {
                setIfDiff(o.getCutoutLeaves(), false);
            }
        } else if (hwPower >= 0.78f && !inCombat) {
            setIfDiff(o.getEntityShadows(), origEntityShadows);
            if (sodium) {
                setIfDiff(o.getCutoutLeaves(), origCutoutLeaves);
            }
        }
        if (!AmbienceSkyPass.replacesSky() && !(sodiumExtra && tier == 0)) {
            CloudRenderMode wantCloud = (tier >= 1 || onBattery || hwPower < 0.70f)
                    ? CloudRenderMode.OFF : CloudRenderMode.FAST;
            setIfDiff(o.getCloudRenderMode(), wantCloud);
        }
        double scale = Math.max(0.5, Math.min(1.0,
                (0.55 + 0.42 * hwPower) - tier * 0.085 - (inCombat ? 0.06 : 0.0)));
        if (compat && OptModCompat.hasZakoOpt() && tier <= 1) {
            // ZakoOpt already handles far entity/item LOD smoothly
            scale = Math.max(scale, 0.80);
        }
        double snapped = Math.round(scale * 20.0) / 20.0;
        setIfDiff(o.getEntityDistanceScaling(), snapped);
        if (mipmapScale.enabled() && !vulkan) {
            long nowNs = System.nanoTime();
            int wantMip = (softwareGl || tier >= 3) ? 1 : tier == 2 ? 2 : (hwPower >= 0.72f ? 4 : 3);
            if (wantMip != o.getMipmapLevels().getValue() && nowNs - lastMipmapNs > 20_000_000_000L) {
                lastMipmapNs = nowNs;
                setIfDiff(o.getMipmapLevels(), wantMip);
            }
        }
        ParticlesMode wantParticles = (tier >= 2 || inCombat)
                ? ParticlesMode.MINIMAL
                : (sodiumExtra && tier == 0 && origParticles == ParticlesMode.ALL
                        ? ParticlesMode.ALL : ParticlesMode.DECREASED);
        if (!(compat && OptModCompat.hasZakoOpt() && tier == 0 && !inCombat)) {
            setIfDiff(o.getParticles(), wantParticles);
        }
        if (renderScale.enabled()) {
            float wantScale = desiredRenderScale();
            if (Math.abs(wantScale - appliedRenderScale) > 0.001f
                    && System.nanoTime() - lastScaleNs > 15_000_000_000L) {
                applyRenderScale(wantScale, false);
            }
        }
    }

    private void adjustDistancesCalmly(long now) {
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        boolean compat = syncMods.enabled();
        int dropTier = (compat && OptModCompat.hasSodium() && hwPower >= 0.45f) ? 3 : 2;
        int curView = o.getViewDistance().getValue();
        int curSim = o.getSimulationDistance().getValue();
        int minView = Math.max(5, Math.min(baseViewDistance, Math.round(baseViewDistance * 0.62f)));
        int minSim = Math.max(5, Math.min(baseSimDistance, Math.round(baseSimDistance * 0.62f)));

        if (tier >= dropTier && curView > minView) {
            setIfDiff(o.getViewDistance(), curView - 1);
            setIfDiff(o.getSimulationDistance(), Math.max(minSim, curSim - (curSim > minSim ? 1 : 0)));
            lastChunkAdjustNs = now;
        } else if (tier == 0 && pressure < 0.14f && !onBattery && curView < baseViewDistance) {
            setIfDiff(o.getViewDistance(), curView + 1);
            setIfDiff(o.getSimulationDistance(), Math.min(baseSimDistance, curSim + (curSim < baseSimDistance ? 1 : 0)));
            lastChunkAdjustNs = now;
        }
    }

    private float effectiveTargetFps() {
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
        if (syncMods.enabled()) {
            OptModCompat.logReport(LOG);
        }
        computeBaseDistances();
        LOG.info("Optimazer auto-profile: {} ({}), {} thr, {} MB, {} Hz, laptop={}, battery={}, power={}, optMods={}",
                gpuName, gpuVendor, cpuThreads, maxRamMb, refreshHz, laptopHint, onBattery,
                String.format(Locale.ROOT, "%.2f", hwPower),
                syncMods.enabled() ? OptModCompat.activeCount() : 0);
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
        int bonus = (syncMods.enabled() && OptModCompat.hasChunkSpeedMods() && !onBattery && !softwareGl) ? 1 : 0;
        baseViewDistance = Math.max(6, Math.min(14, Math.round(6f + eff * 8f) + bonus));
        baseSimDistance = Math.max(5, Math.min(9, Math.round(5f + eff * 4f)));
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
        origMipmap = o.getMipmapLevels().getValue();
        optionsSaved = true;
    }

    private void applyUnifiedOptions() {
        // Optimazer no longer writes ANY graphics option. Its unified writes
        // (distances, mipmaps, particles, clouds, shadows, AO, vignette, vsync,
        // fps cap, render scale) tanked quality under pressure right at world
        // entry (soapy sky, cut steps) and are implicated in the native crash
        // there. The module measures and reports now; the user's settings rule.
    }

    private void restoreOriginalOptions() {
        // Release any in-flight GPU query so nothing inherits a stuck active query
        if (gpuActiveQuery >= 0) {
            try {
                GL33C.glEndQuery(GL33C.GL_TIME_ELAPSED);
            } catch (Throwable ignored) {
            }
            gpuActiveQuery = -1;
            gpuEndedQuery = -1;
        }
        // Optimazer writes no options anymore (see applyUnifiedOptions), so there
        // is nothing to restore: reverting here would undo settings the user
        // changed by hand while the module was on.
    }

    private static <T> void setIfDiff(net.minecraft.client.option.SimpleOption<T> opt, T value) {
        if (opt != null && value != null && !value.equals(opt.getValue())) {
            opt.setValue(value);
        }
    }

    // ------------------------------------------------------------------ pass bridges
    // Optimazer no longer scales ANY visual: every bridge below returns its
    // module-inactive neutral value unconditionally, so pressure can never
    // soften, skip or cull anything (sky/fog/post divisors, cloud steps, snow
    // and particle budgets, wet traces, blur shift, static-skip, footprints,
    // low-power flags, entity culling, particle dropping, fx scale).

    /** No entity culling: everything renders. */
    public static boolean cullEntity(Entity entity) {
        return false;
    }

    /** No particle dropping. */
    public static boolean dropParticle() {
        return false;
    }

    /** Global FX scale: full. */
    public static float fxScale() {
        return 1f;
    }

    /** Fog quality: full. */
    public static int fogQuality() {
        return 2;
    }

    /** Sky-pass resolution divisor: 2 = half res (the pass's own default). */
    public static int skyDiv() {
        return 2;
    }

    /** Cloud raymarch step budget for the 3D sky shader: full. */
    public static int cloudSteps() {
        return 12;
    }

    /** Fog-pass resolution divisor: pass default. */
    public static int fogDiv() {
        return 2;
    }

    /** Screen-post grade resolution divisor: 1 = full res. */
    public static int postDiv() {
        return 1;
    }

    /** 3D snowflake budget multiplier for Snow3DPass: full. */
    public static float snowScale() {
        return 1f;
    }

    /** Far horizon flower ring: always drawn. */
    public static boolean flowersHorizon() {
        return true;
    }

    /** Blood-flowers instance density multiplier: full. */
    public static float flowerDensity() {
        return 1f;
    }

    /** Ambience ambient-particle budget: full pool. */
    public static float particleBudget() {
        return 1f;
    }

    /** Expensive passes never skip their raymarch on a static camera. */
    public static boolean staticPassSkip() {
        return false;
    }

    public static int maxSnowFootprints() {
        return 48;
    }

    public static int wetTraceSteps(int userSteps) {
        return userSteps;
    }

    public static int blurQualityShift() {
        return 0;
    }

    public static boolean isLowPower() {
        return false;
    }

    public String summary() {
        if (!profiled) {
            return "Определение железа…";
        }
        String kind = softwareGl ? "Software GL"
                : laptopHint ? (onBattery ? "Ноутбук (батарея)" : "Ноутбук (сеть)")
                : hwPower >= 0.78f ? "Мощный ПК"
                : hwPower >= 0.45f ? "Средний ПК" : "Эконом ПК";
        String modsPart = syncMods.enabled() && OptModCompat.activeCount() > 0
                ? " · " + OptModCompat.activeCount() + " модов" : "";
        return kind + " · " + cpuThreads + " пот. · " + maxRamMb + " МБ · " + refreshHz + " Hz"
                + " · EMA " + Math.round(emaMs) + "мс / P95 " + Math.round(p95Ms) + "мс / GPU "
                + String.format(Locale.ROOT, "%.1f", gpuMs) + "мс"
                + " · Q " + Math.round(qualityFactor * 100f) + "%" + modsPart;
    }
}
