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
import net.minecraft.client.gl.Framebuffer;

import java.nio.ByteBuffer;

/**
 * Progressive dual-filter blur (downsample chain + upsample chain) run against the
 * main framebuffer right after the world is drawn, so HUD and GUI stay sharp.
 */
public final class BlurRenderer {
    private static final int LEVELS = 6;

    // [iterations, offset] for strength levels 1..20
    private static final int[][] STRENGTHS = {
        {1, 1}, {1, 2}, {2, 2}, {2, 3}, {2, 4},
        {3, 2}, {3, 3}, {3, 4}, {3, 5},
        {4, 3}, {4, 4}, {4, 5}, {4, 6}, {4, 7},
        {5, 4}, {5, 5}, {5, 6}, {5, 7}, {5, 8},
        {6, 9}
    };

    private static final int UNIFORM_SIZE = new Std140SizeCalculator()
        .putVec2()
        .putFloat()
        .putFloat()
        .get();

    private static final DynamicUniformStorage<BlurUniform> UNIFORMS =
        new DynamicUniformStorage<>("Aquamarine - Blur UBO", UNIFORM_SIZE, LEVELS);

    private static final TextureAq[] TARGET_TEXTURES = new TextureAq[LEVELS];
    private static final GpuBufferSlice[] UBOS = new GpuBufferSlice[LEVELS];

    private static int targetWidth = -1;
    private static int targetHeight = -1;
    private static float appliedOffset = -1f;

    private BlurRenderer() {
    }

    /**
     * Runs the blur chain and composites the result over the main framebuffer.
     *
     * @param strength 1..20 blur quality/strength level
     * @param progress 0..1 fade (used while the GUI opens/closes)
     */
    public static void render(int strength, float progress) {
        if (progress <= 0.001f) return;

        ClientPipelines.ensurePrecompiled();
        FullScreenAq.ensureInit();

        MinecraftClient client = MinecraftClient.getInstance();
        Framebuffer main = client.getFramebuffer();
        int width = client.getWindow().getFramebufferWidth();
        int height = client.getWindow().getFramebufferHeight();

        ensureTargets(width, height);

        int index = Math.max(0, Math.min(STRENGTHS.length - 1, strength - 1));
        float offset = STRENGTHS[index][1] * Math.max(0.2f, progress);
        int iterations = STRENGTHS[index][0];

        if (Math.abs(offset - appliedOffset) > 0.001f || UBOS[0] == null) {
            updateUniforms(offset);
            appliedOffset = offset;
        }

        // Initial downsample from the world, then the chain
        drawPass(TARGET_TEXTURES[0], main.getColorAttachmentView(), ClientPipelines.BLUR_DOWN, UBOS[0]);
        for (int i = 0; i < iterations; i++) {
            drawPass(TARGET_TEXTURES[i + 1], TARGET_TEXTURES[i].getView(), ClientPipelines.BLUR_DOWN, UBOS[i + 1]);
        }
        for (int i = iterations; i >= 1; i--) {
            drawPass(TARGET_TEXTURES[i - 1], TARGET_TEXTURES[i].getView(), ClientPipelines.BLUR_UP, UBOS[i - 1]);
        }

        // Composite the blurred result over the world with a fade
        BlitStorage.write(progress);
        MeshRendererAq.begin()
            .target(main.getColorAttachmentView())
            .pipeline(ClientPipelines.BLIT)
            .mesh(FullScreenAq.vbo, FullScreenAq.ibo, 6)
            .uniform("BlitData", BlitStorage.current)
            .sampler("u_Texture", TARGET_TEXTURES[0].getView(),
                RenderSystem.getSamplerCache().get(FilterMode.LINEAR))
            .end();
    }

    private static void drawPass(TextureAq target, GpuTextureView source, RenderPipeline pipeline, GpuBufferSlice ubo) {
        MeshRendererAq.begin()
            .target(target.getView())
            .pipeline(pipeline)
            .mesh(FullScreenAq.vbo, FullScreenAq.ibo, 6)
            .uniform("BlurData", ubo)
            .sampler("u_Texture", source, RenderSystem.getSamplerCache().get(FilterMode.LINEAR))
            .end();
    }

    private static void ensureTargets(int width, int height) {
        if (width == targetWidth && height == targetHeight && TARGET_TEXTURES[0] != null) return;

        for (int i = 0; i < LEVELS; i++) {
            if (TARGET_TEXTURES[i] != null) {
                TARGET_TEXTURES[i].close();
                TARGET_TEXTURES[i] = null;
            }

            double scale = 1 / Math.pow(2, i);
            int w = Math.max(1, (int) (width * scale));
            int h = Math.max(1, (int) (height * scale));
            TARGET_TEXTURES[i] = new TextureAq("Aquamarine blur " + i, w, h, TextureFormat.RGBA8);
        }

        targetWidth = width;
        targetHeight = height;
        appliedOffset = -1;
        updateUniforms(1f);
    }

    private static void updateUniforms(float offset) {
        UNIFORMS.clear();
        BlurUniform[] data = new BlurUniform[LEVELS];
        for (int i = 0; i < LEVELS; i++) {
            GpuTextureView view = TARGET_TEXTURES[i].getView();
            data[i] = new BlurUniform(0.5f / view.getWidth(0), 0.5f / view.getHeight(0), offset);
        }
        GpuBufferSlice[] slices = UNIFORMS.writeAll(data);
        System.arraycopy(slices, 0, UBOS, 0, LEVELS);
    }

    private static final class BlurUniform implements DynamicUniformStorage.Uploadable {
        private final float halfTexelX;
        private final float halfTexelY;
        private final float offset;

        private BlurUniform(float halfTexelX, float halfTexelY, float offset) {
            this.halfTexelX = halfTexelX;
            this.halfTexelY = halfTexelY;
            this.offset = offset;
        }

        @Override
        public void write(ByteBuffer buffer) {
            Std140Builder.intoBuffer(buffer)
                .putVec2(halfTexelX, halfTexelY)
                .putFloat(offset)
                .putFloat(0f);
        }
    }

    private static final class BlitStorage {
        private static final DynamicUniformStorage<Alpha> STORAGE =
            new DynamicUniformStorage<>("Aquamarine - Blit UBO", 16, 4);
        private static GpuBufferSlice current;

        static void write(float alpha) {
            STORAGE.clear();
            current = STORAGE.write(new Alpha(alpha));
        }

        private record Alpha(float alpha) implements DynamicUniformStorage.Uploadable {
            @Override
            public void write(ByteBuffer buffer) {
                Std140Builder.intoBuffer(buffer)
                    .putFloat(alpha)
                    .putFloat(0f)
                    .putFloat(0f)
                    .putFloat(0f);
            }
        }
    }
}
