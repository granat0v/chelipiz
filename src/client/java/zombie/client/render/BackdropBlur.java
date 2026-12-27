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
 * Two isolated texture slots are kept per render stage ({@link Stage#UNDER_GUI} for world-behind-HUD and
 * {@link Stage#OVER_GUI} for world+HUD-behind-menus) so HUD and ClickGui never cross-contaminate or alternate
 * stale frames. Reuse only happens inside the exact same {@code frameId} and stage (e.g. multiple flushes inside
 * one ClickGui frame); GPU load scaling adjusts the Kawase depth/final upsample instead of skipping frames, so
 * glass surfaces never strobe or flicker.
 */
public final class BackdropBlur {
    public enum Stage {
        UNDER_GUI,
        OVER_GUI
    }

    private static final int LEVELS = 6;
    private static final float MIN_RADIUS = 2.5f;
    private static final float MAX_RADIUS = 40f;
    private static final zombie.client.render.gl.BufferRing UNIFORMS =
            new zombie.client.render.gl.BufferRing("Zombie blur uniforms", GpuBuffer.USAGE_UNIFORM, 32);

    private final Slot underSlot = new Slot("under");
    private final Slot overSlot = new Slot("over");
    private Stage activeStage = Stage.UNDER_GUI;
    private long activeFrameId = -1L;

    private GpuBuffer uniforms;
    private int stride;
    private int levels = LEVELS;
    private float offset = 2.4f;
    private ByteBuffer uniformStaging;
    private int uniformStagingSize;
    private GpuTexture fallback;
    private GpuTextureView fallbackView;

    private static final class Slot {
        final String tag;
        final GpuTexture[] textures = new GpuTexture[LEVELS + 1];
        final GpuTextureView[] views = new GpuTextureView[LEVELS + 1];
        GpuTexture sharpTexture;
        GpuTextureView sharpView;
        int width = -1;
        int height = -1;
        GpuTextureView lastBlurView;
        long lastBlurFrame = -1L;
        float lastBlurStrength = -1f;
        int lastBlurShift = -1;
        long lastSharpFrame = -1L;

        Slot(String tag) {
            this.tag = tag;
        }

        void resize(int w, int h) {
            if (w == width && h == height && textures[0] != null && sharpTexture != null) {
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
                textures[i] = device.createTexture(() -> "Zombie blur " + tag + " " + level,
                        GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT,
                        TextureFormat.RGBA8, lw, lh, 1, 1);
                views[i] = device.createTextureView(textures[i]);
            }
            sharpTexture = device.createTexture(() -> "Zombie glass scene " + tag,
                    GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT,
                    TextureFormat.RGBA8, Math.max(1, w), Math.max(1, h), 1, 1);
            sharpView = device.createTextureView(sharpTexture);
        }

        void close() {
            lastBlurView = null;
            lastBlurFrame = -1L;
            lastBlurStrength = -1f;
            lastBlurShift = -1;
            lastSharpFrame = -1L;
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
            width = -1;
            height = -1;
        }
    }

    /** Declares which frame and stage the next {@link #apply}/{@link #captureSharp} calls belong to. */
    public void beginStage(long frameId, Stage stage) {
        this.activeFrameId = frameId;
        this.activeStage = stage != null ? stage : Stage.UNDER_GUI;
    }

    private Slot slot() {
        return activeStage == Stage.OVER_GUI ? overSlot : underSlot;
    }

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
     * Reuses only within the exact same {@code (frameId, stage)} — never across frames.
     */
    public GpuTextureView apply(GpuTextureView source, int frameWidth, int frameHeight, float strength) {
        if (strength <= 0.01f) {
            return source;
        }
        Slot s = slot();
        s.resize(frameWidth, frameHeight);
        int qualityShift = zombie.client.module.impl.Optimazer.blurQualityShift();
        if (s.lastBlurFrame == activeFrameId && s.lastBlurView != null
                && s.lastBlurShift == qualityShift
                && Math.abs(strength - s.lastBlurStrength) < 0.03f) {
            return s.lastBlurView;
        }

        float k = Math.max(0f, Math.min(2f, strength));
        float radius = MIN_RADIUS * (float) Math.pow(MAX_RADIUS / MIN_RADIUS, Math.min(1f, k));
        if (k > 1f) {
            radius *= 1f + (k - 1f) * 1.4f;
        }
        levels = Math.max(1, Math.min(LEVELS - qualityShift, (int) Math.floor(Math.log(radius) / Math.log(2))));
        offset = Math.max(1f, Math.min(2f, radius / (1 << levels) * (levels > 2 ? 1f + 0.5f / (levels - 1) : 1f)));
        int endLevel = (levels >= 3 || qualityShift > 0) ? Math.min(levels - 1, Math.max(1, qualityShift)) : 0;
        if (levels == 1) {
            endLevel = 0;
        }

        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        writeUniforms(s, endLevel);

        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        int slotIdx = 0;
        GpuTextureView input = source;
        for (int i = 1; i <= levels; i++) {
            pass(encoder, Pipelines.BLUR_DOWN, input, s.views[i], sampler, slotIdx++);
            input = s.views[i];
        }
        for (int i = levels - 1; i >= endLevel; i--) {
            pass(encoder, Pipelines.BLUR_UP, input, s.views[i], sampler, slotIdx++);
            input = s.views[i];
        }
        s.lastBlurView = s.views[endLevel];
        s.lastBlurFrame = activeFrameId;
        s.lastBlurStrength = strength;
        s.lastBlurShift = qualityShift;
        return s.lastBlurView;
    }

    /**
     * Captures a nearly crisp full-resolution copy of {@code source} for Liquid Glass refraction.
     * Reuses only within the exact same {@code (frameId, stage)} so refraction never trails or strobes.
     */
    public GpuTextureView captureSharp(GpuTextureView source, int frameWidth, int frameHeight) {
        Slot s = slot();
        s.resize(frameWidth, frameHeight);
        if (s.lastSharpFrame == activeFrameId && s.sharpView != null) {
            return s.sharpView;
        }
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
        put(data, 0, 0.5f / s.width, 0.5f / s.height, 0.35f);
        data.position(0);
        data.limit(stride);
        GpuBuffer sharpUniform = UNIFORMS.upload(data);
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        try (RenderPass pass = encoder.createRenderPass(() -> "Zombie glass scene", s.sharpView, OptionalInt.empty())) {
            pass.setPipeline(Pipelines.BLUR_DOWN);
            pass.setUniform("BlurData", sharpUniform.slice(0L, 16));
            pass.bindTexture("InSampler", source, sampler);
            pass.draw(0, 3);
        }
        s.lastSharpFrame = activeFrameId;
        return s.sharpView;
    }

    private void pass(CommandEncoder encoder, com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                      GpuTextureView input, GpuTextureView output, GpuSampler sampler, int slotIdx) {
        try (RenderPass pass = encoder.createRenderPass(() -> "Zombie blur", output, OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            pass.setUniform("BlurData", uniforms.slice((long) slotIdx * stride, 16));
            pass.bindTexture("InSampler", input, sampler);
            pass.draw(0, 3);
        }
    }

    private void writeUniforms(Slot s, int endLevel) {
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
        int slotIdx = 0;
        float srcW = s.width;
        float srcH = s.height;
        for (int i = 1; i <= levels; i++) {
            put(data, slotIdx++, 0.5f / srcW, 0.5f / srcH, i == 1 ? 1f : offset);
            srcW = s.textures[i].getWidth(0);
            srcH = s.textures[i].getHeight(0);
        }
        for (int i = levels - 1; i >= endLevel; i--) {
            put(data, slotIdx++, 0.5f / s.textures[i + 1].getWidth(0), 0.5f / s.textures[i + 1].getHeight(0),
                    i == 0 ? 1f : offset);
        }
        data.position(0);
        data.limit(total);
        uniforms = UNIFORMS.upload(data);
    }

    private void put(ByteBuffer data, int slotIdx, float hx, float hy, float o) {
        int base = slotIdx * stride;
        data.putFloat(base, hx);
        data.putFloat(base + 4, hy);
        data.putFloat(base + 8, o);
    }

    public void close() {
        underSlot.close();
        overSlot.close();
    }
}
