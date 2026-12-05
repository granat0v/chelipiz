package net.minecraft.server.world;

import it.unimi.dsi.fastutil.shorts.ShortOpenHashSet;
import it.unimi.dsi.fastutil.shorts.ShortSet;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.chunk.*;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public class ChunkHolder extends AbstractChunkHolder {
	public static OptionalChunk<WorldChunk> UNLOADED_WORLD_CHUNK;
	private static CompletableFuture<OptionalChunk<WorldChunk>> UNLOADED_WORLD_CHUNK_FUTURE;
	private HeightLimitView world;
	private CompletableFuture<OptionalChunk<WorldChunk>> accessibleFuture;
	private CompletableFuture<OptionalChunk<WorldChunk>> tickingFuture;
	private CompletableFuture<OptionalChunk<WorldChunk>> entityTickingFuture;
	private int lastTickLevel;
	private int level;
	private int completedLevel;
	private boolean pendingBlockUpdates;
	private ShortSet[] blockUpdatesBySection;
	private BitSet blockLightUpdateBits;
	private BitSet skyLightUpdateBits;
	private LightingProvider lightingProvider;
	private ChunkHolder.LevelUpdateListener levelUpdateListener;
	private ChunkHolder.PlayersWatchingChunkProvider playersWatchingChunkProvider;
	private boolean accessible;
	private CompletableFuture<?> levelIncreaseFuture;
	private CompletableFuture<?> postProcessingFuture;
	private CompletableFuture<?> savingFuture;
	public ChunkHolder(ChunkPos pos, int level, HeightLimitView world, LightingProvider lightingProvider, ChunkHolder.LevelUpdateListener levelUpdateListener, ChunkHolder.PlayersWatchingChunkProvider playersWatchingChunkProvider) { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<WorldChunk>> getTickingFuture() { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<WorldChunk>> getEntityTickingFuture() { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<WorldChunk>> getAccessibleFuture() { throw new UnsupportedOperationException(); }
	public WorldChunk getWorldChunk() { throw new UnsupportedOperationException(); }
	public WorldChunk getPostProcessedChunk() { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> getPostProcessingFuture() { throw new UnsupportedOperationException(); }
	public void combinePostProcessingFuture(CompletableFuture<?> postProcessingFuture) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> getSavingFuture() { throw new UnsupportedOperationException(); }
	public boolean isSavable() { throw new UnsupportedOperationException(); }
	protected void combineSavingFuture(CompletableFuture<?> savingFuture) { throw new UnsupportedOperationException(); }
	public boolean markForBlockUpdate(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean markForLightUpdate(LightType lightType, int y) { throw new UnsupportedOperationException(); }
	public boolean hasPendingUpdates() { throw new UnsupportedOperationException(); }
	public void flushUpdates(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private void tryUpdateBlockEntityAt(List<ServerPlayerEntity> players, World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private void sendBlockEntityUpdatePacket(List<ServerPlayerEntity> players, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void sendPacketToPlayers(List<ServerPlayerEntity> players, Packet<?> packet) { throw new UnsupportedOperationException(); }
	public int getLevel() { throw new UnsupportedOperationException(); }
	public int getCompletedLevel() { throw new UnsupportedOperationException(); }
	private void setCompletedLevel(int level) { throw new UnsupportedOperationException(); }
	public void setLevel(int level) { throw new UnsupportedOperationException(); }
	private void increaseLevel(ServerChunkLoadingManager chunkLoadingManager, CompletableFuture<OptionalChunk<WorldChunk>> chunkFuture, Executor executor, ChunkLevelType target) { throw new UnsupportedOperationException(); }
	private void decreaseLevel(ServerChunkLoadingManager chunkLoadingManager, ChunkLevelType target) { throw new UnsupportedOperationException(); }
	protected void updateFutures(ServerChunkLoadingManager chunkLoadingManager, Executor executor) { throw new UnsupportedOperationException(); }
	public boolean isAccessible() { throw new UnsupportedOperationException(); }
	public void updateAccessibleStatus() { throw new UnsupportedOperationException(); }
	public interface LevelUpdateListener {
		void updateLevel(ChunkPos pos, IntSupplier levelGetter, int targetLevel, IntConsumer levelSetter);
	}
	public interface PlayersWatchingChunkProvider {
		List<ServerPlayerEntity> getPlayersWatchingChunk(ChunkPos chunkPos, boolean onlyOnWatchDistanceEdge);
	}
	public ChunkHolder() {}
}
