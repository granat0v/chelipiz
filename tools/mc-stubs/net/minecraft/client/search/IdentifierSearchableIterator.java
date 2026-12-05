package net.minecraft.client.search;

import com.google.common.collect.AbstractIterator;
import com.google.common.collect.Iterators;
import com.google.common.collect.PeekingIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Comparator;
import java.util.Iterator;

public class IdentifierSearchableIterator<T> extends AbstractIterator<T> {
	private PeekingIterator<T> namespacesIterator;
	private PeekingIterator<T> pathsIterator;
	private Comparator<T> lastIndexComparator;
	public IdentifierSearchableIterator(Iterator<T> namespacesIterator, Iterator<T> pathsIterator, Comparator<T> lastIndexComparator) { throw new UnsupportedOperationException(); }
	protected T computeNext() { throw new UnsupportedOperationException(); }
	public IdentifierSearchableIterator() {}
}
