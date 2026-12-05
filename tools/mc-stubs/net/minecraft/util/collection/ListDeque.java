package net.minecraft.util.collection;

import org.jspecify.annotations.Nullable;
import java.io.Serializable;
import java.util.Deque;
import java.util.List;
import java.util.RandomAccess;

public interface ListDeque<T> extends Serializable, Cloneable, Deque<T>, List<T>, RandomAccess {
	ListDeque<T> reversed();
	T getFirst();
	T getLast();
	void addFirst(T value);
	void addLast(T value);
	T removeFirst();
	T removeLast();
	default boolean offer(T object) { throw new UnsupportedOperationException(); }
	default T remove() { throw new UnsupportedOperationException(); }
	default T poll() { throw new UnsupportedOperationException(); }
	default T element() { throw new UnsupportedOperationException(); }
	default T peek() { throw new UnsupportedOperationException(); }
	default void push(T object) { throw new UnsupportedOperationException(); }
	default T pop() { throw new UnsupportedOperationException(); }
}
