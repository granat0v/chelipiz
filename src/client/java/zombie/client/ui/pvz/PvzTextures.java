package zombie.client.ui.pvz;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;

/**
 * Lazy GPU texture loader for the PvZ menu artwork ({@code pvz_bg.png} and {@code zombie_emblem.png}).
 * Loaded directly from classpath resources so the splash screen and menus can use them immediately.
 */
public final class PvzTextures {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/PvzTex");

    private static NativeImageBackedTexture bgTex;
    private static boolean bgFailed;
    private static int bgWidth = 1280;
    private static int bgHeight = 720;

    private static NativeImageBackedTexture emblemTex;
    private static boolean emblemFailed;

    private PvzTextures() {
    }

    public static GpuTextureView backdrop() {
        RenderSystem.assertOnRenderThread();
        if (bgTex != null) {
            return bgTex.getGlTextureView();
        }
        if (bgFailed) {
            return null;
        }
        bgTex = load("/assets/zombie/textures/gui/pvz_bg.png", "zombie pvz backdrop");
        if (bgTex == null) {
            bgFailed = true;
            return null;
        }
        NativeImage img = bgTex.getImage();
        if (img != null) {
            bgWidth = img.getWidth();
            bgHeight = img.getHeight();
        }
        return bgTex.getGlTextureView();
    }

    public static float backdropAspect() {
        return bgWidth / Math.max(1f, (float) bgHeight);
    }

    public static GpuTextureView emblem() {
        RenderSystem.assertOnRenderThread();
        if (emblemTex != null) {
            return emblemTex.getGlTextureView();
        }
        if (emblemFailed) {
            return null;
        }
        emblemTex = load("/assets/zombie/textures/gui/zombie_emblem.png", "zombie pvz emblem");
        if (emblemTex == null) {
            emblemFailed = true;
            return null;
        }
        return emblemTex.getGlTextureView();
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
