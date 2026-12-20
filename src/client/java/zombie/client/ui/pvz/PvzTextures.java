package zombie.client.ui.pvz;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;

/**
 * Minimal GPU texture loader keeping only the two crisp 3D skull assets derived from the client icon:
 * the spinning medallion strip ({@code pvz_intro_logo_spin.png}) and the smoothly feathered hero cutout
 * ({@code pvz_skull_hero.png}). Zero heavy background PNGs or cartoon sprites.
 */
public final class PvzTextures {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/PvzTex");
    public static final int INTRO_SPIN_FRAMES = 16;

    private static NativeImageBackedTexture introSpinTex;
    private static boolean introSpinFailed;

    private static NativeImageBackedTexture skullHeroTex;
    private static boolean skullHeroFailed;

    private PvzTextures() {
    }

    public static void warmUp() {
        RenderSystem.assertOnRenderThread();
        introSpin();
        skullHero();
    }

    public static GpuTextureView introSpin() {
        RenderSystem.assertOnRenderThread();
        if (introSpinTex != null) return introSpinTex.getGlTextureView();
        if (introSpinFailed) return null;
        introSpinTex = load("/assets/zombie/textures/gui/pvz_intro_logo_spin.png", "zombie intro spin");
        if (introSpinTex == null) { introSpinFailed = true; return null; }
        return introSpinTex.getGlTextureView();
    }

    public static GpuTextureView skullHero() {
        RenderSystem.assertOnRenderThread();
        if (skullHeroTex != null) return skullHeroTex.getGlTextureView();
        if (skullHeroFailed) return null;
        skullHeroTex = load("/assets/zombie/textures/gui/pvz_skull_hero.png", "zombie skull hero");
        if (skullHeroTex == null) { skullHeroFailed = true; return null; }
        return skullHeroTex.getGlTextureView();
    }

    private static NativeImageBackedTexture load(String path, String debugName) {
        try (InputStream in = PvzTextures.class.getResourceAsStream(path)) {
            if (in == null) {
                LOGGER.warn("Missing texture {}", path);
                return null;
            }
            NativeImage image = NativeImage.read(in);
            NativeImageBackedTexture tex = new NativeImageBackedTexture(() -> debugName, image);
            tex.upload();
            return tex;
        } catch (Throwable t) {
            LOGGER.warn("Failed to load texture {}: {}", path, t.toString());
            return null;
        }
    }
}
