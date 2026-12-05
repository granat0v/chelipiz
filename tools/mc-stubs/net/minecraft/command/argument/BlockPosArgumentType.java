package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public class BlockPosArgumentType implements ArgumentType<PosArgument> {
	private static Collection<String> EXAMPLES;
	public static SimpleCommandExceptionType UNLOADED_EXCEPTION;
	public static SimpleCommandExceptionType OUT_OF_WORLD_EXCEPTION;
	public static SimpleCommandExceptionType OUT_OF_BOUNDS_EXCEPTION;
	public static BlockPosArgumentType blockPos() { throw new UnsupportedOperationException(); }
	public static BlockPos getLoadedBlockPos(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static BlockPos getLoadedBlockPos(CommandContext<ServerCommandSource> context, ServerWorld world, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static BlockPos getBlockPos(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public static BlockPos getValidBlockPos(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public PosArgument parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
