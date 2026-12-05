package net.minecraft.text;

import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.List;

public interface OrderedText {
	public static final OrderedText EMPTY = null;
	boolean accept(CharacterVisitor visitor);
	static OrderedText styled(int codePoint, Style style) { throw new UnsupportedOperationException(); }
	static OrderedText styledForwardsVisitedString(String string, Style style) { throw new UnsupportedOperationException(); }
	static OrderedText styledForwardsVisitedString(String string, Style style, Int2IntFunction codePointMapper) { throw new UnsupportedOperationException(); }
	static OrderedText styledBackwardsVisitedString(String string, Style style) { throw new UnsupportedOperationException(); }
	static OrderedText styledBackwardsVisitedString(String string, Style style, Int2IntFunction codePointMapper) { throw new UnsupportedOperationException(); }
	static CharacterVisitor map(CharacterVisitor visitor, Int2IntFunction codePointMapper) { throw new UnsupportedOperationException(); }
	static OrderedText empty() { throw new UnsupportedOperationException(); }
	static OrderedText of(OrderedText text) { throw new UnsupportedOperationException(); }
	static OrderedText concat(OrderedText first, OrderedText second) { throw new UnsupportedOperationException(); }
	static OrderedText concat(OrderedText... texts) { throw new UnsupportedOperationException(); }
	static OrderedText concat(List<OrderedText> texts) { throw new UnsupportedOperationException(); }
	static OrderedText innerConcat(OrderedText text1, OrderedText text2) { throw new UnsupportedOperationException(); }
	static OrderedText innerConcat(List<OrderedText> texts) { throw new UnsupportedOperationException(); }
}
