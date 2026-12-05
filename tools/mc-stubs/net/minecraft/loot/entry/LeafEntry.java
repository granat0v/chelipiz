package net.minecraft.loot.entry;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.Products.P4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootChoice;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.loot.function.LootFunctionConsumingBuilder;
import net.minecraft.loot.function.LootFunctionTypes;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.MathHelper;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public abstract class LeafEntry extends LootPoolEntry {
	public static int DEFAULT_WEIGHT;
	public static int DEFAULT_QUALITY;
	protected int weight;
	protected int quality;
	protected List<LootFunction> functions;
	public BiFunction<ItemStack, LootContext, ItemStack> compiledFunctions;
	private LootChoice choice;
	public LeafEntry(int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	protected static <T extends LeafEntry>P4<Mu<T>, Integer, Integer, List<LootCondition>, List<LootFunction>> addLeafFields(Instance<T> instance) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	protected abstract void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context);
	public boolean expand(LootContext lootContext, Consumer<LootChoice> consumer) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> builder(LeafEntry.Factory factory) { throw new UnsupportedOperationException(); }
	static class BasicBuilder extends LeafEntry.Builder<LeafEntry.BasicBuilder> {
		private LeafEntry.Factory factory;
		public BasicBuilder(LeafEntry.Factory factory) { throw new UnsupportedOperationException(); }
		public LeafEntry.BasicBuilder getThisFunctionConsumingBuilder() { throw new UnsupportedOperationException(); }
		protected LeafEntry.BasicBuilder getThisBuilder() { throw new UnsupportedOperationException(); }
		public LootPoolEntry build() { throw new UnsupportedOperationException(); }
		public BasicBuilder() {}
	}
	public abstract static class Builder<T> extends LootPoolEntry.Builder<T> implements LootFunctionConsumingBuilder<T> {
		protected int weight;
		protected int quality;
		private ImmutableList.Builder<LootFunction> functions;
		public T apply(LootFunction.Builder builder) { throw new UnsupportedOperationException(); }
		protected List<LootFunction> getFunctions() { throw new UnsupportedOperationException(); }
		public T weight(int weight) { throw new UnsupportedOperationException(); }
		public T quality(int quality) { throw new UnsupportedOperationException(); }
	}
	protected abstract class Choice implements LootChoice {
		public int getWeight(float luck) { throw new UnsupportedOperationException(); }
	}
	protected interface Factory {
		LeafEntry build(int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions);
	}
	public LeafEntry() {}
}
