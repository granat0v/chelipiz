package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ApplyBonusLootFunction extends ConditionalLootFunction {
	private static Map<Identifier, ApplyBonusLootFunction.Type> FACTORIES;
	private static Codec<ApplyBonusLootFunction.Type> TYPE_CODEC;
	private static MapCodec<ApplyBonusLootFunction.Formula> FORMULA_CODEC;
	public static MapCodec<ApplyBonusLootFunction> CODEC;
	private RegistryEntry<Enchantment> enchantment;
	private ApplyBonusLootFunction.Formula formula;
	public ApplyBonusLootFunction(List<LootCondition> conditions, RegistryEntry<Enchantment> enchantment, ApplyBonusLootFunction.Formula formula) { throw new UnsupportedOperationException(); }
	public LootFunctionType<ApplyBonusLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> binomialWithBonusCount(RegistryEntry<Enchantment> enchantment, float probability, int extra) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> oreDrops(RegistryEntry<Enchantment> enchantment) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> uniformBonusCount(RegistryEntry<Enchantment> enchantment) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> uniformBonusCount(RegistryEntry<Enchantment> enchantment, int bonusMultiplier) { throw new UnsupportedOperationException(); }
	record BinomialWithBonusCount(int extra, float probability) implements ApplyBonusLootFunction.Formula {
		private static Codec<ApplyBonusLootFunction.BinomialWithBonusCount> CODEC;
		public static ApplyBonusLootFunction.Type TYPE;
		public int getValue(Random random, int initialCount, int enchantmentLevel) { throw new UnsupportedOperationException(); }
		public ApplyBonusLootFunction.Type getType() { throw new UnsupportedOperationException(); }
	}
	interface Formula {
		int getValue(Random random, int initialCount, int enchantmentLevel);
		ApplyBonusLootFunction.Type getType();
	}
	record OreDrops() implements ApplyBonusLootFunction.Formula {
		public static ApplyBonusLootFunction.OreDrops INSTANCE;
		public static Codec<ApplyBonusLootFunction.OreDrops> CODEC;
		public static ApplyBonusLootFunction.Type TYPE;
		public int getValue(Random random, int initialCount, int enchantmentLevel) { throw new UnsupportedOperationException(); }
		public ApplyBonusLootFunction.Type getType() { throw new UnsupportedOperationException(); }
	}
	record Type(Identifier id, Codec<? extends ApplyBonusLootFunction.Formula> codec) {
	}
	record UniformBonusCount(int bonusMultiplier) implements ApplyBonusLootFunction.Formula {
		public static Codec<ApplyBonusLootFunction.UniformBonusCount> CODEC;
		public static ApplyBonusLootFunction.Type TYPE;
		public int getValue(Random random, int initialCount, int enchantmentLevel) { throw new UnsupportedOperationException(); }
		public ApplyBonusLootFunction.Type getType() { throw new UnsupportedOperationException(); }
	}
	public ApplyBonusLootFunction() {}
}
