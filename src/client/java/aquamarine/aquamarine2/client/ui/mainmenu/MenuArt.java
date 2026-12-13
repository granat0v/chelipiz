package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.fxutil.Resources;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

/**
 * The baked art of the menu intro (see {@code art/menu/make_intro_art.py}): the metal mark, the ink
 * splats and the glitch flower. Each texture is loaded once from the mod jar and handed to the canvas
 * as a view.
 */
public final class MenuArt {
    private static NativeImageBackedTexture logo;
    private static boolean logoFailed;
    private static final NativeImageBackedTexture[] INK = new NativeImageBackedTexture[3];
    private static final boolean[] INK_FAILED = new boolean[3];
    private static NativeImageBackedTexture pixelFlower;
    private static boolean pixelFlowerFailed;

    private MenuArt() {
    }

    public static GpuTextureView logo() {
        return view("logo_metal.png", 0);
    }

    public static GpuTextureView ink(int i) {
        return view("ink_" + i + ".png", 1 + Math.floorMod(i, 3));
    }

    public static GpuTextureView pixelFlower() {
        return view("pixel_flower.png", 4);
    }

    private static GpuTextureView view(String name, int slot) {
        try {
            switch (slot) {
                case 0 -> {
                    if (logo == null && !logoFailed) {
                        logo = load(name);
                        if (logo == null) {
                            logoFailed = true;
                        }
                    }
                    return logo == null ? null : logo.getGlTextureView();
                }
                case 4 -> {
                    if (pixelFlower == null && !pixelFlowerFailed) {
                        pixelFlower = load(name);
                        if (pixelFlower == null) {
                            pixelFlowerFailed = true;
                        }
                    }
                    return pixelFlower == null ? null : pixelFlower.getGlTextureView();
                }
                default -> {
                    int i = slot - 1;
                    if (INK[i] == null && !INK_FAILED[i]) {
                        INK[i] = load(name);
                        if (INK[i] == null) {
                            INK_FAILED[i] = true;
                        }
                    }
                    return INK[i] == null ? null : INK[i].getGlTextureView();
                }
            }
        } catch (Throwable t) {
            return null;
        }
    }

    private static NativeImageBackedTexture load(String name) {
        try {
            byte[] bytes = Resources.readBytes("assets/aquamarine2/textures/gui/menu/" + name);
            NativeImage image = NativeImage.read(bytes);
            return new NativeImageBackedTexture(() -> "aquamarine2 " + name, image);
        } catch (Exception e) {
            return null;
        }
    }
}
