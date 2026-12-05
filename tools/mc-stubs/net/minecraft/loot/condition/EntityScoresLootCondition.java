package net.minecraft.loot.condition;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.util.context.ContextParameter;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Stream;

public record EntityScoresLootCondition(Map<String, BoundedIntUnaryOperator> scores, LootContext.EntityReference entity) implements LootCondition {
	public static MapCodec<EntityScoresLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	protected boolean entityScoreIsInRange(LootContext context, Entity target, Scoreboard scoreboard, String objectiveName, BoundedIntUnaryOperator range) { throw new UnsupportedOperationException(); }
	public static EntityScoresLootCondition.Builder create(LootContext.EntityReference target) { throw new UnsupportedOperationException(); }
	public static class Builder implements LootCondition.Builder {
		private ImmutableMap.Builder<String, BoundedIntUnaryOperator> scores;
		private LootContext.EntityReference target;
		public Builder(LootContext.EntityReference target) { throw new UnsupportedOperationException(); }
		public EntityScoresLootCondition.Builder score(String name, BoundedIntUnaryOperator value) { throw new UnsupportedOperationException(); }
		public LootCondition build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
}
