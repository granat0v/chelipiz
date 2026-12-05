package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.command.argument.NumberRangeArgumentType;
import net.minecraft.predicate.NumberRange;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSequencesState;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class RandomCommand {
	private static SimpleCommandExceptionType RANGE_TOO_LARGE_EXCEPTION;
	private static SimpleCommandExceptionType RANGE_TOO_SMALL_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static LiteralArgumentBuilder<ServerCommandSource> random(String argumentName, boolean roll) { throw new UnsupportedOperationException(); }
	private static CompletableFuture<Suggestions> suggestSequences(CommandContext<ServerCommandSource> context, SuggestionsBuilder suggestionsBuilder) { throw new UnsupportedOperationException(); }
	private static int execute(ServerCommandSource source, NumberRange.IntRange range, Identifier sequenceId, boolean roll) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeReset(ServerCommandSource source, Identifier sequenceId) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeReset(ServerCommandSource source, Identifier sequenceId, int salt, boolean includeWorldSeed, boolean includeSequenceId) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeReset(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeReset(ServerCommandSource source, int salt, boolean includeWorldSeed, boolean includeSequenceId) { throw new UnsupportedOperationException(); }
}
