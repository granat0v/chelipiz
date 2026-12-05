package net.minecraft.nbt;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public interface AbstractNbtList extends Iterable<NbtElement>, NbtElement {
	void clear();
	boolean setElement(int index, NbtElement element);
	boolean addElement(int index, NbtElement element);
	NbtElement remove(int index);
	NbtElement get(int index);
	int size();
	default boolean isEmpty() { throw new UnsupportedOperationException(); }
	default Iterator<NbtElement> iterator() { throw new UnsupportedOperationException(); }
	default Stream<NbtElement> stream() { throw new UnsupportedOperationException(); }
}
