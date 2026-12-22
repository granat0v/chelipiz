package zombie.client.render;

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
 * Dual Kawase blur of the current frame, sampled by the UI shader only inside panel shapes.
 * <p>
 * The radius follows the strength continuously: the depth of the chain is picked from the wanted radius and the
 * tap offset makes up the rest, so 37% really is a bit more than 36% (not one of four fixed steps). The last
 * up-sample writes a full resolution texture, so a light blur stays crisp instead of showing half-resolution
 * texels behind glass edges.
 */
public final class BackdropBlur {
    private static final int LEVELS = 6;
    /** Radius (full resolution pixels) at strength 0 and 1; above 1 it keeps growing linearly. */
    private static final float MIN_RADIUS = 2.5f;
    private static final float MAX_RADIUS = 40f;

    private final GpuTexture[] textures = new GpuTexture[LEVELS + 1];
    private final GpuTextureView[] views = new GpuTextureView[LEVELS + 1];
    private GpuTexture sharpTexture;
    private GpuTextureView sharpView;
    private int width = -1;
    private int height = -1;
    private GpuBuffer uniforms;
    private static final zombie.client.render.gl.BufferRing UNIFORMS =
            new zombie.client.render.gl.BufferRing("Zombie blur uniforms", GpuBuffer.USAGE_UNIFORM, 16);
    private int stride;
    private int levels = LEVELS;
    private float offset = 2.4f;
    private ByteBuffer uniformStaging;
    private int uniformStagingSize;
    private GpuTexture fallback;
    private GpuTextureView fallbackView;
    private GpuTextureView lastBlurView;
    private float lastBlurStrength = -1f;
    private int blurSkipCount;
    private boolean sharpReady;
    private int sharpSkipCount;

    /** Texture the shader samples when no blur was requested this frame. */
    public GpuTextureView fallback() {
        if (fallbackView == null) {
            GpuDevice device = RenderSystem.getDevice();
            fallback = device.createTexture(() -> "Zombie blur fallback",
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
        if (strength <= 0.01f) {
            return source;
        }
        resize(frameWidth, frameHeight);
        int reuse = zombie.client.module.impl.Optimazer.blurReuseInterval();
        if (reuse > 1 && lastBlurView != null && Math.abs(strength - lastBlurStrength) < 0.08f
                && blurSkipCount < reuse - 1) {
            blurSkipCount++;
            return lastBlurView;
        }
        blurSkipCount = 0;
        float k = Math.max(0f, Math.min(2f, strength));
        float radius = MIN_RADIUS * (float) Math.pow(MAX_RADIUS / MIN_RADIUS, Math.min(1f, k));
        if (k > 1f) {
            radius *= 1f + (k - 1f) * 1.4f;
        }
        // a chain of L levels with offset o spreads about o * 2^L pixels. o must stay in Kawase's clean range
        // (1..2): wider taps skip texels, and the skipped detail crawls and sparkles like static as the
        // world moves behind the glass. So the depth carries the radius and o only the fraction in between.
        levels = Math.max(1, Math.min(LEVELS, (int) Math.floor(Math.log(radius) / Math.log(2))));
        // the two full resolution passes keep tight taps, so the deeper ones make up for them
        offset = Math.max(1f, Math.min(2f, radius / (1 << levels) * (levels > 2 ? 1f + 0.5f / (levels - 1) : 1f)));
        // For frosted glass (radius >= 8px), stopping the upsample at half resolution is visually identical
        // under bilinear filtering and skips the heaviest full-resolution render pass.
        int endLevel = levels >= 3 ? 1 : 0;
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        writeUniforms(endLevel);

        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        int slot = 0;
        GpuTextureView input = source;
        for (int i = 1; i <= levels; i++) {
            pass(encoder, Pipelines.BLUR_DOWN, input, views[i], sampler, slot++);
            input = views[i];
        }
        for (int i = levels - 1; i >= endLevel; i--) {
            pass(encoder, Pipelines.BLUR_UP, input, views[i], sampler, slot++);
            input = views[i];
        }
        lastBlurView = views[endLevel];
        lastBlurStrength = strength;
        return lastBlurView;
    }

    /**
     * Captures a nearly crisp full-resolution copy of {@code source} for Liquid Glass refraction.
     * Uses a single {@code BLUR_DOWN} pass with a tiny subpixel tap offset (0.35 px) so world geometry
     * bends smoothly without stair-stepping under lens magnification.
     */
    public GpuTextureView captureSharp(GpuTextureView source, int frameWidth, int frameHeight) {
        resize(frameWidth, frameHeight);
        int reuse = zombie.client.module.impl.Optimazer.blurReuseInterval();
        if (reuse >= 2 && sharpReady && sharpSkipCount < Math.min(2, reuse - 1)) {
            sharpSkipCount++;
            return sharpView;
        }
        sharpSkipCount = 0;
        stride = Math.max(16, RenderSystem.getDevice().getUniformOffsetAlignment());
        if (uniformStaging == null || uniformStagingSize < stride) {
            if (uniformStaging != null) {
                MemoryUtil.memFree(uniformStaging);
            }
            uniformStaging = MemoryUtil.memAlloc(stride);
            uniformStagingSize = stride;
        }
        ByteBuffer data = uniformStaging;
        data.clear();
        put(data, 0, 0.5f / width, 0.5f / height, 0.35f);
        data.position(0);
        data.limit(stride);
        GpuBuffer sharpUniform = UNIFORMS.upload(data);
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        try (RenderPass pass = encoder.createRenderPass(() -> "Zombie glass scene", sharpView, OptionalInt.empty())) {
            pass.setPipeline(Pipelines.BLUR_DOWN);
            pass.setUniform("BlurData", sharpUniform.slice(0L, 16));
            pass.bindTexture("InSampler", source, sampler);
            pass.draw(0, 3);
        }
        sharpReady = true;
        return sharpView;
    }

    private void pass(CommandEncoder encoder, com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                      GpuTextureView input, GpuTextureView output, GpuSampler sampler, int slot) {
        try (RenderPass pass = encoder.createRenderPass(() -> "Zombie blur", output, OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.setUniform("BlurData", uniforms.slice((long) slot * stride, 16));
            pass.bindTexture("InSampler", input, sampler);
            pass.draw(0, 3);
        }
    }

    private void writeUniforms(int endLevel) {
        int passes = LEVELS * 2;
        stride = Math.max(16, RenderSystem.getDevice().getUniformOffsetAlignment());
        int total = stride * passes;
        if (uniformStaging == null || uniformStagingSize < total) {
            if (uniformStaging != null) {
                MemoryUtil.memFree(uniformStaging);
            }
            uniformStaging = MemoryUtil.memAlloc(total);
            uniformStagingSize = total;
        }
        ByteBuffer data = uniformStaging;
        data.clear();
        int slot = 0;
        float srcW = width;
        float srcH = height;
        for (int i = 1; i <= levels; i++) {
            // the first pass reads the full frame: tight taps so no pixel of it is skipped
            put(data, slot++, 0.5f / srcW, 0.5f / srcH, i == 1 ? 1f : offset);
            srcW = textures[i].getWidth(0);
            srcH = textures[i].getHeight(0);
        }
        for (int i = levels - 1; i >= endLevel; i--) {
            // the last pass only lifts the result to full resolution: tight taps, nothing to alias
            put(data, slot++, 0.5f / textures[i + 1].getWidth(0), 0.5f / textures[i + 1].getHeight(0), i == 0 ? 1f : offset);
        }
        data.position(0);
        data.limit(total);
        // a fresh buffer per blur: the HUD and the screens both blur in one frame
        uniforms = UNIFORMS.upload(data);
    }

    private void put(ByteBuffer data, int slot, float hx, float hy, float o) {
        int base = slot * stride;
        data.putFloat(base, hx);
        data.putFloat(base + 4, hy);
        data.putFloat(base + 8, o);
    }

    private void resize(int w, int h) {
        if (w == width && h == height && textures[0] != null) {
            return;
        }
        close();
        width = w;
        height = h;
        GpuDevice device = RenderSystem.getDevice();
        for (int i = 0; i <= LEVELS; i++) {
            int lw = Math.max(1, w >> i);
            int lh = Math.max(1, h >> i);
            int level = i;
            textures[i] = device.createTexture(() -> "Zombie blur " + level,
                    GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT,
                    TextureFormat.RGBA8, lw, lh, 1, 1);
            views[i] = device.createTextureView(textures[i]);
        }
        sharpTexture = device.createTexture(() -> "Zombie glass scene",
                GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT,
                TextureFormat.RGBA8, Math.max(1, w), Math.max(1, h), 1, 1);
        sharpView = device.createTextureView(sharpTexture);
    }

    public void close() {
        lastBlurView = null;
        lastBlurStrength = -1f;
        blurSkipCount = 0;
        sharpReady = false;
        sharpSkipCount = 0;
        if (sharpView != null) {
            sharpView.close();
            sharpView = null;
        }
        if (sharpTexture != null) {
            sharpTexture.close();
            sharpTexture = null;
        }
        for (int i = 0; i <= LEVELS; i++) {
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
