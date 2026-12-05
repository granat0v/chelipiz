package net.minecraft.registry;

public interface RegistryKeyedValue<T, V> {
	V get(RegistryKey<T> registryKey);
	static <T, V>RegistryKeyedValue<T, V> fixed(V value) { throw new UnsupportedOperationException(); }
}
