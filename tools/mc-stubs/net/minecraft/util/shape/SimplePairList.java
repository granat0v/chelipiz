package net.minecraft.util.shape;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleLists;

public class SimplePairList implements PairList {
	private static DoubleList ZERO;
	private double[] valueIndices;
	private int[] minValues;
	private int[] maxValues;
	private int size;
	public SimplePairList(DoubleList first, DoubleList second, boolean includeFirstOnly, boolean includeSecondOnly) { throw new UnsupportedOperationException(); }
	public boolean forEachPair(PairList.Consumer predicate) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public DoubleList getPairs() { throw new UnsupportedOperationException(); }
	public SimplePairList() {}
}
