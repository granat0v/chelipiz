package net.minecraft.util.shape;

import com.google.common.math.IntMath;
import it.unimi.dsi.fastutil.doubles.DoubleList;

public final class FractionalPairList implements PairList {
	private FractionalDoubleList mergedList;
	private int firstSectionCount;
	private int gcd;
	public FractionalPairList(int i, int j) { throw new UnsupportedOperationException(); }
	public boolean forEachPair(PairList.Consumer predicate) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public DoubleList getPairs() { throw new UnsupportedOperationException(); }
	public FractionalPairList() {}
}
