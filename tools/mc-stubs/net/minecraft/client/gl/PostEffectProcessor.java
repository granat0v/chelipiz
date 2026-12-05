package net.minecraft.client.gl;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.Handle;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PostEffectProcessor implements AutoCloseable {
	public static Identifier MAIN;
	private List<PostEffectPass> passes;
	private Map<Identifier, PostEffectPipeline.Targets> internalTargets;
	private Set<Identifier> externalTargets;
	private Map<Identifier, Framebuffer> framebuffers;
	private ProjectionMatrix2 projectionMatrix;
	public PostEffectProcessor(List<PostEffectPass> passes, Map<Identifier, PostEffectPipeline.Targets> internalTargets, Set<Identifier> externalTargets, ProjectionMatrix2 projectionMatrix) { throw new UnsupportedOperationException(); }
	public static PostEffectProcessor parseEffect(PostEffectPipeline pipeline, TextureManager textureManager, Set<Identifier> availableExternalTargets, Identifier id, ProjectionMatrix2 projectionMatrix) throws ShaderLoader.LoadException { throw new UnsupportedOperationException(); }
	private static PostEffectPass parsePass(TextureManager textureManager, PostEffectPipeline.Pass pass, Identifier id) throws ShaderLoader.LoadException { throw new UnsupportedOperationException(); }
	public void render(FrameGraphBuilder builder, int textureWidth, int textureHeight, PostEffectProcessor.FramebufferSet framebufferSet) { throw new UnsupportedOperationException(); }
	public void render(Framebuffer framebuffer, ObjectAllocator objectAllocator) { throw new UnsupportedOperationException(); }
	private Framebuffer createFramebuffer(Identifier id, SimpleFramebufferFactory factory) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public interface FramebufferSet {
		static PostEffectProcessor.FramebufferSet singleton(Identifier targetId, Handle<Framebuffer> initialFramebuffer) { throw new UnsupportedOperationException(); }
		void set(Identifier id, Handle<Framebuffer> framebuffer);
		Handle<Framebuffer> get(Identifier id);
		default Handle<Framebuffer> getOrThrow(Identifier id) { throw new UnsupportedOperationException(); }
	}
	public PostEffectProcessor() {}
}
