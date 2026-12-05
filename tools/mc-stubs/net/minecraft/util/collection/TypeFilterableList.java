package net.minecraft.util.collection;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraft.util.Util;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class TypeFilterableList<T> extends AbstractCollection<T> {
	private Map<Class<?>, List<T>> elementsByType;
	private Class<T> elementType;
	private List<T> allElements;
	public TypeFilterableList(Class<T> elementType) { throw new UnsupportedOperationException(); }
	public boolean add(T element) { throw new UnsupportedOperationException(); }
	public boolean remove(Object object) { throw new UnsupportedOperationException(); }
	public boolean contains(Object object) { throw new UnsupportedOperationException(); }
	public <S>Collection<S> getAllOfType(Class<S> type) { throw new UnsupportedOperationException(); }
	public Iterator<T> iterator() { throw new UnsupportedOperationException(); }
	public List<T> copy() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public TypeFilterableList() {}
}
