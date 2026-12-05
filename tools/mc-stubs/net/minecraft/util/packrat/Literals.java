package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.chars.CharList;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface Literals {
	static Term<StringReader> string(String string) { throw new UnsupportedOperationException(); }
	static Term<StringReader> character(char c) { throw new UnsupportedOperationException(); }
	static Term<StringReader> character(char c1, char c2) { throw new UnsupportedOperationException(); }
	static StringReader createReader(String string, int cursor) { throw new UnsupportedOperationException(); }
	abstract class CharacterLiteral implements Term<StringReader> {
		private CursorExceptionType<CommandSyntaxException> exception;
		private Suggestable<StringReader> suggestions;
		public CharacterLiteral(CharList values) { throw new UnsupportedOperationException(); }
		public boolean matches(ParsingState<StringReader> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
		protected abstract boolean accepts(char c);
		public CharacterLiteral() {}
	}
	final class StringLiteral implements Term<StringReader> {
		private String value;
		private CursorExceptionType<CommandSyntaxException> exception;
		private Suggestable<StringReader> suggestions;
		public StringLiteral(String value) { throw new UnsupportedOperationException(); }
		public boolean matches(ParsingState<StringReader> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public StringLiteral() {}
	}
}
