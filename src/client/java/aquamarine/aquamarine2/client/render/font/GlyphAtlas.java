package aquamarine.aquamarine2.client.render.font;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.texture.NativeImage;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

/**
 * Single-channel texture holding signed distance fields of all glyphs, packed into shelves.
 * Glyphs are rasterized lazily, so only characters that are actually drawn take space.
 */
public final class GlyphAtlas {
    public static final int SIZE = 2048;

    private static NativeImage.Format singleChannel;

    private GpuTexture texture;
    private GpuTextureView view;
    private int shelfX;
    private int shelfY;
    private int shelfHeight;

    public GpuTextureView view() {
        ensureTexture();
        return view;
    }

    /** Returns {x, y} of a free region or null when the atlas is full. */
    int[] allocate(int w, int h) {
        if (w > SIZE || h > SIZE) {
            return null;
        }
        if (shelfX + w + 1 > SIZE) {
            shelfY += shelfHeight + 1;
            shelfX = 0;
            shelfHeight = 0;
        }
        if (shelfY + h + 1 > SIZE) {
            return null;
        }
        int[] pos = {shelfX + 1, shelfY + 1};
        shelfX += w + 1;
        shelfHeight = Math.max(shelfHeight, h);
        return pos;
    }

    void upload(ByteBuffer pixels, int x, int y, int w, int h) {
        ensureTexture();
        RenderSystem.getDevice().createCommandEncoder()
                .writeToTexture(texture, pixels, singleChannelFormat(), 0, 0, x, y, w, h);
    }

    private void ensureTexture() {
        if (texture != null && !texture.isClosed()) {
            return;
        }
        texture = RenderSystem.getDevice().createTexture(() -> "Aquamarine glyph atlas",
                GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING,
                TextureFormat.RED8, SIZE, SIZE, 1, 1);
        view = RenderSystem.getDevice().createTextureView(texture);
        ByteBuffer zero = MemoryUtil.memCalloc(SIZE * SIZE);
        try {
            RenderSystem.getDevice().createCommandEncoder()
                    .writeToTexture(texture, zero, singleChannelFormat(), 0, 0, 0, 0, SIZE, SIZE);
        } finally {
            MemoryUtil.memFree(zero);
        }
    }

    private static NativeImage.Format singleChannelFormat() {
        if (singleChannel == null) {
            for (NativeImage.Format format : NativeImage.Format.values()) {
                if (format.getChannelCount() == 1) {
                    singleChannel = format;
                    break;
                }
            }
            if (singleChannel == null) {
                throw new IllegalStateException("No single channel image format available");
            }
        }
        return singleChannel;
    }
}
