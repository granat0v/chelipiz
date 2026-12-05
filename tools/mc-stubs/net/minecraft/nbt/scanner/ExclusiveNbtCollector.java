package net.minecraft.nbt.scanner;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtType;
import java.util.ArrayDeque;
import java.util.Deque;

public class ExclusiveNbtCollector extends NbtCollector {
	private Deque<NbtTreeNode> treeStack;
	public ExclusiveNbtCollector(NbtScanQuery... excludedQueries) { throw new UnsupportedOperationException(); }
	public NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result endNested() { throw new UnsupportedOperationException(); }
	public ExclusiveNbtCollector() {}
}
