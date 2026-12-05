package net.minecraft.world.chunk.light;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkProvider;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;

public class BlockLightStorage extends LightStorage<BlockLightStorage.Data> {
	public BlockLightStorage(ChunkProvider chunkProvider) { throw new UnsupportedOperationException(); }
	protected int getLight(long blockPos) { throw new UnsupportedOperationException(); }
	protected static final class Data extends ChunkToNibbleArrayMap<BlockLightStorage.Data> {
		public Data(Long2ObjectOpenHashMap<ChunkNibbleArray> arrays) { throw new UnsupportedOperationException(); }
		public BlockLightStorage.Data copy() { throw new UnsupportedOperationException(); }
		public Data() {}
	}
	public BlockLightStorage() {}
}
