package net.minecraft.util.collection;

import com.google.common.collect.Lists;
import org.jspecify.annotations.Nullable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class DefaultedList<E> extends AbstractList<E> {
	private List<E> delegate;
	private E initialElement;
	public static <E>DefaultedList<E> of() { throw new UnsupportedOperationException(); }
	public static <E>DefaultedList<E> ofSize(int size) { throw new UnsupportedOperationException(); }
	public static <E>DefaultedList<E> ofSize(int size, E defaultValue) { throw new UnsupportedOperationException(); }
	public static <E>DefaultedList<E> copyOf(E defaultValue, E... values) { throw new UnsupportedOperationException(); }
	public DefaultedList(List<E> delegate, E initialElement) { throw new UnsupportedOperationException(); }
	public E get(int index) { throw new UnsupportedOperationException(); }
	public E set(int index, E element) { throw new UnsupportedOperationException(); }
	public void add(int index, E element) { throw new UnsupportedOperationException(); }
	public E remove(int index) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public DefaultedList() {}
}
