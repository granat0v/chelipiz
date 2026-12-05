package net.minecraft.loot.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;

public record RandomChanceLootCondition(LootNumberProvider chance) implements LootCondition {
	public static MapCodec<RandomChanceLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(float chance) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(LootNumberProvider chance) { throw new UnsupportedOperationException(); }
}
