package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import net.minecraft.util.Identifier;
import java.util.stream.Stream;

public interface IdentifierSuggestable extends Suggestable<StringReader> {
	Stream<Identifier> possibleIds();
	default Stream<String> possibleValues(ParsingState<StringReader> state) { throw new UnsupportedOperationException(); }
}
