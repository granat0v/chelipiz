package net.minecraft.server.command;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.BlockDataObject;
import net.minecraft.command.DataCommandObject;
import net.minecraft.command.EntityDataObject;
import net.minecraft.command.StorageDataObject;
import net.minecraft.command.argument.NbtCompoundArgumentType;
import net.minecraft.command.argument.NbtElementArgumentType;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.nbt.*;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class DataCommand {
	private static SimpleCommandExceptionType MERGE_FAILED_EXCEPTION;
	private static DynamicCommandExceptionType GET_INVALID_EXCEPTION;
	private static DynamicCommandExceptionType GET_UNKNOWN_EXCEPTION;
	private static SimpleCommandExceptionType GET_MULTIPLE_EXCEPTION;
	private static DynamicCommandExceptionType MODIFY_EXPECTED_OBJECT_EXCEPTION;
	private static DynamicCommandExceptionType MODIFY_EXPECTED_VALUE_EXCEPTION;
	private static Dynamic2CommandExceptionType MODIFY_INVALID_SUBSTRING_EXCEPTION;
	public static List<Function<String, DataCommand.ObjectType>> OBJECT_TYPE_FACTORIES;
	public static List<DataCommand.ObjectType> TARGET_OBJECT_TYPES;
	public static List<DataCommand.ObjectType> SOURCE_OBJECT_TYPES;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static String asString(NbtElement nbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static List<NbtElement> mapValues(List<NbtElement> list, DataCommand.Processor processor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static ArgumentBuilder<ServerCommandSource, ?> addModifyArgument(BiConsumer<ArgumentBuilder<ServerCommandSource, ?>, DataCommand.ModifyArgumentCreator> subArgumentAdder) { throw new UnsupportedOperationException(); }
	private static String substringInternal(String string, int startIndex, int endIndex) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static String substring(String string, int startIndex, int endIndex) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static String substring(String string, int startIndex) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int getSubstringIndex(int index, int length) { throw new UnsupportedOperationException(); }
	private static List<NbtElement> getValues(CommandContext<ServerCommandSource> context, DataCommand.ObjectType objectType) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static List<NbtElement> getValuesByPath(CommandContext<ServerCommandSource> context, DataCommand.ObjectType objectType) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModify(CommandContext<ServerCommandSource> context, DataCommand.ObjectType objectType, DataCommand.ModifyOperation modifier, List<NbtElement> elements) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeRemove(ServerCommandSource source, DataCommandObject object, NbtPathArgumentType.NbtPath path) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static NbtElement getNbt(NbtPathArgumentType.NbtPath path, DataCommandObject object) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeGet(ServerCommandSource source, DataCommandObject object, NbtPathArgumentType.NbtPath path) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeGet(ServerCommandSource source, DataCommandObject object, NbtPathArgumentType.NbtPath path, double scale) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeGet(ServerCommandSource source, DataCommandObject object) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeMerge(ServerCommandSource source, DataCommandObject object, NbtCompound nbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	interface ModifyArgumentCreator {
		ArgumentBuilder<ServerCommandSource, ?> create(DataCommand.ModifyOperation modifier);
	}
	interface ModifyOperation {
		int modify(CommandContext<ServerCommandSource> context, NbtCompound sourceNbt, NbtPathArgumentType.NbtPath path, List<NbtElement> elements) throws CommandSyntaxException;
	}
	public interface ObjectType {
		DataCommandObject getObject(CommandContext<ServerCommandSource> context) throws CommandSyntaxException;
		ArgumentBuilder<ServerCommandSource, ?> addArgumentsToBuilder(ArgumentBuilder<ServerCommandSource, ?> argument, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> argumentAdder);
	}
	interface Processor {
		String process(String string) throws CommandSyntaxException;
	}
}
