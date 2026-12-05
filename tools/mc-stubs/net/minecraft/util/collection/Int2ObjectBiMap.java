package net.minecraft.util.collection;

import com.google.common.base.Predicates;
import com.google.common.collect.Iterators;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Iterator;

public class Int2ObjectBiMap<K> implements IndexedIterable<K> {
	private static int ABSENT;
	private static float LOAD_FACTOR;
	private K[] values;
	private int[] ids;
	private K[] idToValues;
	private int nextId;
	private int size;
	public Int2ObjectBiMap(int capacity) { throw new UnsupportedOperationException(); }
	public Int2ObjectBiMap(K[] values, int[] ids, K[] idToValues, int nextId, int size) { throw new UnsupportedOperationException(); }
	public static <A>Int2ObjectBiMap<A> create(int expectedSize) { throw new UnsupportedOperationException(); }
	public int getRawId(K value) { throw new UnsupportedOperationException(); }
	public K get(int index) { throw new UnsupportedOperationException(); }
	private int getIdFromIndex(int index) { throw new UnsupportedOperationException(); }
	public boolean contains(K value) { throw new UnsupportedOperationException(); }
	public boolean containsKey(int index) { throw new UnsupportedOperationException(); }
	public int add(K value) { throw new UnsupportedOperationException(); }
	private int nextId() { throw new UnsupportedOperationException(); }
	private void resize(int newCapacity) { throw new UnsupportedOperationException(); }
	public void put(K value, int id) { throw new UnsupportedOperationException(); }
	private int getIdealIndex(K value) { throw new UnsupportedOperationException(); }
	private int findIndex(K value, int startIndex) { throw new UnsupportedOperationException(); }
	private int findFree(int startIndex) { throw new UnsupportedOperationException(); }
	public Iterator<K> iterator() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public Int2ObjectBiMap<K> copy() { throw new UnsupportedOperationException(); }
	public Int2ObjectBiMap() {}
}
