package net.minecraft.client.render;

import com.google.common.base.Suppliers;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;

public final class RenderSetup {
	private static int DEFAULT_EXPECTED_BUFFER_SIZE;
	public RenderPipeline pipeline;
	public Map<String, RenderSetup.TextureSpec> textures;
	public TextureTransform textureTransform;
	public OutputTarget outputTarget;
	public RenderSetup.OutlineMode outlineMode;
	public boolean useLightmap;
	public boolean useOverlay;
	public boolean hasCrumbling;
	public boolean translucent;
	public int expectedBufferSize;
	public LayeringTransform layeringTransform;
	public RenderSetup(RenderPipeline pipeline, Map<String, RenderSetup.TextureSpec> textures, boolean useLightmap, boolean useOverlay, LayeringTransform layeringTransform, OutputTarget outputTarget, TextureTransform textureTransform, RenderSetup.OutlineMode outlineMode, boolean hasCrumbling, boolean translucent, int expectedBufferSize) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static RenderSetup.Builder builder(RenderPipeline renderPipeline) { throw new UnsupportedOperationException(); }
	public Map<String, RenderSetup.Texture> resolveTextures() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private RenderPipeline pipeline;
		private boolean useLightmap;
		private boolean useOverlay;
		private LayeringTransform layeringTransform;
		private OutputTarget outputTarget;
		private TextureTransform textureTransform;
		private boolean hasCrumbling;
		private boolean translucent;
		private int expectedBufferSize;
		private RenderSetup.OutlineMode outlineMode;
		private Map<String, RenderSetup.TextureSpec> textures;
		public Builder(RenderPipeline pipeline) { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder texture(String name, Identifier id) { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder texture(String name, Identifier id, Supplier<GpuSampler> samplerSupplier) { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder useLightmap() { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder useOverlay() { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder crumbling() { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder translucent() { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder expectedBufferSize(int expectedBufferSize) { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder layeringTransform(LayeringTransform layeringTransform) { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder outputTarget(OutputTarget outputTarget) { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder textureTransform(TextureTransform textureTransform) { throw new UnsupportedOperationException(); }
		public RenderSetup.Builder outlineMode(RenderSetup.OutlineMode outlineMode) { throw new UnsupportedOperationException(); }
		public RenderSetup build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public enum OutlineMode {
		NONE, IS_OUTLINE, AFFECTS_OUTLINE;
		OutlineMode() {}
		private String name;
		OutlineMode(String name) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public record Texture(GpuTextureView textureView, GpuSampler sampler) {
	}
	record TextureSpec(Identifier location, Supplier< GpuSampler> sampler) {
	}
	public RenderSetup() {}
}
