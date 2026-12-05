package net.minecraft.world;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import org.jspecify.annotations.Nullable;

public class ChunkSectionCache implements AutoCloseable {
	private WorldAccess world;
	private Long2ObjectMap<ChunkSection> cache;
	private ChunkSection cachedSection;
	private long cachedSectionPos;
	public ChunkSectionCache(WorldAccess world) { throw new UnsupportedOperationException(); }
	public ChunkSection getSection(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ChunkSectionCache() {}
}
