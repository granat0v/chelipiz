package net.minecraft.registry;

import com.mojang.serialization.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.entry.RegistryEntryOwner;
import net.minecraft.registry.tag.TagKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ContextSwappableRegistryLookup implements RegistryEntryLookup.RegistryLookup {
	public RegistryWrapper.WrapperLookup delegate;
	public EntryLookupImpl entryLookupImpl;
	public Map<RegistryKey<Object>, RegistryEntry.Reference<Object>> entries;
	public Map<TagKey<Object>, RegistryEntryList.Named<Object>> tags;
	public ContextSwappableRegistryLookup(RegistryWrapper.WrapperLookup delegate) { throw new UnsupportedOperationException(); }
	public <T>Optional<? extends RegistryEntryLookup<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) { throw new UnsupportedOperationException(); }
	public <V>RegistryOps<V> createRegistryOps(DynamicOps<V> delegateOps) { throw new UnsupportedOperationException(); }
	public ContextSwapper createContextSwapper() { throw new UnsupportedOperationException(); }
	public boolean hasEntries() { throw new UnsupportedOperationException(); }
	class EntryLookupImpl implements RegistryEntryLookup<Object>, RegistryEntryOwner<Object> {
		public Optional<RegistryEntry.Reference<Object>> getOptional(RegistryKey<Object> key) { throw new UnsupportedOperationException(); }
		public RegistryEntry.Reference<Object> getOrThrow(RegistryKey<Object> key) { throw new UnsupportedOperationException(); }
		private RegistryEntry.Reference<Object> getOrComputeEntry(RegistryKey<Object> key) { throw new UnsupportedOperationException(); }
		public Optional<RegistryEntryList.Named<Object>> getOptional(TagKey<Object> tag) { throw new UnsupportedOperationException(); }
		public RegistryEntryList.Named<Object> getOrThrow(TagKey<Object> tag) { throw new UnsupportedOperationException(); }
		private RegistryEntryList.Named<Object> getOrComputeTag(TagKey<Object> tag) { throw new UnsupportedOperationException(); }
		public <T>RegistryEntryLookup<T> asEntryLookup() { throw new UnsupportedOperationException(); }
		public <T>RegistryEntryOwner<T> asEntryOwner() { throw new UnsupportedOperationException(); }
	}
	public ContextSwappableRegistryLookup() {}
}
