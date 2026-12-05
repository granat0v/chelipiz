package net.minecraft.util.shape;

import it.unimi.dsi.fastutil.doubles.AbstractDoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleList;

public class DisjointPairList extends AbstractDoubleList implements PairList {
	private DoubleList first;
	private DoubleList second;
	private boolean inverted;
	public DisjointPairList(DoubleList first, DoubleList second, boolean inverted) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean forEachPair(PairList.Consumer predicate) { throw new UnsupportedOperationException(); }
	private boolean iterateSections(PairList.Consumer predicate) { throw new UnsupportedOperationException(); }
	public double getDouble(int position) { throw new UnsupportedOperationException(); }
	public DoubleList getPairs() { throw new UnsupportedOperationException(); }
	public DisjointPairList() {}
}
