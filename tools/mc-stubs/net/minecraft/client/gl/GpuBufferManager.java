package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.opengl.GlStateManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.MemoryUtil;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.function.Supplier;

public abstract class GpuBufferManager {
	private static int GL_MAP_READ_BIT;
	private static int GL_MAP_WRITE_BIT;
	private static int GL_MAP_FLUSH_EXPLICIT_BIT;
	private static int GL_MAP_PERSISTENT_BIT;
	private static int ARB_WRITE_FLAGS;
	public static GpuBufferManager create(GLCapabilities capabilities, Set<String> usedCapabilities) { throw new UnsupportedOperationException(); }
	public abstract GlGpuBuffer createBuffer(BufferManager bufferManager, Supplier<String> debugLabelSupplier, int usage, long size);
	public abstract GlGpuBuffer createBuffer(BufferManager bufferManager, Supplier<String> debugLabelSupplier, int usage, ByteBuffer data);
	public abstract GlGpuBuffer.Mapped mapBufferRange(BufferManager bufferManager, GlGpuBuffer buffer, long offset, long length, int flags);
	static class ARBGpuBufferManager extends GpuBufferManager {
		public GlGpuBuffer createBuffer(BufferManager bufferManager, Supplier<String> debugLabelSupplier, int usage, long size) { throw new UnsupportedOperationException(); }
		public GlGpuBuffer createBuffer(BufferManager bufferManager, Supplier<String> debugLabelSupplier, int usage, ByteBuffer data) { throw new UnsupportedOperationException(); }
		private ByteBuffer mapPersistent(BufferManager bufferManager, int usage, int buffer, long length) { throw new UnsupportedOperationException(); }
		public GlGpuBuffer.Mapped mapBufferRange(BufferManager bufferManager, GlGpuBuffer buffer, long offset, long length, int flags) { throw new UnsupportedOperationException(); }
	}
	static class DirectGpuBufferManager extends GpuBufferManager {
		public GlGpuBuffer createBuffer(BufferManager bufferManager, Supplier<String> debugLabelSupplier, int usage, long size) { throw new UnsupportedOperationException(); }
		public GlGpuBuffer createBuffer(BufferManager bufferManager, Supplier<String> debugLabelSupplier, int usage, ByteBuffer data) { throw new UnsupportedOperationException(); }
		public GlGpuBuffer.Mapped mapBufferRange(BufferManager bufferManager, GlGpuBuffer buffer, long offset, long length, int flags) { throw new UnsupportedOperationException(); }
	}
}
