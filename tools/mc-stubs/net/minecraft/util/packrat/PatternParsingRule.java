package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PatternParsingRule implements ParsingRule<StringReader, String> {
	private Pattern pattern;
	private CursorExceptionType<CommandSyntaxException> exception;
	public PatternParsingRule(Pattern pattern, CursorExceptionType<CommandSyntaxException> exception) { throw new UnsupportedOperationException(); }
	public String parse(ParsingState<StringReader> parsingState) { throw new UnsupportedOperationException(); }
	public PatternParsingRule() {}
}
