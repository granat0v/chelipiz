package net.minecraft.resource;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class DependencyTracker<K, V> {
	private Map<K, V> underlying;
	public DependencyTracker<K, V> add(K key, V value) { throw new UnsupportedOperationException(); }
	private void traverse(Multimap<K, K> parentChild, Set<K> visited, K rootKey, BiConsumer<K, V> callback) { throw new UnsupportedOperationException(); }
	private static <K>boolean containsReverseDependency(Multimap<K, K> dependencies, K key, K dependency) { throw new UnsupportedOperationException(); }
	private static <K>void addDependency(Multimap<K, K> dependencies, K key, K dependency) { throw new UnsupportedOperationException(); }
	public void traverse(BiConsumer<K, V> callback) { throw new UnsupportedOperationException(); }
	public interface Dependencies<K> {
		void forDependencies(Consumer<K> callback);
		void forOptionalDependencies(Consumer<K> callback);
	}
}
