package aquamarine.aquamarine2.client.render.fx;

import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
import aquamarine.aquamarine2.client.render.world.WorldProjection;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Batched 3D effects in the world (halo, china hat, rings, trails, particles, snow, block overlay...).
 *
 * <p>Every visual module adds plain quads in world coordinates during one frame; the whole frame is uploaded in one
 * buffer and drawn with two calls (alpha-blended, then additive) right after the world and before the hand, with
 * the world's own depth buffer, so effects hide behind blocks and players like real geometry. Shapes (glow, star,
 * heart, snowflake, leaf, soft strip...) are computed in the fragment shader from the quad's UV: no textures, crisp
 * at any distance and with soft anti-aliased edges, so strips and rings join without seams.
 */
public final class WorldFx {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/WorldFx");

    // shapes (mirrored in world_fx.fsh)
    public static final int SOLID = 0;
    /** Round soft glow, brightest in the middle. */
    public static final int GLOW = 1;
    /** A band: V runs across it, both long edges fade softly (rings, trails, hat rims). */
    public static final int STRIP = 2;
    public static final int STAR = 3;
    public static final int HEART = 4;
    public static final int SNOW = 5;
    public static final int LEAF = 6;
    /** Elongated spark along U. */
    public static final int SPARK = 7;
    /** Solid disc with an anti-aliased edge and a little glow. */
    public static final int DISC = 8;
    /** Thin glowing ring inside the quad. */
    public static final int RING = 9;
    /** A band that is solid in the middle and glows at the edges (hard core strip). */
    public static final int BEAM = 10;
    /** Diamond / rhombus (target markers). */
    public static final int DIAMOND = 11;
    /** Soft surface fill: V = 0 at the edge, 1 inside (gradient fill of caps and boxes). */
    public static final int FILL = 12;
    /** Box face with its border drawn as a seamless glowing line: param = (width, height, line width), UV in blocks. */
    public static final int EDGE = 13;
    /** EDGE plus an animated space fill (nebula and stars). */
    public static final int EDGE_SPACE = 14;
    /** EDGE plus aurora curtains flowing over the face. */
    public static final int EDGE_AURORA = 15;
    /** EDGE plus a hologram grid with a sweeping scan line. */
    public static final int EDGE_HOLO = 16;
    /** Soap bubble: refracts the frame in the refraction batch; param x = pop progress (0 = whole). */
    public static final int BUBBLE = 17;
    /** Flame tongue, V up; param x = intensity. */
    public static final int FLAME = 18;
    /** Glitch hole with depth rings; param x = opacity. */
    public static final int GLITCH = 19;
    /** Music note; param x = 0 eighth, 1 two beamed, 2 quarter. */
    public static final int NOTE = 20;
    /** param x = 0 four-point sparkle, 1 radiant cross. */
    public static final int SPARKLE = 21;
    public static final int SMOKE = 22;
    /** Leaves: param = (light, seed, side 0 underside..1 top). */
    public static final int MAPLE = 23;
    public static final int OAK = 24;
    public static final int BIRCH = 25;
    public static final int PETAL = 26;
    public static final int BLOSSOM = 27;
    /** Random snowflake designed by param y (seed); param x = light. */
    public static final int FLAKE = 28;
    /** A soft lit clump of snow; param x = light, y = seed. */
    public static final int SNOWBALL = 29;
    /** Footprint; param x = 1 for the left foot. */
    public static final int FOOTPRINT = 30;
    /** Liquid-glass ring: param = (radius 0..1, thickness, bend in pixels); refraction batch. */
    public static final int LENS_RING = 31;
    /** Five staff lines along U. */
    public static final int STAFF = 32;
    /** Hollow orb with depth inside. */
    public static final int SPIRIT = 33;
    /** A little ghost with a wavy hem; param y = seed. */
    public static final int GHOST = 34;
    /** Flickering ember; param y = seed. */
    public static final int EMBER = 35;
    /** Water drop pointing up. */
    public static final int DROP = 36;
    /** Lit surface (snow drifts): param x = sky light, y = block light (0..1); daylight applied in the shader. */
    /** A falling raindrop streak (U along the fall, the bead at U = 1), refracting in the refract pass. */
    public static final int RAIN = 37;
    public static final int LIT = 38;
    /** Pool of light with slow rays. */
    public static final int LIGHT_POOL = 40;
    /** Glossy little sphere. */
    public static final int ORB = 50;
    /** 3D rain streak body: a teardrop capsule along U, shaded by the baked vertex colour. */
    public static final int RAIN_BODY = 41;
    /** Water bead at the end of a rain streak: a small refractive sphere. */
    public static final int RAIN_BEAD = 42;
    /** True 3D bubble: a sphere mesh that refracts the scene behind it. */
    public static final int BUBBLE_3D = 43;
    /** A glowing plus / cross: two thin bars crossing, used by the Particles crosses type. */
    public static final int CROSS = 44;

    private static final int FLOATS = 13;
    /** Opaque solids (cubes, swords, spikes, drifts): drawn first, with depth writes, so they hide each other. */
    private static final Batch OPAQUE = new Batch();
    /** Quads that need the frame behind them (bubbles, liquid glass). */
    private static final Batch REFRACT = new Batch();
    private static final Batch NORMAL = new Batch();
    private static final Batch ADDITIVE = new Batch();
    /** Drawn without the depth test: seen through walls (ESP). */
    private static final Batch XRAY_NORMAL = new Batch();
    private static final Batch XRAY_ADDITIVE = new Batch();
    /**
     * Bloom sources: drawn into an offscreen target, blurred and added over the frame. The glow is computed from
     * the picture, so it has no seams where pieces of geometry meet or overlap.
     */
    private static final Batch BLOOM = new Batch();
    private static final Batch XRAY_BLOOM = new Batch();
    private static float glowMul;
    private static boolean glowOnly;
    private static int bloomFramebuffer;
    private static int bloomTexture;
    private static int bloomWidth;
    private static int bloomHeight;
    private static int bloomBoundDepth = -1;
    private static aquamarine.aquamarine2.client.render.gl.KawaseBlur bloomTight;
    private static aquamarine.aquamarine2.client.render.gl.KawaseBlur bloomWide;
    private static ShaderProgram bloomComposite;
    private static int bloomVao;
    private static boolean xray;
    private static boolean opaque;
    private static float paramA = 1f;
    private static float paramB;
    private static float paramC = 1f;
    private static final List<Mesh> MESHES = new ArrayList<>();
    private static int sceneTexture;
    private static int sceneFramebuffer;
    private static int sceneWidth;
    private static int sceneHeight;
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final Matrix4f VIEW = new Matrix4f();
    private static final long START = System.nanoTime();

    /** Something that adds effects to the frame. */
    public interface Source {
        /** Whether the source has anything to draw this frame (cheap check). */
        boolean fxActive();

        void renderFx(float tickDelta);
    }

    private static final List<Source> SOURCES = new ArrayList<>();

    private static ShaderProgram program;
    private static int vertexArray;
    private static int vertexBuffer;
    private static int framebuffer;
    private static int boundColor = -1;
    private static int boundDepth = -1;
    private static boolean depthOk;
    private static FloatBuffer upload;
    private static boolean broken;

    // camera of the frame
    private static double camX;
    private static double camY;
    private static double camZ;
    private static float rightX = 1f;
    private static float rightY;
    private static float rightZ;
    private static float upX;
    private static float upY = 1f;
    private static float upZ;
    private static float fwdX;
    private static float fwdY;
    private static float fwdZ = -1f;

    private WorldFx() {
    }

    public static void register(Source source) {
        if (!SOURCES.contains(source)) {
            SOURCES.add(source);
        }
    }

    /** Seconds since start (wrapped), for animations. */
    public static float time() {
        return ((System.nanoTime() - START) / 1.0e9f) % 3600f;
    }

    // ================================================================== frame

    /** Right after the world (and the wet pass), before the hand: collect and draw this frame's effects. */
    public static void render() {
        if (broken || !WorldProjection.isReady()) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            return;
        }
        boolean any = false;
        for (Source source : SOURCES) {
            if (source.fxActive()) {
                any = true;
                break;
            }
        }
        if (!any) {
            return;
        }
        camX = WorldProjection.cameraX();
        camY = WorldProjection.cameraY();
        camZ = WorldProjection.cameraZ();
        VIEW.set(WorldProjection.view());
        // rows of the camera rotation = camera axes in world space
        rightX = VIEW.m00();
        rightY = VIEW.m10();
        rightZ = VIEW.m20();
        upX = VIEW.m01();
        upY = VIEW.m11();
        upZ = VIEW.m21();
        fwdX = -VIEW.m02();
        fwdY = -VIEW.m12();
        fwdZ = -VIEW.m22();
        NORMAL.count = 0;
        ADDITIVE.count = 0;
        OPAQUE.count = 0;
        REFRACT.count = 0;
        MESHES.clear();
        XRAY_NORMAL.count = 0;
        XRAY_ADDITIVE.count = 0;
        BLOOM.count = 0;
        XRAY_BLOOM.count = 0;
        float delta = WorldProjection.tickDelta();
        for (Source source : SOURCES) {
            if (source.fxActive()) {
                try {
                    source.renderFx(delta);
                } catch (RuntimeException e) {
                    LOGGER.error("Effect {} failed", source.getClass().getSimpleName(), e);
                } finally {
                    xray = false;
                    opaque = false;
                    refract = false;
                    building = null;
                    glowMul = 0f;
                    glowOnly = false;
                    resetParam();
                }
            }
        }
        if (NORMAL.count == 0 && ADDITIVE.count == 0 && XRAY_NORMAL.count == 0 && XRAY_ADDITIVE.count == 0
                && OPAQUE.count == 0 && REFRACT.count == 0 && MESHES.isEmpty() && BLOOM.count == 0
                && XRAY_BLOOM.count == 0) {
            return;
        }
        draw(mc);
    }

    private static void draw(MinecraftClient mc) {
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        int depthId = target.getDepthAttachment() instanceof GlTexture depth ? depth.getGlId() : 0;
        STATE.save();
        try {
            GlStateBackup.neutral();
            init();
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            if (color.getGlId() != boundColor || depthId != boundDepth) {
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, depthId, 0);
                depthOk = depthId != 0 && glCheckFramebufferStatus(GL_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE;
                if (!depthOk) {
                    // some drivers / shader mods: draw without the world depth rather than not at all
                    glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
                }
                boundColor = color.getGlId();
                boundDepth = depthId;
            }
            glViewport(0, 0, width, height);
            if (depthOk) {
                glEnable(GL_DEPTH_TEST);
                glDepthFunc(GL_LEQUAL);
            } else {
                glDisable(GL_DEPTH_TEST);
            }
            glDepthMask(false);
            glDisable(GL_CULL_FACE);
            glEnable(GL_BLEND);
            glColorMask(true, true, true, false);

            program.bind();
            try (MemoryStack stack = MemoryStack.stackPush()) {
                FloatBuffer m = stack.mallocFloat(16);
                glUniformMatrix4fv(program.uniform("uView"), false, VIEW.get(m));
                glUniformMatrix4fv(program.uniform("uProj"), false, WorldProjection.projection().get(m));
            }
            program.setFloat("uTime", time());
            program.setVec3("uOffset", 0f, 0f, 0f);
            program.setInt("uRefract", 0);
            program.setInt("uScene", 0);
            program.setVec2("uScreen", width, height);
            program.setFloat("uDaylight", daylight(mc));

            if (!MESHES.isEmpty() || OPAQUE.count > 0) {
                // solids: write depth so they hide each other (the hand clears depth after this pass anyway)
                glDepthMask(depthOk);
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                program.setInt("uAdditive", 0);
                for (Mesh mesh : MESHES) {
                    mesh.draw();
                }
                program.setVec3("uOffset", 0f, 0f, 0f);
                glBindVertexArray(vertexArray);
                glBindBuffer(GL_ARRAY_BUFFER, vertexBuffer);
                if (OPAQUE.count > 0) {
                    drawBatch(OPAQUE);
                }
                glDepthMask(false);
            }
            glBindVertexArray(vertexArray);
            glBindBuffer(GL_ARRAY_BUFFER, vertexBuffer);

            if (REFRACT.count > 0 && copyScene(width, height)) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glActiveTexture(GL_TEXTURE0);
                glBindTexture(GL_TEXTURE_2D, sceneTexture);
                glBindSampler(0, 0);
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                program.setInt("uAdditive", 0);
                program.setInt("uRefract", 1);
                drawBatch(REFRACT);
                program.setInt("uRefract", 0);
            }

            if (NORMAL.count > 0) {
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                program.setInt("uAdditive", 0);
                drawBatch(NORMAL);
            }
            if (ADDITIVE.count > 0) {
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE, GL_ZERO, GL_ONE);
                program.setInt("uAdditive", 1);
                drawBatch(ADDITIVE);
            }
            if (XRAY_NORMAL.count > 0 || XRAY_ADDITIVE.count > 0) {
                glDisable(GL_DEPTH_TEST);
                if (XRAY_NORMAL.count > 0) {
                    glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                    program.setInt("uAdditive", 0);
                    drawBatch(XRAY_NORMAL);
                }
                if (XRAY_ADDITIVE.count > 0) {
                    glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE, GL_ZERO, GL_ONE);
                    program.setInt("uAdditive", 1);
                    drawBatch(XRAY_ADDITIVE);
                }
            }
            if (BLOOM.count > 0 || XRAY_BLOOM.count > 0) {
                bloom(width, height, depthId);
            }
        } catch (Throwable t) {
            broken = true;
            LOGGER.error("World effects are not available on this system", t);
        } finally {
            STATE.restore();
        }
    }

    /**
     * The glow pass: bloom sources go into their own target (sharing the world depth, so walls still hide them),
     * which is blurred twice — a tight and a wide halo — and added over the frame.
     */
    private static void bloom(int width, int height, int depthId) {
        if (bloomFramebuffer == 0) {
            bloomFramebuffer = glGenFramebuffers();
            bloomTight = new aquamarine.aquamarine2.client.render.gl.KawaseBlur(true);
            bloomWide = new aquamarine.aquamarine2.client.render.gl.KawaseBlur(true);
            bloomComposite = ShaderProgram.fromResources("aquamarine:bloom_composite",
                    "assets/aquamarine2/fx/fullscreen.vsh", "assets/aquamarine2/fx/bloom_composite.fsh");
            bloomVao = glGenVertexArrays();
        }
        // bloom runs at half resolution: a glow is soft by nature, and this cuts the two Kawase passes (the
        // heaviest full-screen work in the frame) to a quarter of their pixel count for no visible loss
        int bw = Math.max(2, width >> 1);
        int bh = Math.max(2, height >> 1);
        if (bloomTexture == 0 || bloomWidth != bw || bloomHeight != bh) {
            if (bloomTexture != 0) {
                glDeleteTextures(bloomTexture);
            }
            bloomTexture = glGenTextures();
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, bloomTexture);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_BASE_LEVEL, 0);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAX_LEVEL, 0);
            glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA16F, bw, bh, 0, GL_RGBA, GL_FLOAT, 0L);
            glBindFramebuffer(GL_FRAMEBUFFER, bloomFramebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, bloomTexture, 0);
            bloomWidth = bw;
            bloomHeight = bh;
            bloomBoundDepth = -1;
        }
        glBindFramebuffer(GL_FRAMEBUFFER, bloomFramebuffer);
        if (bloomBoundDepth != depthId) {
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, depthOk ? depthId : 0, 0);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
            }
            bloomBoundDepth = depthId;
        }
        glViewport(0, 0, bw, bh);
        glColorMask(true, true, true, true);
        glClearColor(0f, 0f, 0f, 0f);
        glClear(GL_COLOR_BUFFER_BIT);
        program.bind();
        program.setInt("uAdditive", 1);
        program.setInt("uRefract", 0);
        glBindVertexArray(vertexArray);
        glBindBuffer(GL_ARRAY_BUFFER, vertexBuffer);
        glEnable(GL_BLEND);
        glBlendFunc(GL_SRC_ALPHA, GL_ONE);
        glDepthMask(false);
        if (BLOOM.count > 0) {
            if (depthOk) {
                glEnable(GL_DEPTH_TEST);
            }
            // the projection still maps to full-screen NDC; the half-res viewport clamps the rasterisation
            drawBatch(BLOOM);
        }
        if (XRAY_BLOOM.count > 0) {
            glDisable(GL_DEPTH_TEST);
            drawBatch(XRAY_BLOOM);
        }
        bloomTight.render(bloomTexture, bw, bh, 3, 1.15f);
        bloomWide.render(bloomTexture, bw, bh, 8, 1.1f);

        glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
        glViewport(0, 0, width, height);
        glDisable(GL_DEPTH_TEST);
        glEnable(GL_BLEND);
        glBlendFuncSeparate(GL_ONE, GL_ONE, GL_ZERO, GL_ONE);
        glColorMask(true, true, true, false);
        bloomComposite.bind();
        bloomComposite.setInt("uTight", 0);
        bloomComposite.setInt("uWide", 1);
        glActiveTexture(GL_TEXTURE1);
        glBindTexture(GL_TEXTURE_2D, bloomWide.resultTexture());
        glBindSampler(1, 0);
        glActiveTexture(GL_TEXTURE0);
        glBindTexture(GL_TEXTURE_2D, bloomTight.resultTexture());
        glBindSampler(0, 0);
        glBindVertexArray(bloomVao);
        glDrawArrays(GL_TRIANGLES, 0, 3);
        glActiveTexture(GL_TEXTURE1);
        glBindTexture(GL_TEXTURE_2D, 0);
        glActiveTexture(GL_TEXTURE0);
    }

    /** 0.2 at night .. 1 at noon, for lit surfaces. */
    private static float daylight(MinecraftClient mc) {
        if (mc.world == null) {
            return 1f;
        }
        return Math.max(0.2f, 1f - mc.world.getAmbientDarkness() / 11f);
    }

    /** Copies the current colour target aside for the refraction batch (blit, no shader). */
    private static boolean copyScene(int width, int height) {
        if (sceneTexture == 0 || sceneWidth != width || sceneHeight != height) {
            if (sceneTexture != 0) {
                glDeleteTextures(sceneTexture);
            }
            if (sceneFramebuffer == 0) {
                sceneFramebuffer = glGenFramebuffers();
            }
            sceneTexture = glGenTextures();
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, sceneTexture);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_BASE_LEVEL, 0);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAX_LEVEL, 0);
            glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, width, height, 0, GL_RGBA, GL_UNSIGNED_BYTE, 0L);
            glBindFramebuffer(GL_FRAMEBUFFER, sceneFramebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, sceneTexture, 0);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                glDeleteTextures(sceneTexture);
                sceneTexture = 0;
                return false;
            }
            sceneWidth = width;
            sceneHeight = height;
        }
        glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
        glBindFramebuffer(GL_DRAW_FRAMEBUFFER, sceneFramebuffer);
        glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
        return true;
    }

    private static void drawBatch(Batch batch) {
        int floats = batch.count * FLOATS;
        if (upload == null || upload.capacity() < floats) {
            if (upload != null) {
                MemoryUtil.memFree(upload);
            }
            upload = MemoryUtil.memAllocFloat(Math.max(floats, 4096) * 3 / 2);
        }
        upload.clear();
        upload.put(batch.data, 0, floats);
        upload.flip();
        // orphan the store every draw: the driver never waits for the previous frame
        glBufferData(GL_ARRAY_BUFFER, (long) upload.capacity() * 4L, GL_STREAM_DRAW);
        glBufferSubData(GL_ARRAY_BUFFER, 0L, upload);
        glDrawArrays(GL_TRIANGLES, 0, batch.count);
    }

    private static void init() {
        if (program != null) {
            return;
        }
        program = ShaderProgram.fromResources("aquamarine:world_fx",
                "assets/aquamarine2/fx/world_fx.vsh", "assets/aquamarine2/fx/world_fx.fsh");
        vertexArray = glGenVertexArrays();
        vertexBuffer = glGenBuffers();
        glBindVertexArray(vertexArray);
        glBindBuffer(GL_ARRAY_BUFFER, vertexBuffer);
        int stride = FLOATS * 4;
        glEnableVertexAttribArray(0);
        glVertexAttribPointer(0, 3, GL_FLOAT, false, stride, 0L);
        glEnableVertexAttribArray(1);
        glVertexAttribPointer(1, 4, GL_FLOAT, false, stride, 12L);
        glEnableVertexAttribArray(2);
        glVertexAttribPointer(2, 3, GL_FLOAT, false, stride, 28L);
        glEnableVertexAttribArray(3);
        glVertexAttribPointer(3, 3, GL_FLOAT, false, stride, 40L);
        glBindVertexArray(0);
        framebuffer = glGenFramebuffers();
    }

    // ================================================================== geometry

    private static class Batch {
        float[] data = new float[FLOATS * 6 * 512];
        int count;
        /** Subtracted from the positions (the camera; a mesh uses its own origin). */
        double baseX;
        double baseY;
        double baseZ;
        boolean camera = true;

        void vertex(double x, double y, double z, int argb, float u, float v, int shape) {
            int i = count * FLOATS;
            if (i + FLOATS > data.length) {
                float[] next = new float[data.length * 2];
                System.arraycopy(data, 0, next, 0, data.length);
                data = next;
            }
            float[] d = data;
            if (camera) {
                d[i] = (float) (x - camX);
                d[i + 1] = (float) (y - camY);
                d[i + 2] = (float) (z - camZ);
            } else {
                d[i] = (float) (x - baseX);
                d[i + 1] = (float) (y - baseY);
                d[i + 2] = (float) (z - baseZ);
            }
            d[i + 3] = ((argb >> 16) & 0xFF) / 255f;
            d[i + 4] = ((argb >> 8) & 0xFF) / 255f;
            d[i + 5] = (argb & 0xFF) / 255f;
            d[i + 6] = ((argb >>> 24) & 0xFF) / 255f;
            d[i + 7] = u;
            d[i + 8] = v;
            d[i + 9] = shape;
            d[i + 10] = paramA;
            d[i + 11] = paramB;
            d[i + 12] = paramC;
            count++;
        }
    }

    /**
     * Geometry that stays the same for many frames (snow drifts): built once in coordinates relative to its origin,
     * uploaded once, drawn every frame in the opaque pass. Build it between {@link #beginMesh} and {@link #endMesh}
     * with the usual quad calls.
     */
    public static final class Mesh extends Batch {
        private int vao;
        private int vbo;
        private boolean dirty;
        private int uploaded;

        public Mesh() {
            camera = false;
        }

        void draw() {
            if (count == 0 && uploaded == 0) {
                return;
            }
            if (vao == 0) {
                vao = glGenVertexArrays();
                vbo = glGenBuffers();
                glBindVertexArray(vao);
                glBindBuffer(GL_ARRAY_BUFFER, vbo);
                int stride = FLOATS * 4;
                glEnableVertexAttribArray(0);
                glVertexAttribPointer(0, 3, GL_FLOAT, false, stride, 0L);
                glEnableVertexAttribArray(1);
                glVertexAttribPointer(1, 4, GL_FLOAT, false, stride, 12L);
                glEnableVertexAttribArray(2);
                glVertexAttribPointer(2, 3, GL_FLOAT, false, stride, 28L);
                glEnableVertexAttribArray(3);
                glVertexAttribPointer(3, 3, GL_FLOAT, false, stride, 40L);
                dirty = true;
            }
            glBindVertexArray(vao);
            glBindBuffer(GL_ARRAY_BUFFER, vbo);
            if (dirty) {
                FloatBuffer buf = MemoryUtil.memAllocFloat(Math.max(1, count * FLOATS));
                try {
                    buf.put(data, 0, count * FLOATS).flip();
                    glBufferData(GL_ARRAY_BUFFER, buf, GL_STATIC_DRAW);
                } finally {
                    MemoryUtil.memFree(buf);
                }
                uploaded = count;
                dirty = false;
            }
            if (uploaded == 0) {
                return;
            }
            program.setVec3("uOffset", (float) (baseX - camX), (float) (baseY - camY), (float) (baseZ - camZ));
            glDrawArrays(GL_TRIANGLES, 0, uploaded);
        }

        public int vertices() {
            return count;
        }
    }

    private static Mesh building;

    /** Starts (re)building {@code mesh} around an origin; following quad calls go into it. */
    public static void beginMesh(Mesh mesh, double originX, double originY, double originZ) {
        mesh.count = 0;
        mesh.baseX = originX;
        mesh.baseY = originY;
        mesh.baseZ = originZ;
        building = mesh;
    }

    public static void endMesh() {
        if (building != null) {
            building.dirty = true;
        }
        building = null;
    }

    /** Draws a built mesh this frame (call from renderFx). */
    public static void drawMesh(Mesh mesh) {
        if (mesh.count > 0 || mesh.uploaded > 0) {
            MESHES.add(mesh);
        }
    }

    /** Three per-vertex numbers for the following shapes (their meaning depends on the shape). */
    public static void param(float a, float b, float c) {
        paramA = a;
        paramB = b;
        paramC = c;
    }

    public static void resetParam() {
        paramA = 1f;
        paramB = 0f;
        paramC = 1f;
    }

    /** Following geometry is opaque: drawn first, with depth writes (reset after every source). */
    public static void opaque(boolean on) {
        opaque = on;
    }

    private static boolean refract;

    /** Following geometry needs the frame behind it (bubbles, liquid glass). */
    public static void refract(boolean on) {
        refract = on;
    }

    private static Batch batch(boolean additive) {
        if (building != null) {
            return building;
        }
        if (glowOnly) {
            return xray ? XRAY_BLOOM : BLOOM;
        }
        if (refract) {
            return REFRACT;
        }
        if (opaque) {
            return OPAQUE;
        }
        if (xray) {
            return additive ? XRAY_ADDITIVE : XRAY_NORMAL;
        }
        return additive ? ADDITIVE : NORMAL;
    }

    /**
     * Following geometry also glows: a copy goes into the bloom pass with its alpha times {@code strength}
     * (0 = off; reset after every source). The glow is a real blur of the picture, so it never shows seams.
     */
    public static void glow(float strength) {
        glowMul = Math.max(0f, strength);
    }

    /** Following geometry goes only into the bloom pass: pure soft light, no hard shape (reset after every source). */
    public static void glowOnly(boolean on) {
        glowOnly = on;
    }

    private static int glowColour(int c) {
        float a = Math.min(1f, ((c >>> 24) & 0xFF) / 255f * glowMul);
        return ((int) (a * 255f + 0.5f) << 24) | (c & 0xFFFFFF);
    }

    private static boolean glowCopy() {
        return glowMul > 0f && !glowOnly && building == null;
    }

    /** Following geometry of this source is drawn through walls (reset after every source). */
    public static void xray(boolean on) {
        xray = on;
    }

    /**
     * Direction to the sun (or the moon at night) from the time of day, in world space. Used to bake real 3D
     * shading into capsule/sphere geometry (raindrops, bubbles) so they read as lit 3D objects, not flat sprites.
     */
    public static float[] sunDir(long timeOfDay) {
        double f = ((timeOfDay % 24000L) / 24000.0 - 0.25);
        f = f - Math.floor(f);
        double a = f * 2.0 / 3.0 + (0.5 - Math.cos(f * Math.PI) / 2.0) / 3.0;
        double theta = a * Math.PI * 2.0;
        float x = (float) -Math.sin(theta);
        float y = (float) Math.cos(theta);
        if (y < -0.1f) {
            x = -x;
            y = -y;
        }
        return new float[]{x, y, 0f};
    }

    /** Distance from the camera to a world point. */
    public static double distance(double x, double y, double z) {
        double dx = x - camX;
        double dy = y - camY;
        double dz = z - camZ;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    /**
     * A quad with its own UVs: corners 0..3 go around, UV (0,0) (1,0) (1,1) (0,1) unless stretched by u0/u1.
     */
    public static void quad(boolean additive, int shape,
                            double x0, double y0, double z0, int c0,
                            double x1, double y1, double z1, int c1,
                            double x2, double y2, double z2, int c2,
                            double x3, double y3, double z3, int c3) {
        quadUv(additive, shape, x0, y0, z0, c0, 0f, 0f, x1, y1, z1, c1, 1f, 0f, x2, y2, z2, c2, 1f, 1f,
                x3, y3, z3, c3, 0f, 1f);
    }

    public static void quadUv(boolean additive, int shape,
                              double x0, double y0, double z0, int c0, float u0, float v0,
                              double x1, double y1, double z1, int c1, float u1, float v1,
                              double x2, double y2, double z2, int c2, float u2, float v2,
                              double x3, double y3, double z3, int c3, float u3, float v3) {
        if ((c0 | c1 | c2 | c3) >>> 24 == 0) {
            return;
        }
        Batch b = batch(additive);
        b.vertex(x0, y0, z0, c0, u0, v0, shape);
        b.vertex(x1, y1, z1, c1, u1, v1, shape);
        b.vertex(x2, y2, z2, c2, u2, v2, shape);
        b.vertex(x0, y0, z0, c0, u0, v0, shape);
        b.vertex(x2, y2, z2, c2, u2, v2, shape);
        b.vertex(x3, y3, z3, c3, u3, v3, shape);
        if (glowCopy()) {
            Batch g = xray ? XRAY_BLOOM : BLOOM;
            int g0 = glowColour(c0);
            int g2 = glowColour(c2);
            g.vertex(x0, y0, z0, g0, u0, v0, shape);
            g.vertex(x1, y1, z1, glowColour(c1), u1, v1, shape);
            g.vertex(x2, y2, z2, g2, u2, v2, shape);
            g.vertex(x0, y0, z0, g0, u0, v0, shape);
            g.vertex(x2, y2, z2, g2, u2, v2, shape);
            g.vertex(x3, y3, z3, glowColour(c3), u3, v3, shape);
        }
    }

    public static void triangle(boolean additive, int shape,
                                double x0, double y0, double z0, int c0, float u0, float v0,
                                double x1, double y1, double z1, int c1, float u1, float v1,
                                double x2, double y2, double z2, int c2, float u2, float v2) {
        if ((c0 | c1 | c2) >>> 24 == 0) {
            return;
        }
        Batch b = batch(additive);
        b.vertex(x0, y0, z0, c0, u0, v0, shape);
        b.vertex(x1, y1, z1, c1, u1, v1, shape);
        b.vertex(x2, y2, z2, c2, u2, v2, shape);
        if (glowCopy()) {
            Batch g = xray ? XRAY_BLOOM : BLOOM;
            g.vertex(x0, y0, z0, glowColour(c0), u0, v0, shape);
            g.vertex(x1, y1, z1, glowColour(c1), u1, v1, shape);
            g.vertex(x2, y2, z2, glowColour(c2), u2, v2, shape);
        }
    }

    /** A camera-facing square of side {@code size}, turned by {@code rotation} radians. */
    public static void billboard(boolean additive, int shape, double x, double y, double z, float size, float rotation,
                                 int argb) {
        float h = size * 0.5f;
        float cos = (float) Math.cos(rotation) * h;
        float sin = (float) Math.sin(rotation) * h;
        // rotated right / up axes
        float ax = rightX * cos + upX * sin;
        float ay = rightY * cos + upY * sin;
        float az = rightZ * cos + upZ * sin;
        float bx = -rightX * sin + upX * cos;
        float by = -rightY * sin + upY * cos;
        float bz = -rightZ * sin + upZ * cos;
        quad(additive, shape,
                x - ax - bx, y - ay - by, z - az - bz, argb,
                x + ax - bx, y + ay - by, z + az - bz, argb,
                x + ax + bx, y + ay + by, z + az + bz, argb,
                x - ax + bx, y - ay + by, z - az + bz, argb);
    }

    /** A camera-facing rectangle {@code w} x {@code h} (leaves fluttering: w shrinks as they turn). */
    public static void billboard(boolean additive, int shape, double x, double y, double z, float w, float h,
                                 float rotation, int argb) {
        float cos = (float) Math.cos(rotation);
        float sin = (float) Math.sin(rotation);
        float hw = w * 0.5f;
        float hh = h * 0.5f;
        float ax = (rightX * cos + upX * sin) * hw;
        float ay = (rightY * cos + upY * sin) * hw;
        float az = (rightZ * cos + upZ * sin) * hw;
        float bx = (-rightX * sin + upX * cos) * hh;
        float by = (-rightY * sin + upY * cos) * hh;
        float bz = (-rightZ * sin + upZ * cos) * hh;
        quad(additive, shape,
                x - ax - bx, y - ay - by, z - az - bz, argb,
                x + ax - bx, y + ay - by, z + az - bz, argb,
                x + ax + bx, y + ay + by, z + az + bz, argb,
                x - ax + bx, y - ay + by, z - az + bz, argb);
    }

    /** A camera-facing streak from (x0,y0,z0) to (x1,y1,z1), U along it (sparks, rain, beams). */
    public static void streak(boolean additive, int shape, double x0, double y0, double z0, double x1, double y1,
                              double z1, float width, int c0, int c1) {
        double dx = x1 - x0;
        double dy = y1 - y0;
        double dz = z1 - z0;
        // side = direction x view vector (towards the camera from the middle)
        double mx = (x0 + x1) * 0.5 - camX;
        double my = (y0 + y1) * 0.5 - camY;
        double mz = (z0 + z1) * 0.5 - camZ;
        double sx = dy * mz - dz * my;
        double sy = dz * mx - dx * mz;
        double sz = dx * my - dy * mx;
        double len = Math.sqrt(sx * sx + sy * sy + sz * sz);
        if (len < 1.0e-6) {
            return;
        }
        double k = width * 0.5 / len;
        sx *= k;
        sy *= k;
        sz *= k;
        quad(additive, shape,
                x0 - sx, y0 - sy, z0 - sz, c0,
                x1 - sx, y1 - sy, z1 - sz, c1,
                x1 + sx, y1 + sy, z1 + sz, c1,
                x0 + sx, y0 + sy, z0 + sz, c0);
    }

    /**
     * A real 3D capsule (a tapered body with hemispherical caps) oriented from the tail to the head, built from
     * {@code sides} quads around the axis. Lighting is baked per-vertex from {@code light} (the sun direction), so
     * the drop reads as a lit 3D object. UVs: x runs around the axis (0..1), y runs along it (0 at the tail pole,
     * 1 at the head pole). The head radius is larger, giving a teardrop/bead.
     */
    public static void capsule(boolean additive, int shape,
                              double ax, double ay, double az, double bx, double by, double bz,
                              float rTail, float rHead, int sides, int rings, float[] light, int base) {
        double dx = bx - ax;
        double dy = by - ay;
        double dz = bz - az;
        double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (len < 1.0e-5) {
            return;
        }
        double hx = dx / len;
        double hy = dy / len;
        double hz = dz / len;
        // orthonormal basis perpendicular to the axis: right, then up = axis x right
        double rx, ry, rz, ux, uy, uz;
        if (Math.abs(hy) < 0.99) {
            rx = 1;
            ry = 0;
            rz = 0;
            ux = hy * rz - hz * ry;
            uy = hz * rx - hx * rz;
            uz = hx * ry - hy * rx;
        } else {
            rx = 0;
            ry = 0;
            rz = 1;
            ux = hy * rz - hz * ry;
            uy = hz * rx - hx * rz;
            uz = hx * ry - hy * rx;
        }
        double ul = Math.sqrt(ux * ux + uy * uy + uz * uz);
        ux /= ul;
        uy /= ul;
        uz /= ul;

        // ---- body: a tapered tube, sides quads around ----
        for (int i = 0; i < sides; i++) {
            double u0 = i / (double) sides;
            double u1 = (i + 1) / (double) sides;
            double a0 = u0 * Math.PI * 2.0;
            double a1 = u1 * Math.PI * 2.0;
            double c0 = Math.cos(a0), s0 = Math.sin(a0);
            double c1 = Math.cos(a1), s1 = Math.sin(a1);
            double tx = ax + rTail * (c0 * rx + s0 * ux);
            double ty = ay + rTail * (c0 * ry + s0 * uy);
            double tz = az + rTail * (c0 * rz + s0 * uz);
            double hxv = bx + rHead * (c0 * rx + s0 * ux);
            double hyv = by + rHead * (c0 * ry + s0 * uy);
            double hzv = bz + rHead * (c0 * rz + s0 * uz);
            double tx2 = ax + rTail * (c1 * rx + s1 * ux);
            double ty2 = ay + rTail * (c1 * ry + s1 * uy);
            double tz2 = az + rTail * (c1 * rz + s1 * uz);
            double hxv2 = bx + rHead * (c1 * rx + s1 * ux);
            double hyv2 = by + rHead * (c1 * ry + s1 * uy);
            double hzv2 = bz + rHead * (c1 * rz + s1 * uz);
            int n0 = shade(c0 * rx + s0 * ux, c0 * ry + s0 * uy, c0 * rz + s0 * uz, light, base);
            int n1 = shade(c1 * rx + s1 * ux, c1 * ry + s1 * uy, c1 * rz + s1 * uz, light, base);
            quadUv(additive, shape,
                    tx, ty, tz, n0, (float) u0, 0f,
                    hxv, hyv, hzv, n0, (float) u0, 1f,
                    hxv2, hyv2, hzv2, n1, (float) u1, 1f,
                    tx2, ty2, tz2, n1, (float) u1, 0f);
        }

        // ---- caps: hemispheres centred at each end, bulging outward along the axis ----
        cap(additive, shape, ax, ay, az, -hx, -hy, -hz, rTail, sides, rings, rx, ry, rz, ux, uy, uz, light, base, 0f);
        cap(additive, shape, bx, by, bz, hx, hy, hz, rHead, sides, rings, rx, ry, rz, ux, uy, uz, light, base, 1f);
    }

    /** One hemispherical cap of a capsule. {@code oh} is the outward unit axis the cap bulges along. */
    private static void cap(boolean additive, int shape, double cx, double cy, double cz,
                            double ohx, double ohy, double ohz, float radius, int sides, int rings,
                            double rx, double ry, double rz, double ux, double uy, double uz,
                            float[] light, int base, float vBase) {
        for (int i = 0; i < sides; i++) {
            double u0 = i / (double) sides;
            double u1 = (i + 1) / (double) sides;
            for (int j = 0; j < rings; j++) {
                double v0 = j / (double) rings;
                double v1 = (j + 1) / (double) rings;
                double phi0 = v0 * Math.PI * 0.5;
                double phi1 = v1 * Math.PI * 0.5;
                double a0 = u0 * Math.PI * 2.0;
                double a1 = u1 * Math.PI * 2.0;
                // local direction: cos(phi)*outwardAxis + sin(phi)*(cos(a)*right + sin(a)*up)
                double[] p00 = capPoint(cx, cy, cz, ohx, ohy, ohz, radius, phi0, a0, rx, ry, rz, ux, uy, uz);
                double[] p10 = capPoint(cx, cy, cz, ohx, ohy, ohz, radius, phi0, a1, rx, ry, rz, ux, uy, uz);
                double[] p11 = capPoint(cx, cy, cz, ohx, ohy, ohz, radius, phi1, a1, rx, ry, rz, ux, uy, uz);
                double[] p01 = capPoint(cx, cy, cz, ohx, ohy, ohz, radius, phi1, a0, rx, ry, rz, ux, uy, uz);
                int n00 = capShade(phi0, a0, ohx, ohy, ohz, rx, ry, rz, ux, uy, uz, light, base);
                int n10 = capShade(phi0, a1, ohx, ohy, ohz, rx, ry, rz, ux, uy, uz, light, base);
                int n11 = capShade(phi1, a1, ohx, ohy, ohz, rx, ry, rz, ux, uy, uz, light, base);
                int n01 = capShade(phi1, a0, ohx, ohy, ohz, rx, ry, rz, ux, uy, uz, light, base);
                // tail cap: y runs from the pole (-0.15) to the body junction (0); head cap: from the junction (1)
                // to the pole (1.15) - so the caps never overlap the body and there is no double-drawn seam
                double y0 = vBase < 0.5 ? (-0.15 + 0.15 * v0) : (1.15 - 0.15 * v0);
                double y1 = vBase < 0.5 ? (-0.15 + 0.15 * v1) : (1.15 - 0.15 * v1);
                quadUv(additive, shape,
                        p00[0], p00[1], p00[2], n00, (float) u0, (float) y0,
                        p10[0], p10[1], p10[2], n10, (float) u1, (float) y0,
                        p11[0], p11[1], p11[2], n11, (float) u1, (float) y1,
                        p01[0], p01[1], p01[2], n01, (float) u0, (float) y1);
            }
        }
    }

    /** A point on a hemisphere: local dir = cos(phi)*oh + sin(phi)*(cos(a)*right + sin(a)*up). */
    private static double[] capPoint(double cx, double cy, double cz, double ohx, double ohy, double ohz, float radius,
                                     double phi, double a, double rx, double ry, double rz, double ux, double uy, double uz) {
        double cp = Math.cos(phi);
        double sp = Math.sin(phi);
        double ca = Math.cos(a);
        double sa = Math.sin(a);
        double nx = cp * ohx + sp * (ca * rx + sa * ux);
        double ny = cp * ohy + sp * (ca * ry + sa * uy);
        double nz = cp * ohz + sp * (ca * rz + sa * uz);
        return new double[]{cx + radius * nx, cy + radius * ny, cz + radius * nz};
    }

    /** World normal of a cap point, shaded. */
    private static int capShade(double phi, double a, double ohx, double ohy, double ohz,
                                double rx, double ry, double rz, double ux, double uy, double uz,
                                float[] light, int base) {
        double cp = Math.cos(phi);
        double sp = Math.sin(phi);
        double ca = Math.cos(a);
        double sa = Math.sin(a);
        double nx = cp * ohx + sp * (ca * rx + sa * ux);
        double ny = cp * ohy + sp * (ca * ry + sa * uy);
        double nz = cp * ohz + sp * (ca * rz + sa * uz);
        return shade(nx, ny, nz, light, base);
    }

    /** Shade a base colour by a world normal (light direction) into a vertex colour. */
    private static int shade(double nx, double ny, double nz, float[] light, int base) {
        double d = nx * light[0] + ny * light[1] + nz * light[2];
        double k = 0.30 + 0.70 * Math.max(0.0, d);
        int a = (base >>> 24) & 0xFF;
        int r = (int) (((base >>> 16) & 0xFF) * k);
        int g = (int) (((base >>> 8) & 0xFF) * k);
        int b = (int) ((base & 0xFF) * k);
        return (Math.min(255, a) << 24) | (Math.min(255, r) << 16) | (Math.min(255, g) << 8) | Math.min(255, b);
    }

    /**
     * A real 3D sphere built from {@code rings} x {@code sides} quads, centred at (x,y,z). Lighting baked per-vertex
     * from {@code light}. UVs: x around (0..1), y from the south pole (0) to the north pole (1). Used for true 3D
     * bubbles that refract the scene behind them.
     */
    public static void sphere3D(boolean additive, int shape, double x, double y, double z, float radius,
                               int sides, int rings, float[] light, int base) {
        // any orthonormal frame works for a sphere; use world axes directly (the sphere is isotropic)
        for (int i = 0; i < sides; i++) {
            double u0 = i / (double) sides;
            double u1 = (i + 1) / (double) sides;
            for (int j = 0; j < rings; j++) {
                double v0 = j / (double) rings;
                double v1 = (j + 1) / (double) rings;
                double th0 = v0 * Math.PI;
                double th1 = v1 * Math.PI;
                double a0 = u0 * Math.PI * 2.0;
                double a1 = u1 * Math.PI * 2.0;
                double[] p00 = spherePt(x, y, z, radius, th0, a0);
                double[] p10 = spherePt(x, y, z, radius, th0, a1);
                double[] p11 = spherePt(x, y, z, radius, th1, a1);
                double[] p01 = spherePt(x, y, z, radius, th1, a0);
                int n00 = shade(Math.sin(th0) * Math.cos(a0), Math.cos(th0), Math.sin(th0) * Math.sin(a0), light, base);
                int n10 = shade(Math.sin(th0) * Math.cos(a1), Math.cos(th0), Math.sin(th0) * Math.sin(a1), light, base);
                int n11 = shade(Math.sin(th1) * Math.cos(a1), Math.cos(th1), Math.sin(th1) * Math.sin(a1), light, base);
                int n01 = shade(Math.sin(th1) * Math.cos(a0), Math.cos(th1), Math.sin(th1) * Math.sin(a0), light, base);
                quadUv(additive, shape,
                        p00[0], p00[1], p00[2], n00, (float) u0, (float) v0,
                        p10[0], p10[1], p10[2], n10, (float) u1, (float) v0,
                        p11[0], p11[1], p11[2], n11, (float) u1, (float) v1,
                        p01[0], p01[1], p01[2], n01, (float) u0, (float) v1);
            }
        }
    }

    /** A point on a sphere of {@code radius} centred at the origin, given the local normal in spherical coords. */
    private static double[] spherePt(double cx, double cy, double cz, float radius, double th, double a) {
        double nx = Math.sin(th) * Math.cos(a);
        double ny = Math.cos(th);
        double nz = Math.sin(th) * Math.sin(a);
        return new double[]{cx + radius * nx, cy + radius * ny, cz + radius * nz};
    }

    /** A flat square lying in the XZ plane (ground decals: jump circles). */
    public static void ground(boolean additive, int shape, double x, double y, double z, float size, float rotation,
                              int argb) {
        float h = size * 0.5f;
        float cos = (float) Math.cos(rotation) * h;
        float sin = (float) Math.sin(rotation) * h;
        quad(additive, shape,
                x - cos + sin, y, z - sin - cos, argb,
                x + cos + sin, y, z + sin - cos, argb,
                x + cos - sin, y, z + sin + cos, argb,
                x - cos - sin, y, z - sin + cos, argb);
    }

    /** Colour of a ring / band at angle fraction {@code t} (0..1 around). */
    public interface Gradient {
        int at(float t);
    }

    /**
     * A horizontal band around (x, y, z): inner radius {@code r0} at height y0, outer {@code r1} at height y1
     * (a flat ring when y0 == y1, a cone or a wall otherwise). V runs from inner to outer edge.
     */
    public static void band(boolean additive, int shape, double x, double y0, double z, float r0, double y1, float r1,
                            int segments, Gradient inner, Gradient outer) {
        float step = (float) (Math.PI * 2.0 / segments);
        double pc = 1.0;
        double ps = 0.0;
        int pi = inner.at(0f);
        int po = outer.at(0f);
        for (int i = 1; i <= segments; i++) {
            double a = i * step;
            double c = Math.cos(a);
            double s = Math.sin(a);
            float t = i / (float) segments;
            int ci = inner.at(t);
            int co = outer.at(t);
            quadUv(additive, shape,
                    x + pc * r0, y0, z + ps * r0, pi, (i - 1f) / segments, 0f,
                    x + c * r0, y0, z + s * r0, ci, t, 0f,
                    x + c * r1, y1, z + s * r1, co, t, 1f,
                    x + pc * r1, y1, z + ps * r1, po, (i - 1f) / segments, 1f);
            pc = c;
            ps = s;
            pi = ci;
            po = co;
        }
    }

    /** A ribbon through points (xyz triples), {@code width} wide, facing the camera; V across, U along. */
    public static void ribbon(boolean additive, int shape, double[] points, int count, float width, Gradient color) {
        if (count < 2) {
            return;
        }
        double psx = 0;
        double psy = 0;
        double psz = 0;
        double px = 0;
        double py = 0;
        double pz = 0;
        // stable ribbon frame: the side vector is transported along the curve (parallel transport) instead of
        // being recomputed as cross(tangent, view) every step. That cross product flips 180° when the camera
        // crosses the ribbon's plane, which is exactly the ugly seam/twist the trail shows on turns; transporting
        // the previous normal keeps it smooth and always facing the camera without ever popping.
        double nx = 0;
        double ny = 0;
        double nz = 0;
        boolean haveN = false;
        int pc = 0;
        int last = (count - 1) * 3;
        // a closed loop (last point on the first): wrap the neighbours so the join has one shared edge, no seam
        boolean closed = count > 3 && Math.abs(points[0] - points[last]) < 1e-6
                && Math.abs(points[1] - points[last + 1]) < 1e-6 && Math.abs(points[2] - points[last + 2]) < 1e-6;
        for (int i = 0; i < count; i++) {
            double x = points[i * 3];
            double y = points[i * 3 + 1];
            double z = points[i * 3 + 2];
            int a = Math.max(0, i - 1);
            int b = Math.min(count - 1, i + 1);
            if (closed && (i == 0 || i == count - 1)) {
                a = count - 2;
                b = 1;
            }
            double dx = points[b * 3] - points[a * 3];
            double dy = points[b * 3 + 1] - points[a * 3 + 1];
            double dz = points[b * 3 + 2] - points[a * 3 + 2];
            double tlen = Math.sqrt(dx * dx + dy * dy + dz * dz);
            double tx, ty, tz;
            if (tlen < 1.0e-7) {
                tx = 1;
                ty = 0;
                tz = 0;
            } else {
                tx = dx / tlen;
                ty = dy / tlen;
                tz = dz / tlen;
            }
            // the direction this side should face (perpendicular to the tangent, towards the camera)
            double vx = x - camX;
            double vy = y - camY;
            double vz = z - camZ;
            double rx = ty * vz - tz * vy;
            double ry = tz * vx - tx * vz;
            double rz = tx * vy - ty * vx;
            double rlen = Math.sqrt(rx * rx + ry * ry + rz * rz);
            if (rlen < 1.0e-7) {
                // the camera sits on the ribbon's axis: pick any perpendicular
                rx = 1;
                ry = 0;
                rz = 0;
                rlen = 1;
            }
            rx /= rlen;
            ry /= rlen;
            rz /= rlen;
            if (!haveN) {
                nx = rx;
                ny = ry;
                nz = rz;
                haveN = true;
            } else {
                // pure parallel transport of the previous side vector onto this tangent. We deliberately do NOT
                // flip it back to face the camera: the flip is a hard sign change that pops exactly where the
                // ribbon turns, and since these ribbons are additive (both sides add up) the orientation does not
                // affect visibility. A consistent transported frame gives a perfectly smooth, seam-free ribbon.
                double d = nx * tx + ny * ty + nz * tz;
                double ex = nx - d * tx;
                double ey = ny - d * ty;
                double ez = nz - d * tz;
                double el = Math.sqrt(ex * ex + ey * ey + ez * ez);
                if (el < 1.0e-7) {
                    nx = rx;
                    ny = ry;
                    nz = rz;
                } else {
                    ex /= el;
                    ey /= el;
                    ez /= el;
                    nx = ex;
                    ny = ey;
                    nz = ez;
                }
            }
            double sx = nx * (width * 0.5);
            double sy = ny * (width * 0.5);
            double sz = nz * (width * 0.5);
            int c = color.at(i / (float) (count - 1));
            if (i > 0) {
                float u0 = (i - 1f) / (count - 1);
                float u1 = i / (float) (count - 1);
                quadUv(additive, shape,
                        px - psx, py - psy, pz - psz, pc, u0, 0f,
                        x - sx, y - sy, z - sz, c, u1, 0f,
                        x + sx, y + sy, z + sz, c, u1, 1f,
                        px + psx, py + psy, pz + psz, pc, u0, 1f);
            }
            px = x;
            py = y;
            pz = z;
            psx = sx;
            psy = sy;
            psz = sz;
            pc = c;
        }
    }

    /** A vertical ribbon through points (xyz triples): a curtain {@code height} tall, V up. */
    public static void curtain(boolean additive, int shape, double[] points, int count, float height,
                               Gradient bottom, Gradient top) {
        for (int i = 1; i < count; i++) {
            float u0 = (i - 1f) / (count - 1);
            float u1 = i / (float) (count - 1);
            double x0 = points[(i - 1) * 3];
            double y0 = points[(i - 1) * 3 + 1];
            double z0 = points[(i - 1) * 3 + 2];
            double x1 = points[i * 3];
            double y1 = points[i * 3 + 1];
            double z1 = points[i * 3 + 2];
            quadUv(additive, shape,
                    x0, y0, z0, bottom.at(u0), u0, 0f,
                    x1, y1, z1, bottom.at(u1), u1, 0f,
                    x1, y1 + height, z1, top.at(u1), u1, 1f,
                    x0, y0 + height, z0, top.at(u0), u0, 1f);
        }
    }

    /** Six faces of a box, each with a FILL gradient, plus its twelve edges as glowing beams. */
    public static void box(double x0, double y0, double z0, double x1, double y1, double z1, int fill, int edge,
                           float edgeWidth, boolean additiveEdges) {
        if ((fill >>> 24) != 0) {
            // faces (FILL shape: soft fade towards the face centre)
            quad(false, FILL, x0, y0, z0, fill, x1, y0, z0, fill, x1, y0, z1, fill, x0, y0, z1, fill);
            quad(false, FILL, x0, y1, z0, fill, x1, y1, z0, fill, x1, y1, z1, fill, x0, y1, z1, fill);
            quad(false, FILL, x0, y0, z0, fill, x1, y0, z0, fill, x1, y1, z0, fill, x0, y1, z0, fill);
            quad(false, FILL, x0, y0, z1, fill, x1, y0, z1, fill, x1, y1, z1, fill, x0, y1, z1, fill);
            quad(false, FILL, x0, y0, z0, fill, x0, y0, z1, fill, x0, y1, z1, fill, x0, y1, z0, fill);
            quad(false, FILL, x1, y0, z0, fill, x1, y0, z1, fill, x1, y1, z1, fill, x1, y1, z0, fill);
        }
        if ((edge >>> 24) != 0 && edgeWidth > 0f) {
            edgeBox(x0, y0, z0, x1, y1, z1, edge, edgeWidth, EDGE, additiveEdges);
        }
    }

    /**
     * A box drawn as six faces whose borders glow ({@link #EDGE} family). Each edge is the shared border of two faces
     * computed per pixel, so corners meet exactly: no overshooting streak ends, no gaps, no seams.
     */
    public static void edgeBox(double x0, double y0, double z0, double x1, double y1, double z1, int color,
                               float lineWidth, int style, boolean additive) {
        float w = (float) (x1 - x0);
        float h = (float) (y1 - y0);
        float d = (float) (z1 - z0);
        // bottom, top (x by z)
        edgeFace(additive, style, color, lineWidth, w, d, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1);
        edgeFace(additive, style, color, lineWidth, w, d, x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1);
        // north, south (x by y)
        edgeFace(additive, style, color, lineWidth, w, h, x0, y0, z0, x1, y0, z0, x1, y1, z0, x0, y1, z0);
        edgeFace(additive, style, color, lineWidth, w, h, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1);
        // west, east (z by y)
        edgeFace(additive, style, color, lineWidth, d, h, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0);
        edgeFace(additive, style, color, lineWidth, d, h, x1, y0, z0, x1, y0, z1, x1, y1, z1, x1, y1, z0);
    }

    /** One face of an edge box: corners go around, the first edge is {@code w} long, the second {@code h}. */
    public static void edgeFace(boolean additive, int style, int color, float lineWidth, float w, float h,
                                double x0, double y0, double z0, double x1, double y1, double z1,
                                double x2, double y2, double z2, double x3, double y3, double z3) {
        float pa = paramA;
        float pb = paramB;
        float pc = paramC;
        param(Math.max(w, 1.0e-3f), Math.max(h, 1.0e-3f), lineWidth);
        quadUv(additive, style, x0, y0, z0, color, 0f, 0f, x1, y1, z1, color, w, 0f, x2, y2, z2, color, w, h,
                x3, y3, z3, color, 0f, h);
        param(pa, pb, pc);
    }

    /**
     * A solid cube centred at (x, y, z) with half size {@code half}, turned by yaw / pitch / roll (radians). Faces
     * are shaded by a fixed light so it reads as a real block; {@code argb} per face can be given with
     * {@code faces} (6 colours: -x +x -y +y -z +z) or null to use one colour.
     */
    public static void cube(double x, double y, double z, float half, float yaw, float pitch, float roll, int argb,
                            int[] faces) {
        float cy = (float) Math.cos(yaw);
        float sy = (float) Math.sin(yaw);
        float cp = (float) Math.cos(pitch);
        float sp = (float) Math.sin(pitch);
        float cr = (float) Math.cos(roll);
        float sr = (float) Math.sin(roll);
        // rotation R = Ry * Rx * Rz, columns = local axes in world space
        float ax = cy * cr + sy * sp * sr;
        float ay = cp * sr;
        float az = -sy * cr + cy * sp * sr;
        float bx = -cy * sr + sy * sp * cr;
        float by = cp * cr;
        float bz = sy * sr + cy * sp * cr;
        float nx = sy * cp;
        float ny = -sp;
        float nz = cy * cp;
        cubeAxes(x, y, z, half, half, half, ax, ay, az, bx, by, bz, nx, ny, nz, argb, faces);
    }

    private static final float[] CORNER = new float[24];

    /** A box with half extents (hx, hy, hz) along three axes (unit vectors a, b, n). */
    public static void cubeAxes(double x, double y, double z, float hx, float hy, float hz,
                                float ax, float ay, float az, float bx, float by, float bz,
                                float nx, float ny, float nz, int argb, int[] faces) {
        float[] c = CORNER;
        for (int i = 0; i < 8; i++) {
            float sx = (i & 1) == 0 ? -hx : hx;
            float sy = (i & 2) == 0 ? -hy : hy;
            float sz = (i & 4) == 0 ? -hz : hz;
            c[i * 3] = ax * sx + bx * sy + nx * sz;
            c[i * 3 + 1] = ay * sx + by * sy + ny * sz;
            c[i * 3 + 2] = az * sx + bz * sy + nz * sz;
        }
        // faces as corner indices (going around), with their normals
        cubeFace(x, y, z, 0, 4, 6, 2, -ax, -ay, -az, faces != null ? faces[0] : argb);
        cubeFace(x, y, z, 1, 3, 7, 5, ax, ay, az, faces != null ? faces[1] : argb);
        cubeFace(x, y, z, 0, 1, 5, 4, -bx, -by, -bz, faces != null ? faces[2] : argb);
        cubeFace(x, y, z, 2, 6, 7, 3, bx, by, bz, faces != null ? faces[3] : argb);
        cubeFace(x, y, z, 0, 2, 3, 1, -nx, -ny, -nz, faces != null ? faces[4] : argb);
        cubeFace(x, y, z, 4, 5, 7, 6, nx, ny, nz, faces != null ? faces[5] : argb);
    }

    private static void cubeFace(double x, double y, double z, int i0, int i1, int i2, int i3, float nx, float ny,
                                 float nz, int argb) {
        // cull faces turned away from the camera: solids need no back faces
        float[] c = CORNER;
        double vx = x + c[i0 * 3] - camX;
        double vy = y + c[i0 * 3 + 1] - camY;
        double vz = z + c[i0 * 3 + 2] - camZ;
        if (vx * nx + vy * ny + vz * nz > 0) {
            return;
        }
        int shaded = shade(argb, nx, ny, nz);
        quad(false, SOLID,
                x + c[i0 * 3], y + c[i0 * 3 + 1], z + c[i0 * 3 + 2], shaded,
                x + c[i1 * 3], y + c[i1 * 3 + 1], z + c[i1 * 3 + 2], shaded,
                x + c[i2 * 3], y + c[i2 * 3 + 1], z + c[i2 * 3 + 2], shaded,
                x + c[i3 * 3], y + c[i3 * 3 + 1], z + c[i3 * 3 + 2], shaded);
    }

    /** Minecraft-like face shading: top full, sides 0.8 / 0.6, bottom 0.5, blended by the normal. */
    public static int shade(int argb, float nx, float ny, float nz) {
        float k = ny * ny * (ny > 0 ? 1f : 0.5f) + nx * nx * 0.6f + nz * nz * 0.8f;
        k = Math.min(1f, k);
        int r = (int) (((argb >> 16) & 0xFF) * k);
        int g = (int) (((argb >> 8) & 0xFF) * k);
        int b = (int) ((argb & 0xFF) * k);
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    public static double cameraX() {
        return camX;
    }

    public static double cameraY() {
        return camY;
    }

    public static double cameraZ() {
        return camZ;
    }

    public static float cameraForwardY() {
        return fwdY;
    }
}
