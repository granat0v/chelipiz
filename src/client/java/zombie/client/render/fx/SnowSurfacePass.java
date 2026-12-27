package zombie.client.render.fx;

import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.module.impl.Optimazer;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;

import java.nio.FloatBuffer;
import java.util.WeakHashMap;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Procedural snow cover and true recessed 3D boot footprints rendered directly across upward-facing
 * solid terrain blocks. Tracks footsteps, sprints, sneaks and jump landings of the player and nearby
 * living entities in a 64-entry ring buffer, refilling smoothly as snow drifts over them.
 */
public final class SnowSurfacePass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/SnowSurface");
    private static final int MAX_PRINTS = 64;
    private static final int MAX_EXCLUDED = 24;
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final FloatBuffer MAT_BUF = MemoryUtil.memAllocFloat(16);
    private static final FloatBuffer POS_BUF = MemoryUtil.memAllocFloat(MAX_PRINTS * 4);
    private static final FloatBuffer META_BUF = MemoryUtil.memAllocFloat(MAX_PRINTS * 4);
    private static final FloatBuffer EXCL_MIN_BUF = MemoryUtil.memAllocFloat(MAX_EXCLUDED * 4);
    private static final FloatBuffer EXCL_MAX_BUF = MemoryUtil.memAllocFloat(MAX_EXCLUDED * 4);

    private static ShaderProgram program;
    private static int framebuffer;
    private static int sceneFbo;
    private static int sceneTex;
    private static int sceneW;
    private static int sceneH;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static int nearest;
    private static int uPrintPosLoc = -1;
    private static int uPrintMetaLoc = -1;
    private static int uExcludeMinLoc = -1;
    private static int uExcludeMaxLoc = -1;
    private static boolean broken;
    private static long retryAt;
    private static int failures;

    private static final Footprint[] RING = new Footprint[MAX_PRINTS];
    private static int ringHead;
    private static final WeakHashMap<Entity, TrackState> TRACKS = new WeakHashMap<>();

    private static final class Footprint {
        double x, y, z;
        float yawRad, depth, side, scale;
        long createdNs;
    }

    private static final class TrackState {
        double lastX, lastZ, accumDist;
        boolean wasOnGround = true;
        boolean leftNext;
        boolean init;
    }

    private SnowSurfacePass() {
    }

    public static void clear() {
        for (int i = 0; i < MAX_PRINTS; i++) {
            RING[i] = null;
        }
        TRACKS.clear();
        ringHead = 0;
    }

    /** Records footsteps &amp; jump landings for the player and nearby entities each client tick. */
    public static void tick(MinecraftClient mc, Ambience amb) {
        if (mc.player == null || mc.world == null || !amb.snowFootprintsActive()) {
            return;
        }
        long now = System.nanoTime();
        recordEntityStep(mc, mc.player, amb, now, true);

        int budget = Optimazer.isLowPower() ? 3 : 8;
        int seen = 0;
        for (Entity e : mc.world.getEntities()) {
            if (seen >= budget) {
                break;
            }
            if (e == mc.player || !(e instanceof LivingEntity) || e.isInvisible()) {
                continue;
            }
            if (e.squaredDistanceTo(mc.player) > 28.0 * 28.0) {
                continue;
            }
            seen++;
            recordEntityStep(mc, e, amb, now, e instanceof PlayerEntity);
        }
    }

    private static void recordEntityStep(MinecraftClient mc, Entity e, Ambience amb, long now, boolean isPlayer) {
        TrackState st = TRACKS.computeIfAbsent(e, k -> new TrackState());
        double px = e.getX();
        double py = e.getY();
        double pz = e.getZ();
        if (!st.init) {
            st.lastX = px;
            st.lastZ = pz;
            st.wasOnGround = e.isOnGround();
            st.init = true;
            return;
        }
        boolean onGround = e.isOnGround();
        double dx = px - st.lastX;
        double dz = pz - st.lastZ;
        double step = Math.hypot(dx, dz);
        st.lastX = px;
        st.lastZ = pz;

        // Exact collision-top height so footprints land precisely on snow layers (0.125), slabs (0.5), paths (0.9375) & full blocks (1.0)
        BlockPos below = BlockPos.ofFloored(px, py - 0.08, pz);
        BlockState bs = mc.world.getBlockState(below);
        net.minecraft.util.shape.VoxelShape shape = bs.getCollisionShape(mc.world, below);
        double surfaceY;
        if (!shape.isEmpty()) {
            surfaceY = below.getY() + shape.getMax(net.minecraft.util.math.Direction.Axis.Y);
        } else {
            BlockPos below2 = below.down();
            BlockState bs2 = mc.world.getBlockState(below2);
            net.minecraft.util.shape.VoxelShape shape2 = bs2.getCollisionShape(mc.world, below2);
            if (shape2.isEmpty()) {
                st.wasOnGround = onGround;
                return;
            }
            surfaceY = below2.getY() + shape2.getMax(net.minecraft.util.math.Direction.Axis.Y);
        }
        if (onGround && !st.wasOnGround) {
            float yaw = (float) Math.toRadians(-e.getYaw() + 180f);
            float scale = isPlayer ? 1.0f : Math.max(0.72f, Math.min(1.25f, e.getWidth() * 1.4f));
            double rx = Math.cos(yaw) * 0.125;
            double rz = -Math.sin(yaw) * 0.125;
            pushPrint(px - rx, surfaceY, pz - rz, yaw, 1.35f, -1f, scale, now);
            pushPrint(px + rx, surfaceY, pz + rz, yaw, 1.35f, 1f, scale, now);
            st.accumDist = 0.0;
        } else if (onGround && step > 0.002 && step < 3.5) {
            st.accumDist += step;
            double stride = isPlayer ? (e.isSprinting() ? 0.56 : e.isSneaking() ? 0.42 : 0.48) : 0.62;
            if (st.accumDist >= stride) {
                st.accumDist %= stride;
                float yaw = (float) Math.atan2(dx, dz);
                float side = st.leftNext ? -1f : 1f;
                st.leftNext = !st.leftNext;
                float lateral = 0.12f * side;
                double ox = Math.cos(yaw) * lateral;
                double oz = -Math.sin(yaw) * lateral;
                float depth = e.isSprinting() ? 1.15f : e.isSneaking() ? 0.65f : 0.92f;
                float scale = isPlayer ? 1.0f : Math.max(0.72f, Math.min(1.25f, e.getWidth() * 1.4f));
                pushPrint(px + ox, surfaceY, pz + oz, yaw, depth, side, scale, now);
                if (isPlayer) {
                    amb.spawnSnowKick(px + ox, surfaceY + 0.02, pz + oz, e.isSprinting());
                }
            }
        }
        st.wasOnGround = onGround;
    }

    private static void pushPrint(double x, double y, double z, float yaw, float depth, float side,
                                  float scale, long now) {
        Footprint fp = RING[ringHead];
        if (fp == null) {
            fp = new Footprint();
            RING[ringHead] = fp;
        }
        fp.x = x;
        fp.y = y;
        fp.z = z;
        fp.yawRad = yaw;
        fp.depth = depth;
        fp.side = side;
        fp.scale = scale;
        fp.createdNs = now;
        ringHead = (ringHead + 1) % MAX_PRINTS;
    }

    public static void render() {
        Ambience amb = Ambience.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !WorldProjection.isReady()
                || (!amb.snowCoverActive() && !amb.snowFootprintsActive() && amb.seasonTintMode() <= 0)) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null || mc.gameRenderer == null) {
            return;
        }
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            return;
        }
        int seasonMode = amb.seasonTintMode();
        float seasonStrength = amb.seasonTintStrength();
        boolean needSnow = amb.snowCoverStrength() > 0.005f || amb.snowFootprintsActive();
        if (!needSnow && (seasonMode <= 0 || seasonStrength <= 0.01f)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0) {
            return;
        }

        long now = System.nanoTime();
        float fadeNs = Math.max(4f, amb.footprintFadeSeconds()) * 1_000_000_000f;
        int limit = Math.min(MAX_PRINTS, Optimazer.maxSnowFootprints());
        int count = 0;
        POS_BUF.clear();
        META_BUF.clear();
        if (amb.snowFootprintsActive()) {
            for (int step = 0; step < MAX_PRINTS && count < limit; step++) {
                int idx = (ringHead - 1 - step + MAX_PRINTS * 2) % MAX_PRINTS;
                Footprint fp = RING[idx];
                if (fp == null) {
                    continue;
                }
                float age = (now - fp.createdNs) / fadeNs;
                if (age >= 1.0f || age < 0f) {
                    continue;
                }
                POS_BUF.put((float) fp.x).put((float) fp.y).put((float) fp.z).put(fp.yawRad);
                META_BUF.put(age).put(fp.depth).put(fp.side).put(fp.scale);
                count++;
            }
        }
        boolean hasSeason = (seasonMode > 0 && seasonStrength > 0.01f);
        if (amb.snowCoverStrength() <= 0.01f && count == 0 && !hasSeason) {
            return;
        }
        POS_BUF.flip();
        META_BUF.flip();

        STATE.save(3, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND);
        try {
            GlStateBackup.neutral(false);
            if (program == null) {
                program = ShaderProgram.fromResources("zombie:snow_surface",
                        "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/snow_surface.fsh");
                program.bind();
                program.setInt("uDepth", 0);
                program.setInt("uScene", 1);
                program.setInt("uBloodTrail", 2);
                uPrintPosLoc = program.uniform("uPrintPos[0]");
                if (uPrintPosLoc < 0) {
                    uPrintPosLoc = program.uniform("uPrintPos");
                }
                uPrintMetaLoc = program.uniform("uPrintMeta[0]");
                if (uPrintMetaLoc < 0) {
                    uPrintMetaLoc = program.uniform("uPrintMeta");
                }
                uExcludeMinLoc = program.uniform("uExcludeMin[0]");
                if (uExcludeMinLoc < 0) {
                    uExcludeMinLoc = program.uniform("uExcludeMin");
                }
                uExcludeMaxLoc = program.uniform("uExcludeMax[0]");
                if (uExcludeMaxLoc < 0) {
                    uExcludeMaxLoc = program.uniform("uExcludeMax");
                }
                framebuffer = glGenFramebuffers();
                sceneFbo = glGenFramebuffers();
                sceneTex = glGenTextures();
                vertexArray = glGenVertexArrays();
                nearest = glGenSamplers();
                glSamplerParameteri(nearest, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            }
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            if (colorId != validatedColorId || width != validatedWidth || height != validatedHeight) {
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    validatedColorId = 0;
                    return;
                }
                validatedColorId = colorId;
                validatedWidth = width;
                validatedHeight = height;
            }
            // Copy scene colour ONLY when Autumn / Sakura tinting is active (zero cost in Winter or Off!)
            if (seasonMode > 0 && seasonStrength > 0.01f) {
                if (width != sceneW || height != sceneH) {
                    glBindTexture(GL_TEXTURE_2D, sceneTex);
                    glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                    glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                    glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                    glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                    glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, width, height, 0, GL_RGBA, GL_UNSIGNED_BYTE, 0L);
                    glBindFramebuffer(GL_FRAMEBUFFER, sceneFbo);
                    glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, sceneTex, 0);
                    if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                        sceneW = 0;
                        sceneH = 0;
                        return;
                    }
                    sceneW = width;
                    sceneH = height;
                }
                glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
                glBindFramebuffer(GL_DRAW_FRAMEBUFFER, sceneFbo);
                if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE
                        && glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE) {
                    glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
                }
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            }

            glViewport(0, 0, width, height);
            glDepthMask(false);
            glEnable(GL_BLEND);
            glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ZERO, GL_ONE);
            glColorMask(true, true, true, false);
            glBindVertexArray(vertexArray);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, depth.getGlId());
            glBindSampler(0, nearest);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, sceneTex);
            glBindSampler(1, nearest);
            glActiveTexture(GL_TEXTURE2);
            glBindTexture(GL_TEXTURE_2D, seasonMode == 3 ? BloodFlowersPass.trailTexture() : sceneTex);
            glBindSampler(2, 0);

            program.bind();
            WorldProjection.projection().invert(INV_PROJ);
            WorldProjection.view().invert(INV_VIEW);
            glUniformMatrix4fv(program.uniform("uInvProj"), false, INV_PROJ.get(MAT_BUF));
            glUniformMatrix4fv(program.uniform("uInvView"), false, INV_VIEW.get(MAT_BUF));
            program.setVec3("uCamPos", (float) WorldProjection.cameraX(),
                    (float) WorldProjection.cameraY(), (float) WorldProjection.cameraZ());
            program.setFloat("uTime", WorldFx.time());
            program.setFloat("uCover", amb.snowCoverStrength());
            program.setFloat("uSparkle", amb.snowSparkle());
            program.setFloat("uFrost", amb.frostEdges());
            float worldMaxDist = Math.min(512f, Math.max(192f, (mc.options.getViewDistance().getValue() + 2) * 16f));
            program.setFloat("uRadius", worldMaxDist);
            program.setFloat("uLodScale", Optimazer.isLowPower() ? 0.65f : 1.0f);
            program.setFloat("uDepthScale", amb.footprintDepth());
            program.setFloat("uDaylight", amb.daylightFactor(mc.world, WorldProjection.tickDelta()));
            program.setFloat("uFlash", amb.flashStrength());
            program.setInt("uSeasonMode", seasonMode);
            program.setFloat("uSeasonStrength", seasonStrength);
            program.setFloat("uGroundY", amb.fogBaseHeight());
            program.setVec4("uBloodTrailInfo",
                    BloodFlowersPass.trailOriginX(),
                    BloodFlowersPass.trailOriginZ(),
                    BloodFlowersPass.trailInvSize(),
                    seasonMode == 3 ? 1f : 0f);
            float[] sun = amb.effectiveSunDirection(mc.world, WorldProjection.tickDelta());
            program.setVec3("uSunDir", sun[0], sun[1], sun[2]);
            program.setInt("uPrintCount", count);
            if (count > 0) {
                if (uPrintPosLoc >= 0) {
                    glUniform4fv(uPrintPosLoc, POS_BUF);
                }
                if (uPrintMetaLoc >= 0) {
                    glUniform4fv(uPrintMetaLoc, META_BUF);
                }
            }
            int exclCount = collectExcludedEntities(mc, WorldProjection.tickDelta());
            program.setInt("uExcludeCount", exclCount);
            if (exclCount > 0) {
                if (uExcludeMinLoc >= 0) {
                    glUniform4fv(uExcludeMinLoc, EXCL_MIN_BUF);
                }
                if (uExcludeMaxLoc >= 0) {
                    glUniform4fv(uExcludeMaxLoc, EXCL_MAX_BUF);
                }
            }
            glDrawArrays(GL_TRIANGLES, 0, 3);

            glActiveTexture(GL_TEXTURE2);
            glBindSampler(2, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
            glActiveTexture(GL_TEXTURE1);
            glBindSampler(1, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
            glActiveTexture(GL_TEXTURE0);
            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorId = 0;
            LOGGER.error("Snow surface pass failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    /**
     * Collects the local player (slot 0) and nearest visible living/player entities so snow, frost,
     * icicles, blood-flower undergrowth and season recolouring never paint over entity models.
     * Each box's bottom is lifted slightly (+0.045) so snow/carpet right beneath shoes stays intact.
     */
    private static int collectExcludedEntities(MinecraftClient mc, float td) {
        EXCL_MIN_BUF.clear();
        EXCL_MAX_BUF.clear();
        int n = 0;
        if (mc.player != null) {
            double px = mc.player.lastX + (mc.player.getX() - mc.player.lastX) * td;
            double py = mc.player.lastY + (mc.player.getY() - mc.player.lastY) * td;
            double pz = mc.player.lastZ + (mc.player.getZ() - mc.player.lastZ) * td;
            float hw = Math.min(2.0f, mc.player.getWidth() * 0.5f + (mc.player.isGliding() ? 0.36f : 0.20f));
            float h = mc.player.getHeight() + 0.16f;
            EXCL_MIN_BUF.put((float) (px - hw)).put((float) (py + 0.045)).put((float) (pz - hw)).put(0f);
            EXCL_MAX_BUF.put((float) (px + hw)).put((float) (py + h)).put((float) (pz + hw)).put(0f);
            n++;
        }
        if (mc.world != null && mc.player != null) {
            double cx = WorldProjection.cameraX();
            double cy = WorldProjection.cameraY();
            double cz = WorldProjection.cameraZ();
            for (Entity e : mc.world.getEntities()) {
                if (n >= MAX_EXCLUDED) {
                    break;
                }
                if (e == mc.player || !(e instanceof LivingEntity) || !e.isAlive() || e.isInvisible()) {
                    continue;
                }
                if (e.squaredDistanceTo(cx, cy, cz) > 36.0 * 36.0) {
                    continue;
                }
                double ex = e.lastX + (e.getX() - e.lastX) * td;
                double ey = e.lastY + (e.getY() - e.lastY) * td;
                double ez = e.lastZ + (e.getZ() - e.lastZ) * td;
                float hw = Math.min(3.5f, e.getWidth() * 0.5f + 0.14f);
                float h = e.getHeight() + 0.14f;
                EXCL_MIN_BUF.put((float) (ex - hw)).put((float) (ey + 0.045)).put((float) (ez - hw)).put(0f);
                EXCL_MAX_BUF.put((float) (ex + hw)).put((float) (ey + h)).put((float) (ez + hw)).put(0f);
                n++;
            }
        }
        EXCL_MIN_BUF.flip();
        EXCL_MAX_BUF.flip();
        return n;
    }
}
