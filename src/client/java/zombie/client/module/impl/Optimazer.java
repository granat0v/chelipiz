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
     * Whole-frame GPU time via GL_TIME_ELAPSED begin/end queries (GL 3.3 core —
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
        gpuFrameNo++;
        try {
            if (GPU_QUERIES[0] == 0) {
                GPU_QUERIES[0] = GL33C.glGenQueries();
                GPU_QUERIES[1] = GL33C.glGenQueries();
                gpuActiveQuery = -1;
                gpuEndedQuery = -1;
                gpuQueryIdx = 0;
            }
            // 1) Harvest the query ended last frame (non-blocking)
            if (gpuEndedQuery >= 0) {
                GL33C.glGetQueryObjectuiv(GPU_QUERIES[gpuEndedQuery], GL33C.GL_QUERY_RESULT_AVAILABLE, GPU_SCRATCH);
                if (GPU_SCRATCH.get(0) != 0) {
                    GL33C.glGetQueryObjectuiv(GPU_QUERIES[gpuEndedQuery], GL33C.GL_QUERY_RESULT, GPU_SCRATCH);
                    float ms = Integer.toUnsignedLong(GPU_SCRATCH.get(0)) / 1_000_000f;
                    if (ms > 0.1f && ms < 500f) {
                        gpuMs = gpuSamples == 0 ? ms : gpuMs + (ms - gpuMs) * 0.08f;
                        gpuSamples++;
                        lastGpuSampleNs = System.nanoTime();
                    }
                    gpuEndedQuery = -1;
                }
            }
            // 2) End the query begun last frame, before anything else begins this frame
            if (gpuActiveQuery >= 0) {
                GL33C.glEndQuery(GL33C.GL_TIME_ELAPSED);
                gpuEndedQuery = gpuActiveQuery;
                gpuActiveQuery = -1;
            }
            // 3) Begin on even frames only; odd frames leave the slot free for pass-local queries
            if ((gpuFrameNo & 1L) == 0L && gpuEndedQuery < 0) {
                int idx = 1 - gpuQueryIdx;
                GL33C.glBeginQuery(GL33C.GL_TIME_ELAPSED, GPU_QUERIES[idx]);
                gpuActiveQuery = idx;
                gpuQueryIdx = idx;
            }
        } catch (Throwable ignored) {
            // Telemetry is best-effort: force a sane slate (no stuck active query)
            try {
                GL33C.glEndQuery(GL33C.GL_TIME_ELAPSED);
            } catch (Throwable ignored2) {
            }
            gpuActiveQuery = -1;
            gpuEndedQuery = -1;
            GPU_QUERIES[0] = 0;
            GPU_QUERIES[1] = 0;
        }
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
        if (renderScale.enabled() && now - lastScaleCheckNs > 1_000_000_000L) {
            lastScaleCheckNs = now;
            Window win = mc.getWindow();
            if (win != null && !win.isMinimized() && mc.getFramebuffer() != null) {
                float want = desiredRenderScale();
                if (Math.abs(want - appliedRenderScale) > 0.001f) {
                    // Also performs the deferred first application (world-gated above)
                    applyRenderScale(want, false);
                } else {
                    int wantW = Math.max(160, Math.round(win.getFramebufferWidth() * appliedRenderScale));
                    if (mc.getFramebuffer().textureWidth != wantW) {
                        applyRenderScale(appliedRenderScale, true);
                    }
                }
            }
        }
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

        // Safe view/simulation distance tuning strictly outside combat & after world warmup
        if (!inCombat && mc.currentScreen == null && !mc.getWindow().isMinimized()
                && now - lastJoinNs > 6_000_000_000L
                && now - lastChunkAdjustNs > adjustCooldown) {
            adjustDistancesCalmly(now);
        }

        // Unfocused FPS throttle (delegated to Dynamic FPS when installed so they never fight over maxFps)
        GameOptions o = mc.options;
        if (o != null && !(compat && OptModCompat.hasDynamicFps())) {
            int wantCap = (mc.getWindow() != null && mc.getWindow().isMinimized()) ? 15
                    : onBattery ? Math.min(90, Math.max(60, refreshHz))
                    : (dedicatedGpu && tier == 0 && !softwareGl) ? Math.min(260, Math.max(240, refreshHz * 2))
                    : Math.min(260, Math.max(120, refreshHz * 2));
            setIfDiff(o.getMaxFps(), wantCap);
        }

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

        GameOptions opt = mc.options;
        if (opt != null && AmbienceSkyPass.replacesSky()
                && !(syncMods.enabled() && OptModCompat.hasVulkanMod())) {
            setIfDiff(opt.getCloudRenderMode(), CloudRenderMode.OFF);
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
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        saveOriginalOptions(o);

        boolean compat = syncMods.enabled();
        boolean sodium = compat && OptModCompat.hasSodium();
        boolean sodiumExtra = compat && OptModCompat.hasSodiumExtra();
        boolean dynamicFps = compat && OptModCompat.hasDynamicFps();
        boolean vulkan = compat && OptModCompat.hasVulkanMod();

        boolean high = hwPower >= 0.72f && !onBattery;
        boolean mid = hwPower >= 0.42f && !softwareGl;

        setIfDiff(o.getViewDistance(), baseViewDistance);
        setIfDiff(o.getSimulationDistance(), baseSimDistance);
        double entityScale = high ? 0.85 : mid ? 0.72 : 0.55;
        if (compat && OptModCompat.hasZakoOpt()) {
            entityScale = Math.max(entityScale, 0.85);
        }
        setIfDiff(o.getEntityDistanceScaling(), entityScale);
        if (!(compat && OptModCompat.hasZakoOpt() && high)) {
            setIfDiff(o.getParticles(), high ? ParticlesMode.DECREASED : ParticlesMode.MINIMAL);
        }
        if (!AmbienceSkyPass.replacesSky() && !(sodiumExtra && high)) {
            setIfDiff(o.getCloudRenderMode(), high ? CloudRenderMode.FAST : CloudRenderMode.OFF);
        }
        if (!sodiumExtra) {
            setIfDiff(o.getCloudRenderDistance(), high ? 16 : 6);
            setIfDiff(o.getBiomeBlendRadius(), high ? 1 : 0);
        }
        if (mipmapScale.enabled() && !vulkan) {
            int mip = softwareGl ? 1 : hwPower >= 0.72f ? 4 : hwPower >= 0.42f ? 3 : 2;
            setIfDiff(o.getMipmapLevels(), mip);
        }
        setIfDiff(o.getEntityShadows(), false);
        if (!vulkan) {
            // Sodium keeps AO much cheaper than vanilla
            setIfDiff(o.getAo(), sodium ? (hwPower >= 0.30f && !softwareGl) : mid);
            setIfDiff(o.getCutoutLeaves(), sodium && high);
            setIfDiff(o.getVignette(), false);
            setIfDiff(o.getEnableVsync(), false);
        }
        if (!dynamicFps || (!onBattery && (mc.getWindow() == null || !mc.getWindow().isMinimized()))) {
            int cap = onBattery ? Math.min(90, Math.max(60, refreshHz))
                    : (dedicatedGpu && !softwareGl) ? Math.min(260, Math.max(240, refreshHz * 2))
                    : Math.min(260, Math.max(120, refreshHz * 2));
            setIfDiff(o.getMaxFps(), cap);
        }
        applyRenderScale(desiredRenderScale(), true);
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
        Window win = mc.getWindow();
        if (win != null && mc.getFramebuffer() != null && appliedRenderScale != 1f) {
            if (mc.world != null && mc.player != null) {
                mc.getFramebuffer().resize(Math.max(160, win.getFramebufferWidth()),
                        Math.max(90, win.getFramebufferHeight()));
            }
            // In a menu the restore resize is deferred; back in-world the 1s
            // correction sees the size mismatch (appliedRenderScale == 1f) and
            // restores full size then. Never resize during reload/unload flux.
            appliedRenderScale = 1f;
            appliedFbW = -1;
            appliedFbH = -1;
        }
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
        setIfDiff(o.getMipmapLevels(), origMipmap);
        optionsSaved = false;
    }

    private static <T> void setIfDiff(net.minecraft.client.option.SimpleOption<T> opt, T value) {
        if (opt != null && value != null && !value.equals(opt.getValue())) {
            opt.setValue(value);
        }
    }

    // ------------------------------------------------------------------ deep culling & scaling hooks

    /** Smart entity culling (never hides players, bosses, crystals or projectiles). */
    public static boolean cullEntity(Entity entity) {
        Optimazer self = active();
        if (self == null || entity == null || mc.player == null) {
            return false;
        }
        if (entity == mc.player || entity instanceof PlayerEntity || entity instanceof ProjectileEntity
                || entity instanceof EndCrystalEntity || entity instanceof EnderDragonEntity
                || entity instanceof WitherEntity || entity instanceof WardenEntity) {
            return false;
        }
        double d2 = entity.squaredDistanceTo(mc.player);
        if (d2 < 100.0) {
            return false;
        }
        float q = self.qualityFactor;
        boolean pvp = self.inCombat;
        boolean compat = self.syncMods.enabled();
        boolean hasEntityCulling = compat && OptModCompat.hasEntityCulling();
        boolean hasZako = compat && OptModCompat.hasZakoOpt();
        boolean hasClumps = compat && OptModCompat.hasClumps();

        if (entity instanceof ArmorStandEntity || entity instanceof ItemFrameEntity || entity instanceof AmbientEntity) {
            double max = pvp ? 14.0 : 12.0 + 24.0 * q;
            return d2 > max * max;
        }
        if (entity instanceof ExperienceOrbEntity) {
            // Clumps merges XP orbs into fewer entities — keep a wider range so merged orbs stay visible
            double max = hasClumps ? (24.0 + 14.0 * q) : (pvp ? 10.0 : 9.0 + 18.0 * q);
            return d2 > max * max;
        }
        if (entity instanceof ItemEntity) {
            double base = hasZako && self.tier <= 1 ? 24.0 : 12.0;
            double max = pvp ? (hasZako ? 24.0 : 18.0) : base + 26.0 * q;
            return d2 > max * max;
        }
        if (entity instanceof PassiveEntity) {
            double max = (hasZako && self.tier <= 1 ? 26.0 : 14.0) + 40.0 * q;
            if (d2 > max * max) {
                return true;
            }
            if (!hasEntityCulling && d2 > 18.0 * 18.0 && self.tier >= 1 && !inFront(entity)) {
                return true;
            }
        }
        if (entity instanceof Monster && self.tier >= (hasZako ? 2 : 1)) {
            double max = 20.0 + 26.0 * q;
            if (d2 > max * max && !inFront(entity)) {
                return true;
            }
        }
        // Behind-camera clutter cull; delegate wall/occlusion raytracing to EntityCulling when present at low tier
        if ((!hasEntityCulling || self.tier >= 2)
                && d2 > 16.0 * 16.0 && !inFront(entity) && !(entity instanceof Monster)) {
            return true;
        }
        return false;
    }

    private static boolean inFront(Entity entity) {
        Vec3d look = mc.player.getRotationVec(1f);
        Vec3d delta = entity.getBoundingBox().getCenter().subtract(mc.player.getEyePos());
        double len = delta.length();
        return len < 0.001 || look.dotProduct(delta) / len > 0.05;
    }

    /** Adaptive vanilla particle throttling. */
    public static boolean dropParticle() {
        Optimazer self = active();
        if (self == null) {
            return false;
        }
        boolean compat = self.syncMods.enabled();
        boolean externalParticles = compat && (OptModCompat.hasZakoOpt() || OptModCompat.hasParticleCore());
        float base = (externalParticles && self.tier == 0 && !self.inCombat) ? 0.0f : 0.15f;
        float dropChance = Math.max(0f, Math.min(0.94f,
                base + self.pressure * 0.80f + (self.inCombat ? 0.16f : 0f) - (self.hwPower >= 0.85f ? 0.15f : 0f)));
        return dropChance > 0.02f && ThreadLocalRandom.current().nextFloat() < dropChance;
    }

    public static float fxScale() {
        Optimazer self = active();
        return self == null ? 1f : self.qualityFactor;
    }

    public static int fogQuality() {
        Optimazer self = active();
        if (self == null) {
            return 2;
        }
        if (self.softwareGl || self.tier >= 3 || self.qualityFactor < 0.42f) {
            return 0;
        }
        return self.tier >= 1 || self.qualityFactor < 0.75f ? 1 : 2;
    }

    /** Sky-pass resolution divisor: 2 = half res, 3 = third, 4 = quarter (16x fewer pixels). */
    public static int skyDiv() {
        Optimazer self = active();
        if (self == null || !self.adaptivePasses.enabled()) {
            return 2;
        }
        if (self.softwareGl || self.tier >= 3) {
            return 4;
        }
        if (self.tier >= 2 || self.onBattery || self.qualityFactor < 0.60f) {
            return 3;
        }
        return 2;
    }

    /** Cloud raymarch step budget for the 3D sky shader (12 full .. 5 minimal). */
    public static int cloudSteps() {
        Optimazer self = active();
        if (self == null || !self.adaptivePasses.enabled()) {
            return 12;
        }
        if (self.softwareGl) {
            return 5;
        }
        if (self.tier >= 3) {
            return 6;
        }
        if (self.tier == 2) {
            return 8;
        }
        if (self.tier == 1 || self.onBattery) {
            return 10;
        }
        return 12;
    }

    /** Fog-pass resolution divisor (2 = half res .. 4 = quarter). */
    public static int fogDiv() {
        Optimazer self = active();
        if (self == null || !self.adaptivePasses.enabled()) {
            return 2;
        }
        if (self.softwareGl || self.tier >= 3) {
            return 4;
        }
        if (self.tier >= 1 || self.onBattery) {
            return 3;
        }
        return 2;
    }

    /** Screen-post grade resolution divisor: 2 renders the whole grade at quarter pixels when pressed. */
    public static int postDiv() {
        Optimazer self = active();
        if (self == null || !self.adaptivePasses.enabled()) {
            return 1;
        }
        return (self.softwareGl || self.tier >= 2) ? 2 : 1;
    }

    /** 3D snowflake budget multiplier for Snow3DPass (1 = full). */
    public static float snowScale() {
        Optimazer self = active();
        if (self == null) {
            return 1f;
        }
        if (self.softwareGl) {
            return 0.25f;
        }
        if (self.tier >= 3) {
            return 0.35f;
        }
        if (self.tier == 2) {
            return 0.55f;
        }
        if (self.tier == 1) {
            return 0.75f;
        }
        return self.onBattery ? 0.6f : 1f;
    }

    /** Far horizon flower ring: the first thing to drop under pressure (CPU cull + instances). */
    public static boolean flowersHorizon() {
        Optimazer self = active();
        if (self == null) {
            return true;
        }
        return !self.softwareGl && self.tier < 2 && !self.onBattery;
    }

    /** Blood-flowers instance density multiplier by tier. */
    public static float flowerDensity() {
        Optimazer self = active();
        if (self == null) {
            return 1f;
        }
        if (self.softwareGl) {
            return 0.35f;
        }
        return switch (self.tier) {
            case 3, 4 -> 0.45f;
            case 2 -> 0.6f;
            case 1 -> 0.8f;
            default -> 1f;
        };
    }

    /** Ambience ambient-particle budget (respawn gate). 1 = full pool. */
    public static float particleBudget() {
        Optimazer self = active();
        if (self == null) {
            return 1f;
        }
        if (self.softwareGl) {
            return 0.35f;
        }
        if (self.tier >= 3) {
            return 0.45f;
        }
        if (self.tier == 2) {
            return 0.6f;
        }
        if (self.tier == 1) {
            return 0.8f;
        }
        return self.onBattery ? 0.7f : 1f;
    }

    /** True when expensive passes may skip their raymarch in menus (static camera, stale texture reused). */
    public static boolean staticPassSkip() {
        Optimazer self = active();
        return self != null && self.adaptivePasses.enabled();
    }

    public static int maxSnowFootprints() {
        Optimazer self = active();
        if (self == null) {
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

    public static int wetTraceSteps(int userSteps) {
        Optimazer self = active();
        if (self == null) {
            return userSteps;
        }
        if (self.softwareGl || self.tier >= 3) {
            return Math.min(userSteps, 10);
        }
        if (self.tier >= 1 || self.onBattery) {
            return Math.min(userSteps, 18);
        }
        return userSteps;
    }

    public static int blurQualityShift() {
        Optimazer self = active();
        if (self == null) {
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
