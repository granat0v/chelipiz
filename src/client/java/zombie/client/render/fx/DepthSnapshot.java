package zombie.client.render.fx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Same-frame snapshot of the world depth, taken at the depth-clear point in
 * GameRendererMixin (terrain already rendered, main depth still intact) into
 * a plain colour texture. ScreenPost runs much later — after the depth was
 * cleared for the hand — so without this snapshot its sun glare and god rays
 * would depth-test against the cleared buffer and shine straight through
 * blocks. Shader copy instead of glBlitFramebuffer (Mesa format rules).
 */
public final class DepthSnapshot {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/DepthSnapshot");
    private static final GlStateBackup STATE = new GlStateBackup();

    private static ShaderProgram copy;
    private static int fbo;
    private static int tex;
    private static int vao;
    private static int nearest;
    private static int snapW;
    private static int snapH;
    private static boolean ready;
    private static boolean broken;
    private static long retryAt;
    private static int failures;

    private DepthSnapshot() {
    }

    public static boolean readyFor(int width, int height) {
        return ready && tex != 0 && width == snapW && height == snapH;
    }

    public static int textureId() {
        return tex;
    }

    private static void ensureInit() {
        if (copy != null) {
            return;
        }
        copy = ShaderProgram.fromResources("zombie:depth_snapshot",
                "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/depth_snapshot.fsh");
        copy.bind();
        copy.setInt("uDepth", 0);
        fbo = glGenFramebuffers();
        tex = glGenTextures();
        vao = glGenVertexArrays();
        nearest = glGenSamplers();
        glSamplerParameteri(nearest, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
        glSamplerParameteri(nearest, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
        glSamplerParameteri(nearest, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(nearest, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
    }

    /** Copies the live main depth into the snapshot texture. Call before the vanilla depth clear. */
    public static void capture() {
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken) {
            ready = false;
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            ready = false;
            return;
        }
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getDepthAttachment() instanceof GlTexture depth)) {
            ready = false;
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int depthId = depth.getGlId();
        if (width <= 0 || height <= 0 || depthId == 0) {
            ready = false;
            return;
        }

        STATE.save(1, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND);
        try {
            ensureInit();
            GlStateBackup.neutral(false);
            if (width != snapW || height != snapH) {
                glBindTexture(GL_TEXTURE_2D, tex);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, width, height, 0,
                        GL_RGBA, GL_UNSIGNED_BYTE, 0L);
                glBindFramebuffer(GL_FRAMEBUFFER, fbo);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, tex, 0);
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    ready = false;
                    return;
                }
                snapW = width;
                snapH = height;
            }
            glBindFramebuffer(GL_FRAMEBUFFER, fbo);
            glViewport(0, 0, width, height);
            glDisable(GL_BLEND);
            glColorMask(true, true, true, true);
            glBindVertexArray(vao);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, depthId);
            glBindSampler(0, nearest);
            copy.bind();
            glDrawArrays(GL_TRIANGLES, 0, 3);
            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
            ready = true;
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            ready = false;
            LOGGER.error("Depth snapshot failed (attempt {})", failures, t);
        } finally {
            STATE.restore();
        }
    }
}
