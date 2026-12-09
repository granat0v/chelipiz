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
 * The backdrop of the menus, drawn with plain OpenGL: the attic (a photograph with the moving light of its window,
 * at a reduced resolution), the photographed hand holding the phone we draw, and the composite with the filmic
 * grade. The resolution never adapts: everything is cheap, and minimising the window cannot leave it degraded. Also draws the loading splash (the room with our logo and a progress line), which must work before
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
    private static int mipSampler;
    private static int logoTexture;
    private static int roomTexture;
    private static int handTexture;
    private static int aoTexture;
    private static boolean broken;
    private static final long START = System.nanoTime();

    private static GpuTexture screenTexture;
    private static GpuTextureView screenView;
    private static final Canvas SCREEN_CANVAS = new Canvas();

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
        /** Pressed amount of the left, middle and right key. */
        float keyL;
        float keyM;
        float keyR;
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

            // the room (soft by nature: a reduced resolution is enough)
            int rw = Math.max(64, (width * 2) / 3);
            int rh = Math.max(36, (height * 2) / 3);
            ROOM.ensureSize(rw, rh);
            ROOM.bindAsOutput();
            room.bind();
            common(room, f, width, height, time);
            bind(0, roomTexture, mipSampler);
            room.setInt("uRoomTex", 0);
            glDrawArrays(GL_TRIANGLES, 0, 3);

            // the hand and the phone, always at the full resolution: it is only a few texture reads
            if (withScene) {
                SCENE.ensureSize(width, height);
                SCENE.clear();
                scene.bind();
                common(scene, f, width, height, time);
                sceneUniforms(f);
                bind(0, ((GlTexture) screenTexture).getGlId(), sampler);
                bind(1, handTexture, mipSampler);
                bind(2, aoTexture, sampler);
                scene.setInt("uScreen", 0);
                scene.setInt("uHand", 1);
                scene.setInt("uAO", 2);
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
        bind(unit, texture, sampler);
    }

    private static void bind(int unit, int texture, int withSampler) {
        glActiveTexture(GL_TEXTURE0 + unit);
        glBindTexture(GL_TEXTURE_2D, texture);
        glBindSampler(unit, withSampler);
    }

    /** Decodes an image of the mod jar into a new texture (rgba or one channel), with mipmaps if asked. */
    private static int loadImage(String path, int channels, boolean mipmaps) {
        byte[] bytes = Resources.readBytes(path);
        ByteBuffer encoded = MemoryUtil.memAlloc(bytes.length);
        int texture = glGenTextures();
        int unpackBuffer = glGetInteger(GL_PIXEL_UNPACK_BUFFER_BINDING);
        int alignment = glGetInteger(GL_UNPACK_ALIGNMENT);
        int rowLength = glGetInteger(GL_UNPACK_ROW_LENGTH);
        int skipRows = glGetInteger(GL_UNPACK_SKIP_ROWS);
        int skipPixels = glGetInteger(GL_UNPACK_SKIP_PIXELS);
        ByteBuffer pixels = null;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            encoded.put(bytes).flip();
            java.nio.IntBuffer w = stack.mallocInt(1);
            java.nio.IntBuffer h = stack.mallocInt(1);
            java.nio.IntBuffer comp = stack.mallocInt(1);
            pixels = org.lwjgl.stb.STBImage.stbi_load_from_memory(encoded, w, h, comp, channels);
            if (pixels == null) {
                throw new IllegalStateException("Cannot decode " + path + ": " + org.lwjgl.stb.STBImage.stbi_failure_reason());
            }
            glBindTexture(GL_TEXTURE_2D, texture);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, mipmaps ? GL_LINEAR_MIPMAP_LINEAR : GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_BASE_LEVEL, 0);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAX_LEVEL, mipmaps ? 1000 : 0);
            glBindBuffer(GL_PIXEL_UNPACK_BUFFER, 0);
            glPixelStorei(GL_UNPACK_ALIGNMENT, 1);
            glPixelStorei(GL_UNPACK_ROW_LENGTH, 0);
            glPixelStorei(GL_UNPACK_SKIP_ROWS, 0);
            glPixelStorei(GL_UNPACK_SKIP_PIXELS, 0);
            int format = channels == 1 ? GL_RED : GL_RGBA;
            glTexImage2D(GL_TEXTURE_2D, 0, channels == 1 ? GL_R8 : GL_RGBA8, w.get(0), h.get(0), 0, format,
                    GL_UNSIGNED_BYTE, pixels);
            if (mipmaps) {
                glGenerateMipmap(GL_TEXTURE_2D);
            }
        } finally {
            if (pixels != null) {
                org.lwjgl.stb.STBImage.stbi_image_free(pixels);
            }
            MemoryUtil.memFree(encoded);
            glPixelStorei(GL_UNPACK_ALIGNMENT, alignment);
            glPixelStorei(GL_UNPACK_ROW_LENGTH, rowLength);
            glPixelStorei(GL_UNPACK_SKIP_ROWS, skipRows);
            glPixelStorei(GL_UNPACK_SKIP_PIXELS, skipPixels);
            glBindBuffer(GL_PIXEL_UNPACK_BUFFER, unpackBuffer);
            glBindTexture(GL_TEXTURE_2D, 0);
        }
        return texture;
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
        mipSampler = glGenSamplers();
        glSamplerParameteri(mipSampler, GL_TEXTURE_MIN_FILTER, GL_LINEAR_MIPMAP_LINEAR);
        glSamplerParameteri(mipSampler, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
        glSamplerParameteri(mipSampler, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(mipSampler, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        roomTexture = loadImage("assets/aquamarine2/menu/room.jpg", 4, true);
        handTexture = loadImage("assets/aquamarine2/menu/hand.png", 4, true);
        aoTexture = loadImage("assets/aquamarine2/menu/phone_ao.png", 1, false);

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

    private static void sceneUniforms(Frame f) {
        MenuRig r = f.rig;
        scene.setVec2("uRigPos", r.ndcX(), r.ndcY());
        scene.setFloat("uRigScale", r.ndcScale());
        scene.setFloat("uRigRot", r.roll);
        scene.setFloat("uPower", f.power);
        scene.setVec3("uKeys", f.keyL, f.keyM, f.keyR);
        int tint = f.phone != null ? f.phone.tint() : 0xFFFFFFFF;
        scene.setVec3("uScreenTint", lin((tint >> 16) & 0xFF), lin((tint >> 8) & 0xFF), lin(tint & 0xFF));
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
}
