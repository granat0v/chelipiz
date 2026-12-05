package net.minecraft.world.entity;

import it.unimi.dsi.fastutil.longs.*;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.function.LazyIterationConsumer;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.PrimitiveIterator.OfLong;
import java.util.Spliterators;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class SectionedEntityCache<T> {
	public static int SECTION_SHIFT;
	public static int SECTION_SIZE;
	private static double HORIZONTAL_SEARCH_EXPANSION;
	private static double VERTICAL_SEARCH_EXPANSION_DOWN;
	private static int SPLITERATOR_CHARACTERISTICS;
	private Class<T> entityClass;
	private Long2ObjectFunction<EntityTrackingStatus> posToStatus;
	private Long2ObjectMap<EntityTrackingSection<T>> trackingSections;
	private LongSortedSet trackedPositions;
	public SectionedEntityCache(Class<T> entityClass, Long2ObjectFunction<EntityTrackingStatus> chunkStatusDiscriminator) { throw new UnsupportedOperationException(); }
	public void forEachInBox(Box box, LazyIterationConsumer<EntityTrackingSection<T>> consumer) { throw new UnsupportedOperationException(); }
	public LongStream getSections(long chunkPos) { throw new UnsupportedOperationException(); }
	private LongSortedSet getSectionsInColumn(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public Stream<EntityTrackingSection<T>> getTrackingSections(long chunkPos) { throw new UnsupportedOperationException(); }
	private static long chunkPosFromSectionPos(long sectionPos) { throw new UnsupportedOperationException(); }
	public EntityTrackingSection<T> getTrackingSection(long sectionPos) { throw new UnsupportedOperationException(); }
	public EntityTrackingSection<T> findTrackingSection(long sectionPos) { throw new UnsupportedOperationException(); }
	private EntityTrackingSection<T> addSection(long sectionPos) { throw new UnsupportedOperationException(); }
	public LongSet getChunkPositions() { throw new UnsupportedOperationException(); }
	public void forEachIntersects(Box box, LazyIterationConsumer<T> consumer) { throw new UnsupportedOperationException(); }
	public <U extends T>void forEachIntersects(TypeFilter<T, U> filter, Box box, LazyIterationConsumer<U> consumer) { throw new UnsupportedOperationException(); }
	public void removeSection(long sectionPos) { throw new UnsupportedOperationException(); }
	public int sectionCount() { throw new UnsupportedOperationException(); }
	public SectionedEntityCache() {}
}
