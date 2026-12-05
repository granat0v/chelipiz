package net.minecraft.registry;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryOwner;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.dynamic.ForwardingDynamicOps;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class RegistryOps<T> extends ForwardingDynamicOps<T> {
	private RegistryOps.RegistryInfoGetter registryInfoGetter;
	public static <T>RegistryOps<T> of(DynamicOps<T> delegate, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static <T>RegistryOps<T> of(DynamicOps<T> delegate, RegistryOps.RegistryInfoGetter registryInfoGetter) { throw new UnsupportedOperationException(); }
	public static <T>Dynamic<T> withRegistry(Dynamic<T> dynamic, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public RegistryOps(DynamicOps<T> delegate, RegistryOps.RegistryInfoGetter registryInfoGetter) { throw new UnsupportedOperationException(); }
	public <U>RegistryOps<U> withDelegate(DynamicOps<U> delegate) { throw new UnsupportedOperationException(); }
	public <E>Optional<RegistryEntryOwner<E>> getOwner(RegistryKey<? extends Registry<? extends E>> registryRef) { throw new UnsupportedOperationException(); }
	public <E>Optional<RegistryEntryLookup<E>> getEntryLookup(RegistryKey<? extends Registry<? extends E>> registryRef) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public static <E, O>RecordCodecBuilder<O, RegistryEntryLookup<E>> getEntryLookupCodec(RegistryKey<? extends Registry<? extends E>> registryRef) { throw new UnsupportedOperationException(); }
	public static <E, O>RecordCodecBuilder<O, RegistryEntry.Reference<E>> getEntryCodec(RegistryKey<E> key) { throw new UnsupportedOperationException(); }
	static final class CachedRegistryInfoGetter implements RegistryOps.RegistryInfoGetter {
		private RegistryWrapper.WrapperLookup registries;
		private Map<RegistryKey<? extends Registry<?>>, Optional<? extends RegistryOps.RegistryInfo<?>>> cache;
		public CachedRegistryInfoGetter(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
		public <E>Optional<RegistryOps.RegistryInfo<E>> getRegistryInfo(RegistryKey<? extends Registry<? extends E>> registryRef) { throw new UnsupportedOperationException(); }
		private Optional<RegistryOps.RegistryInfo<Object>> compute(RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public CachedRegistryInfoGetter() {}
	}
	public record RegistryInfo<T>(RegistryEntryOwner<T> owner, RegistryEntryLookup<T> entryLookup, Lifecycle elementsLifecycle) {
		public static <T>RegistryOps.RegistryInfo<T> fromWrapper(RegistryWrapper.Impl<T> wrapper) { throw new UnsupportedOperationException(); }
	}
	public interface RegistryInfoGetter {
		<T>Optional<RegistryOps.RegistryInfo<T>> getRegistryInfo(RegistryKey<? extends Registry<? extends T>> registryRef);
	}
	public RegistryOps() {}
}
