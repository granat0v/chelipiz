package net.minecraft.command.argument;

import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.datafixers.util.Either;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Identifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

public class RegistryPredicateArgumentType<T> implements ArgumentType<RegistryPredicateArgumentType.RegistryPredicate<T>> {
	private static Collection<String> EXAMPLES;
	public RegistryKey<? extends Registry<T>> registryRef;
	public RegistryPredicateArgumentType(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryPredicateArgumentType<T> registryPredicate(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryPredicateArgumentType.RegistryPredicate<T> getPredicate(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef, DynamicCommandExceptionType invalidException) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public RegistryPredicateArgumentType.RegistryPredicate<T> parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	record RegistryKeyBased<T>(RegistryKey<T> key) implements RegistryPredicateArgumentType.RegistryPredicate<T> {
		public Either<RegistryKey<T>, TagKey<T>> getKey() { throw new UnsupportedOperationException(); }
		public <E>Optional<RegistryPredicateArgumentType.RegistryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) { throw new UnsupportedOperationException(); }
		public boolean test(RegistryEntry<T> registryEntry) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public interface RegistryPredicate<T> extends Predicate<RegistryEntry<T>> {
		Either<RegistryKey<T>, TagKey<T>> getKey();
		<E>Optional<RegistryPredicateArgumentType.RegistryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef);
		String asString();
	}
	public static class Serializer<T> implements ArgumentSerializer<RegistryPredicateArgumentType<T>, RegistryPredicateArgumentType.Serializer<T>.Properties> {
		public void writePacket(RegistryPredicateArgumentType.Serializer<T>.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public RegistryPredicateArgumentType.Serializer<T>.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public void writeJson(RegistryPredicateArgumentType.Serializer<T>.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public RegistryPredicateArgumentType.Serializer<T>.Properties getArgumentTypeProperties(RegistryPredicateArgumentType<T> registryPredicateArgumentType) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryPredicateArgumentType<T>> {
			public RegistryKey<? extends Registry<T>> registryRef;
			public Properties(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
			public RegistryPredicateArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<RegistryPredicateArgumentType<T>, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	record TagBased<T>(TagKey<T> key) implements RegistryPredicateArgumentType.RegistryPredicate<T> {
		public Either<RegistryKey<T>, TagKey<T>> getKey() { throw new UnsupportedOperationException(); }
		public <E>Optional<RegistryPredicateArgumentType.RegistryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) { throw new UnsupportedOperationException(); }
		public boolean test(RegistryEntry<T> registryEntry) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public RegistryPredicateArgumentType() {}
}
