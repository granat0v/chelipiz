package net.minecraft.world.tick;

import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class ChunkTickScheduler<T> implements SerializableTickScheduler<T>, BasicTickScheduler<T> {
	private Queue<OrderedTick<T>> tickQueue;
	private Set<OrderedTick<?>> queuedTicks;
	private List<Tick<T>> pendingTicks;
	private BiConsumer<ChunkTickScheduler<T>, OrderedTick<T>> tickConsumer;
	public ChunkTickScheduler() { throw new UnsupportedOperationException(); }
	public ChunkTickScheduler(List<Tick<T>> ticks) { throw new UnsupportedOperationException(); }
	public void setTickConsumer(BiConsumer<ChunkTickScheduler<T>, OrderedTick<T>> tickConsumer) { throw new UnsupportedOperationException(); }
	public OrderedTick<T> peekNextTick() { throw new UnsupportedOperationException(); }
	public OrderedTick<T> pollNextTick() { throw new UnsupportedOperationException(); }
	public void scheduleTick(OrderedTick<T> orderedTick) { throw new UnsupportedOperationException(); }
	private void enqueueTick(OrderedTick<T> orderedTick) { throw new UnsupportedOperationException(); }
	public boolean isQueued(BlockPos pos, T type) { throw new UnsupportedOperationException(); }
	public void removeTicksIf(Predicate<OrderedTick<T>> predicate) { throw new UnsupportedOperationException(); }
	public Stream<OrderedTick<T>> getQueueAsStream() { throw new UnsupportedOperationException(); }
	public int getTickCount() { throw new UnsupportedOperationException(); }
	public List<Tick<T>> collectTicks(long time) { throw new UnsupportedOperationException(); }
	public void disable(long time) { throw new UnsupportedOperationException(); }
}
