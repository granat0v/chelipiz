package aquamarine.aquamarine2.client.module.impl.visual;
import aquamarine.aquamarine2.client.module.Category;

import aquamarine.aquamarine2.client.render.fx.FxEvents;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.render.gl.TextureGuard;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.fxutil.Easing;
import aquamarine.aquamarine2.client.fxutil.ColorUtil;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static org.lwjgl.opengl.GL33C.*;

/**
 * A finishing effect where an entity you killed falls. Purely visual (and a quiet sound if wanted).
 * <ul>
 *   <li>Lightning: a soft glowing bolt with branches that flickers between shapes, a flash and a scorch ring.</li>
 *   <li>Souls: little ghosts spiral up out of the body with soft trails.</li>
 *   <li>Shockwave: a ring of bent air (liquid glass) runs over the ground with a column of light.</li>
 *   <li>Sakura: the body comes apart into leaves (in the colours of the skin) that turn into sakura petals in a
 *   whirlwind and drift away.</li>
 *   <li>Cubes: the body breaks into small cubes of its own skin that fall with real physics — they bounce, roll,
 *   settle flat and can be kicked around — then shrink away.</li>
 * </ul>
 */
public final class KillEffect extends VisualModule implements FxEvents.Listener {
    private static KillEffect instance;

    private final ModeSetting mode = add(new ModeSetting("Effect", "Lightning", "Lightning", "Souls", "Shockwave",
            "Sakura", "Cubes", "Harakiri", "Hologram", "Crucify")
            .describe("Harakiri: kneels and falls on its own blade. Hologram: a hologram rises out of the body. Crucify: a wooden cross bursts out of the ground"));
    private final ModeSetting targets = add(new ModeSetting("Targets", "Players", "Players", "Everything")
            .describe("Players: only players you killed. Everything: mobs too"));
    private final BoolSetting sound = add(new BoolSetting("Sound", true));
    private final NumberSetting cubeSize = add(new NumberSetting("Cube size", 2, 1, 4, 1).suffix("px")
            .describe("Size of a cube in skin pixels")
            .visibleWhen(() -> mode.is("Cubes")));
    private final NumberSetting cubeLife = add(new NumberSetting("Cube time", 8, 2, 30, 1).suffix("s")
            .visibleWhen(() -> mode.is("Cubes")));
    private final BoolSetting kick = add(new BoolSetting("Kickable", true)
            .describe("Walking into the cubes kicks them")
            .visibleWhen(() -> mode.is("Cubes")));
    private final NumberSetting leaves = add(new NumberSetting("Leaves", 90, 30, 200, 10)
            .visibleWhen(() -> mode.is("Sakura")));

    /** A drop of blood with real physics: it falls under gravity, bounces off the floor and settles into a puddle. */
    private static final class BloodDrop {
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        float life;
        float age;
        boolean settled;
    }

    private static final class Kill {
        double x;
        double y;
        double z;
        float height;
        float width;
        long start;
        long seed;
        String mode;
        int entityId;
        boolean expired;
    }

    /** One piece of the body: a cube for Cubes, a leaf for Sakura. */
    private static final class Piece {
        double x;
        double y;
        double z;
        double px;
        double py;
        double pz;
        double vx;
        double vy;
        double vz;
        float yaw;
        float pitch;
        float roll;
        float pYaw;
        float pPitch;
        float pRoll;
        float spinYaw;
        float spinPitch;
        float spinRoll;
        float half;
        int colour;
        int age;
        int life;
        boolean resting;
        // sakura
        double ox;
        double oy;
        double oz;
        double cx;
        double cz;
        float seed;
        float startTime;
        Kill kill;
    }

    private final List<Kill> kills = new ArrayList<>();
    private final List<Piece> cubes = new ArrayList<>();
    private final List<Piece> petals = new ArrayList<>();
    private final List<BloodDrop> bloodDrops = new ArrayList<>();
    private final List<KillPoses.Body> bodies = new ArrayList<>();
    private long lastFrame;
    private final Map<Integer, Long> hidden = new HashMap<>();
    private final Random random = new Random();
    private final BlockPos.Mutable cursor = new BlockPos.Mutable();
    private net.minecraft.client.world.ClientWorld lastWorld;
    private final double[] bolt = new double[24 * 3];
    private final double[] branch = new double[10 * 3];
    private final double[] trail = new double[16 * 3];

    private static final int MAX_CUBES = 900;
    private static final int[] SAKURA = {0xFFFFE3EC, 0xFFFFC9DA, 0xFFFFB3CA, 0xFFF79CBF, 0xFFFF8FB1};

    public KillEffect() {
        super("KillEffect", "Lightning, souls, a shockwave, sakura or cubes where your target falls", Category.VISUALS);
        instance = this;
        FxEvents.register(this);
    }

    /** The body is replaced by the effect (Sakura, Cubes): the entity renderer skips it. */
    /** Previews: keep a body that is not really dead hidden for the whole effect. */
    public static boolean holdBodies;
    /** Previews: the posed effects shown at this many seconds (the game runs slower than real time there), or -1. */
    public static float debugPoseTime = -1f;

    /** The acted-out kills whose real models are drawn this frame (by {@code PosedBodyRenderer}). */
    public static KillEffect instance() {
        return instance;
    }

    public static List<KillPoses.Body> posedBodies() {
        KillEffect self = instance;
        return self == null || !self.isEnabled() ? List.of() : self.bodies;
    }

    static int alphaOf(int argb, float a) {
        return alpha(argb, a);
    }

    public static boolean hides(Entity entity) {
        KillEffect self = instance;
        if (self == null || self.hidden.isEmpty()) {
            return false;
        }
        Long until = self.hidden.get(entity.getId());
        if (until == null) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (now >= until && !holdBodies) {
            return false;
        }
        // a respawned player keeps its id: alive again after a moment means it is back
        boolean dead = entity instanceof LivingEntity living && (living.isDead() || living.getHealth() <= 0f);
        return dead || holdBodies || now < until - 5000L + 1500L;
    }

    @Override
    public boolean wantsEvents() {
        return isEnabled();
    }

    @Override
    protected void onDisable() {
        kills.clear();
        cubes.clear();
        petals.clear();
        bloodDrops.clear();
        bodies.clear();
        KillPoses.releaseAll();
        hidden.clear();
    }

    /** Blood bursting out of the kill: realistic drops with physics plus a spreading puddle on the ground. */
    private void spawnBlood(Kill k, LivingEntity entity) {
        double cy = k.y + k.height * 0.55;
        for (int i = 0; i < 40; i++) {
            BloodDrop d = new BloodDrop();
            double a = random.nextDouble() * Math.PI * 2;
            double up = random.nextDouble();
            double v = 0.04 + random.nextDouble() * 0.12;
            d.x = k.x + (random.nextDouble() - 0.5) * k.width;
            d.y = cy + (random.nextDouble() - 0.5) * k.height * 0.4;
            d.z = k.z + (random.nextDouble() - 0.5) * k.width;
            d.vx = Math.cos(a) * v;
            d.vy = 0.05 + up * 0.25;
            d.vz = Math.sin(a) * v;
            d.life = 4f + random.nextFloat() * 2f;
            d.age = 0f;
            d.settled = false;
            bloodDrops.add(d);
        }
        if (bloodDrops.size() > 200) {
            bloodDrops.remove(0);
        }
    }

    private void drawBlood(float dt, long now) {
        if (dt <= 0f) {
            return;
        }
        // scale per-tick units (0.04..0.25 bl/tick) to real elapsed frame time (framerate-independent)
        float step = dt * 20f;
        float drag = (float) Math.pow(0.86, step);
        float gravity = 0.045f * step;
        bloodDrops.removeIf(d -> d.age >= d.life);
        for (BloodDrop d : bloodDrops) {
            d.age += dt;
            if (!d.settled) {
                d.vy -= gravity;
                d.vx *= drag;
                d.vz *= drag;
                d.x += d.vx * step;
                d.y += d.vy * step;
                d.z += d.vz * step;
                // land on the ground and settle into the puddle
                float ground = k_ground(d.x, d.y, d.z);
                if (d.y <= ground) {
                    d.y = ground;
                    if (Math.abs(d.vy) > 0.02) {
                        d.vy = -d.vy * 0.35f;
                        d.vx *= 0.6f;
                        d.vz *= 0.6f;
                    } else {
                        d.vy = 0;
                        d.settled = true;
                    }
                }
            }
            float t = d.age / d.life;
            float a = t < 0.7f ? 1f : 1f - (t - 0.7f) / 0.3f;
            if (a <= 0.01f) {
                continue;
            }
            int col = d.settled ? alpha(0xAA6B0000, a * 0.8f) : alpha(0xFF8A0000, a);
            if (d.settled) {
                // a flat puddle disc on the ground
                WorldFx.param(1f, d.age * 3f, 1f);
                WorldFx.ground(true, WorldFx.DISC, d.x, d.y + 0.01, d.z, 0.06f + 0.02f * d.age, 0f, col);
                WorldFx.resetParam();
            } else {
                WorldFx.param(1f, d.age * 5f, 1f);
                WorldFx.billboard(false, WorldFx.DROP, d.x, d.y, d.z, 0.05f, 0f, col);
                WorldFx.resetParam();
            }
        }
    }

    /** The ground top surface height under (x, y, z), scanning at most 16 blocks down with a mutable pos. */
    private float k_ground(double x, double y, double z) {
        if (mc.world == null) {
            return 0f;
        }
        int bx = (int) Math.floor(x);
        int bz = (int) Math.floor(z);
        int startY = (int) Math.floor(y + 0.5);
        int minY = Math.max(mc.world.getBottomY(), startY - 16);
        for (int by = startY; by >= minY; by--) {
            cursor.set(bx, by, bz);
            BlockState state = mc.world.getBlockState(cursor);
            if (state.isAir()) {
                continue;
            }
            VoxelShape shape = state.getCollisionShape(mc.world, cursor);
            if (!shape.isEmpty()) {
                return by + (float) shape.getMax(Direction.Axis.Y);
            }
        }
        return (float) minY;
    }

    @Override
    public void onDeath(LivingEntity entity, boolean ours) {
        if (!ours || entity == mc.player || targets.is("Players") && !(entity instanceof PlayerEntity)) {
            return;
        }
        Kill k = new Kill();
        k.x = entity.getX();
        k.y = entity.getY();
        k.z = entity.getZ();
        k.height = entity.getHeight();
        k.width = entity.getWidth();
        k.start = System.currentTimeMillis();
        k.seed = random.nextLong();
        k.mode = mode.get();
        k.entityId = entity.getId();
        kills.add(k);
        if (k.mode.equals("Sakura") || k.mode.equals("Cubes")) {
            hidden.put(entity.getId(), k.start + 5000L);
            breakApart(entity, k);
        }
        if (k.mode.equals("Harakiri")) {
            spawnBlood(k, entity);
        }
        int posed = switch (k.mode) {
            case "Harakiri" -> KillPoses.HARAKIRI;
            case "Hologram" -> KillPoses.HOLOGRAM;
            case "Crucify" -> KillPoses.CRUCIFY;
            default -> -1;
        };
        if (posed >= 0) {
            KillPoses.Body body = KillPoses.create(posed, entity, k.start);
            if (body != null) {
                // the acted-out body replaces the real one; a hologram leaves the body lying where it fell
                if (posed != KillPoses.HOLOGRAM) {
                    hidden.put(entity.getId(), k.start + (long) (KillPoses.DURATION[posed] * 1000f) + 200L);
                }
                if (bodies.size() >= 6) {
                    KillPoses.release(bodies.remove(0));
                }
                bodies.add(body);
            }
        }
        if (sound.isEnabled() && mc.world != null) {
            switch (k.mode) {
                case "Lightning" -> mc.world.playSoundClient(k.x, k.y, k.z, SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER,
                        SoundCategory.PLAYERS, 0.35f, 1.2f, false);
                case "Sakura" -> mc.world.playSoundClient(k.x, k.y, k.z, SoundEvents.BLOCK_CHERRY_LEAVES_BREAK,
                        SoundCategory.PLAYERS, 1.0f, 0.8f, false);
                case "Cubes" -> mc.world.playSoundClient(k.x, k.y, k.z, SoundEvents.BLOCK_GLASS_BREAK,
                        SoundCategory.PLAYERS, 0.8f, 0.8f, false);
                case "Harakiri" -> mc.world.playSoundClient(k.x, k.y, k.z, SoundEvents.ITEM_TRIDENT_RETURN,
                        SoundCategory.PLAYERS, 0.6f, 0.6f, false);
                case "Hologram" -> mc.world.playSoundClient(k.x, k.y, k.z, SoundEvents.BLOCK_BEACON_ACTIVATE,
                        SoundCategory.PLAYERS, 0.7f, 1.6f, false);
                case "Crucify" -> mc.world.playSoundClient(k.x, k.y, k.z, SoundEvents.BLOCK_WOOD_BREAK,
                        SoundCategory.PLAYERS, 1.2f, 0.5f, false);
                default -> mc.world.playSoundClient(k.x, k.y, k.z, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,
                        SoundCategory.PLAYERS, 1.0f, 0.7f, false);
            }
        }
    }

    // ------------------------------------------------------------------ the body as voxels

    /** Skin pixels (64x64 ARGB) of a player, read once from the GPU texture; null if not available. */
    static int[] skinPixels(Entity entity) {
        if (!(entity instanceof AbstractClientPlayerEntity player)) {
            return null;
        }
        TextureGuard guard = TextureGuard.save();
        ByteBuffer buf = null;
        try {
            Identifier id = player.getSkin().body().texturePath();
            AbstractTexture texture = mc.getTextureManager().getTexture(id);
            if (!(texture.getGlTexture() instanceof GlTexture gl) || gl.getWidth(0) != 64 || gl.getHeight(0) != 64) {
                return null;
            }
            buf = MemoryUtil.memCalloc(64 * 64 * 4);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, gl.getGlId());
            // a pixel-pack buffer left bound (the game reads frames back through one) would take the pixels and
            // leave ours empty; odd pack row settings would scramble them
            int packBuffer = glGetInteger(GL_PIXEL_PACK_BUFFER_BINDING);
            int rowLength = glGetInteger(GL_PACK_ROW_LENGTH);
            int skipRows = glGetInteger(GL_PACK_SKIP_ROWS);
            int skipPixels = glGetInteger(GL_PACK_SKIP_PIXELS);
            int alignment = glGetInteger(GL_PACK_ALIGNMENT);
            glBindBuffer(GL_PIXEL_PACK_BUFFER, 0);
            glPixelStorei(GL_PACK_ROW_LENGTH, 0);
            glPixelStorei(GL_PACK_SKIP_ROWS, 0);
            glPixelStorei(GL_PACK_SKIP_PIXELS, 0);
            glPixelStorei(GL_PACK_ALIGNMENT, 4);
            glGetTexImage(GL_TEXTURE_2D, 0, GL_RGBA, GL_UNSIGNED_BYTE, buf);
            glBindBuffer(GL_PIXEL_PACK_BUFFER, packBuffer);
            glPixelStorei(GL_PACK_ROW_LENGTH, rowLength);
            glPixelStorei(GL_PACK_SKIP_ROWS, skipRows);
            glPixelStorei(GL_PACK_SKIP_PIXELS, skipPixels);
            glPixelStorei(GL_PACK_ALIGNMENT, alignment);
            int[] out = new int[64 * 64];
            for (int i = 0; i < out.length; i++) {
                int r = buf.get(i * 4) & 0xFF;
                int g = buf.get(i * 4 + 1) & 0xFF;
                int b = buf.get(i * 4 + 2) & 0xFF;
                int a = buf.get(i * 4 + 3) & 0xFF;
                out[i] = (a << 24) | (r << 16) | (g << 8) | b;
            }
            return out;
        } catch (RuntimeException e) {
            return null;
        } finally {
            if (buf != null) {
                MemoryUtil.memFree(buf);
            }
            guard.restore();
        }
    }

    /** Average colour of a w x h rect of the skin (opaque pixels only); fallback if all transparent. */
    private static int skinRect(int[] skin, int u, int v, int w, int h, int fallback) {
        long r = 0;
        long g = 0;
        long b = 0;
        int n = 0;
        for (int y = v; y < v + h; y++) {
            for (int x = u; x < u + w; x++) {
                if (x < 0 || y < 0 || x >= 64 || y >= 64) {
                    continue;
                }
                int c = skin[y * 64 + x];
                if ((c >>> 24) < 128) {
                    continue;
                }
                r += (c >> 16) & 0xFF;
                g += (c >> 8) & 0xFF;
                b += c & 0xFF;
                n++;
            }
        }
        return n == 0 ? fallback : 0xFF000000 | (int) (r / n) << 16 | (int) (g / n) << 8 | (int) (b / n);
    }

    /**
     * A box part of the model (Minecraft's skin layout: origin u0, v0, size w x h x d in pixels) placed at (mx, my,
     * mz) in model pixels (feet at 0, +z forward). Emits one voxel per {@code step} pixels on its surface.
     */
    interface VoxelSink {
        void voxel(float mx, float my, float mz, int colour);
    }

    private record Voxel(float x, float y, float z, int colour) {
    }

    static void part(int[] skin, int u0, int v0, int w, int h, int d, float mx, float my, float mz, int step,
                             int fallback, VoxelSink sink) {
        int nx = Math.max(1, w / step);
        int ny = Math.max(1, h / step);
        int nz = Math.max(1, d / step);
        for (int j = 0; j < ny; j++) {
            for (int i = 0; i < nx; i++) {
                for (int k = 0; k < nz; k++) {
                    boolean surface = i == 0 || j == 0 || k == 0 || i == nx - 1 || j == ny - 1 || k == nz - 1;
                    if (!surface) {
                        continue;
                    }
                    int colour = fallback;
                    if (skin != null) {
                        // texture rows go down from the top of the part
                        int py = (ny - 1 - j) * step;
                        if (k == nz - 1) {
                            colour = skinRect(skin, u0 + d + i * step, v0 + d + py, step, step, fallback);
                        } else if (k == 0) {
                            colour = skinRect(skin, u0 + 2 * d + w + (nx - 1 - i) * step, v0 + d + py, step, step, fallback);
                        } else if (j == ny - 1) {
                            colour = skinRect(skin, u0 + d + i * step, v0 + k * step, step, step, fallback);
                        } else if (j == 0) {
                            colour = skinRect(skin, u0 + d + w + i * step, v0 + k * step, step, step, fallback);
                        } else if (i == 0) {
                            colour = skinRect(skin, u0 + k * step, v0 + d + py, step, step, fallback);
                        } else {
                            colour = skinRect(skin, u0 + d + w + (nz - 1 - k) * step, v0 + d + py, step, step, fallback);
                        }
                    }
                    sink.voxel(mx + (i + 0.5f) * step - w / 2f, my + (j + 0.5f) * step, mz + (k + 0.5f) * step - d / 2f,
                            colour);
                }
            }
        }
    }

    private void breakApart(LivingEntity entity, Kill k) {
        int[] skin = skinPixels(entity);
        boolean humanoid = entity instanceof PlayerEntity;
        float yawR = (float) Math.toRadians(entity.bodyYaw);
        float cos = (float) Math.cos(yawR);
        float sin = (float) Math.sin(yawR);
        double vx0 = entity.getX() - entity.lastX;
        double vy0 = entity.getY() - entity.lastY;
        double vz0 = entity.getZ() - entity.lastZ;
        boolean asCubes = k.mode.equals("Cubes");
        int step = asCubes ? cubeSize.getInt() : 2;
        float scale = k.height / 32f;
        List<Voxel> voxels = new ArrayList<>();
        VoxelSink sink = (mx, my, mz, colour) -> voxels.add(new Voxel(mx, my, mz, colour));
        if (humanoid) {
            part(skin, 0, 0, 8, 8, 8, 0, 24, 0, step, 0xFFC69C7B, sink);        // head
            part(skin, 16, 16, 8, 12, 4, 0, 12, 0, step, 0xFF2B8CA8, sink);     // body
            part(skin, 40, 16, 4, 12, 4, -6, 12, 0, step, 0xFFC69C7B, sink);    // right arm
            part(skin, 32, 48, 4, 12, 4, 6, 12, 0, step, 0xFFC69C7B, sink);     // left arm
            part(skin, 0, 16, 4, 12, 4, -2, 0, 0, step, 0xFF3B3F9E, sink);      // right leg
            part(skin, 16, 48, 4, 12, 4, 2, 0, 0, step, 0xFF3B3F9E, sink);      // left leg
        } else {
            // a mob: fill its box with cubes in the effect colours
            int w = Math.max(2, Math.round(k.width / scale));
            part(null, 0, 0, w, 32, w, 0, 0, 0, Math.max(step, 2), 0, sink);
        }
        Random r = new Random(k.seed);
        int idx = 0;
        int want = asCubes ? voxels.size() : leaves.getInt();
        for (int n = 0; n < want && !voxels.isEmpty(); n++) {
            Voxel v = asCubes ? voxels.get(n) : voxels.get(r.nextInt(voxels.size()));
            int colour = v.colour();
            if (colour == 0) {
                colour = gradient(idx++ / 40f);
            }
            // model space -> world: x to the side, z forward, turned by the body yaw
            double lx = v.x() * scale;
            double ly = v.y() * scale;
            double lz = v.z() * scale;
            double wx = k.x + lx * cos - lz * sin;
            double wz = k.z + lx * sin + lz * cos;
            double wy = k.y + ly;
            Piece p = new Piece();
            p.x = p.px = wx;
            p.y = p.py = wy;
            p.z = p.pz = wz;
            p.colour = colour;
            p.seed = r.nextFloat();
            if (asCubes) {
                if (cubes.size() >= MAX_CUBES) {
                    cubes.remove(0);
                }
                p.half = step * scale * 0.5f;
                // burst out from the chest
                double ox = wx - k.x;
                double oy = wy - (k.y + k.height * 0.55);
                double oz = wz - k.z;
                double ol = Math.sqrt(ox * ox + oy * oy + oz * oz) + 0.05;
                double push = 0.06 + r.nextDouble() * 0.08;
                p.vx = vx0 + ox / ol * push + (r.nextDouble() - 0.5) * 0.04;
                p.vy = vy0 * 0.5 + oy / ol * push * 0.6 + 0.12 + r.nextDouble() * 0.1;
                p.vz = vz0 + oz / ol * push + (r.nextDouble() - 0.5) * 0.04;
                p.yaw = p.pYaw = yawR;
                p.spinYaw = (r.nextFloat() - 0.5f) * 0.5f;
                p.spinPitch = (r.nextFloat() - 0.5f) * 0.6f;
                p.spinRoll = (r.nextFloat() - 0.5f) * 0.6f;
                p.life = cubeLife.getInt() * 20 + r.nextInt(30);
                cubes.add(p);
            } else {
                p.ox = wx;
                p.oy = wy;
                p.oz = wz;
                p.cx = k.x;
                p.cz = k.z;
                p.kill = k;
                p.startTime = r.nextFloat() * 0.35f + (1f - (float) (ly / k.height)) * 0.25f;
                p.half = 0.07f + r.nextFloat() * 0.05f;
                p.life = 0;
                petals.add(p);
            }
        }
    }

    // ------------------------------------------------------------------ physics (20 Hz)

    @Override
    public void onTick() {
        if (mc.world == null) {
            kills.clear();
            cubes.clear();
            petals.clear();
            bloodDrops.clear();
            bodies.clear();
            KillPoses.releaseAll();
            hidden.clear();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            kills.clear();
            cubes.clear();
            petals.clear();
            bloodDrops.clear();
            bodies.clear();
            KillPoses.releaseAll();
            hidden.clear();
            lastWorld = mc.world;
        }
        long now = System.currentTimeMillis();
        if (!holdBodies) {
            hidden.values().removeIf(until -> until < now);
        }
        if (cubes.isEmpty()) {
            return;
        }
        List<? extends PlayerEntity> players = mc.world.getPlayers();
        cubes.removeIf(p -> ++p.age > p.life);
        for (Piece p : cubes) {
            p.px = p.x;
            p.py = p.y;
            p.pz = p.z;
            p.pYaw = p.yaw;
            p.pPitch = p.pitch;
            p.pRoll = p.roll;
            if (kick.isEnabled()) {
                for (PlayerEntity pl : players) {
                    double dx = p.x - pl.getX();
                    double dz = p.z - pl.getZ();
                    double d2 = dx * dx + dz * dz;
                    double reach = pl.getWidth() * 0.5 + p.half + 0.05;
                    if (d2 < reach * reach && p.y > pl.getY() - 0.1 && p.y < pl.getY() + 0.7) {
                        double mvx = pl.getX() - pl.lastX;
                        double mvz = pl.getZ() - pl.lastZ;
                        double speed = Math.sqrt(mvx * mvx + mvz * mvz);
                        double d = Math.sqrt(d2) + 1e-3;
                        p.vx += mvx * 1.4 + dx / d * 0.06;
                        p.vz += mvz * 1.4 + dz / d * 0.06;
                        p.vy = Math.max(p.vy, 0.08 + speed * 0.9);
                        p.spinPitch += (float) (speed * 2.5 * (random.nextFloat() - 0.5));
                        p.spinRoll += (float) (speed * 2.5 * (random.nextFloat() - 0.5));
                        p.resting = false;
                    }
                }
            }
            if (p.resting) {
                continue;
            }
            p.vy -= 0.045;
            p.vx *= 0.985;
            p.vy *= 0.985;
            p.vz *= 0.985;
            // walls: bounce back when the next spot is inside a block
            if (solidAt(p.x + p.vx, p.y, p.z)) {
                p.vx *= -0.35;
            }
            if (solidAt(p.x, p.y, p.z + p.vz)) {
                p.vz *= -0.35;
            }
            p.x += p.vx;
            p.z += p.vz;
            double ny = p.y + p.vy;
            double floor = floorUnder(p.x, p.y + 0.3, p.z);
            if (ny - p.half <= floor) {
                ny = floor + p.half;
                if (Math.abs(p.vy) < 0.09) {
                    p.vy = 0;
                    p.vx *= 0.72;
                    p.vz *= 0.72;
                } else {
                    p.vy = -p.vy * 0.32;
                    p.vx *= 0.8;
                    p.vz *= 0.8;
                }
                p.spinYaw *= 0.7f;
                p.spinPitch *= 0.6f;
                p.spinRoll *= 0.6f;
                // lie down flat on a face
                p.pitch = settle(p.pitch);
                p.roll = settle(p.roll);
                if (p.vy == 0 && p.vx * p.vx + p.vz * p.vz < 1.0e-5) {
                    p.resting = true;
                }
            }
            p.y = ny;
            p.yaw += p.spinYaw;
            p.pitch += p.spinPitch;
            p.roll += p.spinRoll;
        }
    }

    private static float settle(float angle) {
        float q = (float) (Math.PI / 2);
        float target = Math.round(angle / q) * q;
        return angle + (target - angle) * 0.35f;
    }

    private boolean solidAt(double x, double y, double z) {
        int by = (int) Math.floor(y);
        cursor.set((int) Math.floor(x), by, (int) Math.floor(z));
        BlockState state = mc.world.getBlockState(cursor);
        if (state.isAir()) {
            return false;
        }
        VoxelShape shape = state.getCollisionShape(mc.world, cursor);
        if (shape.isEmpty()) {
            return false;
        }
        double ly = y - by;
        return ly >= shape.getMin(Direction.Axis.Y) && ly <= shape.getMax(Direction.Axis.Y);
    }

    /** Top of the collision under (x, y, z), searching 3 blocks down. */
    private double floorUnder(double x, double y, double z) {
        int bx = (int) Math.floor(x);
        int bz = (int) Math.floor(z);
        int startY = (int) Math.floor(y);
        for (int by = startY; by > startY - 4; by--) {
            cursor.set(bx, by, bz);
            BlockState state = mc.world.getBlockState(cursor);
            if (state.isAir()) {
                continue;
            }
            VoxelShape shape = state.getCollisionShape(mc.world, cursor);
            if (shape.isEmpty()) {
                continue;
            }
            double top = by + shape.getMax(Direction.Axis.Y);
            if (top <= y + 1e-3) {
                return top;
            }
        }
        return -1.0e9;
    }

    // ------------------------------------------------------------------ rendering

    @Override
    public boolean fxActive() {
        return super.fxActive() && (!kills.isEmpty() || !cubes.isEmpty() || !petals.isEmpty()
                || !bloodDrops.isEmpty() || !bodies.isEmpty());
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.currentTimeMillis();
        kills.removeIf(k -> {
            if (now - k.start > 4200) {
                k.expired = true;
                return true;
            }
            return false;
        });
        for (Kill k : kills) {
            float t = (now - k.start) / 1000f;
            switch (k.mode) {
                case "Souls" -> souls(k, t);
                case "Shockwave" -> shockwave(k, t);
                case "Sakura" -> {
                    if (t < 0.6f) {
                        ring(k, t / 0.6f, 1.6f, 0.6f, 0xFFFFB3CA);
                    }
                }
                case "Cubes" -> {
                    if (t < 0.35f) {
                        float q = t / 0.35f;
                        WorldFx.billboard(true, WorldFx.GLOW, k.x, k.y + k.height * 0.55, k.z, 2.6f * (0.5f + q), 0f,
                                alpha(0xFFFFFFFF, 0.5f * (1f - q)));
                    }
                }
                case "Lightning" -> lightning(k, t);
                default -> {
                }
            }
        }
        if (!cubes.isEmpty()) {
            drawCubes(tickDelta);
        }
        if (!petals.isEmpty()) {
            drawPetals(now);
        }
        float dt = lastFrame == 0L ? 0f : Math.min(0.1f, (now - lastFrame) / 1000f);
        lastFrame = now;
        if (!bloodDrops.isEmpty()) {
            drawBlood(dt, now);
        }
        if (!bodies.isEmpty()) {
            bodies.removeIf(b -> {
                if (KillPoses.render(this, b, now, dt)) {
                    return false;
                }
                KillPoses.release(b);
                return true;
            });
        }
    }

    private void drawCubes(float td) {
        WorldFx.opaque(true);
        for (Piece p : cubes) {
            double x = p.px + (p.x - p.px) * td;
            double y = p.py + (p.y - p.py) * td;
            double z = p.pz + (p.z - p.pz) * td;
            float left = p.life - p.age - td;
            float shrink = left < 25f ? Math.max(0f, left / 25f) : 1f;
            float pop = Math.min(1f, (p.age + td) / 3f);
            float half = p.half * Easing.outCubic(shrink) * (0.6f + 0.4f * pop);
            if (half <= 0.002f) {
                continue;
            }
            WorldFx.cube(x, y, z, half, p.pYaw + (p.yaw - p.pYaw) * td, p.pPitch + (p.pitch - p.pPitch) * td,
                    p.pRoll + (p.roll - p.pRoll) * td, p.colour, null);
        }
        WorldFx.opaque(false);
    }

    private void drawPetals(long now) {
        float time = WorldFx.time();
        petals.removeIf(p -> p.life > 0 && now > p.life);
        for (Piece p : petals) {
            Kill k = p.kill;
            if (k == null || k.expired) {
                p.life = 1;
                continue;
            }
            float t = (now - k.start) / 1000f - p.startTime;
            if (t < 0f) {
                // still part of the body: a leaf in the skin colour, barely moving
                WorldFx.param(1f, p.seed * 97f, 1f);
                WorldFx.billboard(false, WorldFx.OAK, p.ox, p.oy, p.oz, p.half * 2f, p.seed * 6f, p.colour);
                WorldFx.resetParam();
                continue;
            }
            float total = 3.2f;
            if (t > total) {
                p.life = 1;
                continue;
            }
            // whirlwind: the angle speeds up then slows, the radius and height grow
            double ox = p.ox - p.cx;
            double oz = p.oz - p.cz;
            double r0 = Math.sqrt(ox * ox + oz * oz);
            double a0 = Math.atan2(oz, ox);
            float u = t / total;
            double ang = a0 + (t * 3.2 - t * t * 0.35) * (0.8 + p.seed * 0.5);
            double rad = r0 + Easing.outCubic(Math.min(1f, t / 1.6f)) * (0.7 + p.seed * 0.9);
            double rise = Easing.inOutCubic(Math.min(1f, t / 2.4f)) * (1.4 + p.seed * 1.4);
            // late: drift off with the wind
            double drift = Math.max(0f, t - 1.8f);
            double x = p.cx + Math.cos(ang) * rad + drift * 0.9;
            double z = p.cz + Math.sin(ang) * rad + drift * 0.4;
            double y = p.oy + rise - drift * 0.15 + Math.sin(time * 2.0 + p.seed * 9.0) * 0.05;
            float turn = Math.min(1f, Math.max(0f, (t - 0.35f) / 0.7f));
            int pink = SAKURA[(int) (p.seed * 4.999f)];
            int colour = ColorUtil.lerp(p.colour, pink, Easing.inOutCubic(turn));
            float fade = u > 0.75f ? 1f - (u - 0.75f) / 0.25f : 1f;
            float flutter = Math.abs((float) Math.cos(time * (2.2f + p.seed * 2f) + p.seed * 7f));
            float size = p.half * 2f * (1f - 0.25f * turn);
            float rot = (float) ang + time * (0.8f + p.seed);
            // the leaf turns into a petal: cross-fade the two shapes
            if (turn < 1f) {
                WorldFx.param(1f, p.seed * 97f, 1f);
                WorldFx.billboard(false, WorldFx.OAK, x, y, z, size * (0.4f + 0.6f * flutter), size, rot,
                        alpha(colour, fade * (1f - turn)));
            }
            if (turn > 0f) {
                WorldFx.param(1f, p.seed * 53f, 1f);
                WorldFx.billboard(false, p.seed > 0.7f ? WorldFx.BLOSSOM : WorldFx.PETAL, x, y, z,
                        size * (0.4f + 0.6f * flutter), size, rot, alpha(colour, fade * turn));
            }
            WorldFx.resetParam();
            if (turn > 0.5f && p.seed > 0.6f) {
                WorldFx.billboard(true, WorldFx.GLOW, x, y, z, size * 3f, 0f, alpha(pink, 0.18f * fade));
            }
        }
    }

    private void lightning(Kill k, float t) {
        if (t > 1.3f) {
            return;
        }
        float a = t < 0.06f ? t / 0.06f : Math.max(0f, 1f - (t - 0.06f) / 0.8f);
        // two bolt shapes cross-fade, so the flicker is soft instead of a hard cut
        float f = t * 11f;
        int s0 = (int) Math.floor(f);
        float mix = f - s0;
        boltPass(k, s0, a * (1f - mix));
        boltPass(k, s0 + 1, a * mix);
        WorldFx.billboard(true, WorldFx.GLOW, k.x, k.y + 0.6, k.z, 7f * (1f + t), 0f, alpha(colorA(), a * 0.5f));
        if (t < 0.15f) {
            WorldFx.billboard(true, WorldFx.GLOW, k.x, k.y + 1.0, k.z, 14f, 0f, alpha(0xFFFFFFFF, 0.35f * (1f - t / 0.15f)));
        }
        ring(k, Math.min(1f, t / 0.7f), 3.5f, a, colorA());
        WorldFx.ground(true, WorldFx.LIGHT_POOL, k.x, k.y + 0.02, k.z, 3.2f, 0f, alpha(colorA(), 0.6f * a));
    }

    private void boltPass(Kill k, int shape, float a) {
        if (a <= 0.01f) {
            return;
        }
        Random r = new Random(k.seed + shape * 7919L);
        int n = 22;
        double top = k.y + 36;
        double x = k.x;
        double z = k.z;
        for (int i = 0; i < n; i++) {
            double f = i / (double) (n - 1);
            bolt[i * 3] = x;
            bolt[i * 3 + 1] = top + (k.y + k.height * 0.5 - top) * f;
            bolt[i * 3 + 2] = z;
            if (i < n - 1) {
                x += (r.nextDouble() - 0.5) * 1.5 * (1 - f * 0.85);
                z += (r.nextDouble() - 0.5) * 1.5 * (1 - f * 0.85);
            }
        }
        bolt[(n - 1) * 3] = k.x;
        bolt[(n - 1) * 3 + 2] = k.z;
        final float alpha = a;
        WorldFx.ribbon(true, WorldFx.STRIP, bolt, n, 1.6f, q -> alpha(gradient(q), alpha * 0.25f));
        WorldFx.ribbon(true, WorldFx.BEAM, bolt, n, 0.55f, q -> alpha(gradient(q), alpha * 0.6f));
        WorldFx.ribbon(true, WorldFx.BEAM, bolt, n, 0.14f, q -> alpha(0xFFFFFFFF, alpha));
        // two branches forking off the upper half
        for (int b = 0; b < 2; b++) {
            int from = 4 + r.nextInt(8);
            double bx = bolt[from * 3];
            double by = bolt[from * 3 + 1];
            double bz = bolt[from * 3 + 2];
            double dirX = (r.nextDouble() - 0.5) * 2;
            double dirZ = (r.nextDouble() - 0.5) * 2;
            int m = 8;
            for (int i = 0; i < m; i++) {
                branch[i * 3] = bx;
                branch[i * 3 + 1] = by;
                branch[i * 3 + 2] = bz;
                bx += dirX * 0.6 + (r.nextDouble() - 0.5) * 0.7;
                by -= 0.7 + r.nextDouble() * 0.6;
                bz += dirZ * 0.6 + (r.nextDouble() - 0.5) * 0.7;
            }
            WorldFx.ribbon(true, WorldFx.BEAM, branch, m, 0.3f, q -> alpha(gradient(q), alpha * 0.5f * (1f - q)));
            WorldFx.ribbon(true, WorldFx.BEAM, branch, m, 0.07f, q -> alpha(0xFFFFFFFF, alpha * 0.8f * (1f - q)));
        }
    }

    private void souls(Kill k, float t) {
        Random r = new Random(k.seed);
        for (int i = 0; i < 7; i++) {
            float delay = r.nextFloat() * 0.5f;
            double ang = r.nextDouble() * Math.PI * 2;
            double rad = 0.3 + r.nextDouble() * 0.4;
            float q = (t - delay) / 2.4f;
            if (q <= 0f || q >= 1f) {
                continue;
            }
            float a = q < 0.12f ? q / 0.12f : 1f - (q - 0.12f) / 0.88f;
            int c = gradient(i / 7f);
            // trail: the same path a little back in time
            int tn = 12;
            for (int j = 0; j < tn; j++) {
                float qq = Math.max(0f, q - j * 0.012f);
                soulPos(k, ang, rad, qq, trail, j);
            }
            final float fa = a;
            WorldFx.ribbon(true, WorldFx.STRIP, trail, tn, 0.22f, p -> alpha(c, fa * 0.5f * (1f - p)));
            double px = trail[0];
            double py = trail[1];
            double pz = trail[2];
            // a rising spirit: a soft glow with a bright teardrop core and a tail, not a flat ghost
            WorldFx.billboard(true, WorldFx.GLOW, px, py, pz, 1.1f, 0f, alpha(c, a * 0.4f));
            WorldFx.param(1f, i * 1.7f, 1f);
            WorldFx.billboard(false, WorldFx.ORB, px, py, pz, 0.28f, 0f,
                    alpha(ColorUtil.lerp(c, 0xFFFFFFFF, 0.5f), a));
            WorldFx.billboard(true, WorldFx.SPARK, px, py - 0.12f, pz, 0.1f, 0f, alpha(c, a * 0.6f));
            WorldFx.resetParam();
        }
        if (t < 1f) {
            ring(k, t, 2.2f, 1f - t, colorA());
        }
    }

    private void soulPos(Kill k, double ang, double rad, float q, double[] out, int index) {
        double spin = ang + q * 5.0;
        out[index * 3] = k.x + Math.cos(spin) * rad * (1 + q * 1.3);
        out[index * 3 + 1] = k.y + k.height * 0.4 + Easing.outCubic(q) * 4.5;
        out[index * 3 + 2] = k.z + Math.sin(spin) * rad * (1 + q * 1.3);
    }

    private void shockwave(Kill k, float t) {
        if (t > 1.6f) {
            return;
        }
        float q = Math.min(1f, t / 1.1f);
        float e = Easing.outCubic(q);
        float r = 0.4f + 4.6f * e;
        float fade = 1f - q;
        // bent air: a liquid-glass ring running outward
        float half = r + 0.6f;
        WorldFx.refract(true);
        WorldFx.param(Math.min(0.95f, r / half), 0.09f, 1.4f * fade);
        WorldFx.ground(false, WorldFx.LENS_RING, k.x, k.y + 0.02, k.z, half * 2f, 0f, alpha(0xFFFFFFFF, fade));
        WorldFx.resetParam();
        WorldFx.refract(false);
        ring(k, q, 5f, 1f - q, colorA());
        float q2 = Math.max(0f, (t - 0.2f) / 1.2f);
        if (q2 > 0f && q2 < 1f) {
            ring(k, q2, 4f, 1f - q2, colorB());
        }
        float cq = Math.min(1f, t / 0.9f);
        float ca = 1f - cq;
        float cr = 0.4f + 0.6f * Easing.outCubic(cq);
        float phase = t * 0.3f;
        WorldFx.band(true, WorldFx.SOLID, k.x, k.y, k.z, cr, k.y + 3.5 * Easing.outCubic(cq), cr * 0.6f, 48,
                p -> alpha(gradient(p + phase), ca * 0.55f), p -> alpha(gradient(p + phase), 0f));
    }

    private void ring(Kill k, float q, float size, float a, int colour) {
        float e = Easing.outCubic(q);
        float r = size * e;
        float w = 0.08f + 0.15f * e;
        float fade = Math.max(0f, a) * (1f - q);
        WorldFx.band(true, WorldFx.STRIP, k.x, k.y + 0.03, k.z, Math.max(0f, r - w), k.y + 0.03, r + w, 72,
                p -> alpha(colour == colorA() ? gradient(p) : colour, fade), p -> alpha(colour == colorA() ? gradient(p) : colour, fade));
        WorldFx.band(true, WorldFx.STRIP, k.x, k.y + 0.03, k.z, Math.max(0f, r - w * 3f), k.y + 0.03, r + w * 3f, 72,
                p -> alpha(colour, fade * 0.25f), p -> alpha(colour, fade * 0.25f));
    }
}
