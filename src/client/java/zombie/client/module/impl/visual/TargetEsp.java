package zombie.client.module.impl.visual;
import zombie.client.module.Category;

import zombie.client.render.fx.FxEvents;
import zombie.client.render.fx.Tubes;
import zombie.client.render.fx.WorldFx;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.fxutil.Easing;
import zombie.client.fxutil.ColorUtil;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Marks the entity you are fighting. Every element is placed relative to the body centre and scaled with it, so
 * the Size setting grows the whole mark in place without anything drifting off.
 * <p>
 * The mark comes in smoothly when you aim at someone (or hit them), follows them softly, and when you look away it
 * stays for a moment and then fades out — it does not flick on and off like a torch while you swing the camera in a
 * fight. All glow goes through the bloom pass, so nothing has seams.
 */
public final class TargetEsp extends VisualModule {
    private final ModeSetting mode = add(new ModeSetting("Mode", "Ring", "Ring", "Ghosts", "Souls", "Scan",
            "Lightning", "Swords", "Fireflies", "Crystals", "Chains")
            .describe("Ring: one glowing ring glides up and down, leaving a soft trail of light. Ghosts: little ghosts circle with trails. "
                    + "Souls: glowing souls with comet tails. Scan: a band of light sweeps over the model with one smooth trail. "
                    + "Lightning: smooth glowing arcs. Swords: 3D swords circle the target. Fireflies: soft lights "
                    + "drift and blink around the body. Crystals: solid crystals around the target, all pointing at "
                    + "it. Chains: two glowing chains wrapped around the target"));
    private final ModeSetting activation = add(new ModeSetting("Show on", "Aim and hits", "Aim and hits", "Hits only")
            .describe("Aim and hits: appears when you aim at someone, too. Hits only: only after you hit them"));
    private final NumberSetting linger = add(new NumberSetting("Linger", 1.2, 0.2, 5.0, 0.1).suffix(" s")
            .describe("How long the mark stays after you look away before it fades — no flicker in fights")
            .visibleWhen(() -> activation.is("Aim and hits")));
    private final NumberSetting hold = add(new NumberSetting("Hold", 4.0, 1.0, 15.0, 0.5).suffix(" s")
            .describe("How long the mark stays after your last hit"));
    private final NumberSetting fadeIn = add(new NumberSetting("Fade speed", 100, 30, 300, 10).suffix("%")
            .describe("How quickly the mark comes in and goes away"));
    private final NumberSetting size = add(new NumberSetting("Size", 1.0, 0.5, 2.0, 0.05).suffix("x"));
    private final NumberSetting speed = add(new NumberSetting("Speed", 1.0, 0.2, 3.0, 0.05).suffix("x"));
    private final NumberSetting glowAmount = add(new NumberSetting("Glow", 70, 0, 150, 5).suffix("%")
            .describe("The soft light around the mark (bloom)"));
    private final NumberSetting count = add(new NumberSetting("Count", 3, 1, 8, 1)
            .visibleWhen(() -> mode.is("Ghosts") || mode.is("Souls") || mode.is("Swords")));
    private final NumberSetting fireflies = add(new NumberSetting("Fireflies", 16, 4, 40, 1)
            .visibleWhen(() -> mode.is("Fireflies")));
    private final NumberSetting blink = add(new NumberSetting("Blink speed", 100, 20, 300, 10).suffix("%")
            .visibleWhen(() -> mode.is("Fireflies")));
    private final NumberSetting crystals = add(new NumberSetting("Crystals", 18, 6, 36, 1)
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting crystalSize = add(new NumberSetting("Crystal size", 100, 50, 200, 5).suffix("%")
            .visibleWhen(() -> mode.is("Crystals")));
    private final NumberSetting links = add(new NumberSetting("Link size", 100, 60, 180, 5).suffix("%")
            .visibleWhen(() -> mode.is("Chains")));
    private final NumberSetting tilt = add(new NumberSetting("Chain tilt", 28, 0, 60, 1).suffix("°")
            .visibleWhen(() -> mode.is("Chains")));
    private final ModeSetting solidColour = add(new ModeSetting("Colour", "Client", "Client", "Custom")
            .describe("One colour for the crystals and chains")
            .visibleWhen(() -> mode.is("Crystals") || mode.is("Chains")));
    private final ColorSetting customColour = add(new ColorSetting("Solid colour", 0xFF7FD8FF, false)
            .visibleWhen(() -> (mode.is("Crystals") || mode.is("Chains")) && solidColour.is("Custom")));
    private final ModeSetting pattern = add(new ModeSetting("Motion", "Orbit", "Orbit", "Figure eight", "Spiral", "Wander")
            .describe("Orbit: circles. Figure eight: loops crossing in front. Spiral: up and down while circling. "
                    + "Wander: each one on its own path")
            .visibleWhen(() -> mode.is("Ghosts") || mode.is("Souls")));
    private final NumberSetting trail = add(new NumberSetting("Trail length", 60, 0, 100, 1).suffix("%")
            .visibleWhen(() -> mode.is("Ghosts") || mode.is("Souls") || mode.is("Fireflies")));
    private final ModeSetting sword = add(new ModeSetting("Sword", "Diamond", "Diamond", "Netherite", "Golden",
            "Iron", "Stone", "Wooden").visibleWhen(() -> mode.is("Swords")));
    private final NumberSetting thickness = add(new NumberSetting("Ring thickness", 100, 30, 250, 5).suffix("%")
            .visibleWhen(() -> mode.is("Ring")));
    private final ModeSetting scanMotion = add(new ModeSetting("Scan motion", "Sweep", "Sweep", "Rise", "Double")
            .describe("Sweep: up and down, slowing at the turns. Rise: from the feet up, again and again. "
                    + "Double: two bands crossing each other")
            .visibleWhen(() -> mode.is("Scan")));
    private final NumberSetting scanWidth = add(new NumberSetting("Scan width", 100, 40, 250, 5).suffix("%")
            .describe("Thickness of the bright line")
            .visibleWhen(() -> mode.is("Scan")));
    private final BoolSetting hurtFlash = add(new BoolSetting("Hurt flash", true));

    /** What the model scanner should draw this frame (read by {@code TargetScanRenderer}). */
    public static final class ScanRequest {
        public volatile Entity entity;
        public float alpha;
        public float scan;
        public float scan2;
        public float dir;
        public float motion;
        public float thick;
        public float glow;
        public int bands;
        public int color;
        public int color2;
        public long nanos;
    }

    public static final ScanRequest SCAN = new ScanRequest();

    private Entity shown;
    private float appear;
    private long lastFrame;
    private long lastSeen;
    private double followX;
    private double followY;
    private double followZ;
    private boolean followInit;
    private final Map<String, int[]> swordPixels = new HashMap<>();
    /** neutral ambient light for the player-silhouette capsule (no allocation per frame) */
    private static final float[] NEUTRAL_LIGHT = {0.6f, 0.6f, 0.72f};
    private double[] pts = new double[64 * 3];
    private final double[] loop = new double[96 * 3];
    private final double[] linkP = new double[3];
    private final double[] linkTg = new double[3];
    private final double[] linkUp = new double[3];
    private final double[] ghostOut = new double[3];
    private net.minecraft.client.world.ClientWorld lastWorld;

    public TargetEsp() {
        super("TargetESP", "A glowing mark on the entity you are fighting", Category.VISUALS);
    }

    @Override
    protected void onDisable() {
        shown = null;
        SCAN.entity = null;
        followInit = false;
        appear = 0f;
    }

    @Override
    public String getSuffix() {
        return mode.get();
    }

    /** What the mark wants to be on right now: the aimed entity, else the one hit recently. */
    private Entity wanted() {
        if (activation.is("Aim and hits") && mc.targetedEntity instanceof LivingEntity living && living.isAlive()) {
            lastSeen = System.currentTimeMillis();
            return living;
        }
        Entity hit = FxEvents.target((long) (hold.getFloat() * 1000f));
        if (hit != null) {
            return hit;
        }
        // looked away a moment ago: keep the last one until the linger runs out
        if (shown != null && activation.is("Aim and hits")
                && System.currentTimeMillis() - lastSeen < (long) (linger.getFloat() * 1000f)
                && shown instanceof LivingEntity living && living.isAlive()) {
            return shown;
        }
        return null;
    }

    /** For previews: show the mark on this entity now. */
    public void preview(Entity entity) {
        shown = entity;
        appear = 1f;
        lastSeen = System.currentTimeMillis();
    }

    @Override
    public boolean fxActive() {
        if (!super.fxActive()) {
            return false;
        }
        if (mc.world != lastWorld) {
            shown = null;
            SCAN.entity = null;
            followInit = false;
            appear = 0f;
            lastWorld = mc.world;
        }
        Entity target = wanted();
        if (shown == null && target != null) {
            shown = target;
        }
        return shown != null && (target != null || appear > 0.001f);
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 0f : Math.min(0.1f, (now - lastFrame) / 1.0e9f);
        lastFrame = now;
        Entity target = wanted();
        float rate = fadeIn.getFloat() / 100f;
        if (target != null && target == shown) {
            appear = Easing.clamp01(appear + dt * 3.2f * rate);
        } else {
            // fading out — and when the target changes, the old mark goes first, then the new one comes in
            appear = Easing.clamp01(appear - dt * (target != null ? 5f : 2.2f) * rate);
            if (appear <= 0.001f) {
                shown = target;
                followInit = false;
            }
        }
        if (shown == null || shown.isRemoved() && appear <= 0f) {
            shown = null;
            followInit = false;
            return;
        }
        if (appear <= 0.001f) {
            return;
        }
        Entity e = shown;
        // comes in with a little overshoot, goes out by shrinking softly
        float a = Easing.outCubic(appear);
        float grow = target == shown ? 0.55f + 0.45f * Easing.outBack(appear) : 0.75f + 0.25f * appear;
        double x = ix(e, tickDelta);
        double y = iy(e, tickDelta);
        double z = iz(e, tickDelta);
        float h = e.getHeight();
        float w = e.getWidth();
        // soft follow: the mark trails the body by a hair, so fast strafes look fluid instead of glued
        if (!followInit) {
            followX = x;
            followY = y;
            followZ = z;
            followInit = true;
        }
        float k = 1f - (float) Math.exp(-dt * 18f);
        followX += (x - followX) * k;
        followY += (y - followY) * k;
        followZ += (z - followZ) * k;
        x = followX;
        y = followY;
        z = followZ;
        float s = size.getFloat() * grow;
        float time = WorldFx.time() * speed.getFloat();
        float hurt = 0f;
        if (hurtFlash.isEnabled() && e instanceof LivingEntity living && living.hurtTime > 0) {
            hurt = living.hurtTime / 10f;
        }
        WorldFx.glow(glowAmount.getFloat() / 100f);
        // body centre: the mark is built around it and scaled from it
        double cy = y + h * 0.5;
        friendTint = zombie.client.module.impl.Friends.colours(e, "TargetESP")
                ? zombie.client.module.impl.Friends.colour() : 0;
        try {
            drawMode(e, x, cy, z, w, h, s, time, a, hurt, dt);
        } finally {
            friendTint = 0;
        }
    }

    private void drawMode(Entity e, double x, double cy, double z, float w, float h, float s, float time, float a,
                          float hurt, float dt) {
        switch (mode.get()) {
            case "Ghosts" -> ghosts(x, cy, z, w, h, s, time, a, hurt, false);
            case "Souls" -> ghosts(x, cy, z, w, h, s, time, a, hurt, true);
            case "Scan" -> scan(e, x, cy, z, w, h, s, time, a, hurt);
            case "Lightning" -> lightning(x, cy, z, w, h, s, time, a, hurt);
            case "Swords" -> swords(x, cy, z, w, h, s, time, a, hurt, dt);
            case "Fireflies" -> fireflies(x, cy, z, w, h, s, time, a, hurt, e.getId());
            case "Crystals" -> crystals(x, cy, z, w, h, s, time, a, hurt);
            case "Chains" -> chains(x, cy, z, w, h, s, time, a, hurt);
            default -> ring(x, cy, z, w, h, s, time, a, hurt);
        }
    }

    private int tint(int c, float hurt) {
        return hurt > 0f ? ColorUtil.lerp(c, 0xFFFF3B4E, hurt * 0.8f) : c;
    }

    private int solid() {
        if (friendTint != 0) {
            return friendTint | 0xFF000000;
        }
        return solidColour.is("Custom") ? customColour.getArgb() | 0xFF000000 : colorA();
    }

    private static float hash(int n) {
        n = (n << 13) ^ n;
        return ((n * (n * n * 15731 + 789221) + 1376312589) & 0x7fffffff) / (float) 0x7fffffff;
    }

    // ------------------------------------------------------------------ ring

    /**
     * One glowing ring gliding up and down the body. Behind it a curtain of light marks the way it came: bright at
     * the ring, thinning to nothing about a third of a second back, so the motion reads as one smooth sweep instead
     * of a stack of copies. The curtain is built from the ring's real past heights, so it folds softly at the turns.
     */
    private void ring(double x, double cy, double z, float w, float h, float s, float time, float a, float hurt) {
        float r = (w * 0.5f + 0.2f) * s;
        float half = h * 0.5f * s - 0.06f * s;
        float tube = 0.02f * s * thickness.getFloat() / 100f;
        float phase = time * 0.18f;
        float fxK = zombie.client.module.impl.Optimazer.fxScale();
        boolean lowPower = zombie.client.module.impl.Optimazer.isLowPower() || fxK < 0.72f;
        int n = lowPower ? 24 : 36;
        int steps = lowPower ? 4 : 5;
        float span = 0.34f;
        double[] ys = trailY;
        for (int j = 0; j <= steps; j++) {
            ys[j] = cy + ringPos(time - span * j / steps) * half;
        }
        // Precompute ring circle coordinates once (reused for BOTH curtain & tube -> zero duplicate trig!)
        double stepAng = Math.PI * 2.0 / n;
        for (int i = 0; i < n; i++) {
            double ang = i * stepAng;
            loop[i * 3] = x + Math.cos(ang) * r;
            loop[i * 3 + 1] = ys[0];
            loop[i * 3 + 2] = z + Math.sin(ang) * r;
        }
        for (int i = 0; i < n; i++) {
            int next = (i + 1) == n ? 0 : (i + 1);
            double x0 = loop[i * 3];
            double z0 = loop[i * 3 + 2];
            double x1 = loop[next * 3];
            double z1 = loop[next * 3 + 2];
            int col0 = tint(gradient(i / (float) n + phase), hurt);
            int col1 = tint(gradient((i + 1) / (float) n + phase), hurt);
            for (int j = 0; j < steps; j++) {
                float f0 = 1f - j / (float) steps;
                float f1 = 1f - (j + 1) / (float) steps;
                float k0 = a * 0.44f * f0 * f0 * f0;
                float k1 = a * 0.44f * f1 * f1 * f1;
                WorldFx.quad(true, WorldFx.SOLID,
                        x0, ys[j], z0, alpha(col0, k0),
                        x1, ys[j], z1, alpha(col1, k0),
                        x1, ys[j + 1], z1, alpha(col1, k1),
                        x0, ys[j + 1], z0, alpha(col0, k1));
            }
        }
        Tubes.tube(loop, n, true, tube, lowPower ? 5 : 6, q -> alpha(tint(gradient(q + phase), hurt), a), false);
        // a faint light on the ground under the target, brighter while the ring is low
        float low = 1f - (ringPos(time) * 0.5f + 0.5f);
        WorldFx.glowOnly(true);
        WorldFx.ground(true, WorldFx.GLOW, x, cy - h * 0.5 + 0.03, z, r * 3.2f, 0f,
                alpha(tint(gradient(phase), hurt), a * 0.3f * low));
        WorldFx.glowOnly(false);
    }

    private final double[] trailY = new double[16];

    /** Eased up-down position in [-1, 1]: lingers a little at the ends like a slow real sweep. */
    private static float ringPos(float t) {
        float u = (float) Math.sin(t * 1.9);
        return u * Math.abs(u) * 0.35f + u * 0.65f;
    }

    // ------------------------------------------------------------------ fireflies

    /**
     * Soft lights drifting inside a cloud around the body. Each wanders on its own smooth noise path and blinks
     * slowly — in, hold, out — never popping. A short glowing streak shows where it just was.
     */
    private void fireflies(double x, double cy, double z, float w, float h, float s, float time, float a, float hurt,
                           int id) {
        int n = fireflies.getInt();
        float rx = (w * 0.5f + 0.38f) * s;
        float ry = (h * 0.55f + 0.1f) * s;
        float bs = blink.getFloat() / 100f;
        int samples = 2 + Math.round(trail.getFloat() / 100f * 8f);
        if (pts.length < samples * 3) {
            pts = new double[samples * 3];
        }
        for (int i = 0; i < n; i++) {
            int seed = i * 92821 + id * 31;
            float h1 = hash(seed);
            float h2 = hash(seed + 1);
            float h3 = hash(seed + 2);
            // a blink cycle of its own length; brightness eases in and out (no hard edges)
            float period = (2.2f + h1 * 2.6f) / bs;
            float local = ((time + h2 * 10f) % period) / period;
            float glowK = (float) Math.pow(Math.max(0.0, Math.sin(local * Math.PI)), 2.2);
            if (glowK < 0.01f) {
                continue;
            }
            int col = tint(gradient(h3), hurt);
            for (int k = 0; k < samples; k++) {
                float t = time - (samples - 1 - k) * 0.05f;
                fireflyAt(t, h1, h2, h3, rx, ry, x, cy, z, k * 3);
            }
            double fx = pts[(samples - 1) * 3];
            double fy = pts[(samples - 1) * 3 + 1];
            double fz = pts[(samples - 1) * 3 + 2];
            float fa = a * glowK;
            if (samples > 2) {
                WorldFx.ribbon(true, WorldFx.STRIP, pts, samples, 0.035f * s, q -> alpha(col, fa * 0.5f * q * q));
            }
            // flat, minimal glowing dots: no 3D volume, just a soft point of light with a thin trail
            WorldFx.billboard(true, WorldFx.GLOW, fx, fy, fz, 0.22f * s, 0f, alpha(col, fa * 0.45f));
            WorldFx.billboard(true, WorldFx.SPARK, fx, fy, fz, 0.04f * s, 0f,
                    alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.6f), fa));
        }
    }

    private void fireflyAt(float t, float h1, float h2, float h3, float rx, float ry, double x, double cy, double z,
                           int o) {
        // three slow incommensurate sines per axis: smooth, never repeating visibly
        double ang = h1 * Math.PI * 2 + t * (0.25 + h2 * 0.35) + Math.sin(t * 0.7 + h3 * 9) * 0.6;
        double rad = rx * (0.75 + 0.35 * Math.sin(t * (0.5 + h3) + h1 * 6));
        double yy = (h2 * 2 - 1) * 0.85 + Math.sin(t * (0.6 + h1 * 0.5) + h3 * 7) * 0.25;
        pts[o] = x + Math.cos(ang) * rad;
        pts[o + 1] = cy + Math.max(-1, Math.min(1, yy)) * ry;
        pts[o + 2] = z + Math.sin(ang) * rad;
    }

    // ------------------------------------------------------------------ crystals

    /**
     * Dense swarm of untextured glowing 3D crystals distributed along the target's full height (feet to head) on a
     * golden-angle spiral so every vertical band stays balanced. Each crystal is a crisp 6-sided bipyramid shaded
     * face by face with bright tips and surrounded by soft multi-layered bloom glow.
     */
    private void crystals(double x, double cy, double z, float w, float h, float s, float time, float a, float hurt) {
        int n = crystals.getInt();
        float cs = crystalSize.getFloat() / 100f;
        float baseR = (w * 0.5f + 0.56f) * s;
        float len = 0.29f * s * cs;
        float wid = 0.082f * s * cs;
        double feetY = cy - h * 0.44 * s;
        double spanY = h * 0.88 * s;
        boolean useGradient = friendTint == 0 && !solidColour.is("Custom");
        double camX = WorldFx.cameraX();
        double camY = WorldFx.cameraY();
        double camZ = WorldFx.cameraZ();
        double golden = 2.399963229728653;

        WorldFx.opaque(true);
        for (int i = 0; i < n; i++) {
            float t = (i + 0.5f) / n;
            double profile = 0.82 + 0.28 * Math.sin(t * Math.PI);
            double r = baseR * (profile + 0.07 * Math.sin(time * 1.4 + i * 2.1));
            double ang = time * (0.52 + (i & 1) * 0.14) + i * golden;
            double bob = Math.sin(time * 1.8 + i * 1.37) * 0.06 * s;
            double px = x + Math.cos(ang) * r;
            double py = feetY + t * spanY + bob;
            double pz = z + Math.sin(ang) * r;
            // point inward toward the nearest point on the body spine
            double targetY = feetY + (0.12 + 0.78 * t) * spanY;
            double axx = x - px;
            double axy = targetY - py;
            double axz = z - pz;
            double al = Math.sqrt(axx * axx + axy * axy + axz * axz) + 1e-9;
            axx /= al;
            axy /= al;
            axz /= al;
            // two side axes perpendicular to the crystal axis
            double ux = -axz;
            double uy = 0;
            double uz = axx;
            double ul = Math.sqrt(ux * ux + uz * uz) + 1e-9;
            ux /= ul;
            uz /= ul;
            double vx = axy * uz - axz * uy;
            double vy = axz * ux - axx * uz;
            double vz = axx * uy - axy * ux;
            double scaleI = 0.82 + 0.34 * hash(i * 197 + 13);
            double lCur = len * scaleI;
            double wCur = wid * scaleI;
            double tipX = px + axx * lCur * 0.64;
            double tipY = py + axy * lCur * 0.64;
            double tipZ = pz + axz * lCur * 0.64;
            double backX = px - axx * lCur * 0.42;
            double backY = py - axy * lCur * 0.42;
            double backZ = pz - axz * lCur * 0.42;
            double spin = time * (1.1 + 0.35 * (i % 3)) + i * 0.9;
            int col = tint(useGradient ? gradient(t + time * 0.08f) : solid(), hurt);
            for (int f = 0; f < 6; f++) {
                double f0 = spin + f * Math.PI / 3;
                double f1 = f0 + Math.PI / 3;
                double e0x = px + (ux * Math.cos(f0) + vx * Math.sin(f0)) * wCur;
                double e0y = py + (uy * Math.cos(f0) + vy * Math.sin(f0)) * wCur;
                double e0z = pz + (uz * Math.cos(f0) + vz * Math.sin(f0)) * wCur;
                double e1x = px + (ux * Math.cos(f1) + vx * Math.sin(f1)) * wCur;
                double e1y = py + (uy * Math.cos(f1) + vy * Math.sin(f1)) * wCur;
                double e1z = pz + (uz * Math.cos(f1) + vz * Math.sin(f1)) * wCur;
                facet(col, a, e0x, e0y, e0z, e1x, e1y, e1z, tipX, tipY, tipZ, px, py, pz, camX, camY, camZ);
                facet(col, a, e1x, e1y, e1z, e0x, e0y, e0z, backX, backY, backZ, px, py, pz, camX, camY, camZ);
            }
        }
        WorldFx.opaque(false);

        // strong layered bloom glow around every crystal (no textures)
        WorldFx.glowOnly(true);
        for (int i = 0; i < n; i++) {
            float t = (i + 0.5f) / n;
            double profile = 0.82 + 0.28 * Math.sin(t * Math.PI);
            double r = baseR * (profile + 0.07 * Math.sin(time * 1.4 + i * 2.1));
            double ang = time * (0.52 + (i & 1) * 0.14) + i * golden;
            double bob = Math.sin(time * 1.8 + i * 1.37) * 0.06 * s;
            double px = x + Math.cos(ang) * r;
            double py = feetY + t * spanY + bob;
            double pz = z + Math.sin(ang) * r;
            double scaleI = 0.82 + 0.34 * hash(i * 197 + 13);
            float pulse = 0.88f + 0.18f * (float) Math.sin(time * 3.2 + i * 1.7);
            int col = tint(useGradient ? gradient(t + time * 0.08f) : solid(), hurt);
            WorldFx.billboard(true, WorldFx.GLOW, px, py, pz, (float) (0.76 * s * cs * scaleI * pulse), 0f,
                    alpha(col, a * 0.52f));
            WorldFx.billboard(true, WorldFx.LENS, px, py, pz, (float) (0.34 * s * cs * scaleI * pulse), 0f,
                    alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.32f), a * 0.46f));
        }
        WorldFx.glowOnly(false);
    }

    /** One flat-shaded crystal face (triangle a-b-tip) with its normal pointing away from the centre c. */
    private void facet(int base, float a, double ax, double ay, double az, double bx, double by, double bz,
                       double tx, double ty, double tz, double cx, double cy, double cz,
                       double camX, double camY, double camZ) {
        double e1x = bx - ax;
        double e1y = by - ay;
        double e1z = bz - az;
        double e2x = tx - ax;
        double e2y = ty - ay;
        double e2z = tz - az;
        double nx = e1y * e2z - e1z * e2y;
        double ny = e1z * e2x - e1x * e2z;
        double nz = e1x * e2y - e1y * e2x;
        double mx = (ax + bx + tx) / 3 - cx;
        double my = (ay + by + ty) / 3 - cy;
        double mz = (az + bz + tz) / 3 - cz;
        if (nx * mx + ny * my + nz * mz < 0) {
            nx = -nx;
            ny = -ny;
            nz = -nz;
        }
        double l = Math.sqrt(nx * nx + ny * ny + nz * nz) + 1e-12;
        float fx = (float) (nx / l);
        float fy = (float) (ny / l);
        float fz = (float) (nz / l);
        double vx = (ax + bx + tx) / 3 - camX;
        double vy = (ay + by + ty) / 3 - camY;
        double vz = (az + bz + tz) / 3 - camZ;
        int lit = alpha(ColorUtil.lerp(Tubes.light(base, fx, fy, fz, vx, vy, vz, true), base, 0.25f), a);
        // glowing bright tip with no texture seams
        int tip = alpha(ColorUtil.lerp(lit, 0xFFFFFFFF, 0.44f), a);
        WorldFx.triangle(false, WorldFx.SOLID, ax, ay, az, lit, 0f, 0f, bx, by, bz, lit, 1f, 0f, tx, ty, tz, tip,
                0.5f, 1f);
    }

    // ------------------------------------------------------------------ chains

    /**
     * Two separate chains wrapped around the target, tilted against each other and sliding in opposite
     * directions. Every link is a real 3D loop of wire, each turned 90 degrees to the previous like a real chain,
     * in one colour with a polished rim and a soft glow.
     */
    private void chains(double x, double cy, double z, float w, float h, float s, float time, float a, float hurt) {
        int base = tint(solid(), hurt);
        float r = (w * 0.5f + 0.32f) * s;
        float ls = links.getFloat() / 100f;
        float linkLen = 0.15f * s * ls;
        float linkWid = 0.075f * s * ls;
        float wire = 0.013f * s * ls;
        double tiltRad = Math.toRadians(tilt.getFloat());
        int count = Math.max(8, (int) Math.round(Math.PI * 2 * r / (linkLen * 0.78)));
        // even, so the alternating links meet up at the join
        count += count & 1;
        WorldFx.opaque(true);
        for (int c = 0; c < 2; c++) {
            double tiltA = c == 0 ? tiltRad : -tiltRad;
            double yaw = c == 0 ? 0.0 : Math.PI / 2;
            double slide = (c == 0 ? 1 : -1) * time * 0.18;
            double ly = cy + (c == 0 ? 0.12 : -0.12) * h * s;
            for (int i = 0; i < count; i++) {
                double t0 = (i + slide * count) / count * Math.PI * 2;
                link(x, ly, z, r, t0, linkLen, linkWid, wire, (i & 1) == 0, tiltA, yaw, base, a);
            }
        }
        WorldFx.opaque(false);
    }

    /** One link at angle t on a tilted circle; {@code flat} picks which of the two link orientations it gets. */
    private void link(double x, double y, double z, float r, double t, float len, float wid, float wire, boolean flat,
                      double tiltA, double yaw, int colour, float a) {
        // circle point and tangent in the tilted plane
        double cx = Math.cos(t) * r;
        double cz = Math.sin(t) * r;
        double tx = -Math.sin(t);
        double tz = Math.cos(t);
        double[] p = rotate(cx, 0, cz, tiltA, yaw, linkP);
        double[] tg = rotate(tx, 0, tz, tiltA, yaw, linkTg);
        double[] up = rotate(0, 1, 0, tiltA, yaw, linkUp);
        // link plane: tangent + (up or outward)
        double ox;
        double oy;
        double oz;
        if (flat) {
            ox = up[0];
            oy = up[1];
            oz = up[2];
        } else {
            ox = tg[1] * up[2] - tg[2] * up[1];
            oy = tg[2] * up[0] - tg[0] * up[2];
            oz = tg[0] * up[1] - tg[1] * up[0];
        }
        // stadium path: two half circles joined by straights
        int seg = 18;
        double half = (len - wid) * 0.5;
        double rad = wid * 0.5;
        for (int i = 0; i < seg; i++) {
            double u = i / (double) seg * Math.PI * 2;
            double lx = Math.cos(u) * rad + (Math.cos(u) >= 0 ? half : -half);
            double lw = Math.sin(u) * rad;
            loop[i * 3] = x + p[0] + tg[0] * lx + ox * lw;
            loop[i * 3 + 1] = y + p[1] + tg[1] * lx + oy * lw;
            loop[i * 3 + 2] = z + p[2] + tg[2] * lx + oz * lw;
        }
        int lit = alpha(colour, a);
        Tubes.tube(loop, seg, true, wire, 6, q -> lit, true);
    }

    private static double[] rotate(double x, double y, double z, double tiltA, double yaw, double[] out) {
        // tilt about X, then turn about Y
        double ct = Math.cos(tiltA), st = Math.sin(tiltA);
        double cy = Math.cos(yaw), sy = Math.sin(yaw);
        double y1 = y * ct - z * st;
        double z1 = y * st + z * ct;
        out[0] = x * cy + z1 * sy;
        out[1] = y1;
        out[2] = -x * sy + z1 * cy;
        return out;
    }

    // ------------------------------------------------------------------ ghosts and spirits

    /** Position of follower {@code i} at time {@code t} (relative to the body centre, unscaled). */
    private void orbit(int i, int n, float t, float w, float h, double[] out) {
        float base = i * (float) (Math.PI * 2) / n;
        float r = w * 0.5f + 0.45f;
        switch (pattern.get()) {
            case "Figure eight" -> {
                float u = t * 1.4f + base;
                out[0] = Math.sin(u) * r;
                out[2] = Math.sin(u) * Math.cos(u) * r * 1.2;
                out[1] = Math.sin(u * 2 + i) * h * 0.18;
                double c = Math.cos(base);
                double sn = Math.sin(base);
                double x = out[0] * c - out[2] * sn;
                double z = out[0] * sn + out[2] * c;
                out[0] = x;
                out[2] = z;
            }
            case "Spiral" -> {
                float u = t * 1.8f + base;
                out[0] = Math.cos(u) * r;
                out[2] = Math.sin(u) * r;
                out[1] = Math.sin(t * 0.9f + base * 0.5f) * h * 0.42;
            }
            case "Wander" -> {
                float u = t * (0.9f + 0.25f * (i % 3)) + base;
                float rr = r * (0.85f + 0.25f * (float) Math.sin(t * 0.7f + i * 2.3f));
                out[0] = Math.cos(u) * rr;
                out[2] = Math.sin(u * 1.13f + i) * rr;
                out[1] = Math.sin(t * 1.3f + i * 1.7f) * h * 0.32;
            }
            default -> {
                float u = t * 1.6f + base;
                out[0] = Math.cos(u) * r;
                out[2] = Math.sin(u) * r;
                out[1] = Math.sin(t * 2.0f + base) * h * 0.12;
            }
        }
    }

    private void ghosts(double x, double cy, double z, float w, float h, float s, float time, float a, float hurt,
                        boolean spirits) {
        int n = count.getInt();
        double[] o = ghostOut;
        int samples = 2 + Math.round(trail.getFloat() / 100f * 22f);
        float trailTime = 0.04f;
        if (pts.length < samples * 3) {
            pts = new double[samples * 3];
        }
        for (int i = 0; i < n; i++) {
            int col = tint(gradient(i / (float) n), hurt);
            if (spirits) {
                // Big, thick, glowing souls: plump luminous orbs with a rich trailing wake of soft shrinking spheres
                // instead of thin flat strips.
                float fxK = zombie.client.module.impl.Optimazer.fxScale();
                int trailOrbs = Math.max(0, Math.round(trail.getFloat() / 100f * 8f * Math.max(0.45f, fxK)));
                float step = 0.036f;
                for (int k = trailOrbs; k >= 1; k--) {
                    float q = 1f - k / (float) (trailOrbs + 1);
                    orbit(i, n, time - k * step, w, h, o);
                    double ox = x + o[0] * s;
                    double oy = cy + o[1] * s;
                    double oz = z + o[2] * s;
                    float rad = (0.14f + 0.34f * (float) Math.pow(q, 0.72)) * s;
                    float oa = a * (float) Math.pow(q, 1.35);
                    int orbCol = ColorUtil.lerp(col, 0xFFFFFFFF, 0.25f * q * q);
                    WorldFx.billboard(true, WorldFx.GLOW, ox, oy, oz, rad * 1.95f, 0f, alpha(col, oa * 0.34f));
                    WorldFx.billboard(true, WorldFx.LENS, ox, oy, oz, rad, 0f, alpha(orbCol, oa * 0.78f));
                }
                orbit(i, n, time, w, h, o);
                double gx = x + o[0] * s;
                double gy = cy + o[1] * s;
                double gz = z + o[2] * s;
                float breath = 0.90f + 0.14f * (float) Math.sin(time * 4.6f + i * 2.1f);
                // wide outer bloom halo
                WorldFx.billboard(true, WorldFx.GLOW, gx, gy, gz, 1.15f * s * breath, 0f, alpha(col, a * 0.38f));
                // thick saturated luminous soul body
                WorldFx.billboard(true, WorldFx.LENS, gx, gy, gz, 0.52f * s * breath, 0f, alpha(col, a * 0.96f));
                // bright inner core and glossy white-hot heart
                WorldFx.billboard(true, WorldFx.GLOW, gx, gy, gz, 0.30f * s * breath, 0f,
                        alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.72f), a));
                WorldFx.billboard(true, WorldFx.DISC, gx, gy, gz, 0.14f * s * breath, 0f,
                        alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.90f), a * 0.92f));
                continue;
            }
            // Ethereal glowing ghosts with long silky comet ribbons and drifting soul wisps
            if (samples > 2) {
                float fxK = zombie.client.module.impl.Optimazer.fxScale();
                int trailSteps = Math.max(samples, Math.round((10 + Math.round(trail.getFloat() / 100f * 18f)) * Math.max(0.5f, fxK)));
                if (pts.length < trailSteps * 3) {
                    pts = new double[trailSteps * 3];
                }
                float stepDt = 0.032f;
                for (int k = 0; k < trailSteps; k++) {
                    float t = time - (trailSteps - 1 - k) * stepDt;
                    orbit(i, n, t, w, h, o);
                    pts[k * 3] = x + o[0] * s;
                    pts[k * 3 + 1] = cy + o[1] * s;
                    pts[k * 3 + 2] = z + o[2] * s;
                }
                float tw = 0.30f * s;
                WorldFx.param(1f, i * 1.9f, 1f);
                // wide soft vapour wake
                WorldFx.ribbon(true, WorldFx.WIND_MIST, pts, trailSteps, tw * 1.35f,
                        k -> alpha(col, a * 0.42f * k * k));
                // crisp luminous inner ribbon
                WorldFx.ribbon(true, WorldFx.STRIP, pts, trailSteps, tw * 0.68f,
                        k -> alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.25f * k), a * 0.62f * k * k));
                // thin hot spine filament
                WorldFx.ribbon(true, WorldFx.BEAM, pts, trailSteps, tw * 0.19f,
                        k -> alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.72f), a * 0.75f * k * k * k));
                WorldFx.resetParam();

                // tiny drifting soul sparks trailing behind the ghost
                int sparks = 4 + Math.round(trail.getFloat() / 100f * 5f);
                for (int sp = 1; sp <= sparks; sp++) {
                    int idx = Math.max(0, Math.min(trailSteps - 1,
                            trailSteps - 1 - Math.round(sp * (trailSteps - 1f) / (sparks + 1f))));
                    float q = 1f - sp / (float) (sparks + 1f);
                    double sx = pts[idx * 3] + Math.sin(time * 5.2f + i * 3.1f + sp * 2.4f) * 0.055 * s;
                    double sy = pts[idx * 3 + 1] + Math.cos(time * 4.1f + i * 1.7f + sp * 3.3f) * 0.065 * s;
                    double sz = pts[idx * 3 + 2] + Math.sin(time * 3.7f + i * 2.3f + sp * 1.9f) * 0.055 * s;
                    WorldFx.billboard(true, WorldFx.SPARK, sx, sy, sz, (0.045f + 0.04f * q) * s, 0f,
                            alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.5f * q), a * q * 0.85f));
                }
            }
            orbit(i, n, time, w, h, o);
            double gx = x + o[0] * s;
            double gy = cy + o[1] * s;
            double gz = z + o[2] * s;
            orbit(i, n, time - 0.04f, w, h, o);
            float tilt = (float) Math.max(-0.22, Math.min(0.22, (o[0] * s - (gx - x)) * 0.85));
            float breath = 0.92f + 0.12f * (float) Math.sin(time * 3.8f + i * 1.7f);
            // outer spectral aura
            WorldFx.billboard(true, WorldFx.GLOW, gx, gy, gz, 0.86f * s * breath, 0f, alpha(col, a * 0.36f));
            WorldFx.billboard(true, WorldFx.LENS, gx, gy, gz, 0.42f * s * breath, 0f,
                    alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.35f), a * 0.52f));
            // actual expressive shader ghost silhouette with flowing hem
            WorldFx.param(1f, i * 2.13f, 1f);
            WorldFx.billboard(true, WorldFx.GHOST, gx, gy + 0.03f * s, gz, 0.36f * s * breath, tilt,
                    alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.28f), a * 0.96f));
            WorldFx.resetParam();
        }
    }

    // ------------------------------------------------------------------ scan

    private void scan(Entity e, double x, double cy, double z, float w, float h, float s, float time, float a,
                      float hurt) {
        float pos;
        float motion;
        float dir;
        if (scanMotion.is("Rise")) {
            // from under the feet to above the head, then again; the wash has left the body before it restarts
            float p = fract(time * 0.42f);
            pos = -0.15f + 1.5f * p;
            motion = 1f;
            dir = 1f;
        } else {
            float p = fract(time * 0.27f);
            float tri = p < 0.5f ? p * 2f : 2f - p * 2f;
            float eased = 0.5f - 0.5f * (float) Math.cos(Math.PI * tri);
            pos = -0.06f + 1.12f * eased;
            motion = (float) Math.sin(Math.PI * tri);
            dir = p < 0.5f ? 1f : -1f;
        }
        float phase = time * 0.1f;
        ScanRequest r = SCAN;
        r.alpha = a;
        r.scan = pos;
        r.scan2 = 1f - pos;
        r.dir = dir;
        r.motion = Math.max(0f, Math.min(1f, motion * 1.25f));
        r.thick = 0.035f * scanWidth.getFloat() / 100f * Math.max(0.6f, s);
        r.glow = glowAmount.getFloat() / 100f;
        r.bands = scanMotion.is("Double") ? 2 : 1;
        r.color = tint(gradient(phase), hurt);
        r.color2 = tint(gradient(phase + 0.5f), hurt);
        r.entity = e;
        r.nanos = System.nanoTime();
        boolean firstPerson = e == mc.getCameraEntity() && mc.options.getPerspective().isFirstPerson();
        if (!firstPerson && zombie.client.render.chams.TargetScanRenderer.drewRecently()) {
            return;
        }
        // no model to draw on (first person, hidden): a thin ring at the band's height instead
        float rad = (w * 0.5f + 0.12f) * s;
        double sy = cy - h * 0.5 + pos * h;
        WorldFx.band(true, WorldFx.BEAM, x, sy, z, rad - 0.012f * s, sy, rad + 0.012f * s, 72,
                q -> alpha(tint(gradient(q + phase), hurt), a), q -> alpha(tint(gradient(q + phase), hurt), a));
    }

    private static float fract(float v) {
        return v - (float) Math.floor(v);
    }

    // ------------------------------------------------------------------ lightning

    private void lightning(double x, double cy, double z, float w, float h, float s, float time, float a, float hurt) {
        float r = (w * 0.5f + 0.18f) * s;
        float half = h * 0.5f * s;
        int bolts = 3;
        float slot = time * 9f;
        long cur = (long) Math.floor(slot);
        float blend = slot - cur;
        for (int b = 0; b < bolts; b++) {
            // two bolts cross-fade, so the arcs flow instead of popping
            bolt(x, cy, z, r, half, cur * 31 + b * 7919, a * (1f - blend), hurt, b, s);
            bolt(x, cy, z, r, half, (cur + 1) * 31 + b * 7919, a * blend, hurt, b, s);
        }
        WorldFx.billboard(true, WorldFx.GLOW, x, cy, z, (r + half) * 1.6f, 0f,
                alpha(tint(colorA(), hurt), a * 0.12f));
    }

    private static long mix64(long x) {
        x += 0x9E3779B97F4A7C15L;
        x = (x ^ (x >>> 30)) * 0xBF58476D1CE4E5B9L;
        x = (x ^ (x >>> 27)) * 0x94D049BB133111EBL;
        return x ^ (x >>> 31);
    }

    private static double nextDouble(long[] state) {
        state[0] = mix64(state[0]);
        return ((state[0] >>> 11) * 0x1.0p-53);
    }

    private void bolt(double x, double cy, double z, float r, float half, long seed, float a, float hurt, int b,
                      float s) {
        if (a < 0.01f) {
            return;
        }
        long[] rnd = {seed};
        int n = 12;
        if (pts.length < n * 3) {
            pts = new double[n * 3];
        }
        double a0 = nextDouble(rnd) * Math.PI * 2;
        double sweep = (0.8 + nextDouble(rnd) * 1.4) * (nextDouble(rnd) < 0.5 ? 1 : -1);
        double y0 = (nextDouble(rnd) * 2 - 1) * half;
        double y1 = (nextDouble(rnd) * 2 - 1) * half;
        for (int i = 0; i < n; i++) {
            double t = i / (double) (n - 1);
            double ang = a0 + sweep * t;
            double jitter = (i == 0 || i == n - 1) ? 0 : (nextDouble(rnd) - 0.5) * 0.18 * s;
            double rr = r + jitter;
            pts[i * 3] = x + Math.cos(ang) * rr;
            pts[i * 3 + 1] = cy + y0 + (y1 - y0) * t + (i == 0 || i == n - 1 ? 0 : (nextDouble(rnd) - 0.5) * 0.2 * s);
            pts[i * 3 + 2] = z + Math.sin(ang) * rr;
        }
        int col = tint(gradient(b / 3f), hurt);
        WorldFx.ribbon(true, WorldFx.STRIP, pts, n, 0.16f * s, k -> alpha(col, a * 0.45f * (float) Math.sin(Math.PI * k)));
        WorldFx.ribbon(true, WorldFx.BEAM, pts, n, 0.03f * s, k -> alpha(ColorUtil.lerp(col, 0xFFFFFFFF, 0.6f),
                a * (float) Math.sin(Math.PI * k)));
    }

    // ------------------------------------------------------------------ swords

    private int[] swordPixels(String name) {
        return swordPixels.computeIfAbsent(name, n -> {
            int[] px = new int[256];
            try {
                var res = mc.getResourceManager().getResource(Identifier.ofVanilla("textures/item/" + n + "_sword.png"));
                if (res.isPresent()) {
                    try (InputStream in = res.get().getInputStream(); NativeImage img = NativeImage.read(in)) {
                        int iw = Math.min(16, img.getWidth());
                        int ih = Math.min(16, img.getHeight());
                        for (int yy = 0; yy < ih; yy++) {
                            for (int xx = 0; xx < iw; xx++) {
                                px[yy * 16 + xx] = img.getColorArgb(xx, yy);
                            }
                        }
                    }
                }
            } catch (Exception ignored) {
                // falls back to an empty sword (nothing drawn)
            }
            return px;
        });
    }

    private void swords(double x, double cy, double z, float w, float h, float s, float time, float a, float hurt,
                        float dt) {
        int[] px = swordPixels(sword.get().toLowerCase(java.util.Locale.ROOT));
        int n = count.getInt();
        float r = (w * 0.5f + 0.55f) * s;
        float len = 0.75f * s;
        float pix = len / 16f;
        WorldFx.opaque(true);
        for (int i = 0; i < n; i++) {
            float ang = time * 1.3f + i * (float) (Math.PI * 2) / n;
            double sx = x + Math.cos(ang) * r;
            double sz = z + Math.sin(ang) * r;
            double sy = cy + Math.sin(time * 2f + i * 1.1f) * 0.12 * s;
            // blade points down and a little inward; the flat side faces the centre
            float tangentX = (float) -Math.sin(ang);
            float tangentZ = (float) Math.cos(ang);
            float inX = (float) -Math.cos(ang);
            float inZ = (float) -Math.sin(ang);
            float tilt = 0.25f;
            // texture diagonal (top-right = tip) mapped to "down" along the sword axis
            float upX = -inX * tilt;
            float upY = 1f;
            float upZ = -inZ * tilt;
            float ul = (float) Math.sqrt(upX * upX + upY * upY + upZ * upZ);
            upX /= ul;
            upY /= ul;
            upZ /= ul;
            // axes for the texture: u along the tangent, v along up; sword drawn diagonally like the item icon
            float c45 = 0.7071f;
            float axX = (tangentX * c45 - upX * c45);
            float axY = (-upY * c45);
            float axZ = (tangentZ * c45 - upZ * c45);
            float bxX = (tangentX * c45 + upX * c45);
            float bxY = (upY * c45);
            float bxZ = (tangentZ * c45 + upZ * c45);
            // normal = a x b
            float nX = axY * bxZ - axZ * bxY;
            float nY = axZ * bxX - axX * bxZ;
            float nZ = axX * bxY - axY * bxX;
            for (int yy = 0; yy < 16; yy++) {
                for (int xx = 0; xx < 16; xx++) {
                    int c = px[yy * 16 + xx];
                    if ((c >>> 24) < 128) {
                        continue;
                    }
                    float u = (xx + 0.5f - 8f) * pix;
                    float v = (8f - yy - 0.5f) * pix;
                    double vx = sx + axX * u + bxX * v;
                    double vy = sy + axY * u + bxY * v;
                    double vz = sz + axZ * u + bxZ * v;
                    int colour = tint(c | 0xFF000000, hurt);
                    WorldFx.cubeAxes(vx, vy, vz, pix * 0.5f, pix * 0.5f, pix * 0.5f, axX, axY, axZ, bxX, bxY, bxZ,
                            nX, nY, nZ, alpha(colour, a), null);
                }
            }
        }
        WorldFx.opaque(false);
        // a soft glow under each sword in the module colour
        for (int i = 0; i < n; i++) {
            float ang = time * 1.3f + i * (float) (Math.PI * 2) / n;
            WorldFx.billboard(true, WorldFx.GLOW, x + Math.cos(ang) * r, cy, z + Math.sin(ang) * r,
                    0.9f * s, 0f, alpha(tint(gradient(i / (float) n), hurt), a * 0.3f));
        }
    }
}
