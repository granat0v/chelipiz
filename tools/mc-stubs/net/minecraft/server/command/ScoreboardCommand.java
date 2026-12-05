package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.*;
import net.minecraft.scoreboard.*;
import net.minecraft.scoreboard.number.BlankNumberFormat;
import net.minecraft.scoreboard.number.FixedNumberFormat;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ScoreboardCommand {
	private static SimpleCommandExceptionType OBJECTIVES_ADD_DUPLICATE_EXCEPTION;
	private static SimpleCommandExceptionType OBJECTIVES_DISPLAY_ALREADY_EMPTY_EXCEPTION;
	private static SimpleCommandExceptionType OBJECTIVES_DISPLAY_ALREADY_SET_EXCEPTION;
	private static SimpleCommandExceptionType PLAYERS_ENABLE_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType PLAYERS_ENABLE_INVALID_EXCEPTION;
	private static Dynamic2CommandExceptionType PLAYERS_GET_NULL_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> makeNumberFormatArguments(CommandRegistryAccess registryAccess, ArgumentBuilder<ServerCommandSource, ?> argumentBuilder, ScoreboardCommand.NumberFormatCommandExecutor executor) { throw new UnsupportedOperationException(); }
	private static LiteralArgumentBuilder<ServerCommandSource> makeRenderTypeArguments() { throw new UnsupportedOperationException(); }
	private static CompletableFuture<Suggestions> suggestDisabled(ServerCommandSource source, Collection<ScoreHolder> targets, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private static int executeGet(ServerCommandSource source, ScoreHolder scoreHolder, ScoreboardObjective objective) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static Text getNextDisplayName(Collection<ScoreHolder> targets) { throw new UnsupportedOperationException(); }
	private static int executeOperation(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective targetObjective, OperationArgumentType.Operation operation, Collection<ScoreHolder> sources, ScoreboardObjective sourceObjectives) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeEnable(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeReset(ServerCommandSource source, Collection<ScoreHolder> targets) { throw new UnsupportedOperationException(); }
	private static int executeReset(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	private static int executeSet(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, int score) { throw new UnsupportedOperationException(); }
	private static int executeSetDisplayName(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, Text displayName) { throw new UnsupportedOperationException(); }
	private static int executeSetNumberFormat(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, NumberFormat numberFormat) { throw new UnsupportedOperationException(); }
	private static int executeAdd(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, int score) { throw new UnsupportedOperationException(); }
	private static int executeRemove(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, int score) { throw new UnsupportedOperationException(); }
	private static int executeListPlayers(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeListScores(ServerCommandSource source, ScoreHolder scoreHolder) { throw new UnsupportedOperationException(); }
	private static int executeClearDisplay(ServerCommandSource source, ScoreboardDisplaySlot slot) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeSetDisplay(ServerCommandSource source, ScoreboardDisplaySlot slot, ScoreboardObjective objective) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifyObjective(ServerCommandSource source, ScoreboardObjective objective, Text displayName) { throw new UnsupportedOperationException(); }
	private static int executeModifyDisplayAutoUpdate(ServerCommandSource source, ScoreboardObjective objective, boolean enable) { throw new UnsupportedOperationException(); }
	private static int executeModifyObjectiveFormat(ServerCommandSource source, ScoreboardObjective objective, NumberFormat format) { throw new UnsupportedOperationException(); }
	private static int executeModifyRenderType(ServerCommandSource source, ScoreboardObjective objective, ScoreboardCriterion.RenderType type) { throw new UnsupportedOperationException(); }
	private static int executeRemoveObjective(ServerCommandSource source, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	private static int executeAddObjective(ServerCommandSource source, String objective, ScoreboardCriterion criteria, Text displayName) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeListObjectives(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public interface NumberFormatCommandExecutor {
		int run(CommandContext<ServerCommandSource> context, NumberFormat numberFormat) throws CommandSyntaxException;
	}
}
