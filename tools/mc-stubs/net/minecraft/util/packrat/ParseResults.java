package net.minecraft.util.packrat;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class ParseResults {
	private static int MISSING;
	private static int ENTRY_SIZE;
	private static Object FRAME;
	private Object[] stack;
	private int stackTop;
	private int stackBottom;
	public ParseResults() { throw new UnsupportedOperationException(); }
	private int indexOf(Symbol<?> symbol) { throw new UnsupportedOperationException(); }
	public int indexOf(Symbol<?>... symbols) { throw new UnsupportedOperationException(); }
	private void expandIfNeeded(int amount) { throw new UnsupportedOperationException(); }
	private void addFrame() { throw new UnsupportedOperationException(); }
	public void pushFrame() { throw new UnsupportedOperationException(); }
	private int getPreviousStackBottom(int current) { throw new UnsupportedOperationException(); }
	public void popFrame() { throw new UnsupportedOperationException(); }
	public void duplicateFrames() { throw new UnsupportedOperationException(); }
	public void clearFrameValues() { throw new UnsupportedOperationException(); }
	public void chooseCurrentFrame() { throw new UnsupportedOperationException(); }
	public <T>void put(Symbol<T> symbol, T value) { throw new UnsupportedOperationException(); }
	public <T>T get(Symbol<T> symbol) { throw new UnsupportedOperationException(); }
	public <T>T getOrThrow(Symbol<T> symbol) { throw new UnsupportedOperationException(); }
	public <T>T getOrDefault(Symbol<T> symbol, T fallback) { throw new UnsupportedOperationException(); }
	public final <T>T getAny(Symbol<? extends T>... symbols) { throw new UnsupportedOperationException(); }
	public final <T>T getAnyOrThrow(Symbol<? extends T>... symbols) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Map<Symbol<?>, ?> toSymbolKeyedMap() { throw new UnsupportedOperationException(); }
	public boolean areFramesPlacedCorrectly() { throw new UnsupportedOperationException(); }
	private boolean isValid() { throw new UnsupportedOperationException(); }
}
