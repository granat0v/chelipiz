package zombie.client.render.fx;

import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;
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
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/WorldFx");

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
    /** Shock ripple that bends the frame: param = (radius 0..1, thickness 0..1, strength ~0..2); refraction batch. */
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
    /** Four-pointed star with curved-in sides and sharp tips, glowing (Particles "Spikes", totem pops). */
    public static final int SPIKE = 51;
    /** 3D rain streak body: a teardrop capsule along U, shaded by the baked vertex colour. */
    public static final int RAIN_BODY = 41;
    /** Water bead at the end of a rain streak: a small refractive sphere. */
    public static final int RAIN_BEAD = 42;
    /** True 3D bubble: a sphere mesh that refracts the scene behind it. */
    public static final int BUBBLE_3D = 43;
    /** A glowing plus / cross: two thin bars crossing, used by the Particles crosses type. */
    public static final int CROSS = 44;
    /** Lens glow: soft body, white-hot core, faint fringe. */
    public static final int LENS = 45;
    /** Energy trail for ribbons: tapers to the tail (U 0), white thread, flowing body, wide haze. */
    public static final int TRAIL = 46;
    /** Twinkling particle: round glow, four thin rays, pin-point core. */
    public static final int MOTE = 47;
    /** Pillar of light for streaks (U up): white thread, banded shaft, haze, fades up and into the ground. */
    public static final int PILLAR = 48;
    /** Scorched / charred ground ring under JumpCircles fire (non-bloom alpha pass). */
    public static final int SCORCH = 52;
    /** Volumetric bullet-in-glass fracture crack decal with parallax depth (refract + additive glow). */
    public static final int FRACTURE = 53;
    /** Soft procedural vapour/mist ribbon flowing along arc length U, seamless on turns. */
    public static final int WIND_MIST = 54;
    /** Unified single-pass neon beam ribbon (core + inner glow + outer halo) with zero seam overlap. */
    public static final int NEON_LINE = 55;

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
    private static zombie.client.render.gl.KawaseBlur bloomTight;
    private static zombie.client.render.gl.KawaseBlur bloomWide;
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

    /** The full shader (every shape): the fallback when too many variants exist. */
    private static ShaderProgram program;
    private static String vertexSource;
    private static String fragmentSource;
    /**
     * Shader variants specialised to the shapes a draw actually contains (and to the refraction pass). The shape
     * switch of world_fx.fsh is a long if/else chain over ~45 shapes; compiled as one program it costs every effect
     * the registers of the heaviest shape (low GPU occupancy), and software GL evaluates all of it per pixel. A
     * variant has the unused branches folded away. Keyed by shape mask, bit 63 = refraction pass.
     */
    private static final it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap<ShaderProgram> VARIANTS =
            new it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap<>();
    private static final int MAX_VARIANTS = 96;
    private static final java.util.regex.Pattern SHAPE_TEST = java.util.regex.Pattern.compile("shape == (\\d+)");
    private static ShaderProgram current;
    // uniform values of the frame, re-applied whenever another variant gets bound
    private static final float[] U_VIEW = new float[16];
    private static final float[] U_PROJ = new float[16];
    private static float uTime;
    private static float uScreenW;
    private static float uScreenH;
    private static float uDaylight;
    private static int uAdditive;
    private static float uOffX;
    private static float uOffY;
    private static float uOffZ;
    private static boolean refractPass;

    private static ShaderProgram variant(long shapes, boolean refract) {
        long key = (shapes & 0x7FFF_FFFF_FFFF_FFFFL) | (refract ? Long.MIN_VALUE : 0L);
        ShaderProgram p = VARIANTS.get(key);
        if (p != null) {
            return p;
        }
        if (VARIANTS.size() >= MAX_VARIANTS) {
            return program;
        }
        try {
            p = new ShaderProgram("zombie:world_fx#" + Long.toHexString(key), vertexSource,
                    specialise(fragmentSource, shapes, refract));
        } catch (RuntimeException e) {
            LOGGER.warn("World effects: specialised shader failed, using the full one", e);
            p = program;
        }
        VARIANTS.put(key, p);
        return p;
    }

    /** Folds every shape test the mask does not contain (and the refraction switch) to a constant. */
    static String specialise(String source, long shapes, boolean refract) {
        java.util.regex.Matcher m = SHAPE_TEST.matcher(source);
        StringBuilder out = new StringBuilder(source.length());
        while (m.find()) {
            int n = Integer.parseInt(m.group(1));
            boolean used = n < 63 && (shapes & (1L << n)) != 0;
            m.appendReplacement(out, used ? m.group() : "false");
        }
        m.appendTail(out);
        String s = out.toString();
        if ((shapes & (0xFL << EDGE)) == 0) {
            s = s.replace("shape >= 13 && shape <= 16", "false");
        }
        return s.replace("uRefract == 1", refract ? "true" : "false");
    }

    /** Binds the variant for a draw, re-applying the frame's uniforms when it changes. */
    private static void use(long shapes, boolean refract) {
        ShaderProgram p = variant(shapes, refract);
        if (p == current) {
            return;
        }
        current = p;
        p.bind();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            FloatBuffer m = stack.mallocFloat(16);
            m.put(U_VIEW).flip();
            glUniformMatrix4fv(p.uniform("uView"), false, m);
            m.clear();
            m.put(U_PROJ).flip();
            glUniformMatrix4fv(p.uniform("uProj"), false, m);
        }
        p.setFloat("uTime", uTime);
        p.setVec3("uOffset", uOffX, uOffY, uOffZ);
        p.setInt("uRefract", refract ? 1 : 0);
        p.setInt("uAdditive", uAdditive);
        p.setInt("uScene", 0);
        p.setVec2("uScreen", uScreenW, uScreenH);
        p.setFloat("uDaylight", uDaylight);
    }

    private static void setAdditive(int value) {
        uAdditive = value;
        if (current != null) {
            current.setInt("uAdditive", value);
        }
    }

    private static void setOffset(float x, float y, float z) {
        uOffX = x;
        uOffY = y;
        uOffZ = z;
        if (current != null) {
            current.setVec3("uOffset", x, y, z);
        }
    }
    private static int vertexArray;
    private static int vertexBuffer;
    private static int framebuffer;
    private static GlTexture boundColorRef;
    private static GlTexture boundDepthRef;
    private static int boundColorId = -1;
    private static int boundDepthId = -1;
    private static int boundWidth;
    private static int boundHeight;
    private static boolean depthOk;
    private static FloatBuffer upload;
    /**
     * Set after a failure of the GL side. Not permanent: a passing problem (a resize mid-frame, a driver hiccup, a
     * resource reload) used to switch every world effect off until a restart. Now the effects retry after a pause,
     * a few times, and the first failure is reported in the notifications with its reason.
     */
    private static boolean broken;
    private static long retryAt;
    private static int failures;
    private static boolean reported;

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

    private static volatile long lastWorldFrame;
    private static float frameSeconds;

    /**
     * True while the world is actually being drawn. A minimised window (or a frozen frame) still ticks the game, but
     * draws nothing: effects that spawn on ticks must not pile up then, or they all show at once on return.
     */
    public static boolean worldVisible() {
        long last = lastWorldFrame;
        return last != 0L && System.nanoTime() - last < 750_000_000L;
    }

    /**
     * Real seconds between the last two drawn world frames (up to 5 s; uncapped by the usual 0.1 s physics clamp).
     * Lifetimes must count this, not the clamped step: at low fps or after a stall a clamped clock makes effects live
     * longer, so more of them pile up and the fps drops further.
     */
    public static float frameSeconds() {
        return frameSeconds;
    }

    /** Seconds since start (wrapped), for animations. */
    public static float time() {
        return ((System.nanoTime() - START) / 1.0e9f) % 3600f;
    }

    // ================================================================== frame

    /** Right after the world (and the wet pass), before the hand: collect and draw this frame's effects. */
    public static void render() {
        long frameNow = System.nanoTime();
        frameSeconds = lastWorldFrame == 0L ? 0f : Math.min(5f, (frameNow - lastWorldFrame) / 1.0e9f);
        lastWorldFrame = frameNow;
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || !WorldProjection.isReady() || zombie.client.replay.ReplayRenderer.active()) {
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
        NORMAL.reset();
        ADDITIVE.reset();
        OPAQUE.reset();
        REFRACT.reset();
        MESHES.clear();
        XRAY_NORMAL.reset();
        XRAY_ADDITIVE.reset();
        BLOOM.reset();
        XRAY_BLOOM.reset();
        float delta = WorldProjection.tickDelta();
        zombie.client.dev.FxProfiler.lapStart();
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
        zombie.client.dev.FxProfiler.lap("w.build");
        zombie.client.dev.FxProfiler.count("w.v", NORMAL.count + ADDITIVE.count + OPAQUE.count
                + XRAY_NORMAL.count + XRAY_ADDITIVE.count);
        zombie.client.dev.FxProfiler.count("w.bloomv", BLOOM.count + XRAY_BLOOM.count);
        zombie.client.dev.FxProfiler.count("w.refrv", REFRACT.count);
        draw(mc);
    }

    private static void draw(MinecraftClient mc) {
        CrashBreadcrumb.mark("wfx-draw");
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        GlTexture depthTex = target.getDepthAttachment() instanceof GlTexture depth ? depth : null;
        int colorId = color.getGlId();
        int depthId = depthTex != null ? depthTex.getGlId() : 0;
        if (colorId == 0) {
            return;
        }
        STATE.save(2, GlStateBackup.FLAG_BLEND | GlStateBackup.FLAG_ARRAY_BUFFER
                | GlStateBackup.FLAG_CLEAR_COLOR | GlStateBackup.FLAG_RENDERBUFFER);
        try {
            GlStateBackup.neutral(false);
            init();
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            // Always attach the live vanilla textures (and detach them in finally): after F11/resize OpenGL may
            // delete the old textures and reuse their integer IDs, leaving an unbound FBO pointed at dead storage.
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, depthId, 0);
            if (color != boundColorRef || depthTex != boundDepthRef
                    || colorId != boundColorId || depthId != boundDepthId
                    || width != boundWidth || height != boundHeight) {
                if (depthId != 0 && glCheckFramebufferStatus(GL_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE) {
                    depthOk = true;
                } else {
                    depthOk = false;
                    glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
                    if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                        boundColorRef = null;
                        boundDepthRef = null;
                        boundColorId = -1;
                        boundDepthId = -1;
                        return;
                    }
                }
                boundColorRef = color;
                boundDepthRef = depthTex;
                boundColorId = colorId;
                boundDepthId = depthId;
                boundWidth = width;
                boundHeight = height;
            } else if (!depthOk) {
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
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

            VIEW.get(U_VIEW);
            WorldProjection.projection().get(U_PROJ);
            uTime = time();
            uScreenW = width;
            uScreenH = height;
            uDaylight = daylight(mc);
            uAdditive = 0;
            refractPass = false;
            current = null;
            setOffset(0f, 0f, 0f);

            if (!MESHES.isEmpty() || OPAQUE.count > 0) {
                // solids: write depth so they hide each other (the hand clears depth after this pass anyway)
                glDepthMask(depthOk);
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                setAdditive(0);
                for (Mesh mesh : MESHES) {
                    mesh.draw();
                }
                setOffset(0f, 0f, 0f);
                glBindVertexArray(vertexArray);
                glBindBuffer(GL_ARRAY_BUFFER, vertexBuffer);
                if (OPAQUE.count > 0) {
                    drawBatch(OPAQUE);
                }
                glDepthMask(false);
            }
            glBindVertexArray(vertexArray);
            glBindBuffer(GL_ARRAY_BUFFER, vertexBuffer);

            zombie.client.dev.FxProfiler.lap("w.opaque");
            if (REFRACT.count > 0 && copyScene(width, height)) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glActiveTexture(GL_TEXTURE0);
                glBindTexture(GL_TEXTURE_2D, sceneTexture);
                glBindSampler(0, 0);
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                setAdditive(0);
                refractPass = true;
                drawBatch(REFRACT);
                refractPass = false;
            }

            if (NORMAL.count > 0) {
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                setAdditive(0);
                drawBatch(NORMAL);
            }
            if (ADDITIVE.count > 0) {
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE, GL_ZERO, GL_ONE);
                setAdditive(1);
                drawBatch(ADDITIVE);
            }
            if (XRAY_NORMAL.count > 0 || XRAY_ADDITIVE.count > 0) {
                glDisable(GL_DEPTH_TEST);
                if (XRAY_NORMAL.count > 0) {
                    glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
                    setAdditive(0);
                    drawBatch(XRAY_NORMAL);
                }
                if (XRAY_ADDITIVE.count > 0) {
                    glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE, GL_ZERO, GL_ONE);
                    setAdditive(1);
                    drawBatch(XRAY_ADDITIVE);
                }
            }
            zombie.client.dev.FxProfiler.lap("w.draw");
            if (BLOOM.count > 0 || XRAY_BLOOM.count > 0) {
                bloom(width, height, depthTex, depthId);
                zombie.client.dev.FxProfiler.lap("w.bloom");
            }
        } catch (Throwable t) {
            fail("draw", t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    private static void fail(String where, Throwable t) {
        broken = true;
        failures++;
        retryAt = System.nanoTime() + 3_000_000_000L * failures;
        LOGGER.error("World effects failed ({}), attempt {}", where, failures, t);
        // GL state may be half set up: drop everything GL we own so the next attempt builds it all again
        if (program != null) {
            program.delete();
            program = null;
        }
        for (ShaderProgram v : VARIANTS.values()) {
            v.delete();
        }
        VARIANTS.clear();
        if (bloomComposite != null) {
            bloomComposite.delete();
            bloomComposite = null;
        }
        current = null;
        boundColorRef = null;
        boundDepthRef = null;
        boundColorId = -1;
        boundDepthId = -1;
        boundWidth = 0;
        boundHeight = 0;
        depthOk = false;
        if (vertexArray != 0) {
            glDeleteVertexArrays(vertexArray);
            vertexArray = 0;
        }
        if (vertexBuffer != 0) {
            glDeleteBuffers(vertexBuffer);
            vertexBuffer = 0;
        }
        if (framebuffer != 0) {
            glDeleteFramebuffers(framebuffer);
            framebuffer = 0;
        }
        if (bloomFramebuffer != 0) {
            glDeleteFramebuffers(bloomFramebuffer);
            bloomFramebuffer = 0;
        }
        if (bloomTight != null) {
            bloomTight.delete();
            bloomTight = null;
        }
        if (bloomWide != null) {
            bloomWide.delete();
            bloomWide = null;
        }
        if (bloomVao != 0) {
            glDeleteVertexArrays(bloomVao);
            bloomVao = 0;
        }
        bloomWidth = 0;
        bloomHeight = 0;
        if (bloomTexture != 0) {
            glDeleteTextures(bloomTexture);
            bloomTexture = 0;
        }
        if (sceneTexture != 0) {
            glDeleteTextures(sceneTexture);
            sceneTexture = 0;
        }
        if (sceneFramebuffer != 0) {
            glDeleteFramebuffers(sceneFramebuffer);
            sceneFramebuffer = 0;
        }
        sceneWidth = 0;
        sceneHeight = 0;
        if (halfDepthBuffer != 0) {
            glDeleteRenderbuffers(halfDepthBuffer);
            halfDepthBuffer = 0;
        }
        if (depthReadFramebuffer != 0) {
            glDeleteFramebuffers(depthReadFramebuffer);
            depthReadFramebuffer = 0;
        }
        halfDepthFormat = 0;
        halfDepthWidth = 0;
        halfDepthHeight = 0;
        halfDepthBroken = false;
        lastHalfDepthRef = null;
        lastHalfDepthId = -1;
        lastHalfDepthSrcW = 0;
        lastHalfDepthSrcH = 0;
        halfDepthVerified = false;
        if (!reported) {
            reported = true;
            String reason = t.getMessage() == null ? t.getClass().getSimpleName() : t.getMessage();
            if (reason.length() > 90) {
                reason = reason.substring(0, 90) + "…";
            }
            String text = reason;
            MinecraftClient.getInstance().execute(() -> zombie.client.hud.HudManager.NOTIFICATIONS.push(
                    zombie.client.render.font.Icons.WARNING, "World effects", text, 0xFFFF8A5B));
        }
    }

    /**
     * The glow pass: bloom sources go into their own target (sharing the world depth, so walls still hide them),
     * which is blurred twice — a tight and a wide halo — and added over the frame.
     */
    private static void bloom(int width, int height, GlTexture depthRef, int depthId) {
        CrashBreadcrumb.mark("wfx-bloom");
        if (bloomFramebuffer == 0) {
            bloomFramebuffer = glGenFramebuffers();
            bloomTight = new zombie.client.render.gl.KawaseBlur(true);
            bloomWide = new zombie.client.render.gl.KawaseBlur(true);
            bloomComposite = ShaderProgram.fromResources("zombie:bloom_composite",
                    "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/bloom_composite.fsh");
            bloomComposite.bind();
            bloomComposite.setInt("uTight", 0);
            bloomComposite.setInt("uWide", 1);
            bloomVao = glGenVertexArrays();
        }
        // bloom runs at half resolution: a glow is soft by nature, and this cuts the two Kawase passes (the
        // heaviest full-screen work in the frame) to a quarter of their pixel count for no visible loss
        int bw = Math.max(2, width >> 1);
        int bh = Math.max(2, height >> 1);
        if (bloomTexture == 0 || bloomWidth != bw || bloomHeight != bh) {
            glBindFramebuffer(GL_FRAMEBUFFER, bloomFramebuffer);
            if (bloomTexture != 0) {
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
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
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, bloomTexture, 0);
            bloomWidth = bw;
            bloomHeight = bh;
        }
        glBindFramebuffer(GL_FRAMEBUFFER, bloomFramebuffer);
        // the glow target is half size, so it needs a half-size copy of the world depth: attaching the full-size
        // depth would test every glow pixel against the depth of a different place on screen
        boolean bloomDepth = depthOk && halfDepth(depthRef, depthId, width, height, bw, bh);
        glViewport(0, 0, bw, bh);
        glColorMask(true, true, true, true);
        glClearColor(0f, 0f, 0f, 0f);
        glClear(GL_COLOR_BUFFER_BIT);
        setAdditive(1);
        refractPass = false;
        glBindVertexArray(vertexArray);
        glBindBuffer(GL_ARRAY_BUFFER, vertexBuffer);
        glEnable(GL_BLEND);
        glBlendFunc(GL_SRC_ALPHA, GL_ONE);
        glDepthMask(false);
        if (BLOOM.count > 0) {
            if (bloomDepth) {
                glEnable(GL_DEPTH_TEST);
                glDepthFunc(GL_LEQUAL);
            } else {
                glDisable(GL_DEPTH_TEST);
            }
            // the projection still maps to full-screen NDC; the half-res viewport clamps the rasterisation
            drawBatch(BLOOM);
        }
        if (XRAY_BLOOM.count > 0) {
            glDisable(GL_DEPTH_TEST);
            drawBatch(XRAY_BLOOM);
        }
        zombie.client.dev.FxProfiler.lap("w.b.src");
        bloomTight.render(bloomTexture, bw, bh, 3, 1.15f);
        // wide halo continues from tight's half-res result: identical reach, skips the two largest Kawase passes
        bloomWide.render(bloomTight.resultTexture(), bloomTight.resultWidth(), bloomTight.resultHeight(), 6, 1.1f);
        zombie.client.dev.FxProfiler.lap("w.b.blur");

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

    private static int halfDepthBuffer;
    private static int halfDepthFormat;
    private static int halfDepthWidth;
    private static int halfDepthHeight;
    private static int depthReadFramebuffer;
    private static boolean halfDepthBroken;
    private static GlTexture lastHalfDepthRef;
    private static int lastHalfDepthId = -1;
    private static int lastHalfDepthSrcW;
    private static int lastHalfDepthSrcH;
    private static boolean halfDepthVerified;

    /**
     * Copies the world depth, halved (nearest), into a renderbuffer attached to the bloom framebuffer (bound on
     * entry and on return). False when the driver refuses it — the glow is then drawn without depth.
     */
    private static boolean halfDepth(GlTexture depthRef, int depthId, int width, int height, int bw, int bh) {
        boolean sourceChanged = depthRef != lastHalfDepthRef || depthId != lastHalfDepthId
                || width != lastHalfDepthSrcW || height != lastHalfDepthSrcH;
        if (sourceChanged) {
            halfDepthBroken = false;
        }
        if (halfDepthBroken || depthId == 0) {
            return false;
        }
        int format = halfDepthFormat;
        if (sourceChanged || halfDepthBuffer == 0 || bw != halfDepthWidth || bh != halfDepthHeight) {
            glBindTexture(GL_TEXTURE_2D, depthId);
            format = glGetTexLevelParameteri(GL_TEXTURE_2D, 0, GL_TEXTURE_INTERNAL_FORMAT);
            glBindTexture(GL_TEXTURE_2D, 0);
            lastHalfDepthRef = depthRef;
            lastHalfDepthId = depthId;
            lastHalfDepthSrcW = width;
            lastHalfDepthSrcH = height;
            halfDepthVerified = false;
        }
        if (halfDepthBuffer == 0 || format != halfDepthFormat || bw != halfDepthWidth || bh != halfDepthHeight) {
            if (halfDepthBuffer == 0) {
                halfDepthBuffer = glGenRenderbuffers();
                depthReadFramebuffer = glGenFramebuffers();
            }
            glBindRenderbuffer(GL_RENDERBUFFER, halfDepthBuffer);
            glRenderbufferStorage(GL_RENDERBUFFER, format, bw, bh);
            glBindRenderbuffer(GL_RENDERBUFFER, 0);
            glBindFramebuffer(GL_FRAMEBUFFER, bloomFramebuffer);
            glFramebufferRenderbuffer(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_RENDERBUFFER, halfDepthBuffer);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                glFramebufferRenderbuffer(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_RENDERBUFFER, 0);
                halfDepthBroken = true;
                return false;
            }
            halfDepthFormat = format;
            halfDepthWidth = bw;
            halfDepthHeight = bh;
            halfDepthVerified = false;
        }
        if (!halfDepthVerified) {
            for (int i = 0; i < 16 && glGetError() != GL_NO_ERROR; i++) {
                // drop errors left by others: only the blit's own result matters below
            }
        }
        glBindFramebuffer(GL_READ_FRAMEBUFFER, depthReadFramebuffer);
        glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, depthId, 0);
        glBindFramebuffer(GL_DRAW_FRAMEBUFFER, bloomFramebuffer);
        if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE
                || glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
            glBindFramebuffer(GL_READ_FRAMEBUFFER, depthReadFramebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
            halfDepthBroken = true;
            return false;
        }
        glBlitFramebuffer(0, 0, width, height, 0, 0, bw, bh, GL_DEPTH_BUFFER_BIT, GL_NEAREST);
        glBindFramebuffer(GL_READ_FRAMEBUFFER, depthReadFramebuffer);
        glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
        glBindFramebuffer(GL_FRAMEBUFFER, bloomFramebuffer);
        if (!halfDepthVerified) {
            if (glGetError() != GL_NO_ERROR) {
                glFramebufferRenderbuffer(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_RENDERBUFFER, 0);
                halfDepthBroken = true;
                return false;
            }
            halfDepthVerified = true;
        }
        return true;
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
            if (sceneFramebuffer == 0) {
                sceneFramebuffer = glGenFramebuffers();
            }
            glBindFramebuffer(GL_FRAMEBUFFER, sceneFramebuffer);
            if (sceneTexture != 0) {
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
                glDeleteTextures(sceneTexture);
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
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, sceneTexture, 0);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
                glDeleteTextures(sceneTexture);
                sceneTexture = 0;
                sceneWidth = 0;
                sceneHeight = 0;
                return false;
            }
            sceneWidth = width;
            sceneHeight = height;
        }
        glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
        glBindFramebuffer(GL_DRAW_FRAMEBUFFER, sceneFramebuffer);
        if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE
                || glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
            return false;
        }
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
        // orphan and upload in one call: the driver never waits for the previous frame
        glBufferData(GL_ARRAY_BUFFER, upload, GL_STREAM_DRAW);
        use(batch.shapes, refractPass);
        glDrawArrays(GL_TRIANGLES, 0, batch.count);
    }

    private static void init() {
        if (program != null) {
            return;
        }
        vertexSource = zombie.client.fxutil.Resources.readString("assets/zombie/fx/world_fx.vsh");
        fragmentSource = zombie.client.fxutil.Resources.readString(
                "assets/zombie/fx/world_fx.fsh");
        program = new ShaderProgram("zombie:world_fx", vertexSource, fragmentSource);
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
        /** Bit n set when shape n was written: picks the specialised shader (see {@link #use}). */
        long shapes;

        void reset() {
            count = 0;
            shapes = 0L;
        }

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
            shapes |= 1L << (shape & 63);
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
        private long uploadedShapes;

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
                uploadedShapes = shapes;
                dirty = false;
            }
            if (uploaded == 0) {
                return;
            }
            setOffset((float) (baseX - camX), (float) (baseY - camY), (float) (baseZ - camZ));
            use(uploadedShapes, false);
            glDrawArrays(GL_TRIANGLES, 0, uploaded);
        }

        public int vertices() {
            return count;
        }
    }

    private static Mesh building;

    /** Starts (re)building {@code mesh} around an origin; following quad calls go into it. */
    public static void beginMesh(Mesh mesh, double originX, double originY, double originZ) {
        mesh.reset();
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

    /** The current glow multiplier (see {@link #glow}), to restore it after a few non-glowing pieces. */
    public static float glowStrength() {
        return glowMul;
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

    private static final float[] SUN_DIR = new float[3];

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
        SUN_DIR[0] = x;
        SUN_DIR[1] = y;
        SUN_DIR[2] = 0f;
        return SUN_DIR;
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
        double[] ct = cosTable(sides);
        double[] st = sinTable(sides);
        for (int i = 0; i < sides; i++) {
            float u0 = i / (float) sides;
            float u1 = (i + 1) / (float) sides;
            double n0x = ct[i] * rx + st[i] * ux, n0y = ct[i] * ry + st[i] * uy, n0z = ct[i] * rz + st[i] * uz;
            double n1x = ct[i + 1] * rx + st[i + 1] * ux, n1y = ct[i + 1] * ry + st[i + 1] * uy,
                    n1z = ct[i + 1] * rz + st[i + 1] * uz;
            int c0 = shade(n0x, n0y, n0z, light, base);
            int c1 = shade(n1x, n1y, n1z, light, base);
            quadUv(additive, shape,
                    ax + rTail * n0x, ay + rTail * n0y, az + rTail * n0z, c0, u0, 0f,
                    bx + rHead * n0x, by + rHead * n0y, bz + rHead * n0z, c0, u0, 1f,
                    bx + rHead * n1x, by + rHead * n1y, bz + rHead * n1z, c1, u1, 1f,
                    ax + rTail * n1x, ay + rTail * n1y, az + rTail * n1z, c1, u1, 0f);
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
        double[] ca = cosTable(sides);
        double[] sa = sinTable(sides);
        double[] cp = cosTable(rings * 4);
        double[] sp = sinTable(rings * 4);
        for (int i = 0; i < sides; i++) {
            float u0 = i / (float) sides;
            float u1 = (i + 1) / (float) sides;
            // around the axis: cos(a)*right + sin(a)*up for both edges of the slice
            double e0x = ca[i] * rx + sa[i] * ux;
            double e0y = ca[i] * ry + sa[i] * uy;
            double e0z = ca[i] * rz + sa[i] * uz;
            double e1x = ca[i + 1] * rx + sa[i + 1] * ux;
            double e1y = ca[i + 1] * ry + sa[i + 1] * uy;
            double e1z = ca[i + 1] * rz + sa[i + 1] * uz;
            for (int j = 0; j < rings; j++) {
                // phi runs over a quarter turn: table index j of a (rings * 4)-gon
                double c0 = cp[j];
                double s0 = sp[j];
                double c1 = cp[j + 1];
                double s1 = sp[j + 1];
                // local direction: cos(phi)*outwardAxis + sin(phi)*edge
                double n00x = c0 * ohx + s0 * e0x, n00y = c0 * ohy + s0 * e0y, n00z = c0 * ohz + s0 * e0z;
                double n10x = c0 * ohx + s0 * e1x, n10y = c0 * ohy + s0 * e1y, n10z = c0 * ohz + s0 * e1z;
                double n11x = c1 * ohx + s1 * e1x, n11y = c1 * ohy + s1 * e1y, n11z = c1 * ohz + s1 * e1z;
                double n01x = c1 * ohx + s1 * e0x, n01y = c1 * ohy + s1 * e0y, n01z = c1 * ohz + s1 * e0z;
                float v0 = j / (float) rings;
                float v1 = (j + 1) / (float) rings;
                // tail cap: y runs from the pole (-0.15) to the body junction (0); head cap: from the junction (1)
                // to the pole (1.15) - so the caps never overlap the body and there is no double-drawn seam
                float y0 = vBase < 0.5f ? (-0.15f + 0.15f * v0) : (1.15f - 0.15f * v0);
                float y1 = vBase < 0.5f ? (-0.15f + 0.15f * v1) : (1.15f - 0.15f * v1);
                quadUv(additive, shape,
                        cx + radius * n00x, cy + radius * n00y, cz + radius * n00z,
                        shade(n00x, n00y, n00z, light, base), u0, y0,
                        cx + radius * n10x, cy + radius * n10y, cz + radius * n10z,
                        shade(n10x, n10y, n10z, light, base), u1, y0,
                        cx + radius * n11x, cy + radius * n11y, cz + radius * n11z,
                        shade(n11x, n11y, n11z, light, base), u1, y1,
                        cx + radius * n01x, cy + radius * n01y, cz + radius * n01z,
                        shade(n01x, n01y, n01z, light, base), u0, y1);
            }
        }
    }

    private static final double[][] COS_TABLES = new double[33][];
    private static final double[][] SIN_TABLES = new double[33][];

    /** cos(2 pi i / n) for i = 0..n (n <= 32), cached: capsules are built thousands of times a frame. */
    private static double[] cosTable(int n) {
        double[] t = n < COS_TABLES.length ? COS_TABLES[n] : null;
        if (t == null) {
            t = new double[n + 1];
            for (int i = 0; i <= n; i++) {
                t[i] = Math.cos(i * Math.PI * 2.0 / n);
            }
            if (n < COS_TABLES.length) {
                COS_TABLES[n] = t;
            }
        }
        return t;
    }

    private static double[] sinTable(int n) {
        double[] t = n < SIN_TABLES.length ? SIN_TABLES[n] : null;
        if (t == null) {
            t = new double[n + 1];
            for (int i = 0; i <= n; i++) {
                t[i] = Math.sin(i * Math.PI * 2.0 / n);
            }
            if (n < SIN_TABLES.length) {
                SIN_TABLES[n] = t;
            }
        }
        return t;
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
        double[] ca = cosTable(sides);
        double[] sa = sinTable(sides);
        double[] ct = cosTable(rings * 2);
        double[] st = sinTable(rings * 2);
        for (int j = 0; j < rings; j++) {
            float v0 = j / (float) rings;
            float v1 = (j + 1) / (float) rings;
            double cth0 = ct[j], sth0 = st[j];
            double cth1 = ct[j + 1], sth1 = st[j + 1];
            double y0 = y + radius * cth0;
            double y1 = y + radius * cth1;
            for (int i = 0; i < sides; i++) {
                float u0 = i / (float) sides;
                float u1 = (i + 1) / (float) sides;
                double ca0 = ca[i], sa0 = sa[i];
                double ca1 = ca[i + 1], sa1 = sa[i + 1];
                double n00x = sth0 * ca0, n00z = sth0 * sa0;
                double n10x = sth0 * ca1, n10z = sth0 * sa1;
                double n11x = sth1 * ca1, n11z = sth1 * sa1;
                double n01x = sth1 * ca0, n01z = sth1 * sa0;
                quadUv(additive, shape,
                        x + radius * n00x, y0, z + radius * n00z, shade(n00x, cth0, n00z, light, base), u0, v0,
                        x + radius * n10x, y0, z + radius * n10z, shade(n10x, cth0, n10z, light, base), u1, v0,
                        x + radius * n11x, y1, z + radius * n11z, shade(n11x, cth1, n11z, light, base), u1, v1,
                        x + radius * n01x, y1, z + radius * n01z, shade(n01x, cth1, n01z, light, base), u0, v1);
            }
        }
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

    /**
     * Smooth camera-facing ribbon along points (xyz triples) with arc-length U (in world blocks) so procedural
     * noise never stretches, stable side alignment on sharp turns (never twists to edge-on or flips 180 deg),
     * and exact shared edge vertices between neighbouring quads so zero seams or double-blended overlaps appear.
     */
    public static void ribbonSmooth(boolean additive, int shape, double[] points, int count, float width,
                                    Gradient color, Gradient widthMul) {
        if (count < 2) {
            return;
        }
        double px = 0, py = 0, pz = 0;
        double psx = 0, psy = 0, psz = 0;
        double prevNx = 0, prevNy = 0, prevNz = 0;
        boolean haveN = false;
        double arc = 0.0;
        float prevU = 0f;
        int pc = 0;
        for (int i = 0; i < count; i++) {
            double x = points[i * 3];
            double y = points[i * 3 + 1];
            double z = points[i * 3 + 2];
            if (i > 0) {
                double sx = x - px;
                double sy = y - py;
                double sz = z - pz;
                arc += Math.sqrt(sx * sx + sy * sy + sz * sz);
            }
            int a = Math.max(0, i - 1);
            int b = Math.min(count - 1, i + 1);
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
            // Vector from the ribbon point toward the camera
            double vx = camX - x;
            double vy = camY - y;
            double vz = camZ - z;
            double vlen = Math.sqrt(vx * vx + vy * vy + vz * vz);
            if (vlen > 1.0e-7) {
                vx /= vlen;
                vy /= vlen;
                vz /= vlen;
            } else {
                vx = 0;
                vy = 1;
                vz = 0;
            }
            double align = Math.abs(tx * vx + ty * vy + tz * vz);
            double rx = ty * vz - tz * vy;
            double ry = tz * vx - tx * vz;
            double rz = tx * vy - ty * vx;
            double rlen = Math.sqrt(rx * rx + ry * ry + rz * rz);
            double nx, ny, nz;
            if (rlen < 1.0e-5) {
                if (haveN) {
                    double d = prevNx * tx + prevNy * ty + prevNz * tz;
                    nx = prevNx - d * tx;
                    ny = prevNy - d * ty;
                    nz = prevNz - d * tz;
                    double nl = Math.sqrt(nx * nx + ny * ny + nz * nz);
                    if (nl > 1.0e-5) {
                        nx /= nl;
                        ny /= nl;
                        nz /= nl;
                    } else {
                        nx = prevNx;
                        ny = prevNy;
                        nz = prevNz;
                    }
                } else {
                    nx = Math.abs(ty) < 0.9 ? 1 : 0;
                    ny = Math.abs(ty) < 0.9 ? 0 : 1;
                    nz = 0;
                }
            } else {
                nx = rx / rlen;
                ny = ry / rlen;
                nz = rz / rlen;
                if (haveN) {
                    // Keep the ribbon side coherent with the previous segment so turns never bow-tie or flip.
                    double dot = nx * prevNx + ny * prevNy + nz * prevNz;
                    if (dot < 0.0) {
                        nx = -nx;
                        ny = -ny;
                        nz = -nz;
                        dot = -dot;
                    }
                    // When viewing almost straight down the tangent, ease toward the previous normal to kill popping.
                    if (align > 0.85 || dot < 0.2) {
                        double d = prevNx * tx + prevNy * ty + prevNz * tz;
                        double pxn = prevNx - d * tx;
                        double pyn = prevNy - d * ty;
                        double pzn = prevNz - d * tz;
                        double pl = Math.sqrt(pxn * pxn + pyn * pyn + pzn * pzn);
                        if (pl > 1.0e-5) {
                            double blend = align > 0.85 ? Math.min(1.0, (align - 0.85) / 0.14) : 0.65;
                            nx = nx * (1.0 - blend) + (pxn / pl) * blend;
                            ny = ny * (1.0 - blend) + (pyn / pl) * blend;
                            nz = nz * (1.0 - blend) + (pzn / pl) * blend;
                            double nl = Math.sqrt(nx * nx + ny * ny + nz * nz);
                            if (nl > 1.0e-5) {
                                nx /= nl;
                                ny /= nl;
                                nz /= nl;
                            }
                        }
                    }
                }
            }
            prevNx = nx;
            prevNy = ny;
            prevNz = nz;
            haveN = true;

            float k = i / (float) (count - 1);
            float w = width * (widthMul == null ? 1f : Float.intBitsToFloat(widthMul.at(k)));
            double sx = nx * (w * 0.5);
            double sy = ny * (w * 0.5);
            double sz = nz * (w * 0.5);
            int c = color.at(k);
            float u = (float) arc;
            if (i > 0) {
                quadUv(additive, shape,
                        px - psx, py - psy, pz - psz, pc, prevU, 0f,
                        x - sx, y - sy, z - sz, c, u, 0f,
                        x + sx, y + sy, z + sz, c, u, 1f,
                        px + psx, py + psy, pz + psz, pc, prevU, 1f);
            }
            px = x;
            py = y;
            pz = z;
            psx = sx;
            psy = sy;
            psz = sz;
            prevU = u;
            pc = c;
        }
    }

    /**
     * Volumetric non-flat 3D gust/streak ribbon: two orthogonal tapered strips sharing the curve spine so the
     * line reads with true 3D thickness from every viewing angle (zero flat billboard pop, zero bloom required).
     */
    public static void ribbonCross(boolean additive, int shape, double[] points, int count, float[] halfWidths,
                                   Gradient color) {
        if (count < 2) {
            return;
        }
        double n1x = 0, n1y = 1, n1z = 0;
        double n2x = 1, n2y = 0, n2z = 0;
        double px = 0, py = 0, pz = 0;
        double p1x = 0, p1y = 0, p1z = 0;
        double p2x = 0, p2y = 0, p2z = 0;
        int pc = 0;
        boolean init = false;
        for (int i = 0; i < count; i++) {
            double x = points[i * 3];
            double y = points[i * 3 + 1];
            double z = points[i * 3 + 2];
            int a = Math.max(0, i - 1);
            int b = Math.min(count - 1, i + 1);
            double tx = points[b * 3] - points[a * 3];
            double ty = points[b * 3 + 1] - points[a * 3 + 1];
            double tz = points[b * 3 + 2] - points[a * 3 + 2];
            double tl = Math.sqrt(tx * tx + ty * ty + tz * tz);
            if (tl < 1.0e-7) {
                tx = 1;
                ty = 0;
                tz = 0;
            } else {
                tx /= tl;
                ty /= tl;
                tz /= tl;
            }
            if (!init) {
                double ux = Math.abs(ty) < 0.9 ? 0 : 1;
                double uy = Math.abs(ty) < 0.9 ? 1 : 0;
                double uz = 0;
                n1x = ty * uz - tz * uy;
                n1y = tz * ux - tx * uz;
                n1z = tx * uy - ty * ux;
                double l1 = Math.sqrt(n1x * n1x + n1y * n1y + n1z * n1z);
                n1x /= l1;
                n1y /= l1;
                n1z /= l1;
                init = true;
            } else {
                double d = n1x * tx + n1y * ty + n1z * tz;
                n1x -= d * tx;
                n1y -= d * ty;
                n1z -= d * tz;
                double l1 = Math.sqrt(n1x * n1x + n1y * n1y + n1z * n1z);
                if (l1 > 1.0e-6) {
                    n1x /= l1;
                    n1y /= l1;
                    n1z /= l1;
                }
            }
            n2x = ty * n1z - tz * n1y;
            n2y = tz * n1x - tx * n1z;
            n2z = tx * n1y - ty * n1x;
            float hw = halfWidths[i];
            double s1x = n1x * hw, s1y = n1y * hw, s1z = n1z * hw;
            double s2x = n2x * hw, s2y = n2y * hw, s2z = n2z * hw;
            float k = i / (float) (count - 1);
            int c = color.at(k);
            if (i > 0) {
                float u0 = (i - 1f) / (count - 1);
                quadUv(additive, shape,
                        px - p1x, py - p1y, pz - p1z, pc, u0, 0f,
                        x - s1x, y - s1y, z - s1z, c, k, 0f,
                        x + s1x, y + s1y, z + s1z, c, k, 1f,
                        px + p1x, py + p1y, pz + p1z, pc, u0, 1f);
                quadUv(additive, shape,
                        px - p2x, py - p2y, pz - p2z, pc, u0, 0f,
                        x - s2x, y - s2y, z - s2z, c, k, 0f,
                        x + s2x, y + s2y, z + s2z, c, k, 1f,
                        px + p2x, py + p2y, pz + p2z, pc, u0, 1f);
            }
            px = x;
            py = y;
            pz = z;
            p1x = s1x;
            p1y = s1y;
            p1z = s1z;
            p2x = s2x;
            p2y = s2y;
            p2z = s2z;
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
