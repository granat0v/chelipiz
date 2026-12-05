package net.minecraft.server.debug;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.entity.Entity;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockValueDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkValueDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityValueDebugS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerChunkLoadingManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Unit;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.debug.DebugSubscriptionType;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.debug.data.PoiDebugData;
import net.minecraft.world.poi.PointOfInterest;
import net.minecraft.world.poi.PointOfInterestStorage;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;

public abstract class TrackedSubscription<T> {
	protected DebugSubscriptionType<T> type;
	private Set<UUID> subscribingPlayers;
	public TrackedSubscription(DebugSubscriptionType<T> type) { throw new UnsupportedOperationException(); }
	public final void refreshTracking(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void startTracking(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	protected final void sendToTrackingPlayers(ServerWorld world, ChunkPos chunkPos, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	protected final void sendToTrackingPlayers(ServerWorld world, Entity entity, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	public final void sendInitialIfSubscribed(ServerPlayerEntity player, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public final void sendInitialIfSubscribed(ServerPlayerEntity player, Entity entity) { throw new UnsupportedOperationException(); }
	protected void clear() { throw new UnsupportedOperationException(); }
	protected void sendUpdate(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void sendInitial(ServerPlayerEntity player, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	protected void sendInitial(ServerPlayerEntity player, Entity entity) { throw new UnsupportedOperationException(); }
	public static class TrackedPoi extends TrackedSubscription<PoiDebugData> {
		public TrackedPoi() { throw new UnsupportedOperationException(); }
		protected void sendInitial(ServerPlayerEntity player, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
		public void onPoiAdded(ServerWorld world, PointOfInterest poi) { throw new UnsupportedOperationException(); }
		public void onPoiRemoved(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public void onPoiUpdated(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	}
	public static class TrackedVillageSections extends TrackedSubscription<Unit> {
		public TrackedVillageSections() { throw new UnsupportedOperationException(); }
		protected void sendInitial(ServerPlayerEntity player, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
		public void onPoiAdded(ServerWorld world, PointOfInterest poi) { throw new UnsupportedOperationException(); }
		public void onPoiRemoved(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
		private void handlePoiUpdate(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
		private static void forEachSurrounding(ServerWorld world, ChunkSectionPos sectionPos, BiConsumer<ChunkSectionPos, Boolean> action) { throw new UnsupportedOperationException(); }
	}
	static class UpdateQuerier<T> {
		private DebugTrackable.DebugDataSupplier<T> dataSupplier;
		public T lastData;
		public UpdateQuerier(DebugTrackable.DebugDataSupplier<T> dataSupplier) { throw new UnsupportedOperationException(); }
		public DebugSubscriptionType.OptionalValue<T> queryUpdate(DebugSubscriptionType<T> type) { throw new UnsupportedOperationException(); }
		public UpdateQuerier() {}
	}
	public static class UpdateTrackedSubscription<T> extends TrackedSubscription<T> {
		private Map<ChunkPos, UpdateQuerier<T>> trackedChunks;
		private Map<BlockPos, UpdateQuerier<T>> trackedBlockEntities;
		private Map<UUID, UpdateQuerier<T>> trackedEntities;
		public UpdateTrackedSubscription(DebugSubscriptionType<T> subscriptionType) { throw new UnsupportedOperationException(); }
		protected void clear() { throw new UnsupportedOperationException(); }
		protected void sendUpdate(ServerWorld world) { throw new UnsupportedOperationException(); }
		public void trackChunk(ChunkPos chunkPos, DebugTrackable.DebugDataSupplier<T> dataSupplier) { throw new UnsupportedOperationException(); }
		public void trackBlockEntity(BlockPos pos, DebugTrackable.DebugDataSupplier<T> dataSupplier) { throw new UnsupportedOperationException(); }
		public void trackEntity(UUID uuid, DebugTrackable.DebugDataSupplier<T> dataSupplier) { throw new UnsupportedOperationException(); }
		public void untrackChunk(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
		public void untrackBlockEntity(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public void untrackEntity(Entity entity) { throw new UnsupportedOperationException(); }
		protected void sendInitial(ServerPlayerEntity player, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
		protected void sendInitial(ServerPlayerEntity player, Entity entity) { throw new UnsupportedOperationException(); }
		public UpdateTrackedSubscription() {}
	}
	public TrackedSubscription() {}
}
