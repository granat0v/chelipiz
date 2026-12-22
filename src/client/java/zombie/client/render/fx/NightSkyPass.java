package zombie.client.render.fx;

import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL33C.*;

/** Fullscreen additive pass of {@link NightSky} over the sky pixels, right after the world. */
public final class NightSkyPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/NightSky");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final FloatBuffer MAT_BUF = org.lwjgl.system.MemoryUtil.memAllocFloat(16);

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
    private static long start = System.nanoTime();
    /** End of the environmental fog (water, blindness, weather haze) of this frame; huge when there is none. */
    private static float environmentalEnd = 1.0e9f;

    private NightSkyPass() {
    }

    public static void captureFog(float envEnd) {
        environmentalEnd = envEnd;
    }

    public static void render() {
        Ambience amb = Ambience.active();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !amb.nightSkyActive() || !WorldProjection.isReady() || AmbienceSkyPass.replacesSky()) {
            return;
        }
        float night = amb.nightSkyFactor(WorldProjection.tickDelta(), environmentalEnd);
        if (night <= 0.002f) {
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
                program = ShaderProgram.fromResources("zombie:night_sky", "assets/zombie/fx/fullscreen.vsh",
                        "assets/zombie/fx/night_sky.fsh", "#define LOOP_MAX 3");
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
            glBlendFuncSeparate(GL_ONE, GL_ONE, GL_ZERO, GL_ONE);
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
            program.setFloat("uTime", (float) ((System.nanoTime() - start) / 1.0e9 % 100000.0));
            program.setFloat("uNight", night);
            program.setFloat("uStars", amb.nsStars());
            program.setFloat("uDensity", amb.nsDensity());
            program.setFloat("uNebula", amb.nsNebula());
            program.setFloat("uMeteors", amb.nsMeteors());
            program.setFloat("uTwinkle", amb.nsTwinkle());
            program.setFloat("uRotation", amb.nsRotation());
            int a = amb.nsColorA();
            int b = amb.nsColorB();
            program.setVec3("uColA", ((a >> 16) & 0xFF) / 255f, ((a >> 8) & 0xFF) / 255f, (a & 0xFF) / 255f);
            program.setVec3("uColB", ((b >> 16) & 0xFF) / 255f, ((b >> 8) & 0xFF) / 255f, (b & 0xFF) / 255f);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorRef = null;
            LOGGER.error("Night sky failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }
}
