package net.minecraft.client.render.chunk;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;

public final class Buffers implements AutoCloseable {
	private GpuBuffer vertexBuffer;
	private GpuBuffer indexBuffer;
	private int indexCount;
	private VertexFormat.IndexType indexType;
	public Buffers(GpuBuffer vertexBuffer, GpuBuffer indexBuffer, int indexCount, VertexFormat.IndexType indexType) { throw new UnsupportedOperationException(); }
	public GpuBuffer getVertexBuffer() { throw new UnsupportedOperationException(); }
	public GpuBuffer getIndexBuffer() { throw new UnsupportedOperationException(); }
	public void setIndexBuffer(GpuBuffer indexBuffer) { throw new UnsupportedOperationException(); }
	public int getIndexCount() { throw new UnsupportedOperationException(); }
	public VertexFormat.IndexType getIndexType() { throw new UnsupportedOperationException(); }
	public void setIndexType(VertexFormat.IndexType indexType) { throw new UnsupportedOperationException(); }
	public void setIndexCount(int indexCount) { throw new UnsupportedOperationException(); }
	public void setVertexBuffer(GpuBuffer vertexBuffer) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Buffers() {}
}
