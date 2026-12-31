package zombie.client.aqua.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SimpleFramebuffer;
import org.lwjgl.system.MemoryStack;

import java.nio.ByteBuffer;
import java.util.OptionalInt;

/**
 * Multi-pass separable Gaussian blur processor running on half-resolution ping-pong framebuffers.
 * Leaves the main world framebuffer untouched so only rounded frosted-glass surfaces are blurred.
 */
public final class BlurRenderer {
    private static SimpleFramebuffer pingFbo;
    private static SimpleFramebuffer pongFbo;
    private static int allocatedWidth = -1;
    private static int allocatedHeight = -1;

    // Separate UBO per pass so asynchronous command encoders never alias pass uniforms
    private static final GpuBuffer[] PASS_UBOS = new GpuBuffer[4];

    private BlurRenderer() {
    }

    private static void ensureAllocated(int fbWidth, int fbHeight) {
        int halfW = Math.max(2, fbWidth / 2);
        int halfH = Math.max(2, fbHeight / 2);

        if (pingFbo == null || pongFbo == null || halfW != allocatedWidth || halfH != allocatedHeight) {
            if (pingFbo != null) {
                pingFbo.delete();
            }
            if (pongFbo != null) {
                pongFbo.delete();
            }
            pingFbo = new SimpleFramebuffer("aquamarine_blur_ping", halfW, halfH, false);
            pongFbo = new SimpleFramebuffer("aquamarine_blur_pong", halfW, halfH, false);
            allocatedWidth = halfW;
            allocatedHeight = halfH;
        }

        GpuDevice device = RenderSystem.getDevice();
        for (int i = 0; i < PASS_UBOS.length; i++) {
            if (PASS_UBOS[i] == null || PASS_UBOS[i].isClosed()) {
                final int passIdx = i;
                PASS_UBOS[i] = device.createBuffer(
                        () -> "aquamarine_blur_ubo_" + passIdx,
                        GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                        16L
                );
            }
        }
    }

    public static GpuTextureView captureAndBlur(float strength) {
        MinecraftClient client = MinecraftClient.getInstance();
        Framebuffer mainFb = client.getFramebuffer();
        if (mainFb == null || mainFb.getColorAttachmentView() == null) {
            return null;
        }
        int fbW = mainFb.textureWidth;
        int fbH = mainFb.textureHeight;
        if (fbW <= 0 || fbH <= 0 || strength <= 0.1f) {
            return null;
        }

        ensureAllocated(fbW, fbH);

        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        GpuSampler linearSampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);

        float invW = 1.0f / (float) allocatedWidth;
        float invH = 1.0f / (float) allocatedHeight;

        float r1 = MathUtil.clamp(strength, 0.5f, 26.0f);
        float r2 = MathUtil.clamp(strength * 0.72f, 0.35f, 20.0f);

        // Pass 0: Horizontal downsample + Gaussian from mainFb -> pingFbo
        runBlurPass(encoder, PASS_UBOS[0], mainFb.getColorAttachmentView(), pingFbo.getColorAttachmentView(), linearSampler, invW, 0.0f, r1);
        // Pass 1: Vertical Gaussian from pingFbo -> pongFbo
        runBlurPass(encoder, PASS_UBOS[1], pingFbo.getColorAttachmentView(), pongFbo.getColorAttachmentView(), linearSampler, 0.0f, invH, r1);

        if (strength > 3.5f) {
            // Second Dual-Gaussian refinement iteration for creamy frosted glass at higher radii
            runBlurPass(encoder, PASS_UBOS[2], pongFbo.getColorAttachmentView(), pingFbo.getColorAttachmentView(), linearSampler, invW, 0.0f, r2);
            runBlurPass(encoder, PASS_UBOS[3], pingFbo.getColorAttachmentView(), pongFbo.getColorAttachmentView(), linearSampler, 0.0f, invH, r2);
        }

        return pongFbo.getColorAttachmentView();
    }

    private static void runBlurPass(
            CommandEncoder encoder,
            GpuBuffer ubo,
            GpuTextureView sourceView,
            GpuTextureView targetView,
            GpuSampler sampler,
            float stepX,
            float stepY,
            float radius
    ) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            ByteBuffer data = stack.malloc(16);
            data.putFloat(stepX);
            data.putFloat(stepY);
            data.putFloat(radius);
            data.putFloat(0.0f);
            data.flip();
            encoder.writeToBuffer(ubo.slice(), data);
        }

        try (RenderPass pass = encoder.createRenderPass(() -> "aquamarine_gaussian_blur", targetView, OptionalInt.empty())) {
            pass.setPipeline(AquaPipelines.GAUSSIAN_BLUR_PASS);
            pass.bindTexture("InSampler", sourceView, sampler);
            pass.setUniform("BlurParams", ubo);
            pass.draw(0, 3);
        }
    }
}
