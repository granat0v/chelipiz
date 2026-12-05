package net.minecraft.command.suggestion;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class SuggestionProviders {
	private static Map<Identifier, SuggestionProvider<CommandSource>> REGISTRY;
	private static Identifier ASK_SERVER_ID;
	public static SuggestionProvider<CommandSource> ASK_SERVER;
	public static SuggestionProvider<CommandSource> AVAILABLE_SOUNDS;
	public static SuggestionProvider<CommandSource> SUMMONABLE_ENTITIES;
	public static <S extends CommandSource>SuggestionProvider<S> register(Identifier id, SuggestionProvider<CommandSource> provider) { throw new UnsupportedOperationException(); }
	public static <S extends CommandSource>SuggestionProvider<S> cast(SuggestionProvider<CommandSource> suggestionProvider) { throw new UnsupportedOperationException(); }
	public static <S extends CommandSource>SuggestionProvider<S> byId(Identifier id) { throw new UnsupportedOperationException(); }
	public static Identifier computeId(SuggestionProvider<?> provider) { throw new UnsupportedOperationException(); }
	record LocalProvider(Identifier id, SuggestionProvider<CommandSource> provider) implements SuggestionProvider<CommandSource> {
		public CompletableFuture<Suggestions> getSuggestions(CommandContext<CommandSource> context, SuggestionsBuilder builder) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
}
