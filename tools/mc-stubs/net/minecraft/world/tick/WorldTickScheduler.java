package net.minecraft.world.tick;

import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2LongMaps;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.LongPredicate;
import java.util.function.Predicate;

public class WorldTickScheduler<T> implements QueryableTickScheduler<T> {
	private static Comparator<ChunkTickScheduler<?>> CHUNK_COMPARATOR;
	private LongPredicate tickingFutureReadyPredicate;
	private Long2ObjectMap<ChunkTickScheduler<T>> chunkSchedulers;
	private Long2LongMap nextTriggerTickByChunk;
	private Queue<ChunkTickScheduler<T>> tickableChunkSchedulers;
	private Queue<OrderedTick<T>> tickableTicks;
	private List<OrderedTick<T>> tickedTicks;
	private Set<OrderedTick<?>> tickingSet;
	private BiConsumer<ChunkTickScheduler<T>, OrderedTick<T>> queuedTickConsumer;
	public WorldTickScheduler(LongPredicate tickingFutureReadyPredicate) { throw new UnsupportedOperationException(); }
	public void addChunkTickScheduler(ChunkPos pos, ChunkTickScheduler<T> scheduler) { throw new UnsupportedOperationException(); }
	public void removeChunkTickScheduler(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void scheduleTick(OrderedTick<T> orderedTick) { throw new UnsupportedOperationException(); }
	public void tick(long time, int maxTicks, BiConsumer<BlockPos, T> ticker) { throw new UnsupportedOperationException(); }
	private void collectTickableTicks(long time, int maxTicks, Profiler profiler) { throw new UnsupportedOperationException(); }
	private void collectTickableChunkSchedulers(long time) { throw new UnsupportedOperationException(); }
	private void addTickableTicks(long time, int maxTicks) { throw new UnsupportedOperationException(); }
	private void returnDelayedChunks() { throw new UnsupportedOperationException(); }
	private void scheduleNextTrigger(OrderedTick<T> tick) { throw new UnsupportedOperationException(); }
	private void drainTicksFromChunk(Queue<ChunkTickScheduler<T>> queue, ChunkTickScheduler<T> scheduler, long time, int maxTicks) { throw new UnsupportedOperationException(); }
	private void addTickableTick(OrderedTick<T> tick) { throw new UnsupportedOperationException(); }
	private boolean isUnderTickLimit(int maxTicks) { throw new UnsupportedOperationException(); }
	private void executeTicks(BiConsumer<BlockPos, T> ticker) { throw new UnsupportedOperationException(); }
	private void clearTickState() { throw new UnsupportedOperationException(); }
	public boolean isQueued(BlockPos pos, T type) { throw new UnsupportedOperationException(); }
	public boolean isTicking(BlockPos pos, T type) { throw new UnsupportedOperationException(); }
	private void ensureTickingSetPopulated() { throw new UnsupportedOperationException(); }
	private void visitChunks(BlockBox box, ChunkVisitor<T> visitor) { throw new UnsupportedOperationException(); }
	public void clearNextTicks(BlockBox box) { throw new UnsupportedOperationException(); }
	public void scheduleTicks(BlockBox box, Vec3i offset) { throw new UnsupportedOperationException(); }
	public void scheduleTicks(WorldTickScheduler<T> source, BlockBox box, Vec3i offset) { throw new UnsupportedOperationException(); }
	public int getTickCount() { throw new UnsupportedOperationException(); }
	interface ChunkVisitor<T> {
		void accept(long chunkKey, ChunkTickScheduler<T> scheduler);
	}
	public WorldTickScheduler() {}
}
