package zombie.client.render.fx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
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

import static org.lwjgl.opengl.GL33C.*;

/**
 * Half-resolution depth-aware volumetric height fog pass driven by {@link Ambience}.
 * Raymarches at 1/2 width &times; 1/2 height (4&times; fewer pixels on GPU) then smoothly composites
 * over the scene framebuffer with hardware bilinear filtering for silky-smooth, blazing-fast fog.
 */
public final class AmbienceFogPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/AmbienceFog");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final FloatBuffer MAT_BUF = MemoryUtil.memAllocFloat(16);

    private static ShaderProgram program;
    private static ShaderProgram composite;
    private static int framebuffer;
    private static int fogFbo;
    private static int fogTex;
    private static int fogW;
    private static int fogH;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static int nearest;
    private static int linear;
    private static boolean broken;
    private static long retryAt;
    private static int failures;

    private AmbienceFogPass() {
    }

    // Static-camera skip state (menus reuse last frame's fog texture)
    private static double lastFogX, lastFogY, lastFogZ;
    private static float lastFogStrength, lastFogDensity;
    private static boolean hasFogSkipState;

    private static boolean fogStaticSkip(Ambience amb) {
        if (!FrameGovernor.staticPassSkip() || fogW <= 0) {
            return false;
        }
        MinecraftClient mcI = MinecraftClient.getInstance();
        boolean inMenu = mcI.currentScreen != null
                || (mcI.getWindow() != null && mcI.getWindow().isMinimized());
        if (!inMenu) {
            hasFogSkipState = false;
            return false;
        }
        double cx = WorldProjection.cameraX(), cy = WorldProjection.cameraY(), cz = WorldProjection.cameraZ();
        float str = amb.volumetricFogStrength();
        float den = amb.fogDensity();
        boolean same = hasFogSkipState
                && Math.abs(cx - lastFogX) < 0.05 && Math.abs(cy - lastFogY) < 0.05
                && Math.abs(cz - lastFogZ) < 0.05
                && Math.abs(str - lastFogStrength) < 0.01f && Math.abs(den - lastFogDensity) < 0.01f;
        if (!same) {
            lastFogX = cx;
            lastFogY = cy;
            lastFogZ = cz;
            lastFogStrength = str;
            lastFogDensity = den;
            hasFogSkipState = true;
        }
        return same;
    }

    private static boolean fogProbeDone; // DIAG (temporary)
    private static boolean fogEndProbeDone; // DIAG (temporary)

    public static void render() {
        if (!fogProbeDone) { // DIAG PROBE (temporary): main FB state right after sky pass
            fogProbeDone = true;
            try {
                MinecraftClient mc0 = MinecraftClient.getInstance();
                if (mc0 != null && mc0.getFramebuffer() != null) {
                    int w0 = mc0.getFramebuffer().textureWidth, h0 = mc0.getFramebuffer().textureHeight;
                    java.nio.ByteBuffer px0 = org.lwjgl.system.MemoryUtil.memAlloc(4);
                    org.lwjgl.opengl.GL11.glReadPixels(Math.min(10, w0 - 1), Math.max(0, h0 - 6), 1, 1,
                            org.lwjgl.opengl.GL11.GL_RGBA, org.lwjgl.opengl.GL11.GL_UNSIGNED_BYTE, px0);
                    LOGGER.warn("FOGPROBE atFogEntry pixel=({},{},{},{})",
                            px0.get(0) & 0xFF, px0.get(1) & 0xFF, px0.get(2) & 0xFF, px0.get(3) & 0xFF);
                    org.lwjgl.system.MemoryUtil.memFree(px0);
                }
            } catch (Throwable t) {
                LOGGER.warn("FOGPROBE failed", t);
            }
        }
        Ambience amb = Ambience.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !amb.volumetricFogActive() || !WorldProjection.isReady()) {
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
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0) {
            return;
        }

        CrashBreadcrumb.mark("fog");
        STATE.save(1, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND);
        try {
            GlStateBackup.neutral(false);
            if (program == null) {
                program = ShaderProgram.fromResources("zombie:ambience_fog",
                        "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/ambience_fog.fsh");
                program.bind();
                program.setInt("uDepth", 0);
                composite = ShaderProgram.fromResources("zombie:ambience_fog_comp",
                        "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/ambience_fog_comp.fsh");
                composite.bind();
                composite.setInt("uFog", 0);
                framebuffer = glGenFramebuffers();
                fogFbo = glGenFramebuffers();
                fogTex = glGenTextures();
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

            // Ensure half-resolution fog texture matches framebuffer aspect (4x fewer raymarched pixels!)
            int q = amb.effectiveFogQuality(Optimazer.fogQuality());
            q = Math.min(q, FrameGovernor.fogQualityCap());
            int div = FrameGovernor.fogDiv();
            int rw = Math.max(1, width / div);
            int rh = Math.max(1, height / div);
            if (rw != fogW || rh != fogH) {
                glBindTexture(GL_TEXTURE_2D, fogTex);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, rw, rh, 0, GL_RGBA, GL_UNSIGNED_BYTE, 0L);
                glBindFramebuffer(GL_FRAMEBUFFER, fogFbo);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, fogTex, 0);
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    fogW = 0;
                    fogH = 0;
                    return;
                }
                fogW = rw;
                fogH = rh;
            }

            // Pass 1: raymarch fog into the governor-resolution texture (no blending, pure overwrite).
            // In menus (static camera) last frame's texture is reused; pass 2 still composites it.
            boolean skipPass1 = fogStaticSkip(amb);
            if (!skipPass1) {
            glBindFramebuffer(GL_FRAMEBUFFER, fogFbo);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                CrashBreadcrumb.mark("fog1-incomplete");
                fogW = 0;
                fogH = 0;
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
            program.setVec3("uCamPos", (float) WorldProjection.cameraX(),
                    (float) WorldProjection.cameraY(), (float) WorldProjection.cameraZ());
            program.setFloat("uTime", WorldFx.time());
            program.setFloat("uStrength", amb.volumetricFogStrength());
            program.setFloat("uFogStart", amb.fogStartDist());
            program.setFloat("uFogEnd", amb.fogEndDist());
            program.setFloat("uFogHeight", amb.fogBaseHeight());
            program.setFloat("uFogFalloff", amb.fogThickness());
            program.setFloat("uDensity", amb.fogDensity());
            program.setFloat("uContrast", amb.fogContrast());
            program.setFloat("uDrift", amb.fogDrift());
            program.setFloat("uWindSpeed", amb.fogWindSpeed());
            program.setFloat("uRays", amb.fogRays());
            program.setFloat("uSunWarmth", amb.fogSunWarmth());
            program.setFloat("uFlash", amb.flashStrength());
            program.setFloat("uCloudCover", amb.skyCloudCover());
            program.setFloat("uSkyYaw", amb.skyYawRad());
            program.setFloat("uGlare", amb.sunGlareStrength());
            program.setFloat("uKeepSpace", amb.keepsDarkSky() ? 1f : 0f);
            float viewDist = mc.options == null ? 128f : mc.options.getClampedViewDistance() * 16f;
            program.setFloat("uViewDist", viewDist);
            program.setFloat("uDaylight", amb.daylightFactor(mc.world, WorldProjection.tickDelta()));
            program.setInt("uFogStyle", amb.fogStyleIndex());
            program.setInt("uQuality", q);
            program.setVec2("uWindDir", amb.windDirX(), amb.windDirZ());
            float[] sun = amb.effectiveSunDirection(mc.world, WorldProjection.tickDelta());
            program.setVec3("uSunDir", sun[0], sun[1], sun[2]);
            program.setVec3("uFogColor", amb.fogR(), amb.fogG(), amb.fogB());
            program.setVec3("uScatterColor", amb.scatterR(), amb.scatterG(), amb.scatterB());
            if (mc.player != null && !mc.options.getPerspective().isFirstPerson()) {
                float td = WorldProjection.tickDelta();
                double px = mc.player.lastX + (mc.player.getX() - mc.player.lastX) * td;
                double py = mc.player.lastY + (mc.player.getY() - mc.player.lastY) * td;
                double pz = mc.player.lastZ + (mc.player.getZ() - mc.player.lastZ) * td;
                float hw = Math.min(2.0f, mc.player.getWidth() * 0.5f + (mc.player.isGliding() ? 0.36f : 0.20f));
                float h = mc.player.getHeight() + 0.16f;
                program.setVec4("uPlayerMin", (float) (px - hw), (float) (py + 0.045), (float) (pz - hw), 1f);
                program.setVec4("uPlayerMax", (float) (px + hw), (float) (py + h), (float) (pz + hw), 1f);
            } else {
                program.setVec4("uPlayerMin", 0f, 0f, 0f, 0f);
                program.setVec4("uPlayerMax", 0f, 0f, 0f, 0f);
            }
            CrashBreadcrumb.mark("fog1");
            glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            }

            // Pass 2: composite half-res fog onto full-res framebuffer with smooth bilinear filter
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
                CrashBreadcrumb.mark("fog2-incomplete");
                validatedColorId = 0;
                return;
            }
            CrashBreadcrumb.mark("fog2");
            glViewport(0, 0, width, height);
            glEnable(GL_BLEND);
            glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ZERO, GL_ONE);
            glColorMask(true, true, true, false);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, fogTex);
            glBindSampler(0, linear);
            composite.bind();
            glDrawArrays(GL_TRIANGLES, 0, 3);

            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorId = 0;
            LOGGER.error("Ambience fog pass failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
            if (!fogEndProbeDone) { // DIAG PROBE (temporary)
                fogEndProbeDone = true;
                try {
                    MinecraftClient mc1 = MinecraftClient.getInstance();
                    if (mc1 != null && mc1.getFramebuffer() != null) {
                        int w1 = mc1.getFramebuffer().textureWidth, h1 = mc1.getFramebuffer().textureHeight;
                        java.nio.ByteBuffer px1 = org.lwjgl.system.MemoryUtil.memAlloc(4);
                        org.lwjgl.opengl.GL11.glReadPixels(Math.min(10, w1 - 1), Math.max(0, h1 - 6), 1, 1,
                                org.lwjgl.opengl.GL11.GL_RGBA, org.lwjgl.opengl.GL11.GL_UNSIGNED_BYTE, px1);
                        LOGGER.warn("FOGPROBE atFogEnd pixel=({},{},{},{})",
                                px1.get(0) & 0xFF, px1.get(1) & 0xFF, px1.get(2) & 0xFF, px1.get(3) & 0xFF);
                        org.lwjgl.system.MemoryUtil.memFree(px1);
                    }
                } catch (Throwable t) {
                    LOGGER.warn("FOGPROBE end failed", t);
                }
            }
        }
    }
}
