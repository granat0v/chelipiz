package zombie.client.ui.pvz;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;

/**
 * Lazy GPU texture loader for the hand-painted Plants vs. Zombies 1 style UI sprites:
 * daytime lawn backdrop, 2D {@code ZOMBIE CLIENT} logo, carved stone tombstone, beveled stone &amp; wood button
 * plates, loading screen dirt/grass strips + spinning sod roll sheet, and original Browncoat Zombie poses.
 */
public final class PvzTextures {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/PvzTex");
    public static final int SOD_ROLL_FRAMES = 12;

    private static NativeImageBackedTexture bgTex;
    private static boolean bgFailed;
    private static int bgWidth = 1280, bgHeight = 720;

    private static NativeImageBackedTexture logoTex;
    private static boolean logoFailed;
    private static int logoWidth = 768, logoHeight = 409;

    private static NativeImageBackedTexture tombTex;
    private static boolean tombFailed;
    private static int tombWidth = 443, tombHeight = 768;

    private static NativeImageBackedTexture stoneBtnTex;
    private static boolean stoneBtnFailed;

    private static NativeImageBackedTexture woodBtnTex;
    private static boolean woodBtnFailed;

    private static NativeImageBackedTexture dirtTex;
    private static boolean dirtFailed;
    private static int dirtWidth = 768, dirtHeight = 161;

    private static NativeImageBackedTexture grassTex;
    private static boolean grassFailed;
    private static int grassWidth = 768, grassHeight = 155;

    private static NativeImageBackedTexture sodRollTex;
    private static boolean sodRollFailed;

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

    public static GpuTextureView logo() {
        RenderSystem.assertOnRenderThread();
        if (logoTex != null) return logoTex.getGlTextureView();
        if (logoFailed) return null;
        logoTex = load("/assets/zombie/textures/gui/pvz_logo.png", "zombie pvz logo");
        if (logoTex == null) { logoFailed = true; return null; }
        NativeImage img = logoTex.getImage();
        if (img != null) { logoWidth = img.getWidth(); logoHeight = img.getHeight(); }
        return logoTex.getGlTextureView();
    }

    public static float logoAspect() {
        return logoWidth / Math.max(1f, (float) logoHeight);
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

    public static GpuTextureView woodButton() {
        RenderSystem.assertOnRenderThread();
        if (woodBtnTex != null) return woodBtnTex.getGlTextureView();
        if (woodBtnFailed) return null;
        woodBtnTex = load("/assets/zombie/textures/gui/pvz_wood_btn.png", "zombie pvz wood button");
        if (woodBtnTex == null) { woodBtnFailed = true; return null; }
        return woodBtnTex.getGlTextureView();
    }

    public static GpuTextureView loadbarDirt() {
        RenderSystem.assertOnRenderThread();
        if (dirtTex != null) return dirtTex.getGlTextureView();
        if (dirtFailed) return null;
        dirtTex = load("/assets/zombie/textures/gui/pvz_loadbar_dirt.png", "zombie pvz loadbar dirt");
        if (dirtTex == null) { dirtFailed = true; return null; }
        NativeImage img = dirtTex.getImage();
        if (img != null) { dirtWidth = img.getWidth(); dirtHeight = img.getHeight(); }
        return dirtTex.getGlTextureView();
    }

    public static float loadbarDirtAspect() {
        return dirtWidth / Math.max(1f, (float) dirtHeight);
    }

    public static GpuTextureView loadbarGrass() {
        RenderSystem.assertOnRenderThread();
        if (grassTex != null) return grassTex.getGlTextureView();
        if (grassFailed) return null;
        grassTex = load("/assets/zombie/textures/gui/pvz_loadbar_grass.png", "zombie pvz loadbar grass");
        if (grassTex == null) { grassFailed = true; return null; }
        NativeImage img = grassTex.getImage();
        if (img != null) { grassWidth = img.getWidth(); grassHeight = img.getHeight(); }
        return grassTex.getGlTextureView();
    }

    public static float loadbarGrassAspect() {
        return grassWidth / Math.max(1f, (float) grassHeight);
    }

    public static GpuTextureView sodRollSpin() {
        RenderSystem.assertOnRenderThread();
        if (sodRollTex != null) return sodRollTex.getGlTextureView();
        if (sodRollFailed) return null;
        sodRollTex = load("/assets/zombie/textures/gui/pvz_sod_roll_spin.png", "zombie pvz sod roll spin");
        if (sodRollTex == null) { sodRollFailed = true; return null; }
        return sodRollTex.getGlTextureView();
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
