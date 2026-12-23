package zombie.client.module.impl.visual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import zombie.client.module.impl.render.WetGround;
import zombie.client.render.fx.WorldFx;
import zombie.client.render.world.WetRipples;
import zombie.client.render.world.WorldProjection;

import java.util.Random;

/**
 * Physically grounded 3D rain &amp; Minecraft-authentic layered snowfall:
 * <ul>
 *   <li>Rain: delicate, translucent, sky-tinted droplets angled strictly by wind direction &amp; speed —
 *       zero chunky blue streaks; drops hitting WetWorld puddles throw splash crowns, micro-droplets
 *       and amplified concentric puddle ripples.</li>
 *   <li>Snow: three depth layers blending crisp pixel-voxel Minecraft flakes, rotating hexagonal/stellar
 *       crystals and slow swaying fluffy puffs, all tinted by ambient daylight and driven smoothly by
 *       the user's configured wind angle and strength.</li>
 * </ul>
 */
public final class WeatherFx {
    private static final int MAX = 1500;
    private static final float RADIUS = 24f;
    private static final float NEAR_DROP = 3.2f;

    private final double[] x = new double[MAX];
    private final double[] y = new double[MAX];
    private final double[] z = new double[MAX];
    private final double[] ground = new double[MAX];
    private final float[] speed = new float[MAX];
    private final float[] len = new float[MAX];
    private final float[] width = new float[MAX];
    private final float[] phase = new float[MAX];
    private final float[] flakeSeed = new float[MAX];
    private final byte[] flakeLayer = new byte[MAX]; // 0 fine powder, 1 mid crystal, 2 fluffy puff
    private final boolean[] snow = new boolean[MAX];
    private int count;
    private float spawnDebt;
    private long lastNanos;
    private final Random random = new Random();

    public WeatherFx() {
    }

    public boolean ownsWeather(MinecraftClient mc) {
        Ambience amb = Ambience.get();
        if (amb == null) {
            return false;
        }
        return amb.rainActive() || amb.snowfallForced();
    }

    public void render(MinecraftClient mc) {
        Ambience amb = Ambience.get();
        ClientWorld world = mc.world;
        if (world == null || amb == null || !ownsWeather(mc)) {
            count = 0;
            spawnDebt = 0f;
            lastNanos = 0L;
            return;
        }
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0f : Math.min(0.05f, (now - lastNanos) * 1.0e-9f);
        lastNanos = now;

        float td = WorldProjection.tickDelta();
        float rainK = amb.rainIntensity(world, td);
        boolean snowOn = amb.snowfallForced();
        Vec3d cam = mc.gameRenderer.getCamera().getCameraPos();
        double cx = cam.x;
        double cy = cam.y;
        double cz = cam.z;
        float amount = amb.rainAmount();
        float lengthK = amb.dropLength();
        float windStrength = amb.rainWind();
        float windAngle = amb.windAngle();
        double wx = Math.cos(windAngle) * windStrength;
        double wz = Math.sin(windAngle) * windStrength;
        boolean cold = snowOn || world.getBiome(BlockPos.ofFloored(cx, cy, cz)).value()
                .getPrecipitation(BlockPos.ofFloored(cx, cy, cz), world.getSeaLevel()) == Biome.Precipitation.SNOW;

        int target = 0;
        boolean spawnSnow = false;
        if (rainK > 0f && !snowOn) {
            target = Math.round(MAX * 0.85f * amount * rainK);
            spawnSnow = cold;
        }
        if (snowOn || (cold && rainK > 0f)) {
            target = Math.round(MAX * Math.max(0.45f, Math.min(1f, Math.max(amount, 0.55f))));
            spawnSnow = true;
        }
        if (count < target) {
            float lifetime = spawnSnow ? 5.2f : 0.92f;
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
            for (int i = count - 1; i >= 0; i--) {
                if (snow[i]) {
                    count--;
                    copy(count, i);
                }
            }
        } else if (spawnSnow && count > 0) {
            for (int i = count - 1; i >= 0; i--) {
                if (!snow[i]) {
                    count--;
                    copy(count, i);
                }
            }
        }

        boolean splash = amb.splashesOn();
        boolean wetOn = amb.wetWorldActive();
        float daylight = amb.daylightFactor(world, td);
        // Realistic translucent sky-silver rain tint (never saturated plastic blue)
        int dropR = Math.round(182f + 46f * daylight);
        int dropG = Math.round(192f + 44f * daylight);
        int dropB = Math.round(206f + 36f * daylight);
        int baseDropRgb = (dropR << 16) | (dropG << 8) | dropB;
        // Snow shifts softly blue-silver at night and crisp warm-white in daylight
        int snowR = Math.round(194f + 56f * daylight);
        int snowG = Math.round(206f + 46f * daylight);
        int snowB = Math.round(228f + 26f * daylight);
        int baseSnowRgb = (snowR << 16) | (snowG << 8) | snowB;

        // Raindrops tilt strictly along the velocity vector: v = (wx * drift, -speed, wz * drift)
        float rainWindGain = 2.6f;
        float snowWindGain = 3.2f;
        float[] sun = WorldFx.sunDir(world.getTimeOfDay());
        for (int i = 0; i < count; i++) {
            if (snow[i]) {
                int layer = flakeLayer[i];
                float windFactor = layer == 0 ? 1.15f : (layer == 1 ? 0.90f : 0.65f);
                y[i] -= speed[i] * dt;
                x[i] += wx * snowWindGain * windFactor * dt;
                z[i] += wz * snowWindGain * windFactor * dt;
                // Gentle lateral sway (larger for fluffy slow flakes, tighter for brisk wind-blown powder)
                float swayFreq = layer == 0 ? 2.4f : (layer == 1 ? 1.55f : 1.05f);
                float swayAmp = (layer == 2 ? 0.62f : (layer == 1 ? 0.36f : 0.18f)) * (1.15f - 0.35f * Math.min(1f, windStrength));
                phase[i] += dt * swayFreq;
                x[i] += Math.sin(phase[i]) * swayAmp * dt;
                z[i] += Math.cos(phase[i] * 0.78f + flakeSeed[i] * 0.1f) * swayAmp * dt;
            } else {
                y[i] -= speed[i] * dt;
                x[i] += wx * rainWindGain * dt;
                z[i] += wz * rainWindGain * dt;
            }

            double dx = x[i] - cx;
            double dz = z[i] - cz;
            boolean landed = y[i] <= ground[i];
            if (landed || dx * dx + dz * dz > RADIUS * RADIUS * 1.25 || y[i] < cy - 22) {
                if (landed) {
                    double d2 = dx * dx + dz * dz;
                    if (!snow[i]) {
                        if (d2 < 24.0 * 24.0) {
                            float puddle = wetOn ? WetGround.puddleAt(x[i], z[i]) : 0f;
                            boolean inPuddle = puddle > 0.22f;
                            if (inPuddle || random.nextInt(3) == 0) {
                                // Amplified ripple rings inside real WetWorld puddles
                                WetRipples.add(x[i], z[i], inPuddle ? (0.34f + puddle * 0.34f) : 0.20f);
                            }
                            if (splash && (inPuddle ? d2 < 18.0 * 18.0 : random.nextInt(3) == 0)) {
                                amb.puddleSplash(x[i], ground[i], z[i], puddle);
                            }
                        }
                    } else if (d2 < 7.5 * 7.5 && random.nextInt(5) == 0) {
                        amb.snowLandPuff(x[i], ground[i], z[i]);
                    }
                }
                count--;
                copy(count, i);
                i--;
                continue;
            }
            if (snow[i]) {
                continue;
            }
            double dist = Math.sqrt(dx * dx + dz * dz + (y[i] - cy) * (y[i] - cy));
            float fade = (float) Math.max(0.0, Math.min(1.0, (RADIUS - dist) / 4.2))
                    * (float) Math.min(1.0, (dist - 0.55) / 1.8);
            if (fade <= 0.01f) {
                continue;
            }
            // True motion-blur drop streak aligned with exact instantaneous fall+wind velocity
            double dtStreak = Math.max(0.016, Math.min(0.048, len[i] / Math.max(1.0, speed[i])));
            double vx = wx * rainWindGain;
            double vy = -speed[i];
            double vz = wz * rainWindGain;
            double hx = x[i];
            double hy = y[i];
            double hz = z[i];
            double tx = hx - vx * dtStreak;
            double ty = hy - vy * dtStreak;
            double tz = hz - vz * dtStreak;

            // Sun/back-lighting makes drops gleam softly without ever looking like blue plastic rods
            double ux = cx - hx;
            double uy = cy - hy;
            double uz = cz - hz;
            double ul = Math.sqrt(ux * ux + uy * uy + uz * uz);
            float backLit = ul > 1.0e-5 ? Math.max(0f, (float) (-(ux * sun[0] + uy * sun[1] + uz * sun[2]) / ul)) : 0f;
            float glint = 0.78f + 0.34f * backLit * daylight;
            int r = Math.min(255, Math.round(dropR * glint));
            int g = Math.min(255, Math.round(dropG * glint));
            int b = Math.min(255, Math.round(dropB * glint));
            int headAlpha = Math.round(fade * (0.34f + 0.14f * (1f - (float) Math.min(1.0, dist / RADIUS))) * 255f);
            int tailAlpha = Math.round(headAlpha * 0.10f);
            int cHead = (headAlpha << 24) | (r << 16) | (g << 8) | b;
            int cTail = (tailAlpha << 24) | (r << 16) | (g << 8) | b;

            float w = dist < NEAR_DROP ? width[i] * 0.85f : width[i];
            // Soft translucent tapered rain streak: faint tail, brighter bead at bottom
            WorldFx.streak(false, WorldFx.SPARK, tx, ty, tz, hx, hy, hz, w, cTail, cHead);
            if (dist < NEAR_DROP + 3.5f) {
                // Subtle delicate refracted drop glint right at the leading tip for close-up realism
                int beadA = Math.round(fade * 0.28f * 255f);
                WorldFx.billboard(false, WorldFx.GLOW, hx, hy, hz, w * 2.9f, 0f, (beadA << 24) | baseDropRgb);
            }
        }

        // Layered Minecraft-authentic snow rendering (crisp voxel specks, hexagonal crystals, fluffy puffs)
        for (int i = 0; i < count; i++) {
            if (!snow[i]) {
                continue;
            }
            double dx = x[i] - cx;
            double dz = z[i] - cz;
            double dist = Math.sqrt(dx * dx + dz * dz + (y[i] - cy) * (y[i] - cy));
            float fade = (float) Math.max(0.0, Math.min(1.0, (RADIUS - dist) / 4.8))
                    * (float) Math.min(1.0, dist / 0.85);
            fade *= (float) Math.min(1.0, Math.max(0.0, (y[i] - ground[i]) / 0.25 + 0.18));
            if (fade <= 0.01f) {
                continue;
            }
            int layer = flakeLayer[i];
            float alphaMul = layer == 0 ? 0.72f : (layer == 1 ? 0.90f : 0.82f);
            int c = (Math.round(fade * alphaMul * 255f) << 24) | baseSnowRgb;
            // Bias flakeSeed per layer: layer 0 favours pixel-voxel MC specks, layer 2 favours soft puffs
            float seed = flakeSeed[i];
            WorldFx.param(1f, seed, 1f);
            float spin = layer == 0 ? 0f : phase[i] * (layer == 1 ? 0.65f : 0.35f);
            WorldFx.billboard(false, WorldFx.FLAKE, x[i], y[i], z[i], width[i], spin, c);
        }

        if (count == 0 && target == 0) {
            lastNanos = 0L;
        }
    }

    private void spawn(ClientWorld world, double cx, double cy, double cz, boolean asSnow, float lengthK) {
        if (count >= MAX) {
            return;
        }
        double r = Math.sqrt(random.nextDouble()) * RADIUS;
        double a = random.nextDouble() * Math.PI * 2;
        double px = cx + Math.cos(a) * r;
        double pz = cz + Math.sin(a) * r;
        double py = cy + (asSnow ? 1.5 + random.nextDouble() * 13.0 : 3.0 + random.nextDouble() * 15.0);
        int top = world.getTopY(Heightmap.Type.MOTION_BLOCKING, (int) Math.floor(px), (int) Math.floor(pz));
        if (top >= py) {
            return;
        }
        int i = count++;
        x[i] = px;
        y[i] = py;
        z[i] = pz;
        ground[i] = top;
        snow[i] = asSnow;
        phase[i] = random.nextFloat() * 6.283f;
        if (asSnow) {
            float roll = random.nextFloat();
            if (roll < 0.55f) {
                // Fine wind-driven Minecraft pixel powder
                flakeLayer[i] = 0;
                speed[i] = 1.15f + random.nextFloat() * 0.75f;
                width[i] = 0.036f + random.nextFloat() * 0.024f;
                flakeSeed[i] = random.nextInt(120) * 0.17f; // low hash -> pixel square/cross
            } else if (roll < 0.85f) {
                // Mid hexagonal & stellar crystal flakes
                flakeLayer[i] = 1;
                speed[i] = 0.90f + random.nextFloat() * 0.55f;
                width[i] = 0.062f + random.nextFloat() * 0.042f;
                flakeSeed[i] = 200f + random.nextFloat() * 650f;
            } else {
                // Slow large fluffy snowflakes drifting lazily in foreground
                flakeLayer[i] = 2;
                speed[i] = 0.62f + random.nextFloat() * 0.36f;
                width[i] = 0.095f + random.nextFloat() * 0.055f;
                flakeSeed[i] = 880f + random.nextFloat() * 110f;
            }
            len[i] = 0f;
        } else {
            // Physically sized raindrops: fine needles & rare slightly fuller drops, short & translucent
            float big = random.nextFloat();
            big = big * big;
            speed[i] = 13.5f + big * 6.5f;
            width[i] = 0.0052f + big * 0.0052f;
            len[i] = (0.28f + big * 0.24f + random.nextFloat() * 0.08f) * lengthK;
            flakeLayer[i] = 0;
            flakeSeed[i] = 0f;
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
        flakeLayer[to] = flakeLayer[from];
        snow[to] = snow[from];
    }
}
