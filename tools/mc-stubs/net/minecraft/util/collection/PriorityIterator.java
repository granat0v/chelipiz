package net.minecraft.util.collection;

import com.google.common.collect.AbstractIterator;
import com.google.common.collect.Queues;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import org.jspecify.annotations.Nullable;
import java.util.Deque;

public final class PriorityIterator<T> extends AbstractIterator<T> {
	private static int LOWEST_PRIORITY;
	private Deque<T> maxPriorityQueue;
	private int maxPriority;
	private Int2ObjectMap<Deque<T>> queuesByPriority;
	public void enqueue(T value, int priority) { throw new UnsupportedOperationException(); }
	protected T computeNext() { throw new UnsupportedOperationException(); }
	private void refreshMaxPriority() { throw new UnsupportedOperationException(); }
}
