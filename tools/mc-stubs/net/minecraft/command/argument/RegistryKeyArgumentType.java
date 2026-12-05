package net.minecraft.command.argument;

import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.structure.Structure;
import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class RegistryKeyArgumentType<T> implements ArgumentType<RegistryKey<T>> {
	private static Collection<String> EXAMPLES;
	private static DynamicCommandExceptionType INVALID_FEATURE_EXCEPTION;
	private static DynamicCommandExceptionType INVALID_STRUCTURE_EXCEPTION;
	private static DynamicCommandExceptionType INVALID_JIGSAW_EXCEPTION;
	private static DynamicCommandExceptionType RECIPE_NOT_FOUND_EXCEPTION;
	private static DynamicCommandExceptionType ADVANCEMENT_NOT_FOUND_EXCEPTION;
	public RegistryKey<? extends Registry<T>> registryRef;
	public RegistryKeyArgumentType(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryKeyArgumentType<T> registryKey(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryKey<T> getKey(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef, DynamicCommandExceptionType invalidException) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static <T>Registry<T> getRegistry(CommandContext<ServerCommandSource> context, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	private static <T>RegistryEntry.Reference<T> getRegistryEntry(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef, DynamicCommandExceptionType invalidException) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<ConfiguredFeature<?, ?>> getConfiguredFeatureEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<Structure> getStructureEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<StructurePool> getStructurePoolEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RecipeEntry<?> getRecipeEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static AdvancementEntry getAdvancementEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public RegistryKey<T> parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static class Serializer<T> implements ArgumentSerializer<RegistryKeyArgumentType<T>, RegistryKeyArgumentType.Serializer<T>.Properties> {
		public void writePacket(RegistryKeyArgumentType.Serializer<T>.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public RegistryKeyArgumentType.Serializer<T>.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public void writeJson(RegistryKeyArgumentType.Serializer<T>.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public RegistryKeyArgumentType.Serializer<T>.Properties getArgumentTypeProperties(RegistryKeyArgumentType<T> registryKeyArgumentType) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryKeyArgumentType<T>> {
			public RegistryKey<? extends Registry<T>> registryRef;
			public Properties(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
			public RegistryKeyArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<RegistryKeyArgumentType<T>, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	public RegistryKeyArgumentType() {}
}
