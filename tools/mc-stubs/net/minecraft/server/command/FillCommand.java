package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.command.ArgumentGetter;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.BlockPosArgumentType;
import net.minecraft.command.argument.BlockPredicateArgumentType;
import net.minecraft.command.argument.BlockStateArgument;
import net.minecraft.command.argument.BlockStateArgumentType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

public class FillCommand {
	private static int FLAG_NOTIFY;
	private static int FLAG_STRICT_EXTRA;
	private static int FLAG_NORMAL_EXTRA;
	private static Dynamic2CommandExceptionType TOO_BIG_EXCEPTION;
	static BlockStateArgument AIR_BLOCK_ARGUMENT;
	private static SimpleCommandExceptionType FAILED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> buildModeTree(CommandRegistryAccess registries, ArgumentBuilder<ServerCommandSource, ?> argumentBuilder, ArgumentGetter<CommandContext<ServerCommandSource>, BlockPos> from, ArgumentGetter<CommandContext<ServerCommandSource>, BlockPos> to, ArgumentGetter<CommandContext<ServerCommandSource>, BlockStateArgument> state, FillCommand.OptionalArgumentResolver<CommandContext<ServerCommandSource>, Predicate<CachedBlockPosition>> filter) { throw new UnsupportedOperationException(); }
	private static int execute(ServerCommandSource source, BlockBox range, BlockStateArgument block, FillCommand.Mode mode, Predicate<CachedBlockPosition> filter, boolean strict) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public interface Filter {
		public static final Filter IDENTITY = null;
		BlockStateArgument filter(BlockBox box, BlockPos pos, BlockStateArgument block, ServerWorld world);
	}
	enum Mode {
		REPLACE, OUTLINE, HOLLOW, DESTROY;
		Mode() {}
		public Filter filter;
		public PostProcessor postProcessor;
		Mode(PostProcessor postProcessor, Filter filter) { throw new UnsupportedOperationException(); }
	}
	interface OptionalArgumentResolver<T, R> {
		R apply(T object) throws CommandSyntaxException;
	}
	public interface PostProcessor {
		public static final PostProcessor EMPTY = null;
		boolean affect(ServerWorld world, BlockPos pos);
	}
}
