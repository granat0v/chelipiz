package net.minecraft.client.texture;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.resource.metadata.AnimationFrameResourceMetadata;
import net.minecraft.client.resource.metadata.AnimationResourceMetadata;
import net.minecraft.client.resource.metadata.TextureResourceMetadata;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.stream.IntStream;

public class SpriteContents implements TextureStitcher.Stitchable, AutoCloseable {
	private static Logger LOGGER;
	public static int SPRITE_INFO_SIZE;
	public Identifier id;
	public int width;
	public int height;
	private NativeImage image;
	public NativeImage[] mipmapLevelsImages;
	private Animation animation;
	private List<ResourceMetadataSerializer.Value<?>> additionalMetadata;
	private MipmapStrategy strategy;
	private float cutoffBias;
	public SpriteContents(Identifier id, SpriteDimensions dimensions, NativeImage image) { throw new UnsupportedOperationException(); }
	public SpriteContents(Identifier id, SpriteDimensions dimensions, NativeImage image, Optional<AnimationResourceMetadata> animationResourceMetadata, List<ResourceMetadataSerializer.Value<?>> additionalMetadata, Optional<TextureResourceMetadata> metadata) { throw new UnsupportedOperationException(); }
	public void generateMipmaps(int mipmapLevels) { throw new UnsupportedOperationException(); }
	private int getFrameCount() { throw new UnsupportedOperationException(); }
	public boolean isAnimated() { throw new UnsupportedOperationException(); }
	private Animation createAnimation(SpriteDimensions dimensions, int imageWidth, int imageHeight, AnimationResourceMetadata metadata) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public IntStream getDistinctFrameCount() { throw new UnsupportedOperationException(); }
	public Animator createAnimator(GpuBufferSlice bufferSlice, int animationInfoSize) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> getAdditionalMetadataValue(ResourceMetadataSerializer<T> serializer) { throw new UnsupportedOperationException(); }
	public boolean isPixelTransparent(int frame, int x, int y) { throw new UnsupportedOperationException(); }
	public void upload(GpuTexture texture, int mipmap) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	class Animation {
		public List<AnimationFrame> frames;
		private int frameCount;
		public boolean interpolated;
		public Animation(List<AnimationFrame> frames, int frameCount, boolean interpolated) { throw new UnsupportedOperationException(); }
		int getFrameX(int frame) { throw new UnsupportedOperationException(); }
		int getFrameY(int frame) { throw new UnsupportedOperationException(); }
		public IntStream getDistinctFrameCount() { throw new UnsupportedOperationException(); }
		public Animator createAnimator(GpuBufferSlice bufferSlice, int animationInfoSize) { throw new UnsupportedOperationException(); }
		public Animation() {}
	}
	record AnimationFrame(int index, int time) {
	}
	public class Animator implements AutoCloseable {
		private int frame;
		private int elapsedTimeInFrame;
		private Animation animation;
		private Int2ObjectMap<GpuTextureView> textureViewsByFrame;
		private GpuBufferSlice[] animationInfosByFrame;
		private boolean changedFrame;
		public Animator(Animation animation, Int2ObjectMap<GpuTextureView> textureViewsByFrame, GpuBufferSlice[] bufferSlices) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public GpuBufferSlice getBufferSlice(int level) { throw new UnsupportedOperationException(); }
		public boolean isDirty() { throw new UnsupportedOperationException(); }
		public void upload(RenderPass renderPass, GpuBufferSlice bufferSlice) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public Animator() {}
	}
	public SpriteContents() {}
}
