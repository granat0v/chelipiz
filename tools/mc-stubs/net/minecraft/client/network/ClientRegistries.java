package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.registry.tag.TagPacketSerializer;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

public class ClientRegistries {
	private ClientRegistries.DynamicRegistries dynamicRegistries;
	private ClientRegistries.Tags tags;
	public void putDynamicRegistry(RegistryKey<? extends Registry<?>> registryRef, List<SerializableRegistries.SerializedRegistryEntry> entries) { throw new UnsupportedOperationException(); }
	public void putTags(Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> tags) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable createRegistryManager(ResourceFactory resourceFactory, DynamicRegistryManager.Immutable registryManager, boolean local) { throw new UnsupportedOperationException(); }
	private DynamicRegistryManager buildFromDynamicRegistries(ResourceFactory resourceFactory, ClientRegistries.DynamicRegistries dynRegistries, boolean local) { throw new UnsupportedOperationException(); }
	private void loadTags(ClientRegistries.Tags tagsToLoad, DynamicRegistryManager.Immutable registryManager, boolean local) { throw new UnsupportedOperationException(); }
	private static <T>Registry.PendingTagLoad<T> startTagReload(DynamicRegistryManager.Immutable registryManager, RegistryKey<? extends Registry<? extends T>> registryRef, TagPacketSerializer.Serialized serialized) { throw new UnsupportedOperationException(); }
	private static void addCrashReportSection(CrashReport report, Map<RegistryKey<? extends Registry<?>>, RegistryLoader.ElementsAndTags> data, List<Registry.PendingTagLoad<?>> pendingTags) { throw new UnsupportedOperationException(); }
	static class DynamicRegistries {
		public Map<RegistryKey<? extends Registry<?>>, List<SerializableRegistries.SerializedRegistryEntry>> dynamicRegistries;
		public void put(RegistryKey<? extends Registry<?>> registryRef, List<SerializableRegistries.SerializedRegistryEntry> entries) { throw new UnsupportedOperationException(); }
	}
	static class Tags {
		private Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> tags;
		public void put(RegistryKey<? extends Registry<?>> registryRef, TagPacketSerializer.Serialized serialized) { throw new UnsupportedOperationException(); }
		public void forEach(BiConsumer<? super RegistryKey<? extends Registry<?>>, ? super TagPacketSerializer.Serialized> consumer) { throw new UnsupportedOperationException(); }
	}
}
