package net.minecraft.command.argument;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.command.permission.PermissionCheck;
import net.minecraft.command.permission.PermissionSourcePredicate;
import net.minecraft.registry.Registries;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class ArgumentHelper {
	private static Logger LOGGER;
	private static byte MIN_FLAG;
	private static byte MAX_FLAG;
	public static int getMinMaxFlag(boolean hasMin, boolean hasMax) { throw new UnsupportedOperationException(); }
	public static boolean hasMinFlag(byte flags) { throw new UnsupportedOperationException(); }
	public static boolean hasMaxFlag(byte flags) { throw new UnsupportedOperationException(); }
	private static <A extends ArgumentType<?>, T extends ArgumentSerializer.ArgumentTypeProperties<A>>void writeArgumentTypeProperties(JsonObject json, ArgumentSerializer<A, T> serializer, ArgumentSerializer.ArgumentTypeProperties<A> properties) { throw new UnsupportedOperationException(); }
	private static <T extends ArgumentType<?>>void writeArgument(JsonObject json, T argumentType) { throw new UnsupportedOperationException(); }
	public static <S>JsonObject toJson(CommandDispatcher<S> dispatcher, CommandNode<S> node) { throw new UnsupportedOperationException(); }
	public static <T>Set<ArgumentType<?>> collectUsedArgumentTypes(CommandNode<T> rootNode) { throw new UnsupportedOperationException(); }
	private static <T>void collectUsedArgumentTypes(CommandNode<T> node, Set<ArgumentType<?>> usedArgumentTypes, Set<CommandNode<T>> visitedNodes) { throw new UnsupportedOperationException(); }
}
