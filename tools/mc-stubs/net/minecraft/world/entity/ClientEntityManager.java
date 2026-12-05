package net.minecraft.world.entity;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.entity.Entity;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import org.slf4j.Logger;

public class ClientEntityManager<T> {
	static Logger LOGGER;
	public EntityHandler<T> handler;
	public EntityIndex<T> index;
	public SectionedEntityCache<T> cache;
	private LongSet tickingChunkSections;
	private EntityLookup<T> lookup;
	public ClientEntityManager(Class<T> entityClass, EntityHandler<T> handler) { throw new UnsupportedOperationException(); }
	public void startTicking(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void stopTicking(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public EntityLookup<T> getLookup() { throw new UnsupportedOperationException(); }
	public void addEntity(T entity) { throw new UnsupportedOperationException(); }
	public int getEntityCount() { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	void removeIfEmpty(long packedChunkSection, EntityTrackingSection<T> section) { throw new UnsupportedOperationException(); }
	class Listener implements EntityChangeListener {
		private T entity;
		private long lastSectionPos;
		private EntityTrackingSection<T> section;
		public Listener(T entity, long sectionPos, EntityTrackingSection<T> section) { throw new UnsupportedOperationException(); }
		public void updateEntityPosition() { throw new UnsupportedOperationException(); }
		public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
		public Listener() {}
	}
	public ClientEntityManager() {}
}
