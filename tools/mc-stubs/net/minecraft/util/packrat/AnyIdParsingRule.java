package net.minecraft.util.packrat;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class AnyIdParsingRule implements ParsingRule<StringReader, Identifier> {
	public static ParsingRule<StringReader, Identifier> INSTANCE;
	public AnyIdParsingRule() { throw new UnsupportedOperationException(); }
	public Identifier parse(ParsingState<StringReader> state) { throw new UnsupportedOperationException(); }
}
