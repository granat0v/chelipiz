package net.minecraft.text;

import com.google.common.collect.Lists;
import net.minecraft.util.Formatting;
import net.minecraft.util.Language;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.UnaryOperator;

public final class MutableText implements Text {
	private TextContent content;
	private List<Text> siblings;
	private Style style;
	private OrderedText ordered;
	private Language language;
	public MutableText(TextContent content, List<Text> siblings, Style style) { throw new UnsupportedOperationException(); }
	public static MutableText of(TextContent content) { throw new UnsupportedOperationException(); }
	public TextContent getContent() { throw new UnsupportedOperationException(); }
	public List<Text> getSiblings() { throw new UnsupportedOperationException(); }
	public MutableText setStyle(Style style) { throw new UnsupportedOperationException(); }
	public Style getStyle() { throw new UnsupportedOperationException(); }
	public MutableText append(String text) { throw new UnsupportedOperationException(); }
	public MutableText append(Text text) { throw new UnsupportedOperationException(); }
	public MutableText styled(UnaryOperator<Style> styleUpdater) { throw new UnsupportedOperationException(); }
	public MutableText fillStyle(Style styleOverride) { throw new UnsupportedOperationException(); }
	public MutableText formatted(Formatting... formattings) { throw new UnsupportedOperationException(); }
	public MutableText formatted(Formatting formatting) { throw new UnsupportedOperationException(); }
	public MutableText withColor(int color) { throw new UnsupportedOperationException(); }
	public MutableText withoutShadow() { throw new UnsupportedOperationException(); }
	public OrderedText asOrderedText() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public MutableText() {}
}
