package net.minecraft.command;

import com.google.common.base.CharMatcher;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.permission.PermissionSource;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface CommandSource extends PermissionSource {
	public static final CharMatcher SUGGESTION_MATCH_PREFIX = null;
	public static final int COLON_CHAR_CODE = 0;
	Collection<String> getPlayerNames();
	default Collection<String> getChatSuggestions() { throw new UnsupportedOperationException(); }
	default Collection<String> getEntitySuggestions() { throw new UnsupportedOperationException(); }
	Collection<String> getTeamNames();
	Stream<Identifier> getSoundIds();
	CompletableFuture<Suggestions> getCompletions(CommandContext<?> context);
	default Collection<RelativePosition> getBlockPositionSuggestions() { throw new UnsupportedOperationException(); }
	default Collection<RelativePosition> getPositionSuggestions() { throw new UnsupportedOperationException(); }
	Set<RegistryKey<World>> getWorldKeys();
	DynamicRegistryManager getRegistryManager();
	FeatureSet getEnabledFeatures();
	default void suggestIdentifiers(RegistryWrapper<?> registry, SuggestedIdType suggestedIdType, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	static <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder, RegistryKey<? extends Registry<?>> registryRef, SuggestedIdType suggestedIdType) { throw new UnsupportedOperationException(); }
	CompletableFuture<Suggestions> listIdSuggestions(RegistryKey<? extends Registry<?>> registryRef, SuggestedIdType suggestedIdType, SuggestionsBuilder builder, CommandContext<?> context);
	static <T>void forEachMatching(Iterable<T> candidates, String remaining, Function<T, Identifier> identifier, Consumer<T> action) { throw new UnsupportedOperationException(); }
	static <T>void forEachMatching(Iterable<T> candidates, String remaining, String prefix, Function<T, Identifier> identifier, Consumer<T> action) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestIdentifiers(Iterable<Identifier> candidates, SuggestionsBuilder builder, String prefix) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestIdentifiers(Stream<Identifier> candidates, SuggestionsBuilder builder, String prefix) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestIdentifiers(Iterable<Identifier> candidates, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	static <T>CompletableFuture<Suggestions> suggestFromIdentifier(Iterable<T> candidates, SuggestionsBuilder builder, Function<T, Identifier> identifier, Function<T, Message> tooltip) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestIdentifiers(Stream<Identifier> candidates, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	static <T>CompletableFuture<Suggestions> suggestFromIdentifier(Stream<T> candidates, SuggestionsBuilder builder, Function<T, Identifier> identifier, Function<T, Message> tooltip) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestPositions(String remaining, Collection<RelativePosition> candidates, SuggestionsBuilder builder, Predicate<String> predicate) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestColumnPositions(String remaining, Collection<RelativePosition> candidates, SuggestionsBuilder builder, Predicate<String> predicate) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestMatching(Iterable<String> candidates, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestMatching(Stream<String> candidates, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	static CompletableFuture<Suggestions> suggestMatching(String[] candidates, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	static <T>CompletableFuture<Suggestions> suggestMatching(Iterable<T> candidates, SuggestionsBuilder builder, Function<T, String> suggestionText, Function<T, Message> tooltip) { throw new UnsupportedOperationException(); }
	static boolean shouldSuggest(String remaining, String candidate) { throw new UnsupportedOperationException(); }
	class RelativePosition {
		public static RelativePosition ZERO_LOCAL;
		public static RelativePosition ZERO_WORLD;
		public String x;
		public String y;
		public String z;
		public RelativePosition(String x, String y, String z) { throw new UnsupportedOperationException(); }
		public RelativePosition() {}
	}
	enum SuggestedIdType {
		TAGS, ELEMENTS, ALL;
		public boolean canSuggestTags() { throw new UnsupportedOperationException(); }
		public boolean canSuggestElements() { throw new UnsupportedOperationException(); }
	}
}
