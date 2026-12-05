package net.minecraft.component;

import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.fabricmc.fabric.api.item.v1.FabricComponentMapBuilder;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public interface ComponentMap extends Iterable<Component<?>>, ComponentsAccess {
	public static final int STREAM_SPLITERATOR_CHARACTERISTICS = 0;
	public static final int HASH_MAP_THRESHOLD = 0;
	public static final ComponentMap EMPTY = null;
	public static final Codec<ComponentMap> CODEC = null;
	static Codec<ComponentMap> createCodec(Codec<ComponentType<?>> componentTypeCodec) { throw new UnsupportedOperationException(); }
	static Codec<ComponentMap> createCodecFromValueMap(Codec<Map<ComponentType<?>, Object>> typeToValueMapCodec) { throw new UnsupportedOperationException(); }
	static ComponentMap of(ComponentMap base, ComponentMap overrides) { throw new UnsupportedOperationException(); }
	static ComponentMap.Builder builder() { throw new UnsupportedOperationException(); }
	Set<ComponentType<?>> getTypes();
	default boolean contains(ComponentType<?> type) { throw new UnsupportedOperationException(); }
	default Iterator<Component<?>> iterator() { throw new UnsupportedOperationException(); }
	default Stream<Component<?>> stream() { throw new UnsupportedOperationException(); }
	default int size() { throw new UnsupportedOperationException(); }
	default boolean isEmpty() { throw new UnsupportedOperationException(); }
	default ComponentMap filtered(Predicate<ComponentType<?>> predicate) { throw new UnsupportedOperationException(); }
	class Builder implements FabricComponentMapBuilder {
		private Reference2ObjectMap<ComponentType<?>, Object> components;
		public Builder() { throw new UnsupportedOperationException(); }
		public <T>ComponentMap.Builder add(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
		<T>void put(ComponentType<T> type, Object value) { throw new UnsupportedOperationException(); }
		public ComponentMap.Builder addAll(ComponentMap componentSet) { throw new UnsupportedOperationException(); }
		public ComponentMap build() { throw new UnsupportedOperationException(); }
		private static ComponentMap build(Map<ComponentType<?>, Object> components) { throw new UnsupportedOperationException(); }
		record SimpleComponentMap(Reference2ObjectMap<ComponentType<?>, Object> map) implements ComponentMap {
			public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
			public boolean contains(ComponentType<?> type) { throw new UnsupportedOperationException(); }
			public Set<ComponentType<?>> getTypes() { throw new UnsupportedOperationException(); }
			public Iterator<Component<?>> iterator() { throw new UnsupportedOperationException(); }
			public int size() { throw new UnsupportedOperationException(); }
			public String toString() { throw new UnsupportedOperationException(); }
		}
	}
}
