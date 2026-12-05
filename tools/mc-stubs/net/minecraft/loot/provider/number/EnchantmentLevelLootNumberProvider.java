package net.minecraft.loot.provider.number;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;

public record EnchantmentLevelLootNumberProvider(EnchantmentLevelBasedValue amount) implements LootNumberProvider {
	public static MapCodec<EnchantmentLevelLootNumberProvider> CODEC;
	public float nextFloat(LootContext context) { throw new UnsupportedOperationException(); }
	public LootNumberProviderType getType() { throw new UnsupportedOperationException(); }
	public static EnchantmentLevelLootNumberProvider create(EnchantmentLevelBasedValue amount) { throw new UnsupportedOperationException(); }
}
