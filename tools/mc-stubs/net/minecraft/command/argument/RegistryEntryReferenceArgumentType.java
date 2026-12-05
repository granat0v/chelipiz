package net.minecraft.command.argument;

import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.structure.Structure;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class RegistryEntryReferenceArgumentType<T> implements ArgumentType<RegistryEntry.Reference<T>> {
	private static Collection<String> EXAMPLES;
	private static DynamicCommandExceptionType NOT_SUMMONABLE_EXCEPTION;
	public static Dynamic2CommandExceptionType NOT_FOUND_EXCEPTION;
	public static Dynamic3CommandExceptionType INVALID_TYPE_EXCEPTION;
	public RegistryKey<? extends Registry<T>> registryRef;
	private RegistryWrapper<T> registryWrapper;
	public RegistryEntryReferenceArgumentType(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryEntryReferenceArgumentType<T> registryEntry(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>RegistryEntry.Reference<T> getRegistryEntry(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<EntityAttribute> getEntityAttribute(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<ConfiguredFeature<?, ?>> getConfiguredFeature(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<Structure> getStructure(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<EntityType<?>> getEntityType(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<EntityType<?>> getSummonableEntityType(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<StatusEffect> getStatusEffect(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static RegistryEntry.Reference<Enchantment> getEnchantment(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<T> parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static class Serializer<T> implements ArgumentSerializer<RegistryEntryReferenceArgumentType<T>, RegistryEntryReferenceArgumentType.Serializer<T>.Properties> {
		public void writePacket(RegistryEntryReferenceArgumentType.Serializer<T>.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public RegistryEntryReferenceArgumentType.Serializer<T>.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public void writeJson(RegistryEntryReferenceArgumentType.Serializer<T>.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public RegistryEntryReferenceArgumentType.Serializer<T>.Properties getArgumentTypeProperties(RegistryEntryReferenceArgumentType<T> registryEntryReferenceArgumentType) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryEntryReferenceArgumentType<T>> {
			public RegistryKey<? extends Registry<T>> registryRef;
			public Properties(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
			public RegistryEntryReferenceArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<RegistryEntryReferenceArgumentType<T>, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	public RegistryEntryReferenceArgumentType() {}
}
