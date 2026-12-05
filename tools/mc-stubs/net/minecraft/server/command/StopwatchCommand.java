package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.server.MinecraftServer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.timer.stopwatch.Stopwatch;
import net.minecraft.world.timer.stopwatch.StopwatchPersistentState;

public class StopwatchCommand {
	private static DynamicCommandExceptionType ALREADY_EXISTS_EXCEPTION;
	public static DynamicCommandExceptionType DOES_NOT_EXIST_EXCEPTION;
	public static SuggestionProvider<ServerCommandSource> STOPWATCH_SUGGESTION_PROVIDER;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeCreate(ServerCommandSource source, Identifier id) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeQuery(ServerCommandSource source, Identifier id, double scale) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeRestart(ServerCommandSource source, Identifier id) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeRemove(ServerCommandSource source, Identifier id) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
