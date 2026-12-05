package net.minecraft.loot.provider.number;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.score.ContextLootScoreProvider;
import net.minecraft.loot.provider.score.LootScoreProvider;
import net.minecraft.loot.provider.score.LootScoreProviderTypes;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.util.context.ContextParameter;
import java.util.Set;

public record ScoreLootNumberProvider(LootScoreProvider target, String score, float scale) implements LootNumberProvider {
	public static MapCodec<ScoreLootNumberProvider> CODEC;
	public LootNumberProviderType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public static ScoreLootNumberProvider create(LootContext.EntityReference target, String score) { throw new UnsupportedOperationException(); }
	public static ScoreLootNumberProvider create(LootContext.EntityReference target, String score, float scale) { throw new UnsupportedOperationException(); }
	public float nextFloat(LootContext context) { throw new UnsupportedOperationException(); }
}
