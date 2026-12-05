package net.minecraft.registry;

import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface DynamicRegistryManager extends RegistryWrapper.WrapperLookup {
	public static final Logger LOGGER = null;
	public static final DynamicRegistryManager.Immutable EMPTY = null;
	<E>Optional<Registry<E>> getOptional(RegistryKey<? extends Registry<? extends E>> registryRef);
	default <E>Registry<E> getOrThrow(RegistryKey<? extends Registry<? extends E>> key) { throw new UnsupportedOperationException(); }
	Stream<DynamicRegistryManager.Entry<?>> streamAllRegistries();
	default Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() { throw new UnsupportedOperationException(); }
	static DynamicRegistryManager.Immutable of(Registry<? extends Registry<?>> registries) { throw new UnsupportedOperationException(); }
	default DynamicRegistryManager.Immutable toImmutable() { throw new UnsupportedOperationException(); }
	record Entry<T>(RegistryKey<? extends Registry<T>> key, Registry<T> value) {
		private static <T, R extends Registry<? extends T>>DynamicRegistryManager.Entry<T> of(Map.Entry<? extends RegistryKey<? extends Registry<?>>, R> entry) { throw new UnsupportedOperationException(); }
		private static <T>DynamicRegistryManager.Entry<T> of(RegistryKey<? extends Registry<?>> key, Registry<?> value) { throw new UnsupportedOperationException(); }
		private DynamicRegistryManager.Entry<T> freeze() { throw new UnsupportedOperationException(); }
	}
	interface Immutable extends DynamicRegistryManager {
	}
	class ImmutableImpl implements DynamicRegistryManager {
		private Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>> registries;
		public ImmutableImpl(List<? extends Registry<?>> registries) { throw new UnsupportedOperationException(); }
		public ImmutableImpl(Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>> registries) { throw new UnsupportedOperationException(); }
		public ImmutableImpl(Stream<DynamicRegistryManager.Entry<?>> entryStream) { throw new UnsupportedOperationException(); }
		public <E>Optional<Registry<E>> getOptional(RegistryKey<? extends Registry<? extends E>> registryRef) { throw new UnsupportedOperationException(); }
		public Stream<DynamicRegistryManager.Entry<?>> streamAllRegistries() { throw new UnsupportedOperationException(); }
		public ImmutableImpl() {}
	}
}
