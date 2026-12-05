package net.minecraft.command.argument;

import com.google.common.collect.Iterables;
import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.*;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class EntityArgumentType implements ArgumentType<EntitySelector> {
	private static Collection<String> EXAMPLES;
	public static SimpleCommandExceptionType TOO_MANY_ENTITIES_EXCEPTION;
	public static SimpleCommandExceptionType TOO_MANY_PLAYERS_EXCEPTION;
	public static SimpleCommandExceptionType PLAYER_SELECTOR_HAS_ENTITIES_EXCEPTION;
	public static SimpleCommandExceptionType ENTITY_NOT_FOUND_EXCEPTION;
	public static SimpleCommandExceptionType PLAYER_NOT_FOUND_EXCEPTION;
	public static SimpleCommandExceptionType NOT_ALLOWED_EXCEPTION;
	public boolean singleTarget;
	public boolean playersOnly;
	public EntityArgumentType(boolean singleTarget, boolean playersOnly) { throw new UnsupportedOperationException(); }
	public static EntityArgumentType entity() { throw new UnsupportedOperationException(); }
	public static Entity getEntity(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static EntityArgumentType entities() { throw new UnsupportedOperationException(); }
	public static Collection<? extends Entity> getEntities(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Collection<? extends Entity> getOptionalEntities(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Collection<ServerPlayerEntity> getOptionalPlayers(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static EntityArgumentType player() { throw new UnsupportedOperationException(); }
	public static ServerPlayerEntity getPlayer(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static EntityArgumentType players() { throw new UnsupportedOperationException(); }
	public static Collection<ServerPlayerEntity> getPlayers(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public EntitySelector parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>EntitySelector parse(StringReader reader, S object) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private EntitySelector parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static class Serializer implements ArgumentSerializer<EntityArgumentType, EntityArgumentType.Serializer.Properties> {
		private static byte SINGLE_FLAG;
		private static byte PLAYERS_ONLY_FLAG;
		public void writePacket(EntityArgumentType.Serializer.Properties properties, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public EntityArgumentType.Serializer.Properties fromPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public void writeJson(EntityArgumentType.Serializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public EntityArgumentType.Serializer.Properties getArgumentTypeProperties(EntityArgumentType type) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<EntityArgumentType> {
			public boolean single;
			public boolean playersOnly;
			public Properties(boolean single, boolean playersOnly) { throw new UnsupportedOperationException(); }
			public EntityArgumentType createType(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<EntityArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	public EntityArgumentType() {}
}
