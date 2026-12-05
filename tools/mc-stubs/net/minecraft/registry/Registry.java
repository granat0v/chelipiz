package net.minecraft.registry;

import com.mojang.datafixers.DataFixUtils;
import com.mojang.serialization.*;
import net.fabricmc.fabric.api.event.registry.FabricRegistry;
import net.minecraft.registry.entry.RegistryEntry;
import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.entry.RegistryEntryInfo;
import java.util.Optional;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.Iterator;
import java.util.function.Function;
import java.util.List;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public interface Registry<T> extends Keyable, RegistryWrapper.Impl<T>, IndexedIterable<T>, FabricRegistry {
	RegistryKey<? extends Registry<T>> getKey();
	default Codec<T> getCodec() { throw new UnsupportedOperationException(); }
	default Codec<RegistryEntry<T>> getEntryCodec() { throw new UnsupportedOperationException(); }
	private Codec<RegistryEntry.Reference<T>> getReferenceEntryCodec() { throw new UnsupportedOperationException(); }
	private DataResult<RegistryEntry.Reference<T>> validateReference(RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
	default <U>Stream<U> keys(DynamicOps<U> ops) { throw new UnsupportedOperationException(); }
	Identifier getId(T value);
	Optional<RegistryKey<T>> getKey(T entry);
	int getRawId(T value);
	T get(RegistryKey<T> key);
	T get(Identifier id);
	Optional<RegistryEntryInfo> getEntryInfo(RegistryKey<T> key);
	default Optional<T> getOptionalValue(Identifier id) { throw new UnsupportedOperationException(); }
	default Optional<T> getOptionalValue(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
	Optional<RegistryEntry.Reference<T>> getDefaultEntry();
	default T getValueOrThrow(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
	Set<Identifier> getIds();
	Set<Entry<RegistryKey<T>, T>> getEntrySet();
	Set<RegistryKey<T>> getKeys();
	Optional<RegistryEntry.Reference<T>> getRandom(Random random);
	default Stream<T> stream() { throw new UnsupportedOperationException(); }
	boolean containsId(Identifier id);
	boolean contains(RegistryKey<T> key);
	static <T>T register(Registry<? super T> registry, String id, T entry) { throw new UnsupportedOperationException(); }
	static <V, T extends V>T register(Registry<V> registry, Identifier id, T entry) { throw new UnsupportedOperationException(); }
	static <V, T extends V>T register(Registry<V> registry, RegistryKey<V> key, T entry) { throw new UnsupportedOperationException(); }
	static <R, T extends R>RegistryEntry.Reference<T> registerReference(Registry<R> registry, RegistryKey<R> key, T entry) { throw new UnsupportedOperationException(); }
	static <R, T extends R>RegistryEntry.Reference<T> registerReference(Registry<R> registry, Identifier id, T entry) { throw new UnsupportedOperationException(); }
	Registry<T> freeze();
	RegistryEntry.Reference<T> createEntry(T value);
	Optional<RegistryEntry.Reference<T>> getEntry(int rawId);
	Optional<RegistryEntry.Reference<T>> getEntry(Identifier id);
	RegistryEntry<T> getEntry(T value);
	default Iterable<RegistryEntry<T>> iterateEntries(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	Stream<RegistryEntryList.Named<T>> streamTags();
	default IndexedIterable<RegistryEntry<T>> getIndexedEntries() { throw new UnsupportedOperationException(); }
	Registry.PendingTagLoad<T> startTagReload(TagGroupLoader.RegistryTags<T> tags);
	interface PendingTagLoad<T> {
		RegistryKey<? extends Registry<? extends T>> getKey();
		RegistryWrapper.Impl<T> getLookup();
		void apply();
		int size();
	}
}
