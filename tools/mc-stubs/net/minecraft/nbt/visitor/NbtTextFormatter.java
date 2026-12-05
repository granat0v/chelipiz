package net.minecraft.nbt.visitor;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.minecraft.nbt.*;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

public class NbtTextFormatter implements NbtElementVisitor {
	private static Logger LOGGER;
	private static int MAX_LIST_INLINE_SIZE;
	private static int MAX_ARRAY_DISPLAY_SIZE;
	private static int MAX_DEPTH_BEFORE_ELLIPSIS;
	private static Formatting NAME_COLOR;
	private static Formatting STRING_COLOR;
	private static Formatting NUMBER_COLOR;
	private static Formatting TYPE_SUFFIX_COLOR;
	private static Pattern SIMPLE_NAME;
	private static Text ELLIPSIS;
	private static Text BYTE_TYPE_SUFFIX;
	private static Text SHORT_TYPE_SUFFIX;
	private static Text INT_TYPE_SUFFIX;
	private static Text LONG_TYPE_SUFFIX;
	private static Text FLOAT_TYPE_SUFFIX;
	private static Text DOUBLE_TYPE_SUFFIX;
	private static Text ARRAY_BYTE_TYPE_SUFFIX;
	private static String ENTRY_SEPARATOR;
	private static String ENTRY_SEPARATOR_WITH_NEW_LINE;
	private static String ENTRY_SEPARATOR_WITH_SPACE;
	private String prefix;
	private int indentationLevel;
	private int depth;
	private MutableText result;
	public NbtTextFormatter(String prefix) { throw new UnsupportedOperationException(); }
	public Text apply(NbtElement element) { throw new UnsupportedOperationException(); }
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
	private static boolean shouldIndent(NbtList list) { throw new UnsupportedOperationException(); }
	public void visitList(NbtList element) { throw new UnsupportedOperationException(); }
	public void visitCompound(NbtCompound compound) { throw new UnsupportedOperationException(); }
	private void formatSubElement(NbtElement element, boolean indent) { throw new UnsupportedOperationException(); }
	protected static Text escapeName(String name) { throw new UnsupportedOperationException(); }
	public void visitEnd(NbtEnd element) { throw new UnsupportedOperationException(); }
	public NbtTextFormatter() {}
}
