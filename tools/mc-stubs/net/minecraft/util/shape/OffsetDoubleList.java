package net.minecraft.util.shape;

import it.unimi.dsi.fastutil.doubles.AbstractDoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleList;

public class OffsetDoubleList extends AbstractDoubleList {
	private DoubleList oldList;
	private double offset;
	public OffsetDoubleList(DoubleList oldList, double offset) { throw new UnsupportedOperationException(); }
	public double getDouble(int position) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public OffsetDoubleList() {}
}
