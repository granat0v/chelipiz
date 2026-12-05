package net.minecraft.command.argument;

import com.google.common.collect.Lists;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.registry.Registries;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.stat.Stat;
import net.minecraft.stat.StatType;
import net.minecraft.text.Text;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ScoreboardCriterionArgumentType implements ArgumentType<ScoreboardCriterion> {
	private static Collection<String> EXAMPLES;
	public static DynamicCommandExceptionType INVALID_CRITERION_EXCEPTION;
	public ScoreboardCriterionArgumentType() { throw new UnsupportedOperationException(); }
	public static ScoreboardCriterionArgumentType scoreboardCriterion() { throw new UnsupportedOperationException(); }
	public static ScoreboardCriterion getCriterion(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public ScoreboardCriterion parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public <T>String getStatName(StatType<T> stat, Object value) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
