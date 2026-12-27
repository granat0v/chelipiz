package zombie.client.render.world;

import zombie.client.module.impl.render.WetGround;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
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
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/WetGround");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final FloatBuffer MAT_BUF = org.lwjgl.system.MemoryUtil.memAllocFloat(16);
    private static final long START = System.nanoTime();
    private static final float[] RIPPLES_DATA = new float[16 * 4];
    private static final java.nio.FloatBuffer RIPPLES_BUF = java.nio.FloatBuffer.wrap(RIPPLES_DATA);
    private static final java.nio.FloatBuffer RIPPLES_DIRECT = org.lwjgl.system.MemoryUtil.memAllocFloat(16 * 4);

    private static ShaderProgram program;
    /** One program per reflection mode / step count / glossy tracing, see {@link ShaderProgram#inject}. */
    private static final it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap<ShaderProgram> VARIANTS =
            new it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap<>();

    /** @param pass 0 everything in one pass, 1 the half-resolution reflection pass, 2 the composite reading it */
    private static ShaderProgram variant(int reflections, int steps, boolean glossy, int pass) {
        int key = reflections | (steps << 2) | (glossy ? 1 << 12 : 0) | (pass << 13);
        ShaderProgram p = VARIANTS.get(key);
        if (p == null) {
            p = ShaderProgram.fromResources("zombie:wet_ground_" + key,
                    "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/wet_ground.fsh",
                    "#define VARIANT\n#define REFLECTIONS " + reflections + "\n#define STEPS " + steps
                            + "\n#define GLOSSY " + (glossy ? 1 : 0)
                            + (pass == 1 ? "\n#define SSR_PASS" : pass == 2 ? "\n#define SSR_TEXTURE" : ""));
            p.bind();
            p.setInt("uScene", 0);
            p.setInt("uDepth", 1);
            p.setInt("uHeights", 2);
            if (pass == 2) {
                p.setInt("uSsr", 3);
            }
            VARIANTS.put(key, p);
        }
        return p;
    }
    private static int vertexArray;
    private static int linearSampler;
    private static int nearestSampler;
    private static int copyTexture;
    private static int copyFramebuffer;
    private static int sourceFramebuffer;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int copyWidth;
    private static int copyHeight;
    private static boolean broken;
    private static long retryAt;
    private static int failures;
    /** Half-resolution screen-space reflections (premultiplied colour, confidence). */
    private static final zombie.client.render.gl.RenderTarget SSR =
            new zombie.client.render.gl.RenderTarget();

    private WetGroundRenderer() {
    }

    public static void render() {
        WetGround module = WetGround.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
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
        int colorId = color.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0) {
            return;
        }
        STATE.save(4, GlStateBackup.FLAG_CLEAR_COLOR | GlStateBackup.FLAG_ARRAY_BUFFER);
        try {
            GlStateBackup.neutral(false);
            int heights = module.heightmap().texture();
            if (heights == 0) {
                return;
            }
            init();
            ensureCopy(width, height);

            // 1) copy the finished world aside (we read it while writing the main colour buffer)
            glBindFramebuffer(GL_READ_FRAMEBUFFER, sourceFramebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            glReadBuffer(GL_COLOR_ATTACHMENT0);
            if (colorId != validatedColorId || width != validatedWidth || height != validatedHeight) {
                if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    validatedColorId = 0;
                    return;
                }
                validatedColorId = colorId;
                validatedWidth = width;
                validatedHeight = height;
            }
            glBindFramebuffer(GL_DRAW_FRAMEBUFFER, copyFramebuffer);
            if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE
                    && glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE) {
                glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
            }

            // 2) screen-space reflections at half resolution: the ray march is the heavy part of the effect, and a
            // reflection in rippled water is soft anyway; the composite upsamples it bilinearly
            boolean halfSsr = module.reflectionMode() == 2;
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
            RIPPLES_BUF.clear();
            int rippleCount = WetRipples.fill(RIPPLES_BUF, bx, bz, 16);
            RIPPLES_BUF.flip();
            float nowSec = ((System.nanoTime() - START) / 1.0e9f) % 3600f;
            float[] fog = WorldProjection.fog();
            int reflMode = module.reflectionMode();
            int steps = zombie.client.module.impl.Optimazer.wetTraceSteps(module.traceSteps());
            boolean glossy = module.glossyTrace() && !zombie.client.module.impl.Optimazer.isLowPower();
            if (halfSsr) {
                SSR.ensureSize(Math.max(1, width / 2), Math.max(1, height / 2));
                SSR.bindAsOutput();
                glClearColor(0f, 0f, 0f, 0f);
                glClear(GL_COLOR_BUFFER_BIT);
                program = variant(reflMode, steps, glossy, 1);
                program.bind();
                setUniforms(module, width, height, proj, view, cx, cy, cz, bx, by, bz, nowSec, fog, rippleCount);
                glDrawArrays(GL_TRIANGLES, 0, 3);
                glActiveTexture(GL_TEXTURE3);
                glBindTexture(GL_TEXTURE_2D, SSR.texture());
                glBindSampler(3, linearSampler);
                glActiveTexture(GL_TEXTURE0);
            }

            // 3) redraw it wet into the main colour buffer (units 0..2 are still bound from step 2)
            glBindFramebuffer(GL_FRAMEBUFFER, sourceFramebuffer);
            glDrawBuffer(GL_COLOR_ATTACHMENT0);
            glViewport(0, 0, width, height);

            program = variant(reflMode, steps, glossy, halfSsr ? 2 : 0);
            program.bind();
            setUniforms(module, width, height, proj, view, cx, cy, cz, bx, by, bz, nowSec, fog, rippleCount);
            glDrawArrays(GL_TRIANGLES, 0, 3);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorId = 0;
            LOGGER.error("Wet ground failed (attempt {})", failures, t);
        } finally {
            if (sourceFramebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, sourceFramebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    private static void setUniforms(WetGround module, int width, int height, Matrix4f proj, Matrix4f view,
                                    double cx, double cy, double cz, int bx, int by, int bz,
                                    float nowSec, float[] fog, int rippleCount) {
        glUniformMatrix4fv(program.uniform("uProj"), false, proj.get(MAT_BUF));
        glUniformMatrix4fv(program.uniform("uInvProj"), false, INV_PROJ.get(MAT_BUF));
        glUniformMatrix4fv(program.uniform("uView"), false, view.get(MAT_BUF));
        glUniformMatrix4fv(program.uniform("uInvView"), false, INV_VIEW.get(MAT_BUF));

        WetHeightmap map = module.heightmap();
        program.setVec3("uCamFrac", (float) (cx - bx), (float) (cy - by), (float) (cz - bz));
        glUniform3i(program.uniform("uCamBlock"), bx, by, bz);
        glUniform2i(program.uniform("uHeightOrigin"), map.originX(), map.originZ());
        program.setInt("uHeightSize", map.size());
        program.setVec2("uTexel", 1f / width, 1f / height);

        program.setFloat("uTime", nowSec);
        program.setFloat("uWetness", module.wetness());
        program.setFloat("uPuddles", module.puddleCoverage());
        program.setInt("uPuddleShift", module.puddleShift());
        program.setFloat("uRadius", module.radius());
        program.setFloat("uRain", module.rainRipples());
        program.setFloat("uWalls", module.walls());
        program.setVec3("uSky", fog[0], fog[1], fog[2]);
        // Reflections follow the Ambience sky palette (zenith + sun glow) when it drives the sky.
        zombie.client.module.impl.visual.Ambience amb = zombie.client.module.impl.visual.Ambience.active();
        net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
        if (amb != null && mc.world != null) {
            float[] sd = amb.effectiveSunDirection(mc.world, zombie.client.render.world.WorldProjection.tickDelta());
            float sunY = sd != null && sd.length > 1 ? sd[1] : 0f;
            float rainAmt = mc.world.getRainGradient(1f) * 0.95f;
            float[] pal = zombie.client.render.fx.AmbienceSkyPass.paletteRgb(amb.skyModeIndex(), sunY, rainAmt);
            program.setVec3("uSkyZenith", pal[0], pal[1], pal[2]);
            program.setVec3("uSkySunColor", pal[6], pal[7], pal[8]);
            if (sd != null && sd.length >= 3) {
                program.setVec3("uSunDirW", sd[0], sd[1], sd[2]);
            } else {
                program.setVec3("uSunDirW", 0f, 1f, 0f);
            }
        } else {
            program.setVec3("uSkyZenith", fog[0] * 0.45f, fog[1] * 0.55f, fog[2] * 0.85f);
            program.setVec3("uSkySunColor", 0f, 0f, 0f);
            program.setVec3("uSunDirW", 0f, 1f, 0f);
        }

        program.setInt("uRippleCount", rippleCount);
        if (rippleCount > 0) {
            RIPPLES_DIRECT.clear();
            RIPPLES_DIRECT.put(RIPPLES_DATA, 0, rippleCount * 4).flip();
            glUniform4fv(program.uniform("uRipples"), RIPPLES_DIRECT);
        }
    }

    private static void init() {
        if (vertexArray != 0) {
            return;
        }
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
            glBindFramebuffer(GL_FRAMEBUFFER, copyFramebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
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
            glDeleteTextures(copyTexture);
            copyTexture = 0;
            copyWidth = 0;
            copyHeight = 0;
            throw new IllegalStateException("wet ground copy target is incomplete");
        }
        copyWidth = width;
        copyHeight = height;
    }
}
