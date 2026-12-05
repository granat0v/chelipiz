package net.minecraft.client.search;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Stream;

public interface SearchProvider<T> {
	static <T>SearchProvider<T> empty() { throw new UnsupportedOperationException(); }
	static <T>SearchProvider<T> plainText(List<T> list, Function<T, Stream<String>> function) { throw new UnsupportedOperationException(); }
	List<T> findAll(String text);
}
