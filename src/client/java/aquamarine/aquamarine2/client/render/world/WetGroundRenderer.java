package aquamarine.aquamarine2.client.render.world;

import aquamarine.aquamarine2.client.module.impl.render.WetGround;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Raw-GL pass of {@link WetGround}: runs right after the world is drawn and before the depth buffer is cleared for
 * the hand. The finished frame is copied aside, then {@code wet_ground.fsh} redraws it into the main framebuffer
 * reading the copy, the world depth and the column heights.
 */
public final class WetGroundRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/WetGround");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final long START = System.nanoTime();

    private static ShaderProgram program;
    private static int vertexArray;
    private static int linearSampler;
    private static int nearestSampler;
    private static int copyTexture;
    private static int copyFramebuffer;
    private static int sourceFramebuffer;
    private static int copyWidth;
    private static int copyHeight;
    private static boolean broken;

    private WetGroundRenderer() {
    }

    public static void render() {
        WetGround module = WetGround.active();
        if (broken || module == null || !WorldProjection.isReady() || module.wetness() <= 0.001f) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer framebuffer = mc.getFramebuffer();
        if (!(framebuffer.getColorAttachment() instanceof GlTexture color)
                || !(framebuffer.getDepthAttachment() instanceof GlTexture depth)) {
            return;
        }
        int width = framebuffer.textureWidth;
        int height = framebuffer.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        STATE.save();
        try {
            GlStateBackup.neutral();
            int heights = module.heightmap().texture();
            if (heights == 0) {
                return;
            }
            init();
            ensureCopy(width, height);

            // 1) copy the finished world aside (we read it while writing the main colour buffer)
            glBindFramebuffer(GL_READ_FRAMEBUFFER, sourceFramebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            glBindFramebuffer(GL_DRAW_FRAMEBUFFER, copyFramebuffer);
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);

            // 2) redraw it wet into the main colour buffer
            glBindFramebuffer(GL_FRAMEBUFFER, sourceFramebuffer);
            glViewport(0, 0, width, height);
            glDisable(GL_BLEND);
            glDisable(GL_CULL_FACE);
            glDepthMask(false);
            glColorMask(true, true, true, true);
            glBindVertexArray(vertexArray);

            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, copyTexture);
            glBindSampler(0, linearSampler);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, depth.getGlId());
            glBindSampler(1, nearestSampler);
            glActiveTexture(GL_TEXTURE2);
            glBindTexture(GL_TEXTURE_2D, heights);
            glBindSampler(2, nearestSampler);
            glActiveTexture(GL_TEXTURE0);

            program.bind();
            program.setInt("uScene", 0);
            program.setInt("uDepth", 1);
            program.setInt("uHeights", 2);
            setUniforms(module, width, height);
            glDrawArrays(GL_TRIANGLES, 0, 3);
        } catch (Throwable t) {
            broken = true;
            LOGGER.error("Wet ground is not available on this system", t);
        } finally {
            STATE.restore();
        }
    }

    private static void setUniforms(WetGround module, int width, int height) {
        Matrix4f proj = WorldProjection.projection();
        Matrix4f view = WorldProjection.view();
        proj.invert(INV_PROJ);
        view.invert(INV_VIEW);
        double cx = WorldProjection.cameraX();
        double cy = WorldProjection.cameraY();
        double cz = WorldProjection.cameraZ();
        int bx = (int) Math.floor(cx);
        int by = (int) Math.floor(cy);
        int bz = (int) Math.floor(cz);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            FloatBuffer m = stack.mallocFloat(16);
            glUniformMatrix4fv(program.uniform("uProj"), false, proj.get(m));
            glUniformMatrix4fv(program.uniform("uInvProj"), false, INV_PROJ.get(m));
            glUniformMatrix4fv(program.uniform("uView"), false, view.get(m));
            glUniformMatrix4fv(program.uniform("uInvView"), false, INV_VIEW.get(m));

            WetHeightmap map = module.heightmap();
            program.setVec3("uCamFrac", (float) (cx - bx), (float) (cy - by), (float) (cz - bz));
            glUniform3i(program.uniform("uCamBlock"), bx, by, bz);
            glUniform2i(program.uniform("uHeightOrigin"), map.originX(), map.originZ());
            program.setInt("uHeightSize", map.size());
            program.setVec2("uTexel", 1f / width, 1f / height);

            program.setFloat("uTime", ((System.nanoTime() - START) / 1.0e9f) % 3600f);
            program.setFloat("uWetness", module.wetness());
            program.setFloat("uPuddles", module.puddleCoverage());
            program.setInt("uPuddleShift", module.puddleShift());
            program.setFloat("uRadius", module.radius());
            program.setInt("uReflections", module.reflectionMode());
            program.setInt("uSteps", module.traceSteps());
            program.setInt("uGlossySsr", module.glossyTrace() ? 1 : 0);
            program.setFloat("uRain", module.rainRipples());
            program.setFloat("uWalls", module.walls());
            float[] fog = WorldProjection.fog();
            program.setVec3("uSky", fog[0], fog[1], fog[2]);

            FloatBuffer ripples = stack.mallocFloat(16 * 4);
            int count = WetRipples.fill(ripples, bx, bz, 16);
            ripples.flip();
            program.setInt("uRippleCount", count);
            if (count > 0) {
                glUniform4fv(program.uniform("uRipples"), ripples);
            }
        }
    }

    private static void init() {
        if (program != null) {
            return;
        }
        program = ShaderProgram.fromResources("aquamarine:wet_ground",
                "assets/aquamarine2/fx/fullscreen.vsh", "assets/aquamarine2/fx/wet_ground.fsh");
        vertexArray = glGenVertexArrays();
        linearSampler = glGenSamplers();
        glSamplerParameteri(linearSampler, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glSamplerParameteri(linearSampler, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glSamplerParameteri(linearSampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(linearSampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        nearestSampler = glGenSamplers();
        glSamplerParameteri(nearestSampler, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
        glSamplerParameteri(nearestSampler, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
        glSamplerParameteri(nearestSampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(nearestSampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(nearestSampler, GL_TEXTURE_COMPARE_MODE, GL_NONE);
        sourceFramebuffer = glGenFramebuffers();
        copyFramebuffer = glGenFramebuffers();
    }

    private static void ensureCopy(int width, int height) {
        if (copyTexture != 0 && width == copyWidth && height == copyHeight) {
            return;
        }
        if (copyTexture != 0) {
            glDeleteTextures(copyTexture);
        }
        copyTexture = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, copyTexture);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_BASE_LEVEL, 0);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAX_LEVEL, 0);
        glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, width, height, 0, GL_RGBA, GL_UNSIGNED_BYTE, 0L);
        glBindFramebuffer(GL_FRAMEBUFFER, copyFramebuffer);
        glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, copyTexture, 0);
        if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
            throw new IllegalStateException("wet ground copy target is incomplete");
        }
        copyWidth = width;
        copyHeight = height;
    }
}
