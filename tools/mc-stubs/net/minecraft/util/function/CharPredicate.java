package net.minecraft.util.function;

import java.util.Objects;

public interface CharPredicate {
	boolean test(char c);
	default CharPredicate and(CharPredicate predicate) { throw new UnsupportedOperationException(); }
	default CharPredicate negate() { throw new UnsupportedOperationException(); }
	default CharPredicate or(CharPredicate predicate) { throw new UnsupportedOperationException(); }
}
