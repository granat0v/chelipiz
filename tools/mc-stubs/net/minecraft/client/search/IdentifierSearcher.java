package net.minecraft.client.search;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Stream;

public interface IdentifierSearcher<T> {
	static <T>IdentifierSearcher<T> of() { throw new UnsupportedOperationException(); }
	static <T>IdentifierSearcher<T> of(List<T> values, Function<T, Stream<Identifier>> identifiersGetter) { throw new UnsupportedOperationException(); }
	List<T> searchNamespace(String namespace);
	List<T> searchPath(String path);
}
