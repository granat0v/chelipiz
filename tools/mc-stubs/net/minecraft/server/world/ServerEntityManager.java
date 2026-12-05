package net.minecraft.server.world;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.*;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.entity.Entity;
import net.minecraft.util.CsvWriter;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.entity.*;
import net.minecraft.world.storage.ChunkDataAccess;
import net.minecraft.world.storage.ChunkDataList;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ServerEntityManager<T> implements AutoCloseable {
	static Logger LOGGER;
	public Set<UUID> entityUuids;
	public EntityHandler<T> handler;
	private ChunkDataAccess<T> dataAccess;
	private EntityIndex<T> index;
	public SectionedEntityCache<T> cache;
	private EntityLookup<T> lookup;
	private Long2ObjectMap<EntityTrackingStatus> trackingStatuses;
	private Long2ObjectMap<ServerEntityManager.Status> managedStatuses;
	private LongSet pendingUnloads;
	private Queue<ChunkDataList<T>> loadingQueue;
	public ServerEntityManager(Class<T> entityClass, EntityHandler<T> handler, ChunkDataAccess<T> dataAccess) { throw new UnsupportedOperationException(); }
	void entityLeftSection(long sectionPos, EntityTrackingSection<T> section) { throw new UnsupportedOperationException(); }
	private boolean addEntityUuid(T entity) { throw new UnsupportedOperationException(); }
	public boolean addEntity(T entity) { throw new UnsupportedOperationException(); }
	private boolean addEntity(T entity, boolean existing) { throw new UnsupportedOperationException(); }
	static <T extends EntityLike>EntityTrackingStatus getNeededLoadStatus(T entity, EntityTrackingStatus current) { throw new UnsupportedOperationException(); }
	public boolean shouldTickTest(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void loadEntities(Stream<T> entities) { throw new UnsupportedOperationException(); }
	public void addEntities(Stream<T> entities) { throw new UnsupportedOperationException(); }
	void startTicking(T entity) { throw new UnsupportedOperationException(); }
	void stopTicking(T entity) { throw new UnsupportedOperationException(); }
	void startTracking(T entity) { throw new UnsupportedOperationException(); }
	void stopTracking(T entity) { throw new UnsupportedOperationException(); }
	public void updateTrackingStatus(ChunkPos chunkPos, ChunkLevelType levelType) { throw new UnsupportedOperationException(); }
	public void updateTrackingStatus(ChunkPos chunkPos, EntityTrackingStatus trackingStatus) { throw new UnsupportedOperationException(); }
	private void readIfFresh(long chunkPos) { throw new UnsupportedOperationException(); }
	private boolean trySave(long chunkPos, Consumer<T> action) { throw new UnsupportedOperationException(); }
	private void scheduleRead(long chunkPos) { throw new UnsupportedOperationException(); }
	private boolean unload(long chunkPos) { throw new UnsupportedOperationException(); }
	private void unload(EntityLike entity) { throw new UnsupportedOperationException(); }
	private void unloadChunks() { throw new UnsupportedOperationException(); }
	public void loadChunks() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private LongSet getLoadedChunks() { throw new UnsupportedOperationException(); }
	public void save() { throw new UnsupportedOperationException(); }
	public void flush() { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public boolean has(UUID uuid) { throw new UnsupportedOperationException(); }
	public EntityLookup<T> getLookup() { throw new UnsupportedOperationException(); }
	public boolean shouldTick(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldTick(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public boolean isLoaded(long chunkPos) { throw new UnsupportedOperationException(); }
	public void dump(Writer writer) throws IOException { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	public int getIndexSize() { throw new UnsupportedOperationException(); }
	class Listener implements EntityChangeListener {
		private T entity;
		private long sectionPos;
		private EntityTrackingSection<T> section;
		public Listener(T entity, long sectionPos, EntityTrackingSection<T> section) { throw new UnsupportedOperationException(); }
		public void updateEntityPosition() { throw new UnsupportedOperationException(); }
		private void updateLoadStatus(EntityTrackingStatus oldStatus, EntityTrackingStatus newStatus) { throw new UnsupportedOperationException(); }
		public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
		public Listener() {}
	}
	static enum Status {
		FRESH, PENDING, LOADED;
	}
	public ServerEntityManager() {}
}
