package net.minecraft.client.util;

import com.mojang.jtracy.MemoryPool;
import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.MemoryUtil.MemoryAllocator;
import org.slf4j.Logger;
import java.nio.ByteBuffer;

public class BufferAllocator implements AutoCloseable {
	private static MemoryPool MEMORY_POOL;
	private static Logger LOGGER;
	private static MemoryAllocator ALLOCATOR;
	private static long MAX_UNSIGNED_INT_SIZE;
	private static int MIN_GROWTH_BYTES;
	private static int MAX_JAVA_BUFFER_SIZE;
	private static int CLOSED_SENTINEL;
	public long pointer;
	private long size;
	private long maxSize;
	private long offset;
	private long lastOffset;
	private int refCount;
	private int clearCount;
	public BufferAllocator(int initialSize, long maxSize) { throw new UnsupportedOperationException(); }
	public BufferAllocator(int initialSize) { throw new UnsupportedOperationException(); }
	public static BufferAllocator fixedSized(int size) { throw new UnsupportedOperationException(); }
	public long allocate(int size) { throw new UnsupportedOperationException(); }
	private void growIfNecessary(long requiredSize) { throw new UnsupportedOperationException(); }
	private void grow(long newSize) { throw new UnsupportedOperationException(); }
	public CloseableBuffer getAllocated() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	boolean clearCountEquals(int count) { throw new UnsupportedOperationException(); }
	void clearIfUnreferenced() { throw new UnsupportedOperationException(); }
	private void forceClear() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void ensureNotFreed() { throw new UnsupportedOperationException(); }
	public class CloseableBuffer implements AutoCloseable {
		private long offset;
		private int size;
		private int clearCount;
		private boolean closed;
		public CloseableBuffer(long offset, int size, int clearCount) { throw new UnsupportedOperationException(); }
		public ByteBuffer getBuffer() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public CloseableBuffer() {}
	}
	public BufferAllocator() {}
}
