package net.minecraft.loot.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.context.ContextParameter;
import java.util.Optional;
import java.util.Set;

public record TimeCheckLootCondition(Optional<Long> period, BoundedIntUnaryOperator value) implements LootCondition {
	public static MapCodec<TimeCheckLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static TimeCheckLootCondition.Builder create(BoundedIntUnaryOperator value) { throw new UnsupportedOperationException(); }
	public static class Builder implements LootCondition.Builder {
		private Optional<Long> period;
		private BoundedIntUnaryOperator value;
		public Builder(BoundedIntUnaryOperator value) { throw new UnsupportedOperationException(); }
		public TimeCheckLootCondition.Builder period(long period) { throw new UnsupportedOperationException(); }
		public TimeCheckLootCondition build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
}
