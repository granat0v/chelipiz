package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.SharedConstants;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.TestInstanceBlockEntity;
import net.minecraft.command.ArgumentGetter;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
import net.minecraft.command.argument.RegistrySelectorArgumentType;
import net.minecraft.network.packet.s2c.play.GameTestHighlightPosS2CPacket;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.test.*;
import net.minecraft.text.*;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.Heightmap;
import org.apache.commons.lang3.mutable.MutableInt;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;

public class TestCommand {
	public static int DEFAULT_SEARCH_RADIUS;
	public static int DEFAULT_MAX_TESTS;
	public static int DEFAULT_TESTS_PER_ROW;
	public static int DEFAULT_ROTATION_STEPS;
	private static int MAX_SEARCH_RADIUS;
	private static int MAX_TESTS_COUNT;
	private static int DEFAULT_ROTATION_STEP_COUNT;
	private static int DEFAULT_TEST_SPACING;
	private static int DEFAULT_TEST_PADDING;
	private static int DEFAULT_TEST_OFFSET;
	private static SimpleCommandExceptionType NO_TESTS_TO_CLEAR_EXCEPTION;
	private static SimpleCommandExceptionType NO_TESTS_TO_RESET_EXCEPTION;
	private static SimpleCommandExceptionType TEST_INSTANCE_NOT_FOUND_EXCEPTION;
	private static SimpleCommandExceptionType EXPORT_STRUCTURES_NOT_FOUND_EXCEPTION;
	private static SimpleCommandExceptionType NO_TEST_INSTANCES_EXCEPTION;
	private static Dynamic3CommandExceptionType NO_TEST_CONTAINING_POS_EXCEPTION;
	private static DynamicCommandExceptionType TOO_LARGE_EXCEPTION;
	private static int reset(TestFinder finder) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int clear(TestFinder finder) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int export(TestFinder finder) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int start(TestFinder finder) { throw new UnsupportedOperationException(); }
	private static int start(TestFinder finder, TestAttemptConfig config, int rotationSteps, int testsPerRow) { throw new UnsupportedOperationException(); }
	private static int locate(TestFinder finder) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> testAttemptConfig(ArgumentBuilder<ServerCommandSource, ?> builder, ArgumentGetter<CommandContext<ServerCommandSource>, TestFinder> finderGetter, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> extraConfigAdder) { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> testAttemptConfig(ArgumentBuilder<ServerCommandSource, ?> builder, ArgumentGetter<CommandContext<ServerCommandSource>, TestFinder> finderGetter) { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> testAttemptAndPlacementConfig(ArgumentBuilder<ServerCommandSource, ?> builder, ArgumentGetter<CommandContext<ServerCommandSource>, TestFinder> finderGetter) { throw new UnsupportedOperationException(); }
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public static CompletableFuture<Suggestions> suggestTestFunctions(CommandContext<ServerCommandSource> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private static int reset(ServerCommandSource source, GameTestState state) { throw new UnsupportedOperationException(); }
	private static Stream<GameTestState> stream(ServerCommandSource source, TestAttemptConfig config, TestInstanceBlockFinder finder) { throw new UnsupportedOperationException(); }
	private static Stream<GameTestState> stream(ServerCommandSource source, TestAttemptConfig config, TestInstanceFinder finder, int rotationSteps) { throw new UnsupportedOperationException(); }
	private static Optional<GameTestState> find(BlockPos pos, ServerCommandSource source, TestAttemptConfig config) { throw new UnsupportedOperationException(); }
	private static int executeCreate(ServerCommandSource source, Identifier id, int x, int y, int z) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executePos(ServerCommandSource source, String variableName) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int stop() { throw new UnsupportedOperationException(); }
	public static int start(ServerCommandSource source, TestRunContext context) { throw new UnsupportedOperationException(); }
	private static int executeExport(ServerCommandSource source, RegistryEntry<TestInstance> instance) { throw new UnsupportedOperationException(); }
	private static boolean checkStructure(ServerCommandSource source, Identifier templateId) { throw new UnsupportedOperationException(); }
	private static BlockPos getStructurePos(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public record Listener(ServerCommandSource source, TestSet tests) implements TestListener {
		public void onStarted(GameTestState test) { throw new UnsupportedOperationException(); }
		public void onPassed(GameTestState test, TestRunContext context) { throw new UnsupportedOperationException(); }
		public void onFailed(GameTestState test, TestRunContext context) { throw new UnsupportedOperationException(); }
		public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) { throw new UnsupportedOperationException(); }
		private void onFinished() { throw new UnsupportedOperationException(); }
	}
	record ReportingBatchListener(ServerCommandSource source) implements BatchListener {
		public void onStarted(GameTestBatch batch) { throw new UnsupportedOperationException(); }
		public void onFinished(GameTestBatch batch) { throw new UnsupportedOperationException(); }
	}
}
