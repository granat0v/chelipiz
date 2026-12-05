package net.minecraft.client.render;

import com.mojang.blaze3d.systems.VertexSorter;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import it.unimi.dsi.fastutil.ints.IntConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.Vec3fArray;
import org.apache.commons.lang3.mutable.MutableLong;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

public class BuiltBuffer implements AutoCloseable {
	private static int VERTICES_PER_QUAD;
	private BufferAllocator.CloseableBuffer buffer;
	private BufferAllocator.CloseableBuffer sortedBuffer;
	private BuiltBuffer.DrawParameters drawParameters;
	public BuiltBuffer(BufferAllocator.CloseableBuffer buffer, BuiltBuffer.DrawParameters drawParameters) { throw new UnsupportedOperationException(); }
	private static Vec3fArray collectCentroids(ByteBuffer buffer, int vertexCount, VertexFormat format) { throw new UnsupportedOperationException(); }
	public ByteBuffer getBuffer() { throw new UnsupportedOperationException(); }
	public ByteBuffer getSortedBuffer() { throw new UnsupportedOperationException(); }
	public BuiltBuffer.DrawParameters getDrawParameters() { throw new UnsupportedOperationException(); }
	public BuiltBuffer.SortState sortQuads(BufferAllocator allocator, VertexSorter sorter) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public record DrawParameters(VertexFormat format, int vertexCount, int indexCount, VertexFormat.DrawMode mode, VertexFormat.IndexType indexType) {
	}
	public record SortState(Vec3fArray centroids, VertexFormat.IndexType indexType) {
		public BufferAllocator.CloseableBuffer sortAndStore(BufferAllocator allocator, VertexSorter sorter) { throw new UnsupportedOperationException(); }
		private IntConsumer getStorer(long pointer, VertexFormat.IndexType indexType) { throw new UnsupportedOperationException(); }
	}
	public BuiltBuffer() {}
}
