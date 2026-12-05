package net.minecraft.util.collection;

import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.longs.Long2LongLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import net.minecraft.util.math.MathHelper;
import java.util.NoSuchElementException;

public class LinkedBlockPosHashSet extends LongLinkedOpenHashSet {
	private Storage buffer;
	public LinkedBlockPosHashSet(int expectedSize, float loadFactor) { throw new UnsupportedOperationException(); }
	public boolean add(long posLong) { throw new UnsupportedOperationException(); }
	public boolean rem(long posLong) { throw new UnsupportedOperationException(); }
	public long removeFirstLong() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	protected static class Storage extends Long2LongLinkedOpenHashMap {
		private static int STARTING_OFFSET;
		private static int HORIZONTAL_COLUMN_BIT_SEPARATION;
		private static int FIELD_SPACING;
		private static int Y_BIT_OFFSET;
		private static int X_BIT_OFFSET;
		private static int Z_BIT_OFFSET;
		private static long MAX_POSITION;
		private int lastWrittenIndex;
		private long lastWrittenKey;
		private int expectedSize;
		public Storage(int expectedSize, float loadFactor) { throw new UnsupportedOperationException(); }
		static long getKey(long posLong) { throw new UnsupportedOperationException(); }
		static int getBlockOffset(long posLong) { throw new UnsupportedOperationException(); }
		static long getBlockPosLong(long key, int offset) { throw new UnsupportedOperationException(); }
		public boolean add(long posLong) { throw new UnsupportedOperationException(); }
		private boolean insertNewGroup(int slot, long groupKey, long bitMask) { throw new UnsupportedOperationException(); }
		private boolean setBits(int index, long mask) { throw new UnsupportedOperationException(); }
		public boolean rem(long posLong) { throw new UnsupportedOperationException(); }
		private boolean unsetBits(long mask) { throw new UnsupportedOperationException(); }
		private boolean unsetBitsAt(int index, long mask) { throw new UnsupportedOperationException(); }
		public long removeFirstLong() { throw new UnsupportedOperationException(); }
		protected void rehash(int newN) { throw new UnsupportedOperationException(); }
		public Storage() {}
	}
	public LinkedBlockPosHashSet() {}
}
