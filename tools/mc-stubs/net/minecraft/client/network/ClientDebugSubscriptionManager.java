package net.minecraft.client.network;

import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.hud.DebugHud;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.DebugSubscriptionRequestC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.profiler.log.DebugSampleType;
import net.minecraft.world.World;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.DebugSubscriptionType;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class ClientDebugSubscriptionManager {
	private static long INEXPIRABLE;
	private ClientPlayNetworkHandler networkHandler;
	private DebugHud debugHud;
	private Set<DebugSubscriptionType<?>> clientSubscriptions;
	private Map<DebugSubscriptionType<?>, ClientDebugSubscriptionManager.TrackableValueMap<?>> valuesBySubscription;
	public ClientDebugSubscriptionManager(ClientPlayNetworkHandler networkHandler, DebugHud debugHud) { throw new UnsupportedOperationException(); }
	public void startTick(long time) { throw new UnsupportedOperationException(); }
	public void clearAllSubscriptions() { throw new UnsupportedOperationException(); }
	public DebugDataStore createDebugDataStore(World world) { throw new UnsupportedOperationException(); }
	public <T>void updateChunk(long lifetime, ChunkPos pos, DebugSubscriptionType.OptionalValue<T> optional) { throw new UnsupportedOperationException(); }
	public <T>void updateBlock(long lifetime, BlockPos pos, DebugSubscriptionType.OptionalValue<T> optional) { throw new UnsupportedOperationException(); }
	public <T>void updateEntity(long lifetime, Entity entity, DebugSubscriptionType.OptionalValue<T> optional) { throw new UnsupportedOperationException(); }
	public <T>void addEvent(long lifetime, DebugSubscriptionType.Value<T> value) { throw new UnsupportedOperationException(); }
	public void clearValues() { throw new UnsupportedOperationException(); }
	public void removeChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void removeEntity(Entity entity) { throw new UnsupportedOperationException(); }
	<V>ClientDebugSubscriptionManager.TrackableValueMap<V> getTrackableValueMaps(DebugSubscriptionType<V> type) { throw new UnsupportedOperationException(); }
	<K, V>void forEachValue(DebugSubscriptionType<V> type, ClientDebugSubscriptionManager.TrackableValueGetter<K, V> getter, BiConsumer<K, V> visitor) { throw new UnsupportedOperationException(); }
	<K, V>V getValue(DebugSubscriptionType<V> type, K object, ClientDebugSubscriptionManager.TrackableValueGetter<K, V> getter) { throw new UnsupportedOperationException(); }
	private <K, V>ClientDebugSubscriptionManager.TrackableValue<K, V> getValue(DebugSubscriptionType<V> type, ClientDebugSubscriptionManager.TrackableValueGetter<K, V> getter) { throw new UnsupportedOperationException(); }
	private <K, V>void updateTrackableValueMap(long lifetime, K object, DebugSubscriptionType.OptionalValue<V> optional, ClientDebugSubscriptionManager.TrackableValueGetter<K, V> getter) { throw new UnsupportedOperationException(); }
	private Set<DebugSubscriptionType<?>> getRequestedSubscriptions() { throw new UnsupportedOperationException(); }
	private void onSubscriptionsChanged(Set<DebugSubscriptionType<?>> subscriptions) { throw new UnsupportedOperationException(); }
	private void ensureValueMapsExist(Set<DebugSubscriptionType<?>> subscriptions) { throw new UnsupportedOperationException(); }
	private static void addIfEnabled(Set<DebugSubscriptionType<?>> set, DebugSubscriptionType<?> type, boolean enable) { throw new UnsupportedOperationException(); }
	static <T>ClientDebugSubscriptionManager.TrackableValueGetter<UUID, T> forEntities() { throw new UnsupportedOperationException(); }
	static <T>ClientDebugSubscriptionManager.TrackableValueGetter<BlockPos, T> forBlocks() { throw new UnsupportedOperationException(); }
	static <T>ClientDebugSubscriptionManager.TrackableValueGetter<ChunkPos, T> forChunks() { throw new UnsupportedOperationException(); }
	static class TrackableValue<K, V> {
		private Map<K, ClientDebugSubscriptionManager.ValueWithExpiry<V>> trackableValues;
		public void removeAll(Predicate<ClientDebugSubscriptionManager.ValueWithExpiry<V>> predicate) { throw new UnsupportedOperationException(); }
		public void removeUUID(K object) { throw new UnsupportedOperationException(); }
		public void removeKeys(Predicate<K> predicate) { throw new UnsupportedOperationException(); }
		public V get(K object) { throw new UnsupportedOperationException(); }
		public void apply(long lifetime, K object, DebugSubscriptionType.OptionalValue<V> value) { throw new UnsupportedOperationException(); }
		public void forEach(BiConsumer<K, V> consumer) { throw new UnsupportedOperationException(); }
	}
	interface TrackableValueGetter<K, V> {
		ClientDebugSubscriptionManager.TrackableValue<K, V> get(ClientDebugSubscriptionManager.TrackableValueMap<V> map);
	}
	static class TrackableValueMap<V> {
		public ClientDebugSubscriptionManager.TrackableValue<ChunkPos, V> chunks;
		public ClientDebugSubscriptionManager.TrackableValue<BlockPos, V> blocks;
		public ClientDebugSubscriptionManager.TrackableValue<UUID, V> entities;
		public List<ClientDebugSubscriptionManager.ValueWithExpiry<V>> values;
		public void ejectExpiredSubscriptions(long time) { throw new UnsupportedOperationException(); }
		public void removeChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	}
	record ValueWithExpiry<T>(T value, long expiresAfterTime) {
		public boolean hasExpired(long time) { throw new UnsupportedOperationException(); }
	}
	public ClientDebugSubscriptionManager() {}
}
