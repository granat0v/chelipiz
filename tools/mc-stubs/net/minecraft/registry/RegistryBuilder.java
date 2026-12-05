package net.minecraft.registry;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.entry.RegistryEntryOwner;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RegistryBuilder {
	private List<RegistryInfo<?>> registries;
	static <T>RegistryEntryLookup<T> toLookup(RegistryWrapper.Impl<T> wrapper) { throw new UnsupportedOperationException(); }
	static <T>RegistryWrapper.Impl<T> createWrapper(RegistryKey<? extends Registry<? extends T>> registryRef, Lifecycle lifecycle, RegistryEntryOwner<T> owner, Map<RegistryKey<T>, RegistryEntry.Reference<T>> entries) { throw new UnsupportedOperationException(); }
	public <T>RegistryBuilder addRegistry(RegistryKey<? extends Registry<T>> registryRef, Lifecycle lifecycle, BootstrapFunction<T> bootstrapFunction) { throw new UnsupportedOperationException(); }
	public <T>RegistryBuilder addRegistry(RegistryKey<? extends Registry<T>> registryRef, BootstrapFunction<T> bootstrapFunction) { throw new UnsupportedOperationException(); }
	private Registries createBootstrappedRegistries(DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	private static RegistryWrapper.WrapperLookup createWrapperLookup(AnyOwner entryOwner, DynamicRegistryManager registryManager, Stream<RegistryWrapper.Impl<?>> wrappers) { throw new UnsupportedOperationException(); }
	public RegistryWrapper.WrapperLookup createWrapperLookup(DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	private RegistryWrapper.WrapperLookup createFullWrapperLookup(DynamicRegistryManager registryManager, RegistryWrapper.WrapperLookup base, RegistryCloner.CloneableRegistries cloneableRegistries, Map<RegistryKey<? extends Registry<?>>, InitializedRegistry<?>> initializedRegistries, RegistryWrapper.WrapperLookup patches) { throw new UnsupportedOperationException(); }
	private <T>RegistryWrapper.Impl<T> applyPatches(RegistryEntryOwner<T> owner, RegistryCloner.CloneableRegistries cloneableRegistries, RegistryKey<? extends Registry<? extends T>> registryRef, RegistryWrapper.WrapperLookup patches, RegistryWrapper.WrapperLookup base, MutableObject<RegistryWrapper.WrapperLookup> lazyWrapper) { throw new UnsupportedOperationException(); }
	public FullPatchesRegistriesPair createWrapperLookup(DynamicRegistryManager baseRegistryManager, RegistryWrapper.WrapperLookup registries, RegistryCloner.CloneableRegistries cloneableRegistries) { throw new UnsupportedOperationException(); }
	static class AnyOwner implements RegistryEntryOwner<Object> {
		public <T>RegistryEntryOwner<T> downcast() { throw new UnsupportedOperationException(); }
	}
	public interface BootstrapFunction<T> {
		void run(Registerable<T> registerable);
	}
	record EntryAssociatedValue<T>(RegisteredValue<T> value, Optional<RegistryEntry.Reference<T>> entry) {
	}
	abstract static class EntryListCreatingLookup<T> implements RegistryEntryLookup<T> {
		protected RegistryEntryOwner<T> entryOwner;
		public EntryListCreatingLookup(RegistryEntryOwner<T> entryOwner) { throw new UnsupportedOperationException(); }
		public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) { throw new UnsupportedOperationException(); }
		public EntryListCreatingLookup() {}
	}
	public record FullPatchesRegistriesPair(RegistryWrapper.WrapperLookup full, RegistryWrapper.WrapperLookup patches) {
	}
	record InitializedRegistry<T>(RegistryKey<? extends Registry<? extends T>> key, Lifecycle lifecycle, Map<RegistryKey<T>, EntryAssociatedValue<T>> values) {
		public RegistryWrapper.Impl<T> toWrapper(AnyOwner anyOwner) { throw new UnsupportedOperationException(); }
	}
	static class LazyReferenceEntry<T> extends RegistryEntry.Reference<T> {
		public Supplier<T> supplier;
		public LazyReferenceEntry(RegistryEntryOwner<T> owner, RegistryKey<T> key) { throw new UnsupportedOperationException(); }
		public void setValue(T value) { throw new UnsupportedOperationException(); }
		public T value() { throw new UnsupportedOperationException(); }
		public LazyReferenceEntry() {}
	}
	record RegisteredValue<T>(T value, Lifecycle lifecycle) {
	}
	record Registries(AnyOwner owner, StandAloneEntryCreatingLookup lookup, Map<Identifier, RegistryEntryLookup<?>> registries, Map<RegistryKey<?>, RegisteredValue<?>> registeredValues, List<RuntimeException> errors) {
		public static Registries of(DynamicRegistryManager dynamicRegistryManager, Stream<RegistryKey<? extends Registry<?>>> registryRefs) { throw new UnsupportedOperationException(); }
		public <T>Registerable<T> createRegisterable() { throw new UnsupportedOperationException(); }
		public void checkOrphanedValues() { throw new UnsupportedOperationException(); }
		public void checkUnreferencedKeys() { throw new UnsupportedOperationException(); }
		public void throwErrors() { throw new UnsupportedOperationException(); }
	}
	record RegistryInfo<T>(RegistryKey<? extends Registry<T>> key, Lifecycle lifecycle, BootstrapFunction<T> bootstrap) {
		void runBootstrap(Registries registries) { throw new UnsupportedOperationException(); }
		public InitializedRegistry<T> init(Registries registries) { throw new UnsupportedOperationException(); }
	}
	static class StandAloneEntryCreatingLookup extends EntryListCreatingLookup<Object> {
		public Map<RegistryKey<Object>, RegistryEntry.Reference<Object>> keysToEntries;
		public StandAloneEntryCreatingLookup(RegistryEntryOwner<Object> registryEntryOwner) { throw new UnsupportedOperationException(); }
		public Optional<RegistryEntry.Reference<Object>> getOptional(RegistryKey<Object> key) { throw new UnsupportedOperationException(); }
		<T>RegistryEntry.Reference<T> getOrCreate(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
		public StandAloneEntryCreatingLookup() {}
	}
	static class UntaggedDelegatingLookup<T> extends UntaggedLookup<T> implements RegistryWrapper.Impl.Delegating<T> {
		private RegistryWrapper.Impl<T> base;
		public UntaggedDelegatingLookup(RegistryEntryOwner<T> entryOwner, RegistryWrapper.Impl<T> base) { throw new UnsupportedOperationException(); }
		public RegistryWrapper.Impl<T> getBase() { throw new UnsupportedOperationException(); }
		public UntaggedDelegatingLookup() {}
	}
	abstract static class UntaggedLookup<T> extends EntryListCreatingLookup<T> implements RegistryWrapper.Impl<T> {
		public UntaggedLookup(RegistryEntryOwner<T> registryEntryOwner) { throw new UnsupportedOperationException(); }
		public Stream<RegistryEntryList.Named<T>> getTags() { throw new UnsupportedOperationException(); }
		public UntaggedLookup() {}
	}
}
