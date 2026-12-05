package net.minecraft.nbt;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.primitives.UnsignedBytes;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JavaOps;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.bytes.ByteList;
import it.unimi.dsi.fastutil.chars.CharList;
import net.minecraft.text.Text;
import net.minecraft.util.packrat.*;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class SnbtParsing {
	private static DynamicCommandExceptionType NUMBER_PARSE_FAILURE_EXCEPTION;
	static DynamicCommandExceptionType EXPECTED_HEX_ESCAPE_EXCEPTION;
	private static DynamicCommandExceptionType INVALID_CODEPOINT_EXCEPTION;
	private static DynamicCommandExceptionType NO_SUCH_OPERATION_EXCEPTION;
	static CursorExceptionType<CommandSyntaxException> EXPECTED_INTEGER_TYPE_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> EXPECTED_FLOAT_TYPE_EXCEPTION;
	static CursorExceptionType<CommandSyntaxException> EXPECTED_NON_NEGATIVE_NUMBER_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> INVALID_CHARACTER_NAME_EXCEPTION;
	static CursorExceptionType<CommandSyntaxException> INVALID_ARRAY_ELEMENT_TYPE_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> INVALID_UNQUOTED_START_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> EXPECTED_UNQUOTED_STRING_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> INVALID_STRING_CONTENTS_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> EXPECTED_BINARY_NUMERAL_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> UNDERSCORE_NOT_ALLOWED_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> EXPECTED_DECIMAL_NUMERAL_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> EXPECTED_HEX_NUMERAL_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> EMPTY_KEY_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> LEADING_ZERO_NOT_ALLOWED_EXCEPTION;
	private static CursorExceptionType<CommandSyntaxException> INFINITY_NOT_ALLOWED_EXCEPTION;
	private static HexFormat HEX_FORMAT;
	private static char UNDERSCORE_CHAR;
	private static Pattern UNICODE_NAME_PATTERN;
	private static NumeralParsingRule BINARY_RULE;
	private static NumeralParsingRule DECIMAL_RULE;
	private static NumeralParsingRule HEX_RULE;
	private static TokenParsingRule UNQUOTED_STRING_RULE;
	private static Literals.CharacterLiteral DECIMAL_CHAR;
	static CursorExceptionType<CommandSyntaxException> toNumberParseFailure(NumberFormatException exception) { throw new UnsupportedOperationException(); }
	public static String escapeSpecialChar(char c) { throw new UnsupportedOperationException(); }
	private static boolean canUnquotedStringStartWith(char c) { throw new UnsupportedOperationException(); }
	static boolean isPartOfDecimal(char c) { throw new UnsupportedOperationException(); }
	static boolean containsUnderscore(String string) { throw new UnsupportedOperationException(); }
	private static void skipUnderscoreAndAppend(StringBuilder builder, String value) { throw new UnsupportedOperationException(); }
	static void append(StringBuilder builder, String value, boolean skipUnderscore) { throw new UnsupportedOperationException(); }
	static short parseUnsignedShort(String value, int radix) { throw new UnsupportedOperationException(); }
	private static <T>T decodeFloat(DynamicOps<T> ops, SnbtParsing.Sign sign, String intPart, String fractionalPart, SnbtParsing.SignedValue<String> exponent, SnbtParsing.NumericType type, ParsingState<?> state) { throw new UnsupportedOperationException(); }
	private static <T>T parseFiniteFloat(DynamicOps<T> ops, ParsingState<?> state, String value) { throw new UnsupportedOperationException(); }
	private static <T>T parseFiniteDouble(DynamicOps<T> ops, ParsingState<?> state, String value) { throw new UnsupportedOperationException(); }
	private static String join(List<String> values) { throw new UnsupportedOperationException(); }
	public static <T>PackratParser<T> createParser(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	enum ArrayType {
		BYTE, INT, LONG;
		ArrayType() {}
		private SnbtParsing.NumericType elementType;
		private Set<SnbtParsing.NumericType> castableTypes;
		ArrayType(SnbtParsing.NumericType elementType, SnbtParsing.NumericType... castableTypes) { throw new UnsupportedOperationException(); }
		public boolean isTypeAllowed(SnbtParsing.NumericType type) { throw new UnsupportedOperationException(); }
		public <T>T createEmpty(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
		public <T>T decode(DynamicOps<T> ops, List<SnbtParsing.IntValue> values, ParsingState<?> state) { throw new UnsupportedOperationException(); }
		protected Number decode(SnbtParsing.IntValue value, ParsingState<?> state) { throw new UnsupportedOperationException(); }
		private SnbtParsing.NumericType getType(SnbtParsing.NumberSuffix suffix) { throw new UnsupportedOperationException(); }
	}
	static class HexParsingRule extends TokenParsingRule {
		public HexParsingRule(int length) { throw new UnsupportedOperationException(); }
		protected boolean isValidChar(char c) { throw new UnsupportedOperationException(); }
		public HexParsingRule() {}
	}
	record IntValue(SnbtParsing.Sign sign, SnbtParsing.Radix base, String digits, SnbtParsing.NumberSuffix suffix) {
		private SnbtParsing.Signedness getSignedness() { throw new UnsupportedOperationException(); }
		private String toSignedString(SnbtParsing.Sign effectiveSign) { throw new UnsupportedOperationException(); }
		public <T>T decode(DynamicOps<T> ops, ParsingState<?> state) { throw new UnsupportedOperationException(); }
		public <T>T decode(DynamicOps<T> ops, SnbtParsing.NumericType type, ParsingState<?> state) { throw new UnsupportedOperationException(); }
	}
	record NumberSuffix(SnbtParsing.Signedness signed, SnbtParsing.NumericType type) {
		public static SnbtParsing.NumberSuffix DEFAULT;
	}
	enum NumericType {
		FLOAT, DOUBLE, BYTE, SHORT, INT, LONG;
	}
	enum Radix {
		BINARY, DECIMAL, HEX;
	}
	enum Sign {
		PLUS, MINUS;
		public void append(StringBuilder builder) { throw new UnsupportedOperationException(); }
	}
	record SignedValue<T>(SnbtParsing.Sign sign, T value) {
	}
	enum Signedness {
		SIGNED, UNSIGNED;
	}
}
