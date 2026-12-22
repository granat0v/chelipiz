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
 * Fullscreen procedural 3D sky pass for {@link Ambience}: draws photorealistic skies
 * (Black Hole Gargantua, Sandstorm, Blizzard, Morning Dawn, Aurora Borealis, Blood Eclipse,
 * Sakura Dawn, Tokyo Rain, Amber Sunset, Supernova) strictly behind terrain pixels via depth check.
 */
public final class AmbienceSkyPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/AmbienceSky");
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

    private static float fogR = 0.5f, fogG = 0.6f, fogB = 0.7f;

    private AmbienceSkyPass() {
    }

    public static void captureFogColor(float r, float g, float b) {
        fogR = r;
        fogG = g;
        fogB = b;
    }

    /** True while Ambience owns the entire sky dome so NightSky should stay out of the way. */
    public static boolean replacesSky() {
        Ambience amb = Ambience.active();
        return amb != null && amb.skyMode() != 0 && amb.skyStrength() > 0.25f;
    }

    public static void render() {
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

        STATE.save(1, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND
                | GlStateBackup.FLAG_CULL | GlStateBackup.FLAG_STENCIL);
        try {
            GlStateBackup.neutral(false);
            if (program == null) {
                program = ShaderProgram.fromResources("zombie:ambience_sky",
                        "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/ambience_sky.fsh");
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
            program.setFloat("uTime", WorldFx.time());
            program.setInt("uMode", mode);
            program.setFloat("uStrength", strength);
            program.setFloat("uYaw", amb.skyYawRad());
            program.setFloat("uFlash", amb.flashStrength());
            program.setVec3("uFogColor", fogR, fogG, fogB);
            glDrawArrays(GL_TRIANGLES, 0, 3);

            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorRef = null;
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
