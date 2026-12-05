package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import org.jspecify.annotations.Nullable;

public class UnquotedStringParsingRule implements ParsingRule<StringReader, String> {
	private int minLength;
	private CursorExceptionType<CommandSyntaxException> tooShortException;
	public UnquotedStringParsingRule(int minLength, CursorExceptionType<CommandSyntaxException> tooShortException) { throw new UnsupportedOperationException(); }
	public String parse(ParsingState<StringReader> parsingState) { throw new UnsupportedOperationException(); }
	public UnquotedStringParsingRule() {}
}
