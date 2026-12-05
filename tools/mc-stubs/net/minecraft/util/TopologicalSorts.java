package net.minecraft.util;

import com.google.common.collect.ImmutableSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

public final class TopologicalSorts {
	public TopologicalSorts() { throw new UnsupportedOperationException(); }
	public static <T>boolean sort(Map<T, Set<T>> successors, Set<T> visited, Set<T> visiting, Consumer<T> reversedOrderConsumer, T current) { throw new UnsupportedOperationException(); }
}
