package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public class MappableRingBuffer implements AutoCloseable {
	private static int BUFFER_COUNT;
	private static int GL_MAP_READ_BIT;
	private static int GL_MAP_WRITE_BIT;
	private GpuBuffer[] buffers;
	private GpuFence[] fences;
	private int size;
	private int current;
	public MappableRingBuffer(Supplier<String> nameSupplier, int usage, int size) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public GpuBuffer getBlocking() { throw new UnsupportedOperationException(); }
	public void rotate() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public MappableRingBuffer() {}
}
