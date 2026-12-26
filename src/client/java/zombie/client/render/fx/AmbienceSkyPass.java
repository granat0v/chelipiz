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
 * Procedural realistic sky dome (new system): the dome is rendered to an
 * offscreen target at the depth-clear point together with a snapshot of the
 * world depth, then composited just before the hand pass — in 1.21.11 the
 * vanilla sky and clouds are drawn between those two points, so this is the
 * only ordering that actually replaces them. The composite is fully opaque
 * wherever the snapshot depth is far: the dome IS the sky, no opacity sliders.
 *
 * <p>Modes come from {@link Ambience#skyModeIndex()} (0 = auto by sun height,
 * 1..9 = fixed art-directed palettes). Rain greys the dome toward overcast.
 */
public final class AmbienceSkyPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/AmbienceSky");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final FloatBuffer MAT_BUF = MemoryUtil.memAllocFloat(16);

    private static ShaderProgram dome;
    private static ShaderProgram composite;
    private static ShaderProgram depthCopy;
    private static int framebuffer;
    private static int skyFbo;
    private static int skyTex;
    private static int skyW;
    private static int skyH;
    private static int depthSnapFbo;
    private static int depthSnapTex;
    private static int depthReadFbo;
    private static int snapW;
    private static int snapH;
    private static int validatedColorId;
    private static int validatedWidth;
    private static int validatedHeight;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static boolean broken;
    private static long retryAt;
    private static int failures;
    private static boolean skyReadyThisFrame;
    private static int diagRender = 3; // DIAG (temporary)
    private static int diagComp = 3; // DIAG (temporary)

    private static void diag(String msg) { // DIAG (temporary)
        System.out.println("SKYDIAG " + msg);
    }

    private static void diagR(String msg) { // DIAG (temporary)
        if (diagRender > 0) { diagRender--; diag(msg); }
    }

    private static void diagC(String msg) { // DIAG (temporary)
        if (diagComp > 0) { diagComp--; diag(msg); }
    }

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

    /** True while the dome fully owns the sky (vanilla clouds are covered). */
    public static boolean replacesSky() {
        return Ambience.active() != null && Ambience.active().skyEnabled();
    }

    // ------------------------------------------------------------------ palettes

    private static final class Pal {
        final int zen, hor, sun, base, top;
        final float sunI, glowI, cover, cirrus, starI, moonI, hazeI, exposure;

        Pal(int zen, int hor, int sun, float sunI, float glowI, int base, int top,
            float cover, float cirrus, float starI, float moonI, float hazeI, float exposure) {
            this.zen = zen; this.hor = hor; this.sun = sun; this.sunI = sunI; this.glowI = glowI;
            this.base = base; this.top = top; this.cover = cover; this.cirrus = cirrus;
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
        return new Pal(lerpColor(a.zen, b.zen, t), lerpColor(a.hor, b.hor, t),
                lerpColor(a.sun, b.sun, t), lerpf(a.sunI, b.sunI, t), lerpf(a.glowI, b.glowI, t),
                lerpColor(a.base, b.base, t), lerpColor(a.top, b.top, t),
                lerpf(a.cover, b.cover, t), lerpf(a.cirrus, b.cirrus, t),
                lerpf(a.starI, b.starI, t), lerpf(a.moonI, b.moonI, t),
                lerpf(a.hazeI, b.hazeI, t), lerpf(a.exposure, b.exposure, t));
    }

    private static Pal pal(int zen, int hor, int sun, float sunI, float glowI,
                           int base, int top, float cover, float cirrus,
                           float starI, float moonI, float hazeI, float exposure) {
        return new Pal(zen, hor, sun, sunI, glowI, base, top, cover, cirrus, starI, moonI, hazeI, exposure);
    }

    // Fixed modes 1..9 (index 0 unused: auto blends DAY/DUSK/NIGHT).
    private static final Pal[] MODES = new Pal[10];
    static {
        MODES[1] = pal(0x3368C4, 0xB9D6E8, 0xFFFFFF, 2.4f, 1.00f, 0xA9BFD4, 0xFFFFFF, 0.42f, 0.50f, 0f, 0f, 0.55f, 1.00f); // Ясно
        MODES[2] = pal(0x527FC0, 0xF4D9AC, 0xFFDF9E, 2.6f, 1.20f, 0xB9A8B8, 0xFFE9D2, 0.38f, 0.60f, 0f, 0f, 0.60f, 1.00f); // Утро
        MODES[3] = pal(0x7498C6, 0xE9E6DC, 0xFFF3DC, 1.8f, 0.70f, 0xAFBED2, 0xFFFFFF, 0.22f, 0.85f, 0f, 0f, 0.35f, 1.02f); // Морозное утро
        MODES[4] = pal(0x3F6FB9, 0xFFBE63, 0xFFB84D, 3.0f, 1.50f, 0x7E6B8E, 0xFFDCAC, 0.48f, 0.50f, 0f, 0f, 0.55f, 1.00f); // Золотое утро
        MODES[5] = pal(0x36497C, 0xFF8B47, 0xFF7E36, 3.2f, 1.60f, 0x4C3A63, 0xFFA37C, 0.55f, 0.40f, 0f, 0f, 0.50f, 0.98f); // Закат
        MODES[6] = pal(0x2C265A, 0xFF4A26, 0xFF3D1F, 3.6f, 1.80f, 0x342040, 0xFF7147, 0.50f, 0.35f, 0f, 0f, 0.45f, 0.96f); // Красный закат
        MODES[7] = pal(0x4E72AB, 0xFFB26B, 0xFFC987, 2.8f, 1.30f, 0x71617E, 0xFFE0B3, 0.44f, 0.45f, 0f, 0f, 0.50f, 0.99f); // Тёплый закат
        MODES[8] = pal(0x5E7FC8, 0xFFC9C9, 0xFFBFA3, 2.6f, 1.25f, 0x8D7FA8, 0xFFD3DE, 0.40f, 0.55f, 0f, 0f, 0.50f, 1.00f); // Летний вечер
        MODES[9] = pal(0x040812, 0x0C1524, 0x000000, 0f, 0f, 0x0E1626, 0x2C3E5E, 0.30f, 0.25f, 1.15f, 1.25f, 0.30f, 1.00f); // Ночь
    }
    private static final Pal OVERCAST = pal(0x66727F, 0xA7B2BA, 0xC9D2D8, 0.7f, 0.35f,
            0x59636E, 0x98A4AE, 0.96f, 0.20f, 0f, 0f, 0.80f, 0.97f);

    private static float smooth(float a, float b, float x) {
        float t = Math.min(1f, Math.max(0f, (x - a) / (b - a)));
        return t * t * (3f - 2f * t);
    }

    private static Pal resolvePalette(int mode, float sunY, float rainAmt) {
        Pal p;
        if (mode == 0) {
            Pal a = lerp(MODES[9], MODES[5], smooth(-0.14f, 0.02f, sunY));
            p = lerp(a, MODES[1], smooth(0.03f, 0.36f, sunY));
        } else {
            p = MODES[Math.min(9, Math.max(1, mode))];
        }
        if (rainAmt > 0.01f) {
            float k = mode == 0 ? rainAmt : rainAmt * 0.55f;
            p = lerp(p, OVERCAST, Math.min(0.9f, Math.max(0f, k)));
        }
        return p;
    }

    // ------------------------------------------------------------------ GL init

    private static int sampler(int filter) {
        int s = glGenSamplers();
        glSamplerParameteri(s, GL_TEXTURE_MIN_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_MAG_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        return s;
    }

    private static void ensureInit() {
        if (dome != null) {
            return;
        }
        dome = ShaderProgram.fromResources("zombie:sky_dome",
                "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/sky_dome.fsh");
        composite = ShaderProgram.fromResources("zombie:sky_dome_comp",
                "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/sky_dome_comp.fsh");
        depthCopy = ShaderProgram.fromResources("zombie:sky_depthcopy",
                "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/sky_depthcopy.fsh");
        dome.bind();
        composite.bind();
        composite.setInt("uSky", 0);
        composite.setInt("uDepth", 1);
        depthCopy.bind();
        depthCopy.setInt("uDepth", 0);
        framebuffer = glGenFramebuffers();
        skyFbo = glGenFramebuffers();
        skyTex = glGenTextures();
        depthSnapFbo = glGenFramebuffers();
        depthSnapTex = glGenTextures();
        depthReadFbo = glGenFramebuffers();
        vertexArray = glGenVertexArrays();
        linear = sampler(GL_LINEAR);
        nearest = sampler(GL_NEAREST);
    }

    private static void color3(ShaderProgram p, String name, int rgb) {
        p.setVec3(name, ((rgb >> 16) & 0xFF) / 255f, ((rgb >> 8) & 0xFF) / 255f, (rgb & 0xFF) / 255f);
    }

    // ------------------------------------------------------------------ pass 1 + snapshot

    public static void render() {
        Ambience amb = Ambience.active();
        if (diagRender > 0) { // DIAG (temporary)
            diagRender--;
            MinecraftClient _mc = MinecraftClient.getInstance();
            diag("render entry amb=" + (amb != null) + " sky=" + (amb != null && amb.skyEnabled())
                    + " ready=" + WorldProjection.isReady()
                    + " world=" + (_mc.world != null) + " player=" + (_mc.player != null)
                    + " src=" + AmbienceSkyPass.class.getProtectionDomain().getCodeSource());
        }
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !amb.skyEnabled() || !WorldProjection.isReady()) {
            diagR("render guard: broken=" + broken + " amb=" + (amb != null)
                    + " skyEnabled=" + (amb != null && amb.skyEnabled())
                    + " ready=" + WorldProjection.isReady()); // DIAG
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            return;
        }
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            diagR("attachments: color=" + target.getColorAttachment()
                    + " depth=" + target.getDepthAttachment()); // DIAG
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }

        STATE.save(1, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND);
        try {
            ensureInit();
            GlStateBackup.neutral(false);

            // --- dome target (full res: crisp sun disc and stars) ---
            if (width != skyW || height != skyH) {
                glBindTexture(GL_TEXTURE_2D, skyTex);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, width, height, 0, GL_RGBA, GL_UNSIGNED_BYTE, 0L);
                glBindFramebuffer(GL_FRAMEBUFFER, skyFbo);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, skyTex, 0);
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    diag("skyFbo incomplete status=" + Integer.toHexString(glCheckFramebufferStatus(GL_FRAMEBUFFER))); // DIAG
                    CrashBreadcrumb.mark("skyDome-incomplete");
                    return;
                }
                skyW = width;
                skyH = height;
            }
            glBindFramebuffer(GL_FRAMEBUFFER, skyFbo);
            glViewport(0, 0, width, height);
            glDisable(GL_BLEND);
            glColorMask(true, true, true, true);
            glBindVertexArray(vertexArray);

            // --- sun / moon / light directions ---
            float tickDelta = WorldProjection.tickDelta();
            float[] sd = amb.effectiveSunDirection(mc.world, tickDelta);
            float sx = sd[0], sy = sd[1], sz = sd[2];
            float mx = -sx, my = -sy, mz = -sz * 0.8f;
            float ml = (float) Math.sqrt(mx * mx + my * my + mz * mz);
            if (ml > 1e-5f) { mx /= ml; my /= ml; mz /= ml; }
            float lx = sy > -0.03f ? sx : mx;
            float ly = sy > -0.03f ? sy : my;
            float lz = sy > -0.03f ? sz : mz;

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
            dome.setVec3("uLightDir", lx, ly, lz);
            dome.setVec3("uCamPos", (float) WorldProjection.cameraX(),
                    (float) WorldProjection.cameraY(), (float) WorldProjection.cameraZ());
            dome.setFloat("uTime", WorldFx.time());
            float wSpeed = 1.6f + amb.windStrength() * 2.6f;
            dome.setVec2("uWind", amb.windDirX() * wSpeed, amb.windDirZ() * wSpeed);
            color3(dome, "uZenith", pal.zen);
            color3(dome, "uHorizon", pal.hor);
            color3(dome, "uSunColor", pal.sun);
            dome.setFloat("uSunI", pal.sunI);
            dome.setFloat("uGlowI", pal.glowI);
            color3(dome, "uCloudBase", pal.base);
            color3(dome, "uCloudTop", pal.top);
            dome.setFloat("uCover", pal.cover);
            dome.setFloat("uCirrus", pal.cirrus);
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
            diagR("dome drawn mode=" + amb.skyModeIndex() + " sunY=" + sy + " err=" + Integer.toHexString(glGetError())); // DIAG

            // --- snapshot world depth before Minecraft clears it ---
            // (shader copy into a colour texture: format-agnostic, unlike glBlitFramebuffer)
            if (width != snapW || height != snapH) {
                glBindTexture(GL_TEXTURE_2D, depthSnapTex);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
                glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, width, height, 0,
                        GL_RGBA, GL_UNSIGNED_BYTE, 0L);
                glBindFramebuffer(GL_FRAMEBUFFER, depthSnapFbo);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, depthSnapTex, 0);
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    diagR("snapFbo incomplete status=" + Integer.toHexString(glCheckFramebufferStatus(GL_FRAMEBUFFER))); // DIAG
                    return;
                }
                snapW = width;
                snapH = height;
            }
            glBindFramebuffer(GL_FRAMEBUFFER, depthSnapFbo);
            glViewport(0, 0, width, height);
            glDisable(GL_BLEND);
            glColorMask(true, true, true, true);
            glBindVertexArray(vertexArray);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, depth.getGlId());
            glBindSampler(0, nearest);
            depthCopy.bind();
            glDrawArrays(GL_TRIANGLES, 0, 3);
            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
            diagR("snapshot copy err=" + Integer.toHexString(glGetError()) + " snap=" + snapW + "x" + snapH); // DIAG

            skyReadyThisFrame = true;
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            LOGGER.error("Ambience sky dome failed (attempt {})", failures, t);
        } finally {
            STATE.restore();
        }
    }

    // ------------------------------------------------------------------ composite

    /** Runs right before the hand pass (see GameRendererMixin): vanilla sky+clouds are already drawn. */
    public static void compositeSky() {
        if (broken || composite == null || skyTex == 0 || skyW <= 0 || !skyReadyThisFrame) {
            diagC("composite guard: broken=" + broken + " comp=" + (composite != null)
                    + " skyTex=" + skyTex + " skyW=" + skyW + " ready=" + skyReadyThisFrame); // DIAG
            return;
        }
        skyReadyThisFrame = false;
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0 || width != snapW || height != snapH) {
            return;
        }
        CrashBreadcrumb.mark("skyComp");
        STATE.save(2, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND);
        try {
            GlStateBackup.neutral(false);
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            if (colorId != validatedColorId || width != validatedWidth || height != validatedHeight) {
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    validatedColorId = 0;
                    return;
                }
                validatedColorId = colorId;
                validatedWidth = width;
                validatedHeight = height;
            }
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                diagC("compFbo incomplete status=" + Integer.toHexString(glCheckFramebufferStatus(GL_FRAMEBUFFER))); // DIAG
                validatedColorId = 0;
                return;
            }
            diagC("composite drawing " + width + "x" + height); // DIAG
            glViewport(0, 0, width, height);
            glEnable(GL_BLEND);
            glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ZERO, GL_ONE);
            glColorMask(true, true, true, false);
            glBindVertexArray(vertexArray);
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, skyTex);
            glBindSampler(0, linear);
            glActiveTexture(GL_TEXTURE1);
            glBindTexture(GL_TEXTURE_2D, depthSnapTex);
            glBindSampler(1, nearest);

            composite.bind();
            glDrawArrays(GL_TRIANGLES, 0, 3);

            glActiveTexture(GL_TEXTURE1);
            glBindSampler(1, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
            glActiveTexture(GL_TEXTURE0);
            glBindSampler(0, 0);
            glBindTexture(GL_TEXTURE_2D, 0);
        } catch (Throwable t) {
            broken = true;
            failures++;
            retryAt = System.nanoTime() + 3_000_000_000L * failures;
            validatedColorId = 0;
            LOGGER.error("Ambience sky composite failed (attempt {})", failures, t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }
}
