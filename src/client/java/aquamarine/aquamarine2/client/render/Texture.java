package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * A GPU texture owned by the Aquamarine renderer.
 */
public class Texture extends AbstractTexture {
    public Texture(int width, int height, TextureFormat format, FilterMode min, FilterMode mag) {
        glTexture = RenderSystem.getDevice().createTexture("Aquamarine texture", 15, format, width, height, 1, 1);
        sampler = RenderSystem.getSamplerCache().get(AddressMode.REPEAT, AddressMode.REPEAT, min, mag, false);
        glTextureView = RenderSystem.getDevice().createTextureView(glTexture);
    }

    public Texture(int width, int height, TextureFormat format, FilterMode filter, AddressMode addressMode) {
        glTexture = RenderSystem.getDevice().createTexture("Aquamarine texture", 15, format, width, height, 1, 1);
        sampler = RenderSystem.getSamplerCache().get(addressMode, addressMode, filter, filter, false);
        glTextureView = RenderSystem.getDevice().createTextureView(glTexture);
    }

    public int getWidth() {
        return getGlTexture().getWidth(0);
    }

    public int getHeight() {
        return getGlTexture().getHeight(0);
    }

    public GpuTextureView view() {
        return getGlTextureView();
    }

    public net.minecraft.client.gl.GpuSampler sampler() {
        return getSampler();
    }

    public void upload(ByteBuffer buffer) {
        NativeImage image = getImage();

        buffer.rewind();
        MemoryUtil.memCopy(MemoryUtil.memAddress(buffer), image.imageId(), buffer.remaining());

        RenderSystem.getDevice().createCommandEncoder().writeToTexture(glTexture, image);

        image.close();
    }

    public void upload(byte[] bytes) {
        ByteBuffer buffer = BufferUtils.createByteBuffer(bytes.length).put(bytes);
        buffer.rewind();
        upload(buffer);
    }

    private NativeImage getImage() {
        NativeImage.Format imageFormat = switch (glTexture.getFormat()) {
            case RGBA8 -> NativeImage.Format.RGBA;
            case RED8 -> NativeImage.Format.LUMINANCE;
            default -> throw new IllegalArgumentException("Unsupported texture format: " + glTexture.getFormat());
        };

        return new NativeImage(imageFormat, getWidth(), getHeight(), false);
    }

    public static Texture readResource(String path, boolean flipY, FilterMode filter) {
        try (InputStream in = Texture.class.getResourceAsStream(path)) {
            if (in == null) return null;

            ByteBuffer data = TextureUtil.readResource(in).rewind();

            try (MemoryStack stack = MemoryStack.stackPush()) {
                IntBuffer width = stack.mallocInt(1);
                IntBuffer height = stack.mallocInt(1);
                IntBuffer comp = stack.mallocInt(1);

                STBImage.stbi_set_flip_vertically_on_load(flipY);
                ByteBuffer image = STBImage.stbi_load_from_memory(data, width, height, comp, 4);

                if (image == null) {
                    STBImage.stbi_set_flip_vertically_on_load(false);
                    return null;
                }

                Texture texture = new Texture(width.get(0), height.get(0), TextureFormat.RGBA8, filter, AddressMode.CLAMP_TO_EDGE);
                texture.upload(image);

                STBImage.stbi_image_free(image);
                STBImage.stbi_set_flip_vertically_on_load(false);

                return texture;
            }
        } catch (IOException e) {
            return null;
        }
    }
}
