package zombie.client.render.fx;

import net.minecraft.client.MinecraftClient;

/**
 * Dynamic quality governor for the Ambience passes — the passes' own feedback loop,
 * independent of any optimiser module. Once per rendered frame it samples the CPU
 * frame time (EMA), and every second adjusts a 0..2 quality level with hysteresis:
 * level 0 is full fidelity (full-res sky/fog, 12 cloud steps), level 2 is the
 * cheap tier. Downgrades require ~2 s of sustained >30 ms frames, so short hitches
 * (chunk loads, captures) never visibly soften the image; upgrades are quick once
 * the frame time is healthy again. No GPU queries are used anywhere.
 */
public final class FrameGovernor {
    private static long lastNs;
    private static float emaMs = 16.7f;
    private static volatile int level;
    private static int badStreak;
    private static int goodStreak;
    private static long evalAccumNs;

    private FrameGovernor() {
    }

    /** Called once per rendered frame from the GameRenderer head hook. */
    public static void update() {
        long now = System.nanoTime();
        if (lastNs == 0L) {
            lastNs = now;
            return;
        }
        long dtNs = now - lastNs;
        lastNs = now;
        if (dtNs <= 0L || dtNs > 250_000_000L) {
            return; // tab-outs / pauses say nothing about steady-state cost
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.world == null) {
            return; // menus do not move the governor
        }
        emaMs += (dtNs / 1_000_000f - emaMs) * 0.06f;
        evalAccumNs += dtNs;
        if (evalAccumNs >= 1_000_000_000L) {
            evalAccumNs = 0L;
            // Asymmetric upgrades: returning to lower (sharper) tiers needs extra headroom,
            // so resolution does not oscillate up/down around the threshold and pop.
            float goodMs = level >= 2 ? 15f : 13f;
            if (emaMs > 30f) {
                badStreak++;
                goodStreak = 0;
            } else if (emaMs < goodMs) {
                goodStreak++;
                badStreak = 0;
            } else {
                badStreak = 0;
                goodStreak = 0;
            }
            if (badStreak >= 2 && level < 2) {
                level++;
                badStreak = 0;
            } else if (goodStreak >= 2 && level > 0) {
                level--;
                goodStreak = 0;
            }
        }
    }

    public static int level() {
        return level;
    }

    /** Sky raymarch resolution divisor: full-res at level 0, half-res above.
     *  The sky keeps a half-res floor even at the lowest tier -- cloud edges are
     *  detailed subjects and third-res upscaling visibly pixelates them (fog, a
     *  soft subject, is the one allowed to reach third-res). */
    public static int skyDiv() {
        return level == 0 ? 1 : 2;
    }

    /** Volumetric cloud raymarch steps (shader loop cap is 20).
     *  R28: 18/16/14 (was 12/11/10) -- at 12 steps the long oblique march segments
     *  averaged neighbouring billows into soapy smears that read flat and 2D.
     *  R29: 20/18/16 -- the slab grew taller again; full-cap sampling keeps the
     *  towering columns free of layer banding. The governor still sheds steps
     *  (and halves sky resolution) on weaker machines. */
    public static int cloudSteps() {
        return switch (level) {
            case 0 -> 20;
            case 1 -> 18;
            default -> 16;
        };
    }

    /** Volumetric fog resolution divisor. Fog is a soft subject: third-res upscales cleanly. */
    public static int fogDiv() {
        return switch (level) {
            case 0 -> 1;
            case 1 -> 2;
            default -> 3;
        };
    }

    /** Cap for the user/automatic fog raymarch quality (0 fast, 1 balanced, 2 ultra). */
    public static int fogQualityCap() {
        return level >= 2 ? 1 : 2;
    }

    /** Fullscreen post divisor: always full-res now (R26). The old half-res low tier
     *  downscaled the whole graded frame and bilinear-upscaled it, smearing the
     *  entire image (clouds included) on exactly the machines the tier exists for.
     *  The post pass is cheap next to the volumetric raymarches, so it stays full-res. */
    public static int postDiv() {
        return 1;
    }

    /** Share of the ambient particle pool kept alive (deterministic per-slot gate). */
    public static float particleBudget() {
        return switch (level) {
            case 0 -> 1f;
            case 1 -> 0.8f;
            default -> 0.6f;
        };
    }

    /** 3D snow grain/crystal budget multiplier. */
    public static float snowScale() {
        return switch (level) {
            case 0 -> 1f;
            case 1 -> 0.8f;
            default -> 0.6f;
        };
    }

    /** Blood-flower density multiplier (on top of the user's own density). */
    public static float flowerDensity() {
        return switch (level) {
            case 0 -> 1f;
            case 1 -> 0.85f;
            default -> 0.7f;
        };
    }

    /** Menu static-camera pass reuse is always available. */
    public static boolean staticPassSkip() {
        return true;
    }
}
