package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.fxutil.Resources;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.gl.GlStateBackup;
import aquamarine.aquamarine2.client.render.gl.RenderTarget;
import aquamarine.aquamarine2.client.render.gl.ShaderProgram;
import aquamarine.aquamarine2.client.ui.Theme;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL33C.*;

/**
 * The 3D backdrop of the menus, drawn with plain OpenGL: the smoky room (at half resolution), the hand holding the
 * phone (ray marched only where it is, at the render scale of the quality setting) and the composite with the
 * filmic grade. Also draws the loading splash (the room with our logo and a progress line), which must work before
 * the resource packs are loaded: everything here comes straight from the mod jar.
 */
public final class MenuScene {
    private static final Logger LOGGER = LoggerFactory.getLogger("Aquamarine/Menu");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget ROOM = new RenderTarget(false, false, GL_RGBA16F);
    private static final RenderTarget SCENE = new RenderTarget(false, false, GL_RGBA16F);
    private static final String VSH = "assets/aquamarine2/fx/fullscreen.vsh";
    static final int SCREEN_W = 384;
    static final int SCREEN_H = 480;
    private static final int LOGO_N = 160;

    private static ShaderProgram room;
    private static ShaderProgram scene;
    private static ShaderProgram composite;
    private static int framebuffer;
    private static int vertexArray;
    private static int sampler;
    private static int logoTexture;
    private static boolean broken;
    private static final long START = System.nanoTime();

    private static GpuTexture screenTexture;
    private static GpuTextureView screenView;
    private static final Canvas SCREEN_CANVAS = new Canvas();

    /** Render scale of the hand (adapted to the frame rate in the Auto quality). */
    private static float renderScale = 1f;
    private static float frameAvg = 1f / 60f;
    private static long lastFrame;
    private static float adaptCooldown;

    private MenuScene() {
    }

    public static boolean broken() {
        return broken;
    }

    /** What to draw. */
    public static final class Frame {
        boolean scene;
        MenuRig rig;
        PhoneUi phone;
        float power;
        float press;
        float fade = 1f;
        float alpha = 1f;
        float glow = 0.15f;
        float lightX;
        float lightY = -0.2f;
        float driftX;
        float driftY;
        boolean logo;
        float logoX;
        float logoY = 0.04f;
        float logoSize = 0.16f;
        float logoGrow = 1f;
        float logoAlpha = 1f;
        float progress;
        float barAlpha;
    }

    /** Draws the backdrop into the main framebuffer. */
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
        boolean withScene = f.scene && f.rig != null;
        if (withScene) {
            adapt();
            try {
                paintScreen(f.phone);
            } catch (Throwable t) {
                LOGGER.error("Phone display failed", t);
                withScene = false;
            }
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

            // the room
            int rw = Math.max(64, width / 2);
            int rh = Math.max(36, height / 2);
            ROOM.ensureSize(rw, rh);
            ROOM.bindAsOutput();
            room.bind();
            common(room, f, width, height, time);
            glDrawArrays(GL_TRIANGLES, 0, 3);

            // the hand and the phone
            if (withScene) {
                int sw = Math.max(64, Math.round(width * renderScale));
                int sh = Math.max(36, Math.round(height * renderScale));
                SCENE.ensureSize(sw, sh);
                SCENE.clear();
                scene.bind();
                common(scene, f, width, height, time);
                sceneUniforms(f, sh);
                glActiveTexture(GL_TEXTURE0);
                glBindTexture(GL_TEXTURE_2D, ((GlTexture) screenTexture).getGlId());
                glBindSampler(0, sampler);
                scene.setInt("uScreen", 0);
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }

            // composite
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
            bind(1, withScene ? SCENE.texture() : ROOM.texture());
            bind(2, logoTexture);
            composite.setInt("uRoom", 0);
            composite.setInt("uScene", 1);
            composite.setInt("uLogo", 2);
            composite.setFloat("uSceneOn", withScene ? 1f : 0f);
            composite.setFloat("uAlpha", f.alpha);
            if (withScene) {
                float[] h = f.rig.halo;
                composite.setVec2("uHaloC", h[0], h[1]);
                composite.setVec2("uHaloX", h[2], h[3]);
                composite.setVec2("uHaloY", h[4], h[5]);
                composite.setFloat("uHalo", f.power * f.fade);
            } else {
                composite.setFloat("uHalo", 0f);
                composite.setVec2("uHaloX", 1f, 0f);
                composite.setVec2("uHaloY", 0f, 1f);
            }
            composite.setFloat("uLogoOn", f.logo ? 1f : 0f);
            composite.setVec2("uLogoPos", f.logoX, f.logoY);
            composite.setFloat("uLogoSize", f.logoSize);
            composite.setFloat("uLogoGrow", f.logoGrow);
            composite.setFloat("uLogoAlpha", f.logoAlpha);
            composite.setFloat("uProgress", f.progress);
            composite.setFloat("uBarAlpha", f.barAlpha);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            for (int i = 2; i >= 0; i--) {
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
        room = ShaderProgram.fromResources("aquamarine:menu_room", VSH, "assets/aquamarine2/fx/menu_room.fsh", common);
        scene = ShaderProgram.fromResources("aquamarine:menu_scene", VSH, "assets/aquamarine2/fx/menu_scene.fsh", common);
        composite = ShaderProgram.fromResources("aquamarine:menu_composite", VSH, "assets/aquamarine2/fx/menu_composite.fsh", common);
        framebuffer = glGenFramebuffers();
        vertexArray = glGenVertexArrays();
        sampler = glGenSamplers();
        glSamplerParameteri(sampler, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(sampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);

        byte[] sdf = Resources.readBytes("assets/aquamarine2/menu/logo_sdf.bin");
        logoTexture = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, logoTexture);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_BASE_LEVEL, 0);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAX_LEVEL, 0);
        int unpackBuffer = glGetInteger(GL_PIXEL_UNPACK_BUFFER_BINDING);
        int alignment = glGetInteger(GL_UNPACK_ALIGNMENT);
        int rowLength = glGetInteger(GL_UNPACK_ROW_LENGTH);
        int skipRows = glGetInteger(GL_UNPACK_SKIP_ROWS);
        int skipPixels = glGetInteger(GL_UNPACK_SKIP_PIXELS);
        glBindBuffer(GL_PIXEL_UNPACK_BUFFER, 0);
        glPixelStorei(GL_UNPACK_ALIGNMENT, 1);
        glPixelStorei(GL_UNPACK_ROW_LENGTH, 0);
        glPixelStorei(GL_UNPACK_SKIP_ROWS, 0);
        glPixelStorei(GL_UNPACK_SKIP_PIXELS, 0);
        ByteBuffer data = MemoryUtil.memAlloc(LOGO_N * LOGO_N);
        try {
            data.put(sdf, 0, Math.min(sdf.length, LOGO_N * LOGO_N));
            while (data.hasRemaining()) {
                data.put((byte) 255);
            }
            data.flip();
            glTexImage2D(GL_TEXTURE_2D, 0, GL_R8, LOGO_N, LOGO_N, 0, GL_RED, GL_UNSIGNED_BYTE, data);
        } finally {
            MemoryUtil.memFree(data);
            glPixelStorei(GL_UNPACK_ALIGNMENT, alignment);
            glPixelStorei(GL_UNPACK_ROW_LENGTH, rowLength);
            glPixelStorei(GL_UNPACK_SKIP_ROWS, skipRows);
            glPixelStorei(GL_UNPACK_SKIP_PIXELS, skipPixels);
            glBindBuffer(GL_PIXEL_UNPACK_BUFFER, unpackBuffer);
            glBindTexture(GL_TEXTURE_2D, 0);
        }
    }

    private static void common(ShaderProgram p, Frame f, int width, int height, float time) {
        p.setVec2("uRes", width, height);
        p.setFloat("uTime", time);
        int a = Theme.accent;
        int b = Theme.ACCENT_2;
        p.setVec3("uAccent", ((a >> 16) & 0xFF) / 255f, ((a >> 8) & 0xFF) / 255f, (a & 0xFF) / 255f);
        p.setVec3("uAccent2", ((b >> 16) & 0xFF) / 255f, ((b >> 8) & 0xFF) / 255f, (b & 0xFF) / 255f);
        p.setVec2("uLight", f.lightX, f.lightY);
        p.setFloat("uGlow", f.glow);
        p.setFloat("uFade", f.fade);
        p.setVec2("uDrift", f.driftX, f.driftY);
        MainMenu module = MainMenu.get();
        p.setFloat("uSmoke", module == null ? 1f : module.smoke.getFloat() / 100f);
        p.setFloat("uShafts", module == null ? 1f : module.shafts.getFloat() / 100f);
    }

    private static void sceneUniforms(Frame f, int targetHeight) {
        MenuRig r = f.rig;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            FloatBuffer m = stack.mallocFloat(9);
            m.put(r.rot).flip();
            // row-major P->stage read as column-major is its transpose: stage->P
            glUniformMatrix3fv(scene.uniform("uRigT"), false, m);
            FloatBuffer h = stack.mallocFloat(9);
            h.put(new float[]{0f, -1f, 0f, -1f, 0f, 0f, 0f, 0f, 1f}).flip();
            glUniformMatrix3fv(scene.uniform("uHandT"), false, h);
            FloatBuffer dig = stack.mallocFloat(60);
            dig.put(r.dig).flip();
            glUniform3fv(scene.uniform("uDig"), dig);
            FloatBuffer digR = stack.mallocFloat(20);
            digR.put(r.digR).flip();
            glUniform4fv(scene.uniform("uDigR"), digR);
            FloatBuffer digB = stack.mallocFloat(20);
            digB.put(r.digB).flip();
            glUniform4fv(scene.uniform("uDigB"), digB);
            FloatBuffer lat = stack.mallocFloat(15);
            lat.put(r.digLat).flip();
            glUniform3fv(scene.uniform("uDigLat"), lat);
        }
        scene.setVec3("uRigPos", r.x, r.y, r.z);
        scene.setFloat("uRigScale", r.scale);
        scene.setVec3("uHandC", MenuRig.CX, MenuRig.CY, MenuRig.CZ);
        scene.setVec3("uElbow", r.elbow[0], r.elbow[1], r.elbow[2]);
        scene.setVec3("uWrist", r.wrist[0], r.wrist[1], r.wrist[2]);
        int loc = scene.uniform("uBound");
        glUniform4f(loc, r.bound[0], r.bound[1], r.bound[2], r.bound[3]);
        scene.setVec3("uCapA", r.capA[0], r.capA[1], r.capA[2]);
        scene.setVec3("uCapB", r.capB[0], r.capB[1], r.capB[2]);
        scene.setFloat("uCapR", r.capR);
        scene.setFloat("uPower", f.power);
        scene.setFloat("uPress", f.press);
        int tint = f.phone != null ? f.phone.tint() : 0xFFFFFFFF;
        scene.setVec3("uScreenTint", lin((tint >> 16) & 0xFF), lin((tint >> 8) & 0xFF), lin(tint & 0xFF));
        scene.setVec3("uScreenPos", r.screenPos[0], r.screenPos[1], r.screenPos[2]);
        scene.setVec3("uScreenN", r.screenN[0], r.screenN[1], r.screenN[2]);
        scene.setFloat("uTarget", targetHeight);
    }

    private static float lin(int c) {
        return (float) Math.pow(c / 255.0, 2.2);
    }

    // ------------------------------------------------------------------ the phone display

    private static void paintScreen(PhoneUi phone) {
        if (screenTexture == null || screenTexture.isClosed()) {
            screenTexture = RenderSystem.getDevice().createTexture(() -> "Aquamarine phone display",
                    GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_DST,
                    TextureFormat.RGBA8, SCREEN_W, SCREEN_H, 1, 1);
            screenView = RenderSystem.getDevice().createTextureView(screenTexture);
        }
        RenderSystem.getDevice().createCommandEncoder().clearColorTexture(screenTexture, 0xFF000000);
        if (phone == null) {
            return;
        }
        float k = SCREEN_W / PhoneUi.W;
        SCREEN_CANVAS.begin(SCREEN_W, SCREEN_H);
        SCREEN_CANVAS.pushTransform(0f, 0f, k);
        phone.paint(SCREEN_CANVAS);
        SCREEN_CANVAS.popTransform();
        AquaRenderer.flushOffscreen(SCREEN_CANVAS, screenView, SCREEN_W, SCREEN_H, k);
    }

    // ------------------------------------------------------------------ quality

    private static void adapt() {
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 1f / 60f : Math.min(0.25f, (now - lastFrame) / 1.0e9f);
        lastFrame = now;
        MainMenu module = MainMenu.get();
        String q = module == null ? "Auto" : module.quality.get();
        if ("Speed".equals(q)) {
            renderScale = 0.6f;
            return;
        }
        if ("Beauty".equals(q)) {
            renderScale = 1f;
            return;
        }
        frameAvg += (dt - frameAvg) * 0.08f;
        adaptCooldown -= dt;
        if (adaptCooldown > 0f) {
            return;
        }
        if (frameAvg > 1f / 48f && renderScale > 0.5f) {
            renderScale = Math.max(0.5f, renderScale - 0.1f);
            adaptCooldown = 0.6f;
        } else if (frameAvg < 1f / 56f && renderScale < 1f) {
            renderScale = Math.min(1f, renderScale + 0.05f);
            adaptCooldown = 1.2f;
        }
    }
}
