package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public interface Parser<T> {
	T parse(StringReader reader) throws CommandSyntaxException;
	CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder);
	default <S>Parser<S> map(Function<T, S> mapper) { throw new UnsupportedOperationException(); }
	default <R, O>Parser<R> withDecoding(DynamicOps<O> ops, Parser<O> encodedParser, Codec<R> codec, DynamicCommandExceptionType invalidDataError) { throw new UnsupportedOperationException(); }
}
