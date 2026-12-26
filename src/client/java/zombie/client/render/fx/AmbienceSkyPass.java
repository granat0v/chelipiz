package zombie.client.render.fx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;

import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Half-resolution procedural 3D sky pass for {@link Ambience}: renders expensive skies
 * (Black Hole Gargantua, Sandstorm, Blizzard, Morning Dawn, Aurora Borealis, Blood Eclipse,
 * Sakura Dawn, Tokyo Rain, Amber Sunset, Bloody Sun, etc.) at 1/2&times;1/2 (or 1/3 on low power)
 * with a 5-tap depth-aware early-out, then composites onto the full framebuffer using a
 * razor-sharp depth mask so block silhouettes stay crisp while GPU cost drops ~4-9&times;.
 */
public final class AmbienceSkyPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/AmbienceSky");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final FloatBuffer MAT_BUF = MemoryUtil.memAllocFloat(16);

    private static ShaderProgram program;
    private static ShaderProgram composite;
    private static int framebuffer;
    private static int skyFbo;
    private static int skyTex;
    private static int skyW;
    private static int skyH;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static int nearest;
    private static int linear;
    private static boolean broken;
    private static boolean probeDone; // DIAG (temporary)
    private static boolean probe2Done; // DIAG (temporary)
    private static boolean probe3Done; // DIAG (temporary)
    private static int probeFrames; // DIAG (temporary)
    private static long retryAt;
    private static int failures;

    private static float fogR = 0.5f, fogG = 0.6f, fogB = 0.7f;

    private AmbienceSkyPass() {
    }

    public static void captureFogColor(float r, float g, float b) {
        fogR = r;
        fogG = g;
        fogB = b;
    }

    // Static-camera skip state (menus reuse last frame's sky texture)
    private static double lastSkipX, lastSkipY, lastSkipZ;
    private static float lastSkipYaw, lastSkipStrength;
    private static int lastSkipMode;
    private static boolean hasSkipState;

    private static int effectiveSkyDiv() {
        return FrameGovernor.skyDiv();
    }

    /** In menus the camera is static: reuse last frame's sky texture instead of re-raymarching it. */
    private static boolean skyStaticSkip(Ambience amb, int mode, float strength) {
        if (!FrameGovernor.staticPassSkip() || skyW <= 0) {
            return false;
        }
        MinecraftClient mcI = MinecraftClient.getInstance();
        boolean inMenu = mcI.currentScreen != null
                || (mcI.getWindow() != null && mcI.getWindow().isMinimized());
        if (!inMenu) {
            hasSkipState = false;
            return false;
        }
        double cx = WorldProjection.cameraX(), cy = WorldProjection.cameraY(), cz = WorldProjection.cameraZ();
        float yaw = amb.skyYawRad();
        boolean same = hasSkipState && mode == lastSkipMode
                && Math.abs(strength - lastSkipStrength) < 0.01f
                && Math.abs(cx - lastSkipX) < 0.05 && Math.abs(cy - lastSkipY) < 0.05
                && Math.abs(cz - lastSkipZ) < 0.05 && Math.abs(yaw - lastSkipYaw) < 0.003f;
        if (!same) {
            lastSkipX = cx;
            lastSkipY = cy;
            lastSkipZ = cz;
            lastSkipYaw = yaw;
            lastSkipMode = mode;
            lastSkipStrength = strength;
            hasSkipState = true;
        }
        return same;
    }

    /** True while Ambience owns the entire sky dome so NightSky should stay out of the way. */
    public static boolean replacesSky() {
        Ambience amb = Ambience.active();
        return amb != null && amb.skyMode() != 0 && amb.skyStrength() > 0.25f;
    }

    public static void render() {
        if (!probe3Done && ++probeFrames > 30) { // DIAG PROBE3 (temporary): framebuffer state at frame start
            probe3Done = true;
            try {
                MinecraftClient mc0 = MinecraftClient.getInstance();
                if (mc0 != null && mc0.getFramebuffer() != null) {
                    int w0 = mc0.getFramebuffer().textureWidth, h0 = mc0.getFramebuffer().textureHeight;
                    java.nio.ByteBuffer px3 = MemoryUtil.memAlloc(4);
                    glReadPixels(Math.min(10, w0 - 1), Math.max(0, h0 - 6), 1, 1, GL_RGBA, GL_UNSIGNED_BYTE, px3);
                    LOGGER.warn("SKYPROBE3 frameStart pixel=({},{},{},{}) w={} h={}",
                            px3.get(0) & 0xFF, px3.get(1) & 0xFF, px3.get(2) & 0xFF, px3.get(3) & 0xFF, w0, h0);
                    MemoryUtil.memFree(px3);
                }
            } catch (Throwable t) {
                LOGGER.warn("SKYPROBE3 failed", t);
            }
        }
        Ambience amb = Ambience.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !WorldProjection.isReady()) {
            return;
        }
        int mode = amb.skyMode();
        float strength = amb.skyStrength();
        if (mode == 0 || strength <= 0.002f) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0) {
            return;
        }

        CrashBreadcrumb.mark("sky");
        STATE.save(2, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND);
        try {
            GlStateBackup.neutral(false);
            if (program == null) {
                program = ShaderProgram.fromResources("zombie:ambience_sky",
                        "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/ambience_sky.fsh");
                program.bind();
                program.setInt("uDepth", 0);
                composite = ShaderProgram.fromResources("zombie:ambience_sky_comp",
                        "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/ambience_sky_comp.fsh");
                composite.bind();
                composite.setInt("uSky", 0);
                composite.setInt("uDepth", 1);
                framebuffer = glGenFramebuffers();
                skyFbo = glGenFramebuffers();
                skyTex = glGenTextures();
                vertexArray = glGenVertexArrays();
                nearest = glGenSamplers();
                glSamplerParameteri(nearest, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                linear = glGenSamplers();
                glSamplerParameteri(linear, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
                glSamplerParameteri(linear, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
                glSamplerParameteri(linear, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glSamplerParameteri(linear, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            }

            // Full-res at governor level 0; the frame-time governor halves it under sustained load
            int div = effectiveSkyDiv();
            int rw = Math.max(1, width / div);
            int rh = Math.max(1, height / div);
            if (rw != skyW || rh != skyH) {
                glBindTexture(GL_TEXTURE_2D, skyTex);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, rw, rh, 0, GL_RGBA, GL_UNSIGNED_BYTE, 0L);
                glBindFramebuffer(GL_FRAMEBUFFER, skyFbo);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, skyTex, 0);
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    skyW = 0;
                    skyH = 0;
                    return;
                }
                skyW = rw;
                skyH = rh;
            }

            // Pass 1: procedural sky raymarch into half-res target (depth-culled inside caves/houses).
            // In menus (static camera) last frame's texture is reused; pass 2 below still composites it.
            boolean skipPass1 = skyStaticSkip(amb, mode, strength);
            if (!skipPass1) {
            glBindFramebuffer(GL_FRAMEBUFFER, skyFbo);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                CrashBreadcrumb.mark("sky1-incomplete");
                skyW = 0;
                skyH = 0;
            } else {
            glViewport(0, 0, rw, rh);
            glDepthMask(false);
            glDisable(GL_BLEND);
            glColorMask(true, true, true, true);
            glBindVertexArray(vertexArray);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, depth.getGlId());
            glBindSampler(0, nearest);

            program.bind();
            INV_PROJ.set(WorldProjection.projectionInverse());
            INV_VIEW.set(WorldProjection.viewInverse());
            glUniformMatrix4fv(program.uniform("uInvProj"), false, INV_PROJ.get(MAT_BUF));
            glUniformMatrix4fv(program.uniform("uInvView"), false, INV_VIEW.get(MAT_BUF));
            program.setFloat("uTime", WorldFx.time());
            program.setInt("uMode", mode);
            program.setFloat("uStrength", strength);
            program.setFloat("uYaw", amb.skyYawRad());
            program.setFloat("uFlash", amb.flashStrength());
            float[] skySun = mc.world != null ? amb.effectiveSunDirection(mc.world, WorldProjection.tickDelta()) : new float[]{0f, 1f, 0f};
            program.setVec3("uSunDir", skySun[0], skySun[1], skySun[2]);
            program.setFloat("uDayPhase", amb.skyDayPhase());
            program.setFloat("uCloudCover", amb.skyCloudCover());
            program.setFloat("uGlareStrength", amb.sunGlareStrength());
            program.setFloat("uCloudSteps", FrameGovernor.cloudSteps());
            program.setVec3("uFogColor", fogR, fogG, fogB);
            program.setVec3("uFogColor", 1.0f, 0.0f, 1.0f); // DIAG JAVA MARKER (temporary)
            program.setVec3("uCamPos", (float) WorldProjection.cameraX(),
                    (float) WorldProjection.cameraY(), (float) WorldProjection.cameraZ());
            program.setVec2("uTexel", 1f / rw, 1f / rh);
            CrashBreadcrumb.mark("sky1");
            glDrawArrays(GL_TRIANGLES, 0, 3);
            if (!probeDone) { // DIAG PROBE (temporary): read back pass1 output once
                probeDone = true;
                int err = glGetError();
                java.nio.ByteBuffer px = MemoryUtil.memAlloc(4);
                glReadPixels(Math.min(10, rw - 1), Math.max(0, rh - 6), 1, 1, GL_RGBA, GL_UNSIGNED_BYTE, px);
                LOGGER.warn("SKYPROBE pass1 err={} pixel=({},{},{},{}) rw={} rh={} skyW={} skyH={}",
                        err, px.get(0) & 0xFF, px.get(1) & 0xFF, px.get(2) & 0xFF, px.get(3) & 0xFF, rw, rh, skyW, skyH);
                MemoryUtil.memFree(px);
            }
            }
            }

            CrashBreadcrumb.mark("skyP2");
            // Pass 2: composite onto main framebuffer with exact full-res depth mask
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
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                CrashBreadcrumb.mark("sky2-incomplete");
                validatedColorId = 0;
                return;
            }
            CrashBreadcrumb.mark("sky2");
            glViewport(0, 0, width, height);
            glEnable(GL_BLEND);
            glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ZERO, GL_ONE);
            glColorMask(true, true, true, false);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, skyTex);
            glBindSampler(0, linear);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, depth.getGlId());
            glBindSampler(1, nearest);

            composite.bind();
            composite.setFloat("uStrength", strength);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            if (!probe2Done) { // DIAG PROBE2 (temporary): read main FB sky pixel after composite
                probe2Done = true;
                int err2 = glGetError();
                java.nio.ByteBuffer px2 = MemoryUtil.memAlloc(4);
                glReadPixels(Math.min(10, width - 1), Math.max(0, height - 6), 1, 1, GL_RGBA, GL_UNSIGNED_BYTE, px2);
                LOGGER.warn("SKYPROBE2 mainFB err={} pixel=({},{},{},{}) w={} h={} strength={}",
                        err2, px2.get(0) & 0xFF, px2.get(1) & 0xFF, px2.get(2) & 0xFF, px2.get(3) & 0xFF, width, height, strength);
                MemoryUtil.memFree(px2);
            }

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
            LOGGER.error("Ambience sky pass failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }
}
