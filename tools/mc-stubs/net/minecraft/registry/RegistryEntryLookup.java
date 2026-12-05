package net.minecraft.registry;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.random.Random;
import java.util.Optional;

public interface RegistryEntryLookup<T> {
	Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key);
	default RegistryEntry.Reference<T> getOrThrow(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
	Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag);
	default RegistryEntryList.Named<T> getOrThrow(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	default Optional<RegistryEntry<T>> getRandomEntry(TagKey<T> tag, Random random) { throw new UnsupportedOperationException(); }
	interface RegistryLookup {
		<T>Optional<? extends RegistryEntryLookup<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef);
		default <T>RegistryEntryLookup<T> getOrThrow(RegistryKey<? extends Registry<? extends T>> registryRef) { throw new UnsupportedOperationException(); }
		default <T>Optional<RegistryEntry.Reference<T>> getOptionalEntry(RegistryKey<T> registryRef) { throw new UnsupportedOperationException(); }
		default <T>RegistryEntry.Reference<T> getEntryOrThrow(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
	}
}
