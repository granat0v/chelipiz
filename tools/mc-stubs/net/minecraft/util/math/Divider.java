package net.minecraft.util.math;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.NoSuchElementException;

public class Divider implements IntIterator {
	private int divisor;
	private int quotient;
	private int mod;
	private int returnedCount;
	private int remainder;
	public Divider(int dividend, int divisor) { throw new UnsupportedOperationException(); }
	public boolean hasNext() { throw new UnsupportedOperationException(); }
	public int nextInt() { throw new UnsupportedOperationException(); }
	public static Iterable<Integer> asIterable(int dividend, int divisor) { throw new UnsupportedOperationException(); }
	public Divider() {}
}
