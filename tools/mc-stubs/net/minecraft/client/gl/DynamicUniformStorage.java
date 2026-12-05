package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class DynamicUniformStorage<T> implements AutoCloseable {
	private static Logger LOGGER;
	private List<MappableRingBuffer> oldBuffers;
	private int blockSize;
	private String name;
	private MappableRingBuffer buffer;
	private int size;
	private int capacity;
	private T lastWrittenValue;
	public DynamicUniformStorage(String name, int blockSize, int capacity) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public GpuBufferSlice write(T value) { throw new UnsupportedOperationException(); }
	public GpuBufferSlice[] writeAll(T[] values) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void growBuffer(int newCapacity) { throw new UnsupportedOperationException(); }
	public interface Uploadable {
		void write(ByteBuffer buffer);
	}
	public DynamicUniformStorage() {}
}
