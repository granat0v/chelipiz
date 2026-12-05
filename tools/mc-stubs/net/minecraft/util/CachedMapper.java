package net.minecraft.util;

import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Function;

public class CachedMapper<K, V> {
	private Function<K, V> mapper;
	private K cachedInput;
	private V cachedOutput;
	public CachedMapper(Function<K, V> mapper) { throw new UnsupportedOperationException(); }
	public V map(K input) { throw new UnsupportedOperationException(); }
	public CachedMapper() {}
}
