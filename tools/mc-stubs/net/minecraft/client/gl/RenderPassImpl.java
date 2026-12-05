package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.texture.GlTextureView;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

public class RenderPassImpl implements RenderPass {
	protected static int INITIAL_PASS_INDEX;
	public static boolean IS_DEVELOPMENT;
	private GlCommandEncoder resourceManager;
	private boolean hasDepth;
	private boolean closed;
	protected CompiledShaderPipeline pipeline;
	protected GpuBuffer[] vertexBuffers;
	protected GpuBuffer indexBuffer;
	protected VertexFormat.IndexType indexType;
	private ScissorState scissorState;
	protected HashMap<String, GpuBufferSlice> simpleUniforms;
	protected HashMap<String, RenderPassImpl.SamplerUniform> samplerUniforms;
	protected Set<String> setSimpleUniforms;
	protected int debugGroupPushCount;
	public RenderPassImpl(GlCommandEncoder resourceManager, boolean hasDepth) { throw new UnsupportedOperationException(); }
	public boolean hasDepth() { throw new UnsupportedOperationException(); }
	public void pushDebugGroup(Supplier<String> supplier) { throw new UnsupportedOperationException(); }
	public void popDebugGroup() { throw new UnsupportedOperationException(); }
	public void setPipeline(RenderPipeline renderPipeline) { throw new UnsupportedOperationException(); }
	public void bindTexture(String name, GpuTextureView textureView, GpuSampler sampler) { throw new UnsupportedOperationException(); }
	public void setUniform(String name, GpuBuffer buffer) { throw new UnsupportedOperationException(); }
	public void setUniform(String name, GpuBufferSlice bufferSlice) { throw new UnsupportedOperationException(); }
	public void enableScissor(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public void disableScissor() { throw new UnsupportedOperationException(); }
	public boolean isScissorEnabled() { throw new UnsupportedOperationException(); }
	public int getScissorX() { throw new UnsupportedOperationException(); }
	public int getScissorY() { throw new UnsupportedOperationException(); }
	public int getScissorWidth() { throw new UnsupportedOperationException(); }
	public int getScissorHeight() { throw new UnsupportedOperationException(); }
	public void setVertexBuffer(int slot, GpuBuffer buffer) { throw new UnsupportedOperationException(); }
	public void setIndexBuffer(GpuBuffer buffer, VertexFormat.IndexType type) { throw new UnsupportedOperationException(); }
	public void drawIndexed(int firstIndex, int baseVertex, int indexCount, int instanceCount) { throw new UnsupportedOperationException(); }
	public <T>void drawMultipleIndexed(Collection<RenderPass.RenderObject<T>> objects, GpuBuffer indexBuffer, VertexFormat.IndexType indexType, Collection<String> validationSkippedUniforms, T object) { throw new UnsupportedOperationException(); }
	public void draw(int firstVertex, int vertexCount) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected record SamplerUniform(GlTextureView view, GlSampler sampler) {
	}
	public RenderPassImpl() {}
}
