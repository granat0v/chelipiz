package zombie.client.render.fx;

import net.minecraft.client.texture.GlTexture;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.Heightmap;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.module.impl.Optimazer;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;

import java.nio.FloatBuffer;
import java.util.List;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Dense, GPU-instanced 3D Tokyo Ghoul spider lily ({@code Lycoris radiata}) meadow pass.
 * <p>
 * Three world-snapped LOD tiers (Hero foreground + Mid field + lightweight Far horizon) draw up to
 * ~15k 3D stems, recurved ruffled ribbon petals, soaring whisker stamens, anthers and basal leaves
 * via indexed {@code glDrawElementsInstanced} (EBO vertex reuse). CPU-side camera view-cone,
 * annulus, density and heightmap culling upload only visible instances (zero wasted off-screen
 * vertex shader launches) with a zero-work cache when the camera is stationary. A scrolling
 * 128×128 heightmap locks plants to block/slab tops out to ~56 m while a scrolling 64×64
 * spring-damper wake trail parts flowers away from the player's feet and bleeds vivid crimson.
 */
public final class BloodFlowersPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/BloodFlowers");

    private static final int TIER_HERO = 0;
    private static final int TIER_MID = 1;
    private static final int TIER_FAR = 2;
    private static final int TIER_HORIZON = 3;

    private static final int HEIGHT_RES = 128;            // 128x128 blocks @ 1.0m (±64m radius)
    private static final float HEIGHT_SIZE = 128f;
    private static final int HORIZON_RES = 72;            // 72x72 cells @ 4m = 288x288m (±144m radius, O(1) Heightmap!)
    private static final int HORIZON_CELL = 4;
    private static final int TRAIL_RES = 64;              // 32x32 blocks @ 0.5m
    private static final float TRAIL_CELL = 0.5f;
    private static final float TRAIL_SIZE = TRAIL_RES * TRAIL_CELL;
    private static final float INVALID_Y = -1000f;

    private static final GlStateBackup STATE = new GlStateBackup();
    private static final FloatBuffer MAT_BUF = BufferUtils.createFloatBuffer(16);

    // Heightmap state (world block coords)
    private static final float[] heightData = new float[HEIGHT_RES * HEIGHT_RES];
    private static final FloatBuffer heightBuf = BufferUtils.createFloatBuffer(HEIGHT_RES * HEIGHT_RES);
    private static int heightOriginX = Integer.MIN_VALUE;
    private static int heightOriginZ = Integer.MIN_VALUE;
    private static int heightGen;
    private static boolean heightDirty;

    // Coarse O(1) horizon heightmap (CPU-only, feeds TIER_HORIZON tufts out to ~136 m)
    private static final float[] horizonData = new float[HORIZON_RES * HORIZON_RES];
    private static int horizonOriginX = Integer.MIN_VALUE;
    private static int horizonOriginZ = Integer.MIN_VALUE;
    private static int horizonGen;

    // Spring-damper wake trail (R=pushX, G=pushZ, B=bloom, A=excite)
    // Driven smoothly per render frame against a soft target field so flowers never snap at 20 Hz or fight the spring.
    private static final float[] trailTexel = new float[TRAIL_RES * TRAIL_RES * 4];
    private static final float[] targetX = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] targetZ = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] velX = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] velZ = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] tmpTexel = new float[TRAIL_RES * TRAIL_RES * 4];
    private static final float[] tmpVelX = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] tmpVelZ = new float[TRAIL_RES * TRAIL_RES];
    private static final FloatBuffer trailBuf = BufferUtils.createFloatBuffer(TRAIL_RES * TRAIL_RES * 4);
    private static int trailOriginCellX = Integer.MIN_VALUE;
    private static int trailOriginCellZ = Integer.MIN_VALUE;
    private static boolean trailDirty;
    private static long lastTrailFrameNs;
    private static float smoothWindStr = 0.35f;
    private static float smoothWindDirX = 0.86f;
    private static float smoothWindDirZ = 0.51f;
    private static double lastPetalX;
    private static double lastPetalZ;
    private static boolean hasPetalAnchor;

    private static ClientWorld lastWorld;
    private static float smoothedGroundY = 64f;
    private static boolean hasGroundY;

    // GL objects
    private static ShaderProgram program;
    private static int framebuffer;
    private static int heightTex;
    private static int trailTex;
    private static int dummyTex;
    private static int validatedColorId;
    private static int validatedDepthId;
    private static int depthAttachmentPoint = GL_DEPTH_ATTACHMENT;

    private static Mesh heroMesh;
    private static Mesh midMesh;
    private static Mesh farMesh;
    private static Mesh horizonMesh;
    private static boolean builtLowPower;

    private static boolean broken;
    private static int failures;
    private static long retryAt;
    private static boolean loggedFirstDraw;

    private BloodFlowersPass() {
    }

    private static final class Mesh {
        int vao;
        int vbo;
        int ebo;
        int instVbo;
        int vertexCount;
        int indexCount;
        int tier;
        int maxInstances;
        int visibleInstances;
        float spacing;
        float ringRadius;
        float innerCut;
        float[] cullData;
        FloatBuffer cullBuf;

        // Per-mesh culling cache (skips CPU scan + glBufferSubData when stationary)
        float lastCamX = Float.NaN;
        float lastCamZ = Float.NaN;
        float lastFwdX = Float.NaN;
        float lastFwdZ = Float.NaN;
        float lastCullCos = Float.NaN;
        float lastDensity = Float.NaN;
        int lastHeightGen = -1;

        void dispose() {
            if (vao != 0) glDeleteVertexArrays(vao);
            if (vbo != 0) glDeleteBuffers(vbo);
            if (ebo != 0) glDeleteBuffers(ebo);
            if (instVbo != 0) glDeleteBuffers(instVbo);
            vao = vbo = ebo = instVbo = 0;
        }
    }

    public static void clear() {
        heightOriginX = Integer.MIN_VALUE;
        heightOriginZ = Integer.MIN_VALUE;
        horizonOriginX = Integer.MIN_VALUE;
        horizonOriginZ = Integer.MIN_VALUE;
        trailOriginCellX = Integer.MIN_VALUE;
        trailOriginCellZ = Integer.MIN_VALUE;
        lastTrailFrameNs = 0L;
        hasGroundY = false;
        hasPetalAnchor = false;
        lastWorld = null;
        java.util.Arrays.fill(heightData, INVALID_Y);
        java.util.Arrays.fill(horizonData, INVALID_Y);
        java.util.Arrays.fill(trailTexel, 0f);
        java.util.Arrays.fill(targetX, 0f);
        java.util.Arrays.fill(targetZ, 0f);
        java.util.Arrays.fill(velX, 0f);
        java.util.Arrays.fill(velZ, 0f);
        heightDirty = true;
        trailDirty = true;
    }

    /** Texture ID of the 64×64 spring/bloom trail texture (or a 1×1 black dummy when inactive). */
    public static int trailTexture() {
        if (trailTex != 0) return trailTex;
        ensureDummyTex();
        return dummyTex;
    }

    public static float trailOriginX() {
        return trailOriginCellX == Integer.MIN_VALUE ? 0f : trailOriginCellX * TRAIL_CELL;
    }

    public static float trailOriginZ() {
        return trailOriginCellZ == Integer.MIN_VALUE ? 0f : trailOriginCellZ * TRAIL_CELL;
    }

    public static float trailInvSize() {
        return 1f / TRAIL_SIZE;
    }

    private static void ensureDummyTex() {
        if (dummyTex != 0) return;
        dummyTex = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, dummyTex);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        FloatBuffer zero = BufferUtils.createFloatBuffer(4);
        zero.put(0f).put(0f).put(0f).put(0f).flip();
        glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA16F, 1, 1, 0, GL_RGBA, GL_FLOAT, zero);
    }

    public static void tick(MinecraftClient mc, Ambience amb) {
        if (mc.world == null || mc.player == null || !amb.bloodFlowersActive()) {
            if (lastWorld != null) {
                clear();
            }
            return;
        }
        if (mc.world != lastWorld) {
            clear();
            lastWorld = mc.world;
        }

        double px = mc.player.getX();
        double py = mc.player.getY();
        double pz = mc.player.getZ();
        if (!hasGroundY) {
            smoothedGroundY = (float) py;
            hasGroundY = true;
        } else {
            smoothedGroundY += ((float) py - smoothedGroundY) * 0.25f;
        }

        int cx = (int) Math.floor(px);
        int cz = (int) Math.floor(pz);
        updateHeightmap(mc.world, cx, cz, py);
        updateHorizonHeightmap(mc.world, cx, cz);

        // Subtle drifting crimson petals rising from the player's blooming wake (kept on game tick)
        if (amb.bloodPetalsActive()) {
            if (!hasPetalAnchor) {
                lastPetalX = px;
                lastPetalZ = pz;
                hasPetalAnchor = true;
            } else {
                double moved = Math.hypot(px - lastPetalX, pz - lastPetalZ);
                if (moved > 0.35) {
                    lastPetalX = px;
                    lastPetalZ = pz;
                    amb.spawnBloodPetal(px, py + 0.38, pz, mc.player.isSprinting());
                }
            }
        }
    }

    private static void updateHeightmap(ClientWorld world, int centerX, int centerZ, double playerY) {
        int newOx = centerX - HEIGHT_RES / 2;
        int newOz = centerZ - HEIGHT_RES / 2;
        if (heightOriginX == Integer.MIN_VALUE
                || Math.abs(newOx - heightOriginX) >= HEIGHT_RES
                || Math.abs(newOz - heightOriginZ) >= HEIGHT_RES) {
            heightOriginX = newOx;
            heightOriginZ = newOz;
            for (int iz = 0; iz < HEIGHT_RES; iz++) {
                for (int ix = 0; ix < HEIGHT_RES; ix++) {
                    heightData[iz * HEIGHT_RES + ix] = sampleColumnY(world, newOx + ix, newOz + iz, playerY);
                }
            }
            heightDirty = true;
            heightGen++;
            return;
        }

        int dx = newOx - heightOriginX;
        int dz = newOz - heightOriginZ;
        if (dx == 0 && dz == 0) {
            return;
        }

        // Shift cached heights cleanly so only newly entered rows/columns pay getBlockState cost
        for (int z = 0; z < HEIGHT_RES; z++) {
            int dstZ = dz >= 0 ? z : (HEIGHT_RES - 1 - z);
            int srcZ = dstZ + dz;
            for (int x = 0; x < HEIGHT_RES; x++) {
                int dstX = dx >= 0 ? x : (HEIGHT_RES - 1 - x);
                int srcX = dstX + dx;
                int dstIdx = dstZ * HEIGHT_RES + dstX;
                if (srcX >= 0 && srcX < HEIGHT_RES && srcZ >= 0 && srcZ < HEIGHT_RES) {
                    heightData[dstIdx] = heightData[srcZ * HEIGHT_RES + srcX];
                } else {
                    heightData[dstIdx] = sampleColumnY(world, newOx + dstX, newOz + dstZ, playerY);
                }
            }
        }
        heightOriginX = newOx;
        heightOriginZ = newOz;
        heightDirty = true;
        heightGen++;
    }

    private static final BlockPos.Mutable MUT = new BlockPos.Mutable();

    private static void updateHorizonHeightmap(ClientWorld world, int centerX, int centerZ) {
        int snapX = Math.floorDiv(centerX, HORIZON_CELL) * HORIZON_CELL;
        int snapZ = Math.floorDiv(centerZ, HORIZON_CELL) * HORIZON_CELL;
        int newOx = snapX - (HORIZON_RES / 2) * HORIZON_CELL;
        int newOz = snapZ - (HORIZON_RES / 2) * HORIZON_CELL;
        if (horizonOriginX == Integer.MIN_VALUE
                || Math.abs(newOx - horizonOriginX) >= HORIZON_RES * HORIZON_CELL
                || Math.abs(newOz - horizonOriginZ) >= HORIZON_RES * HORIZON_CELL) {
            horizonOriginX = newOx;
            horizonOriginZ = newOz;
            for (int iz = 0; iz < HORIZON_RES; iz++) {
                int bz = newOz + iz * HORIZON_CELL + HORIZON_CELL / 2;
                for (int ix = 0; ix < HORIZON_RES; ix++) {
                    horizonData[iz * HORIZON_RES + ix] = sampleHorizonY(world, newOx + ix * HORIZON_CELL + HORIZON_CELL / 2, bz);
                }
            }
            horizonGen++;
            return;
        }
        int dx = (newOx - horizonOriginX) / HORIZON_CELL;
        int dz = (newOz - horizonOriginZ) / HORIZON_CELL;
        if (dx == 0 && dz == 0) return;

        for (int z = 0; z < HORIZON_RES; z++) {
            int dstZ = dz >= 0 ? z : (HORIZON_RES - 1 - z);
            int srcZ = dstZ + dz;
            int bz = newOz + dstZ * HORIZON_CELL + HORIZON_CELL / 2;
            for (int x = 0; x < HORIZON_RES; x++) {
                int dstX = dx >= 0 ? x : (HORIZON_RES - 1 - x);
                int srcX = dstX + dx;
                int dstIdx = dstZ * HORIZON_RES + dstX;
                if (srcX >= 0 && srcX < HORIZON_RES && srcZ >= 0 && srcZ < HORIZON_RES) {
                    horizonData[dstIdx] = horizonData[srcZ * HORIZON_RES + srcX];
                } else {
                    horizonData[dstIdx] = sampleHorizonY(world, newOx + dstX * HORIZON_CELL + HORIZON_CELL / 2, bz);
                }
            }
        }
        horizonOriginX = newOx;
        horizonOriginZ = newOz;
        horizonGen++;
    }

    private static float sampleHorizonY(ClientWorld world, int bx, int bz) {
        if (!world.isChunkLoaded(bx >> 4, bz >> 4)) {
            return INVALID_Y;
        }
        int surfY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, bx, bz);
        if (surfY <= world.getBottomY()) {
            return INVALID_Y;
        }
        MUT.set(bx, surfY - 1, bz);
        BlockState bs = world.getBlockState(MUT);
        if (!bs.getFluidState().isEmpty() || bs.isIn(net.minecraft.registry.tag.BlockTags.LEAVES)) {
            return INVALID_Y;
        }
        return (float) surfY;
    }

    private static float sampleColumnY(ClientWorld world, int bx, int bz, double refY) {
        if (!world.isChunkLoaded(bx >> 4, bz >> 4)) {
            return INVALID_Y;
        }
        int baseY = (int) Math.floor(refY);
        // Check around player's elevation first (handles caves/platforms cleanly), fallback to world surface
        int topY = Math.min(world.getTopYInclusive(), baseY + 12);
        int botY = Math.max(world.getBottomY(), baseY - 14);
        int surfY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, bx, bz);
        if (surfY >= botY && surfY <= topY + 2) {
            topY = Math.min(world.getTopYInclusive(), Math.max(surfY + 1, baseY + 8));
        }

        for (int y = topY; y >= botY; y--) {
            MUT.set(bx, y, bz);
            BlockState bs = world.getBlockState(MUT);
            if (!bs.getFluidState().isEmpty()) {
                return INVALID_Y; // never plant inside water or lava
            }
            if (bs.isAir()) {
                continue;
            }
            VoxelShape shape = bs.getCollisionShape(world, MUT);
            if (shape.isEmpty()) {
                continue; // skip grass/flowers/carpets/sugar cane — anchor onto solid earth beneath
            }
            double maxY = shape.getMax(Direction.Axis.Y);
            if (maxY < 0.1) {
                continue;
            }
            // Reject steep/roofed ceilings by ensuring air/non-solid headroom above
            MUT.set(bx, y + 1, bz);
            BlockState above = world.getBlockState(MUT);
            if (!above.getFluidState().isEmpty()) {
                return INVALID_Y;
            }
            VoxelShape aboveShape = above.getCollisionShape(world, MUT);
            if (!aboveShape.isEmpty() && aboveShape.getMax(Direction.Axis.Y) > 0.45) {
                continue;
            }
            // Skip glass / ice / leaves if desired? Actually allow snow layers, grass, dirt, stone, sand, planks!
            if (bs.isIn(net.minecraft.registry.tag.BlockTags.LEAVES)) {
                continue;
            }
            return (float) (y + maxY);
        }
        return INVALID_Y;
    }

    private static void updateTrail(MinecraftClient mc, Ambience amb, double px, double py, double pz,
                                    float tickDelta, float dt) {
        int newOx = (int) Math.floor(px / TRAIL_CELL) - TRAIL_RES / 2;
        int newOz = (int) Math.floor(pz / TRAIL_CELL) - TRAIL_RES / 2;
        boolean changed = false;
        if (trailOriginCellX == Integer.MIN_VALUE
                || Math.abs(newOx - trailOriginCellX) >= TRAIL_RES
                || Math.abs(newOz - trailOriginCellZ) >= TRAIL_RES) {
            trailOriginCellX = newOx;
            trailOriginCellZ = newOz;
            java.util.Arrays.fill(trailTexel, 0f);
            java.util.Arrays.fill(velX, 0f);
            java.util.Arrays.fill(velZ, 0f);
            changed = true;
        } else if (newOx != trailOriginCellX || newOz != trailOriginCellZ) {
            int dx = newOx - trailOriginCellX;
            int dz = newOz - trailOriginCellZ;
            java.util.Arrays.fill(tmpTexel, 0f);
            java.util.Arrays.fill(tmpVelX, 0f);
            java.util.Arrays.fill(tmpVelZ, 0f);
            for (int z = 0; z < TRAIL_RES; z++) {
                int sz = z + dz;
                if (sz < 0 || sz >= TRAIL_RES) continue;
                for (int x = 0; x < TRAIL_RES; x++) {
                    int sx = x + dx;
                    if (sx < 0 || sx >= TRAIL_RES) continue;
                    int si = sz * TRAIL_RES + sx;
                    int di = z * TRAIL_RES + x;
                    tmpTexel[di * 4] = trailTexel[si * 4];
                    tmpTexel[di * 4 + 1] = trailTexel[si * 4 + 1];
                    tmpTexel[di * 4 + 2] = trailTexel[si * 4 + 2];
                    tmpTexel[di * 4 + 3] = trailTexel[si * 4 + 3];
                    tmpVelX[di] = velX[si];
                    tmpVelZ[di] = velZ[si];
                }
            }
            System.arraycopy(tmpTexel, 0, trailTexel, 0, trailTexel.length);
            System.arraycopy(tmpVelX, 0, velX, 0, velX.length);
            System.arraycopy(tmpVelZ, 0, velZ, 0, velZ.length);
            trailOriginCellX = newOx;
            trailOriginCellZ = newOz;
            changed = true;
        }

        // 1) Build clean per-frame soft target displacement field (no position overwrite fighting the spring!)
        java.util.Arrays.fill(targetX, 0f);
        java.util.Arrays.fill(targetZ, 0f);

        float bloomR = amb.bloodBloomRadius();
        float pushR = Math.max(1.35f, Math.min(2.35f, bloomR * 0.78f));
        double pvx = mc.player.getVelocity().x;
        double pvz = mc.player.getVelocity().z;
        float speed = (float) Math.hypot(pvx, pvz);
        float movingBoost = Math.min(1.25f, 0.76f + speed * 2.2f);
        float fwdX = speed > 0.02f ? (float) (pvx / speed) : 0f;
        float fwdZ = speed > 0.02f ? (float) (pvz / speed) : 0f;
        float fwdBias = Math.min(0.45f, speed * 1.4f);
        if (stampEntity(px, pz, fwdX, fwdZ, fwdBias, pushR, bloomR, movingBoost, dt, true)) {
            changed = true;
        }

        // Nearby living entities also gently part and bloom lilies they walk through
        Box area = new Box(px - 10, py - 3, pz - 10, px + 10, py + 3, pz + 10);
        List<Entity> ents = mc.world.getOtherEntities(mc.player, area,
                e -> e instanceof LivingEntity && !e.isSpectator() && e.isAlive());
        int count = 0;
        for (Entity e : ents) {
            if (++count > 10) break;
            double ex = e.lastX + (e.getX() - e.lastX) * tickDelta;
            double ez = e.lastZ + (e.getZ() - e.lastZ) * tickDelta;
            float er = Math.max(0.95f, e.getWidth() * 1.55f);
            float eBloom = er * 1.40f;
            float evx = (float) e.getVelocity().x;
            float evz = (float) e.getVelocity().z;
            float es = (float) Math.hypot(evx, evz);
            float eFx = es > 0.02f ? evx / es : 0f;
            float eFz = es > 0.02f ? evz / es : 0f;
            if (stampEntity(ex, ez, eFx, eFz, Math.min(0.35f, es * 1.1f), er, eBloom,
                    0.62f + Math.min(0.55f, es * 1.9f), dt, false)) {
                changed = true;
            }
        }

        // 2) Critically-damped semi-implicit Euler spring (sub-stepped for unconditional stability at any FPS).
        // stiffness = 10.5, damping = 6.2 => zeta ≈ 0.96: silky parting, graceful upright return, zero jitter/shake.
        int subSteps = dt > 0.025f ? 2 : 1;
        float h = dt / subSteps;
        float stiffness = 10.5f;
        float damping = 6.2f;
        float bloomDecay = dt / Math.max(6f, amb.bloodFadeSeconds());
        float exciteDecay = dt * 0.95f;

        int n = TRAIL_RES * TRAIL_RES;
        for (int i = 0; i < n; i++) {
            int o = i * 4;
            float rx = trailTexel[o];
            float rz = trailTexel[o + 1];
            float tx = targetX[i];
            float tz = targetZ[i];
            float vx = velX[i];
            float vz = velZ[i];
            if (Math.abs(rx) > 0.0004f || Math.abs(rz) > 0.0004f
                    || Math.abs(tx) > 0.0004f || Math.abs(tz) > 0.0004f
                    || Math.abs(vx) > 0.0004f || Math.abs(vz) > 0.0004f) {
                for (int s = 0; s < subSteps; s++) {
                    float ax = stiffness * (tx - rx) - damping * vx;
                    float az = stiffness * (tz - rz) - damping * vz;
                    vx += ax * h;
                    vz += az * h;
                    rx += vx * h;
                    rz += vz * h;
                }
                // Soft radial cap so bent stems never kink hard
                float mag2 = rx * rx + rz * rz;
                if (mag2 > 0.7225f) {
                    float inv = 0.85f / (float) Math.sqrt(mag2);
                    rx *= inv;
                    rz *= inv;
                    vx *= 0.6f;
                    vz *= 0.6f;
                }
                if (Math.abs(rx) < 0.0006f && Math.abs(rz) < 0.0006f
                        && Math.abs(tx) < 0.0006f && Math.abs(tz) < 0.0006f
                        && Math.abs(vx) < 0.003f && Math.abs(vz) < 0.003f) {
                    rx = rz = vx = vz = 0f;
                }
                if (Math.abs(rx - trailTexel[o]) > 1e-4f || Math.abs(rz - trailTexel[o + 1]) > 1e-4f) {
                    changed = true;
                }
                trailTexel[o] = rx;
                trailTexel[o + 1] = rz;
                velX[i] = vx;
                velZ[i] = vz;
            }
            float bl = trailTexel[o + 2];
            if (bl > 0f) {
                float nbl = Math.max(0f, bl - bloomDecay);
                if (Math.abs(nbl - bl) > 1e-4f) changed = true;
                trailTexel[o + 2] = nbl;
            }
            float ex = trailTexel[o + 3];
            if (ex > 0f) {
                float nex = Math.max(0f, ex - exciteDecay);
                if (Math.abs(nex - ex) > 1e-4f) changed = true;
                trailTexel[o + 3] = nex;
            }
        }

        if (changed) {
            trailDirty = true;
        }
    }

    private static boolean stampEntity(double ex, double ez, float fwdX, float fwdZ, float fwdBias,
                                       float pushR, float bloomR, float strength, float dt, boolean isPlayer) {
        float maxR = Math.max(pushR, bloomR);
        float ox = trailOriginCellX * TRAIL_CELL;
        float oz = trailOriginCellZ * TRAIL_CELL;
        int minX = Math.max(0, (int) Math.floor((ex - maxR - ox) / TRAIL_CELL));
        int maxX = Math.min(TRAIL_RES - 1, (int) Math.ceil((ex + maxR - ox) / TRAIL_CELL));
        int minZ = Math.max(0, (int) Math.floor((ez - maxR - oz) / TRAIL_CELL));
        int maxZ = Math.min(TRAIL_RES - 1, (int) Math.ceil((ez + maxR - oz) / TRAIL_CELL));

        boolean mutated = false;
        float bloomRate = dt * (isPlayer ? 2.6f : 1.8f) * strength;
        for (int z = minZ; z <= maxZ; z++) {
            float wz = oz + (z + 0.5f) * TRAIL_CELL;
            float dz = wz - (float) ez;
            for (int x = minX; x <= maxX; x++) {
                float wx = ox + (x + 0.5f) * TRAIL_CELL;
                float dx = wx - (float) ex;
                float dist = (float) Math.hypot(dx, dz);
                if (dist > maxR) continue;
                int idx = z * TRAIL_RES + x;
                int o = idx * 4;

                if (dist < bloomR) {
                    float f = 1f - dist / bloomR;
                    float soft = f * f * (3f - 2f * f);
                    float prevB = trailTexel[o + 2];
                    float nextB = Math.max(prevB, Math.min(1f, prevB + soft * bloomRate));
                    if (Math.abs(nextB - prevB) > 1e-4f) mutated = true;
                    trailTexel[o + 2] = nextB;
                }
                if (dist < pushR && dist > 0.02f) {
                    float f = 1f - dist / pushR;
                    // Smooth cubic falloff so stems start bowing gently at the outer ring without a sharp edge
                    float fall = f * f * (3f - 2f * f);
                    float nx = dx / dist;
                    float nz = dz / dist;
                    // Combine radial leg parting with a gentle forward bow in the direction of movement
                    float pxDir = nx + fwdX * fwdBias;
                    float pzDir = nz + fwdZ * fwdBias;
                    float dLen = (float) Math.hypot(pxDir, pzDir);
                    if (dLen > 0.001f) {
                        pxDir /= dLen;
                        pzDir /= dLen;
                    }
                    float pushAmt = fall * 0.54f * strength;
                    targetX[idx] += pxDir * pushAmt;
                    targetZ[idx] += pzDir * pushAmt;
                    float prevEx = trailTexel[o + 3];
                    float nextEx = Math.max(prevEx, fall * (isPlayer ? 0.55f : 0.35f));
                    if (Math.abs(nextEx - prevEx) > 1e-4f) mutated = true;
                    trailTexel[o + 3] = nextEx;
                }
            }
        }
        return mutated;
    }

    public static void render() {
        Ambience amb = Ambience.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !amb.bloodFlowersActive() || !WorldProjection.isReady()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            return;
        }
        if (heightOriginX == Integer.MIN_VALUE || trailOriginCellX == Integer.MIN_VALUE) {
            tick(mc, amb);
            if (heightOriginX == Integer.MIN_VALUE) {
                return;
            }
        }

        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        int depthId = depth.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0 || depthId == 0) {
            return;
        }

        boolean lowPower = Optimazer.isLowPower();
        long frameNs = System.nanoTime();
        float frameDt = lastTrailFrameNs == 0L ? 0.016f
                : Math.min(0.05f, Math.max(0.001f, (frameNs - lastTrailFrameNs) / 1.0e9f));
        lastTrailFrameNs = frameNs;
        float td = WorldProjection.tickDelta();
        double ipx = mc.player.lastX + (mc.player.getX() - mc.player.lastX) * td;
        double ipy = mc.player.lastY + (mc.player.getY() - mc.player.lastY) * td;
        double ipz = mc.player.lastZ + (mc.player.getZ() - mc.player.lastZ) * td;
        updateTrail(mc, amb, ipx, ipy, ipz, td, frameDt);

        // Smooth wind direction & strength so sudden gusts glide peacefully across the meadow
        float rawWind = Math.min(1.0f, (0.28f + 0.52f * amb.windStrength()) * amb.bloodSway());
        float wk = 1f - (float) Math.exp(-frameDt * 1.8);
        smoothWindStr += (rawWind - smoothWindStr) * wk;
        smoothWindDirX += (amb.windDirX() - smoothWindDirX) * wk;
        smoothWindDirZ += (amb.windDirZ() - smoothWindDirZ) * wk;
        float wLen = (float) Math.hypot(smoothWindDirX, smoothWindDirZ);
        if (wLen > 1e-4f) {
            smoothWindDirX /= wLen;
            smoothWindDirZ /= wLen;
        }

        STATE.save(3, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND
                | GlStateBackup.FLAG_CULL | GlStateBackup.FLAG_PIXEL_STORE);
        try {
            GlStateBackup.neutral(true);
            ensureGlResources(lowPower);
            uploadTexturesIfDirty();

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            glFramebufferTexture2D(GL_FRAMEBUFFER, depthAttachmentPoint, GL_TEXTURE_2D, depthId, 0);
            if (colorId != validatedColorId || depthId != validatedDepthId) {
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    // Fallback for packed DEPTH_STENCIL render targets
                    glFramebufferTexture2D(GL_FRAMEBUFFER, depthAttachmentPoint, GL_TEXTURE_2D, 0, 0);
                    depthAttachmentPoint = (depthAttachmentPoint == GL_DEPTH_ATTACHMENT)
                            ? GL_DEPTH_STENCIL_ATTACHMENT : GL_DEPTH_ATTACHMENT;
                    glFramebufferTexture2D(GL_FRAMEBUFFER, depthAttachmentPoint, GL_TEXTURE_2D, depthId, 0);
                    if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                        validatedColorId = 0;
                        validatedDepthId = 0;
                        return;
                    }
                }
                validatedColorId = colorId;
                validatedDepthId = depthId;
            }

            int prevPolyMode = glGetInteger(GL_POLYGON_MODE);
            glPolygonMode(GL_FRONT_AND_BACK, GL_FILL);
            glViewport(0, 0, width, height);
            glEnable(GL_DEPTH_TEST);
            glDepthFunc(GL_LEQUAL);
            glDepthMask(true);
            glDisable(GL_CULL_FACE);
            glDisable(GL_BLEND);
            glColorMask(true, true, true, true);

            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, heightTex);
            glBindSampler(0, 0);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, trailTex);
            glBindSampler(1, 0);

            program.bind();
            Matrix4f view = WorldProjection.view();
            Matrix4f proj = WorldProjection.projection();
            float camX = (float) WorldProjection.cameraX();
            float camY = (float) WorldProjection.cameraY();
            float camZ = (float) WorldProjection.cameraZ();
            float densityKeep = Math.min(1f, Math.max(0.28f, amb.bloodDensity())) * FrameGovernor.flowerDensity();

            // Horizontal camera forward from OpenGL view matrix (-row 2) for pitch-safe cone culling
            float rawFwdX = -view.m02();
            float rawFwdY = -view.m12();
            float rawFwdZ = -view.m22();
            float fwdXZLen = (float) Math.hypot(rawFwdX, rawFwdZ);
            float fwdX = fwdXZLen > 1e-4f ? rawFwdX / fwdXZLen : 0f;
            float fwdZ = fwdXZLen > 1e-4f ? rawFwdZ / fwdXZLen : 1f;
            float tanHalfFovH = 1.0f / Math.max(0.15f, Math.abs(proj.m00()));
            float halfAngle = (float) Math.atan(tanHalfFovH) + (float) Math.toRadians(24.0);
            float cullCos = (Math.abs(rawFwdY) > 0.72f || fwdXZLen < 1e-4f)
                    ? -1.1f
                    : (float) Math.cos(Math.min(Math.PI, halfAngle));

            glUniformMatrix4fv(program.uniform("uView"), false, view.get(MAT_BUF));
            glUniformMatrix4fv(program.uniform("uProj"), false, proj.get(MAT_BUF));
            program.setVec3("uCamPos", camX, camY, camZ);
            program.setFloat("uTime", WorldFx.time());
            program.setVec2("uWindDir", smoothWindDirX, smoothWindDirZ);
            program.setFloat("uWindStrength", smoothWindStr);
            program.setFloat("uHeightScale", amb.bloodHeight());
            program.setFloat("uGroundY", smoothedGroundY);
            program.setVec4("uHeightInfo", heightOriginX, heightOriginZ, 1f / HEIGHT_SIZE, 0f);
            program.setVec4("uTrailInfo", trailOriginCellX * TRAIL_CELL, trailOriginCellZ * TRAIL_CELL, 1f / TRAIL_SIZE, 0f);
            float[] sun = amb.effectiveSunDirection(mc.world, WorldProjection.tickDelta());
            program.setVec3("uSunDir", sun[0], sun[1], sun[2]);
            program.setFloat("uDaylight", amb.daylightFactor(mc.world, WorldProjection.tickDelta()));
            program.setFloat("uFlash", amb.flashStrength());
            float[] fog = WorldProjection.fog();
            program.setVec3("uFogColor", fog[0], fog[1], fog[2]);
            program.setFloat("uFogStart", lowPower ? 24f : 38f);
            program.setFloat("uFogEnd", lowPower ? 98f : 148f);

            // Cull & draw 4 LOD rings (Hero -> Mid -> Far -> Horizon tufts out to 136 m)
            drawMesh(heroMesh, camX, camZ, fwdX, fwdZ, cullCos, densityKeep);
            drawMesh(midMesh, camX, camZ, fwdX, fwdZ, cullCos, densityKeep);
            drawMesh(farMesh, camX, camZ, fwdX, fwdZ, cullCos, densityKeep);
            if (FrameGovernor.level() < 2) {
                drawMesh(horizonMesh, camX, camZ, fwdX, fwdZ, cullCos, densityKeep);
            }

            if (!loggedFirstDraw) {
                loggedFirstDraw = true;
                int err = glGetError();
                LOGGER.info("BloodFlowers first draw: lowPower={} cullCos={} hero=(vc={},ic={},vis={}) mid=(vc={},ic={},vis={}) far=(vc={},ic={},vis={}) hor=(vc={},ic={},vis={}) groundY={} err=0x{}",
                        lowPower, String.format("%.3f", cullCos),
                        heroMesh.vertexCount, heroMesh.indexCount, heroMesh.visibleInstances,
                        midMesh.vertexCount, midMesh.indexCount, midMesh.visibleInstances,
                        farMesh.vertexCount, farMesh.indexCount, farMesh.visibleInstances,
                        horizonMesh.vertexCount, horizonMesh.indexCount, horizonMesh.visibleInstances,
                        smoothedGroundY, Integer.toHexString(err));
            }
            if (prevPolyMode != GL_FILL) {
                glPolygonMode(GL_FRONT_AND_BACK, prevPolyMode);
            }

            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, 0);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorId = 0;
            validatedDepthId = 0;
            LOGGER.error("Blood flowers pass failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
                glFramebufferTexture2D(GL_FRAMEBUFFER, depthAttachmentPoint, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    private static void drawMesh(Mesh mesh, float camX, float camZ,
                                 float fwdX, float fwdZ, float cullCos, float densityKeep) {
        if (mesh == null || mesh.vao == 0) return;
        cullAndUpload(mesh, camX, camZ, fwdX, fwdZ, cullCos, densityKeep);
        if (mesh.visibleInstances <= 0) return;

        program.setFloat("uGridSpacing", mesh.spacing);
        program.setFloat("uRingRadius", mesh.ringRadius);
        program.setFloat("uInnerCut", mesh.innerCut);
        program.setFloat("uRingTier", mesh.tier);
        glBindVertexArray(mesh.vao);
        glDrawElementsInstanced(GL_TRIANGLES, mesh.indexCount, GL_UNSIGNED_INT, 0L, mesh.visibleInstances);
    }

    private static void cullAndUpload(Mesh mesh, float camX, float camZ,
                                      float fwdX, float fwdZ, float cullCos, float densityKeep) {
        boolean isHorizon = (mesh.tier == TIER_HORIZON);
        int curGen = isHorizon ? horizonGen : heightGen;
        if (mesh.lastHeightGen == curGen
                && Math.abs(camX - mesh.lastCamX) < (isHorizon ? 0.45f : 0.08f)
                && Math.abs(camZ - mesh.lastCamZ) < (isHorizon ? 0.45f : 0.08f)
                && Math.abs(fwdX - mesh.lastFwdX) < 0.015f
                && Math.abs(fwdZ - mesh.lastFwdZ) < 0.015f
                && Math.abs(cullCos - mesh.lastCullCos) < 0.02f
                && Math.abs(densityKeep - mesh.lastDensity) < 0.005f) {
            return;
        }
        mesh.lastCamX = camX;
        mesh.lastCamZ = camZ;
        mesh.lastFwdX = fwdX;
        mesh.lastFwdZ = fwdZ;
        mesh.lastCullCos = cullCos;
        mesh.lastDensity = densityKeep;
        mesh.lastHeightGen = curGen;

        float s = mesh.spacing;
        float rMax = mesh.ringRadius + s * 0.52f;
        float rMin = Math.max(0f, mesh.innerCut - s * 0.52f);
        float rMax2 = rMax * rMax;
        float rMin2 = rMin * rMin;
        float keepNear2 = 3.0f * 3.0f; // always keep flowers right around feet
        boolean coneCull = cullCos > -1.0f;
        boolean positiveCos = cullCos >= 0f;

        int minIx = (int) Math.floor((camX - rMax) / s);
        int maxIx = (int) Math.ceil((camX + rMax) / s);
        int minIz = (int) Math.floor((camZ - rMax) / s);
        int maxIz = (int) Math.ceil((camZ + rMax) / s);

        float[] out = mesh.cullData;
        int maxOut = mesh.maxInstances;
        int count = 0;

        if (isHorizon) {
            for (int iz = minIz; iz <= maxIz && count < maxOut; iz++) {
                float bz = iz * s;
                float dz = bz - camZ;
                float dz2 = dz * dz;
                if (dz2 > rMax2) continue;
                int hz = Math.floorDiv((int) Math.floor(bz) - horizonOriginZ, HORIZON_CELL);
                if (hz < 0 || hz >= HORIZON_RES) continue;
                int hRow = hz * HORIZON_RES;

                for (int ix = minIx; ix <= maxIx; ix++) {
                    float bx = ix * s;
                    float dx = bx - camX;
                    float d2 = dx * dx + dz2;
                    if (d2 > rMax2 || d2 < rMin2) continue;

                    if (coneCull) {
                        float dot = dx * fwdX + dz * fwdZ;
                        if (dot < 0f && positiveCos) continue;
                        if (dot < cullCos * (float) Math.sqrt(d2)) continue;
                    }

                    int hx = Math.floorDiv((int) Math.floor(bx) - horizonOriginX, HORIZON_CELL);
                    if (hx < 0 || hx >= HORIZON_RES) continue;
                    float groundY = horizonData[hRow + hx];
                    if (groundY <= INVALID_Y + 1f) continue;

                    float keepHash = cellHash01(ix, iz);
                    if (keepHash > densityKeep) continue;

                    int o = count * 4;
                    out[o] = ix;
                    out[o + 1] = iz;
                    out[o + 2] = groundY;
                    out[o + 3] = keepHash;
                    count++;
                    if (count >= maxOut) break;
                }
            }
        } else {
            for (int iz = minIz; iz <= maxIz && count < maxOut; iz++) {
                float bz = iz * s;
                float dz = bz - camZ;
                float dz2 = dz * dz;
                if (dz2 > rMax2) continue;
                int hz = (int) Math.floor(bz) - heightOriginZ;
                if (hz < 1 || hz >= HEIGHT_RES - 1) continue;
                int hRow = hz * HEIGHT_RES;

                for (int ix = minIx; ix <= maxIx; ix++) {
                    float bx = ix * s;
                    float dx = bx - camX;
                    float d2 = dx * dx + dz2;
                    if (d2 > rMax2 || d2 < rMin2) continue;

                    if (coneCull && d2 > keepNear2) {
                        float dot = dx * fwdX + dz * fwdZ;
                        if (dot < 0f && positiveCos) continue;
                        if (dot < cullCos * (float) Math.sqrt(d2)) continue;
                    }

                    int hx = (int) Math.floor(bx) - heightOriginX;
                    if (hx < 1 || hx >= HEIGHT_RES - 1) continue;
                    float groundY = heightData[hRow + hx];
                    if (groundY <= INVALID_Y + 1f) continue;

                    float keepHash = cellHash01(ix, iz);
                    if (keepHash > densityKeep) continue;

                    int o = count * 4;
                    out[o] = ix;
                    out[o + 1] = iz;
                    out[o + 2] = groundY;
                    out[o + 3] = keepHash;
                    count++;
                    if (count >= maxOut) break;
                }
            }
        }

        mesh.visibleInstances = count;
        if (count > 0) {
            mesh.cullBuf.clear();
            mesh.cullBuf.put(out, 0, count * 4).flip();
            glBindBuffer(GL_ARRAY_BUFFER, mesh.instVbo);
            glBufferSubData(GL_ARRAY_BUFFER, 0L, mesh.cullBuf);
        }
    }

    private static void ensureGlResources(boolean lowPower) {
        if (program == null) {
            program = ShaderProgram.fromResources("zombie:blood_flowers",
                    "assets/zombie/fx/blood_flowers.vsh", "assets/zombie/fx/blood_flowers.fsh");
            program.bind();
            program.setInt("uHeightTex", 0);
            program.setInt("uTrailTex", 1);
            framebuffer = glGenFramebuffers();

            heightTex = glGenTextures();
            glBindTexture(GL_TEXTURE_2D, heightTex);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            glTexImage2D(GL_TEXTURE_2D, 0, GL_R32F, HEIGHT_RES, HEIGHT_RES, 0, GL_RED, GL_FLOAT, (FloatBuffer) null);

            trailTex = glGenTextures();
            glBindTexture(GL_TEXTURE_2D, trailTex);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA16F, TRAIL_RES, TRAIL_RES, 0, GL_RGBA, GL_FLOAT, (FloatBuffer) null);

            ensureDummyTex();
            heightDirty = true;
            trailDirty = true;
        }
        if (heroMesh == null || builtLowPower != lowPower) {
            if (heroMesh != null) heroMesh.dispose();
            if (midMesh != null) midMesh.dispose();
            if (farMesh != null) farMesh.dispose();
            if (horizonMesh != null) horizonMesh.dispose();
            builtLowPower = lowPower;
            if (lowPower) {
                // ~8.5k active 3D plants/tufts out to 92 m + full-world degraded carpet in snow_surface.fsh
                heroMesh = buildLilyMesh(TIER_HERO, 0.42f, 8.4f, 0f, 1600);
                midMesh = buildLilyMesh(TIER_MID, 0.78f, 19.0f, 6.8f, 2048);
                farMesh = buildLilyMesh(TIER_FAR, 1.40f, 38.0f, 16.0f, 2400);
                horizonMesh = buildLilyMesh(TIER_HORIZON, 2.60f, 92.0f, 28.0f, 4096);
            } else {
                // ~29k active 3D plants/tufts out to 136 m + full-world degraded carpet in snow_surface.fsh
                heroMesh = buildLilyMesh(TIER_HERO, 0.32f, 11.4f, 0f, 4608);
                midMesh = buildLilyMesh(TIER_MID, 0.58f, 26.5f, 9.4f, 6656);
                farMesh = buildLilyMesh(TIER_FAR, 1.08f, 59.0f, 23.0f, 9216);
                horizonMesh = buildLilyMesh(TIER_HORIZON, 2.20f, 136.0f, 42.0f, 12288);
            }
        }
    }

    private static void uploadTexturesIfDirty() {
        glPixelStorei(GL_UNPACK_ALIGNMENT, 4);
        if (heightDirty) {
            heightBuf.clear();
            heightBuf.put(heightData).flip();
            glBindTexture(GL_TEXTURE_2D, heightTex);
            glTexSubImage2D(GL_TEXTURE_2D, 0, 0, 0, HEIGHT_RES, HEIGHT_RES, GL_RED, GL_FLOAT, heightBuf);
            heightDirty = false;
        }
        if (trailDirty) {
            trailBuf.clear();
            trailBuf.put(trailTexel).flip();
            glBindTexture(GL_TEXTURE_2D, trailTex);
            glTexSubImage2D(GL_TEXTURE_2D, 0, 0, 0, TRAIL_RES, TRAIL_RES, GL_RGBA, GL_FLOAT, trailBuf);
            trailDirty = false;
        }
    }

    // ------------------------------------------------------------------ Procedural 3D Lycoris radiata mesh builder

    private static final class GeoBuilder {
        final float[] verts = new float[16000];
        final int[] idx = new int[32000];
        int vc;
        int ic;

        int v(float partType, float uAlong, float vAcross, float rAng,
              float mSeed, float tier, float crossBias, float extra) {
            int o = vc * 8;
            verts[o] = partType;
            verts[o + 1] = uAlong;
            verts[o + 2] = vAcross;
            verts[o + 3] = rAng;
            verts[o + 4] = mSeed;
            verts[o + 5] = tier;
            verts[o + 6] = crossBias;
            verts[o + 7] = extra;
            return vc++;
        }

        void tri(int a, int b, int c) {
            idx[ic++] = a;
            idx[ic++] = b;
            idx[ic++] = c;
        }

        void quad(int a, int b, int c, int d) {
            tri(a, b, c);
            tri(a, c, d);
        }
    }

    private static Mesh buildLilyMesh(int tier, float spacing, float ringRadius, float innerCut, int maxInstances) {
        GeoBuilder g = new GeoBuilder();
        float twoPi = (float) (Math.PI * 2.0);
        boolean isHero = (tier == TIER_HERO);
        boolean isFar = (tier == TIER_FAR);
        boolean isHorizon = (tier == TIER_HORIZON);

        if (isHorizon) {
            // Ultra-cheap 3-plane crossed floral tuft silhouette (12 verts / 6 tris) for 50..136 m horizon!
            for (int p = 0; p < 3; p++) {
                float ang = twoPi * p / 3.0f;
                float seed = detHash(p * 2.13f + 0.71f);
                addRibbon(g, 1f, ang, seed, 0f, 1);
            }
        } else {

        // 0: Tapered hollow curved stem
        int stemSides = isHero ? 5 : 3;
        int stemSegs = isHero ? 3 : 1;
        for (int s = 0; s < stemSegs; s++) {
            float t0 = (float) s / stemSegs;
            float t1 = (float) (s + 1) / stemSegs;
            for (int k = 0; k < stemSides; k++) {
                float a0 = twoPi * k / stemSides;
                float a1 = twoPi * (k + 1) / stemSides;
                int v00 = g.v(0f, t0, 0f, a0, 0f, 0f, 0f, 0f);
                int v01 = g.v(0f, t0, 0f, a1, 0f, 0f, 0f, 0f);
                int v11 = g.v(0f, t1, 0f, a1, 0f, 0f, 0f, 0f);
                int v10 = g.v(0f, t1, 0f, a0, 0f, 0f, 0f, 0f);
                g.quad(v00, v01, v11, v10);
            }
        }

        // 1: Main outer recurved ruffled ribbon petals (2 quads across on Hero for crisp V-crease midrib!)
        int mainPetals = isHero ? 6 : (isFar ? 4 : 5);
        int mainSegs = isHero ? 6 : (isFar ? 2 : 3);
        for (int p = 0; p < mainPetals; p++) {
            float seed = detHash(p * 1.73f + 0.31f);
            float ang = twoPi * p / mainPetals + (seed - 0.5f) * 0.22f;
            float pTier = (p % 2 == 0) ? 0f : 1f;
            if (isHero) {
                // Share row vertices across consecutive V-creased segments (saves 90 verts per Hero flower)
                int prevL = g.v(1f, 0f, -1f, ang, seed, pTier, 0f, 0f);
                int prevM = g.v(1f, 0f, 0f, ang, seed, pTier, 0f, 0f);
                int prevR = g.v(1f, 0f, 1f, ang, seed, pTier, 0f, 0f);
                for (int s = 1; s <= mainSegs; s++) {
                    float t1 = (float) s / mainSegs;
                    int curL = g.v(1f, t1, -1f, ang, seed, pTier, 0f, 0f);
                    int curM = g.v(1f, t1, 0f, ang, seed, pTier, 0f, 0f);
                    int curR = g.v(1f, t1, 1f, ang, seed, pTier, 0f, 0f);
                    g.quad(prevL, prevM, curM, curL);
                    g.quad(prevM, prevR, curR, curM);
                    prevL = curL;
                    prevM = curM;
                    prevR = curR;
                }
            } else {
                addRibbon(g, 1f, ang, seed, pTier, mainSegs);
            }
        }

        // 2: Secondary inner staggered narrow petals (omitted on Far horizon ring)
        if (!isFar) {
            int innerPetals = isHero ? 6 : 3;
            int innerSegs = isHero ? 5 : 2;
            for (int p = 0; p < innerPetals; p++) {
                float seed = detHash(p * 2.41f + 4.7f);
                float ang = twoPi * (p + 0.5f) / innerPetals + (seed - 0.5f) * 0.28f;
                addRibbon(g, 2f, ang, seed, (p % 2 == 0) ? 0.5f : 1f, innerSegs);
            }
        }

        // 3: Long sweeping upward-arching whisker stamens + 4: coral pollen anther tips (Hero only)
        int stamens = isHero ? 10 : (isFar ? 2 : 4);
        int stSegs = isHero ? 6 : 2;
        for (int i = 0; i < stamens; i++) {
            float seed = detHash(i * 3.17f + 9.2f);
            float ang = twoPi * i / stamens + (seed - 0.5f) * 0.34f;
            float arch = 0.2f + 0.8f * detHash(i * 5.03f + 1.1f);
            addRibbon(g, 3f, ang, seed, arch, stSegs);
            if (isHero) {
                int b0 = g.v(4f, -0.5f, 0f, ang, seed, arch, 0f, 0f);
                int b1 = g.v(4f, 0.5f, 0f, ang, seed, arch, 0f, 0f);
                int l = g.v(4f, 0f, -1f, ang, seed, arch, 0.25f, 0f);
                int r = g.v(4f, 0f, 1f, ang, seed, arch, -0.25f, 0f);
                g.tri(b0, l, b1);
                g.tri(b0, b1, r);
            }
        }

        // 5: Basal foliage straps grounding every stem into the undergrowth carpet
        int leaves = isHero ? 4 : (isFar ? 1 : 2);
        int leafSegs = isHero ? 3 : 1;
        for (int i = 0; i < leaves; i++) {
            float seed = detHash(i * 4.19f + 2.8f);
            float ang = twoPi * i / leaves + (seed - 0.5f) * 0.55f;
            addRibbon(g, 5f, ang, seed, 0f, leafSegs);
        }
        }

        Mesh mesh = new Mesh();
        mesh.tier = tier;
        mesh.vertexCount = g.vc;
        mesh.indexCount = g.ic;
        mesh.maxInstances = maxInstances;
        mesh.visibleInstances = 0;
        mesh.spacing = spacing;
        mesh.ringRadius = ringRadius;
        mesh.innerCut = innerCut;
        mesh.cullData = new float[maxInstances * 4];
        mesh.cullBuf = BufferUtils.createFloatBuffer(maxInstances * 4);

        mesh.vao = glGenVertexArrays();
        glBindVertexArray(mesh.vao);

        FloatBuffer vb = BufferUtils.createFloatBuffer(g.vc * 8);
        vb.put(g.verts, 0, g.vc * 8).flip();
        mesh.vbo = glGenBuffers();
        glBindBuffer(GL_ARRAY_BUFFER, mesh.vbo);
        glBufferData(GL_ARRAY_BUFFER, vb, GL_STATIC_DRAW);
        int stride = 8 * Float.BYTES;
        glEnableVertexAttribArray(0);
        glVertexAttribPointer(0, 4, GL_FLOAT, false, stride, 0L);
        glVertexAttribDivisor(0, 0);
        glEnableVertexAttribArray(1);
        glVertexAttribPointer(1, 4, GL_FLOAT, false, stride, 4L * Float.BYTES);
        glVertexAttribDivisor(1, 0);

        java.nio.IntBuffer eb = BufferUtils.createIntBuffer(g.ic);
        eb.put(g.idx, 0, g.ic).flip();
        mesh.ebo = glGenBuffers();
        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, mesh.ebo);
        glBufferData(GL_ELEMENT_ARRAY_BUFFER, eb, GL_STATIC_DRAW);

        // Dynamic per-frame culled instance buffer (only visible instances are uploaded & drawn)
        mesh.instVbo = glGenBuffers();
        glBindBuffer(GL_ARRAY_BUFFER, mesh.instVbo);
        glBufferData(GL_ARRAY_BUFFER, (long) maxInstances * 4L * Float.BYTES, GL_STREAM_DRAW);
        glEnableVertexAttribArray(2);
        glVertexAttribPointer(2, 4, GL_FLOAT, false, 4 * Float.BYTES, 0L);
        glVertexAttribDivisor(2, 1);

        glBindVertexArray(0);
        return mesh;
    }

    private static void addRibbon(GeoBuilder g, float partType, float ang, float seed, float tier, int segs) {
        // Share row vertices across consecutive quads for maximum post-T&L cache reuse
        int prevL = g.v(partType, 0f, -1f, ang, seed, tier, 0f, 0f);
        int prevR = g.v(partType, 0f, 1f, ang, seed, tier, 0f, 0f);
        for (int s = 1; s <= segs; s++) {
            float t1 = (float) s / segs;
            int curL = g.v(partType, t1, -1f, ang, seed, tier, 0f, 0f);
            int curR = g.v(partType, t1, 1f, ang, seed, tier, 0f, 0f);
            g.quad(prevL, prevR, curR, curL);
            prevL = curL;
            prevR = curR;
        }
    }

    private static float cellHash01(int ix, int iz) {
        int h = ix * 374761393 + iz * 668265263;
        h = (h ^ (h >>> 13)) * 1274126177;
        h = h ^ (h >>> 16);
        return (h & 0x00FFFFFF) / 16777216.0f;
    }

    private static float detHash(float x) {
        float s = (float) (Math.sin(x * 12.9898 + 78.233) * 43758.5453);
        return s - (float) Math.floor(s);
    }
}
