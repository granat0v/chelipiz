package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.function.CommandFunction;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class CommandFunctionArgumentType implements ArgumentType<CommandFunctionArgumentType.FunctionArgument> {
	private static Collection<String> EXAMPLES;
	private static DynamicCommandExceptionType UNKNOWN_FUNCTION_TAG_EXCEPTION;
	private static DynamicCommandExceptionType UNKNOWN_FUNCTION_EXCEPTION;
	public static CommandFunctionArgumentType commandFunction() { throw new UnsupportedOperationException(); }
	public CommandFunctionArgumentType.FunctionArgument parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	static CommandFunction<ServerCommandSource> getFunction(CommandContext<ServerCommandSource> context, Identifier id) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	static Collection<CommandFunction<ServerCommandSource>> getFunctionTag(CommandContext<ServerCommandSource> context, Identifier id) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Collection<CommandFunction<ServerCommandSource>> getFunctions(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> getFunctionOrTag(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> getIdentifiedFunctions(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public interface FunctionArgument {
		Collection<CommandFunction<ServerCommandSource>> getFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException;
		Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> getFunctionOrTag(CommandContext<ServerCommandSource> context) throws CommandSyntaxException;
		Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> getIdentifiedFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException;
	}
}
