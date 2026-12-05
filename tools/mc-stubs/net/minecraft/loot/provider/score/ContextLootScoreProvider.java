package net.minecraft.loot.provider.score;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.util.context.ContextParameter;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public record ContextLootScoreProvider(LootContext.EntityReference target) implements LootScoreProvider {
	public static MapCodec<ContextLootScoreProvider> CODEC;
	public static Codec<ContextLootScoreProvider> INLINE_CODEC;
	public static LootScoreProvider create(LootContext.EntityReference target) { throw new UnsupportedOperationException(); }
	public LootScoreProviderType getType() { throw new UnsupportedOperationException(); }
	public ScoreHolder getScoreHolder(LootContext context) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getRequiredParameters() { throw new UnsupportedOperationException(); }
}
