package net.minecraft.registry;

import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.entry.RegistryEntry;

public interface Registerable<T> {
	RegistryEntry.Reference<T> register(RegistryKey<T> key, T value, Lifecycle lifecycle);
	default RegistryEntry.Reference<T> register(RegistryKey<T> key, T value) { throw new UnsupportedOperationException(); }
	<S>RegistryEntryLookup<S> getRegistryLookup(RegistryKey<? extends Registry<? extends S>> registryRef);
}
