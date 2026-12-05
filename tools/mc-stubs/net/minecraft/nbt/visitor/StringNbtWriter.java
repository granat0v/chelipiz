package net.minecraft.nbt.visitor;

import net.minecraft.nbt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.regex.Pattern;

public class StringNbtWriter implements NbtElementVisitor {
	private static Pattern QUOTATION_UNNECESSARY_PATTERN;
	private StringBuilder result;
	public String getString() { throw new UnsupportedOperationException(); }
	public void visitString(NbtString element) { throw new UnsupportedOperationException(); }
	public void visitByte(NbtByte element) { throw new UnsupportedOperationException(); }
	public void visitShort(NbtShort element) { throw new UnsupportedOperationException(); }
	public void visitInt(NbtInt element) { throw new UnsupportedOperationException(); }
	public void visitLong(NbtLong element) { throw new UnsupportedOperationException(); }
	public void visitFloat(NbtFloat element) { throw new UnsupportedOperationException(); }
	public void visitDouble(NbtDouble element) { throw new UnsupportedOperationException(); }
	public void visitByteArray(NbtByteArray element) { throw new UnsupportedOperationException(); }
	public void visitIntArray(NbtIntArray element) { throw new UnsupportedOperationException(); }
	public void visitLongArray(NbtLongArray element) { throw new UnsupportedOperationException(); }
	public void visitList(NbtList element) { throw new UnsupportedOperationException(); }
	public void visitCompound(NbtCompound compound) { throw new UnsupportedOperationException(); }
	private void appendKey(String key) { throw new UnsupportedOperationException(); }
	public void visitEnd(NbtEnd element) { throw new UnsupportedOperationException(); }
}
