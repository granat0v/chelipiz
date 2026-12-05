package net.minecraft.world.chunk;

import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;

public interface ChunkLoadProgress {
	static ChunkLoadProgress compose(ChunkLoadProgress first, ChunkLoadProgress second) { throw new UnsupportedOperationException(); }
	void init(Stage stage, int chunks);
	void progress(Stage stage, int fullChunks, int totalChunks);
	void finish(Stage stage);
	void initSpawnPos(RegistryKey<World> worldKey, ChunkPos spawnChunk);
	enum Stage {
		START_SERVER, PREPARE_GLOBAL_SPAWN, LOAD_INITIAL_CHUNKS, LOAD_PLAYER_CHUNKS;
	}
}
