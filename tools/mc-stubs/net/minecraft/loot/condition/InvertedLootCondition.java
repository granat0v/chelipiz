package net.minecraft.loot.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.context.ContextParameter;
import java.util.Set;

public record InvertedLootCondition(LootCondition term) implements LootCondition {
	public static MapCodec<InvertedLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(LootCondition.Builder term) { throw new UnsupportedOperationException(); }
}
