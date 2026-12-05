package net.minecraft.util.packrat;

import org.jspecify.annotations.Nullable;

public interface ParsingRule<S, T> {
	T parse(ParsingState<S> state);
	static <S, T>ParsingRule<S, T> of(Term<S> term, RuleAction<S, T> action) { throw new UnsupportedOperationException(); }
	static <S, T>ParsingRule<S, T> of(Term<S> term, StatelessAction<S, T> action) { throw new UnsupportedOperationException(); }
	interface RuleAction<S, T> {
		T run(ParsingState<S> state);
	}
	record SimpleRule<S, T>(RuleAction<S, T> action, Term<S> child) implements ParsingRule<S, T> {
		public T parse(ParsingState<S> state) { throw new UnsupportedOperationException(); }
	}
	interface StatelessAction<S, T> extends RuleAction<S, T> {
		T run(ParseResults results);
		default T run(ParsingState<S> state) { throw new UnsupportedOperationException(); }
	}
}
