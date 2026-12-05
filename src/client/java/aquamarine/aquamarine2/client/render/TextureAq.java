package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.NativeImage;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

/** Thin wrapper around a GPU texture with helpers for direct pixel uploads. */
public final class TextureAq {
    private final GpuTexture texture;
    private final GpuTextureView view;
    private final GpuSampler sampler;
    private final int width;
    private final int height;

    public TextureAq(String label, int width, int height, TextureFormat format) {
        this.width = width;
        this.height = height;
        // usage 15 = texture binding + copy dst + shader read + render attachment (same as vanilla helper textures)
        this.texture = RenderSystem.getDevice().createTexture(label, 15, format, width, height, 1, 1);
        this.view = RenderSystem.getDevice().createTextureView(texture);
        this.sampler = RenderSystem.getSamplerCache().get(
            AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
    }

    /** Uploads tightly packed pixels: RGBA (4 bytes/px) or single channel (1 byte/px). */
    public void upload(ByteBuffer data) {
        NativeImage.Format imageFormat = texture.getFormat() == TextureFormat.RED8
            ? NativeImage.Format.LUMINANCE
            : NativeImage.Format.RGBA;

        NativeImage image = new NativeImage(imageFormat, width, height, false);
        try {
            data.rewind();
            MemoryUtil.memCopy(MemoryUtil.memAddress(data), image.imageId(), data.remaining());
            RenderSystem.getDevice().createCommandEncoder().writeToTexture(texture, image);
        } finally {
            image.close();
        }
    }

    public void uploadBytes(byte[] data) {
        ByteBuffer buffer = BufferUtils.createByteBuffer(data.length);
        buffer.put(data).flip();
        upload(buffer);
    }

    public GpuTextureView getView() {
        return view;
    }

    public GpuSampler getSampler() {
        return sampler;
    }

    public GpuTexture getTexture() {
        return texture;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void close() {
        view.close();
        texture.close();
    }
}
