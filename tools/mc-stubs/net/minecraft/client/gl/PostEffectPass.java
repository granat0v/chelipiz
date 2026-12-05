package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.FramePass;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.Handle;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class PostEffectPass implements AutoCloseable {
	private static int VEC2_STD140_SIZE;
	private String id;
	private RenderPipeline pipeline;
	private Identifier outputTargetId;
	private Map<String, GpuBuffer> uniformBuffers;
	private MappableRingBuffer samplerInfoBuffer;
	private List<PostEffectPass.Sampler> samplers;
	public PostEffectPass(RenderPipeline pipeline, Identifier outputTargetId, Map<String, List<UniformValue>> uniforms, List<PostEffectPass.Sampler> samplers) { throw new UnsupportedOperationException(); }
	public void render(FrameGraphBuilder builder, Map<Identifier, Handle<Framebuffer>> handles, GpuBufferSlice slice) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public interface Sampler {
		void preRender(FramePass pass, Map<Identifier, Handle<Framebuffer>> internalTargets);
		default void postRender(Map<Identifier, Handle<Framebuffer>> internalTargets) { throw new UnsupportedOperationException(); }
		GpuTextureView getTexture(Map<Identifier, Handle<Framebuffer>> internalTargets);
		String samplerName();
		boolean bilinear();
	}
	record Target(String samplerName, GpuTextureView view, GpuSampler sampler) {
	}
	public record TargetSampler(String samplerName, Identifier targetId, boolean depthBuffer, boolean bilinear) implements PostEffectPass.Sampler {
		private Handle<Framebuffer> getTarget(Map<Identifier, Handle<Framebuffer>> internalTargets) { throw new UnsupportedOperationException(); }
		public void preRender(FramePass pass, Map<Identifier, Handle<Framebuffer>> internalTargets) { throw new UnsupportedOperationException(); }
		public GpuTextureView getTexture(Map<Identifier, Handle<Framebuffer>> internalTargets) { throw new UnsupportedOperationException(); }
	}
	public record TextureSampler(String samplerName, AbstractTexture texture, int width, int height, boolean bilinear) implements PostEffectPass.Sampler {
		public void preRender(FramePass pass, Map<Identifier, Handle<Framebuffer>> internalTargets) { throw new UnsupportedOperationException(); }
		public GpuTextureView getTexture(Map<Identifier, Handle<Framebuffer>> internalTargets) { throw new UnsupportedOperationException(); }
	}
	public PostEffectPass() {}
}
