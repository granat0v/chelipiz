package net.minecraft.server.world;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.*;
import it.unimi.dsi.fastutil.longs.Long2ByteMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.minecraft.SharedConstants;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.TriState;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.thread.TaskExecutor;
import net.minecraft.world.SpawnHelper;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public abstract class ChunkLevelManager {
	private static Logger LOGGER;
	static int NEARBY_PLAYER_TICKET_LEVEL;
	public Long2ObjectMap<ObjectSet<ServerPlayerEntity>> playersByChunkPos;
	private TicketDistanceLevelPropagator ticketDistanceLevelPropagator;
	private SimulationDistanceLevelPropagator simulationDistanceLevelPropagator;
	public ChunkTicketManager ticketManager;
	private ChunkLevelManager.DistanceFromNearestPlayerTracker distanceFromNearestPlayerTracker;
	private ChunkLevelManager.NearbyChunkTicketUpdater nearbyChunkTicketUpdater;
	protected Set<ChunkHolder> chunkHoldersWithPendingUpdates;
	public ThrottledChunkTaskScheduler scheduler;
	public LongSet freshPlayerTicketPositions;
	public Executor mainThreadExecutor;
	private int simulationDistance;
	public ChunkLevelManager(ChunkTicketManager ticketManager, Executor executor, Executor mainThreadExecutor) { throw new UnsupportedOperationException(); }
	protected abstract boolean isUnloaded(long pos);
	protected abstract ChunkHolder getChunkHolder(long pos);
	protected abstract ChunkHolder setLevel(long pos, int level, ChunkHolder holder, int i);
	public boolean update(ServerChunkLoadingManager chunkLoadingManager) { throw new UnsupportedOperationException(); }
	public void handleChunkEnter(ChunkSectionPos pos, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void handleChunkLeave(ChunkSectionPos pos, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private int getPlayerSimulationLevel() { throw new UnsupportedOperationException(); }
	public boolean shouldTickEntities(long chunkPos) { throw new UnsupportedOperationException(); }
	public boolean shouldTickBlocks(long chunkPos) { throw new UnsupportedOperationException(); }
	public int getLevel(long pos, boolean forSimulation) { throw new UnsupportedOperationException(); }
	protected void setWatchDistance(int viewDistance) { throw new UnsupportedOperationException(); }
	public void setSimulationDistance(int simulationDistance) { throw new UnsupportedOperationException(); }
	public int getTickedChunkCount() { throw new UnsupportedOperationException(); }
	public TriState shouldTick(long chunkPos) { throw new UnsupportedOperationException(); }
	public void forEachBlockTickingChunk(LongConsumer chunkPosConsumer) { throw new UnsupportedOperationException(); }
	public LongIterator iterateChunkPosToTick() { throw new UnsupportedOperationException(); }
	public String toDumpString() { throw new UnsupportedOperationException(); }
	public boolean shouldDelayShutdown() { throw new UnsupportedOperationException(); }
	class DistanceFromNearestPlayerTracker extends ChunkPosDistanceLevelPropagator {
		protected Long2ByteMap distanceFromNearestPlayer;
		protected int maxDistance;
		public DistanceFromNearestPlayerTracker(int maxDistance) { throw new UnsupportedOperationException(); }
		protected int getLevel(long id) { throw new UnsupportedOperationException(); }
		protected void setLevel(long id, int level) { throw new UnsupportedOperationException(); }
		protected void onDistanceChange(long pos, int oldDistance, int distance) { throw new UnsupportedOperationException(); }
		protected int getInitialLevel(long id) { throw new UnsupportedOperationException(); }
		private boolean isPlayerInChunk(long chunkPos) { throw new UnsupportedOperationException(); }
		public void updateLevels() { throw new UnsupportedOperationException(); }
		public DistanceFromNearestPlayerTracker() {}
	}
	class NearbyChunkTicketUpdater extends ChunkLevelManager.DistanceFromNearestPlayerTracker {
		private int watchDistance;
		private Long2IntMap distances;
		private LongSet positionsAffected;
		public NearbyChunkTicketUpdater(int i) { throw new UnsupportedOperationException(); }
		protected void onDistanceChange(long pos, int oldDistance, int distance) { throw new UnsupportedOperationException(); }
		public void setWatchDistance(int watchDistance) { throw new UnsupportedOperationException(); }
		private void updateTicket(long pos, int distance, boolean oldWithinViewDistance, boolean withinViewDistance) { throw new UnsupportedOperationException(); }
		public void updateLevels() { throw new UnsupportedOperationException(); }
		private boolean isWithinViewDistance(int distance) { throw new UnsupportedOperationException(); }
		public NearbyChunkTicketUpdater() {}
	}
	public ChunkLevelManager() {}
}
