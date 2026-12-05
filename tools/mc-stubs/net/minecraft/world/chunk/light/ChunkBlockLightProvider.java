package net.minecraft.world.chunk.light;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.chunk.ChunkProvider;

public final class ChunkBlockLightProvider extends ChunkLightProvider<BlockLightStorage.Data, BlockLightStorage> {
	private BlockPos.Mutable mutablePos;
	public ChunkBlockLightProvider(ChunkProvider chunkProvider) { throw new UnsupportedOperationException(); }
	public ChunkBlockLightProvider(ChunkProvider chunkProvider, BlockLightStorage blockLightStorage) { throw new UnsupportedOperationException(); }
	protected void checkForLightUpdate(long blockPos) { throw new UnsupportedOperationException(); }
	protected void propagateLightIncrease(long blockPos, long packed, int lightLevel) { throw new UnsupportedOperationException(); }
	protected void propagateLightDecrease(long blockPos, long packed) { throw new UnsupportedOperationException(); }
	private int getLightSourceLuminance(long blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	public void propagateLight(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public ChunkBlockLightProvider() {}
}
