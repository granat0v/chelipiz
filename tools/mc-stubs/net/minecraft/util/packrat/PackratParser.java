package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public record PackratParser<T>(ParsingRules<StringReader> rules, ParsingRuleEntry<StringReader, T> top) implements Parser<T> {
	public Optional<T> startParsing(ParsingState<StringReader> state) { throw new UnsupportedOperationException(); }
	public T parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
}
