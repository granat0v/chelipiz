package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.gl.GpuSampler;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.OptionalInt;

/**
 * Dual Kawase blur of the current frame. The result lives in a half resolution texture that the
 * UI shader samples only inside panel shapes, so the rest of the world stays untouched.
 */
public final class BackdropBlur {
    private static final int LEVELS = 4;

    private final GpuTexture[] textures = new GpuTexture[LEVELS + 1];
    private final GpuTextureView[] views = new GpuTextureView[LEVELS + 1];
    private int width = -1;
    private int height = -1;
    private GpuBuffer uniforms;
    private int stride;
    private int levels = LEVELS;
    private float offset = 2.4f;
    private GpuTexture fallback;
    private GpuTextureView fallbackView;

    /** Texture the shader samples when no blur was requested this frame. */
    public GpuTextureView fallback() {
        if (fallbackView == null) {
            GpuDevice device = RenderSystem.getDevice();
            fallback = device.createTexture(() -> "Aquamarine blur fallback",
                    GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_COPY_DST,
                    TextureFormat.RGBA8, 1, 1, 1, 1);
            fallbackView = device.createTextureView(fallback);
            device.createCommandEncoder().clearColorTexture(fallback, 0);
        }
        return fallbackView;
    }

    /**
     * Blurs the given frame and returns the view holding the result.
     * {@code strength} in [0, 1] picks the depth of the chain: 0 is a light half-resolution
     * softening (enough for glass refraction to stay readable), 1 the full four levels.
     */
    public GpuTextureView apply(GpuTextureView source, int frameWidth, int frameHeight, float strength) {
        resize(frameWidth, frameHeight);
        float k = Math.max(0f, Math.min(1f, strength));
        levels = 1 + Math.round(k * (LEVELS - 1));
        offset = 1.0f + k * 1.6f;
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        writeUniforms(encoder);

        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        int slot = 0;
        GpuTextureView input = source;
        for (int i = 1; i <= levels; i++) {
            pass(encoder, Pipelines.BLUR_DOWN, input, views[i], sampler, slot++);
            input = views[i];
        }
        for (int i = levels - 1; i >= 1; i--) {
            pass(encoder, Pipelines.BLUR_UP, input, views[i], sampler, slot++);
            input = views[i];
        }
        return views[1];
    }

    private void pass(CommandEncoder encoder, com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                      GpuTextureView input, GpuTextureView output, GpuSampler sampler, int slot) {
        try (RenderPass pass = encoder.createRenderPass(() -> "Aquamarine blur", output, OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.setUniform("BlurData", uniforms.slice((long) slot * stride, 16));
            pass.bindTexture("InSampler", input, sampler);
            pass.draw(0, 3);
        }
    }

    private void writeUniforms(CommandEncoder encoder) {
        int passes = LEVELS * 2 - 1;
        if (uniforms == null || uniforms.isClosed()) {
            stride = Math.max(16, RenderSystem.getDevice().getUniformOffsetAlignment());
            uniforms = RenderSystem.getDevice().createBuffer(() -> "Aquamarine blur uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, (long) stride * passes);
        }
        ByteBuffer data = MemoryUtil.memCalloc(stride * passes);
        try {
            int slot = 0;
            float srcW = width;
            float srcH = height;
            for (int i = 1; i <= levels; i++) {
                put(data, slot++, 0.5f / srcW, 0.5f / srcH);
                srcW = textures[i].getWidth(0);
                srcH = textures[i].getHeight(0);
            }
            for (int i = levels - 1; i >= 1; i--) {
                put(data, slot++, 0.5f / textures[i + 1].getWidth(0), 0.5f / textures[i + 1].getHeight(0));
            }
            data.position(0);
            data.limit(stride * passes);
            encoder.writeToBuffer(uniforms.slice(), data);
        } finally {
            MemoryUtil.memFree(data);
        }
    }

    private void put(ByteBuffer data, int slot, float hx, float hy) {
        int base = slot * stride;
        data.putFloat(base, hx);
        data.putFloat(base + 4, hy);
        data.putFloat(base + 8, offset);
    }

    private void resize(int w, int h) {
        if (w == width && h == height && textures[1] != null) {
            return;
        }
        close();
        width = w;
        height = h;
        GpuDevice device = RenderSystem.getDevice();
        for (int i = 1; i <= LEVELS; i++) {
            int lw = Math.max(1, w >> i);
            int lh = Math.max(1, h >> i);
            int level = i;
            textures[i] = device.createTexture(() -> "Aquamarine blur " + level,
                    GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT,
                    TextureFormat.RGBA8, lw, lh, 1, 1);
            views[i] = device.createTextureView(textures[i]);
        }
    }

    public void close() {
        for (int i = 1; i <= LEVELS; i++) {
            if (views[i] != null) {
                views[i].close();
                views[i] = null;
            }
            if (textures[i] != null) {
                textures[i].close();
                textures[i] = null;
            }
        }
    }
}
