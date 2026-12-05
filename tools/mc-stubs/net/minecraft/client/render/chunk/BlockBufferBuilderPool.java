package net.minecraft.client.render.chunk;

import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class BlockBufferBuilderPool {
	private static Logger LOGGER;
	private Queue<BlockBufferAllocatorStorage> availableBuilders;
	private int availableBuilderCount;
	public BlockBufferBuilderPool(List<BlockBufferAllocatorStorage> availableBuilders) { throw new UnsupportedOperationException(); }
	public static BlockBufferBuilderPool allocate(int max) { throw new UnsupportedOperationException(); }
	public BlockBufferAllocatorStorage acquire() { throw new UnsupportedOperationException(); }
	public void release(BlockBufferAllocatorStorage builders) { throw new UnsupportedOperationException(); }
	public boolean hasNoAvailableBuilder() { throw new UnsupportedOperationException(); }
	public int getAvailableBuilderCount() { throw new UnsupportedOperationException(); }
	public BlockBufferBuilderPool() {}
}
