package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.util.math.MathHelper;

import java.nio.ByteBuffer;

/**
 * Gaussian blur of the world framebuffer, ping-pong style with a mip chain.
 * Used behind the ClickGui (and optionally other screens) with a smooth fade.
 */
public class BlurRenderer {
    private static final int LEVELS = 6;

    private static final int UNIFORM_SIZE = new Std140SizeCalculator()
        .putVec2()
        .putFloat()
        .putFloat()
        .get();

    private record BlurUniformData(float halfTexelX, float halfTexelY, float offset, float alphaMul) implements DynamicUniformStorage.Uploadable {
        @Override
        public void write(ByteBuffer buffer) {
            Std140Builder.intoBuffer(buffer)
                .putVec2(halfTexelX, halfTexelY)
                .putFloat(offset)
                .putFloat(alphaMul);
        }
    }

    private static final FixedUniformStorage<BlurUniformData> UNIFORM_STORAGE =
        new FixedUniformStorage<>("Aquamarine - Blur UBO", UNIFORM_SIZE, LEVELS + 1);

    private GpuTextureView[] fbos = new GpuTextureView[LEVELS];
    private int cachedWidth = -1;
    private int cachedHeight = -1;
    private GpuBufferSlice[] ubos;

    private BlurRenderer() {}

    private static class Holder {
        private static final BlurRenderer INSTANCE = new BlurRenderer();
    }

    public static BlurRenderer get() {
        return Holder.INSTANCE;
    }

    private void ensureTargets() {
        var window = MinecraftClient.getInstance().getWindow();
        int w = window.getFramebufferWidth();
        int h = window.getFramebufferHeight();

        if (w == cachedWidth && h == cachedHeight) return;

        cachedWidth = w;
        cachedHeight = h;

        for (int i = 0; i < LEVELS; i++) {
            if (fbos[i] != null) fbos[i].close();

            fbos[i] = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture(
                "Aquamarine blur " + i, 15, TextureFormat.RGBA8,
                Math.max(1, cachedWidth >> i), Math.max(1, cachedHeight >> i), 1, 1
            ));
        }
    }

    /**
     * Renders the blurred framebuffer as a fullscreen image over the world.
     *
     * @param strength 1..5 blur strength (0 = a single downsample, still useful for fade)
     * @param fade     0..1 blend factor of the blur over the raw world
     */
    public void renderBackground(int strength, float fade) {
        if (fade <= 0.005f) return;

        ensureTargets();
        if (cachedWidth <= 0 || cachedHeight <= 0) return;

        int iterations = MathHelper.clamp(strength, 0, LEVELS - 1);
        float offset = 1.1f + strength * 0.35f;

        // Update uniforms
        UNIFORM_STORAGE.clear();

        BlurUniformData[] data = new BlurUniformData[LEVELS + 1];

        for (int i = 0; i < LEVELS; i++) {
            GpuTextureView fbo = fbos[i];
            data[i] = new BlurUniformData(0.5f / fbo.getWidth(0), 0.5f / fbo.getHeight(0), offset, 1f);
        }
        data[LEVELS] = new BlurUniformData(0, 0, 0, fade);

        ubos = UNIFORM_STORAGE.writeAll(data);

        MinecraftClient mc = MinecraftClient.getInstance();

        // Initial downsample
        renderToFbo(fbos[0], mc.getFramebuffer().getColorAttachmentView(), Pipelines.BLUR_DOWN, ubos[0]);

        // Downsample chain
        for (int i = 0; i < iterations; i++) {
            renderToFbo(fbos[i + 1], fbos[i], Pipelines.BLUR_DOWN, ubos[i + 1]);
        }

        // Upsample chain
        for (int i = iterations; i >= 1; i--) {
            renderToFbo(fbos[i - 1], fbos[i], Pipelines.BLUR_UP, ubos[i - 1]);
        }

        // Draw the result over the framebuffer
        MeshRenderer.begin()
            .attachments(mc.getFramebuffer())
            .pipeline(Pipelines.BLUR_PASSTHROUGH)
            .fullscreen()
            .uniform("BlurData", ubos[LEVELS])
            .sampler("u_Texture", fbos[0], RenderSystem.getSamplerCache().get(FilterMode.LINEAR))
            .end();
    }

    private void renderToFbo(GpuTextureView target, GpuTextureView source, RenderPipeline pipeline, GpuBufferSlice ubo) {
        MeshRenderer.begin()
            .attachments(target)
            .pipeline(pipeline)
            .fullscreen()
            .uniform("BlurData", ubo)
            .sampler("u_Texture", source, RenderSystem.getSamplerCache().get(FilterMode.LINEAR))
            .end();
    }
}
