package net.minecraft.util.collection;

import org.jspecify.annotations.Nullable;

public interface IndexedIterable<T> extends Iterable<T> {
	public static final int ABSENT_RAW_ID = 0;
	int getRawId(T value);
	T get(int index);
	default T getOrThrow(int index) { throw new UnsupportedOperationException(); }
	default int getRawIdOrThrow(T value) { throw new UnsupportedOperationException(); }
	int size();
}
