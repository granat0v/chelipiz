package zombie.client.render;

import zombie.client.ui.Theme;
import zombie.client.ui.theme.ThemeManager;

import zombie.client.hud.HudManager;
import zombie.client.render.fx.FxOverlay;
import zombie.client.render.font.Fonts;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.util.Window;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

/**
 * Entry point of the custom renderer. Runs twice per frame around the vanilla GUI pass: the HUD
 * underneath it (so vanilla items and models can sit on HUD panels), the open Zombie screen on top.
 */
public final class AquaRenderer {
    private static final int FRAME_UNIFORM_SIZE = 96;

    private static final Canvas CANVAS = new Canvas();
    private static final BackdropBlur BLUR = new BackdropBlur();
    private static final Matrix4f PROJECTION = new Matrix4f();
    private static final zombie.client.render.gl.BufferRing UNIFORMS =
            new zombie.client.render.gl.BufferRing("Zombie frame uniforms", GpuBuffer.USAGE_UNIFORM, 16);
    private static long lastFrame = -1L;
    private static float uiScale = 2f;

    private AquaRenderer() {
    }

    /** Logical-to-framebuffer scale: the UI is laid out for a 960x540 logical screen. */
    public static float uiScale() {
        return uiScale;
    }

    /** Converts a coordinate in vanilla GUI-scaled units to logical UI units. */
    public static float fromGuiScaled(double value) {
        Window window = MinecraftClient.getInstance().getWindow();
        return (float) (value * window.getScaleFactor() / uiScale);
    }

    /**
     * First pass, right before the vanilla GUI is drawn: the crosshair and the HUD. Vanilla pieces that
     * HUD blocks place on top of their panels (items, faces, entity models) are drawn by the vanilla
     * pass that follows, so they sit above the panels; the blur sees only the world.
     */
    private static float vignette = -1f;
    private static boolean pvzBackdropQueued;
    private static float pvzBgTime;

    /** The vanilla vignette was skipped this frame; it is drawn under the HUD instead. */
    public static void queueVignette(float darkness) {
        vignette = darkness;
    }

    /** Requests the twilight PvZ lawn backdrop underneath the vanilla sub-screen pass this frame. */
    public static void queuePvzBackdrop() {
        pvzBackdropQueued = true;
    }

    public static void renderUnderGui() {
        MinecraftClient client = MinecraftClient.getInstance();
        renderWorldLayers(client);
        // BetterMinecraft screen post (saturation, contrast, sharpen) over the world and the HUD, before the menus
        zombie.client.render.fx.ScreenPost.render();
    }

    private static boolean wantsPvzSubscreenBg(MinecraftClient client) {
        if (pvzBackdropQueued) {
            return true;
        }
        if (client.world != null || client.currentScreen == null) {
            return false;
        }
        return !(client.currentScreen instanceof UiLayer)
                && !(client.currentScreen instanceof net.minecraft.client.gui.screen.ingame.HandledScreen<?>)
                && !(client.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen);
    }

    private static void renderWorldLayers(MinecraftClient client) {
        boolean pvzBg = wantsPvzSubscreenBg(client);
        pvzBackdropQueued = false;
        boolean hud = HudManager.shouldDraw(client);
        Canvas fx = FxOverlay.take();
        float vig = vignette;
        vignette = -1f;
        if (!pvzBg && !hud && fx == null && vig <= 0f) {
            return;
        }
        Window window = client.getWindow();
        int fbWidth = window.getFramebufferWidth();
        int fbHeight = window.getFramebufferHeight();
        if (fbWidth <= 0 || fbHeight <= 0) {
            return;
        }
        uiScale = computeScale(fbWidth, fbHeight);
        if (pvzBg) {
            pvzBgTime += 1f / 60f;
            double mx = client.mouse.getX() * fbWidth / Math.max(1, window.getWidth());
            double my = client.mouse.getY() * fbHeight / Math.max(1, window.getHeight());
            CANVAS.begin(fbWidth, fbHeight);
            CANVAS.pushTransform(0f, 0f, uiScale);
            zombie.client.ui.pvz.PvzTheme.drawBackdrop(CANVAS, fbWidth / uiScale, fbHeight / uiScale,
                    pvzBgTime, (float) (mx / uiScale), (float) (my / uiScale), 0.42f);
            CANVAS.popTransform();
            flush(client, fbWidth, fbHeight);
        }
        if (vig > 0f && fx != null) {
            // the vignette goes under the effects layer
            CANVAS.begin(fbWidth, fbHeight);
            CANVAS.vignette(0f, 0f, fbWidth, fbHeight, ((int) (vig * 255f + 0.5f)) << 24);
            flush(client, fbWidth, fbHeight);
            vig = 0f;
        }
        if (fx != null) {
            flush(client, fx, fbWidth, fbHeight);
        }
        if (!hud) {
            return;
        }
        CANVAS.begin(fbWidth, fbHeight);
        if (vig > 0f) {
            CANVAS.vignette(0f, 0f, fbWidth, fbHeight, ((int) (vig * 255f + 0.5f)) << 24);
        }
        CANVAS.pushTransform(0f, 0f, uiScale);
        HudManager.render(CANVAS);
        CANVAS.popTransform();
        zombie.client.render.text.VanillaText.flushHud();
        flush(client, fbWidth, fbHeight);
    }

    /** Second pass, after the vanilla GUI: the editor overlay of the open chat and Zombie screens. */
    public static void renderFrame() {
        MinecraftClient client = MinecraftClient.getInstance();
        long now = System.nanoTime();
        float dt = lastFrame < 0L ? 0f : Math.min((now - lastFrame) / 1.0e9f, 0.1f);
        lastFrame = now;

        ThemeManager.frame(dt);
        UiLayer layer = client.currentScreen instanceof UiLayer l ? l : null;
        boolean overlay = HudManager.hasOverlay(client);
        boolean over = HudManager.hasOver(client);
        boolean splash = zombie.client.ui.pvz.PvzSplashRenderer.isActive();
        if (layer == null && !overlay && !over && !splash) {
            return;
        }

        Window window = client.getWindow();
        int fbWidth = window.getFramebufferWidth();
        int fbHeight = window.getFramebufferHeight();
        if (fbWidth <= 0 || fbHeight <= 0) {
            return;
        }
        uiScale = computeScale(fbWidth, fbHeight);

        double mx = client.mouse.getX() * fbWidth / Math.max(1, window.getWidth());
        double my = client.mouse.getY() * fbHeight / Math.max(1, window.getHeight());

        if (layer != null) {
            CANVAS.begin(fbWidth, fbHeight);
            CANVAS.pushTransform(0f, 0f, uiScale);
            layer.renderBackdrop(CANVAS, dt);
            CANVAS.popTransform();
            flush(client, fbWidth, fbHeight);
        }
        CANVAS.begin(fbWidth, fbHeight);
        CANVAS.pushTransform(0f, 0f, uiScale);
        if (over) {
            HudManager.renderOver(CANVAS);
        }
        if (overlay) {
            HudManager.renderOverlay(CANVAS, (float) (mx / uiScale), (float) (my / uiScale), dt);
        }
        if (layer != null) {
            layer.renderUi(CANVAS, (float) (mx / uiScale), (float) (my / uiScale), dt);
        }
        if (splash) {
            zombie.client.ui.pvz.PvzSplashRenderer.render(CANVAS, fbWidth / uiScale, fbHeight / uiScale, dt);
        }
        CANVAS.popTransform();
        flush(client, fbWidth, fbHeight);
    }

    private static void flush(MinecraftClient client, int fbWidth, int fbHeight) {
        flush(client, CANVAS, fbWidth, fbHeight);
    }

    private static void flush(MinecraftClient client, Canvas canvas, int fbWidth, int fbHeight) {
        if (canvas.isEmpty()) {
            return;
        }
        Framebuffer framebuffer = client.getFramebuffer();
        GpuTextureView target = framebuffer.getColorAttachmentView();
        GpuTextureView blurred = canvas.usesBlur()
                ? BLUR.apply(target, framebuffer.textureWidth, framebuffer.textureHeight, zombie.client.ui.Material.blurStrength())
                : BLUR.fallback();
        GpuTextureView atlas = Fonts.ATLAS.view();
        canvas.flush(target, writeFrameUniforms(fbWidth, fbHeight), atlas, blurred);
    }

    /** Current logical-to-framebuffer scale computed from the window, for code that runs before the passes. */
    public static float scaleNow() {
        Window window = MinecraftClient.getInstance().getWindow();
        uiScale = computeScale(Math.max(1, window.getFramebufferWidth()), Math.max(1, window.getFramebufferHeight()));
        return uiScale;
    }

    private static float computeScale(int width, int height) {
        float scale = Math.min(width / 960f, height / 540f);
        return Math.max(1f, Math.min(4f, Math.round(scale * 4f) / 4f));
    }

    private static GpuBufferSlice writeFrameUniforms(int width, int height) {
        PROJECTION.setOrtho(0f, width, height, 0f, -1f, 1f);
        ByteBuffer data = MemoryUtil.memCalloc(FRAME_UNIFORM_SIZE);
        try {
            PROJECTION.get(0, data);
            data.putFloat(64, width);
            data.putFloat(68, height);
            data.putFloat(72, 1f / width);
            data.putFloat(76, 1f / height);
            data.putFloat(80, uiScale);
            data.putFloat(84, (System.nanoTime() % 1_000_000_000_000L) / 1.0e9f);
            data.position(0);
            data.limit(FRAME_UNIFORM_SIZE);
            // a buffer per flush: rewriting one shared buffer made the HUD blink on some drivers
            return UNIFORMS.uploadSlice(data);
        } finally {
            MemoryUtil.memFree(data);
        }
    }
}
