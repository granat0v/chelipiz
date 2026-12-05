package net.minecraft.world.storage;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.BitSet;

public class SectorMap {
	private BitSet bitSet;
	public void allocate(int start, int size) { throw new UnsupportedOperationException(); }
	public void free(int start, int size) { throw new UnsupportedOperationException(); }
	public int allocate(int size) { throw new UnsupportedOperationException(); }
	public IntSet getAllocatedBits() { throw new UnsupportedOperationException(); }
}
