package zombie.client.module.impl.visual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import zombie.client.module.impl.Optimazer;
import zombie.client.module.impl.render.WetGround;
import zombie.client.render.fx.WorldFx;
import zombie.client.render.world.WetRipples;

import java.util.Random;

/**
 * Physically grounded 3D rain &amp; Minecraft-authentic layered snowfall:
 * <ul>
 *   <li>Rain: delicate, translucent, sky-tinted droplets angled strictly by the user's wind direction &amp; speed —
 *       no chunky blue pipes; drops hitting WetWorld puddles throw expanding ripple rings, silver micro-droplets
 *       and amplified surface ripples.</li>
 *   <li>Snow: three depth layers blending crisp pixel-voxel Minecraft specks, rotating hexagonal/stellar
 *       crystals and slow swaying fluffy puffs, tinted by ambient daylight and driven by user wind angle.</li>
 * </ul>
 */
public final class WeatherFx implements WorldFx.Source {
    public static final WeatherFx INSTANCE = new WeatherFx();

    private static final int MAX = 2200;
    private static final float RADIUS = 17f;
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
    private final byte[] flakeLayer = new byte[MAX]; // 0 fine MC pixel powder, 1 mid crystal, 2 fluffy puff
    private final boolean[] snow = new boolean[MAX];
    private int count;
    private float rainTime;
    private float spawnDebt;
    private long lastNanos;
    private final Random random = new Random();

    private WeatherFx() {
    }

    /** True while our realistic rain/wet/snow systems own precipitation: vanilla water particles must stay silent. */
    public static boolean suppressVanillaParticles() {
        Ambience amb = Ambience.active();
        return amb != null && (amb.rainActive() || amb.wetWorldActive() || amb.snow3dActive());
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
            spawnDebt = 0f;
            lastNanos = 0L;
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
        float dt = lastNanos == 0L ? 0f : Math.min(0.08f, (now - lastNanos) * 1.0e-9f);
        lastNanos = now;

        Ambience amb = Ambience.active();
        boolean rainOn = replacesVanilla();
        float rainK = rainOn ? Math.max(1.0f - (1.0f - world.getRainGradient(tickDelta)) * 0.35f,
                amb != null ? amb.rainAmount() : 0.65f) : 0f;
        boolean snowOn = snowfall();
        double cx = WorldFx.cameraX();
        double cy = WorldFx.cameraY();
        double cz = WorldFx.cameraZ();

        BlockPos camPos = BlockPos.ofFloored(cx, cy, cz);
        boolean cold = snowOn;
        if (!cold && rainK > 0f) {
            Biome.Precipitation p = world.getBiome(camPos).value().getPrecipitation(camPos, world.getSeaLevel());
            cold = p == Biome.Precipitation.SNOW;
        }
        float amount = (amb != null ? amb.rainAmount() : 0.65f) * Optimazer.fxScale();
        float lengthK = amb != null ? amb.dropLength() : 1.0f;
        float windStrength = amb != null ? amb.rainWind() : 0.35f;
        float windAngle = amb != null ? amb.windAngle() : 0.6f;
        rainTime += dt;
        // Organic gusts sweep the whole rain field instead of a frozen slab of parallel streaks
        float gust = 0.82f + 0.30f * (float) Math.sin(rainTime * 0.9) + 0.14f * (float) Math.sin(rainTime * 2.3 + 1.7);
        double wx = Math.cos(windAngle) * windStrength * gust;
        double wz = Math.sin(windAngle) * windStrength * gust;

        int target = 0;
        boolean spawnSnow = false;
        if (rainK > 0f && !cold) {
            target = Math.round(MAX * 0.72f * Math.max(0.2f, Math.min(1f, amount)) * Math.max(0.2f, Math.min(1f, rainK)));
            spawnSnow = false;
        } else if (snowOn || (cold && rainK > 0f)) {
            // Falling snow is rendered as true GPU-instanced 3D grains & 3D dendritic crystals by Snow3DPass
            target = 0;
            spawnSnow = true;
            count = 0;
            spawnDebt = 0f;
            return;
        }
        if (count < target) {
            float lifetime = spawnSnow ? 5.2f : 0.90f;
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

        boolean splash = amb != null && amb.splashesOn();
        boolean wetOn = amb != null && amb.wetWorldActive();
        float daylight = amb != null ? amb.daylightFactor(world, tickDelta) : 0.8f;

        // Realistic translucent sky-silver rain tint (never plastic saturated blue)
        int dropR = Math.round(182f + 46f * daylight);
        int dropG = Math.round(192f + 44f * daylight);
        int dropB = Math.round(206f + 36f * daylight);
        int baseDropRgb = (dropR << 16) | (dropG << 8) | dropB;

        // Snow shifts softly cool-silver at night and crisp warm-white in daylight
        int snowR = Math.round(194f + 56f * daylight);
        int snowG = Math.round(206f + 46f * daylight);
        int snowB = Math.round(228f + 26f * daylight);
        int baseSnowRgb = (snowR << 16) | (snowG << 8) | snowB;

        float rainWindGain = 2.8f;
        float snowWindGain = 3.2f;
        float[] sun = WorldFx.sunDir(world.getTimeOfDay());
        for (int i = 0; i < count; i++) {
            if (snow[i]) {
                int layer = flakeLayer[i];
                float windFactor = layer == 0 ? 1.15f : (layer == 1 ? 0.90f : 0.65f);
                y[i] -= speed[i] * dt;
                x[i] += wx * snowWindGain * windFactor * dt;
                z[i] += wz * snowWindGain * windFactor * dt;
                float swayFreq = layer == 0 ? 2.4f : (layer == 1 ? 1.55f : 1.05f);
                float swayAmp = (layer == 2 ? 0.62f : (layer == 1 ? 0.36f : 0.18f))
                        * (1.15f - 0.35f * Math.min(1f, windStrength));
                phase[i] += dt * swayFreq;
                x[i] += Math.sin(phase[i]) * swayAmp * dt;
                z[i] += Math.cos(phase[i] * 0.78f + flakeSeed[i] * 0.1f) * swayAmp * dt;
            } else {
                y[i] -= speed[i] * dt;
                x[i] += wx * rainWindGain * dt;
                z[i] += wz * rainWindGain * dt;
                // Per-drop turbulence: each streak wavers & bends slightly in the gusty air around it
                x[i] += Math.sin(phase[i] * 3.1 + rainTime * 9.0 + y[i] * 1.7) * 0.30 * dt;
                z[i] += Math.cos(phase[i] * 2.3 + rainTime * 7.4 - y[i] * 1.3) * 0.30 * dt;
            }

            double dx = x[i] - cx;
            double dz = z[i] - cz;
            boolean landed = y[i] <= ground[i];
            if (landed || dx * dx + dz * dz > RADIUS * RADIUS * 1.25 || y[i] < cy - 22) {
                if (landed && amb != null) {
                    double d2 = dx * dx + dz * dz;
                    if (!snow[i]) {
                        if (d2 < 22.0 * 22.0) {
                            float puddle = wetOn ? WetGround.puddleAt(x[i], z[i]) : 0f;
                            boolean inPuddle = puddle > 0.22f;
                            if (inPuddle || random.nextInt(3) == 0) {
                                // Amplified ripple rings inside real WetWorld puddles
                                WetRipples.add(x[i], z[i], inPuddle ? (0.36f + puddle * 0.36f) : 0.20f);
                            }
                            if (splash && (inPuddle ? (d2 < 17.0 * 17.0 && random.nextInt(2) == 0) : random.nextInt(5) == 0)) {
                                amb.puddleSplash(x[i], ground[i], z[i], puddle);
                            }
                            if (amb.rainMistOn() && d2 < 18.0 * 18.0 && random.nextInt(14) == 0) {
                                amb.rainMistPuff(x[i], ground[i], z[i]);
                            }
                        }
                    } else if (d2 < 7.5 * 7.5 && random.nextInt(6) == 0) {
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
            float fade = (float) Math.max(0.0, Math.min(1.0, (RADIUS - dist) / 3.8))
                    * (float) Math.min(1.0, (dist - 0.55) / 1.8);
            if (fade <= 0.01f) {
                continue;
            }
            // True motion-blur drop streak aligned strictly with instantaneous fall + wind velocity
            double dtStreak = Math.max(0.015, Math.min(0.044, len[i] / Math.max(1.0, speed[i])));
            double vx = wx * rainWindGain;
            double vy = -speed[i];
            double vz = wz * rainWindGain;
            double hx = x[i];
            double hy = y[i];
            double hz = z[i];
            double tx = hx - vx * dtStreak;
            double ty = hy - vy * dtStreak;
            double tz = hz - vz * dtStreak;

            // Sun/back-lighting gleam (soft silver-white, never neon cyan/blue rods)
            double ux = cx - hx;
            double uy = cy - hy;
            double uz = cz - hz;
            double ul = Math.sqrt(ux * ux + uy * uy + uz * uz);
            float backLit = ul > 1.0e-5 ? Math.max(0f, (float) (-(ux * sun[0] + uy * sun[1] + uz * sun[2]) / ul)) : 0f;
            float glint = 0.78f + 0.34f * backLit * daylight;
            int r = Math.min(255, Math.round(dropR * glint));
            int g = Math.min(255, Math.round(dropG * glint));
            int b = Math.min(255, Math.round(dropB * glint));
            int headAlpha = Math.round(fade * (0.58f + 0.16f * (1f - (float) Math.min(1.0, dist / RADIUS))) * 255f);
            int tailAlpha = Math.round(headAlpha * 0.14f);
            int cHead = (headAlpha << 24) | (r << 16) | (g << 8) | b;
            int cTail = (tailAlpha << 24) | (r << 16) | (g << 8) | b;

            float w = dist < NEAR_DROP ? width[i] * 0.88f : width[i];
            WorldFx.streak(false, WorldFx.SPARK, tx, ty, tz, hx, hy, hz, w, cTail, cHead);
            if (dist < NEAR_DROP + 3.0f) {
                int beadA = Math.round(fade * 0.34f * 255f);
                WorldFx.billboard(false, WorldFx.GLOW, hx, hy, hz, w * 2.4f, 0f, (beadA << 24) | baseDropRgb);
            }
        }

        // Layered Minecraft-authentic snow rendering (pixel-voxel specks, hexagonal crystals, fluffy puffs)
        for (int i = 0; i < count; i++) {
            if (!snow[i]) {
                continue;
            }
            double dx = x[i] - cx;
            double dz = z[i] - cz;
            double dist = Math.sqrt(dx * dx + dz * dz + (y[i] - cy) * (y[i] - cy));
            float fade = (float) Math.max(0.0, Math.min(1.0, (RADIUS - dist) / 4.2))
                    * (float) Math.min(1.0, dist / 0.85);
            fade *= (float) Math.min(1.0, Math.max(0.0, (y[i] - ground[i]) / 0.25 + 0.18));
            if (fade <= 0.01f) {
                continue;
            }
            int layer = flakeLayer[i];
            float alphaMul = layer == 0 ? 0.84f : (layer == 1 ? 0.96f : 0.90f);
            int c = (Math.round(fade * alphaMul * 255f) << 24) | baseSnowRgb;
            WorldFx.param(1f, flakeSeed[i], 1f);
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
        double py = cy + (asSnow ? 1.5 + random.nextDouble() * 12.5 : 3.0 + random.nextDouble() * 14.0);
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
                width[i] = 0.044f + random.nextFloat() * 0.028f;
                flakeSeed[i] = random.nextInt(120) * 0.17f;
            } else if (roll < 0.85f) {
                // Mid hexagonal & stellar crystal flakes
                flakeLayer[i] = 1;
                speed[i] = 0.90f + random.nextFloat() * 0.55f;
                width[i] = 0.074f + random.nextFloat() * 0.046f;
                flakeSeed[i] = 200f + random.nextFloat() * 650f;
            } else {
                // Slow large fluffy snowflakes drifting lazily in foreground
                flakeLayer[i] = 2;
                speed[i] = 0.62f + random.nextFloat() * 0.36f;
                width[i] = 0.112f + random.nextFloat() * 0.062f;
                flakeSeed[i] = 880f + random.nextFloat() * 110f;
            }
            len[i] = 0f;
        } else {
            // Realistic slender translucent rain streaks: wide terminal-velocity spread, fine needle width
            float big = random.nextFloat();
            big = big * big;
            speed[i] = 11.0f + big * 9.0f;
            width[i] = 0.008f + big * 0.007f;
            len[i] = (0.34f + big * 0.58f + random.nextFloat() * 0.14f) * lengthK;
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
