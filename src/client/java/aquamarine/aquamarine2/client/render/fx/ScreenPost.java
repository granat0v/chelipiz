package aquamarine.aquamarine2.client.render.fx;

import aquamarine.aquamarine2.client.module.impl.render.BetterMinecraft;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.RenderTarget;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.FloatBuffer;
import org.lwjgl.system.MemoryStack;

import static org.lwjgl.opengl.GL33C.*;

/**
 * The screen post-processing of the BetterMinecraft module: saturation, contrast and a light unsharp-mask
 * sharpen, applied in one fullscreen pass over the framebuffer. The current colour attachment is read back
 * (blit, no shader), processed through {@code screen_post.fsh} and blitted back over the frame, so the
 * world, the HUD and the menus all get the same, steady treatment without disturbing the render order.
 * The pass is skipped entirely when every amount is zero or the module is off, so it costs nothing by default.
 */
public final class ScreenPost {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/ScreenPost");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget SCENE = new RenderTarget();
    private static int framebuffer;
    private static int vertexArray;
    private static int sampler;
    private static boolean broken;

    private ScreenPost() {
    }

    /** Runs the pass when the module asks for it; a no-op otherwise. */
    public static void render() {
        BetterMinecraft bm = BetterMinecraft.active();
        if (broken || bm == null || !bm.postActive()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        STATE.save();
        try {
            GlStateBackup.neutral();
            init();
            SCENE.ensureSize(width, height);
            // read the colour attachment into the scratch target
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            SCENE.bindAsOutput();
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
            // process it back over the framebuffer
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            glViewport(0, 0, width, height);
            glDisable(GL_BLEND);
            glDepthMask(false);
            glColorMask(true, true, true, false);
            glBindVertexArray(vertexArray);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, SCENE.texture());
            glBindSampler(0, sampler);
            ShaderProgram program = BetterMinecraft.program();
            program.bind();
            program.setInt("uScene", 0);
            program.setFloat("uSaturation", bm.saturation());
            program.setFloat("uContrast", bm.contrast());
            program.setFloat("uSharpen", bm.sharpen());
            try (MemoryStack stack = MemoryStack.stackPush()) {
                FloatBuffer buf = stack.mallocFloat(2);
                buf.put(1f / width).put(1f / height).flip();
                glUniform2fv(program.uniform("uTexel"), buf);
            }
            glDrawArrays(GL_TRIANGLES, 0, 3);
        } catch (Throwable t) {
            broken = true;
            LOGGER.error("Screen post-processing is not available on this system", t);
        } finally {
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
    }
}
