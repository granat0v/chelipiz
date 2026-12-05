package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.logging.LogUtils;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.command.ArgumentGetter;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.BlockPosArgumentType;
import net.minecraft.command.argument.BlockPredicateArgumentType;
import net.minecraft.command.argument.DimensionArgumentType;
import net.minecraft.component.ComponentMap;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Deque;
import java.util.List;
import java.util.function.Predicate;

public class CloneCommand {
	private static Logger LOGGER;
	private static SimpleCommandExceptionType OVERLAP_EXCEPTION;
	private static Dynamic2CommandExceptionType TOO_BIG_EXCEPTION;
	private static SimpleCommandExceptionType FAILED_EXCEPTION;
	public static Predicate<CachedBlockPosition> IS_AIR_PREDICATE;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> createSourceArgs(CommandRegistryAccess commandRegistryAccess, ArgumentGetter<CommandContext<ServerCommandSource>, ServerWorld> worldGetter) { throw new UnsupportedOperationException(); }
	private static CloneCommand.DimensionalPos createDimensionalPos(CommandContext<ServerCommandSource> context, ServerWorld world, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> createDestinationArgs(CommandRegistryAccess registries, ArgumentGetter<CommandContext<ServerCommandSource>, ServerWorld> currentWorldGetter, ArgumentGetter<CommandContext<ServerCommandSource>, ServerWorld> targetWorldGetter) { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> appendMode(CommandRegistryAccess registries, ArgumentGetter<CommandContext<ServerCommandSource>, CloneCommand.DimensionalPos> beginPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, CloneCommand.DimensionalPos> endPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, CloneCommand.DimensionalPos> destinationPosGetter, boolean strict, ArgumentBuilder<ServerCommandSource, ?> builder) { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> createModeArgs(ArgumentGetter<CommandContext<ServerCommandSource>, CloneCommand.DimensionalPos> beginPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, CloneCommand.DimensionalPos> endPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, CloneCommand.DimensionalPos> destinationPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, Predicate<CachedBlockPosition>> filterGetter, boolean strict, ArgumentBuilder<ServerCommandSource, ?> builder) { throw new UnsupportedOperationException(); }
	private static int execute(ServerCommandSource source, CloneCommand.DimensionalPos begin, CloneCommand.DimensionalPos end, CloneCommand.DimensionalPos destination, Predicate<CachedBlockPosition> filter, CloneCommand.Mode mode, boolean strict) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	record BlockEntityInfo(NbtCompound nbt, ComponentMap components) {
	}
	record BlockInfo(BlockPos pos, BlockState state, CloneCommand.BlockEntityInfo blockEntityInfo, BlockState previousStateAtDestination) {
	}
	record DimensionalPos(ServerWorld dimension, BlockPos position) {
	}
	static enum Mode {
		FORCE, MOVE, NORMAL;
		Mode() {}
		private boolean allowsOverlap;
		Mode(boolean allowsOverlap) { throw new UnsupportedOperationException(); }
		public boolean allowsOverlap() { throw new UnsupportedOperationException(); }
	}
}
