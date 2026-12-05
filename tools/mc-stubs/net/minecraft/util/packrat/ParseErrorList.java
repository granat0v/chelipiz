package net.minecraft.util.packrat;

import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public interface ParseErrorList<S> {
	void add(int cursor, Suggestable<S> suggestions, Object reason);
	default void add(int cursor, Object reason) { throw new UnsupportedOperationException(); }
	void setCursor(int cursor);
	class Impl<S> implements ParseErrorList<S> {
		private static int INITIAL_CAPACITY;
		private Entry<S>[] errors;
		private int topIndex;
		private int cursor;
		private void moveCursor(int newCursor) { throw new UnsupportedOperationException(); }
		public void setCursor(int cursor) { throw new UnsupportedOperationException(); }
		public void add(int cursor, Suggestable<S> suggestions, Object reason) { throw new UnsupportedOperationException(); }
		private void addEntry(Suggestable<S> suggestions, Object reason) { throw new UnsupportedOperationException(); }
		public List<ParseError<S>> getErrors() { throw new UnsupportedOperationException(); }
		public int getCursor() { throw new UnsupportedOperationException(); }
		static class Entry<S> {
			public Suggestable<S> suggestions;
			public Object reason;
		}
	}
	class Noop<S> implements ParseErrorList<S> {
		public void add(int cursor, Suggestable<S> suggestions, Object reason) { throw new UnsupportedOperationException(); }
		public void setCursor(int cursor) { throw new UnsupportedOperationException(); }
	}
}
