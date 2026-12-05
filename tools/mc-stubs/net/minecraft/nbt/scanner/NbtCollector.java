package net.minecraft.nbt.scanner;

import net.minecraft.nbt.*;
import org.jspecify.annotations.Nullable;
import java.util.ArrayDeque;
import java.util.Deque;

public class NbtCollector implements NbtScanner {
	private Deque<NbtCollector.Node> queue;
	public NbtCollector() { throw new UnsupportedOperationException(); }
	public NbtElement getRoot() { throw new UnsupportedOperationException(); }
	protected int getDepth() { throw new UnsupportedOperationException(); }
	private void append(NbtElement nbt) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitEnd() { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitString(String value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitByte(byte value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitShort(short value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitInt(int value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitLong(long value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitFloat(float value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitDouble(double value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitByteArray(byte[] value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitIntArray(int[] value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitLongArray(long[] value) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result visitListMeta(NbtType<?> entryType, int length) { throw new UnsupportedOperationException(); }
	public NbtScanner.NestedResult startListItem(NbtType<?> type, int index) { throw new UnsupportedOperationException(); }
	public NbtScanner.NestedResult visitSubNbtType(NbtType<?> type) { throw new UnsupportedOperationException(); }
	public NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) { throw new UnsupportedOperationException(); }
	private void pushStack(NbtType<?> type) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result endNested() { throw new UnsupportedOperationException(); }
	public NbtScanner.Result start(NbtType<?> rootType) { throw new UnsupportedOperationException(); }
	static class CompoundNode implements NbtCollector.Node {
		private NbtCompound value;
		private String key;
		public void setKey(String key) { throw new UnsupportedOperationException(); }
		public void append(NbtElement value) { throw new UnsupportedOperationException(); }
		public NbtElement getValue() { throw new UnsupportedOperationException(); }
	}
	static class ListNode implements NbtCollector.Node {
		private NbtList value;
		public void append(NbtElement element) { throw new UnsupportedOperationException(); }
		public NbtElement getValue() { throw new UnsupportedOperationException(); }
	}
	interface Node {
		default void setKey(String key) { throw new UnsupportedOperationException(); }
		void append(NbtElement value);
		NbtElement getValue();
	}
	static class RootNode implements NbtCollector.Node {
		private NbtElement value;
		public void append(NbtElement value) { throw new UnsupportedOperationException(); }
		public NbtElement getValue() { throw new UnsupportedOperationException(); }
	}
}
