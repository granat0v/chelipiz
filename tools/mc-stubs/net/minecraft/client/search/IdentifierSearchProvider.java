package net.minecraft.client.search;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Stream;

public class IdentifierSearchProvider<T> implements SearchProvider<T> {
	protected Comparator<T> lastIndexComparator;
	protected IdentifierSearcher<T> idSearcher;
	public IdentifierSearchProvider(Function<T, Stream<Identifier>> identifiersGetter, List<T> values) { throw new UnsupportedOperationException(); }
	public List<T> findAll(String text) { throw new UnsupportedOperationException(); }
	protected List<T> search(String text) { throw new UnsupportedOperationException(); }
	protected List<T> search(String namespace, String path) { throw new UnsupportedOperationException(); }
	public IdentifierSearchProvider() {}
}
