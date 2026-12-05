package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import org.jspecify.annotations.Nullable;

public abstract class TokenParsingRule implements ParsingRule<StringReader, String> {
	private int minLength;
	private int maxLength;
	private CursorExceptionType<CommandSyntaxException> tooShortException;
	public TokenParsingRule(int minLength, CursorExceptionType<CommandSyntaxException> tooShortException) { throw new UnsupportedOperationException(); }
	public TokenParsingRule(int minLength, int maxLength, CursorExceptionType<CommandSyntaxException> tooShortException) { throw new UnsupportedOperationException(); }
	public String parse(ParsingState<StringReader> parsingState) { throw new UnsupportedOperationException(); }
	protected abstract boolean isValidChar(char c);
	public TokenParsingRule() {}
}
