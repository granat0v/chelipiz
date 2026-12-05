package net.minecraft.loot.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.util.context.ContextParameter;
import java.util.Set;

public record EnchantmentActiveCheckLootCondition(boolean active) implements LootCondition {
	public static MapCodec<EnchantmentActiveCheckLootCondition> CODEC;
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder requireActive() { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder requireInactive() { throw new UnsupportedOperationException(); }
}
