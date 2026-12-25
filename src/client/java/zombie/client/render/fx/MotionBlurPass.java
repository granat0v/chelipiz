package zombie.client.render.fx;

import zombie.client.module.impl.render.MotionBlur;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.RenderTarget;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;
import java.nio.FloatBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Per-pixel camera motion blur (before the hand is drawn): each pixel is reprojected with the previous frame's
 * camera to get its screen velocity, then sampled along it. The previous camera is itself eased toward the current
 * one, which is what the "Speed" setting controls: the blur direction and length change smoothly between frames.
 */
public final class MotionBlurPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/MotionBlur");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget SCENE = new RenderTarget();
    private static final Matrix4f PREV_VIEW = new Matrix4f();
    private static final Matrix4f PREV_PROJ = new Matrix4f();
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final Matrix4f TMP = new Matrix4f();
    private static final org.joml.Quaternionf Q_PREV = new org.joml.Quaternionf();
    private static final org.joml.Quaternionf Q_CURR = new org.joml.Quaternionf();

    private static ShaderProgram program;
    /** One program per sample count (fixed loop), see {@link ShaderProgram#inject}. */
    private static final it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap<ShaderProgram> VARIANTS =
            new it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap<>();

    private static ShaderProgram variant(int samples) {
        ShaderProgram p = VARIANTS.get(samples);
        if (p == null) {
            p = ShaderProgram.fromResources("zombie:motion_blur_" + samples,
                    "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/motion_blur.fsh",
                    "#define SAMPLES " + samples);
            p.bind();
            p.setInt("uScene", 0);
            p.setInt("uDepth", 1);
            VARIANTS.put(samples, p);
        }
        return p;
    }
    private static final FloatBuffer MAT_BUF = org.lwjgl.system.MemoryUtil.memAllocFloat(16);
    private static int framebuffer;
    private static GlTexture validatedColorRef;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static boolean broken;
    private static long retryAt;
    private static int failures;
    private static boolean havePrev;
    private static int warmupFrames;
    private static net.minecraft.client.world.ClientWorld lastWorld;
    private static int lastWidth;
    private static int lastHeight;
    private static GlTexture lastColorRef;
    private static GlTexture lastDepthRef;
    private static int lastColorId;
    private static int lastDepthId;
    private static double prevX;
    private static double prevY;
    private static double prevZ;
    private static long lastNanos;

    private MotionBlurPass() {
    }

    /** Clears remembered camera state so the next frame re-seeds cleanly (world change, resize, toggle). */
    public static void reset() {
        havePrev = false;
        warmupFrames = 0;
        lastWorld = null;
        lastWidth = 0;
        lastHeight = 0;
        lastColorRef = null;
        lastDepthRef = null;
        lastColorId = 0;
        lastDepthId = 0;
        validatedColorRef = null;
        validatedColorId = 0;
        validatedWidth = 0;
        validatedHeight = 0;
        lastNanos = 0L;
    }

    private static boolean isFinite(Matrix4f m) {
        return Float.isFinite(m.m00()) && Float.isFinite(m.m01()) && Float.isFinite(m.m02()) && Float.isFinite(m.m03())
                && Float.isFinite(m.m10()) && Float.isFinite(m.m11()) && Float.isFinite(m.m12()) && Float.isFinite(m.m13())
                && Float.isFinite(m.m20()) && Float.isFinite(m.m21()) && Float.isFinite(m.m22()) && Float.isFinite(m.m23())
                && Float.isFinite(m.m30()) && Float.isFinite(m.m31()) && Float.isFinite(m.m32()) && Float.isFinite(m.m33());
    }

    private static boolean isUsable(Matrix4f m, float minDet) {
        return isFinite(m) && Math.abs(m.determinant()) > minDet;
    }

    public static void render() {
        MotionBlur module = MotionBlur.active();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || module == null || mc.world == null || !WorldProjection.isReady()) {
            reset();
            return;
        }
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            reset();
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width <= 0 || height <= 0) {
            reset();
            return;
        }
        int colorId = color.getGlId();
        int depthId = depth.getGlId();
        if (colorId == 0 || depthId == 0) {
            reset();
            return;
        }
        if (mc.world != lastWorld || width != lastWidth || height != lastHeight
                || color != lastColorRef || depth != lastDepthRef
                || colorId != lastColorId || depthId != lastDepthId) {
            havePrev = false;
            warmupFrames = 2;
            lastNanos = 0L;
            lastWorld = mc.world;
            lastWidth = width;
            lastHeight = height;
            lastColorRef = color;
            lastDepthRef = depth;
            lastColorId = colorId;
            lastDepthId = depthId;
        }
        Matrix4f view = WorldProjection.view();
        Matrix4f proj = WorldProjection.projection();
        double cx = WorldProjection.cameraX();
        double cy = WorldProjection.cameraY();
        double cz = WorldProjection.cameraZ();
        if (!Double.isFinite(cx) || !Double.isFinite(cy) || !Double.isFinite(cz)
                || !isUsable(view, 1.0e-6f) || !isUsable(proj, 1.0e-12f)) {
            havePrev = false;
            warmupFrames = 1;
            lastNanos = 0L;
            return;
        }
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 1f / 60f : Math.min(0.1f, Math.max(1.0e-4f, (now - lastNanos) / 1.0e9f));
        lastNanos = now;
        if (warmupFrames > 0) {
            warmupFrames--;
            PREV_VIEW.set(view);
            PREV_PROJ.set(proj);
            prevX = cx;
            prevY = cy;
            prevZ = cz;
            havePrev = true;
            return;
        }
        double moveDist = Math.abs(cx - prevX) + Math.abs(cy - prevY) + Math.abs(cz - prevZ);
        if (!havePrev || !Double.isFinite(moveDist) || !(moveDist <= 8.0)
                || !isUsable(PREV_VIEW, 1.0e-6f) || !isUsable(PREV_PROJ, 1.0e-12f)) {
            PREV_VIEW.set(view);
            PREV_PROJ.set(proj);
            prevX = cx;
            prevY = cy;
            prevZ = cz;
            havePrev = true;
            return;
        }
        // stationary camera: skip the full-screen blit, matrix inversions and shader pass
        if (moveDist < 1.0e-4 && PREV_VIEW.equals(view, 1.0e-5f) && PREV_PROJ.equals(proj, 1.0e-5f)) {
            PREV_VIEW.set(view);
            PREV_PROJ.set(proj);
            prevX = cx;
            prevY = cy;
            prevZ = cz;
            return;
        }
        INV_PROJ.set(WorldProjection.projectionInverse());
        INV_VIEW.set(WorldProjection.viewInverse());
        // previous view-projection, relative to the current camera position
        TMP.set(PREV_PROJ).mul(PREV_VIEW);
        if (!isFinite(INV_PROJ) || !isFinite(INV_VIEW) || !isFinite(TMP)) {
            PREV_VIEW.set(view);
            PREV_PROJ.set(proj);
            prevX = cx;
            prevY = cy;
            prevZ = cz;
            return;
        }
        STATE.save(2, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND
                | GlStateBackup.FLAG_CULL | GlStateBackup.FLAG_STENCIL);
        try {
            GlStateBackup.neutral(false);
            init();
            glDisable(GL_BLEND);
            glDepthMask(false);
            SCENE.ensureSize(width, height);
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            glReadBuffer(GL_COLOR_ATTACHMENT0);
            if (color != validatedColorRef || colorId != validatedColorId
                    || width != validatedWidth || height != validatedHeight) {
                if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    validatedColorRef = null;
                    havePrev = false;
                    return;
                }
                validatedColorRef = color;
                validatedColorId = colorId;
                validatedWidth = width;
                validatedHeight = height;
            }
            SCENE.bindAsOutput();
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE
                    || glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                validatedColorRef = null;
                havePrev = false;
                return;
            }
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glReadBuffer(GL_COLOR_ATTACHMENT0);
            glDrawBuffer(GL_COLOR_ATTACHMENT0);
            glViewport(0, 0, width, height);
            glColorMask(true, true, true, false);
            glBindVertexArray(vertexArray);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, depthId);
            glBindSampler(1, nearest);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, SCENE.texture());
            glBindSampler(0, linear);
            program = variant(module.samples());
            program.bind();
            glUniformMatrix4fv(program.uniform("uInvProj"), false, INV_PROJ.get(MAT_BUF));
            glUniformMatrix4fv(program.uniform("uInvView"), false, INV_VIEW.get(MAT_BUF));
            glUniformMatrix4fv(program.uniform("uPrevViewProj"), false, TMP.get(MAT_BUF));
            program.setVec3("uCamDelta", (float) (cx - prevX), (float) (cy - prevY), (float) (cz - prevZ));
            // the remembered camera trails by about 1/response seconds, independent of the frame rate
            program.setFloat("uScale", module.strength() * 1.6f);
            program.setFloat("uMaxLen", module.maxLength());
            program.setFloat("uAspect", (float) width / Math.max(1, height));
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                validatedColorRef = null;
                havePrev = false;
                return;
            }
            glDrawArrays(GL_TRIANGLES, 0, 3);
            glBindSampler(1, 0);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, 0);
            glActiveTexture(GL_TEXTURE0);
            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            reset();
            LOGGER.error("Motion blur failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
        // ease the remembered camera toward the current one: quaternion slerp keeps fast turns orthonormal
        float k = 1f - (float) Math.exp(-dt * module.response());
        lerpView(PREV_VIEW, view, k);
        lerpMatrix(PREV_PROJ, proj, k);
        prevX += (cx - prevX) * k;
        prevY += (cy - prevY) * k;
        prevZ += (cz - prevZ) * k;
        if (!isUsable(PREV_VIEW, 1.0e-6f) || !isUsable(PREV_PROJ, 1.0e-12f)
                || !Double.isFinite(prevX) || !Double.isFinite(prevY) || !Double.isFinite(prevZ)) {
            PREV_VIEW.set(view);
            PREV_PROJ.set(proj);
            prevX = cx;
            prevY = cy;
            prevZ = cz;
        }
    }

    /** Rigid view blend via quaternion slerp so rapid/180-degree turns never distort or invert. */
    private static void lerpView(Matrix4f a, Matrix4f b, float k) {
        a.getUnnormalizedRotation(Q_PREV);
        b.getUnnormalizedRotation(Q_CURR);
        if (!Q_PREV.isFinite() || !Q_CURR.isFinite()
                || Q_PREV.lengthSquared() < 1.0e-8f || Q_CURR.lengthSquared() < 1.0e-8f) {
            a.set(b);
            return;
        }
        Q_PREV.normalize().slerp(Q_CURR.normalize(), k);
        if (!Q_PREV.isFinite() || Q_PREV.lengthSquared() < 1.0e-8f) {
            a.set(b);
            return;
        }
        float tx = a.m30() + (b.m30() - a.m30()) * k;
        float ty = a.m31() + (b.m31() - a.m31()) * k;
        float tz = a.m32() + (b.m32() - a.m32()) * k;
        a.translationRotate(tx, ty, tz, Q_PREV);
    }

    /** Component-wise blend for perspective projection matrices. */
    private static void lerpMatrix(Matrix4f a, Matrix4f b, float k) {
        for (int c = 0; c < 4; c++) {
            for (int r = 0; r < 4; r++) {
                float va = a.get(c, r);
                a.set(c, r, va + (b.get(c, r) - va) * k);
            }
        }
    }

    private static void init() {
        if (vertexArray != 0) {
            return;
        }
        framebuffer = glGenFramebuffers();
        vertexArray = glGenVertexArrays();
        linear = sampler(GL_LINEAR);
        nearest = sampler(GL_NEAREST);
    }

    private static int sampler(int filter) {
        int s = glGenSamplers();
        glSamplerParameteri(s, GL_TEXTURE_MIN_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_MAG_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_COMPARE_MODE, GL_NONE);
        return s;
    }
}
