package net.minecraft.loot;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.loot.v3.FabricLootPoolBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionConsumingBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.entry.LootPoolEntryTypes;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.loot.function.LootFunctionConsumingBuilder;
import net.minecraft.loot.function.LootFunctionTypes;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.apache.commons.lang3.mutable.MutableInt;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class LootPool {
	public static Codec<LootPool> CODEC;
	public List<LootPoolEntry> entries;
	public List<LootCondition> conditions;
	private Predicate<LootContext> predicate;
	public List<LootFunction> functions;
	private BiFunction<ItemStack, LootContext, ItemStack> javaFunctions;
	public LootNumberProvider rolls;
	public LootNumberProvider bonusRolls;
	public LootPool(List<LootPoolEntry> entries, List<LootCondition> conditions, List<LootFunction> functions, LootNumberProvider rolls, LootNumberProvider bonusRolls) { throw new UnsupportedOperationException(); }
	private void supplyOnce(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	public void addGeneratedLoot(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public static LootPool.Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder implements LootFunctionConsumingBuilder<LootPool.Builder>, LootConditionConsumingBuilder<LootPool.Builder>, FabricLootPoolBuilder {
		private ImmutableList.Builder<LootPoolEntry> entries;
		private ImmutableList.Builder<LootCondition> conditions;
		private ImmutableList.Builder<LootFunction> functions;
		private LootNumberProvider rolls;
		private LootNumberProvider bonusRollsRange;
		public LootPool.Builder getThisConditionConsumingBuilder() { throw new UnsupportedOperationException(); }
		public LootPool.Builder rolls(LootNumberProvider rolls) { throw new UnsupportedOperationException(); }
		public LootPool.Builder getThisFunctionConsumingBuilder() { throw new UnsupportedOperationException(); }
		public LootPool.Builder bonusRolls(LootNumberProvider bonusRolls) { throw new UnsupportedOperationException(); }
		public LootPool.Builder with(LootPoolEntry.Builder<?> entry) { throw new UnsupportedOperationException(); }
		public LootPool.Builder conditionally(LootCondition.Builder builder) { throw new UnsupportedOperationException(); }
		public LootPool.Builder apply(LootFunction.Builder builder) { throw new UnsupportedOperationException(); }
		public LootPool build() { throw new UnsupportedOperationException(); }
	}
	public LootPool() {}
}
