package net.minecraft.util;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public enum Formatting implements StringIdentifiable {
	BLACK, DARK_BLUE, DARK_GREEN, DARK_AQUA, DARK_RED, DARK_PURPLE, GOLD, GRAY, DARK_GRAY, BLUE, GREEN, AQUA, RED, LIGHT_PURPLE, YELLOW, WHITE, OBFUSCATED, BOLD, STRIKETHROUGH, UNDERLINE, ITALIC, RESET;
	Formatting() {}
	public static Codec<Formatting> CODEC;
	public static Codec<Formatting> COLOR_CODEC;
	public static char FORMATTING_CODE_PREFIX;
	private static Map<String, Formatting> BY_NAME;
	private static Pattern FORMATTING_CODE_PATTERN;
	private String name;
	private char code;
	private boolean modifier;
	private String stringValue;
	private int colorIndex;
	private Integer colorValue;
	private static String sanitize(String name) { throw new UnsupportedOperationException(); }
	Formatting(String name, char code, int colorIndex, Integer colorValue) { throw new UnsupportedOperationException(); }
	Formatting(String name, char code, boolean modifier) { throw new UnsupportedOperationException(); }
	Formatting(String name, char code, boolean modifier, int colorIndex, Integer colorValue) { throw new UnsupportedOperationException(); }
	public char getCode() { throw new UnsupportedOperationException(); }
	public int getColorIndex() { throw new UnsupportedOperationException(); }
	public boolean isModifier() { throw new UnsupportedOperationException(); }
	public boolean isColor() { throw new UnsupportedOperationException(); }
	public Integer getColorValue() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static String strip(String string) { throw new UnsupportedOperationException(); }
	public static Formatting byName(String name) { throw new UnsupportedOperationException(); }
	public static Formatting byColorIndex(int colorIndex) { throw new UnsupportedOperationException(); }
	public static Formatting byCode(char code) { throw new UnsupportedOperationException(); }
	public static Collection<String> getNames(boolean colors, boolean modifiers) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
