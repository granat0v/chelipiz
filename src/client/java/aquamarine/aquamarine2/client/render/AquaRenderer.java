package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.theme.ThemeManager;

import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.render.fx.FxOverlay;
import aquamarine.aquamarine2.client.render.font.Fonts;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.util.Window;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

/**
 * Entry point of the custom renderer. Runs twice per frame around the vanilla GUI pass: the HUD
 * underneath it (so vanilla items and models can sit on HUD panels), the open Aquamarine screen on top.
 */
public final class AquaRenderer {
    private static final int FRAME_UNIFORM_SIZE = 96;

    private static final Canvas CANVAS = new Canvas();
    private static final BackdropBlur BLUR = new BackdropBlur();
    private static final Matrix4f PROJECTION = new Matrix4f();
    private static final aquamarine.aquamarine2.client.render.gl.BufferRing UNIFORMS =
            new aquamarine.aquamarine2.client.render.gl.BufferRing("Aquamarine frame uniforms", GpuBuffer.USAGE_UNIFORM, 16);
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

    /** The vanilla vignette was skipped this frame; it is drawn under the HUD instead. */
    public static void queueVignette(float darkness) {
        vignette = darkness;
    }

    public static void renderUnderGui() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!aquamarine.aquamarine2.client.ui.mainmenu.MenuBackdrop.rendererReady()) {
            return;
        }
        renderMenuBackdrop(client);
        renderWorldLayers(client);
        // BetterMinecraft screen post (saturation, contrast, sharpen) over the world and the HUD, before the menus
        aquamarine.aquamarine2.client.render.fx.ScreenPost.render();
        // the menus we draw go over the HUD and under the text and icons of their screen
        if (aquamarine.aquamarine2.client.ui.menu.MenuChrome.active()) {
            Window window = client.getWindow();
            int fbWidth = window.getFramebufferWidth();
            int fbHeight = window.getFramebufferHeight();
            if (fbWidth > 0 && fbHeight > 0) {
                uiScale = computeScale(fbWidth, fbHeight);
                CANVAS.begin(fbWidth, fbHeight);
                aquamarine.aquamarine2.client.ui.menu.MenuChrome.paint(CANVAS, (float) window.getScaleFactor(), fbWidth, fbHeight);
                flush(client, fbWidth, fbHeight);
            }
        }
    }

    /** Draws the menu artwork before the deferred vanilla GUI pass, so buttons and other mods stay above it. */
    private static void renderMenuBackdrop(MinecraftClient client) {
        Window window = client.getWindow();
        int fbWidth = window.getFramebufferWidth();
        int fbHeight = window.getFramebufferHeight();
        if (fbWidth <= 0 || fbHeight <= 0) {
            return;
        }
        uiScale = computeScale(fbWidth, fbHeight);
        double mx = client.mouse.getX() * fbWidth / Math.max(1, window.getWidth());
        double my = client.mouse.getY() * fbHeight / Math.max(1, window.getHeight());
        CANVAS.begin(fbWidth, fbHeight);
        CANVAS.pushTransform(0f, 0f, uiScale);
        aquamarine.aquamarine2.client.ui.mainmenu.MenuBackdrop.renderUnderGui(CANVAS,
                fbWidth / uiScale, fbHeight / uiScale, (float) (mx / uiScale), (float) (my / uiScale));
        CANVAS.popTransform();
        flush(client, fbWidth, fbHeight);
    }

    private static void renderWorldLayers(MinecraftClient client) {
        boolean hud = HudManager.shouldDraw(client);
        Canvas fx = FxOverlay.take();
        float vig = vignette;
        vignette = -1f;
        if (!hud && fx == null && vig <= 0f) {
            return;
        }
        Window window = client.getWindow();
        int fbWidth = window.getFramebufferWidth();
        int fbHeight = window.getFramebufferHeight();
        if (fbWidth <= 0 || fbHeight <= 0) {
            return;
        }
        uiScale = computeScale(fbWidth, fbHeight);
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
        aquamarine.aquamarine2.client.render.text.VanillaText.flushHud();
        flush(client, fbWidth, fbHeight);
    }

    /** Second pass, after the vanilla GUI: the editor overlay of the open chat and Aquamarine screens. */
    public static void renderFrame() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!aquamarine.aquamarine2.client.ui.mainmenu.MenuBackdrop.rendererReady()) {
            return;
        }
        long now = System.nanoTime();
        float dt = lastFrame < 0L ? 0f : Math.min((now - lastFrame) / 1.0e9f, 0.1f);
        lastFrame = now;

        ThemeManager.frame(dt);
        UiLayer layer = client.currentScreen instanceof UiLayer l ? l : null;
        boolean overlay = HudManager.hasOverlay(client);
        boolean over = HudManager.hasOver(client);
        boolean loader = aquamarine.aquamarine2.client.ui.mainmenu.Loader.pending();
        boolean splash = aquamarine.aquamarine2.client.ui.mainmenu.MenuBackdrop.splashPending();
        if (layer == null && !overlay && !over && !loader && !splash) {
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

        if (loader) {
            // a loading screen (or its fade-out) covers the game and the vanilla interface
            CANVAS.begin(fbWidth, fbHeight);
            CANVAS.pushTransform(0f, 0f, uiScale);
            aquamarine.aquamarine2.client.ui.mainmenu.Loader.render(CANVAS, (float) (mx / uiScale), (float) (my / uiScale));
            CANVAS.popTransform();
            flush(client, fbWidth, fbHeight);
        }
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
        aquamarine.aquamarine2.client.ui.mainmenu.MenuBackdrop.renderSplash(CANVAS,
                fbWidth / uiScale, fbHeight / uiScale);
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
                ? BLUR.apply(target, framebuffer.textureWidth, framebuffer.textureHeight, aquamarine.aquamarine2.client.ui.Material.blurStrength())
                : BLUR.fallback();
        GpuTextureView atlas = Fonts.ATLAS.view();
        canvas.flush(target, writeFrameUniforms(fbWidth, fbHeight), atlas, blurred);
    }


    /**
     * Draws {@code canvas} into an offscreen texture of {@code width} x {@code height} (the phone display of the main
     * menu). No backdrop blur there: the canvas must not use glass or backdrop surfaces.
     */
    public static void flushOffscreen(Canvas canvas, GpuTextureView target, int width, int height, float scale) {
        if (canvas.isEmpty()) {
            return;
        }
        Matrix4f projection = new Matrix4f().setOrtho(0f, width, height, 0f, -1f, 1f);
        GpuBufferSlice uniforms;
        ByteBuffer data = MemoryUtil.memCalloc(FRAME_UNIFORM_SIZE);
        try {
            projection.get(0, data);
            data.putFloat(64, width);
            data.putFloat(68, height);
            data.putFloat(72, 1f / width);
            data.putFloat(76, 1f / height);
            data.putFloat(80, scale);
            data.putFloat(84, (System.nanoTime() % 1_000_000_000_000L) / 1.0e9f);
            data.position(0);
            data.limit(FRAME_UNIFORM_SIZE);
            uniforms = UNIFORMS.uploadSlice(data);
        } finally {
            MemoryUtil.memFree(data);
        }
        canvas.flush(target, uniforms, Fonts.ATLAS.view(), BLUR.fallback());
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
