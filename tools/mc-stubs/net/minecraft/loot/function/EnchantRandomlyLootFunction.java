package net.minecraft.loot.function;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

public class EnchantRandomlyLootFunction extends ConditionalLootFunction {
	private static Logger LOGGER;
	public static MapCodec<EnchantRandomlyLootFunction> CODEC;
	private Optional<RegistryEntryList<Enchantment>> options;
	private boolean onlyCompatible;
	public EnchantRandomlyLootFunction(List<LootCondition> conditions, Optional<RegistryEntryList<Enchantment>> options, boolean onlyCompatible) { throw new UnsupportedOperationException(); }
	public LootFunctionType<EnchantRandomlyLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	private static ItemStack addEnchantmentToStack(ItemStack stack, RegistryEntry<Enchantment> enchantment, Random random) { throw new UnsupportedOperationException(); }
	public static EnchantRandomlyLootFunction.Builder create() { throw new UnsupportedOperationException(); }
	public static EnchantRandomlyLootFunction.Builder builder(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private Optional<RegistryEntryList<Enchantment>> options;
		private boolean onlyCompatible;
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public Builder option(RegistryEntry<Enchantment> enchantment) { throw new UnsupportedOperationException(); }
		public Builder options(RegistryEntryList<Enchantment> options) { throw new UnsupportedOperationException(); }
		public Builder allowIncompatible() { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
	}
	public EnchantRandomlyLootFunction() {}
}
