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
 * Full-screen depth-aware volumetric height fog pass driven by {@link Ambience}.
 * Uses Beer-Lambert optical depth, height falloff, wind-drifting 3D fBM mist banks,
 * Henyey-Greenstein sun/moon scatter and lightning flash illumination.
 */
public final class AmbienceFogPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/AmbienceFog");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final FloatBuffer MAT_BUF = MemoryUtil.memAllocFloat(16);

    private static ShaderProgram program;
    private static int framebuffer;
    private static GlTexture validatedColorRef;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static int nearest;
    private static boolean broken;
    private static long retryAt;
    private static int failures;

    private AmbienceFogPass() {
    }

    public static void render() {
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

        STATE.save(1, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND
                | GlStateBackup.FLAG_CULL | GlStateBackup.FLAG_STENCIL);
        try {
            GlStateBackup.neutral(false);
            if (program == null) {
                program = ShaderProgram.fromResources("zombie:ambience_fog",
                        "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/ambience_fog.fsh");
                program.bind();
                program.setInt("uDepth", 0);
                framebuffer = glGenFramebuffers();
                vertexArray = glGenVertexArrays();
                nearest = glGenSamplers();
                glSamplerParameteri(nearest, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            }
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            if (color != validatedColorRef || colorId != validatedColorId
                    || width != validatedWidth || height != validatedHeight) {
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    validatedColorRef = null;
                    return;
                }
                validatedColorRef = color;
                validatedColorId = colorId;
                validatedWidth = width;
                validatedHeight = height;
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

            program.bind();
            WorldProjection.projection().invert(INV_PROJ);
            WorldProjection.view().invert(INV_VIEW);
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
            program.setFloat("uDrift", amb.fogDrift());
            program.setFloat("uRays", amb.fogRays());
            program.setFloat("uFlash", amb.flashStrength());
            program.setFloat("uKeepSpace", amb.keepsDarkSky() ? 1f : 0f);
            float viewDist = mc.options == null ? 128f : mc.options.getClampedViewDistance() * 16f;
            program.setFloat("uViewDist", viewDist);
            program.setFloat("uDaylight", amb.daylightFactor(mc.world, WorldProjection.tickDelta()));
            program.setInt("uFogStyle", amb.fogStyleIndex());
            program.setInt("uQuality", Optimazer.fogQuality());
            program.setVec2("uWindDir", amb.windDirX(), amb.windDirZ());
            float[] sun = amb.effectiveSunDirection(mc.world, WorldProjection.tickDelta());
            program.setVec3("uSunDir", sun[0], sun[1], sun[2]);
            program.setVec3("uFogColor", amb.fogR(), amb.fogG(), amb.fogB());
            program.setVec3("uScatterColor", amb.scatterR(), amb.scatterG(), amb.scatterB());
            glDrawArrays(GL_TRIANGLES, 0, 3);

            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorRef = null;
            LOGGER.error("Ambience fog pass failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }
}
