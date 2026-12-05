package net.minecraft.server.debug;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockValueDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityValueDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.EventDebugS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerChunkLoadingManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.debug.DebugSubscriptionType;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.poi.PointOfInterest;
import java.util.*;

public class SubscriptionTracker {
	private ServerWorld world;
	private List<TrackedSubscription<?>> subscriptions;
	private Map<DebugSubscriptionType<?>, TrackedSubscription.UpdateTrackedSubscription<?>> subscriptionsByTypes;
	private TrackedSubscription.TrackedPoi trackedPoi;
	private TrackedSubscription.TrackedVillageSections trackedVillageSections;
	private boolean stopped;
	private Set<DebugSubscriptionType<?>> subscribedTypes;
	public SubscriptionTracker(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tick(SubscriberTracker subscriberTracker) { throw new UnsupportedOperationException(); }
	private void startTracking() { throw new UnsupportedOperationException(); }
	<T>TrackedSubscription.UpdateTrackedSubscription<T> get(DebugSubscriptionType<T> type) { throw new UnsupportedOperationException(); }
	public void trackChunk(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public void untrackChunk(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void trackBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void untrackBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void trackEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void untrackEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void sendInitialIfSubscribed(ServerPlayerEntity player, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void sendInitialIfSubscribed(ServerPlayerEntity player, Entity entity) { throw new UnsupportedOperationException(); }
	public void onPoiAdded(PointOfInterest poi) { throw new UnsupportedOperationException(); }
	public void onPoiUpdated(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onPoiRemoved(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isSubscribed(DebugSubscriptionType<?> type) { throw new UnsupportedOperationException(); }
	public <T>void sendBlockDebugData(BlockPos pos, DebugSubscriptionType<T> type, T value) { throw new UnsupportedOperationException(); }
	public <T>void removeBlockDebugData(BlockPos pos, DebugSubscriptionType<T> type) { throw new UnsupportedOperationException(); }
	public <T>void sendEntityDebugData(Entity entity, DebugSubscriptionType<T> type, T value) { throw new UnsupportedOperationException(); }
	public <T>void removeEntityDebugData(Entity entity, DebugSubscriptionType<T> type) { throw new UnsupportedOperationException(); }
	public <T>void sendEventDebugData(BlockPos pos, DebugSubscriptionType<T> type, T value) { throw new UnsupportedOperationException(); }
	private void sendToTrackingPlayers(ChunkPos chunkPos, DebugSubscriptionType<?> type, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	private void sendToTrackingPlayers(Entity entity, DebugSubscriptionType<?> type, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	public SubscriptionTracker() {}
}
