package net.minecraft.util.collection;

import com.google.common.annotations.VisibleForTesting;
import org.jspecify.annotations.Nullable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public class ArrayListDeque<T> extends AbstractList<T> implements ListDeque<T> {
	private Object[] array;
	private int startIndex;
	private int size;
	public ArrayListDeque() { throw new UnsupportedOperationException(); }
	public ArrayListDeque(int size) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public int getArrayLength() { throw new UnsupportedOperationException(); }
	private int wrap(int index) { throw new UnsupportedOperationException(); }
	public T get(int index) { throw new UnsupportedOperationException(); }
	private static void checkBounds(int start, int end) { throw new UnsupportedOperationException(); }
	private void checkBounds(int index) { throw new UnsupportedOperationException(); }
	private T getRaw(int index) { throw new UnsupportedOperationException(); }
	public T set(int index, T value) { throw new UnsupportedOperationException(); }
	public void add(int index, T value) { throw new UnsupportedOperationException(); }
	private void enlarge() { throw new UnsupportedOperationException(); }
	public T remove(int index) { throw new UnsupportedOperationException(); }
	public boolean removeIf(Predicate<? super T> predicate) { throw new UnsupportedOperationException(); }
	private void copyTo(Object[] dest, int count) { throw new UnsupportedOperationException(); }
	public void replaceAll(UnaryOperator<T> mapper) { throw new UnsupportedOperationException(); }
	public void forEach(Consumer<? super T> consumer) { throw new UnsupportedOperationException(); }
	public void addFirst(T value) { throw new UnsupportedOperationException(); }
	public void addLast(T value) { throw new UnsupportedOperationException(); }
	public boolean offerFirst(T value) { throw new UnsupportedOperationException(); }
	public boolean offerLast(T value) { throw new UnsupportedOperationException(); }
	public T removeFirst() { throw new UnsupportedOperationException(); }
	public T removeLast() { throw new UnsupportedOperationException(); }
	public ListDeque<T> reversed() { throw new UnsupportedOperationException(); }
	public T pollFirst() { throw new UnsupportedOperationException(); }
	public T pollLast() { throw new UnsupportedOperationException(); }
	public T getFirst() { throw new UnsupportedOperationException(); }
	public T getLast() { throw new UnsupportedOperationException(); }
	public T peekFirst() { throw new UnsupportedOperationException(); }
	public T peekLast() { throw new UnsupportedOperationException(); }
	public boolean removeFirstOccurrence(Object value) { throw new UnsupportedOperationException(); }
	public boolean removeLastOccurrence(Object value) { throw new UnsupportedOperationException(); }
	public Iterator<T> descendingIterator() { throw new UnsupportedOperationException(); }
	class IteratorImpl implements Iterator<T> {
		private int currentIndex;
		public boolean hasNext() { throw new UnsupportedOperationException(); }
		public T next() { throw new UnsupportedOperationException(); }
		public void remove() { throw new UnsupportedOperationException(); }
	}
	class ReversedWrapper extends AbstractList<T> implements ListDeque<T> {
		private ArrayListDeque<T> original;
		public ReversedWrapper(ArrayListDeque<T> original) { throw new UnsupportedOperationException(); }
		public ListDeque<T> reversed() { throw new UnsupportedOperationException(); }
		public T getFirst() { throw new UnsupportedOperationException(); }
		public T getLast() { throw new UnsupportedOperationException(); }
		public void addFirst(T object) { throw new UnsupportedOperationException(); }
		public void addLast(T object) { throw new UnsupportedOperationException(); }
		public boolean offerFirst(T value) { throw new UnsupportedOperationException(); }
		public boolean offerLast(T value) { throw new UnsupportedOperationException(); }
		public T pollFirst() { throw new UnsupportedOperationException(); }
		public T pollLast() { throw new UnsupportedOperationException(); }
		public T peekFirst() { throw new UnsupportedOperationException(); }
		public T peekLast() { throw new UnsupportedOperationException(); }
		public T removeFirst() { throw new UnsupportedOperationException(); }
		public T removeLast() { throw new UnsupportedOperationException(); }
		public boolean removeFirstOccurrence(Object value) { throw new UnsupportedOperationException(); }
		public boolean removeLastOccurrence(Object value) { throw new UnsupportedOperationException(); }
		public Iterator<T> descendingIterator() { throw new UnsupportedOperationException(); }
		public int size() { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public boolean contains(Object value) { throw new UnsupportedOperationException(); }
		public T get(int index) { throw new UnsupportedOperationException(); }
		public T set(int index, T value) { throw new UnsupportedOperationException(); }
		public void add(int index, T value) { throw new UnsupportedOperationException(); }
		public T remove(int index) { throw new UnsupportedOperationException(); }
		public int indexOf(Object value) { throw new UnsupportedOperationException(); }
		public int lastIndexOf(Object value) { throw new UnsupportedOperationException(); }
		public List<T> subList(int start, int end) { throw new UnsupportedOperationException(); }
		public Iterator<T> iterator() { throw new UnsupportedOperationException(); }
		public void clear() { throw new UnsupportedOperationException(); }
		private int getReversedIndex(int index) { throw new UnsupportedOperationException(); }
		public ReversedWrapper() {}
	}
}
