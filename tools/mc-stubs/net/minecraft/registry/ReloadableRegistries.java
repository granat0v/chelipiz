package net.minecraft.registry;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import net.minecraft.loot.LootDataType;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.resource.JsonDataLoader;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Stream;

public class ReloadableRegistries {
	private static Logger LOGGER;
	private static RegistryEntryInfo DEFAULT_REGISTRY_ENTRY_INFO;
	public static CompletableFuture<ReloadableRegistries.ReloadResult> reload(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, List<Registry.PendingTagLoad<?>> pendingTagLoads, ResourceManager resourceManager, Executor prepareExecutor) { throw new UnsupportedOperationException(); }
	private static <T>CompletableFuture<MutableRegistry<?>> prepare(LootDataType<T> type, RegistryOps<JsonElement> ops, ResourceManager resourceManager, Executor prepareExecutor) { throw new UnsupportedOperationException(); }
	private static ReloadableRegistries.ReloadResult toResult(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, RegistryWrapper.WrapperLookup nonReloadables, List<MutableRegistry<?>> registries) { throw new UnsupportedOperationException(); }
	private static RegistryWrapper.WrapperLookup concat(RegistryWrapper.WrapperLookup first, RegistryWrapper.WrapperLookup second) { throw new UnsupportedOperationException(); }
	private static void validate(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private static CombinedDynamicRegistries<ServerDynamicRegistryType> with(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, List<MutableRegistry<?>> registries) { throw new UnsupportedOperationException(); }
	private static <T>void validateLootData(LootTableReporter reporter, LootDataType<T> lootDataType, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static class Lookup {
		private RegistryWrapper.WrapperLookup registries;
		public Lookup(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
		public RegistryWrapper.WrapperLookup createRegistryLookup() { throw new UnsupportedOperationException(); }
		public LootTable getLootTable(RegistryKey<LootTable> key) { throw new UnsupportedOperationException(); }
		public Lookup() {}
	}
	public record ReloadResult(CombinedDynamicRegistries<ServerDynamicRegistryType> layers, RegistryWrapper.WrapperLookup lookupWithUpdatedTags) {
	}
}
