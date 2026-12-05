package net.minecraft.loot.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.util.context.ContextParameter;
import java.util.Optional;
import java.util.Set;

public record MatchToolLootCondition(Optional<ItemPredicate> predicate) implements LootCondition {
	public static MapCodec<MatchToolLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(ItemPredicate.Builder predicate) { throw new UnsupportedOperationException(); }
}
