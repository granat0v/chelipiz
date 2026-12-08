package aquamarine.aquamarine2.client.render.fx;

import aquamarine.aquamarine2.client.module.impl.visual.NightSky;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
import aquamarine.aquamarine2.client.render.world.WorldProjection;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL33C.*;

/** Fullscreen additive pass of {@link NightSky} over the sky pixels, right after the world. */
public final class NightSkyPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/NightSky");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();

    private static ShaderProgram program;
    private static int framebuffer;
    private static int vertexArray;
    private static int nearest;
    private static boolean broken;
    private static long start = System.nanoTime();
    /** End of the environmental fog (water, blindness, weather haze) of this frame; huge when there is none. */
    private static float environmentalEnd = 1.0e9f;

    private NightSkyPass() {
    }

    public static void captureFog(float envEnd) {
        environmentalEnd = envEnd;
    }

    public static void render() {
        NightSky module = NightSky.active();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken || module == null || !WorldProjection.isReady()) {
            return;
        }
        float night = module.night(WorldProjection.tickDelta(), environmentalEnd);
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
        STATE.save();
        try {
            GlStateBackup.neutral();
            if (program == null) {
                program = ShaderProgram.fromResources("aquamarine:night_sky", "assets/aquamarine2/fx/fullscreen.vsh",
                        "assets/aquamarine2/fx/night_sky.fsh", "#define LOOP_MAX 3");
                framebuffer = glGenFramebuffers();
                vertexArray = glGenVertexArrays();
                nearest = glGenSamplers();
                glSamplerParameteri(nearest, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glSamplerParameteri(nearest, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            }
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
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
            program.setInt("uDepth", 0);
            WorldProjection.projection().invert(INV_PROJ);
            WorldProjection.view().invert(INV_VIEW);
            try (MemoryStack stack = MemoryStack.stackPush()) {
                FloatBuffer buf = stack.mallocFloat(16);
                glUniformMatrix4fv(program.uniform("uInvProj"), false, INV_PROJ.get(buf));
                glUniformMatrix4fv(program.uniform("uInvView"), false, INV_VIEW.get(buf));
            }
            program.setFloat("uTime", (float) ((System.nanoTime() - start) / 1.0e9 % 100000.0));
            program.setFloat("uNight", night);
            program.setFloat("uStars", module.stars());
            program.setFloat("uDensity", module.density());
            program.setFloat("uNebula", module.nebula());
            program.setFloat("uMeteors", module.meteors());
            program.setFloat("uTwinkle", module.twinkle());
            program.setFloat("uRotation", module.rotation());
            int a = module.colorA();
            int b = module.colorB();
            program.setVec3("uColA", ((a >> 16) & 0xFF) / 255f, ((a >> 8) & 0xFF) / 255f, (a & 0xFF) / 255f);
            program.setVec3("uColB", ((b >> 16) & 0xFF) / 255f, ((b >> 8) & 0xFF) / 255f, (b & 0xFF) / 255f);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            LOGGER.error("Night sky is not available on this system", t);
        } finally {
            STATE.restore();
        }
    }
}
