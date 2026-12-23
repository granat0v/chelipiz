package zombie.client.module.impl.visual;

import zombie.client.render.fx.WorldFx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;

import java.util.Random;

/**
 * 3D weather: raindrops and snowflakes falling in a column around the camera. Used by the particle effects
 * ("3D rain", in rain and in cold biomes as snow) and by the realism sky ("Snowfall", any weather).
 *
 * <p>Drops are spawned above the camera where the sky is open, fall at their own terminal speed (big drops faster),
 * lean only slightly with the wind and stop on the first block of their column, where they splash. Each drop is a
 * real 3D teardrop capsule (a tapered body with a bead) that bends the light behind it ({@link WorldFx#RAIN_BODY}).
 * With "3D rain" on, drops fall whenever the feature is enabled - not only during vanilla rain weather.
 */
public final class WeatherFx implements WorldFx.Source {
    public static final WeatherFx INSTANCE = new WeatherFx();

    private static final int MAX = 5000;
    private static final float RADIUS = 15f;
    /** Drops closer than this (blocks) are full capsules, then lighter capsules, then strips. */
    private static final double NEAR_DETAIL = 3.5;
    private static final double MID_DETAIL = 6.5;

    private final double[] x = new double[MAX];
    private final double[] y = new double[MAX];
    private final double[] z = new double[MAX];
    private final double[] ground = new double[MAX];
    private final float[] speed = new float[MAX];
    private final float[] len = new float[MAX];
    private final float[] width = new float[MAX];
    private final float[] phase = new float[MAX];
    private final float[] flakeSeed = new float[MAX];
    private final boolean[] snow = new boolean[MAX];
    private int count;
    private float spawnDebt;
    private long lastNanos;
    private float windAngle;
    private final Random random = new Random();

    private WeatherFx() {
    }

    /** Whether our drops replace the vanilla rain and snow right now. */
    public static boolean replacesVanilla() {
        Ambience amb = Ambience.active();
        return amb != null && amb.rainActive() && MinecraftClient.getInstance().world != null;
    }

    private static boolean snowfall() {
        Ambience amb = Ambience.active();
        return amb != null && amb.snowfallForced() && MinecraftClient.getInstance().world != null;
    }

    @Override
    public boolean fxActive() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            count = 0;
            return false;
        }
        return replacesVanilla() || snowfall() || count > 0;
    }

    @Override
    public void renderFx(float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientWorld world = mc.world;
        if (world == null) {
            return;
        }
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0f : Math.min(0.1f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        Ambience amb = Ambience.active();
        boolean rainOn = replacesVanilla();
        float rainK = rainOn ? Math.max(1.0f - (1.0f - world.getRainGradient(tickDelta)) * 0.35f,
                amb != null ? amb.rainAmount() : 0.6f) : 0f;
        boolean snowOn = snowfall();
        double cx = WorldFx.cameraX();
        double cy = WorldFx.cameraY();
        double cz = WorldFx.cameraZ();

        BlockPos camPos = BlockPos.ofFloored(cx, cy, cz);
        boolean cold = false;
        if (rainK > 0f) {
            Biome.Precipitation p = world.getBiome(camPos).value().getPrecipitation(camPos, world.getSeaLevel());
            cold = p == Biome.Precipitation.SNOW || snowOn;
        }
        float amount = (amb != null ? amb.rainAmount() : 0.6f) * zombie.client.module.impl.Optimazer.fxScale();
        float wind = amb != null ? amb.rainWind() : 0.25f;
        float lengthK = amb != null ? amb.dropLength() : 1f;
        windAngle += (random.nextFloat() - 0.5f) * 0.01f;
        double wx = (amb != null ? amb.windDirX() : Math.cos(windAngle)) * wind;
        double wz = (amb != null ? amb.windDirZ() : Math.sin(windAngle)) * wind;

        int target = 0;
        boolean spawnSnow = false;
        if (rainK > 0f) {
            target = Math.round(MAX * 0.8f * amount * rainK);
            spawnSnow = cold;
        }
        if (snowOn && target < MAX * 0.35f) {
            target = Math.round(MAX * 0.35f * Math.max(amount, 0.5f));
            spawnSnow = true;
        }
        if (count < target) {
            float lifetime = spawnSnow ? 5f : 1.0f;
            spawnDebt += dt * target / lifetime;
            int n = Math.min((int) spawnDebt, target - count);
            spawnDebt -= n;
            for (int i = 0; i < n; i++) {
                spawn(world, cx, cy, cz, spawnSnow, lengthK);
            }
        } else {
            spawnDebt = 0f;
        }
        if (!spawnSnow && count > 0) {
            // Drop stale snowflakes immediately when switching out of Winter/Blizzard presets
            for (int i = count - 1; i >= 0; i--) {
                if (snow[i]) {
                    count--;
                    copy(count, i);
                }
            }
        }

        boolean splash = amb != null && amb.splashesOn();
        WorldFx.refract(true);
        // one sun direction for the whole frame (baked into every drop's vertex colours)
        float[] sun = WorldFx.sunDir(world.getTimeOfDay());
        for (int i = 0; i < count; i++) {
            double drift = snow[i] ? 0.5 : 0.18;
            y[i] -= speed[i] * dt;
            x[i] += wx * drift * dt * (snow[i] ? 2.0 : 1.0);
            z[i] += wz * drift * dt * (snow[i] ? 2.0 : 1.0);
            if (snow[i]) {
                // flakes swing as they fall
                phase[i] += dt * 1.6f;
                x[i] += Math.sin(phase[i]) * 0.35 * dt;
                z[i] += Math.cos(phase[i] * 0.8f) * 0.35 * dt;
            }
            double dx = x[i] - cx;
            double dz = z[i] - cz;
            boolean landed = y[i] <= ground[i];
            if (landed || dx * dx + dz * dz > RADIUS * RADIUS * 1.2 || y[i] < cy - 24) {
                if (landed && !snow[i]) {
                    if (dx * dx + dz * dz < 22.0 * 22.0 && random.nextInt(4) == 0) {
                        zombie.client.render.world.WetRipples.add(x[i], z[i], 0.20f);
                    }
                    if (splash && amb != null && random.nextInt(3) == 0) {
                        amb.splashDroplet(x[i], ground[i], z[i]);
                    }
                }
                count--;
                copy(count, i);
                i--;
                continue;
            }
            double dist = Math.sqrt(dx * dx + dz * dz + (y[i] - cy) * (y[i] - cy));
            float fade = (float) Math.max(0.0, Math.min(1.0, (RADIUS - dist) / 4.0)) * (float) Math.min(1.0, dist / 2.2);
            if (fade <= 0.01f) {
                continue;
            }
            if (snow[i]) {
                continue;
            }
            // the drop leans only a little with the wind: the tail sits up and slightly upwind of the bead
            double l = len[i];
            double lean = 0.12;
            double tx = x[i] - wx * lean * l;
            double ty = y[i] + l;
            double tz = z[i] - wz * lean * l;
            int c = ((int) (fade * 0.52f * 255f) << 24) | 0xBFD8F4;
            // Slender cinematic rain streaks (delicate near-camera fade so drops never look like thick pipes)
            if (dist < NEAR_DETAIL) {
                WorldFx.capsule(false, WorldFx.RAIN_BODY, tx, ty, tz, x[i], y[i], z[i],
                        width[i] * 0.11f, width[i] * 0.34f, 5, 2, sun, c);
            } else if (dist < MID_DETAIL) {
                WorldFx.capsule(false, WorldFx.RAIN_BODY, tx, ty, tz, x[i], y[i], z[i],
                        width[i] * 0.11f, width[i] * 0.34f, 4, 1, sun, c);
            } else {
                double ux = cx - x[i];
                double uy = cy - y[i];
                double uz = cz - z[i];
                double ul = Math.sqrt(ux * ux + uy * uy + uz * uz);
                float lit = ul > 1.0e-6 ? (float) ((ux * sun[0] + uy * sun[1] + uz * sun[2]) / ul) : 0f;
                float k = 0.55f + 0.45f * Math.max(0f, lit);
                int shaded = (c & 0xFF000000) | ((int) (0xBF * k) << 16) | ((int) (0xD8 * k) << 8) | (int) (0xF4 * k);
                double drop = width[i] * 0.34f;
                WorldFx.streak(false, WorldFx.RAIN_BODY, tx, ty, tz, x[i], y[i] - drop, z[i],
                        width[i] * 0.55f, shaded, shaded);
            }
        }
        WorldFx.refract(false);
        // flakes are drawn normally (no refraction)
        for (int i = 0; i < count; i++) {
            if (!snow[i]) {
                continue;
            }
            double dx = x[i] - cx;
            double dz = z[i] - cz;
            double dist = Math.sqrt(dx * dx + dz * dz + (y[i] - cy) * (y[i] - cy));
            float fade = (float) Math.max(0.0, Math.min(1.0, (RADIUS - dist) / 4.0)) * (float) Math.min(1.0, dist / 0.8);
            // flakes melt away in the last few centimetres above the ground
            fade *= (float) Math.min(1.0, (y[i] - ground[i]) / 0.15 + 0.2);
            if (fade <= 0.01f) {
                continue;
            }
            int c = ((int) (fade * 0.92f * 255f) << 24) | 0xF4F8FF;
            // Unique seed per flake drives 5 distinct crystal morphologies in world_fx.fsh
            WorldFx.param(1f, flakeSeed[i], 1f);
            WorldFx.billboard(false, WorldFx.FLAKE, x[i], y[i], z[i], width[i], phase[i] * 0.7f, c);
        }
        // idle: the next start measures time afresh (resetting while it should spawn kept dt at 0 for ever)
        if (count == 0 && target == 0) {
            lastNanos = 0L;
        }
    }

    private void spawn(ClientWorld world, double cx, double cy, double cz, boolean asSnow, float lengthK) {
        if (count >= MAX) {
            return;
        }
        // uniform over the disc around the camera
        double r = Math.sqrt(random.nextDouble()) * RADIUS;
        double a = random.nextDouble() * Math.PI * 2;
        double px = cx + Math.cos(a) * r;
        double pz = cz + Math.sin(a) * r;
        double py = cy + (asSnow ? 2 + random.nextDouble() * 12 : 3 + random.nextDouble() * 14);
        int top = world.getTopY(Heightmap.Type.MOTION_BLOCKING, (int) Math.floor(px), (int) Math.floor(pz));
        if (top >= py) {
            // a roof over this column: nothing falls here
            return;
        }
        int i = count++;
        x[i] = px;
        y[i] = py;
        z[i] = pz;
        ground[i] = top;
        snow[i] = asSnow;
        phase[i] = random.nextFloat() * 6.283f;
        flakeSeed[i] = random.nextFloat() * 997.0f;
        if (asSnow) {
            speed[i] = 1.0f + random.nextFloat() * 1.1f;
            width[i] = 0.05f + random.nextFloat() * 0.07f;
            len[i] = 0f;
        } else {
            // bigger drops fall faster and leave longer streaks
            float big = random.nextFloat();
            big = big * big;
            speed[i] = 10f + big * 7f;
            width[i] = 0.011f + big * 0.013f;
            len[i] = (0.48f + big * 0.62f + random.nextFloat() * 0.18f) * lengthK;
        }
    }

    private void copy(int from, int to) {
        if (from == to) {
            return;
        }
        x[to] = x[from];
        y[to] = y[from];
        z[to] = z[from];
        ground[to] = ground[from];
        speed[to] = speed[from];
        len[to] = len[from];
        width[to] = width[from];
        phase[to] = phase[from];
        flakeSeed[to] = flakeSeed[from];
        snow[to] = snow[from];
    }
}
