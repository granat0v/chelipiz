package net.minecraft.loot;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.fabric.api.loot.v3.FabricLootTableBuilder;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.loot.function.LootFunctionConsumingBuilder;
import net.minecraft.loot.function.LootFunctionTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.context.ContextType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.slf4j.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public class LootTable {
	private static Logger LOGGER;
	public static Codec<RegistryKey<LootTable>> TABLE_KEY;
	public static ContextType GENERIC;
	public static long DEFAULT_SEED;
	public static Codec<LootTable> CODEC;
	public static Codec<RegistryEntry<LootTable>> ENTRY_CODEC;
	public static LootTable EMPTY;
	private ContextType type;
	private Optional<Identifier> randomSequenceId;
	private List<LootPool> pools;
	private List<LootFunction> functions;
	private BiFunction<ItemStack, LootContext, ItemStack> combinedFunction;
	public LootTable(ContextType type, Optional<Identifier> randomSequenceId, List<LootPool> pools, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	public static Consumer<ItemStack> processStacks(ServerWorld world, Consumer<ItemStack> consumer) { throw new UnsupportedOperationException(); }
	public void generateUnprocessedLoot(LootWorldContext parameters, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public void generateUnprocessedLoot(LootContext context, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public void generateLoot(LootWorldContext parameters, long seed, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public void generateLoot(LootWorldContext parameters, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public void generateLoot(LootContext context, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public ObjectArrayList<ItemStack> generateLoot(LootWorldContext parameters, Random random) { throw new UnsupportedOperationException(); }
	public ObjectArrayList<ItemStack> generateLoot(LootWorldContext parameters, long seed) { throw new UnsupportedOperationException(); }
	public ObjectArrayList<ItemStack> generateLoot(LootWorldContext parameters) { throw new UnsupportedOperationException(); }
	private ObjectArrayList<ItemStack> generateLoot(LootContext context) { throw new UnsupportedOperationException(); }
	public ContextType getType() { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public void supplyInventory(Inventory inventory, LootWorldContext parameters, long seed) { throw new UnsupportedOperationException(); }
	private void spreadStacks(ObjectArrayList<ItemStack> stacks, int freeSlots, Random random) { throw new UnsupportedOperationException(); }
	private List<Integer> getFreeSlots(Inventory inventory, Random random) { throw new UnsupportedOperationException(); }
	public static LootTable.Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder implements LootFunctionConsumingBuilder<LootTable.Builder>, FabricLootTableBuilder {
		private ImmutableList.Builder<LootPool> pools;
		private ImmutableList.Builder<LootFunction> functions;
		private ContextType type;
		private Optional<Identifier> randomSequenceId;
		public LootTable.Builder pool(LootPool.Builder poolBuilder) { throw new UnsupportedOperationException(); }
		public LootTable.Builder type(ContextType type) { throw new UnsupportedOperationException(); }
		public LootTable.Builder randomSequenceId(Identifier randomSequenceId) { throw new UnsupportedOperationException(); }
		public LootTable.Builder apply(LootFunction.Builder builder) { throw new UnsupportedOperationException(); }
		public LootTable.Builder getThisFunctionConsumingBuilder() { throw new UnsupportedOperationException(); }
		public LootTable build() { throw new UnsupportedOperationException(); }
	}
	public LootTable() {}
}
