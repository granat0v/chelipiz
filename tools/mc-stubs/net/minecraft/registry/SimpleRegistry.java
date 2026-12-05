package net.minecraft.registry;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Iterators;
import com.mojang.serialization.Lifecycle;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2IntMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

public class SimpleRegistry<T> implements MutableRegistry<T> {
	private static int INITIAL_CAPACITY;
	private RegistryKey<? extends Registry<T>> key;
	private ObjectList<RegistryEntry.Reference<T>> rawIdToEntry;
	private Reference2IntMap<T> entryToRawId;
	private Map<Identifier, RegistryEntry.Reference<T>> idToEntry;
	private Map<RegistryKey<T>, RegistryEntry.Reference<T>> keyToEntry;
	private Map<T, RegistryEntry.Reference<T>> valueToEntry;
	private Map<RegistryKey<T>, RegistryEntryInfo> keyToEntryInfo;
	private Map<TagKey<T>, RegistryEntryList.Named<T>> tags;
	private Lifecycle lifecycle;
	public SimpleRegistry.TagLookup<T> tagLookup;
	private boolean frozen;
	private Map<T, RegistryEntry.Reference<T>> intrusiveValueToEntry;
	public Stream<RegistryEntryList.Named<T>> getTags() { throw new UnsupportedOperationException(); }
	public SimpleRegistry(RegistryKey<? extends Registry<T>> key, Lifecycle lifecycle) { throw new UnsupportedOperationException(); }
	public SimpleRegistry(RegistryKey<? extends Registry<T>> key, Lifecycle lifecycle, boolean intrusive) { throw new UnsupportedOperationException(); }
	public RegistryKey<? extends Registry<T>> getKey() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	private void assertNotFrozen() { throw new UnsupportedOperationException(); }
	private void assertNotFrozen(RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<T> add(RegistryKey<T> registryKey, T value, RegistryEntryInfo info) { throw new UnsupportedOperationException(); }
	public Identifier getId(T value) { throw new UnsupportedOperationException(); }
	public Optional<RegistryKey<T>> getKey(T entry) { throw new UnsupportedOperationException(); }
	public int getRawId(T value) { throw new UnsupportedOperationException(); }
	public T get(RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
	public T get(int index) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry.Reference<T>> getEntry(int rawId) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry.Reference<T>> getEntry(Identifier id) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry.Reference<T>> getDefaultEntry() { throw new UnsupportedOperationException(); }
	public RegistryEntry<T> getEntry(T value) { throw new UnsupportedOperationException(); }
	RegistryEntry.Reference<T> getOrCreateEntry(RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntryInfo> getEntryInfo(RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
	public Lifecycle getLifecycle() { throw new UnsupportedOperationException(); }
	public Iterator<T> iterator() { throw new UnsupportedOperationException(); }
	public T get(Identifier id) { throw new UnsupportedOperationException(); }
	private static <T>T getValue(RegistryEntry.Reference<T> entry) { throw new UnsupportedOperationException(); }
	public Set<Identifier> getIds() { throw new UnsupportedOperationException(); }
	public Set<RegistryKey<T>> getKeys() { throw new UnsupportedOperationException(); }
	public Set<Entry<RegistryKey<T>, T>> getEntrySet() { throw new UnsupportedOperationException(); }
	public Stream<RegistryEntry.Reference<T>> streamEntries() { throw new UnsupportedOperationException(); }
	public Stream<RegistryEntryList.Named<T>> streamTags() { throw new UnsupportedOperationException(); }
	RegistryEntryList.Named<T> getTag(TagKey<T> tagKey) { throw new UnsupportedOperationException(); }
	private RegistryEntryList.Named<T> createNamedEntryList(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry.Reference<T>> getRandom(Random random) { throw new UnsupportedOperationException(); }
	public boolean containsId(Identifier id) { throw new UnsupportedOperationException(); }
	public boolean contains(RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
	public Registry<T> freeze() { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<T> createEntry(T value) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	private RegistryEntry.Reference<T> ensureTagable(TagKey<T> tagKey, RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
	public void setEntries(TagKey<T> tag, List<RegistryEntry<T>> entries) { throw new UnsupportedOperationException(); }
	void refreshTags() { throw new UnsupportedOperationException(); }
	public void resetTagEntries() { throw new UnsupportedOperationException(); }
	public RegistryEntryLookup<T> createMutableRegistryLookup() { throw new UnsupportedOperationException(); }
	public Registry.PendingTagLoad<T> startTagReload(TagGroupLoader.RegistryTags<T> tags) { throw new UnsupportedOperationException(); }
	interface TagLookup<T> {
		static <T>SimpleRegistry.TagLookup<T> ofUnbound() { throw new UnsupportedOperationException(); }
		static <T>SimpleRegistry.TagLookup<T> fromMap(Map<TagKey<T>, RegistryEntryList.Named<T>> map) { throw new UnsupportedOperationException(); }
		boolean isBound();
		Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> key);
		void forEach(BiConsumer<? super TagKey<T>, ? super RegistryEntryList.Named<T>> consumer);
		Stream<RegistryEntryList.Named<T>> stream();
	}
	public SimpleRegistry() {}
}
