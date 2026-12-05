package net.minecraft.util.crash;

import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import net.minecraft.util.collection.ArrayListDeque;
import java.util.Queue;

public class SuppressedExceptionsTracker {
	private static int MAX_QUEUE_SIZE;
	private Queue<Entry> queue;
	private Object2IntLinkedOpenHashMap<Key> keyToCount;
	private static long currentTimeMillis() { throw new UnsupportedOperationException(); }
	public synchronized void onSuppressedException(String location, Throwable exception) { throw new UnsupportedOperationException(); }
	public synchronized String collect() { throw new UnsupportedOperationException(); }
	record Entry(long timestampMs, String location, Class<? extends Throwable> cls, String message) {
	}
	record Key(String location, Class<? extends Throwable> cls) {
	}
}
