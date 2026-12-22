package zombie.client.module.impl;

import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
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
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Built-in performance optimizer without external mods:
 * <ul>
 *   <li>Inspects CPU threads, JVM memory, GPU renderer and monitor refresh rate to pick the best
 *       vanilla {@link GameOptions} automatically (fully restored when disabled).</li>
 *   <li>Tracks real frame times and combat state (PvP anti-freeze) to smoothly adjust entity culling,
 *       vanilla particle throttling and HUD blur reuse on the fly — never rebuilding chunks mid-fight.</li>
 *   <li>Runs preventive GC strictly outside combat when heap pressure is high, avoiding stop-the-world
 *       stutters in duels.</li>
 * </ul>
 */
public final class Optimazer extends Module {
    private static final Logger LOG = LoggerFactory.getLogger("Zombie/Optimazer");
    private static Optimazer instance;

    private final ModeSetting profile = add(new ModeSetting("Profile", "Auto",
            "Auto", "PvP", "Balanced", "Max FPS", "Quality")
            .describe("Hardware-aware preset for game options and dynamic tuning"));
    private final NumberSetting targetFps = add(new NumberSetting("Target FPS", 0, 0, 360, 15).suffix(" FPS")
            .describe("0 follows your monitor refresh rate"));
    private final BoolSetting applyOptions = add(new BoolSetting("Apply game options", true)
            .describe("Applies the best Minecraft video settings for this PC and restores them on disable"));
    private final BoolSetting dynamicPvp = add(new BoolSetting("Dynamic PvP", true)
            .describe("Silently adjusts lightweight limits on FPS drops and protects duels from freezes"));
    private final BoolSetting smartCulling = add(new BoolSetting("Smart culling", true)
            .describe("Skips distant clutter entities; never hides players, crystals or projectiles"));
    private final BoolSetting particleLimiter = add(new BoolSetting("Particle limiter", true)
            .describe("Thins out vanilla particles automatically when frame rate dips"));
    private final BoolSetting blurOpt = add(new BoolSetting("Blur optimization", true)
            .describe("Reuses the glass HUD blur buffer across frames during heavy load or combat"));
    private final BoolSetting memoryGuard = add(new BoolSetting("Memory guard", true)
            .describe("Prevents heap-full GC pauses mid-fight by collecting only when safe outside PvP"));

    // Hardware inspection (populated once on the render thread)
    private volatile boolean profiled;
    private int cpuThreads = 4;
    private long maxRamMb = 2048L;
    private int refreshHz = 60;
    private String gpuName = "";
    private boolean integratedGpu;
    private int hardwareScore = 2; // 0 weak, 1 medium, 2 high, 3 ultra
    private String lastAppliedProfile = "";

    // Saved vanilla options for full restore on disable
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

    // Frame timing & adaptive tier (0 = full, 1 = light, 2 = medium, 3 = rescue)
    private static long lastFrameNs;
    private static float smoothFps = 60f;
    private static float worstFrameMs;
    private static int spikeCount;
    private int tier;
    private long lastTierChangeNs;
    private long lastChunkAdjustNs;
    private long lastCombatNs;
    private long lastGcNs;
    private long lastOptionsApplyNs;
    private boolean lastCombatState;
    private int lastHurtTime;
    private int baseViewDistance = 10;
    private int baseSimDistance = 8;

    public Optimazer() {
        super("Optimazer", "Hardware-aware FPS boost and dynamic PvP anti-freeze without external mods",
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
        String tierTag = tier > 0 ? " T" + tier : "";
        return Math.round(smoothFps) + " FPS" + tierTag;
    }

    @Override
    protected void onEnable() {
        tier = 0;
        spikeCount = 0;
        worstFrameMs = 0f;
        lastAppliedProfile = "";
        lastTierChangeNs = System.nanoTime();
        lastChunkAdjustNs = System.nanoTime();
        if (mc.options != null) {
            saveOriginalOptions(mc.options);
        }
    }

    @Override
    protected void onDisable() {
        tier = 0;
        restoreOriginalOptions();
        lastAppliedProfile = "";
    }

    // ------------------------------------------------------------------ per-frame hook

    /** Called once per frame on the render thread from {@code GameRendererMixin}. */
    public static void onFrame() {
        long now = System.nanoTime();
        if (lastFrameNs != 0L) {
            float dtMs = (now - lastFrameNs) / 1_000_000f;
            if (dtMs > 0.25f && dtMs < 500f) {
                float instFps = 1000f / dtMs;
                smoothFps += (instFps - smoothFps) * 0.08f;
                if (dtMs > worstFrameMs) {
                    worstFrameMs = dtMs;
                } else {
                    worstFrameMs *= 0.985f;
                }
                if (dtMs > 38f) {
                    spikeCount = Math.min(20, spikeCount + 1);
                } else if (spikeCount > 0 && dtMs < 22f) {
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
        if (self.applyOptions.isEnabled()) {
            String wanted = self.profile.get();
            if (!wanted.equals(self.lastAppliedProfile) && now - self.lastOptionsApplyNs > 400_000_000L) {
                self.applyBestOptions(wanted);
                self.lastAppliedProfile = wanted;
                self.lastOptionsApplyNs = now;
            }
        } else if (self.optionsSaved) {
            self.restoreOriginalOptions();
            self.lastAppliedProfile = "";
        }
        self.updateAdaptiveTier(now);
    }

    // ------------------------------------------------------------------ tick hook

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) {
            return;
        }
        long now = System.nanoTime();
        boolean inCombat = detectCombat();
        if (inCombat) {
            lastCombatNs = now;
        }
        lastCombatState = now - lastCombatNs < 5_000_000_000L;

        // Safe chunk/view distance adjustment ONLY outside combat with long cooldown (never mid-fight!)
        if (dynamicPvp.isEnabled() && applyOptions.isEnabled() && !lastCombatState
                && mc.currentScreen == null && now - lastChunkAdjustNs > 10_000_000_000L) {
            adjustDistancesCalmly(now);
        }

        // Preventive GC strictly outside combat when heap is nearly full
        if (memoryGuard.isEnabled() && (now - lastCombatNs > 8_000_000_000L || mc.currentScreen != null)
                && now - lastGcNs > 45_000_000_000L) {
            Runtime rt = Runtime.getRuntime();
            long max = rt.maxMemory();
            if (max > 0L) {
                long used = rt.totalMemory() - rt.freeMemory();
                if (used / (double) max > 0.82) {
                    lastGcNs = now;
                    System.gc();
                }
            }
        }
    }

    private boolean detectCombat() {
        if (mc.player == null || mc.world == null) {
            return false;
        }
        int hurt = mc.player.hurtTime;
        boolean hit = hurt > lastHurtTime;
        lastHurtTime = hurt;
        if (hit || hurt > 0 || mc.player.handSwinging && mc.targetedEntity instanceof PlayerEntity) {
            return true;
        }
        if (mc.options.attackKey.isPressed() && mc.targetedEntity != null) {
            return true;
        }
        for (PlayerEntity other : mc.world.getPlayers()) {
            if (other != mc.player && !other.isSpectator() && other.squaredDistanceTo(mc.player) < 14.0 * 14.0) {
                return true;
            }
        }
        return false;
    }

    private void updateAdaptiveTier(long now) {
        if (!dynamicPvp.isEnabled()) {
            tier = 0;
            return;
        }
        float goal = effectiveTargetFps();
        float fps = smoothFps;
        boolean severeSpike = spikeCount >= 4 || worstFrameMs > (lastCombatState ? 42f : 55f);
        int wanted = tier;

        if (fps < goal * 0.45f || fps < 28f) {
            wanted = 3;
        } else if (fps < goal * 0.68f || (lastCombatState && severeSpike)) {
            wanted = 2;
        } else if (fps < goal * 0.88f || severeSpike) {
            wanted = 1;
        } else if (fps > goal * 0.96f && !severeSpike) {
            wanted = Math.max(0, tier - 1);
        }

        long cooldown = wanted > tier ? 700_000_000L : 2_500_000_000L;
        if (wanted != tier && now - lastTierChangeNs > cooldown) {
            tier = wanted;
            lastTierChangeNs = now;
            // Apply instant, stall-free toggles (never touching viewDistance here!)
            if (mc.options != null) {
                if (tier >= 2) {
                    mc.options.getEntityShadows().setValue(false);
                } else if (tier == 0 && applyOptions.isEnabled() && hardwareScore >= 2
                        && !profile.is("Max FPS") && !profile.is("PvP")) {
                    mc.options.getEntityShadows().setValue(origEntityShadows);
                }
            }
        }
    }

    private void adjustDistancesCalmly(long now) {
        GameOptions opt = mc.options;
        if (opt == null) {
            return;
        }
        float goal = effectiveTargetFps();
        int curView = opt.getViewDistance().getValue();
        int curSim = opt.getSimulationDistance().getValue();
        if (tier >= 2 && curView > Math.max(6, baseViewDistance - 3)) {
            opt.getViewDistance().setValue(curView - 1);
            if (curSim > Math.max(5, baseSimDistance - 2)) {
                opt.getSimulationDistance().setValue(curSim - 1);
            }
            lastChunkAdjustNs = now;
        } else if (tier == 0 && smoothFps > goal * 1.05f && curView < baseViewDistance) {
            opt.getViewDistance().setValue(curView + 1);
            if (curSim < baseSimDistance) {
                opt.getSimulationDistance().setValue(curSim + 1);
            }
            lastChunkAdjustNs = now;
        }
    }

    private float effectiveTargetFps() {
        int custom = targetFps.getInt();
        if (custom > 0) {
            return custom;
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
            gpuName = r == null ? "" : r.trim();
        } catch (Throwable ignored) {
            gpuName = "";
        }
        String g = gpuName.toLowerCase(Locale.ROOT);
        integratedGpu = g.contains("intel") || g.contains("uhd") || g.contains("iris")
                || g.contains("hd graphics") || g.contains("radeon(tm) graphics")
                || g.contains("llvmpipe") || g.contains("swiftshader") || g.contains("software")
                || (g.contains("vega") && !g.contains("rx vega"));
        boolean dedicated = g.contains("rtx") || g.contains("gtx") || g.contains("geforce")
                || g.contains("radeon rx") || g.contains("arc a") || g.contains("arc b")
                || g.contains("apple m");

        int score = 1;
        if (cpuThreads >= 12 && maxRamMb >= 6000L && dedicated) {
            score = 3;
        } else if (cpuThreads >= 8 && maxRamMb >= 4000L && (dedicated || g.contains("apple"))) {
            score = 2;
        } else if (cpuThreads <= 4 || maxRamMb < 2600L || integratedGpu) {
            score = 0;
        }
        hardwareScore = score;
        LOG.info("Optimazer profile: {} threads, {} MB RAM, {} Hz, GPU='{}' (score {})",
                cpuThreads, maxRamMb, refreshHz, gpuName, hardwareScore);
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

    private void applyBestOptions(String mode) {
        GameOptions o = mc.options;
        if (o == null) {
            return;
        }
        saveOriginalOptions(o);

        int view;
        int sim;
        double entityScale;
        ParticlesMode particles;
        CloudRenderMode clouds;
        int cloudDist;
        boolean shadows;
        boolean ao;
        int blend;
        boolean cutout;
        boolean vignette;
        int fpsCap;
        boolean vsync;

        switch (mode) {
            case "Max FPS" -> {
                view = hardwareScore >= 2 ? 8 : 6;
                sim = 5;
                entityScale = 0.6;
                particles = ParticlesMode.MINIMAL;
                clouds = CloudRenderMode.OFF;
                cloudDist = 2;
                shadows = false;
                ao = false;
                blend = 0;
                cutout = false;
                vignette = false;
                fpsCap = 260;
                vsync = false;
            }
            case "PvP" -> {
                view = hardwareScore >= 2 ? 10 : 8;
                sim = 6;
                entityScale = 0.8;
                particles = ParticlesMode.DECREASED;
                clouds = CloudRenderMode.OFF;
                cloudDist = 4;
                shadows = false;
                ao = hardwareScore >= 2;
                blend = 0;
                cutout = false;
                vignette = false;
                fpsCap = Math.min(260, Math.max(120, refreshHz * 2));
                vsync = false;
            }
            case "Quality" -> {
                view = Math.min(18, 10 + hardwareScore * 2);
                sim = Math.min(12, 6 + hardwareScore * 2);
                entityScale = hardwareScore >= 2 ? 1.0 : 0.85;
                particles = hardwareScore >= 1 ? ParticlesMode.ALL : ParticlesMode.DECREASED;
                clouds = hardwareScore >= 2 ? CloudRenderMode.FANCY : CloudRenderMode.FAST;
                cloudDist = hardwareScore >= 2 ? 64 : 24;
                shadows = hardwareScore >= 2;
                ao = true;
                blend = hardwareScore >= 2 ? 2 : 1;
                cutout = hardwareScore >= 2;
                vignette = true;
                fpsCap = Math.min(260, Math.max(60, refreshHz * 2));
                vsync = false;
            }
            case "Balanced" -> {
                view = switch (hardwareScore) {
                    case 3 -> 14;
                    case 2 -> 12;
                    case 1 -> 9;
                    default -> 7;
                };
                sim = switch (hardwareScore) {
                    case 3 -> 10;
                    case 2 -> 8;
                    default -> 6;
                };
                entityScale = hardwareScore >= 2 ? 0.9 : 0.75;
                particles = hardwareScore >= 2 ? ParticlesMode.ALL : ParticlesMode.DECREASED;
                clouds = hardwareScore >= 2 ? CloudRenderMode.FAST : CloudRenderMode.OFF;
                cloudDist = hardwareScore >= 2 ? 24 : 8;
                shadows = hardwareScore >= 2;
                ao = hardwareScore >= 1;
                blend = hardwareScore >= 2 ? 1 : 0;
                cutout = hardwareScore >= 2;
                vignette = false;
                fpsCap = Math.min(260, Math.max(90, refreshHz * 2));
                vsync = false;
            }
            default -> { // "Auto"
                view = switch (hardwareScore) {
                    case 3 -> 14;
                    case 2 -> 11;
                    case 1 -> 8;
                    default -> 6;
                };
                sim = switch (hardwareScore) {
                    case 3 -> 9;
                    case 2 -> 7;
                    case 1 -> 6;
                    default -> 5;
                };
                entityScale = switch (hardwareScore) {
                    case 3 -> 1.0;
                    case 2 -> 0.85;
                    case 1 -> 0.75;
                    default -> 0.6;
                };
                particles = hardwareScore >= 2 ? ParticlesMode.DECREASED : ParticlesMode.MINIMAL;
                clouds = hardwareScore >= 3 ? CloudRenderMode.FAST : CloudRenderMode.OFF;
                cloudDist = hardwareScore >= 3 ? 24 : 4;
                shadows = hardwareScore >= 3;
                ao = hardwareScore >= 1;
                blend = hardwareScore >= 2 ? 1 : 0;
                cutout = hardwareScore >= 3;
                vignette = false;
                fpsCap = Math.min(260, Math.max(120, refreshHz * 2));
                vsync = false;
            }
        }

        baseViewDistance = view;
        baseSimDistance = sim;
        setIfDiff(o.getViewDistance(), view);
        setIfDiff(o.getSimulationDistance(), sim);
        setIfDiff(o.getEntityDistanceScaling(), entityScale);
        setIfDiff(o.getParticles(), particles);
        setIfDiff(o.getCloudRenderMode(), clouds);
        setIfDiff(o.getCloudRenderDistance(), cloudDist);
        setIfDiff(o.getEntityShadows(), shadows);
        setIfDiff(o.getAo(), ao);
        setIfDiff(o.getBiomeBlendRadius(), blend);
        setIfDiff(o.getCutoutLeaves(), cutout);
        setIfDiff(o.getVignette(), vignette);
        setIfDiff(o.getMaxFps(), fpsCap);
        setIfDiff(o.getEnableVsync(), vsync);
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

    /**
     * Smart entity culling called from {@code FxEntityRenderManagerMixin}.
     * Never hides players, bosses, end crystals or projectiles.
     */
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
        if (d2 < 144.0) {
            return false;
        }
        int t = self.tier;
        boolean pvp = self.lastCombatState;

        if (entity instanceof ArmorStandEntity || entity instanceof ItemFrameEntity || entity instanceof AmbientEntity) {
            double max = t >= 2 || pvp ? 18.0 : t == 1 ? 26.0 : 38.0;
            return d2 > max * max;
        }
        if (entity instanceof ExperienceOrbEntity) {
            double max = t >= 2 || pvp ? 14.0 : 28.0;
            return d2 > max * max;
        }
        if (entity instanceof ItemEntity) {
            double max = t >= 3 ? 16.0 : t >= 2 || pvp ? 24.0 : 40.0;
            return d2 > max * max;
        }
        if (entity instanceof PassiveEntity) {
            double max = t >= 3 ? 20.0 : t >= 2 || pvp ? 28.0 : t == 1 ? 40.0 : 56.0;
            if (d2 > max * max) {
                return true;
            }
        }
        if (entity instanceof Monster && t >= 2) {
            double max = t >= 3 ? 26.0 : 38.0;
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
        return len < 0.001 || look.dotProduct(delta) / len > 0.15;
    }

    /** Vanilla particle throttling called from {@code FxFuckTrashParticleMixin}. */
    public static boolean dropParticle() {
        Optimazer self = active();
        if (self == null || !self.particleLimiter.isEnabled()) {
            return false;
        }
        int t = self.tier;
        float dropChance = switch (t) {
            case 3 -> 0.90f;
            case 2 -> 0.70f;
            case 1 -> self.lastCombatState ? 0.55f : 0.35f;
            default -> self.lastCombatState ? 0.20f : 0.0f;
        };
        return dropChance > 0f && ThreadLocalRandom.current().nextFloat() < dropChance;
    }

    /** Particle / ambience FX multiplier driven by the current adaptive tier (1.0 = full quality). */
    public static float fxScale() {
        Optimazer self = active();
        if (self == null || !self.dynamicPvp.isEnabled()) {
            return 1f;
        }
        return switch (self.tier) {
            case 3 -> 0.22f;
            case 2 -> 0.45f;
            case 1 -> 0.72f;
            default -> 1f;
        };
    }

    /** How many frames the HUD Dual Kawase blur result may be reused before recomputing (1 = every frame). */
    public static int blurReuseInterval() {
        Optimazer self = active();
        if (self == null || !self.blurOpt.isEnabled()) {
            return 1;
        }
        return switch (self.tier) {
            case 3 -> 4;
            case 2 -> 3;
            case 1 -> 2;
            default -> self.lastCombatState || self.integratedGpu ? 2 : 1;
        };
    }

    /** Current hardware summary for tooltips / status. */
    public String summary() {
        if (!profiled) {
            return "Определение железа…";
        }
        String cls = switch (hardwareScore) {
            case 3 -> "Топ ПК";
            case 2 -> "Мощный ПК";
            case 1 -> "Средний ПК";
            default -> "Слабый ПК";
        };
        return cls + " · " + cpuThreads + " потоков · " + maxRamMb + " МБ · " + refreshHz + " Hz";
    }
}
