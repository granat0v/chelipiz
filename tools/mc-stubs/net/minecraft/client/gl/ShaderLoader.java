package net.minecraft.client.gl;

import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.profiler.Profiler;
import org.apache.commons.io.IOUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class ShaderLoader extends SinglePreparationResourceReloader<ShaderLoader.Definitions> implements AutoCloseable {
	static Logger LOGGER;
	public static int MAX_SHADER_SOURCE_LENGTH;
	public static String SHADERS_PATH;
	private static String INCLUDE_PATH;
	private static ResourceFinder POST_EFFECT_FINDER;
	public TextureManager textureManager;
	private Consumer<Exception> onError;
	private ShaderLoader.Cache cache;
	public ProjectionMatrix2 projectionMatrix;
	public ShaderLoader(TextureManager textureManager, Consumer<Exception> onError) { throw new UnsupportedOperationException(); }
	protected ShaderLoader.Definitions prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	private static void loadShaderSource(Identifier id, Resource resource, ShaderType type, Map<Identifier, Resource> allResources, ImmutableMap.Builder<ShaderLoader.ShaderSourceKey, String> builder) { throw new UnsupportedOperationException(); }
	private static GlImportProcessor createImportProcessor(Map<Identifier, Resource> allResources, Identifier id) { throw new UnsupportedOperationException(); }
	private static void loadPostEffect(Identifier id, Resource resource, ImmutableMap.Builder<Identifier, PostEffectPipeline> builder) { throw new UnsupportedOperationException(); }
	private static boolean isShaderSource(Identifier id) { throw new UnsupportedOperationException(); }
	protected void apply(ShaderLoader.Definitions definitions, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	private void handleError(Exception exception) { throw new UnsupportedOperationException(); }
	public PostEffectProcessor loadPostEffect(Identifier id, Set<Identifier> availableExternalTargets) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public String getSource(Identifier id, ShaderType type) { throw new UnsupportedOperationException(); }
	class Cache implements AutoCloseable {
		private ShaderLoader.Definitions definitions;
		public Map<Identifier, Optional<PostEffectProcessor>> postEffectProcessors;
		public boolean errorHandled;
		public Cache(ShaderLoader.Definitions definitions) { throw new UnsupportedOperationException(); }
		public PostEffectProcessor getOrLoadProcessor(Identifier id, Set<Identifier> availableExternalTargets) throws ShaderLoader.LoadException { throw new UnsupportedOperationException(); }
		private PostEffectProcessor loadProcessor(Identifier id, Set<Identifier> availableExternalTargets) throws ShaderLoader.LoadException { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public String getSource(Identifier id, ShaderType type) { throw new UnsupportedOperationException(); }
		public Cache() {}
	}
	public record Definitions(Map<ShaderLoader.ShaderSourceKey, String> shaderSources, Map<Identifier, PostEffectPipeline> postChains) {
		public static ShaderLoader.Definitions EMPTY;
	}
	public static class LoadException extends Exception {
		public LoadException(String message) { throw new UnsupportedOperationException(); }
		public LoadException() {}
	}
	record ShaderSourceKey(Identifier id, ShaderType type) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public ShaderLoader() {}
}
