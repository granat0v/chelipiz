package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.jtracy.MemoryPool;
import com.mojang.jtracy.TracyClient;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.function.Supplier;

public class GlGpuBuffer extends GpuBuffer {
	protected static MemoryPool POOL;
	protected boolean closed;
	protected Supplier<String> debugLabelSupplier;
	protected int id;
	protected ByteBuffer backingBuffer;
	private BufferManager bufferManager;
	public GlGpuBuffer(Supplier<String> debugLabelSupplier, BufferManager bufferManager, int usage, long size, int id, ByteBuffer backingBuffer) { throw new UnsupportedOperationException(); }
	public boolean isClosed() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public static class Mapped implements GpuBuffer.MappedView {
		private Runnable closer;
		private GlGpuBuffer backingBuffer;
		private ByteBuffer data;
		private boolean closed;
		public Mapped(Runnable closer, GlGpuBuffer backingBuffer, ByteBuffer data) { throw new UnsupportedOperationException(); }
		public ByteBuffer data() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public Mapped() {}
	}
	public GlGpuBuffer() {}
}
