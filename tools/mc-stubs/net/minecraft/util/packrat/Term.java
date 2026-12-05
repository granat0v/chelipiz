package net.minecraft.util.packrat;

import java.util.ArrayList;
import java.util.List;

public interface Term<S> {
	boolean matches(ParsingState<S> state, ParseResults results, Cut cut);
	static <S, T>Term<S> always(Symbol<T> symbol, T value) { throw new UnsupportedOperationException(); }
	static <S>Term<S> sequence(Term<S>... terms) { throw new UnsupportedOperationException(); }
	static <S>Term<S> anyOf(Term<S>... terms) { throw new UnsupportedOperationException(); }
	static <S>Term<S> optional(Term<S> term) { throw new UnsupportedOperationException(); }
	static <S, T>Term<S> repeated(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName) { throw new UnsupportedOperationException(); }
	static <S, T>Term<S> repeated(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, int minRepetitions) { throw new UnsupportedOperationException(); }
	static <S, T>Term<S> repeatWithPossiblyTrailingSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator) { throw new UnsupportedOperationException(); }
	static <S, T>Term<S> repeatWithPossiblyTrailingSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator, int minRepetitions) { throw new UnsupportedOperationException(); }
	static <S, T>Term<S> repeatWithSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator) { throw new UnsupportedOperationException(); }
	static <S, T>Term<S> repeatWithSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator, int minRepetitions) { throw new UnsupportedOperationException(); }
	static <S>Term<S> positiveLookahead(Term<S> term) { throw new UnsupportedOperationException(); }
	static <S>Term<S> negativeLookahead(Term<S> term) { throw new UnsupportedOperationException(); }
	static <S>Term<S> cutting() { throw new UnsupportedOperationException(); }
	static <S>Term<S> epsilon() { throw new UnsupportedOperationException(); }
	static <S>Term<S> fail(Object reason) { throw new UnsupportedOperationException(); }
	public record AlwaysTerm<S, T>(Symbol<T> name, T value) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
	public record AnyOfTerm<S>(Term<S> elements) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
	public record LookaheadTerm<S>(Term<S> term, boolean positive) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
	public record OptionalTerm<S>(Term<S> term) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
	public record RepeatWithSeparatorTerm<S, T>(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator, int minRepetitions, boolean allowTrailingSeparator) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
	public record RepeatedTerm<S, T>(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, int minRepetitions) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
	public record SequenceTerm<S>(Term<S> elements) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
}
