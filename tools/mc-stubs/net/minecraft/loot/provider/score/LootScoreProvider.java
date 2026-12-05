package net.minecraft.loot.provider.score;

import net.minecraft.loot.context.LootContext;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.util.context.ContextParameter;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public interface LootScoreProvider {
	ScoreHolder getScoreHolder(LootContext context);
	LootScoreProviderType getType();
	Set<ContextParameter<?>> getRequiredParameters();
}
