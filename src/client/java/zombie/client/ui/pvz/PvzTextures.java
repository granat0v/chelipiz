package zombie.client.ui.pvz;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;

/**
 * Minimal, fast GPU texture loader keeping only the 5 essential assets:
 * clean geometric daytime lawn backdrop, sharpened Browncoat Zombie idle cutout,
 * 3D spinning head medallion strip, and outstretched/grabbing zombie arm sprites.
 */
public final class PvzTextures {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/PvzTex");
    public static final int INTRO_SPIN_FRAMES = 16;

    private static NativeImageBackedTexture bgTex;
    private static boolean bgFailed;
    private static int bgWidth = 1280, bgHeight = 720;

    private static NativeImageBackedTexture introSpinTex;
    private static boolean introSpinFailed;

    private static NativeImageBackedTexture handOpenTex;
    private static boolean handOpenFailed;
    private static int handWidth = 512, handHeight = 170;

    private static NativeImageBackedTexture handGrabTex;
    private static boolean handGrabFailed;

    private static NativeImageBackedTexture zombieIdleTex;
    private static boolean zombieIdleFailed;

    private PvzTextures() {
    }

    /** Pre-warms all intro/menu textures once so the opening hand animation never stutters mid-flight. */
    public static void warmUp() {
        RenderSystem.assertOnRenderThread();
        backdrop();
        introSpin();
        handOpen();
        handGrab();
        zombieIdle();
    }

    public static GpuTextureView backdrop() {
        RenderSystem.assertOnRenderThread();
        if (bgTex != null) return bgTex.getGlTextureView();
        if (bgFailed) return null;
        bgTex = load("/assets/zombie/textures/gui/pvz_bg.png", "zombie pvz backdrop");
        if (bgTex == null) { bgFailed = true; return null; }
        NativeImage img = bgTex.getImage();
        if (img != null) { bgWidth = img.getWidth(); bgHeight = img.getHeight(); }
        return bgTex.getGlTextureView();
    }

    public static float backdropAspect() {
        return bgWidth / Math.max(1f, (float) bgHeight);
    }

    public static GpuTextureView introSpin() {
        RenderSystem.assertOnRenderThread();
        if (introSpinTex != null) return introSpinTex.getGlTextureView();
        if (introSpinFailed) return null;
        introSpinTex = load("/assets/zombie/textures/gui/pvz_intro_logo_spin.png", "zombie pvz intro spin");
        if (introSpinTex == null) { introSpinFailed = true; return null; }
        return introSpinTex.getGlTextureView();
    }

    public static GpuTextureView handOpen() {
        RenderSystem.assertOnRenderThread();
        if (handOpenTex != null) return handOpenTex.getGlTextureView();
        if (handOpenFailed) return null;
        handOpenTex = load("/assets/zombie/textures/gui/pvz_hand_open.png", "zombie pvz hand open");
        if (handOpenTex == null) { handOpenFailed = true; return null; }
        NativeImage img = handOpenTex.getImage();
        if (img != null) { handWidth = img.getWidth(); handHeight = img.getHeight(); }
        return handOpenTex.getGlTextureView();
    }

    public static GpuTextureView handGrab() {
        RenderSystem.assertOnRenderThread();
        if (handGrabTex != null) return handGrabTex.getGlTextureView();
        if (handGrabFailed) return null;
        handGrabTex = load("/assets/zombie/textures/gui/pvz_hand_grab.png", "zombie pvz hand grab");
        if (handGrabTex == null) { handGrabFailed = true; return null; }
        NativeImage img = handGrabTex.getImage();
        if (img != null) { handWidth = img.getWidth(); handHeight = img.getHeight(); }
        return handGrabTex.getGlTextureView();
    }

    public static float handAspect() {
        return handWidth / Math.max(1f, (float) handHeight);
    }

    public static GpuTextureView zombieIdle() {
        RenderSystem.assertOnRenderThread();
        if (zombieIdleTex != null) return zombieIdleTex.getGlTextureView();
        if (zombieIdleFailed) return null;
        zombieIdleTex = load("/assets/zombie/textures/gui/pvz_zombie_idle.png", "zombie pvz idle");
        if (zombieIdleTex == null) { zombieIdleFailed = true; return null; }
        return zombieIdleTex.getGlTextureView();
    }

    private static NativeImageBackedTexture load(String path, String debugName) {
        try (InputStream in = PvzTextures.class.getResourceAsStream(path)) {
            if (in == null) {
                LOGGER.warn("Missing PvZ texture {}", path);
                return null;
            }
            NativeImage image = NativeImage.read(in);
            NativeImageBackedTexture tex = new NativeImageBackedTexture(() -> debugName, image);
            tex.upload();
            return tex;
        } catch (Throwable t) {
            LOGGER.warn("Failed to load PvZ texture {}: {}", path, t.toString());
            return null;
        }
    }
}
