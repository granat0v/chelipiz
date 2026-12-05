package net.minecraft.client.render.chunk;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Util;
import java.util.Arrays;
import java.util.Map;

public class BlockBufferAllocatorStorage implements AutoCloseable {
	public static int EXPECTED_TOTAL_SIZE;
	private Map<BlockRenderLayer, BufferAllocator> allocators;
	public BufferAllocator get(BlockRenderLayer layer) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
}
