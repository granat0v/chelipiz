package net.minecraft.text;

import net.minecraft.util.Formatting;
import net.minecraft.util.Unit;
import java.util.Optional;

public class TextVisitFactory {
	private static int REPLACEMENT_CODE_POINT;
	private static char SECTION_SIGN;
	private static Optional<Object> VISIT_TERMINATED;
	private static boolean visitRegularCharacter(Style style, CharacterVisitor visitor, int index, char ch) { throw new UnsupportedOperationException(); }
	public static boolean visitForwards(String text, Style style, CharacterVisitor visitor) { throw new UnsupportedOperationException(); }
	public static boolean visitBackwards(String text, Style style, CharacterVisitor visitor) { throw new UnsupportedOperationException(); }
	public static boolean visitFormatted(String text, Style style, CharacterVisitor visitor) { throw new UnsupportedOperationException(); }
	public static boolean visitFormatted(String text, int startIndex, Style style, CharacterVisitor visitor) { throw new UnsupportedOperationException(); }
	public static boolean visitFormatted(String text, int startIndex, Style startingStyle, Style resetStyle, CharacterVisitor visitor) { throw new UnsupportedOperationException(); }
	public static boolean visitFormatted(StringVisitable text, Style style, CharacterVisitor visitor) { throw new UnsupportedOperationException(); }
	public static String validateSurrogates(String text) { throw new UnsupportedOperationException(); }
	public static String removeFormattingCodes(StringVisitable text) { throw new UnsupportedOperationException(); }
}
