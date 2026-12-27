package zombie.client.module.impl;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Zero-dependency compatibility registry for external Fabric optimization mods.
 * <p>
 * Detects installed performance mods via {@link FabricLoader} without hard class references,
 * allowing {@link Optimazer} to coordinate option management, culling, particle budgets,
 * memory collection thresholds, and frame-rate throttling cleanly without fighting other mods.
 */
public final class OptModCompat {
    private static volatile boolean scanned;
    private static volatile boolean reportLogged;

    // Render / GPU pipeline
    private static boolean sodium;
    private static boolean sodiumExtra;
    private static boolean reesesSodiumOptions;
    private static boolean immediatelyFast;
    private static boolean zakoOpt;
    private static boolean iris;
    private static boolean nvidium;
    private static boolean vulkanMod;

    // Culling
    private static boolean entityCulling;
    private static boolean moreCulling;
    private static boolean cullLeaves;

    // Logic / chunk / lighting / worldgen
    private static boolean lithium;
    private static boolean modernFix;
    private static boolean c2me;
    private static boolean noisium;
    private static boolean scalableLux;
    private static boolean vmp;

    // Memory / network / QoL / particles
    private static boolean ferriteCore;
    private static boolean krypton;
    private static boolean dynamicFps;
    private static boolean badOptimizations;
    private static boolean threadTweak;
    private static boolean fastQuit;
    private static boolean clumps;
    private static boolean particleCore;
    private static boolean enhancedBlockEntities;

    // UI / config
    private static boolean modMenu;
    private static boolean clothConfig;

    private static int activeOptCount;
    private static String summaryLine = "";
    private static final List<String> DETECTED = new ArrayList<>();

    private OptModCompat() {
    }

    public static void ensureScanned() {
        if (scanned) {
            return;
        }
        synchronized (OptModCompat.class) {
            if (scanned) {
                return;
            }
            FabricLoader loader = FabricLoader.getInstance();
            DETECTED.clear();

            sodium = probe(loader, "sodium", "Sodium");
            sodiumExtra = probe(loader, "sodium-extra", "Sodium Extra");
            reesesSodiumOptions = probe(loader, "reeses-sodium-options", "Reese's Sodium Options");
            immediatelyFast = probe(loader, "immediatelyfast", "ImmediatelyFast");
            zakoOpt = probe(loader, "zakoopt", "ZakoOpt");
            iris = probe(loader, "iris", "Iris");
            nvidium = probe(loader, "nvidium", "Nvidium");
            vulkanMod = probe(loader, "vulkanmod", "VulkanMod");

            entityCulling = probe(loader, "entityculling", "EntityCulling");
            moreCulling = probe(loader, "moreculling", "MoreCulling");
            cullLeaves = probe(loader, "cullleaves", "Cull Leaves");

            lithium = probe(loader, "lithium", "Lithium");
            modernFix = probe(loader, "modernfix", "ModernFix");
            c2me = probe(loader, "c2me", "C2ME");
            noisium = probeAny(loader, "Noisium", "noisium", "noisiumforked");
            scalableLux = probe(loader, "scalablelux", "ScalableLux");
            vmp = probe(loader, "vmp", "VMP");

            ferriteCore = probe(loader, "ferritecore", "FerriteCore");
            krypton = probe(loader, "krypton", "Krypton");
            dynamicFps = probe(loader, "dynamic_fps", "Dynamic FPS");
            badOptimizations = probe(loader, "badoptimizations", "BadOptimizations");
            threadTweak = probe(loader, "threadtweak", "ThreadTweak");
            fastQuit = probe(loader, "fastquit", "FastQuit");
            clumps = probe(loader, "clumps", "Clumps");
            particleCore = probe(loader, "particle_core", "Particle Core");
            enhancedBlockEntities = probe(loader, "enhancedblockentities", "Enhanced Block Entities");

            modMenu = probe(loader, "modmenu", "ModMenu");
            clothConfig = probe(loader, "cloth-config", "Cloth Config");

            // Count optimization/performance mods (excluding pure UI/config helpers)
            int count = 0;
            if (sodium) count++;
            if (sodiumExtra) count++;
            if (reesesSodiumOptions) count++;
            if (immediatelyFast) count++;
            if (zakoOpt) count++;
            if (iris) count++;
            if (nvidium) count++;
            if (entityCulling) count++;
            if (moreCulling) count++;
            if (cullLeaves) count++;
            if (lithium) count++;
            if (modernFix) count++;
            if (c2me) count++;
            if (noisium) count++;
            if (scalableLux) count++;
            if (vmp) count++;
            if (ferriteCore) count++;
            if (krypton) count++;
            if (dynamicFps) count++;
            if (badOptimizations) count++;
            if (threadTweak) count++;
            if (fastQuit) count++;
            if (clumps) count++;
            if (particleCore) count++;
            if (enhancedBlockEntities) count++;
            activeOptCount = count;

            summaryLine = DETECTED.isEmpty() ? "none" : String.join(", ", DETECTED);
            scanned = true;
        }
    }

    private static boolean probe(FabricLoader loader, String id, String label) {
        Optional<ModContainer> mod = loader.getModContainer(id);
        if (mod.isPresent()) {
            String ver = mod.get().getMetadata().getVersion().getFriendlyString();
            DETECTED.add(label + " " + ver);
            return true;
        }
        return false;
    }

    private static boolean probeAny(FabricLoader loader, String label, String... ids) {
        for (String id : ids) {
            if (probe(loader, id, label)) {
                return true;
            }
        }
        return false;
    }

    public static void logReport(Logger log) {
        ensureScanned();
        if (reportLogged) {
            return;
        }
        reportLogged = true;
        log.info("Optimazer mod-compat: {} perf mods detected [{}]", activeOptCount, summaryLine);
        if (vulkanMod) {
            log.warn("Optimazer mod-compat: VulkanMod detected — Zombie custom post/Ambience shaders require OpenGL 4.5.");
        }
        if (zakoOpt && !immediatelyFast) {
            log.warn("Optimazer mod-compat: ZakoOpt detected without ImmediatelyFast (required by ZakoOpt).");
        }
        if (zakoOpt && enhancedBlockEntities) {
            log.warn("Optimazer mod-compat: ZakoOpt and Enhanced Block Entities both optimize chests/signs; disable chest/sign baking in one of them if rendering looks wrong.");
        }
        if (badOptimizations) {
            log.info("Optimazer mod-compat: BadOptimizations active — keeping lightmap/FullBright compatibility intact.");
        }
        if (dynamicFps) {
            log.info("Optimazer mod-compat: Dynamic FPS active — delegating minimized/battery FPS throttling to Dynamic FPS.");
        }
        if (entityCulling) {
            log.info("Optimazer mod-compat: EntityCulling active — delegating behind-wall occlusion checks to EntityCulling.");
        }
        if (zakoOpt) {
            log.info("Optimazer mod-compat: ZakoOpt active — easing redundant entity/particle culling at low pressure so ZakoOpt LOD works cleanly.");
        }
        if (hasMemoryMods()) {
            log.info("Optimazer mod-compat: Memory mods active (FerriteCore/ModernFix) — raising preventive GC threshold to avoid unnecessary pauses.");
        }
    }

    public static boolean hasSodium() {
        ensureScanned();
        return sodium;
    }

    public static boolean hasSodiumExtra() {
        ensureScanned();
        return sodiumExtra;
    }

    public static boolean hasReesesSodiumOptions() {
        ensureScanned();
        return reesesSodiumOptions;
    }

    public static boolean hasImmediatelyFast() {
        ensureScanned();
        return immediatelyFast;
    }

    public static boolean hasZakoOpt() {
        ensureScanned();
        return zakoOpt;
    }

    public static boolean hasIris() {
        ensureScanned();
        return iris;
    }

    public static boolean hasNvidium() {
        ensureScanned();
        return nvidium;
    }

    public static boolean hasVulkanMod() {
        ensureScanned();
        return vulkanMod;
    }

    public static boolean hasEntityCulling() {
        ensureScanned();
        return entityCulling;
    }

    public static boolean hasMoreCulling() {
        ensureScanned();
        return moreCulling;
    }

    public static boolean hasCullLeaves() {
        ensureScanned();
        return cullLeaves;
    }

    public static boolean hasLithium() {
        ensureScanned();
        return lithium;
    }

    public static boolean hasModernFix() {
        ensureScanned();
        return modernFix;
    }

    public static boolean hasC2me() {
        ensureScanned();
        return c2me;
    }

    public static boolean hasNoisium() {
        ensureScanned();
        return noisium;
    }

    public static boolean hasScalableLux() {
        ensureScanned();
        return scalableLux;
    }

    public static boolean hasVmp() {
        ensureScanned();
        return vmp;
    }

    public static boolean hasFerriteCore() {
        ensureScanned();
        return ferriteCore;
    }

    public static boolean hasKrypton() {
        ensureScanned();
        return krypton;
    }

    public static boolean hasDynamicFps() {
        ensureScanned();
        return dynamicFps;
    }

    public static boolean hasBadOptimizations() {
        ensureScanned();
        return badOptimizations;
    }

    public static boolean hasThreadTweak() {
        ensureScanned();
        return threadTweak;
    }

    public static boolean hasFastQuit() {
        ensureScanned();
        return fastQuit;
    }

    public static boolean hasClumps() {
        ensureScanned();
        return clumps;
    }

    public static boolean hasParticleCore() {
        ensureScanned();
        return particleCore;
    }

    public static boolean hasEnhancedBlockEntities() {
        ensureScanned();
        return enhancedBlockEntities;
    }

    public static boolean hasModMenu() {
        ensureScanned();
        return modMenu;
    }

    public static boolean hasClothConfig() {
        ensureScanned();
        return clothConfig;
    }

    public static boolean hasMemoryMods() {
        ensureScanned();
        return ferriteCore || modernFix;
    }

    public static boolean hasChunkSpeedMods() {
        ensureScanned();
        return sodium && (lithium || c2me || noisium || scalableLux);
    }

    public static boolean hasEbeConflict() {
        ensureScanned();
        return zakoOpt && enhancedBlockEntities;
    }

    public static int activeCount() {
        ensureScanned();
        return activeOptCount;
    }

    public static String summaryLine() {
        ensureScanned();
        return summaryLine;
    }

    public static String shortTag() {
        ensureScanned();
        return activeOptCount > 0 ? activeOptCount + "m" : "";
    }
}
