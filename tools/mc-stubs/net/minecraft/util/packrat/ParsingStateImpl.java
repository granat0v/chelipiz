package net.minecraft.util.packrat;

import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public abstract class ParsingStateImpl<S> implements ParsingState<S> {
	private ParsingStateImpl.MemoizedData[] memoStack;
	private ParseErrorList<S> errors;
	private ParseResults results;
	private ParsingStateImpl.Cutter[] cutters;
	private int topCutterIndex;
	private ParsingStateImpl<S>.ErrorSuppressing errorSuppressingState;
	public ParsingStateImpl(ParseErrorList<S> errors) { throw new UnsupportedOperationException(); }
	public ParseResults getResults() { throw new UnsupportedOperationException(); }
	public ParseErrorList<S> getErrors() { throw new UnsupportedOperationException(); }
	public <T>T parse(ParsingRuleEntry<S, T> rule) { throw new UnsupportedOperationException(); }
	private ParsingStateImpl.MemoizedData pushMemoizedData(int cursor) { throw new UnsupportedOperationException(); }
	public Cut pushCutter() { throw new UnsupportedOperationException(); }
	public void popCutter() { throw new UnsupportedOperationException(); }
	public ParsingState<S> getErrorSuppressingState() { throw new UnsupportedOperationException(); }
	static class Cutter implements Cut {
		private boolean cut;
		public void cut() { throw new UnsupportedOperationException(); }
		public boolean isCut() { throw new UnsupportedOperationException(); }
		public void reset() { throw new UnsupportedOperationException(); }
	}
	class ErrorSuppressing implements ParsingState<S> {
		private ParseErrorList<S> errors;
		public ParseErrorList<S> getErrors() { throw new UnsupportedOperationException(); }
		public ParseResults getResults() { throw new UnsupportedOperationException(); }
		public <T>T parse(ParsingRuleEntry<S, T> rule) { throw new UnsupportedOperationException(); }
		public S getReader() { throw new UnsupportedOperationException(); }
		public int getCursor() { throw new UnsupportedOperationException(); }
		public void setCursor(int cursor) { throw new UnsupportedOperationException(); }
		public Cut pushCutter() { throw new UnsupportedOperationException(); }
		public void popCutter() { throw new UnsupportedOperationException(); }
		public ParsingState<S> getErrorSuppressingState() { throw new UnsupportedOperationException(); }
	}
	static class MemoizedData {
		public static int SIZE_PER_SYMBOL;
		private static int MISSING;
		private Object[] values;
		private int top;
		public int get(Symbol<?> symbol) { throw new UnsupportedOperationException(); }
		public int push(Symbol<?> symbol) { throw new UnsupportedOperationException(); }
		public <T>ParsingStateImpl.MemoizedValue<T> get(int index) { throw new UnsupportedOperationException(); }
		public void put(int index, ParsingStateImpl.MemoizedValue<?> value) { throw new UnsupportedOperationException(); }
	}
	record MemoizedValue<T>(T value, int markAfterParse) {
		public static ParsingStateImpl.MemoizedValue<?> EMPTY;
		public static <T>ParsingStateImpl.MemoizedValue<T> empty() { throw new UnsupportedOperationException(); }
	}
	public ParsingStateImpl() {}
}
