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
 * Procedural realistic sky dome (new system): clear sky only — gradient, sun,
 * moon, stars. No clouds of any kind.
 *
 * <p>This is a true replacement of the vanilla sky, not a post overlay: the
 * mixin in FxWorldRendererMixin swaps the renderer Runnable of the vanilla
 * sky frame-graph pass for {@link #drawSky()}. The dome is drawn straight into
 * the main framebuffer at exactly the stage vanilla draws its sky — before
 * terrain — with the depth buffer cleared to far, so blocks, entities and
 * water depth-test over it through the normal pipeline. There is no depth
 * snapshot, no mask and no blending over the finished frame, so the world can
 * never be clipped by this pass. Vanilla clouds are cancelled in the same
 * mixin while the dome is enabled.
 *
 * <p>Modes come from {@link Ambience#skyModeIndex()} (1..9 fixed presets; the
 * sun/moon follow the same preset time). Rain greys the dome toward overcast.
 */
public final class AmbienceSkyPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/AmbienceSky");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final FloatBuffer MAT_BUF = MemoryUtil.memAllocFloat(16);

    private static ShaderProgram dome;
    private static int framebuffer;
    private static int validatedColorId;
    private static int validatedDepthId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static boolean broken;
    private static long retryAt;
    private static int failures;
    // Vanilla fog colour captured by FxFogRendererMixin for horizon blending.
    private static volatile float capFogR = 0.55f;
    private static volatile float capFogG = 0.65f;
    private static volatile float capFogB = 0.75f;
    private static volatile boolean capFogReady;

    private AmbienceSkyPass() {
    }

    public static void captureFogColor(float r, float g, float b) {
        capFogR = r;
        capFogG = g;
        capFogB = b;
        capFogReady = true;
    }

    /** True while the dome fully owns the sky (vanilla sky pass and clouds are replaced/cancelled). */
    public static boolean replacesSky() {
        return Ambience.active() != null && Ambience.active().skyEnabled();
    }

    // ------------------------------------------------------------------ palettes

    private static final class Pal {
        final int zen, hor, mid, sun;
        final float sunI, glowI, starI, moonI, hazeI, exposure;

        Pal(int zen, int hor, int mid, int sun, float sunI, float glowI,
            float starI, float moonI, float hazeI, float exposure) {
            this.zen = zen; this.hor = hor; this.mid = mid; this.sun = sun; this.sunI = sunI; this.glowI = glowI;
            this.starI = starI; this.moonI = moonI; this.hazeI = hazeI; this.exposure = exposure;
        }
    }

    private static int lerpColor(int a, int b, float t) {
        int r = Math.round(((a >> 16) & 0xFF) + (((b >> 16) & 0xFF) - ((a >> 16) & 0xFF)) * t);
        int g = Math.round(((a >> 8) & 0xFF) + (((b >> 8) & 0xFF) - ((a >> 8) & 0xFF)) * t);
        int bl = Math.round((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * t);
        return (r << 16) | (g << 8) | bl;
    }

    private static float lerpf(float a, float b, float t) {
        return a + (b - a) * t;
    }

    private static Pal lerp(Pal a, Pal b, float t) {
        return new Pal(lerpColor(a.zen, b.zen, t), lerpColor(a.hor, b.hor, t), lerpColor(a.mid, b.mid, t),
                lerpColor(a.sun, b.sun, t), lerpf(a.sunI, b.sunI, t), lerpf(a.glowI, b.glowI, t),
                lerpf(a.starI, b.starI, t), lerpf(a.moonI, b.moonI, t),
                lerpf(a.hazeI, b.hazeI, t), lerpf(a.exposure, b.exposure, t));
    }

    private static Pal pal(int zen, int hor, int sun, float sunI, float glowI,
                           float starI, float moonI, float hazeI, float exposure) {
        return new Pal(zen, hor, lerpColor(hor, zen, 0.5f), sun, sunI, glowI,
                starI, moonI, hazeI, exposure);
    }

    // Fixed presets 1..9 (index 0 unused).
    private static final Pal[] MODES = new Pal[10];
    static {
        MODES[1] = pal(0x3263BC, 0xB9D6E8, 0xFFFFFF, 2.4f, 0.95f, 0f, 0f, 0.55f, 1.00f); // Clear
        MODES[2] = pal(0x4E79BC, 0xF4D9AC, 0xFFDF9E, 2.6f, 1.00f, 0f, 0f, 0.50f, 1.00f); // Morning
        MODES[3] = pal(0x5E86BE, 0xDFE7EC, 0xFFF3DC, 1.0f, 0.35f, 0f, 0f, 0.30f, 1.02f); // Frosty morning
        MODES[4] = pal(0x3A67B2, 0xFFBE63, 0xFFB84D, 2.7f, 1.05f, 0f, 0f, 0.42f, 1.00f); // Golden morning
        MODES[5] = pal(0x2E4370, 0xFF8B47, 0xFF7E36, 3.0f, 1.15f, 0f, 0f, 0.42f, 0.98f); // Sunset
        MODES[6] = pal(0x241E52, 0xFF4A26, 0xFF3D1F, 3.4f, 1.30f, 0f, 0f, 0.40f, 0.96f); // Crimson sunset
        MODES[7] = pal(0x476CA6, 0xFFB26B, 0xFFC987, 2.7f, 1.05f, 0f, 0f, 0.42f, 0.99f); // Warm sunset
        MODES[8] = pal(0x597BC2, 0xFFC9C9, 0xFFBFA3, 2.5f, 1.05f, 0f, 0f, 0.42f, 1.00f); // Summer evening
        MODES[9] = pal(0x040812, 0x0C1524, 0x000000, 0f, 0f, 1.15f, 1.25f, 0.22f, 1.00f); // Night
    }
    private static final Pal OVERCAST = pal(0x66727F, 0xA7B2BA, 0xC9D2D8, 0.7f, 0.35f,
            0f, 0f, 0.80f, 0.97f);

    /** Zenith, horizon and sun RGB triples (0..1) of a preset palette, for wet-ground reflections. */
    public static float[] paletteRgb(int mode, float sunY, float rainAmt) {
        Pal p = resolvePalette(mode, sunY, rainAmt);
        return new float[]{
                ((p.zen >> 16) & 0xFF) / 255f, ((p.zen >> 8) & 0xFF) / 255f, (p.zen & 0xFF) / 255f,
                ((p.hor >> 16) & 0xFF) / 255f, ((p.hor >> 8) & 0xFF) / 255f, (p.hor & 0xFF) / 255f,
                ((p.sun >> 16) & 0xFF) / 255f, ((p.sun >> 8) & 0xFF) / 255f, (p.sun & 0xFF) / 255f};
    }

    private static Pal resolvePalette(int mode, float sunY, float rainAmt) {
        // Fixed presets only (no auto ladder): palette is the preset's own, the
        // sun position follows the same preset via Ambience preset ticks.
        Pal p = MODES[Math.min(9, Math.max(1, mode))];
        if (rainAmt > 0.01f) {
            p = lerp(p, OVERCAST, Math.min(0.9f, Math.max(0f, rainAmt * 0.55f)));
        }
        return p;
    }

    // ------------------------------------------------------------------ GL init

    private static void ensureInit() {
        if (dome != null) {
            return;
        }
        dome = ShaderProgram.fromResources("zombie:sky_dome",
                "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/sky_dome.fsh");
        framebuffer = glGenFramebuffers();
        vertexArray = glGenVertexArrays();
    }

    private static void color3(ShaderProgram p, String name, int rgb) {
        p.setVec3(name, ((rgb >> 16) & 0xFF) / 255f, ((rgb >> 8) & 0xFF) / 255f, (rgb & 0xFF) / 255f);
    }

    // ------------------------------------------------------------------ sky pass

    /**
     * Draws the dome into the main framebuffer. Runs as the renderer of the
     * vanilla sky frame-graph pass (registered by FxWorldRendererMixin in
     * place of the vanilla sky renderer), i.e. before terrain: the depth
     * buffer is cleared to far here and the world pass that follows draws over
     * the dome with ordinary depth testing. Returns false when the dome could
     * not be drawn this frame, so the caller can fall back to vanilla sky.
     */
    public static boolean drawSky() {
        Ambience amb = Ambience.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !amb.skyEnabled() || !WorldProjection.isReady()
                || !WorldProjection.settled()) {
            return false;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            return false;
        }
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            return false;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        int depthId = depth.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0 || depthId == 0) {
            return false;
        }

        STATE.save(1, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND);
        try {
            ensureInit();
            GlStateBackup.neutral(false);

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, depthId, 0);
            if (colorId != validatedColorId || depthId != validatedDepthId
                    || width != validatedWidth || height != validatedHeight) {
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    validatedColorId = 0;
                    validatedDepthId = 0;
                    return false;
                }
                validatedColorId = colorId;
                validatedDepthId = depthId;
                validatedWidth = width;
                validatedHeight = height;
            }
            glViewport(0, 0, width, height);

            // Background stage: own colour outright, depth reset to far so the
            // terrain pass depth-tests over the dome exactly like over vanilla sky.
            glDisable(GL_BLEND);
            glColorMask(true, true, true, true);
            glClearDepth(1.0);
            glDepthMask(true);
            glClear(GL_DEPTH_BUFFER_BIT);
            glDepthMask(false);
            glDisable(GL_DEPTH_TEST);
            glBindVertexArray(vertexArray);

            float tickDelta = WorldProjection.tickDelta();
            float[] sd = amb.effectiveSunDirection(mc.world, tickDelta);
            float sx = sd[0], sy = sd[1], sz = sd[2];
            float mx = -sx, my = -sy, mz = -sz * 0.8f;
            float ml = (float) Math.sqrt(mx * mx + my * my + mz * mz);
            if (ml > 1e-5f) { mx /= ml; my /= ml; mz /= ml; }

            float rainAmt = Math.min(1f, mc.world.getRainGradient(tickDelta) * 0.95f
                    + (mc.world.isThundering() ? 0.25f : 0f));
            Pal pal = resolvePalette(amb.skyModeIndex(), sy, rainAmt);

            dome.bind();
            Matrix4f invProj = WorldProjection.projectionInverse();
            Matrix4f invView = WorldProjection.viewInverse();
            glUniformMatrix4fv(dome.uniform("uInvProj"), false, invProj.get(MAT_BUF));
            glUniformMatrix4fv(dome.uniform("uInvView"), false, invView.get(MAT_BUF));
            dome.setVec3("uSunDir", sx, sy, sz);
            dome.setVec3("uMoonDir", mx, my, mz);
            dome.setFloat("uTime", WorldFx.time());
            color3(dome, "uZenith", pal.zen);
            color3(dome, "uMid", pal.mid);
            color3(dome, "uHorizon", pal.hor);
            color3(dome, "uSunColor", pal.sun);
            dome.setFloat("uSunI", pal.sunI);
            dome.setFloat("uGlowI", amb.sunLightOn() ? pal.glowI : 0f);
            dome.setFloat("uStarI", pal.starI * (1f - rainAmt * 0.85f));
            dome.setFloat("uMoonI", pal.moonI * (1f - rainAmt * 0.8f));
            if (capFogReady) {
                dome.setVec3("uHazeColor", capFogR, capFogG, capFogB);
            } else {
                color3(dome, "uHazeColor", pal.hor);
            }
            dome.setFloat("uHazeI", pal.hazeI);
            dome.setFloat("uExposure", pal.exposure);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            return true;
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorId = 0;
            validatedDepthId = 0;
            LOGGER.error("Ambience sky dome failed (attempt {})", failures, t);
            return false;
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }
}
