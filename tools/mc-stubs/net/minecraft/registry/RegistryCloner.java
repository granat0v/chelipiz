package net.minecraft.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JavaOps;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;

public class RegistryCloner<T> {
	private Codec<T> elementCodec;
	public RegistryCloner(Codec<T> elementCodec) { throw new UnsupportedOperationException(); }
	public T clone(T value, RegistryWrapper.WrapperLookup subsetRegistry, RegistryWrapper.WrapperLookup fullRegistry) { throw new UnsupportedOperationException(); }
	public static class CloneableRegistries {
		private Map<RegistryKey<? extends Registry<?>>, RegistryCloner<?>> registries;
		public <T>RegistryCloner.CloneableRegistries add(RegistryKey<? extends Registry<? extends T>> registryRef, Codec<T> elementCodec) { throw new UnsupportedOperationException(); }
		public <T>RegistryCloner<T> get(RegistryKey<? extends Registry<? extends T>> registryRef) { throw new UnsupportedOperationException(); }
	}
	public RegistryCloner() {}
}
