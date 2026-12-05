package net.minecraft.nbt.scanner;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSet.Builder;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtType;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Set;

public class SelectiveNbtCollector extends NbtCollector {
	private int queriesLeft;
	private Set<NbtType<?>> allPossibleTypes;
	private Deque<NbtTreeNode> selectionStack;
	public SelectiveNbtCollector(NbtScanQuery... queries) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result start(NbtType<?> rootType) { throw new UnsupportedOperationException(); }
	public NbtScanner.NestedResult visitSubNbtType(NbtType<?> type) { throw new UnsupportedOperationException(); }
	public NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result endNested() { throw new UnsupportedOperationException(); }
	public int getQueriesLeft() { throw new UnsupportedOperationException(); }
	public SelectiveNbtCollector() {}
}
