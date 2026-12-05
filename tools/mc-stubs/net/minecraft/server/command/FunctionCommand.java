package net.minecraft.server.command;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.datafixers.util.Pair;
import net.minecraft.command.*;
import net.minecraft.command.argument.CommandFunctionArgumentType;
import net.minecraft.command.argument.NbtCompoundArgumentType;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.server.function.CommandFunction;
import net.minecraft.server.function.CommandFunctionManager;
import net.minecraft.server.function.MacroException;
import net.minecraft.server.function.Procedure;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Collection;

public class FunctionCommand {
	private static DynamicCommandExceptionType ARGUMENT_NOT_COMPOUND_EXCEPTION;
	static DynamicCommandExceptionType NO_FUNCTIONS_EXCEPTION;
	public static Dynamic2CommandExceptionType INSTANTIATION_FAILURE_EXCEPTION;
	public static SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER;
	static FunctionCommand.ResultConsumer<ServerCommandSource> RESULT_REPORTER;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	static NbtCompound getArgument(NbtPathArgumentType.NbtPath path, DataCommandObject object) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static ServerCommandSource createFunctionCommandSource(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public static <T extends AbstractServerCommandSource<T>>void enqueueAction(Collection<CommandFunction<T>> commandFunctions, NbtCompound args, T parentSource, T functionSource, ExecutionControl<T> control, FunctionCommand.ResultConsumer<T> resultConsumer, ExecutionFlags flags) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static <T extends AbstractServerCommandSource<T>>void enqueueFunction(NbtCompound args, ExecutionControl<T> control, CommandDispatcher<T> dispatcher, T source, CommandFunction<T> function, Identifier id, ReturnValueConsumer returnValueConsumer, boolean propagateReturn) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static <T extends AbstractServerCommandSource<T>>ReturnValueConsumer wrapReturnValueConsumer(T flags, FunctionCommand.ResultConsumer<T> resultConsumer, Identifier id, ReturnValueConsumer wrapped) { throw new UnsupportedOperationException(); }
	private static <T extends AbstractServerCommandSource<T>>void enqueueInReturnRun(Collection<CommandFunction<T>> functions, NbtCompound args, T parentSource, T functionSource, ExecutionControl<T> control, FunctionCommand.ResultConsumer<T> resultConsumer) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static <T extends AbstractServerCommandSource<T>>void enqueueOutsideReturnRun(Collection<CommandFunction<T>> functions, NbtCompound args, T parentSource, T functionSource, ExecutionControl<T> control, FunctionCommand.ResultConsumer<T> resultConsumer) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	abstract static class Command extends ControlFlowAware.Helper<ServerCommandSource> implements ControlFlowAware.Command<ServerCommandSource> {
		protected abstract NbtCompound getArguments(CommandContext<ServerCommandSource> context) throws CommandSyntaxException;
		public void executeInner(ServerCommandSource serverCommandSource, ContextChain<ServerCommandSource> contextChain, ExecutionFlags executionFlags, ExecutionControl<ServerCommandSource> executionControl) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public interface ResultConsumer<T> {
		void accept(T source, Identifier id, int result);
	}
}
