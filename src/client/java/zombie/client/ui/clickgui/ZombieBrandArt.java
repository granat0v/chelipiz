package zombie.client.ui.clickgui;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

import java.io.InputStream;

/** Loads the ready-made Plants vs Zombies brand sprite as a UI texture. */
final class ZombieBrandArt {
    private static final String RESOURCE = "/assets/zombie/textures/gui/pvz_zombie.png";
    private static NativeImageBackedTexture texture;
    private static boolean attempted;

    private ZombieBrandArt() {
    }

    /** Render-thread texture view, or null when the sprite is unavailable. */
    static GpuTextureView view() {
        if (!attempted) {
            attempted = true;
            load();
        }
        if (texture == null) {
            return null;
        }
        try {
            return texture.getGlTextureView();
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static void load() {
        try (InputStream in = ZombieBrandArt.class.getResourceAsStream(RESOURCE)) {
            if (in == null) {
                return;
            }
            NativeImage image = NativeImage.read(in);
            if (image == null) {
                return;
            }
            NativeImage copy = new NativeImage(image.getWidth(), image.getHeight(), false);
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    copy.setColorArgb(x, y, image.getColorArgb(x, y));
                }
            }
            image.close();
            texture = new NativeImageBackedTexture(() -> "zombie pvz brand", copy);
            texture.upload();
        } catch (Throwable ignored) {
        }
    }
}
