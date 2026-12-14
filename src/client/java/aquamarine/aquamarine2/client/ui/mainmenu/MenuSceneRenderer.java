package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.fxutil.Resources;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;

import java.nio.ByteBuffer;

import static org.lwjgl.opengl.GL33C.*;

/**
 * The living night meadow behind the menu and the metal mark above it, drawn with real GLSL
 * passes under the menu chrome: drifting clouds, a wind-blown field of umbels and the exact
 * glyph as a brushed-steel extrusion with studio reflections (assets/aquamarine2/fx/menu_scene.fsh
 * and menu_logo.fsh). Everything is time-driven, so the scene never repeats a canned rotation.
 */
public final class MenuSceneRenderer {
    private static final int SDF_SIZE = 512;

    private static ShaderProgram scene;
    private static ShaderProgram logo;
    private static int vertexArray;
    private static int sdfTexture;
    private static int linearSampler;
    private static boolean failed;

    private static long lastNanos = -1L;
    private static float time;
    private static float grow = 0.02f;
    private static float growTarget = 1f;
    private static float parallaxX;
    private static float parallaxY;

    private MenuSceneRenderer() {
    }

    /** The meadow grows to this value (intro: the field being trampled out of the dark). */
    public static void setGrowTarget(float target) {
        growTarget = Math.clamp(target, 0f, 1f);
    }

    /** Mouse parallax, -1..1. */
    public static void setParallax(float x, float y) {
        parallaxX = x;
        parallaxY = y;
    }

    /**
     * Draws the scene (and, optionally, the levitating mark) into the framebuffer that is bound
     * right now. Call it before painting the canvas layers of a frame.
     *
     * @param dim        0..1 extra darkening so the menu chrome stays readable
     * @param withLogo   draw the metal mark over the meadow
     * @param logoSpin   extra yaw for the mark, radians (intro hands it momentum)
     * @param logoY      vertical placement of the mark in uv units (0 = centre)
     * @param logoScale  size of the mark, 1 = the studio framing
     */
    public static void render(float dim, boolean withLogo, float logoSpin, float logoY, float logoScale) {
        if (failed) {
            return;
        }
        try {
            ensure();
        } catch (Throwable t) {
            failed = true;
            return;
        }

        long now = System.nanoTime();
        float dt = lastNanos < 0L ? 0.016f : Math.min(0.1f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        time += dt;
        grow += (growTarget - grow) * Math.min(1f, dt * 1.35f);

        GlStateBackup state = new GlStateBackup();
        state.save();
        try {
            int[] viewport = new int[4];
            glGetIntegerv(GL_VIEWPORT, viewport);
            float width = Math.max(1f, viewport[2]);
            float height = Math.max(1f, viewport[3]);

            glDisable(GL_DEPTH_TEST);
            glDepthMask(false);
            glDisable(GL_SCISSOR_TEST);
            glDisable(GL_CULL_FACE);
            glDisable(GL_BLEND);
            glBindVertexArray(vertexArray);

            scene.bind();
            scene.setVec2("uRes", width, height);
            scene.setFloat("uTime", time);
            scene.setVec2("uMouse", parallaxX, parallaxY);
            scene.setFloat("uGrow", grow);
            scene.setFloat("uDim", Math.clamp(dim, 0f, 1f));
            glDrawArrays(GL_TRIANGLES, 0, 3);

            if (withLogo) {
                glEnable(GL_BLEND);
                glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);
                glActiveTexture(GL_TEXTURE0);
                glBindTexture(GL_TEXTURE_2D, sdfTexture);
                glBindSampler(0, linearSampler);
                logo.bind();
                logo.setInt("uSdf", 0);
                logo.setVec2("uRes", width, height);
                logo.setFloat("uTime", time);
                logo.setVec2("uMouse", parallaxX * 0.6f, parallaxY * 0.6f);
                logo.setFloat("uSpin", logoSpin);
                logo.setFloat("uLogoY", logoY);
                logo.setFloat("uLogoScale", logoScale);
                glDrawArrays(GL_TRIANGLES, 0, 3);
                glDisable(GL_BLEND);
            }
        } finally {
            state.restore();
        }
    }

    private static void ensure() {
        if (scene != null) {
            return;
        }
        String vsh = "assets/aquamarine2/fx/fullscreen.vsh";
        scene = ShaderProgram.fromResources("aquamarine:menu_scene", vsh, "assets/aquamarine2/fx/menu_scene.fsh");
        logo = ShaderProgram.fromResources("aquamarine:menu_logo", vsh, "assets/aquamarine2/fx/menu_logo.fsh");
        vertexArray = glGenVertexArrays();
        linearSampler = glGenSamplers();
        glSamplerParameteri(linearSampler, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glSamplerParameteri(linearSampler, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glSamplerParameteri(linearSampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(linearSampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);

        ByteBuffer sdf = Resources.readDirect("assets/aquamarine2/textures/gui/menu/logo_sdf16.bin");
        if (sdf == null || sdf.remaining() != SDF_SIZE * SDF_SIZE * 2) {
            throw new IllegalStateException("logo_sdf16.bin missing or wrong size");
        }
        sdfTexture = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, sdfTexture);
        glPixelStorei(GL_UNPACK_ALIGNMENT, 1);
        glTexImage2D(GL_TEXTURE_2D, 0, GL_RG8, SDF_SIZE, SDF_SIZE, 0, GL_RG, GL_UNSIGNED_BYTE, sdf);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
    }
}
