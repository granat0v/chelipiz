package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.EntitySelector;
import net.minecraft.command.EntitySelectorReader;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class GameProfileArgumentType implements ArgumentType<GameProfileArgumentType.GameProfileArgument> {
	private static Collection<String> EXAMPLES;
	public static SimpleCommandExceptionType UNKNOWN_PLAYER_EXCEPTION;
	public static Collection<PlayerConfigEntry> getProfileArgument(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static GameProfileArgumentType gameProfile() { throw new UnsupportedOperationException(); }
	public <S>GameProfileArgumentType.GameProfileArgument parse(StringReader stringReader, S object) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public GameProfileArgumentType.GameProfileArgument parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static GameProfileArgumentType.GameProfileArgument parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public interface GameProfileArgument {
		Collection<PlayerConfigEntry> getNames(ServerCommandSource source) throws CommandSyntaxException;
	}
	public static class SelectorBacked implements GameProfileArgumentType.GameProfileArgument {
		private EntitySelector selector;
		public SelectorBacked(EntitySelector selector) { throw new UnsupportedOperationException(); }
		public Collection<PlayerConfigEntry> getNames(ServerCommandSource serverCommandSource) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public SelectorBacked() {}
	}
}
