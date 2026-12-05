package net.minecraft.util.thread;

import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiFunction;

public class AsyncHelper {
	private static int MAX_TASKS;
	public static <K, U, V>CompletableFuture<Map<K, V>> mapValues(Map<K, U> futures, BiFunction<K, U, V> function, int batchSize, Executor executor) { throw new UnsupportedOperationException(); }
	public static <K, U, V>CompletableFuture<Map<K, V>> mapValues(Map<K, U> futures, BiFunction<K, U, V> function, Executor executor) { throw new UnsupportedOperationException(); }
	static class Batch<K, U, V> extends Batcher<K, U, V> {
		private Map<K, V> entries;
		private int size;
		private int start;
		public Batch(BiFunction<K, U, V> biFunction, int totalSize, int batchSize) { throw new UnsupportedOperationException(); }
		protected CompletableFuture<?> newBatch(Future<K, U, V> futures, int from, int to, Executor executor) { throw new UnsupportedOperationException(); }
		protected int getLastIndex(int batch) { throw new UnsupportedOperationException(); }
		private static <K, U, V>Runnable newTask(Map<K, V> results, int from, int to, Future<K, U, V> entry) { throw new UnsupportedOperationException(); }
		protected CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> future, Future<K, U, V> entry) { throw new UnsupportedOperationException(); }
		public Batch() {}
	}
	abstract static class Batcher<K, U, V> {
		private int lastBatch;
		private int index;
		private CompletableFuture<?>[] futures;
		private int batch;
		private Future<K, U, V> entry;
		public Batcher(BiFunction<K, U, V> function, int size, int startAt) { throw new UnsupportedOperationException(); }
		private int nextSize() { throw new UnsupportedOperationException(); }
		public CompletableFuture<Map<K, V>> mapAsync(Map<K, U> map, Executor executor) { throw new UnsupportedOperationException(); }
		protected abstract int getLastIndex(int batch);
		protected abstract CompletableFuture<?> newBatch(Future<K, U, V> futures, int from, int to, Executor executor);
		protected abstract CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> future, Future<K, U, V> entry);
		public Batcher() {}
	}
	record Future<K, U, V>(BiFunction<K, U, V> operation, Object keys, Object values) {
		public void put(int index, K key, U value) { throw new UnsupportedOperationException(); }
		private K getKey(int index) { throw new UnsupportedOperationException(); }
		private V getValue(int index) { throw new UnsupportedOperationException(); }
		private U getUValue(int index) { throw new UnsupportedOperationException(); }
		public void apply(int index) { throw new UnsupportedOperationException(); }
		public void copy(int index, Map<K, V> results) { throw new UnsupportedOperationException(); }
		public int keySize() { throw new UnsupportedOperationException(); }
	}
	static class Single<K, U, V> extends Batcher<K, U, V> {
		public Single(BiFunction<K, U, V> function, int size) { throw new UnsupportedOperationException(); }
		protected int getLastIndex(int batch) { throw new UnsupportedOperationException(); }
		protected CompletableFuture<?> newBatch(Future<K, U, V> futures, int from, int to, Executor executor) { throw new UnsupportedOperationException(); }
		protected CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> future, Future<K, U, V> entry) { throw new UnsupportedOperationException(); }
		public Single() {}
	}
}
