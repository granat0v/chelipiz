package zombie.client.render.fx;

import zombie.client.module.impl.render.BetterMinecraft;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.RenderTarget;
import zombie.client.render.gl.ShaderProgram;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Fullscreen post-processing pass for BetterMinecraft: saturation only. Copies the live
 * framebuffer colour attachment into a scratch target with a direct blit, then renders back
 * over the colour attachment via {@code screen_post.fsh}. Fully restores GL
 * texture/sampler/buffer/framebuffer state (including {@code GL_FRAMEBUFFER_SRGB}) so nothing
 * downstream breaks or turns black.
 */
public final class ScreenPost {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/ScreenPost");
    private static final int SAVE_FLAGS = GlStateBackup.FLAG_ARRAY_BUFFER
            | GlStateBackup.FLAG_BLEND
            | GlStateBackup.FLAG_CULL
            | GlStateBackup.FLAG_STENCIL;
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget SCENE = new RenderTarget();
    private static int framebuffer;
    private static GlTexture validatedColorRef;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static int sampler;
    private static int depthSampler;
    private static boolean broken;
    private static boolean loggedError;
    private static long retryAt;
    private static int failures;

    private ScreenPost() {
    }

    /** Runs the shared pass when BetterMinecraft or Ambience asks for it; a no-op otherwise. */
    public static void render() {
        BetterMinecraft bm = BetterMinecraft.active();
        Ambience amb = Ambience.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        boolean bmOn = bm != null && bm.postActive();
        boolean ambOn = amb != null && amb.postActive();
        if (broken || (!bmOn && !ambOn)) {
            return;
        }
        if (ambOn) {
            amb.tickPost();
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0) {
            return;
        }

        // Clear any stale GL error before diagnosing our pass
        while (glGetError() != GL_NO_ERROR) {
        }

        STATE.save(2, SAVE_FLAGS);
        try {
            GlStateBackup.neutral(false);
            glDisable(GL_SCISSOR_TEST);
            glDisable(GL_STENCIL_TEST);
            glDisable(GL_DEPTH_TEST);
            glDisable(GL_CULL_FACE);
            glDisable(GL_BLEND);

            init();
            SCENE.ensureSize(width, height);

            // Attach Minecraft's colour texture to our helper FBO and copy it into SCENE
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            glReadBuffer(GL_COLOR_ATTACHMENT0);
            if (color != validatedColorRef || colorId != validatedColorId
                    || width != validatedWidth || height != validatedHeight) {
                int status = glCheckFramebufferStatus(GL_READ_FRAMEBUFFER);
                if (status != GL_FRAMEBUFFER_COMPLETE) {
                    LOGGER.error("ScreenPost read FBO incomplete: 0x{} (colorId={}, {}x{})",
                            Integer.toHexString(status), colorId, width, height);
                    validatedColorRef = null;
                    return;
                }
                validatedColorRef = color;
                validatedColorId = colorId;
                validatedWidth = width;
                validatedHeight = height;
            }

            SCENE.bindAsOutput();
            glDrawBuffer(GL_COLOR_ATTACHMENT0);
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glReadBuffer(GL_COLOR_ATTACHMENT0);
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);

            int blitErr = glGetError();
            if (blitErr != GL_NO_ERROR) {
                if (!loggedError) {
                    loggedError = true;
                    LOGGER.error("ScreenPost blit failed: GL error 0x{} (colorId={}, {}x{})",
                            Integer.toHexString(blitErr), colorId, width, height);
                }
                return;
            }

            // Draw the processed image back over Minecraft's colour attachment
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glDrawBuffer(GL_COLOR_ATTACHMENT0);
            glViewport(0, 0, width, height);
            glDepthMask(false);
            glColorMask(true, true, true, false);
            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glBindVertexArray(vertexArray);

            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, SCENE.texture());
            glBindSampler(0, sampler);

            int depthId = (target.getDepthAttachment() instanceof GlTexture dt) ? dt.getGlId() : 0;
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, depthId);
            glBindSampler(1, depthSampler);
            glActiveTexture(GL_TEXTURE0);

            ShaderProgram program = BetterMinecraft.program();
            program.bind();
            program.setInt("uScene", 0);
            program.setInt("uDepth", 1);
            program.setFloat("uSaturation", bmOn ? bm.saturation() : 1f);
            if (ambOn) {
                program.setFloat("uAmbStrength", amb.postStrength());
                program.setFloat("uTime", WorldFx.time());
                program.setFloat("uAmbSat", amb.sat());
                program.setFloat("uContrast", amb.contrast());
                program.setFloat("uFade", amb.fade());
                program.setVec3("uShadowTint", amb.shR(), amb.shG(), amb.shB());
                program.setVec3("uHighlightTint", amb.hiR(), amb.hiG(), amb.hiB());
                program.setVec3("uTintColor", amb.tintR(), amb.tintG(), amb.tintB());
                program.setFloat("uTintAmount", amb.tintAmount());
                program.setFloat("uShafts", amb.shafts());
                program.setVec3("uShaftColor", amb.shaftR(), amb.shaftG(), amb.shaftB());
                float[] sProj = amb.projectedSun(mc.world, zombie.client.render.world.WorldProjection.tickDelta());
                program.setVec2("uSunUv", sProj[0], sProj[1]);
                program.setFloat("uSunFacing", sProj[2]);
                program.setFloat("uVignette", amb.vignette());
                program.setVec3("uVignetteColor", amb.vigR(), amb.vigG(), amb.vigB());
                program.setFloat("uGrain", amb.grain());
                program.setFloat("uChromatic", amb.chromatic());
                program.setFloat("uHaze", amb.haze());
                program.setVec3("uHazeColor", amb.hazeR(), amb.hazeG(), amb.hazeB());
                program.setFloat("uFlash", amb.flashStrength());
            } else {
                program.setFloat("uAmbStrength", 0f);
                program.setFloat("uChromatic", 0f);
                program.setFloat("uHaze", 0f);
                program.setFloat("uFlash", 0f);
                program.setFloat("uSunFacing", 0f);
            }
            glDrawArrays(GL_TRIANGLES, 0, 3);

            int drawErr = glGetError();
            if (drawErr != GL_NO_ERROR && !loggedError) {
                loggedError = true;
                LOGGER.error("ScreenPost draw failed: GL error 0x{} (colorId={}, {}x{})",
                        Integer.toHexString(drawErr), colorId, width, height);
            }
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorRef = null;
            LOGGER.error("Screen post-processing failed (attempt {})", failures, t);
        } finally {
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, 0);
            glBindSampler(1, 0);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, 0);
            glBindSampler(0, 0);
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    private static void init() {
        if (framebuffer != 0) {
            return;
        }
        framebuffer = glGenFramebuffers();
        vertexArray = glGenVertexArrays();
        sampler = glGenSamplers();
        glSamplerParameteri(sampler, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        depthSampler = glGenSamplers();
        glSamplerParameteri(depthSampler, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
        glSamplerParameteri(depthSampler, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
        glSamplerParameteri(depthSampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(depthSampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
    }
}
