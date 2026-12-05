package net.minecraft.util.packrat;

import org.jspecify.annotations.Nullable;
import java.util.Optional;

public interface ParsingState<S> {
	ParseResults getResults();
	ParseErrorList<S> getErrors();
	default <T>Optional<T> startParsing(ParsingRuleEntry<S, T> rule) { throw new UnsupportedOperationException(); }
	<T>T parse(ParsingRuleEntry<S, T> rule);
	S getReader();
	int getCursor();
	void setCursor(int cursor);
	Cut pushCutter();
	void popCutter();
	ParsingState<S> getErrorSuppressingState();
}
