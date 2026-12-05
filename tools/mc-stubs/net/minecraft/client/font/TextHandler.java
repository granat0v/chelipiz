package net.minecraft.client.font;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.TextCollector;
import net.minecraft.text.*;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

public class TextHandler {
	public TextHandler.WidthRetriever widthRetriever;
	public TextHandler(TextHandler.WidthRetriever widthRetriever) { throw new UnsupportedOperationException(); }
	public float getWidth(String text) { throw new UnsupportedOperationException(); }
	public float getWidth(StringVisitable text) { throw new UnsupportedOperationException(); }
	public float getWidth(OrderedText text) { throw new UnsupportedOperationException(); }
	public int getTrimmedLength(String text, int maxWidth, Style style) { throw new UnsupportedOperationException(); }
	public String trimToWidth(String text, int maxWidth, Style style) { throw new UnsupportedOperationException(); }
	public String trimToWidthBackwards(String text, int maxWidth, Style style) { throw new UnsupportedOperationException(); }
	public StringVisitable trimToWidth(StringVisitable text, int width, Style style) { throw new UnsupportedOperationException(); }
	public int getEndingIndex(String text, int maxWidth, Style style) { throw new UnsupportedOperationException(); }
	public static int moveCursorByWords(String text, int offset, int cursor, boolean consumeSpaceOrBreak) { throw new UnsupportedOperationException(); }
	public void wrapLines(String text, int maxWidth, Style style, boolean retainTrailingWordSplit, TextHandler.LineWrappingConsumer consumer) { throw new UnsupportedOperationException(); }
	public List<StringVisitable> wrapLines(String text, int maxWidth, Style style) { throw new UnsupportedOperationException(); }
	public List<StringVisitable> wrapLines(StringVisitable text, int maxWidth, Style style) { throw new UnsupportedOperationException(); }
	public void wrapLines(StringVisitable text, int maxWidth, Style style, BiConsumer<StringVisitable, Boolean> lineConsumer) { throw new UnsupportedOperationException(); }
	class LineBreakingVisitor implements CharacterVisitor {
		private float maxWidth;
		private int endIndex;
		private Style endStyle;
		private boolean nonEmpty;
		private float totalWidth;
		private int lastSpaceBreak;
		private Style lastSpaceStyle;
		private int count;
		private int startOffset;
		public LineBreakingVisitor(float maxWidth) { throw new UnsupportedOperationException(); }
		public boolean accept(int index, Style style, int codePoint) { throw new UnsupportedOperationException(); }
		private boolean breakLine(int finishIndex, Style finishStyle) { throw new UnsupportedOperationException(); }
		private boolean hasLineBreak() { throw new UnsupportedOperationException(); }
		public int getEndingIndex() { throw new UnsupportedOperationException(); }
		public Style getEndingStyle() { throw new UnsupportedOperationException(); }
		public void offset(int extraOffset) { throw new UnsupportedOperationException(); }
		public LineBreakingVisitor() {}
	}
	static class LineWrappingCollector {
		public List<TextHandler.StyledString> parts;
		private String joined;
		public LineWrappingCollector(List<TextHandler.StyledString> parts) { throw new UnsupportedOperationException(); }
		public char charAt(int index) { throw new UnsupportedOperationException(); }
		public StringVisitable collectLine(int lineLength, int skippedLength, Style style) { throw new UnsupportedOperationException(); }
		public StringVisitable collectRemainders() { throw new UnsupportedOperationException(); }
		public LineWrappingCollector() {}
	}
	public interface LineWrappingConsumer {
		void accept(Style style, int start, int end);
	}
	static class StyledString implements StringVisitable {
		public String literal;
		public Style style;
		public StyledString(String literal, Style style) { throw new UnsupportedOperationException(); }
		public <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
		public <T>Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) { throw new UnsupportedOperationException(); }
		public StyledString() {}
	}
	class WidthLimitingVisitor implements CharacterVisitor {
		private float widthLeft;
		private int length;
		public WidthLimitingVisitor(float maxWidth) { throw new UnsupportedOperationException(); }
		public boolean accept(int index, Style style, int codePoint) { throw new UnsupportedOperationException(); }
		public int getLength() { throw new UnsupportedOperationException(); }
		public void resetLength() { throw new UnsupportedOperationException(); }
		public WidthLimitingVisitor() {}
	}
	public interface WidthRetriever {
		float getWidth(int codePoint, Style style);
	}
	public TextHandler() {}
}
