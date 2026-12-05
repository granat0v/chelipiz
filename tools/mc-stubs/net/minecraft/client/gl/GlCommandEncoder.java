package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.GlTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.*;
import org.slf4j.Logger;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Map.Entry;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class GlCommandEncoder implements CommandEncoder {
	private static Logger LOGGER;
	private static int GL_FRAMEBUFFER;
	private static int GL_READ_FRAMEBUFFER;
	private static int GL_COLOR_ATTACHMENT0;
	private static int GL_DEPTH_ATTACHMENT;
	private static int GL_TEXTURE_2D;
	private static int GL_TEXTURE_CUBE_MAP;
	private static int GL_TEXTURE_BUFFER;
	private static int GL_UNIFORM_BUFFER;
	private static int GL_PIXEL_PACK_BUFFER;
	private static int GL_UNSIGNED_BYTE;
	private static int GL_NEAREST;
	private static int GL_TEXTURE_BASE_LEVEL;
	private static int GL_TEXTURE_MAX_LEVEL;
	private static int GL_TEXTURE_UNIT_0;
	private static int GL_UNPACK_ROW_LENGTH;
	private static int GL_UNPACK_SKIP_PIXELS;
	private static int GL_UNPACK_SKIP_ROWS;
	private static int GL_UNPACK_ALIGNMENT;
	private static int GL_PACK_ROW_LENGTH;
	private static int GL_COLOR_BUFFER_BIT;
	private static int GL_DEPTH_BUFFER_BIT;
	private static int GL_COLOR_AND_DEPTH_BUFFER_BIT;
	private static int GL_TIME_ELAPSED;
	private static int GL_FRONT_AND_BACK;
	private static int GL_OR_REVERSE;
	private GlBackend backend;
	private int temporaryFb1;
	private int temporaryFb2;
	private RenderPipeline currentPipeline;
	private boolean renderPassOpen;
	private ShaderProgram currentProgram;
	private GlTimerQuery timerQuery;
	public GlCommandEncoder(GlBackend backend) { throw new UnsupportedOperationException(); }
	public RenderPass createRenderPass(Supplier<String> labelSupplier, GpuTextureView colorTexture, OptionalInt clearColor) { throw new UnsupportedOperationException(); }
	public RenderPass createRenderPass(Supplier<String> labelSupplier, GpuTextureView colorTexture, OptionalInt clearColor, GpuTextureView depthTexture, OptionalDouble clearDepth) { throw new UnsupportedOperationException(); }
	public void clearColorTexture(GpuTexture texture, int color) { throw new UnsupportedOperationException(); }
	public void clearColorAndDepthTextures(GpuTexture colorTexture, int color, GpuTexture depthTexture, double depth) { throw new UnsupportedOperationException(); }
	public void clearColorAndDepthTextures(GpuTexture colorTexture, int color, GpuTexture depthTexture, double depth, int regionX, int regionY, int regionWidth, int regionHeight) { throw new UnsupportedOperationException(); }
	public void clearDepthTexture(GpuTexture texture, double depth) { throw new UnsupportedOperationException(); }
	public void writeToBuffer(GpuBufferSlice slice, ByteBuffer data) { throw new UnsupportedOperationException(); }
	public GpuBuffer.MappedView mapBuffer(GpuBuffer buffer, boolean read, boolean write) { throw new UnsupportedOperationException(); }
	public GpuBuffer.MappedView mapBuffer(GpuBufferSlice slice, boolean read, boolean write) { throw new UnsupportedOperationException(); }
	public void copyToBuffer(GpuBufferSlice source, GpuBufferSlice destination) { throw new UnsupportedOperationException(); }
	public void writeToTexture(GpuTexture texture, NativeImage image) { throw new UnsupportedOperationException(); }
	public void writeToTexture(GpuTexture texture, NativeImage image, int mipLevel, int layer, int destX, int destY, int width, int height, int srcX, int srcY) { throw new UnsupportedOperationException(); }
	public void writeToTexture(GpuTexture texture, ByteBuffer data, NativeImage.Format format, int mipLevel, int layer, int destX, int destY, int width, int height) { throw new UnsupportedOperationException(); }
	public void copyTextureToBuffer(GpuTexture texture, GpuBuffer buffer, long bufferOffset, Runnable callback, int mipLevel) { throw new UnsupportedOperationException(); }
	public void copyTextureToBuffer(GpuTexture texture, GpuBuffer buffer, long bufferOffset, Runnable callback, int mipLevel, int srcX, int srcY, int width, int height) { throw new UnsupportedOperationException(); }
	public void copyTextureToTexture(GpuTexture source, GpuTexture destination, int mipLevel, int destX, int destY, int srcX, int srcY, int width, int height) { throw new UnsupportedOperationException(); }
	public void presentTexture(GpuTextureView textureView) { throw new UnsupportedOperationException(); }
	public GpuFence createFence() { throw new UnsupportedOperationException(); }
	protected <T>void drawObjectsWithRenderPass(RenderPassImpl pass, Collection<RenderPass.RenderObject<T>> objects, GpuBuffer indexBuffer, VertexFormat.IndexType indexType, Collection<String> validationSkippedUniforms, T object) { throw new UnsupportedOperationException(); }
	protected void drawBoundObjectWithRenderPass(RenderPassImpl pass, int baseVertex, int firstIndex, int count, VertexFormat.IndexType indexType, int instanceCount) { throw new UnsupportedOperationException(); }
	private void drawObjectWithRenderPass(RenderPassImpl pass, int baseVertex, int firstIndex, int count, VertexFormat.IndexType indexType, CompiledShaderPipeline pipeline, int instanceCount) { throw new UnsupportedOperationException(); }
	private boolean setupRenderPass(RenderPassImpl pass, Collection<String> validationSkippedUniforms) { throw new UnsupportedOperationException(); }
	private void setPipelineAndApplyState(RenderPipeline pipeline) { throw new UnsupportedOperationException(); }
	public void closePass() { throw new UnsupportedOperationException(); }
	protected GlBackend getBackend() { throw new UnsupportedOperationException(); }
	public GpuQuery timerQueryBegin() { throw new UnsupportedOperationException(); }
	public void timerQueryEnd(GpuQuery query) { throw new UnsupportedOperationException(); }
	private void validateRegion(GpuTexture texture, int regionX, int regionY, int regionWidth, int regionHeight) { throw new UnsupportedOperationException(); }
	private void validateColorAttachment(GpuTexture texture) { throw new UnsupportedOperationException(); }
	private void validateDepthAttachment(GpuTexture texture) { throw new UnsupportedOperationException(); }
	public GlCommandEncoder() {}
}
