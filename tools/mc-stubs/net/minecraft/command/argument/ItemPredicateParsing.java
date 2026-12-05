package net.minecraft.command.argument;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Dynamic;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtParsingRule;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.util.packrat.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class ItemPredicateParsing {
	public static <T, C, P>PackratParser<List<T>> createParser(ItemPredicateParsing.Callbacks<T, C, P> callbacks) { throw new UnsupportedOperationException(); }
	public interface Callbacks<T, C, P> {
		T itemMatchPredicate(ImmutableStringReader reader, Identifier id) throws CommandSyntaxException;
		Stream<Identifier> streamItemIds();
		T tagMatchPredicate(ImmutableStringReader reader, Identifier id) throws CommandSyntaxException;
		Stream<Identifier> streamTags();
		C componentCheck(ImmutableStringReader reader, Identifier id) throws CommandSyntaxException;
		Stream<Identifier> streamComponentIds();
		T componentMatchPredicate(ImmutableStringReader reader, C check, Dynamic<?> dynamic) throws CommandSyntaxException;
		T componentPresencePredicate(ImmutableStringReader reader, C check);
		P subPredicateCheck(ImmutableStringReader reader, Identifier id) throws CommandSyntaxException;
		Stream<Identifier> streamSubPredicateIds();
		T subPredicatePredicate(ImmutableStringReader reader, P check, Dynamic<?> dynamic) throws CommandSyntaxException;
		T negate(T predicate);
		T anyOf(List<T> predicates);
	}
	static class ComponentParsingRule<T, C, P> extends IdentifiableParsingRule<ItemPredicateParsing.Callbacks<T, C, P>, C> {
		public ComponentParsingRule(ParsingRuleEntry<StringReader, Identifier> idRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) { throw new UnsupportedOperationException(); }
		protected C parse(ImmutableStringReader reader, Identifier id) throws Exception { throw new UnsupportedOperationException(); }
		public Stream<Identifier> possibleIds() { throw new UnsupportedOperationException(); }
		public ComponentParsingRule() {}
	}
	static class ItemParsingRule<T, C, P> extends IdentifiableParsingRule<ItemPredicateParsing.Callbacks<T, C, P>, T> {
		public ItemParsingRule(ParsingRuleEntry<StringReader, Identifier> idRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) { throw new UnsupportedOperationException(); }
		protected T parse(ImmutableStringReader reader, Identifier id) throws Exception { throw new UnsupportedOperationException(); }
		public Stream<Identifier> possibleIds() { throw new UnsupportedOperationException(); }
		public ItemParsingRule() {}
	}
	static class SubPredicateParsingRule<T, C, P> extends IdentifiableParsingRule<ItemPredicateParsing.Callbacks<T, C, P>, P> {
		public SubPredicateParsingRule(ParsingRuleEntry<StringReader, Identifier> idRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) { throw new UnsupportedOperationException(); }
		protected P parse(ImmutableStringReader reader, Identifier id) throws Exception { throw new UnsupportedOperationException(); }
		public Stream<Identifier> possibleIds() { throw new UnsupportedOperationException(); }
		public SubPredicateParsingRule() {}
	}
	static class TagParsingRule<T, C, P> extends IdentifiableParsingRule<ItemPredicateParsing.Callbacks<T, C, P>, T> {
		public TagParsingRule(ParsingRuleEntry<StringReader, Identifier> idRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) { throw new UnsupportedOperationException(); }
		protected T parse(ImmutableStringReader reader, Identifier id) throws Exception { throw new UnsupportedOperationException(); }
		public Stream<Identifier> possibleIds() { throw new UnsupportedOperationException(); }
		public TagParsingRule() {}
	}
}
