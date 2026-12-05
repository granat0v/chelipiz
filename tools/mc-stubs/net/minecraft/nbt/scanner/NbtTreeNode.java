package net.minecraft.nbt.scanner;

import net.minecraft.nbt.NbtType;
import java.util.HashMap;
import java.util.Map;

public record NbtTreeNode(int depth, Map<String, NbtType<?>> selectedFields, Map<String, NbtTreeNode> fieldsToRecurse) {
	public static NbtTreeNode createRoot() { throw new UnsupportedOperationException(); }
	public void add(NbtScanQuery query) { throw new UnsupportedOperationException(); }
	public boolean isTypeEqual(NbtType<?> type, String key) { throw new UnsupportedOperationException(); }
}
