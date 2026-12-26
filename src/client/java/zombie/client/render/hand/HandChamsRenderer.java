package zombie.client.render.hand;

import zombie.client.module.impl.render.HandChams;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.KawaseBlur;
import zombie.client.render.gl.RenderTarget;
import zombie.client.render.gl.ShaderProgram;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Raw-GL side of {@link HandChams}.
 *
 * <p>Order inside {@code GameRenderer.renderHand} (the depth buffer was cleared just before it):</p>
 * <ol>
 *     <li>HEAD: the finished world is copied aside, and the parts the effect applies to are chosen.</li>
 *     <li>Vanilla draws those parts of the hand (its item renderer flushes them itself).</li>
 *     <li>RETURN: the frame with the hand is copied too. A small coverage mask is built from the depth buffer.
 *     Depending on the mode it is blurred (glow), the world is blurred (glass, crystals), or a tiny fluid is
 *     stepped (flame, smoke). Then the composite shader redraws the frame.</li>
 *     <li>When only the arm or only the items change, the remaining parts are drawn normally afterwards.</li>
 * </ol>
 */
public final class HandChamsRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/HandChams");
    private static final GlStateBackup STATE = new GlStateBackup();

    /** Which parts of the first-person view vanilla may draw right now. */
    private static boolean drawArms = true;
    private static boolean drawItems = true;
    private static boolean active;
    private static boolean nested;
    private static boolean broken;
    private static long retryAt;
    private static int failures;

    private static ShaderProgram composite;
    /** The composite compiled once per mode (lazily), see {@link ShaderProgram#inject}. */
    private static final ShaderProgram[] COMPOSITES = new ShaderProgram[8];

    private static ShaderProgram compositeFor(int mode) {
        int i = Math.max(0, Math.min(COMPOSITES.length - 1, mode));
        if (COMPOSITES[i] == null) {
            COMPOSITES[i] = ShaderProgram.fromResources("zombie:hand_chams_" + i,
                    "assets/zombie/fx/hand_bounds.vsh", "assets/zombie/fx/hand_chams.fsh",
                    "#define MODE " + i);
        }
        return COMPOSITES[i];
    }
    private static ShaderProgram prepProgram;
    private static ShaderProgram fluidProgram;
    private static ShaderProgram normalProgram;
    private static ShaderProgram reduceProgram;
    private static ShaderProgram tintProgram;
    private static KawaseBlur blur;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static int mainFramebuffer;
    private static final RenderTarget SCENE = new RenderTarget();
    private static final RenderTarget HAND = new RenderTarget();
    private static final RenderTarget PREP = new RenderTarget(false, false, GL_RGBA16F);
    /** Successive 4x4 averages of the coverage, down to 1x1. */
    private static final RenderTarget[] REDUCE = new RenderTarget[8];
    /** Screen bounds of the hand, 4x4 merged down to one texel (hand_bounds.fsh). */
    private static final RenderTarget[] BOUNDS = new RenderTarget[8];
    private static ShaderProgram boundsProgram;
    /** Weighted colour of the item and hand, and its averages down to 1x1 ("item colour"). */
    private static final RenderTarget TINT = new RenderTarget(false, false, GL_RGBA16F);
    private static final RenderTarget[] REDUCE_TINT = new RenderTarget[8];
    private static final RenderTarget NORMAL = new RenderTarget(false, false, GL_RGBA16F);
    private static final RenderTarget[] FLUID = {
            new RenderTarget(false, false, GL_RGBA16F), new RenderTarget(false, false, GL_RGBA16F)};
    private static int fluidCurrent;
    private static int fluidMode = -1;

    private static long lastNanos;
    private static float time;
    private static final float[] PARAMS = new float[8];

    private HandChamsRenderer() {
    }

    public static boolean drawArms() {
        return drawArms;
    }

    public static boolean drawItems() {
        return drawItems;
    }

    // ================================================================== hooks

    /** {@code renderHand} HEAD, after the hand was allowed to render. */
    public static void beginHand() {
        if (nested) {
            return;
        }
        active = false;
        drawArms = true;
        drawItems = true;
        HandChams module = HandChams.active();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || module == null || mc.player == null || !mc.options.getPerspective().isFirstPerson()
                || mc.options.hudHidden) {
            return;
        }
        Framebuffer framebuffer = mc.getFramebuffer();
        if (!(framebuffer.getColorAttachment() instanceof GlTexture color)
                || framebuffer.textureWidth <= 0 || framebuffer.textureHeight <= 0) {
            return;
        }
        STATE.save(1, 0);
        try {
            GlStateBackup.neutral(false);
            init();
            copy(color.getGlId(), SCENE, framebuffer.textureWidth, framebuffer.textureHeight);
            active = true;
            drawArms = module.target() != 2;
            drawItems = module.target() != 1;
        } catch (Throwable t) {
            fail(t);
        } finally {
            if (mainFramebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, mainFramebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    /**
     * {@code renderHand} RETURN.
     *
     * @return true when the parts the effect does not apply to still have to be drawn (by a second, nested
     * {@code renderHand} call wrapped in {@link #beginRest()} / {@link #endRest()})
     */
    public static boolean endHand() {
        if (nested || !active) {
            return false;
        }
        active = false;
        HandChams module = HandChams.active();
        if (module != null) {
            render(module);
        }
        boolean rest = !(drawArms && drawItems);
        drawArms = !drawArms;
        drawItems = !drawItems;
        if (!rest) {
            drawArms = true;
            drawItems = true;
        }
        return rest;
    }

    public static void beginRest() {
        nested = true;
    }

    public static void endRest() {
        nested = false;
        drawArms = true;
        drawItems = true;
    }

    // ================================================================== passes

    private static void render(HandChams module) {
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
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 1f / 60f : Math.min(0.1f, Math.max(0f, (now - lastNanos) / 1.0e9f));
        lastNanos = now;
        time = (time + dt * module.speed()) % 3600f;

        STATE.save(10, GlStateBackup.FLAG_BLEND | GlStateBackup.FLAG_CLEAR_COLOR);
        try {
            GlStateBackup.neutral(false);
            glDisable(GL_BLEND);
            glDepthMask(false);
            zombie.client.dev.FxProfiler.lapStart();
            copy(color.getGlId(), HAND, width, height);
            zombie.client.dev.FxProfiler.lap("h.copy");

            // coverage mask (mip-mapped: the top level is the hand's centre)
            int div = module.divisor();
            int lw = Math.max(1, width / div);
            int lh = Math.max(1, height / div);
            PREP.ensureSize(lw, lh);
            PREP.bindAsOutput();
            glBindVertexArray(vertexArray);
            bind(0, depth.getGlId(), nearest);
            bind(1, HAND.texture(), linear);
            prepProgram.bind();
            prepProgram.setInt("uDepth", 0);
            prepProgram.setInt("uHand", 1);
            prepProgram.setVec2("uLowTexel", 1f / lw, 1f / lh);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            zombie.client.dev.FxProfiler.lap("h.prep");
            int centre = reduce(PREP.texture(), REDUCE, lw, lh);
            zombie.client.dev.FxProfiler.lap("h.reduce");
            int itemTexture = centre;
            boolean useItem = module.itemColour();
            if (useItem) {
                TINT.ensureSize(lw, lh);
                TINT.bindAsOutput();
                bind(0, depth.getGlId(), nearest);
                bind(1, HAND.texture(), linear);
                tintProgram.bind();
                tintProgram.setInt("uDepth", 0);
                tintProgram.setInt("uHand", 1);
                glDrawArrays(GL_TRIANGLES, 0, 3);
                itemTexture = reduce(TINT.texture(), REDUCE_TINT, lw, lh);
            }
            float aspect = width / (float) height;
            float tanHalf = (float) Math.tan(Math.toRadians(70.0) / 2.0);
            int mode = module.mode();
            boolean needsNormal = mode != HandChams.GRADIENT && mode != HandChams.SMOKE;

            // smooth normals (least-squares plane fit on 1/z) — skipped for gradient & smoke which don't read them
            if (needsNormal) {
                NORMAL.ensureSize(lw, lh);
                NORMAL.bindAsOutput();
                bind(0, depth.getGlId(), nearest);
                normalProgram.bind();
                normalProgram.setInt("uDepth", 0);
                normalProgram.setVec2("uLowTexel", 1f / lw, 1f / lh);
                normalProgram.setVec2("uTanHalf", tanHalf * aspect, tanHalf);
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }

            zombie.client.dev.FxProfiler.lap("h.normal");
            int blurTexture = PREP.texture();
            int strength = module.blurStrength();
            if (strength > 0) {
                if (module.blursWorld()) {
                    blur.render(SCENE.texture(), width, height, strength, 1f);
                } else {
                    blur.render(PREP.texture(), lw, lh, strength, 1f);
                }
                blurTexture = blur.resultTexture();
            }

            zombie.client.dev.FxProfiler.lap("h.blur");
            int fluidTexture = PREP.texture();
            if (module.usesFluid()) {
                fluidTexture = stepFluid(module, mode, lw, lh, width / (float) height, dt);
            } else {
                fluidMode = -1;
            }

            int bounds = bounds(PREP.texture(), fluidTexture, module.usesFluid(), lw, lh);
            zombie.client.dev.FxProfiler.lap("h.fluid");
            // composite into the main colour buffer
            glBindFramebuffer(GL_FRAMEBUFFER, mainFramebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                return;
            }
            glViewport(0, 0, width, height);
            glBindVertexArray(vertexArray);
            bind(0, SCENE.texture(), linear);
            bind(1, HAND.texture(), linear);
            bind(2, depth.getGlId(), nearest);
            bind(3, PREP.texture(), linear);
            bind(4, blurTexture, linear);
            bind(5, fluidTexture, linear);
            bind(6, needsNormal ? NORMAL.texture() : PREP.texture(), linear);
            bind(7, centre, linear);
            bind(8, itemTexture, linear);
            bind(9, bounds, nearest);
            glActiveTexture(GL_TEXTURE0);

            composite = compositeFor(mode);
            composite.bind();
            composite.setInt("uScene", 0);
            composite.setInt("uHand", 1);
            composite.setInt("uDepth", 2);
            composite.setInt("uPrep", 3);
            composite.setInt("uBlur", 4);
            composite.setInt("uFluid", 5);
            composite.setInt("uNormal", 6);
            composite.setInt("uCentre", 7);
            composite.setInt("uItem", 8);
            composite.setInt("uBounds", 9);
            float pad = padding(module, mode, div, width, height);
            composite.setVec2("uPad", pad / width, pad / height);
            composite.setFloat("uUseItem", useItem ? 1f : 0f);
            composite.setFloat("uRim", Math.max(2f, 4f * height / 1080f));
            composite.setVec2("uTexel", 1f / width, 1f / height);
            composite.setFloat("uAspect", aspect);
            composite.setFloat("uTime", time);
            composite.setVec2("uTanHalf", tanHalf * aspect, tanHalf);
            if (composite.uniform("uMode") >= 0) {
                composite.setInt("uMode", mode);
            }
            composite.setFloat("uOpacity", module.opacity());
            int a = module.colourA();
            int b = module.colourB();
            composite.setVec3("uColA", ((a >> 16) & 0xFF) / 255f, ((a >> 8) & 0xFF) / 255f, (a & 0xFF) / 255f);
            composite.setVec3("uColB", ((b >> 16) & 0xFF) / 255f, ((b >> 8) & 0xFF) / 255f, (b & 0xFF) / 255f);
            module.params(PARAMS, height / 1080f);
            glUniform1fv(composite.uniform("uP"), PARAMS);
            glDrawArrays(GL_TRIANGLES, 0, 6);
            zombie.client.dev.FxProfiler.lap("h.comp");
        } catch (Throwable t) {
            fail(t);
        } finally {
            if (mainFramebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, mainFramebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    /** Averages {@code start} (lw x lh) down to one texel through {@code chain}; returns that texture. */
    /** How far (pixels) the mode changes the frame outside the hand's coverage. */
    private static float padding(HandChams module, int mode, int div, int width, int height) {
        float pad = 2f * div + 6f;
        pad += Math.max(2f, 4f * height / 1080f);
        if (mode == HandChams.GRADIENT) {
            pad += PARAMS_OUTLINE_MAX * height / 1080f;
        }
        if (!module.blursWorld() && module.blurStrength() > 0) {
            pad += KawaseBlur.reach(module.blurStrength()) * div;
        }
        if (mode == HandChams.GLASS) {
            pad += 14f;
        } else if (mode == HandChams.HOLOGRAM) {
            pad += 0.04f * width;
        } else if (mode == HandChams.FLAME || mode == HandChams.SMOKE) {
            pad += 8f;
        }
        return pad;
    }

    /** Upper bound of the gradient outline width at 1080p (the setting's maximum plus its 0.5x tap). */
    private static final float PARAMS_OUTLINE_MAX = 12f;

    private static int bounds(int prep, int fluid, boolean useFluid, int lw, int lh) {
        // Ensure every reduction target is sized BEFORE binding uFluid on unit 1, so texture creation
        // never clobbers unit 1 or triggers a self-sampling feedback loop on Flame / Smoke.
        int sw = lw;
        int sh = lh;
        int levels = 0;
        for (RenderTarget target : BOUNDS) {
            int w = Math.max(1, (sw + 3) / 4);
            int h = Math.max(1, (sh + 3) / 4);
            target.ensureSize(w, h);
            levels++;
            sw = w;
            sh = h;
            if (w == 1 && h == 1) {
                break;
            }
        }
        boundsProgram.bind();
        boundsProgram.setInt("uSource", 0);
        boundsProgram.setInt("uFluid", 1);
        boundsProgram.setInt("uUseFluid", useFluid ? 1 : 0);
        glBindVertexArray(vertexArray);
        bind(1, useFluid ? fluid : prep, nearest);
        int source = prep;
        sw = lw;
        sh = lh;
        for (int i = 0; i < levels; i++) {
            RenderTarget target = BOUNDS[i];
            int w = Math.max(1, (sw + 3) / 4);
            int h = Math.max(1, (sh + 3) / 4);
            target.bindAsOutput();
            bind(0, source, nearest);
            boundsProgram.setInt("uFirst", i == 0 ? 1 : 0);
            glUniform2i(boundsProgram.uniform("uSourceSize"), sw, sh);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            source = target.texture();
            sw = w;
            sh = h;
        }
        return source;
    }

    private static int reduce(int start, RenderTarget[] chain, int lw, int lh) {
        reduceProgram.bind();
        reduceProgram.setInt("uSource", 0);
        int source = start;
        int sw = lw;
        int sh = lh;
        for (RenderTarget target : chain) {
            int w = Math.max(1, (sw + 3) / 4);
            int h = Math.max(1, (sh + 3) / 4);
            target.ensureSize(w, h);
            target.bindAsOutput();
            bind(0, source, linear);
            reduceProgram.setVec2("uSourceTexel", 1f / sw, 1f / sh);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            source = target.texture();
            sw = w;
            sh = h;
            if (w == 1 && h == 1) {
                break;
            }
        }
        return source;
    }

    private static int stepFluid(HandChams module, int mode, int lw, int lh, float aspect, float dt) {
        boolean resized = FLUID[0].width() != lw || FLUID[0].height() != lh;
        FLUID[0].ensureSize(lw, lh);
        FLUID[1].ensureSize(lw, lh);
        if (resized || fluidMode != mode) {
            FLUID[0].clear();
            FLUID[1].clear();
            fluidCurrent = 0;
            fluidMode = mode;
        }
        RenderTarget previous = FLUID[fluidCurrent];
        fluidCurrent ^= 1;
        RenderTarget next = FLUID[fluidCurrent];
        float[] f = module.fluid();
        next.bindAsOutput();
        glBindVertexArray(vertexArray);
        bind(0, previous.texture(), linear);
        bind(1, PREP.texture(), linear);
        fluidProgram.bind();
        fluidProgram.setInt("uPrev", 0);
        fluidProgram.setInt("uPrep", 1);
        fluidProgram.setVec2("uTexel", 1f / lw, 1f / lh);
        fluidProgram.setFloat("uAspect", aspect);
        fluidProgram.setFloat("uTime", time);
        fluidProgram.setFloat("uDt", dt);
        fluidProgram.setFloat("uRise", f[0]);
        fluidProgram.setFloat("uLife", f[1]);
        fluidProgram.setFloat("uTurb", f[2]);
        fluidProgram.setFloat("uSpread", f[3]);
        fluidProgram.setFloat("uEmit", f[4]);
        fluidProgram.setInt("uMode", mode == HandChams.SMOKE ? 1 : 0);
        glDrawArrays(GL_TRIANGLES, 0, 3);
        return next.texture();
    }


    // ================================================================== helpers

    private static void bind(int unit, int texture, int sampler) {
        glActiveTexture(GL_TEXTURE0 + unit);
        glBindTexture(GL_TEXTURE_2D, texture);
        glBindSampler(unit, sampler);
    }

    private static void copy(int sourceTexture, RenderTarget target, int width, int height) {
        target.ensureSize(width, height);
        glBindFramebuffer(GL_READ_FRAMEBUFFER, mainFramebuffer);
        glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, sourceTexture, 0);
        target.bindAsOutput();
        glBindFramebuffer(GL_READ_FRAMEBUFFER, mainFramebuffer);
        if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE
                && glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE) {
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
        }
    }

    private static void init() {
        if (prepProgram != null) {
            return;
        }
        String vsh = "assets/zombie/fx/fullscreen.vsh";
        prepProgram = ShaderProgram.fromResources("zombie:hand_prep", vsh, "assets/zombie/fx/hand_prep.fsh");
        fluidProgram = ShaderProgram.fromResources("zombie:hand_fluid", vsh,
                "assets/zombie/fx/hand_fluid.fsh");
        normalProgram = ShaderProgram.fromResources("zombie:hand_normal", vsh,
                "assets/zombie/fx/hand_normal.fsh");
        reduceProgram = ShaderProgram.fromResources("zombie:hand_reduce", vsh,
                "assets/zombie/fx/hand_reduce.fsh");
        boundsProgram = ShaderProgram.fromResources("zombie:hand_bounds", vsh,
                "assets/zombie/fx/hand_bounds.fsh");
        for (int i = 0; i < REDUCE.length; i++) {
            BOUNDS[i] = new RenderTarget(false, false, GL_RGBA16F);
            REDUCE[i] = new RenderTarget(false, false, GL_RGBA16F);
            REDUCE_TINT[i] = new RenderTarget(false, false, GL_RGBA16F);
        }
        tintProgram = ShaderProgram.fromResources("zombie:hand_tint", vsh, "assets/zombie/fx/hand_tint.fsh");
        blur = new KawaseBlur();
        vertexArray = glGenVertexArrays();
        linear = sampler(GL_LINEAR, GL_LINEAR);
        nearest = sampler(GL_NEAREST, GL_NEAREST);
        mainFramebuffer = glGenFramebuffers();
    }

    private static int sampler(int min, int mag) {
        int s = glGenSamplers();
        glSamplerParameteri(s, GL_TEXTURE_MIN_FILTER, min);
        glSamplerParameteri(s, GL_TEXTURE_MAG_FILTER, mag);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_COMPARE_MODE, GL_NONE);
        return s;
    }

    private static void fail(Throwable t) {
        broken = true;
        failures++;
        retryAt = System.nanoTime() + 3_000_000_000L * failures;
        active = false;
        fluidMode = -1;
        fluidCurrent = 0;
        drawArms = true;
        drawItems = true;
        LOGGER.error("HandChams failed (attempt {})", failures, t);
    }
}
