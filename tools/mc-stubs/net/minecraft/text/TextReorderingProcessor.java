package net.minecraft.text;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

public class TextReorderingProcessor {
	private String string;
	private List<Style> styles;
	private Int2IntFunction reverser;
	public TextReorderingProcessor(String string, List<Style> styles, Int2IntFunction reverser) { throw new UnsupportedOperationException(); }
	public String getString() { throw new UnsupportedOperationException(); }
	public List<OrderedText> process(int start, int length, boolean reverse) { throw new UnsupportedOperationException(); }
	public static TextReorderingProcessor create(StringVisitable visitable) { throw new UnsupportedOperationException(); }
	public static TextReorderingProcessor create(StringVisitable visitable, Int2IntFunction reverser, UnaryOperator<String> shaper) { throw new UnsupportedOperationException(); }
	public TextReorderingProcessor() {}
}
