package net.minecraft.world.chunk.light;

import it.unimi.dsi.fastutil.longs.*;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkProvider;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
import org.jspecify.annotations.Nullable;

public abstract class LightStorage<M> {
	private LightType lightType;
	protected ChunkProvider chunkProvider;
	protected Long2ByteMap sectionPropagations;
	private LongSet enabledColumns;
	protected M uncachedStorage;
	protected M storage;
	protected LongSet dirtySections;
	protected LongSet notifySections;
	protected Long2ObjectMap<ChunkNibbleArray> queuedSections;
	private LongSet columnsToRetain;
	private LongSet sectionsToRemove;
	protected boolean hasLightUpdates;
	public LightStorage(LightType lightType, ChunkProvider chunkProvider, M lightData) { throw new UnsupportedOperationException(); }
	protected boolean hasSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected ChunkNibbleArray getLightSection(long sectionPos, boolean cached) { throw new UnsupportedOperationException(); }
	protected ChunkNibbleArray getLightSection(M storageMap, long sectionPos) { throw new UnsupportedOperationException(); }
	protected ChunkNibbleArray getOrCreateLightSection(long sectionPos) { throw new UnsupportedOperationException(); }
	public ChunkNibbleArray getLightSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected abstract int getLight(long blockPos);
	protected int get(long blockPos) { throw new UnsupportedOperationException(); }
	protected void set(long blockPos, int value) { throw new UnsupportedOperationException(); }
	protected void addNotifySections(long id) { throw new UnsupportedOperationException(); }
	protected ChunkNibbleArray createSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected boolean hasLightUpdates() { throw new UnsupportedOperationException(); }
	protected void updateLight(ChunkLightProvider<M, ?> lightProvider) { throw new UnsupportedOperationException(); }
	protected void onLoadSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected void onUnloadSection(long sectionPos) { throw new UnsupportedOperationException(); }
	protected void setColumnEnabled(long columnPos, boolean enabled) { throw new UnsupportedOperationException(); }
	protected boolean isSectionInEnabledColumn(long sectionPos) { throw new UnsupportedOperationException(); }
	protected boolean isColumnEnabled(long columnPos) { throw new UnsupportedOperationException(); }
	public void setRetainColumn(long sectionPos, boolean retain) { throw new UnsupportedOperationException(); }
	protected void enqueueSectionData(long sectionPos, ChunkNibbleArray array) { throw new UnsupportedOperationException(); }
	protected void setSectionStatus(long sectionPos, boolean notReady) { throw new UnsupportedOperationException(); }
	protected void setSectionPropagation(long sectionPos, byte flags) { throw new UnsupportedOperationException(); }
	private void queueForUpdate(long sectionPos) { throw new UnsupportedOperationException(); }
	private void queueForRemoval(long sectionPos) { throw new UnsupportedOperationException(); }
	protected void notifyChanges() { throw new UnsupportedOperationException(); }
	public LightStorage.Status getStatus(long sectionPos) { throw new UnsupportedOperationException(); }
	protected static class PropagationFlags {
		public static byte EMPTY_LIGHT;
		private static int MAX_NEIGHBOR_COUNT;
		private static byte PENDING_FLAG;
		private static byte NEIGHBOR_COUNT_MASK;
		public static byte setReady(byte packed, boolean ready) { throw new UnsupportedOperationException(); }
		public static byte withNeighborCount(byte packed, int neighborCount) { throw new UnsupportedOperationException(); }
		public static boolean isReady(byte packed) { throw new UnsupportedOperationException(); }
		public static int getNeighborCount(byte packed) { throw new UnsupportedOperationException(); }
		public static LightStorage.Status getStatus(byte packed) { throw new UnsupportedOperationException(); }
	}
	public enum Status {
		EMPTY, LIGHT_ONLY, LIGHT_AND_DATA;
		Status() {}
		private String sigil;
		Status(String sigil) { throw new UnsupportedOperationException(); }
		public String getSigil() { throw new UnsupportedOperationException(); }
	}
	public LightStorage() {}
}
