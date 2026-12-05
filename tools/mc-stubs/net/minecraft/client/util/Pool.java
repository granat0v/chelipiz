package net.minecraft.client.util;

import com.google.common.annotations.VisibleForTesting;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;

public class Pool implements ObjectAllocator, AutoCloseable {
	private int lifespan;
	private Deque<Entry<?>> entries;
	public Pool(int lifespan) { throw new UnsupportedOperationException(); }
	public void decrementLifespan() { throw new UnsupportedOperationException(); }
	public <T>T acquire(ClosableFactory<T> factory) { throw new UnsupportedOperationException(); }
	private <T>T acquireUnprepared(ClosableFactory<T> factory) { throw new UnsupportedOperationException(); }
	public <T>void release(ClosableFactory<T> factory, T value) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected Collection<Entry<?>> getEntries() { throw new UnsupportedOperationException(); }
	protected static final class Entry<T> implements AutoCloseable {
		public ClosableFactory<T> factory;
		public T object;
		public int lifespan;
		public Entry(ClosableFactory<T> factory, T object, int lifespan) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public Pool() {}
}
