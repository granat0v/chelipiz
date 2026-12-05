package net.minecraft.command.argument;

import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.apache.commons.io.FilenameUtils;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class RegistrySelectorArgumentType<T> implements ArgumentType<Collection<RegistryEntry.Reference<T>>> {
	private static Collection<String> EXAMPLES;
	public static Dynamic2CommandExceptionType NOT_FOUND_EXCEPTION;
	public RegistryKey<? extends Registry<T>> registryRef;
	private RegistryWrapper<T> registry;
	public RegistrySelectorArgumentType(CommandRegistryAccess registries, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public Collection<RegistryEntry.Reference<T>> parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static <T>Collection<RegistryEntry.Reference<T>> select(StringReader reader, RegistryWrapper<T> registry) { throw new UnsupportedOperationException(); }
	private static String read(StringReader reader) { throw new UnsupportedOperationException(); }
	private static boolean isSelectorChar(char c) { throw new UnsupportedOperationException(); }
	private static String addNamespace(String path) { throw new UnsupportedOperationException(); }
	private static boolean matches(String selector, Identifier id) { throw new UnsupportedOperationException(); }
	public static <T>RegistrySelectorArgumentType<T> selector(CommandRegistryAccess registries, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>Collection<RegistryEntry.Reference<T>> getEntries(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static class Serializer<T> implements ArgumentSerializer<RegistrySelectorArgumentType<T>, RegistrySelectorArgumentType.Serializer<T>.Properties> {
		public void writePacket(RegistrySelectorArgumentType.Serializer<T>.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public RegistrySelectorArgumentType.Serializer<T>.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public void writeJson(RegistrySelectorArgumentType.Serializer<T>.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public RegistrySelectorArgumentType.Serializer<T>.Properties getArgumentTypeProperties(RegistrySelectorArgumentType<T> registrySelectorArgumentType) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistrySelectorArgumentType<T>> {
			public RegistryKey<? extends Registry<T>> registryRef;
			public Properties(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
			public RegistrySelectorArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<RegistrySelectorArgumentType<T>, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	public RegistrySelectorArgumentType() {}
}
