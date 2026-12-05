package net.minecraft.world.storage;

import net.minecraft.util.math.ChunkPos;
import java.util.List;
import java.util.stream.Stream;

public class ChunkDataList<T> {
	private ChunkPos pos;
	private List<T> backingList;
	public ChunkDataList(ChunkPos pos, List<T> list) { throw new UnsupportedOperationException(); }
	public ChunkPos getChunkPos() { throw new UnsupportedOperationException(); }
	public Stream<T> stream() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ChunkDataList() {}
}
