package net.minecraft.util.collection;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Reference2IntMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import org.jspecify.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class IdList<T> implements IndexedIterable<T> {
	private int nextId;
	private Reference2IntMap<T> idMap;
	private List<T> list;
	public IdList() { throw new UnsupportedOperationException(); }
	public IdList(int initialSize) { throw new UnsupportedOperationException(); }
	public void set(T value, int id) { throw new UnsupportedOperationException(); }
	public void add(T value) { throw new UnsupportedOperationException(); }
	public int getRawId(T value) { throw new UnsupportedOperationException(); }
	public final T get(int index) { throw new UnsupportedOperationException(); }
	public Iterator<T> iterator() { throw new UnsupportedOperationException(); }
	public boolean containsKey(int index) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
}
