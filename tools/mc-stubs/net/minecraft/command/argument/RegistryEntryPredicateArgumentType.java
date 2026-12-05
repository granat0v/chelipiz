package net.minecraft.command.argument;

import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.datafixers.util.Either;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

public class RegistryEntryPredicateArgumentType<T> implements ArgumentType<RegistryEntryPredicateArgumentType.EntryPredicate<T>> {
	private static Collection<String> EXAMPLES;
	private static Dynamic2CommandExceptionType NOT_FOUND_EXCEPTION;
	private static Dynamic3CommandExceptionType WRONG_TYPE_EXCEPTION;
	private RegistryWrapper<T> registryWrapper;
	public RegistryKey<? extends Registry<T>> registryRef;
	public RegistryEntryPredicateArgumentType(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryEntryPredicateArgumentType<T> registryEntryPredicate(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryEntryPredicateArgumentType.EntryPredicate<T> getRegistryEntryPredicate(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public RegistryEntryPredicateArgumentType.EntryPredicate<T> parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	record EntryBased<T>(RegistryEntry.Reference<T> value) implements RegistryEntryPredicateArgumentType.EntryPredicate<T> {
		public Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry() { throw new UnsupportedOperationException(); }
		public <E>Optional<RegistryEntryPredicateArgumentType.EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) { throw new UnsupportedOperationException(); }
		public boolean test(RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	record TagBased<T>(RegistryEntryList.Named<T> tag) implements RegistryEntryPredicateArgumentType.EntryPredicate<T> {
		public Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry() { throw new UnsupportedOperationException(); }
		public <E>Optional<RegistryEntryPredicateArgumentType.EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) { throw new UnsupportedOperationException(); }
		public boolean test(RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public interface EntryPredicate<T> extends Predicate<RegistryEntry<T>> {
		Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry();
		<E>Optional<RegistryEntryPredicateArgumentType.EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef);
		String asString();
	}
	public static class Serializer<T> implements ArgumentSerializer<
					RegistryEntryPredicateArgumentType<T>,
					RegistryEntryPredicateArgumentType.Serializer<T>.Properties
			> {
		public void writePacket(RegistryEntryPredicateArgumentType.Serializer<T>.Properties properties, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public RegistryEntryPredicateArgumentType.Serializer<T>.Properties fromPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public void writeJson(RegistryEntryPredicateArgumentType.Serializer<T>.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public RegistryEntryPredicateArgumentType.Serializer<T>.Properties getArgumentTypeProperties(RegistryEntryPredicateArgumentType<T> type) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryEntryPredicateArgumentType<T>> {
			public RegistryKey<? extends Registry<T>> registryRef;
			public Properties(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
			public RegistryEntryPredicateArgumentType<T> createType(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<RegistryEntryPredicateArgumentType<T>, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	public RegistryEntryPredicateArgumentType() {}
}
