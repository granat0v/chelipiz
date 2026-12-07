package aquamarine.aquamarine2.client.render.hand;

import aquamarine.aquamarine2.client.module.impl.render.HandChams;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.KawaseBlur;
import aquamarine.aquamarine2.client.render.gl.RenderTarget;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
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
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/HandChams");
    private static final GlStateBackup STATE = new GlStateBackup();

    /** Which parts of the first-person view vanilla may draw right now. */
    private static boolean drawArms = true;
    private static boolean drawItems = true;
    private static boolean active;
    private static boolean nested;
    private static boolean broken;

    private static ShaderProgram composite;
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
        if (broken || module == null || mc.player == null || !mc.options.getPerspective().isFirstPerson()
                || mc.options.hudHidden) {
            return;
        }
        Framebuffer framebuffer = mc.getFramebuffer();
        if (!(framebuffer.getColorAttachment() instanceof GlTexture color)) {
            return;
        }
        STATE.save();
        try {
            GlStateBackup.neutral();
            init();
            copy(color.getGlId(), SCENE, framebuffer.textureWidth, framebuffer.textureHeight);
            active = true;
            drawArms = module.target() != 2;
            drawItems = module.target() != 1;
        } catch (Throwable t) {
            fail(t);
        } finally {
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
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 1f / 60f : Math.min(0.1f, Math.max(0f, (now - lastNanos) / 1.0e9f));
        lastNanos = now;
        time = (time + dt * module.speed()) % 3600f;

        STATE.save();
        try {
            GlStateBackup.neutral();
            glDisable(GL_BLEND);
            glDepthMask(false);
            copy(color.getGlId(), HAND, width, height);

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
            int centre = reduce(PREP.texture(), REDUCE, lw, lh);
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

            // smooth normals (least-squares plane fit on 1/z)
            NORMAL.ensureSize(lw, lh);
            NORMAL.bindAsOutput();
            bind(0, depth.getGlId(), nearest);
            normalProgram.bind();
            normalProgram.setInt("uDepth", 0);
            normalProgram.setVec2("uLowTexel", 1f / lw, 1f / lh);
            normalProgram.setVec2("uTanHalf", tanHalf * aspect, tanHalf);
            glDrawArrays(GL_TRIANGLES, 0, 3);

            int mode = module.mode();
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

            int fluidTexture = PREP.texture();
            if (module.usesFluid()) {
                fluidTexture = stepFluid(module, mode, lw, lh, width / (float) height, dt);
            } else {
                fluidMode = -1;
            }

            // composite into the main colour buffer
            glBindFramebuffer(GL_FRAMEBUFFER, mainFramebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            glViewport(0, 0, width, height);
            glBindVertexArray(vertexArray);
            bind(0, SCENE.texture(), linear);
            bind(1, HAND.texture(), linear);
            bind(2, depth.getGlId(), nearest);
            bind(3, PREP.texture(), linear);
            bind(4, blurTexture, linear);
            bind(5, fluidTexture, linear);
            bind(6, NORMAL.texture(), linear);
            bind(7, centre, linear);
            bind(8, itemTexture, linear);
            glActiveTexture(GL_TEXTURE0);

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
            composite.setFloat("uUseItem", useItem ? 1f : 0f);
            composite.setFloat("uRim", Math.max(2f, 4f * height / 1080f));
            composite.setVec2("uTexel", 1f / width, 1f / height);
            composite.setFloat("uAspect", aspect);
            composite.setFloat("uTime", time);
            composite.setVec2("uTanHalf", tanHalf * aspect, tanHalf);
            composite.setInt("uMode", mode);
            composite.setFloat("uOpacity", module.opacity());
            int a = module.colourA();
            int b = module.colourB();
            composite.setVec3("uColA", ((a >> 16) & 0xFF) / 255f, ((a >> 8) & 0xFF) / 255f, (a & 0xFF) / 255f);
            composite.setVec3("uColB", ((b >> 16) & 0xFF) / 255f, ((b >> 8) & 0xFF) / 255f, (b & 0xFF) / 255f);
            module.params(PARAMS, height / 1080f);
            glUniform1fv(composite.uniform("uP"), PARAMS);
            glDrawArrays(GL_TRIANGLES, 0, 3);
        } catch (Throwable t) {
            fail(t);
        } finally {
            STATE.restore();
        }
    }

    /** Averages {@code start} (lw x lh) down to one texel through {@code chain}; returns that texture. */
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
        glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
    }

    private static void init() {
        if (composite != null) {
            return;
        }
        String vsh = "assets/aquamarine2/fx/fullscreen.vsh";
        composite = ShaderProgram.fromResources("aquamarine:hand_chams", vsh, "assets/aquamarine2/fx/hand_chams.fsh");
        prepProgram = ShaderProgram.fromResources("aquamarine:hand_prep", vsh, "assets/aquamarine2/fx/hand_prep.fsh");
        fluidProgram = ShaderProgram.fromResources("aquamarine:hand_fluid", vsh,
                "assets/aquamarine2/fx/hand_fluid.fsh");
        normalProgram = ShaderProgram.fromResources("aquamarine:hand_normal", vsh,
                "assets/aquamarine2/fx/hand_normal.fsh");
        reduceProgram = ShaderProgram.fromResources("aquamarine:hand_reduce", vsh,
                "assets/aquamarine2/fx/hand_reduce.fsh");
        for (int i = 0; i < REDUCE.length; i++) {
            REDUCE[i] = new RenderTarget(false, false, GL_RGBA16F);
            REDUCE_TINT[i] = new RenderTarget(false, false, GL_RGBA16F);
        }
        tintProgram = ShaderProgram.fromResources("aquamarine:hand_tint", vsh, "assets/aquamarine2/fx/hand_tint.fsh");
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
        active = false;
        drawArms = true;
        drawItems = true;
        LOGGER.error("HandChams is not available on this system", t);
    }
}
