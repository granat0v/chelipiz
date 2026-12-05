package net.minecraft.command.argument;

import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.command.*;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import java.util.*;
import java.util.function.Supplier;

public class ScoreHolderArgumentType implements ArgumentType<ScoreHolderArgumentType.ScoreHolders> {
	public static SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER;
	private static Collection<String> EXAMPLES;
	private static SimpleCommandExceptionType EMPTY_SCORE_HOLDER_EXCEPTION;
	public boolean multiple;
	public ScoreHolderArgumentType(boolean multiple) { throw new UnsupportedOperationException(); }
	public static ScoreHolder getScoreHolder(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Collection<ScoreHolder> getScoreHolders(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Collection<ScoreHolder> getScoreboardScoreHolders(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Collection<ScoreHolder> getScoreHolders(CommandContext<ServerCommandSource> context, String name, Supplier<Collection<ScoreHolder>> players) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static ScoreHolderArgumentType scoreHolder() { throw new UnsupportedOperationException(); }
	public static ScoreHolderArgumentType scoreHolders() { throw new UnsupportedOperationException(); }
	public ScoreHolderArgumentType.ScoreHolders parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>ScoreHolderArgumentType.ScoreHolders parse(StringReader stringReader, S object) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private ScoreHolderArgumentType.ScoreHolders parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public interface ScoreHolders {
		Collection<ScoreHolder> getNames(ServerCommandSource source, Supplier<Collection<ScoreHolder>> holders) throws CommandSyntaxException;
	}
	public static class SelectorScoreHolders implements ScoreHolderArgumentType.ScoreHolders {
		private EntitySelector selector;
		public SelectorScoreHolders(EntitySelector selector) { throw new UnsupportedOperationException(); }
		public Collection<ScoreHolder> getNames(ServerCommandSource serverCommandSource, Supplier<Collection<ScoreHolder>> supplier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public SelectorScoreHolders() {}
	}
	public static class Serializer implements ArgumentSerializer<ScoreHolderArgumentType, ScoreHolderArgumentType.Serializer.Properties> {
		private static byte MULTIPLE_FLAG;
		public void writePacket(ScoreHolderArgumentType.Serializer.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public ScoreHolderArgumentType.Serializer.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public void writeJson(ScoreHolderArgumentType.Serializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public ScoreHolderArgumentType.Serializer.Properties getArgumentTypeProperties(ScoreHolderArgumentType scoreHolderArgumentType) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<ScoreHolderArgumentType> {
			public boolean multiple;
			public Properties(boolean multiple) { throw new UnsupportedOperationException(); }
			public ScoreHolderArgumentType createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<ScoreHolderArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	public ScoreHolderArgumentType() {}
}
