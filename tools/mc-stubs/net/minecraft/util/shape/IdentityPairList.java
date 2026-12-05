package net.minecraft.util.shape;

import it.unimi.dsi.fastutil.doubles.DoubleList;

public class IdentityPairList implements PairList {
	private DoubleList merged;
	public IdentityPairList(DoubleList values) { throw new UnsupportedOperationException(); }
	public boolean forEachPair(PairList.Consumer predicate) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public DoubleList getPairs() { throw new UnsupportedOperationException(); }
	public IdentityPairList() {}
}
