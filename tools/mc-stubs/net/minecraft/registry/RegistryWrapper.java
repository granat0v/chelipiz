package net.minecraft.registry;

import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.entry.RegistryEntryOwner;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface RegistryWrapper<T> extends RegistryEntryLookup<T> {
	Stream<RegistryEntry.Reference<T>> streamEntries();
	default Stream<RegistryKey<T>> streamKeys() { throw new UnsupportedOperationException(); }
	Stream<RegistryEntryList.Named<T>> getTags();
	default Stream<TagKey<T>> streamTagKeys() { throw new UnsupportedOperationException(); }
	interface Impl<T> extends RegistryWrapper<T>, RegistryEntryOwner<T> {
		RegistryKey<? extends Registry<? extends T>> getKey();
		Lifecycle getLifecycle();
		default RegistryWrapper.Impl<T> withFeatureFilter(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
		default RegistryWrapper.Impl<T> withPredicateFilter(Predicate<T> predicate) { throw new UnsupportedOperationException(); }
		interface Delegating<T> extends RegistryWrapper.Impl<T> {
			RegistryWrapper.Impl<T> getBase();
			default RegistryKey<? extends Registry<? extends T>> getKey() { throw new UnsupportedOperationException(); }
			default Lifecycle getLifecycle() { throw new UnsupportedOperationException(); }
			default Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
			default Stream<RegistryEntry.Reference<T>> streamEntries() { throw new UnsupportedOperationException(); }
			default Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) { throw new UnsupportedOperationException(); }
			default Stream<RegistryEntryList.Named<T>> getTags() { throw new UnsupportedOperationException(); }
		}
	}
	interface WrapperLookup extends RegistryEntryLookup.RegistryLookup {
		Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys();
		default Stream<RegistryWrapper.Impl<?>> stream() { throw new UnsupportedOperationException(); }
		<T>Optional<? extends RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef);
		default <T>RegistryWrapper.Impl<T> getOrThrow(RegistryKey<? extends Registry<? extends T>> registryRef) { throw new UnsupportedOperationException(); }
		default <V>RegistryOps<V> getOps(DynamicOps<V> delegate) { throw new UnsupportedOperationException(); }
		static RegistryWrapper.WrapperLookup of(Stream<RegistryWrapper.Impl<?>> wrappers) { throw new UnsupportedOperationException(); }
		default Lifecycle getLifecycle() { throw new UnsupportedOperationException(); }
	}
}
