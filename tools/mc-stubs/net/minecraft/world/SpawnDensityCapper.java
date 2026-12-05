package net.minecraft.world;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerChunkLoadingManager;
import net.minecraft.util.math.ChunkPos;
import java.util.List;
import java.util.Map;

public class SpawnDensityCapper {
	private Long2ObjectMap<List<ServerPlayerEntity>> chunkPosToMobSpawnablePlayers;
	private Map<ServerPlayerEntity, DensityCap> playersToDensityCap;
	private ServerChunkLoadingManager chunkLoadingManager;
	public SpawnDensityCapper(ServerChunkLoadingManager chunkLoadingManager) { throw new UnsupportedOperationException(); }
	private List<ServerPlayerEntity> getMobSpawnablePlayers(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void increaseDensity(ChunkPos chunkPos, SpawnGroup spawnGroup) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(SpawnGroup spawnGroup, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	static class DensityCap {
		private Object2IntMap<SpawnGroup> spawnGroupsToDensity;
		void increaseDensity(SpawnGroup spawnGroup) { throw new UnsupportedOperationException(); }
		boolean canSpawn(SpawnGroup spawnGroup) { throw new UnsupportedOperationException(); }
	}
	public SpawnDensityCapper() {}
}
