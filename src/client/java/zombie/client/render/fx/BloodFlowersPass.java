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
 * Two world-snapped static instanced rings (near high-detail Hero + seamless Mid horizon) draw
 * thousands of full 3D stems, recurved ruffled ribbon petals, soaring whisker stamens, anthers
 * and basal foliage straps in just two {@code glDrawElementsInstanced} calls with zero per-frame
 * vertex uploads. A scrolling 64×64 heightmap locks every plant to exact block/slab tops while a
 * scrolling 64×64 spring-damper wake trail parts flowers away from the player's feet, unfurls
 * porcelain-white buds, and smoothly bleeds vivid crimson behind them.
 */
public final class BloodFlowersPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/BloodFlowers");

    private static final int HEIGHT_RES = 64;             // 64x64 blocks @ 1.0m
    private static final float HEIGHT_SIZE = 64f;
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
    private static boolean heightDirty;

    // Spring-damper wake trail (R=pushX, G=pushZ, B=bloom, A=excite)
    private static final float[] trailTexel = new float[TRAIL_RES * TRAIL_RES * 4];
    private static final float[] velX = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] velZ = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] tmpTexel = new float[TRAIL_RES * TRAIL_RES * 4];
    private static final float[] tmpVelX = new float[TRAIL_RES * TRAIL_RES];
    private static final float[] tmpVelZ = new float[TRAIL_RES * TRAIL_RES];
    private static final FloatBuffer trailBuf = BufferUtils.createFloatBuffer(TRAIL_RES * TRAIL_RES * 4);
    private static int trailOriginCellX = Integer.MIN_VALUE;
    private static int trailOriginCellZ = Integer.MIN_VALUE;
    private static boolean trailDirty;
    private static long lastTickNs;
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
        int instVbo;
        int vertexCount;
        int instanceCount;
        float spacing;
        float ringRadius;
        float innerCut;

        void dispose() {
            if (vao != 0) glDeleteVertexArrays(vao);
            if (vbo != 0) glDeleteBuffers(vbo);
            if (instVbo != 0) glDeleteBuffers(instVbo);
            vao = vbo = instVbo = 0;
        }
    }

    public static void clear() {
        heightOriginX = Integer.MIN_VALUE;
        heightOriginZ = Integer.MIN_VALUE;
        trailOriginCellX = Integer.MIN_VALUE;
        trailOriginCellZ = Integer.MIN_VALUE;
        lastTickNs = 0L;
        hasGroundY = false;
        hasPetalAnchor = false;
        lastWorld = null;
        java.util.Arrays.fill(heightData, INVALID_Y);
        java.util.Arrays.fill(trailTexel, 0f);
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

        updateHeightmap(mc.world, (int) Math.floor(px), (int) Math.floor(pz), py);

        long now = System.nanoTime();
        float dt = lastTickNs == 0L ? 0.05f : Math.min(0.12f, Math.max(0.01f, (now - lastTickNs) / 1.0e9f));
        lastTickNs = now;
        updateTrail(mc, amb, px, py, pz, dt);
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
    }

    private static final BlockPos.Mutable MUT = new BlockPos.Mutable();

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

    private static void updateTrail(MinecraftClient mc, Ambience amb, double px, double py, double pz, float dt) {
        int newOx = (int) Math.floor(px / TRAIL_CELL) - TRAIL_RES / 2;
        int newOz = (int) Math.floor(pz / TRAIL_CELL) - TRAIL_RES / 2;
        if (trailOriginCellX == Integer.MIN_VALUE
                || Math.abs(newOx - trailOriginCellX) >= TRAIL_RES
                || Math.abs(newOz - trailOriginCellZ) >= TRAIL_RES) {
            trailOriginCellX = newOx;
            trailOriginCellZ = newOz;
            java.util.Arrays.fill(trailTexel, 0f);
            java.util.Arrays.fill(velX, 0f);
            java.util.Arrays.fill(velZ, 0f);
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
        }

        // Damped spring physics so parted stems bounce back gracefully; slow natural crimson fade
        float stiffness = 14.5f;
        float damping = 4.6f;
        float bloomDecay = dt / Math.max(6f, amb.bloodFadeSeconds());
        float exciteDecay = dt * 0.62f;

        int n = TRAIL_RES * TRAIL_RES;
        for (int i = 0; i < n; i++) {
            int o = i * 4;
            float rx = trailTexel[o];
            float rz = trailTexel[o + 1];
            float bl = trailTexel[o + 2];
            float ex = trailTexel[o + 3];
            if (Math.abs(rx) > 0.0005f || Math.abs(rz) > 0.0005f || Math.abs(velX[i]) > 0.0005f || Math.abs(velZ[i]) > 0.0005f) {
                float ax = -stiffness * rx - damping * velX[i];
                float az = -stiffness * rz - damping * velZ[i];
                float nvx = velX[i] + ax * dt;
                float nvz = velZ[i] + az * dt;
                rx += nvx * dt;
                rz += nvz * dt;
                if (Math.abs(rx) < 0.001f && Math.abs(rz) < 0.001f && Math.abs(nvx) < 0.005f && Math.abs(nvz) < 0.005f) {
                    rx = rz = nvx = nvz = 0f;
                }
                velX[i] = nvx;
                velZ[i] = nvz;
                trailTexel[o] = Math.max(-1.0f, Math.min(1.0f, rx));
                trailTexel[o + 1] = Math.max(-1.0f, Math.min(1.0f, rz));
            }
            if (bl > 0f) {
                bl = Math.max(0f, bl - bloomDecay);
                trailTexel[o + 2] = bl;
            }
            if (ex > 0f) {
                ex = Math.max(0f, ex - exciteDecay);
                trailTexel[o + 3] = ex;
            }
        }

        // Stamp player wake (parting push + smooth crimson unfurling!)
        float bloomR = amb.bloodBloomRadius();
        float pushR = Math.max(1.35f, bloomR * 0.78f);
        double vx = mc.player.getVelocity().x;
        double vz = mc.player.getVelocity().z;
        float speed = (float) Math.hypot(vx, vz);
        float movingBoost = Math.min(1.5f, 0.72f + speed * 3.8f);
        stampEntity(px, pz, pushR, bloomR, movingBoost, dt, true);

        // Subtle drifting crimson petals rising from the player's blooming wake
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

        // Nearby living entities also gently sway and stain the lilies they walk through
        Box area = new Box(px - 10, py - 3, pz - 10, px + 10, py + 3, pz + 10);
        List<Entity> ents = mc.world.getOtherEntities(mc.player, area,
                e -> e instanceof LivingEntity && !e.isSpectator() && e.isAlive());
        int count = 0;
        for (Entity e : ents) {
            if (++count > 10) break;
            float er = Math.max(0.95f, e.getWidth() * 1.6f);
            float eBloom = er * 1.45f;
            float es = (float) Math.hypot(e.getVelocity().x, e.getVelocity().z);
            stampEntity(e.getX(), e.getZ(), er, eBloom, 0.65f + Math.min(0.8f, es * 3f), dt, false);
        }

        trailDirty = true;
    }

    private static void stampEntity(double ex, double ez, float pushR, float bloomR, float strength,
                                    float dt, boolean isPlayer) {
        float maxR = Math.max(pushR, bloomR);
        float ox = trailOriginCellX * TRAIL_CELL;
        float oz = trailOriginCellZ * TRAIL_CELL;
        int minX = Math.max(0, (int) Math.floor((ex - maxR - ox) / TRAIL_CELL));
        int maxX = Math.min(TRAIL_RES - 1, (int) Math.ceil((ex + maxR - ox) / TRAIL_CELL));
        int minZ = Math.max(0, (int) Math.floor((ez - maxR - oz) / TRAIL_CELL));
        int maxZ = Math.min(TRAIL_RES - 1, (int) Math.ceil((ez + maxR - oz) / TRAIL_CELL));

        float bloomRate = dt * (isPlayer ? 2.4f : 1.7f) * strength;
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
                    float nextB = Math.min(1f, trailTexel[o + 2] + soft * bloomRate);
                    trailTexel[o + 2] = Math.max(trailTexel[o + 2], nextB);
                }
                if (dist < pushR && dist > 0.02f) {
                    float f = 1f - dist / pushR;
                    float fall = f * f;
                    float nx = dx / dist;
                    float nz = dz / dist;
                    float pushAmt = fall * 0.58f * strength;
                    float tx = nx * pushAmt;
                    float tz = nz * pushAmt;
                    // Blend outward push smoothly so stems bend cleanly away from legs
                    trailTexel[o] = Math.max(-0.92f, Math.min(0.92f, trailTexel[o] + (tx - trailTexel[o]) * Math.min(1f, dt * 11f)));
                    trailTexel[o + 1] = Math.max(-0.92f, Math.min(0.92f, trailTexel[o + 1] + (tz - trailTexel[o + 1]) * Math.min(1f, dt * 11f)));
                    velX[idx] += nx * fall * strength * dt * 4.5f;
                    velZ[idx] += nz * fall * strength * dt * 4.5f;
                    trailTexel[o + 3] = Math.max(trailTexel[o + 3], fall * (isPlayer ? 0.95f : 0.6f));
                }
            }
        }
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
            glUniformMatrix4fv(program.uniform("uView"), false, view.get(MAT_BUF));
            glUniformMatrix4fv(program.uniform("uProj"), false, proj.get(MAT_BUF));
            program.setVec3("uCamPos", (float) WorldProjection.cameraX(),
                    (float) WorldProjection.cameraY(), (float) WorldProjection.cameraZ());
            program.setFloat("uTime", WorldFx.time());
            float windMul = (0.35f + 0.65f * amb.windStrength()) * amb.bloodSway();
            program.setVec2("uWindDir", amb.windDirX(), amb.windDirZ());
            program.setFloat("uWindStrength", windMul);
            program.setFloat("uHeightScale", amb.bloodHeight());
            program.setFloat("uDensityKeep", Math.min(1f, Math.max(0.28f, amb.bloodDensity())));
            program.setFloat("uGroundY", smoothedGroundY);
            program.setVec4("uHeightInfo", heightOriginX, heightOriginZ, 1f / HEIGHT_SIZE, 0f);
            program.setVec4("uTrailInfo", trailOriginCellX * TRAIL_CELL, trailOriginCellZ * TRAIL_CELL, 1f / TRAIL_SIZE, 0f);
            float[] sun = amb.effectiveSunDirection(mc.world, WorldProjection.tickDelta());
            program.setVec3("uSunDir", sun[0], sun[1], sun[2]);
            program.setFloat("uDaylight", amb.daylightFactor(mc.world, WorldProjection.tickDelta()));
            program.setFloat("uFlash", amb.flashStrength());
            float[] fog = WorldProjection.fog();
            program.setVec3("uFogColor", fog[0], fog[1], fog[2]);
            program.setFloat("uFogStart", lowPower ? 12f : 22f);
            program.setFloat("uFogEnd", lowPower ? 26f : 48f);

            // Draw near high-detail Hero spider lilies
            program.setFloat("uDebugMode", 0f);
            program.setVec3("uDebugPos", 0f, 0f, 0f);
            drawMesh(heroMesh, 0f);
            // Draw outer seamless Mid meadow spider lilies
            drawMesh(midMesh, 1f);

            // TEMPORARY diagnostic probes 2.8m ahead along camera horizontal look:
            //   left  (-0.9m): plain magenta quad via gl_VertexID (depth=ON)
            //   center (0.0m): non-instanced glDrawArrays flower (depth=ON, msaa=ON)
            //   right (+0.9m): non-instanced glDrawArrays flower (depth=OFF, msaa=OFF)
            float fwdX = -view.m02();
            float fwdZ = -view.m22();
            float fwdLen = (float) Math.hypot(fwdX, fwdZ);
            if (fwdLen > 0.001f) { fwdX /= fwdLen; fwdZ /= fwdLen; } else { fwdX = 0f; fwdZ = -1f; }
            float rtX = -fwdZ;
            float rtZ = fwdX;
            float cx = (float) WorldProjection.cameraX() + fwdX * 2.8f;
            float cz = (float) WorldProjection.cameraZ() + fwdZ * 2.8f;
            float gy = smoothedGroundY;
            program.setFloat("uGridSpacing", heroMesh.spacing);
            program.setFloat("uRingRadius", heroMesh.ringRadius);
            program.setFloat("uInnerCut", 0f);
            program.setFloat("uIsMid", 0f);
            glBindVertexArray(heroMesh.vao);
            // Probe A: non-instanced flower (depth ON, msaa ON)
            program.setFloat("uDebugMode", 1f);
            program.setVec3("uDebugPos", cx, gy, cz);
            glDrawArrays(GL_TRIANGLES, 0, heroMesh.vertexCount);
            // Probe B: plain magenta quad (depth ON, msaa ON)
            program.setFloat("uDebugMode", 3f);
            program.setVec3("uDebugPos", cx - rtX * 0.95f, gy, cz - rtZ * 0.95f);
            glDrawArrays(GL_TRIANGLES, 0, 6);
            // Probe C: non-instanced flower (depth OFF, msaa OFF)
            glDisable(GL_DEPTH_TEST);
            glDisable(GL_MULTISAMPLE);
            program.setFloat("uDebugMode", 2f);
            program.setVec3("uDebugPos", cx + rtX * 0.95f, gy, cz + rtZ * 0.95f);
            glDrawArrays(GL_TRIANGLES, 0, heroMesh.vertexCount);
            glEnable(GL_MULTISAMPLE);
            glEnable(GL_DEPTH_TEST);
            program.setFloat("uDebugMode", 0f);

            if (!loggedFirstDraw) {
                loggedFirstDraw = true;
                int err = glGetError();
                glBindVertexArray(heroMesh.vao);
                int s0 = glGetVertexAttribi(0, GL_VERTEX_ATTRIB_ARRAY_STRIDE);
                int e0 = glGetVertexAttribi(0, GL_VERTEX_ATTRIB_ARRAY_ENABLED);
                int d0 = glGetVertexAttribi(0, GL_VERTEX_ATTRIB_ARRAY_DIVISOR);
                int s1 = glGetVertexAttribi(1, GL_VERTEX_ATTRIB_ARRAY_STRIDE);
                int e1 = glGetVertexAttribi(1, GL_VERTEX_ATTRIB_ARRAY_ENABLED);
                int d1 = glGetVertexAttribi(1, GL_VERTEX_ATTRIB_ARRAY_DIVISOR);
                int s2 = glGetVertexAttribi(2, GL_VERTEX_ATTRIB_ARRAY_STRIDE);
                int e2 = glGetVertexAttribi(2, GL_VERTEX_ATTRIB_ARRAY_ENABLED);
                int d2 = glGetVertexAttribi(2, GL_VERTEX_ATTRIB_ARRAY_DIVISOR);
                int[] vp = new int[4];
                glGetIntegerv(GL_VIEWPORT, vp);
                int loc0 = glGetAttribLocation(program.id(), "aPart");
                int loc1 = glGetAttribLocation(program.id(), "aMeta");
                int loc2 = glGetAttribLocation(program.id(), "aInst");
                float hCenter = heightData[(HEIGHT_RES / 2) * HEIGHT_RES + (HEIGHT_RES / 2)];
                float maxBloom = 0f;
                for (int i = 2; i < trailTexel.length; i += 4) if (trailTexel[i] > maxBloom) maxBloom = trailTexel[i];
                LOGGER.info("BloodFlowers first draw: lowPower={} prevPoly=0x{} vp=({}x{}) err=0x{} "
                                + "hero=(vc={},inst={}) mid=(vc={},inst={}) locs=({},{},{}) "
                                + "attribs=[0:(e={},s={},d={}) 1:(e={},s={},d={}) 2:(e={},s={},d={})] "
                                + "view=[{},{},{},{} | {},{},{},{} | {},{},{},{} | {},{},{},{}] "
                                + "proj=({},{},{},{}) cam=({},{},{}) fwd=({},{}) groundY={} hCenter={} maxBloom={} "
                                + "samples={} polyOff={} polySm={} logicOp={} sCov={} depthFunc=0x{} front=0x{} "
                                + "msaa={} a2c={} pr={} cull={} blend={} depthT={} depthM={} scissor={}",
                        lowPower, Integer.toHexString(prevPolyMode), vp[2], vp[3], Integer.toHexString(err),
                        heroMesh.vertexCount, heroMesh.instanceCount,
                        midMesh.vertexCount, midMesh.instanceCount,
                        loc0, loc1, loc2,
                        e0, s0, d0, e1, s1, d1, e2, s2, d2,
                        view.m00(), view.m01(), view.m02(), view.m03(),
                        view.m10(), view.m11(), view.m12(), view.m13(),
                        view.m20(), view.m21(), view.m22(), view.m23(),
                        view.m30(), view.m31(), view.m32(), view.m33(),
                        proj.m00(), proj.m11(), proj.m22(), proj.m32(),
                        WorldProjection.cameraX(), WorldProjection.cameraY(), WorldProjection.cameraZ(),
                        fwdX, fwdZ,
                        smoothedGroundY, hCenter, maxBloom,
                        glGetInteger(GL_SAMPLES), glIsEnabled(GL_POLYGON_OFFSET_FILL),
                        glIsEnabled(GL_POLYGON_SMOOTH), glIsEnabled(GL_COLOR_LOGIC_OP),
                        glIsEnabled(GL_SAMPLE_COVERAGE),
                        glGetInteger(GL_DEPTH_FUNC), glGetInteger(GL_FRONT_FACE),
                        glIsEnabled(GL_MULTISAMPLE), glIsEnabled(GL_SAMPLE_ALPHA_TO_COVERAGE),
                        glIsEnabled(GL_PRIMITIVE_RESTART), glIsEnabled(GL_CULL_FACE),
                        glIsEnabled(GL_BLEND), glIsEnabled(GL_DEPTH_TEST),
                        glGetInteger(GL_DEPTH_WRITEMASK), glIsEnabled(GL_SCISSOR_TEST));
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

    private static void drawMesh(Mesh mesh, float isMid) {
        if (mesh == null || mesh.vao == 0 || mesh.instanceCount <= 0) return;
        program.setFloat("uGridSpacing", mesh.spacing);
        program.setFloat("uRingRadius", mesh.ringRadius);
        program.setFloat("uInnerCut", mesh.innerCut);
        program.setFloat("uIsMid", isMid);
        glBindVertexArray(mesh.vao);
        glDrawArraysInstanced(GL_TRIANGLES, 0, mesh.vertexCount, mesh.instanceCount);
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
            builtLowPower = lowPower;
            if (lowPower) {
                // Tight ultra-dense foreground on software/low-power GPUs (6.25 flowers/m^2!)
                heroMesh = buildLilyMesh(false, 32, 0.40f, 6.6f, 0f);
                midMesh = buildLilyMesh(true, 30, 0.78f, 12.2f, 4.8f);
            } else {
                // Ultra-dense cinematic meadow on real GPUs (~4,420 3D flowers, 6.9/m^2 hero!)
                heroMesh = buildLilyMesh(false, 46, 0.38f, 9.2f, 0f);
                midMesh = buildLilyMesh(true, 48, 0.78f, 20.6f, 7.2f);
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

    private static Mesh buildLilyMesh(boolean mid, int gridSide, float spacing, float ringRadius, float innerCut) {
        GeoBuilder g = new GeoBuilder();
        float twoPi = (float) (Math.PI * 2.0);

        // 0: Tapered hollow curved stem
        int stemSides = mid ? 4 : 5;
        int stemSegs = mid ? 2 : 4;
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
        int mainPetals = mid ? 5 : 6;
        int mainSegs = mid ? 4 : 6;
        for (int p = 0; p < mainPetals; p++) {
            float seed = detHash(p * 1.73f + 0.31f);
            float ang = twoPi * p / mainPetals + (seed - 0.5f) * 0.22f;
            float tier = (p % 2 == 0) ? 0f : 1f;
            if (!mid) {
                for (int s = 0; s < mainSegs; s++) {
                    float t0 = (float) s / mainSegs;
                    float t1 = (float) (s + 1) / mainSegs;
                    int l0 = g.v(1f, t0, -1f, ang, seed, tier, 0f, 0f);
                    int m0 = g.v(1f, t0, 0f, ang, seed, tier, 0f, 0f);
                    int r0 = g.v(1f, t0, 1f, ang, seed, tier, 0f, 0f);
                    int l1 = g.v(1f, t1, -1f, ang, seed, tier, 0f, 0f);
                    int m1 = g.v(1f, t1, 0f, ang, seed, tier, 0f, 0f);
                    int r1 = g.v(1f, t1, 1f, ang, seed, tier, 0f, 0f);
                    g.quad(l0, m0, m1, l1);
                    g.quad(m0, r0, r1, m1);
                }
            } else {
                addRibbon(g, 1f, ang, seed, tier, mainSegs);
            }
        }

        // 2: Secondary inner staggered narrow petals (creates lush tangled umbel head!)
        int innerPetals = mid ? 4 : 6;
        int innerSegs = mid ? 3 : 5;
        for (int p = 0; p < innerPetals; p++) {
            float seed = detHash(p * 2.41f + 4.7f);
            float ang = twoPi * (p + 0.5f) / innerPetals + (seed - 0.5f) * 0.28f;
            addRibbon(g, 2f, ang, seed, (p % 2 == 0) ? 0.5f : 1f, innerSegs);
        }

        // 3: Long sweeping upward-arching whisker stamens + 4: tiny pollen anther tips
        int stamens = mid ? 5 : 10;
        int stSegs = mid ? 3 : 5;
        for (int i = 0; i < stamens; i++) {
            float seed = detHash(i * 3.17f + 9.2f);
            float ang = twoPi * i / stamens + (seed - 0.5f) * 0.34f;
            float arch = 0.2f + 0.8f * detHash(i * 5.03f + 1.1f);
            addRibbon(g, 3f, ang, seed, arch, stSegs);
            if (!mid) {
                // Crossed 2-tri diamond anther capsule right at tip (t=1.0)
                int b0 = g.v(4f, -0.5f, 0f, ang, seed, arch, 0f, 0f);
                int b1 = g.v(4f, 0.5f, 0f, ang, seed, arch, 0f, 0f);
                int l = g.v(4f, 0f, -1f, ang, seed, arch, 0.25f, 0f);
                int r = g.v(4f, 0f, 1f, ang, seed, arch, -0.25f, 0f);
                g.tri(b0, l, b1);
                g.tri(b0, b1, r);
            }
        }

        // 5: Basal foliage straps grounding every stem into the undergrowth carpet
        int leaves = mid ? 2 : 4;
        int leafSegs = mid ? 2 : 3;
        for (int i = 0; i < leaves; i++) {
            float seed = detHash(i * 4.19f + 2.8f);
            float ang = twoPi * i / leaves + (seed - 0.5f) * 0.55f;
            addRibbon(g, 5f, ang, seed, 0f, leafSegs);
        }

        // Instance grid offsets (world-snap multiples)
        int instCount = gridSide * gridSide;
        float[] instData = new float[instCount * 4];
        float half = (gridSide - 1) * 0.5f;
        int k = 0;
        for (int z = 0; z < gridSide; z++) {
            for (int x = 0; x < gridSide; x++) {
                float ox = (x - half) * spacing;
                float oz = (z - half) * spacing;
                instData[k++] = ox;
                instData[k++] = oz;
                instData[k++] = detHash(x * 1.17f + z * 3.91f);
                instData[k++] = detHash(x * 7.13f + z * 2.57f + 1.9f);
            }
        }

        // Unroll indexed geometry into flat triangles for maximum GL3.3/driver compatibility
        float[] flat = new float[g.ic * 8];
        for (int i = 0; i < g.ic; i++) {
            int src = g.idx[i] * 8;
            System.arraycopy(g.verts, src, flat, i * 8, 8);
        }

        Mesh mesh = new Mesh();
        mesh.vertexCount = g.ic;
        mesh.instanceCount = instCount;
        mesh.spacing = spacing;
        mesh.ringRadius = ringRadius;
        mesh.innerCut = innerCut;

        mesh.vao = glGenVertexArrays();
        glBindVertexArray(mesh.vao);

        FloatBuffer vb = BufferUtils.createFloatBuffer(flat.length);
        vb.put(flat).flip();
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

        FloatBuffer ib = BufferUtils.createFloatBuffer(instData.length);
        ib.put(instData).flip();
        mesh.instVbo = glGenBuffers();
        glBindBuffer(GL_ARRAY_BUFFER, mesh.instVbo);
        glBufferData(GL_ARRAY_BUFFER, ib, GL_STATIC_DRAW);
        glEnableVertexAttribArray(2);
        glVertexAttribPointer(2, 4, GL_FLOAT, false, 4 * Float.BYTES, 0L);
        glVertexAttribDivisor(2, 1);

        glBindVertexArray(0);
        return mesh;
    }

    private static void addRibbon(GeoBuilder g, float partType, float ang, float seed, float tier, int segs) {
        for (int s = 0; s < segs; s++) {
            float t0 = (float) s / segs;
            float t1 = (float) (s + 1) / segs;
            int l0 = g.v(partType, t0, -1f, ang, seed, tier, 0f, 0f);
            int r0 = g.v(partType, t0, 1f, ang, seed, tier, 0f, 0f);
            int r1 = g.v(partType, t1, 1f, ang, seed, tier, 0f, 0f);
            int l1 = g.v(partType, t1, -1f, ang, seed, tier, 0f, 0f);
            g.quad(l0, r0, r1, l1);
        }
    }

    private static float detHash(float x) {
        float s = (float) (Math.sin(x * 12.9898 + 78.233) * 43758.5453);
        return s - (float) Math.floor(s);
    }
}
