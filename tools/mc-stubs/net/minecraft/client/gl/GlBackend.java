package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.textures.*;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.GlTextureView;
import net.minecraft.client.util.TextureAllocationException;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLCapabilities;
import org.slf4j.Logger;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.function.Supplier;

public class GlBackend implements GpuDevice {
	private static Logger LOGGER;
	private static int GL_UNIFORM_BUFFER_OFFSET_ALIGNMENT;
	private static int GL_TEXTURE_CUBE_MAP;
	private static int GL_TEXTURE_2D;
	private static int GL_TEXTURE_MAX_LEVEL;
	private static int GL_TEXTURE_BASE_LEVEL;
	private static int GL_TEXTURE_MIN_LOD;
	private static int GL_TEXTURE_MAX_LOD;
	private static int GL_TEXTURE_COMPARE_MODE;
	private static int GL_MAX_TEXTURE_SIZE;
	private static int GL_PROXY_TEXTURE_2D;
	private static int GL_RGBA8;
	private static int GL_UNSIGNED_BYTE;
	private static int GL_TEXTURE_WIDTH;
	private static int GL_VERTEX_SHADER;
	private static int GL_COMPILE_STATUS;
	private static int GL_MAX_SHADER_LOG;
	private static int GL_RENDERER;
	private static int GL_VERSION;
	private static int GL_VENDOR;
	private static int GL_OUT_OF_MEMORY;
	private static int GL_POINT_SPRITE;
	private static int GL_VERTEX_PROGRAM_POINT_SIZE;
	private static int GL_MAX_ANISOTROPY;
	protected static boolean allowGlArbVABinding;
	protected static boolean allowGlKhrDebug;
	protected static boolean allowExtDebugLabel;
	protected static boolean allowGlArbDebugOutput;
	protected static boolean allowGlArbDirectAccess;
	protected static boolean allowGlBufferStorage;
	private CommandEncoder commandEncoder;
	private GlDebug glDebug;
	private DebugLabelManager debugLabelManager;
	private int maxTextureSize;
	private BufferManager bufferManager;
	private ShaderSourceGetter defaultShaderSourceGetter;
	private Map<RenderPipeline, CompiledShaderPipeline> pipelineCompileCache;
	private Map<ShaderKey, CompiledShader> shaderCompileCache;
	private VertexBufferManager vertexBufferManager;
	private GpuBufferManager gpuBufferManager;
	private Set<String> usedGlCapabilities;
	private int uniformOffsetAlignment;
	private int maxSupportedAnisotropy;
	public GlBackend(long contextId, int debugVerbosity, boolean sync, ShaderSourceGetter defaultShaderSourceGetter, boolean renderDebugLabels) { throw new UnsupportedOperationException(); }
	public DebugLabelManager getDebugLabelManager() { throw new UnsupportedOperationException(); }
	public CommandEncoder createCommandEncoder() { throw new UnsupportedOperationException(); }
	public int getMaxSupportedAnisotropy() { throw new UnsupportedOperationException(); }
	public GpuSampler createSampler(AddressMode addressModeU, AddressMode addressModeV, FilterMode minFilter, FilterMode magFilter, int maxAnisotropy, OptionalDouble lodBias) { throw new UnsupportedOperationException(); }
	public GpuTexture createTexture(Supplier<String> labelSupplier, int usage, TextureFormat format, int width, int height, int depthOrLayers, int mipLevels) { throw new UnsupportedOperationException(); }
	public GpuTexture createTexture(String label, int usage, TextureFormat format, int width, int height, int depthOrLayers, int mipLevels) { throw new UnsupportedOperationException(); }
	public GpuTextureView createTextureView(GpuTexture texture) { throw new UnsupportedOperationException(); }
	public GpuTextureView createTextureView(GpuTexture texture, int baseMip, int mipCount) { throw new UnsupportedOperationException(); }
	public GpuBuffer createBuffer(Supplier<String> labelSupplier, int usage, long size) { throw new UnsupportedOperationException(); }
	public GpuBuffer createBuffer(Supplier<String> labelSupplier, int usage, ByteBuffer data) { throw new UnsupportedOperationException(); }
	public String getImplementationInformation() { throw new UnsupportedOperationException(); }
	public List<String> getLastDebugMessages() { throw new UnsupportedOperationException(); }
	public boolean isDebuggingEnabled() { throw new UnsupportedOperationException(); }
	public String getRenderer() { throw new UnsupportedOperationException(); }
	public String getVendor() { throw new UnsupportedOperationException(); }
	public String getBackendName() { throw new UnsupportedOperationException(); }
	public String getVersion() { throw new UnsupportedOperationException(); }
	public int getMaxTextureSize() { throw new UnsupportedOperationException(); }
	public int getUniformOffsetAlignment() { throw new UnsupportedOperationException(); }
	public void clearPipelineCache() { throw new UnsupportedOperationException(); }
	public List<String> getEnabledExtensions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public BufferManager getBufferManager() { throw new UnsupportedOperationException(); }
	public VertexBufferManager getVertexBufferManager() { throw new UnsupportedOperationException(); }
	public GpuBufferManager getGpuBufferManager() { throw new UnsupportedOperationException(); }
	protected CompiledShaderPipeline compilePipelineCached(RenderPipeline pipeline) { throw new UnsupportedOperationException(); }
	protected CompiledShader compileShader(Identifier id, ShaderType type, Defines defines, ShaderSourceGetter sourceGetter) { throw new UnsupportedOperationException(); }
	public CompiledShaderPipeline precompilePipeline(RenderPipeline renderPipeline, ShaderSourceGetter shaderSourceGetter) { throw new UnsupportedOperationException(); }
	private CompiledShader compileShader(ShaderKey key, ShaderSourceGetter sourceGetter) { throw new UnsupportedOperationException(); }
	private ShaderProgram compileProgram(RenderPipeline pipeline, ShaderSourceGetter sourceGetter) { throw new UnsupportedOperationException(); }
	private CompiledShaderPipeline compileRenderPipeline(RenderPipeline pipeline, ShaderSourceGetter sourceGetter) { throw new UnsupportedOperationException(); }
	private static int determineMaxTextureSize() { throw new UnsupportedOperationException(); }
	private static void applyAmdCleanupHack() { throw new UnsupportedOperationException(); }
	record ShaderKey(Identifier id, ShaderType type, Defines defines) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public GlBackend() {}
}
