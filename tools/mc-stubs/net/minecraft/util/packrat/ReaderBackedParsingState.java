package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;

public class ReaderBackedParsingState extends ParsingStateImpl<StringReader> {
	private StringReader reader;
	public ReaderBackedParsingState(ParseErrorList<StringReader> errors, StringReader reader) { throw new UnsupportedOperationException(); }
	public StringReader getReader() { throw new UnsupportedOperationException(); }
	public int getCursor() { throw new UnsupportedOperationException(); }
	public void setCursor(int cursor) { throw new UnsupportedOperationException(); }
	public ReaderBackedParsingState() {}
}
