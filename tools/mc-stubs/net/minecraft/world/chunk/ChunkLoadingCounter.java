package net.minecraft.world.chunk;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.server.world.ChunkHolder;
import net.minecraft.server.world.ServerChunkManager;
import net.minecraft.server.world.ServerWorld;
import java.util.ArrayList;
import java.util.List;

public class ChunkLoadingCounter {
	private List<ChunkHolder> pendingChunks;
	private int totalChunks;
	public void load(ServerWorld world, Runnable runnable) { throw new UnsupportedOperationException(); }
	public int getFullChunks() { throw new UnsupportedOperationException(); }
	public int getNonFullChunks() { throw new UnsupportedOperationException(); }
	public int getTotalChunks() { throw new UnsupportedOperationException(); }
}
