package net.minecraft.data.loottable;

import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Lifecycle;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.registry.*;
import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.entry.RegistryEntryInfo;
import java.util.Optional;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.context.ContextType;
import net.minecraft.util.math.random.RandomSeed;
import net.minecraft.util.math.random.RandomSequence;
import org.slf4j.Logger;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class LootTableProvider implements DataProvider {
	private static Logger LOGGER;
	private DataOutput.PathResolver pathResolver;
	private Set<RegistryKey<LootTable>> lootTableIds;
	private List<LootTableProvider.LootTypeGenerator> lootTypeGenerators;
	private CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
	public LootTableProvider(DataOutput output, Set<RegistryKey<LootTable>> lootTableIds, List<LootTableProvider.LootTypeGenerator> lootTypeGenerators, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<?> run(DataWriter writer, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private static Identifier getId(RegistryKey<LootTable> lootTableKey) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public record LootTypeGenerator(Function<RegistryWrapper.WrapperLookup, LootTableGenerator> provider, ContextType paramSet) {
	}
	public record MissingTableError(RegistryKey<LootTable> id) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public LootTableProvider() {}
}
