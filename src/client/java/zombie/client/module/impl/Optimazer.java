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
import zombie.client.render.fx.AmbienceSkyPass;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL11;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.module.Category;
import zombie.client.module.Module;
import net.fabricmc.loader.api.FabricLoader;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.render.font.Icons;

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
    private final ActionSetting optimizeButton = add(new ActionSetting("Оптимизировать", Icons.BOLT, this::runOneClick)
            .busyWhen(this::isOptimizing, "Оптимизирую…")
            .busyProgress(this::optimizeProgress)
            .describe("Применить оптимальные настройки под ваше железо и показать замер FPS до и после"));
    private final ActionSetting maxFpsButton = add(new ActionSetting("Макс. FPS", Icons.BOLT, this::runMaxClick)
            .busyWhen(this::isOptimizing, "Оптимизирую…")
            .busyProgress(this::optimizeProgress)
            .describe("Агрессивный пресет: частицы минимум, дальность сущностей 0.5, облака и бленд биомов выкл, FPS без капа. Дистанции прорисовки не трогает; откат — выключить модуль"));
    private final ActionSetting openModsButton = add(new ActionSetting("Папка mods", Icons.FOLDER, Optimazer::openModsFolder)
            .describe("Открыть папку mods: Sodium — самый большой прирост FPS без потери качества (на ванильном рендере потолка не обойти)"));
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

    // Continuous adaptive state
    private float pressure;
    private float qualityFactor = 1f;
    private int tier;
    private boolean optionsAppliedOnce;
    private long lastTierChangeNs;
    private long lastCombatNs;
    private long lastJoinNs;
    private boolean maxPreset;
    private boolean maxPresetPending;
    private long optimizingUntilNs;
    private int boostFromFps;
    private int boostToFps;
    private long boostShowUntilNs;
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
        applyOptimization(false);
    }

    private void runMaxClick() {
        applyOptimization(true);
    }

    /**
     * Applies the profile now (never toggles the module off — restore is the module
     * switch) and measures FPS before/after for the suffix readout.
     */
    private void applyOptimization(boolean max) {
        boostFromFps = Math.round(smoothFps);
        boostToFps = 0;
        boostShowUntilNs = 0;
        optimizingUntilNs = System.nanoTime() + 1_200_000_000L;
        maxPreset = max;
        maxPresetPending = max;
        profiled = false;
        if (!isEnabled()) {
            setEnabled(true);
        } else {
            optionsAppliedOnce = false;
        }
    }

    private boolean isOptimizing() {
        return optimizingUntilNs != 0;
    }

    private double optimizeProgress() {
        long until = optimizingUntilNs;
        if (until == 0) {
            return -1.0;
        }
        double left = (until - System.nanoTime()) / 1_200_000_000.0;
        return Math.max(0.0, Math.min(1.0, 1.0 - left));
    }

    @Override
    public String getSuffix() {
        if (!isEnabled()) {
            return "";
        }
        if (boostToFps > 0 && System.nanoTime() < boostShowUntilNs) {
            return boostFromFps + " -> " + boostToFps + " FPS";
        }
        int fps = Math.round(smoothFps);
        String modsTag = syncMods.enabled() && OptModCompat.activeCount() > 0
                ? " · " + OptModCompat.activeCount() + "m" : "";
        String sodiumTag = syncMods.enabled() && !OptModCompat.hasSodium() ? " · нет Sodium" : "";
        if (onBattery) {
            return fps + " FPS · Eco" + modsTag + sodiumTag;
        }
        return switch (tier) {
            case 4, 3 -> fps + " FPS · Max" + modsTag + sodiumTag;
            case 2, 1 -> fps + " FPS · Auto" + modsTag + sodiumTag;
            default -> fps + " FPS" + modsTag + sodiumTag;
        };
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
        maxPreset = false;
        maxPresetPending = false;
        optimizingUntilNs = 0;
        boostToFps = 0;
        restoreOriginalOptions();
        optionsAppliedOnce = false;
    }

    // ------------------------------------------------------------------ per-frame hook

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
                if (dtMs > emaMs * 1.6f && dtMs > 22f) {
                    spikeCount = Math.min(28, spikeCount + 1);
                } else if (spikeCount > 0 && dtMs < Math.max(16f, emaMs * 1.15f)) {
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
        if (!self.optionsAppliedOnce) {
            self.computeBaseDistances();
            self.applyUnifiedOptions();
            if (self.maxPresetPending) {
                self.applyMaxPresetOptions();
                self.maxPresetPending = false;
            }
            self.optionsAppliedOnce = true;
        }
        if (self.optimizingUntilNs != 0 && now >= self.optimizingUntilNs) {
            self.optimizingUntilNs = 0;
            self.boostToFps = Math.round(smoothFps);
            self.boostShowUntilNs = now + 8_000_000_000L;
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
        // NOTE: view/simulation distance is set ONCE in applyUnifiedOptions and
        // never touched again at runtime — stepping it live reloads chunks.

        // Unfocused FPS throttle (delegated to Dynamic FPS when installed so they never fight over maxFps)
        GameOptions o = mc.options;
        if (o != null && !(compat && OptModCompat.hasDynamicFps())) {
            // 260 is the vanilla "unlimited" step (higher values validate back to it);
            // capping at refresh*2 used to halve attainable FPS on 60 Hz displays.
            int wantCap = (mc.getWindow() != null && mc.getWindow().isMinimized()) ? 15 : 260;
            setIfDiff(o.getMaxFps(), wantCap);
        }

        // No explicit System.gc(): on modern GCs it only adds stop-the-world hitches.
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

        float rawPressure = Math.max(0f, Math.min(1f,
                Math.max(0f, (avgRatio - 0.82f) * 0.90f)
                        + Math.max(0f, (p95Ratio - 0.88f) * 0.48f)
                        + spikeTerm + ramTerm + contextTerm + resScale));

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
        ParticlesMode wantParticles = (tier >= 2 || inCombat)
                ? ParticlesMode.MINIMAL
                : (sodiumExtra && tier == 0 && origParticles == ParticlesMode.ALL
                        ? ParticlesMode.ALL : ParticlesMode.DECREASED);
        if (!(compat && OptModCompat.hasZakoOpt() && tier == 0 && !inCombat)) {
            setIfDiff(o.getParticles(), wantParticles);
        }
        if (maxPreset) {
            applyMaxPresetOptions();
        }
    }

    /**
     * Aggressive one-click preset, deliberately free of eye-visible cuts: no render
     * scaling, distances keep the player's floors. Re-applied after tier tweaks so
     * it sticks until the module (or the normal optimize) is switched off.
     */
    private void applyMaxPresetOptions() {
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        saveOriginalOptions(o);
        boolean compat = syncMods.enabled();
        setIfDiff(o.getEntityDistanceScaling(), 0.5);
        if (!(compat && OptModCompat.hasZakoOpt() && tier == 0 && !inCombat)) {
            setIfDiff(o.getParticles(), ParticlesMode.MINIMAL);
        }
        if (AmbienceSkyPass.replacesSky() && !(compat && OptModCompat.hasSodiumExtra())) {
            setIfDiff(o.getCloudRenderMode(), CloudRenderMode.OFF);
        }
        if (!(compat && OptModCompat.hasSodiumExtra())) {
            setIfDiff(o.getBiomeBlendRadius(), 0);
        }
        setIfDiff(o.getEntityShadows(), false);
        setIfDiff(o.getMaxFps(), 260);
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
        if (syncMods.enabled() && !OptModCompat.hasSodium()) {
            LOG.warn("Sodium is not installed: it is the single biggest no-loss FPS boost "
                    + "(often 2x on chunk-heavy scenes). Drop Sodium into the mods folder.");
        }
    }

    private static void openModsFolder() {
        try {
            net.minecraft.util.Util.getOperatingSystem().open(
                    FabricLoader.getInstance().getGameDir().resolve("mods"));
        } catch (Throwable ignored) {
        }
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

        // The player's own distance is a floor: the auto-profile may raise it on weak
        // defaults, but never drags a hand-set value down (it used to reset everyone to
        // the profile's 14-chunk cap on every relaunch).
        setIfDiff(o.getViewDistance(), Math.max(baseViewDistance, origViewDistance));
        setIfDiff(o.getSimulationDistance(), Math.max(baseSimDistance, origSimDistance));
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
        setIfDiff(o.getEntityShadows(), false);
        if (!vulkan) {
            // Sodium keeps AO much cheaper than vanilla
            setIfDiff(o.getAo(), sodium ? (hwPower >= 0.30f && !softwareGl) : mid);
            setIfDiff(o.getCutoutLeaves(), sodium && high);
            setIfDiff(o.getVignette(), false);
            setIfDiff(o.getEnableVsync(), false);
        }
        if (!dynamicFps || (!onBattery && (mc.getWindow() == null || !mc.getWindow().isMinimized()))) {
            // 260 is the vanilla unlimited step; lower caps silently halved FPS.
            setIfDiff(o.getMaxFps(), 260);
        }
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
                + " · EMA " + Math.round(emaMs) + "мс / P95 " + Math.round(p95Ms) + "мс"
                + " · Q " + Math.round(qualityFactor * 100f) + "%" + modsPart;
    }
}
