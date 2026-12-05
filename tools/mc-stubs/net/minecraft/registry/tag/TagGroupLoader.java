package net.minecraft.registry.tag;

import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.DependencyTracker;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.Reader;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class TagGroupLoader<T> {
	private static Logger LOGGER;
	public EntrySupplier<T> entrySupplier;
	private String dataType;
	public TagGroupLoader(EntrySupplier<T> entrySupplier, String dataType) { throw new UnsupportedOperationException(); }
	public Map<Identifier, List<TrackedEntry>> loadTags(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
	private Either<List<TrackedEntry>, List<T>> resolveAll(TagEntry.ValueGetter<T> valueGetter, List<TrackedEntry> entries) { throw new UnsupportedOperationException(); }
	public Map<Identifier, List<T>> buildGroup(Map<Identifier, List<TrackedEntry>> tags) { throw new UnsupportedOperationException(); }
	public static <T>void loadFromNetwork(TagPacketSerializer.Serialized tags, MutableRegistry<T> registry) { throw new UnsupportedOperationException(); }
	public static List<Registry.PendingTagLoad<?>> startReload(ResourceManager resourceManager, DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	public static <T>void loadInitial(ResourceManager resourceManager, MutableRegistry<T> registry) { throw new UnsupportedOperationException(); }
	private static <T>Map<TagKey<T>, List<RegistryEntry<T>>> toTagKeyedMap(RegistryKey<? extends Registry<T>> registryRef, Map<Identifier, List<RegistryEntry<T>>> tags) { throw new UnsupportedOperationException(); }
	private static <T>Optional<Registry.PendingTagLoad<T>> startReload(ResourceManager resourceManager, Registry<T> registry) { throw new UnsupportedOperationException(); }
	public static List<RegistryWrapper.Impl<?>> collectRegistries(DynamicRegistryManager.Immutable registryManager, List<Registry.PendingTagLoad<?>> tagLoads) { throw new UnsupportedOperationException(); }
	private static Registry.PendingTagLoad<?> find(List<Registry.PendingTagLoad<?>> pendingTags, RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
	public interface EntrySupplier<T> {
		Optional<? extends T> get(Identifier id, boolean required);
		static <T>EntrySupplier<? extends RegistryEntry<T>> forReload(Registry<T> registry) { throw new UnsupportedOperationException(); }
		static <T>EntrySupplier<RegistryEntry<T>> forInitial(MutableRegistry<T> registry) { throw new UnsupportedOperationException(); }
	}
	public record RegistryTags<T>(RegistryKey<? extends Registry<T>> key, Map<TagKey<T>, List<RegistryEntry<T>>> tags) {
	}
	record TagDependencies(List<TrackedEntry> entries) implements DependencyTracker.Dependencies<Identifier> {
		public void forDependencies(Consumer<Identifier> callback) { throw new UnsupportedOperationException(); }
		public void forOptionalDependencies(Consumer<Identifier> callback) { throw new UnsupportedOperationException(); }
	}
	public record TrackedEntry(TagEntry entry, String source) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public TagGroupLoader() {}
}
