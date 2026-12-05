package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import org.jspecify.annotations.Nullable;

public abstract class NumeralParsingRule implements ParsingRule<StringReader, String> {
	private CursorExceptionType<CommandSyntaxException> invalidCharException;
	private CursorExceptionType<CommandSyntaxException> unexpectedUnderscoreException;
	public NumeralParsingRule(CursorExceptionType<CommandSyntaxException> invalidCharException, CursorExceptionType<CommandSyntaxException> unexpectedUnderscoreException) { throw new UnsupportedOperationException(); }
	public String parse(ParsingState<StringReader> state) { throw new UnsupportedOperationException(); }
	protected abstract boolean accepts(char c);
	public NumeralParsingRule() {}
}
