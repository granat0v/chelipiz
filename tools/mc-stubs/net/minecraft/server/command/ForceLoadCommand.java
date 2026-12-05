package net.minecraft.server.command;

import com.google.common.base.Joiner;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.command.argument.BlockPosArgumentType;
import net.minecraft.command.argument.ColumnPosArgumentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.ColumnPos;
import net.minecraft.world.World;

public class ForceLoadCommand {
	private static int MAX_CHUNKS;
	private static Dynamic2CommandExceptionType TOO_BIG_EXCEPTION;
	private static Dynamic2CommandExceptionType QUERY_FAILURE_EXCEPTION;
	private static SimpleCommandExceptionType ADDED_FAILURE_EXCEPTION;
	private static SimpleCommandExceptionType REMOVED_FAILURE_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeQuery(ServerCommandSource source, ColumnPos pos) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeQuery(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeRemoveAll(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeChange(ServerCommandSource source, ColumnPos from, ColumnPos to, boolean forceLoaded) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
