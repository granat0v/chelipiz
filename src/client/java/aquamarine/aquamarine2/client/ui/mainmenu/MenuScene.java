package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.fxutil.Resources;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.RenderTarget;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Existing OpenGL menu compositor. The soft room remains behind vanilla screens and loaders; only the title screen
 * asks for the full-resolution flower path and its first-entry intro.
 */
public final class MenuScene {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/Menu");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget ROOM = new RenderTarget(false, false, GL_RGBA16F);
    private static final RenderTarget SCENE = new RenderTarget(false, false, GL_RGBA16F);
    private static final String VSH = "assets/aquamarine2/fx/fullscreen.vsh";

    private static ShaderProgram room;
    private static ShaderProgram scene;
    private static ShaderProgram composite;
    private static int framebuffer;
    private static int vertexArray;
    private static int sampler;
    private static boolean broken;
    private static final long START = System.nanoTime();

    private MenuScene() {
    }

    public static boolean broken() {
        return broken;
    }

    /** Values shared by the garden, loading screen and room backdrop. */
    public static final class Frame {
        boolean scene;
        float alpha = 1f;
        float glow = 0.22f;
        float fade = 1f;
        float lightX;
        float lightY = -0.12f;
        float driftX;
        float driftY;
        float introActive;
        float introTime;
        float hoverFlower = -1f;
        float pulseFlower = -1f;
        float pulseAge = 10f;
    }

    /** Draws the room or the title-screen landscape into the main framebuffer. */
    public static void render(Frame f) {
        if (broken) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }

        STATE.save();
        try {
            GlStateBackup.neutral();
            if (room == null) {
                init();
            }
            float time = (float) ((System.nanoTime() - START) / 1.0e9 % 10000.0);
            glBindVertexArray(vertexArray);
            glDisable(GL_BLEND);
            glDepthMask(false);
            glColorMask(true, true, true, true);

            int rw = Math.max(64, (width * 2) / 3);
            int rh = Math.max(36, (height * 2) / 3);
            ROOM.ensureSize(rw, rh);
            ROOM.bindAsOutput();
            room.bind();
            common(room, f, rw, rh, time);
            glDrawArrays(GL_TRIANGLES, 0, 3);

            if (f.scene) {
                SCENE.ensureSize(width, height);
                SCENE.clear();
                scene.bind();
                common(scene, f, width, height, time);
                sceneUniforms(f);
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, color.getGlId(), 0);
            glViewport(0, 0, width, height);
            if (f.alpha < 0.999f) {
                glEnable(GL_BLEND);
                glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ZERO, GL_ONE);
            }
            glColorMask(true, true, true, false);
            composite.bind();
            common(composite, f, width, height, time);
            bind(0, ROOM.texture());
            bind(1, f.scene ? SCENE.texture() : ROOM.texture());
            composite.setInt("uRoom", 0);
            composite.setInt("uScene", 1);
            composite.setFloat("uSceneOn", f.scene ? 1f : 0f);
            composite.setFloat("uAlpha", f.alpha);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            for (int i = 1; i >= 0; i--) {
                glActiveTexture(GL_TEXTURE0 + i);
                glBindSampler(i, 0);
                glBindTexture(GL_TEXTURE_2D, 0);
            }
        } catch (Throwable t) {
            broken = true;
            LOGGER.error("The menu backdrop is not available on this system", t);
        } finally {
            STATE.restore();
        }
    }

    private static void bind(int unit, int texture) {
        glActiveTexture(GL_TEXTURE0 + unit);
        glBindTexture(GL_TEXTURE_2D, texture);
        glBindSampler(unit, sampler);
    }

    private static void init() {
        String common = Resources.readString("assets/aquamarine2/fx/menu_common.glsl");
        room = ShaderProgram.fromResources("aquamarine:menu_room", VSH,
                "assets/aquamarine2/fx/menu_room.fsh", common);
        scene = ShaderProgram.fromResources("aquamarine:menu_garden", VSH,
                "assets/aquamarine2/fx/menu_scene.fsh", common);
        composite = ShaderProgram.fromResources("aquamarine:menu_composite", VSH,
                "assets/aquamarine2/fx/menu_composite.fsh", common);

        framebuffer = glGenFramebuffers();
        vertexArray = glGenVertexArrays();
        sampler = glGenSamplers();
        glSamplerParameteri(sampler, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
    }

    private static void common(ShaderProgram program, Frame f, int width, int height, float time) {
        program.setVec2("uRes", width, height);
        program.setFloat("uTime", time);
        int a = Theme.accent;
        int b = Theme.ACCENT_2;
        program.setVec3("uAccent", ((a >> 16) & 0xFF) / 255f, ((a >> 8) & 0xFF) / 255f,
                (a & 0xFF) / 255f);
        program.setVec3("uAccent2", ((b >> 16) & 0xFF) / 255f, ((b >> 8) & 0xFF) / 255f,
                (b & 0xFF) / 255f);
        program.setVec2("uLight", f.lightX, f.lightY);
        program.setFloat("uGlow", f.glow);
        program.setFloat("uFade", f.fade);
        program.setVec2("uDrift", f.driftX, f.driftY);
        // Retain the room shader's original character without the old, now-removed haze sliders.
        program.setFloat("uSmoke", 1f);
        program.setFloat("uShafts", 1f);
    }

    private static void sceneUniforms(Frame f) {
        scene.setFloat("uIntroActive", f.introActive);
        scene.setFloat("uIntroTime", f.introTime);
        scene.setFloat("uHoverFlower", f.hoverFlower);
        scene.setFloat("uPulseFlower", f.pulseFlower);
        scene.setFloat("uPulseAge", f.pulseAge);
    }
}
