package zombie.client.ui.pvz;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;

/**
 * Lazy GPU texture loader for the streamlined PvZ 1 menu artwork: daytime lawn backdrop, carved stone
 * tombstone, beveled granite button plate, Browncoat Zombie sprites, and intro 3D head spin + grabbing hand.
 */
public final class PvzTextures {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/PvzTex");
    public static final int INTRO_SPIN_FRAMES = 16;

    private static NativeImageBackedTexture bgTex;
    private static boolean bgFailed;
    private static int bgWidth = 1280, bgHeight = 720;

    private static NativeImageBackedTexture tombTex;
    private static boolean tombFailed;
    private static int tombWidth = 443, tombHeight = 768;

    private static NativeImageBackedTexture stoneBtnTex;
    private static boolean stoneBtnFailed;

    private static NativeImageBackedTexture introSpinTex;
    private static boolean introSpinFailed;

    private static NativeImageBackedTexture handOpenTex;
    private static boolean handOpenFailed;
    private static int handWidth = 512, handHeight = 170;

    private static NativeImageBackedTexture handGrabTex;
    private static boolean handGrabFailed;

    private static NativeImageBackedTexture zombieIdleTex;
    private static boolean zombieIdleFailed;
    private static NativeImageBackedTexture zombieDisco1Tex;
    private static boolean zombieDisco1Failed;
    private static NativeImageBackedTexture zombieDisco2Tex;
    private static boolean zombieDisco2Failed;

    private PvzTextures() {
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

    public static GpuTextureView tombstone() {
        RenderSystem.assertOnRenderThread();
        if (tombTex != null) return tombTex.getGlTextureView();
        if (tombFailed) return null;
        tombTex = load("/assets/zombie/textures/gui/pvz_tombstone.png", "zombie pvz tombstone");
        if (tombTex == null) { tombFailed = true; return null; }
        NativeImage img = tombTex.getImage();
        if (img != null) { tombWidth = img.getWidth(); tombHeight = img.getHeight(); }
        return tombTex.getGlTextureView();
    }

    public static float tombstoneAspect() {
        return tombWidth / Math.max(1f, (float) tombHeight);
    }

    public static GpuTextureView stoneButton() {
        RenderSystem.assertOnRenderThread();
        if (stoneBtnTex != null) return stoneBtnTex.getGlTextureView();
        if (stoneBtnFailed) return null;
        stoneBtnTex = load("/assets/zombie/textures/gui/pvz_stone_btn.png", "zombie pvz stone button");
        if (stoneBtnTex == null) { stoneBtnFailed = true; return null; }
        return stoneBtnTex.getGlTextureView();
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

    public static GpuTextureView zombieDisco1() {
        RenderSystem.assertOnRenderThread();
        if (zombieDisco1Tex != null) return zombieDisco1Tex.getGlTextureView();
        if (zombieDisco1Failed) return null;
        zombieDisco1Tex = load("/assets/zombie/textures/gui/pvz_zombie_disco1.png", "zombie pvz disco1");
        if (zombieDisco1Tex == null) { zombieDisco1Failed = true; return null; }
        return zombieDisco1Tex.getGlTextureView();
    }

    public static GpuTextureView zombieDisco2() {
        RenderSystem.assertOnRenderThread();
        if (zombieDisco2Tex != null) return zombieDisco2Tex.getGlTextureView();
        if (zombieDisco2Failed) return null;
        zombieDisco2Tex = load("/assets/zombie/textures/gui/pvz_zombie_disco2.png", "zombie pvz disco2");
        if (zombieDisco2Tex == null) { zombieDisco2Failed = true; return null; }
        return zombieDisco2Tex.getGlTextureView();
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
