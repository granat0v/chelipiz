package net.minecraft.text;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Stream;

public final class TextColor {
	private static int RGB_MASK;
	private static String RGB_PREFIX;
	public static Codec<TextColor> CODEC;
	private static Map<Formatting, TextColor> FORMATTING_TO_COLOR;
	private static Map<String, TextColor> BY_NAME;
	private int rgb;
	private String name;
	public TextColor(int rgb, String name) { throw new UnsupportedOperationException(); }
	public TextColor(int rgb) { throw new UnsupportedOperationException(); }
	public int getRgb() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public String getHexCode() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static TextColor fromFormatting(Formatting formatting) { throw new UnsupportedOperationException(); }
	public static TextColor fromRgb(int rgb) { throw new UnsupportedOperationException(); }
	public static DataResult<TextColor> parse(String name) { throw new UnsupportedOperationException(); }
	public TextColor() {}
}
