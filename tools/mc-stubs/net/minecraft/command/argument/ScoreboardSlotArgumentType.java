package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class ScoreboardSlotArgumentType implements ArgumentType<ScoreboardDisplaySlot> {
	private static Collection<String> EXAMPLES;
	public static DynamicCommandExceptionType INVALID_SLOT_EXCEPTION;
	public ScoreboardSlotArgumentType() { throw new UnsupportedOperationException(); }
	public static ScoreboardSlotArgumentType scoreboardSlot() { throw new UnsupportedOperationException(); }
	public static ScoreboardDisplaySlot getScoreboardSlot(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public ScoreboardDisplaySlot parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
