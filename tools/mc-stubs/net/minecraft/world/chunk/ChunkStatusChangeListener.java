package net.minecraft.world.chunk;

import net.minecraft.server.world.ChunkLevelType;
import net.minecraft.util.math.ChunkPos;

public interface ChunkStatusChangeListener {
	void onChunkStatusChange(ChunkPos pos, ChunkLevelType levelType);
}
