package net.minecraft.util.collection;

import it.unimi.dsi.fastutil.objects.ObjectArrays;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class SortedArraySet<T> extends AbstractSet<T> {
	private static int DEFAULT_CAPACITY;
	private Comparator<T> comparator;
	public T[] elements;
	public int size;
	public SortedArraySet(int initialCapacity, Comparator<T> comparator) { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>SortedArraySet<T> create() { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>SortedArraySet<T> create(int initialCapacity) { throw new UnsupportedOperationException(); }
	public static <T>SortedArraySet<T> create(Comparator<T> comparator) { throw new UnsupportedOperationException(); }
	public static <T>SortedArraySet<T> create(Comparator<T> comparator, int initialCapacity) { throw new UnsupportedOperationException(); }
	private static <T>T[] cast(Object[] array) { throw new UnsupportedOperationException(); }
	private int binarySearch(T object) { throw new UnsupportedOperationException(); }
	private static int insertionPoint(int binarySearchResult) { throw new UnsupportedOperationException(); }
	public boolean add(T object) { throw new UnsupportedOperationException(); }
	private void ensureCapacity(int minCapacity) { throw new UnsupportedOperationException(); }
	private void add(T object, int index) { throw new UnsupportedOperationException(); }
	void remove(int index) { throw new UnsupportedOperationException(); }
	private T get(int index) { throw new UnsupportedOperationException(); }
	public T addAndGet(T object) { throw new UnsupportedOperationException(); }
	public boolean remove(Object object) { throw new UnsupportedOperationException(); }
	public T getIfContains(T object) { throw new UnsupportedOperationException(); }
	public T first() { throw new UnsupportedOperationException(); }
	public T last() { throw new UnsupportedOperationException(); }
	public boolean contains(Object object) { throw new UnsupportedOperationException(); }
	public Iterator<T> iterator() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public Object[] toArray() { throw new UnsupportedOperationException(); }
	public <U>U[] toArray(U[] array) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	class SetIterator implements Iterator<T> {
		private int nextIndex;
		private int lastIndex;
		public boolean hasNext() { throw new UnsupportedOperationException(); }
		public T next() { throw new UnsupportedOperationException(); }
		public void remove() { throw new UnsupportedOperationException(); }
	}
	public SortedArraySet() {}
}
