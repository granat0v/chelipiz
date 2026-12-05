package net.minecraft.util;

import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringHelper {
	private static Pattern FORMATTING_CODE;
	private static Pattern LINE_BREAK;
	private static Pattern ENDS_WITH_LINE_BREAK;
	private static int MAX_CHAT_LENGTH;
	private static int MAX_PLAYER_NAME_LENGTH;
	private static int SECTION_SIGN;
	private static int DEL_CHAR;
	private static int MIN_VALID_CHAR;
	public static String formatTicks(int ticks, float tickRate) { throw new UnsupportedOperationException(); }
	public static String stripTextFormat(String text) { throw new UnsupportedOperationException(); }
	public static boolean isEmpty(String text) { throw new UnsupportedOperationException(); }
	public static String truncate(String text, int maxLength, boolean addEllipsis) { throw new UnsupportedOperationException(); }
	public static int countLines(String text) { throw new UnsupportedOperationException(); }
	public static boolean endsWithLineBreak(String text) { throw new UnsupportedOperationException(); }
	public static String truncateChat(String text) { throw new UnsupportedOperationException(); }
	public static boolean isValidChar(int c) { throw new UnsupportedOperationException(); }
	public static boolean isValidPlayerName(String name) { throw new UnsupportedOperationException(); }
	public static String stripInvalidChars(String string) { throw new UnsupportedOperationException(); }
	public static String stripInvalidChars(String string, boolean allowLinebreak) { throw new UnsupportedOperationException(); }
	public static boolean isWhitespace(int c) { throw new UnsupportedOperationException(); }
	public static boolean isBlank(String string) { throw new UnsupportedOperationException(); }
}
