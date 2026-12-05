package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.command.CommandExecutionContext;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.ReturnValueConsumer;
import net.minecraft.command.argument.ArgumentHelper;
import net.minecraft.command.argument.ArgumentTypes;
import net.minecraft.command.permission.PermissionCheck;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.command.permission.PermissionSource;
import net.minecraft.command.permission.PermissionSourcePredicate;
import net.minecraft.command.suggestion.SuggestionProviders;
import net.minecraft.network.packet.s2c.play.CommandTreeS2CPacket;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.dedicated.command.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.*;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CommandManager {
	public static String PREFIX;
	private static ThreadLocal< CommandExecutionContext<ServerCommandSource>> CURRENT_CONTEXT;
	private static Logger LOGGER;
	public static PermissionCheck ALWAYS_PASS_CHECK;
	public static PermissionCheck MODERATORS_CHECK;
	public static PermissionCheck GAMEMASTERS_CHECK;
	public static PermissionCheck ADMINS_CHECK;
	public static PermissionCheck OWNERS_CHECK;
	private static CommandTreeS2CPacket.CommandNodeInspector<ServerCommandSource> INSPECTOR;
	private CommandDispatcher<ServerCommandSource> dispatcher;
	public CommandManager(CommandManager.RegistrationEnvironment environment, CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	public static <S>ParseResults<S> withCommandSource(ParseResults<S> parseResults, UnaryOperator<S> sourceMapper) { throw new UnsupportedOperationException(); }
	public void parseAndExecute(ServerCommandSource source, String command) { throw new UnsupportedOperationException(); }
	public static String stripLeadingSlash(String command) { throw new UnsupportedOperationException(); }
	public void execute(ParseResults<ServerCommandSource> parseResults, String command) { throw new UnsupportedOperationException(); }
	private static ContextChain<ServerCommandSource> checkCommand(ParseResults<ServerCommandSource> parseResults, String command, ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public static void callWithContext(ServerCommandSource commandSource, Consumer<CommandExecutionContext<ServerCommandSource>> callback) { throw new UnsupportedOperationException(); }
	public void sendCommandTree(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private static <S>void deepCopyNodes(CommandNode<S> root, CommandNode<S> newRoot, S source, Map<CommandNode<S>, CommandNode<S>> nodes) { throw new UnsupportedOperationException(); }
	public static LiteralArgumentBuilder<ServerCommandSource> literal(String literal) { throw new UnsupportedOperationException(); }
	public static <T>RequiredArgumentBuilder<ServerCommandSource, T> argument(String name, ArgumentType<T> type) { throw new UnsupportedOperationException(); }
	public static Predicate<String> getCommandValidator(CommandManager.CommandParser parser) { throw new UnsupportedOperationException(); }
	public CommandDispatcher<ServerCommandSource> getDispatcher() { throw new UnsupportedOperationException(); }
	public static <S>void throwException(ParseResults<S> parse) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static <S>CommandSyntaxException getException(ParseResults<S> parse) { throw new UnsupportedOperationException(); }
	public static CommandRegistryAccess createRegistryAccess(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static void checkMissing() { throw new UnsupportedOperationException(); }
	public static <T extends PermissionSource>PermissionSourcePredicate<T> requirePermissionLevel(PermissionCheck check) { throw new UnsupportedOperationException(); }
	public static ServerCommandSource createSource(PermissionPredicate permissions) { throw new UnsupportedOperationException(); }
	public interface CommandParser {
		void parse(StringReader reader) throws CommandSyntaxException;
	}
	public enum RegistrationEnvironment {
		ALL, DEDICATED, INTEGRATED;
		RegistrationEnvironment() {}
		public boolean integrated;
		public boolean dedicated;
		RegistrationEnvironment(boolean integrated, boolean dedicated) { throw new UnsupportedOperationException(); }
	}
	public CommandManager() {}
}
