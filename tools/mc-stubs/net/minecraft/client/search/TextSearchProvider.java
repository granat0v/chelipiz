package net.minecraft.client.search;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class TextSearchProvider<T> extends IdentifierSearchProvider<T> {
	private SearchProvider<T> textSearcher;
	public TextSearchProvider(Function<T, Stream<String>> textsGetter, Function<T, Stream<Identifier>> identifiersGetter, List<T> values) { throw new UnsupportedOperationException(); }
	protected List<T> search(String text) { throw new UnsupportedOperationException(); }
	protected List<T> search(String namespace, String path) { throw new UnsupportedOperationException(); }
	public TextSearchProvider() {}
}
