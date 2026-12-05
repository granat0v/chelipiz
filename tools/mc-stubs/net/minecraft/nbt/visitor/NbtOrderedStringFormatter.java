package net.minecraft.nbt.visitor;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.nbt.*;
import net.minecraft.util.Util;
import java.util.*;
import java.util.regex.Pattern;

public class NbtOrderedStringFormatter implements NbtElementVisitor {
	private static Map<String, List<String>> ENTRY_ORDER_OVERRIDES;
	private static Set<String> IGNORED_PATHS;
	private static Pattern SIMPLE_NAME;
	private static String KEY_VALUE_SEPARATOR;
	private static String ENTRY_SEPARATOR;
	private String prefix;
	private int indentationLevel;
	private List<String> pathParts;
	private String result;
	public NbtOrderedStringFormatter() { throw new UnsupportedOperationException(); }
	public NbtOrderedStringFormatter(String prefix, int indentationLevel, List<String> pathParts) { throw new UnsupportedOperationException(); }
	public String apply(NbtElement element) { throw new UnsupportedOperationException(); }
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
	private void popPathPart() { throw new UnsupportedOperationException(); }
	private void pushPathPart(String part) { throw new UnsupportedOperationException(); }
	protected List<String> getSortedNames(NbtCompound compound) { throw new UnsupportedOperationException(); }
	public String joinPath() { throw new UnsupportedOperationException(); }
	protected static String escapeName(String name) { throw new UnsupportedOperationException(); }
	public void visitEnd(NbtEnd element) { throw new UnsupportedOperationException(); }
}
