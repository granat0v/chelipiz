package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.scoreboard.ScoreAccess;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class OperationArgumentType implements ArgumentType<OperationArgumentType.Operation> {
	private static Collection<String> EXAMPLES;
	private static SimpleCommandExceptionType INVALID_OPERATION;
	private static SimpleCommandExceptionType DIVISION_ZERO_EXCEPTION;
	public static OperationArgumentType operation() { throw new UnsupportedOperationException(); }
	public static OperationArgumentType.Operation getOperation(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public OperationArgumentType.Operation parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	private static OperationArgumentType.Operation getOperator(String operator) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static OperationArgumentType.IntOperator getIntOperator(String operator) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	interface IntOperator extends OperationArgumentType.Operation {
		int apply(int a, int b) throws CommandSyntaxException;
		default void apply(ScoreAccess a, ScoreAccess b) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public interface Operation {
		void apply(ScoreAccess a, ScoreAccess b) throws CommandSyntaxException;
	}
}
