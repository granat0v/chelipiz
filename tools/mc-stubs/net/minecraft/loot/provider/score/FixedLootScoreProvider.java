package net.minecraft.loot.provider.score;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.util.context.ContextParameter;
import java.util.Set;

public record FixedLootScoreProvider(String name) implements LootScoreProvider {
	public static MapCodec<FixedLootScoreProvider> CODEC;
	public static LootScoreProvider create(String name) { throw new UnsupportedOperationException(); }
	public LootScoreProviderType getType() { throw new UnsupportedOperationException(); }
	public ScoreHolder getScoreHolder(LootContext context) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getRequiredParameters() { throw new UnsupportedOperationException(); }
}
