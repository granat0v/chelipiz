package net.minecraft.util.packrat;

import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public abstract class IdentifiableParsingRule<C, V> implements ParsingRule<StringReader, V>, IdentifierSuggestable {
	private ParsingRuleEntry<StringReader, Identifier> idParsingRule;
	protected C callbacks;
	private CursorExceptionType<CommandSyntaxException> exception;
	public IdentifiableParsingRule(ParsingRuleEntry<StringReader, Identifier> idParsingRule, C callbacks) { throw new UnsupportedOperationException(); }
	public V parse(ParsingState<StringReader> state) { throw new UnsupportedOperationException(); }
	protected abstract V parse(ImmutableStringReader reader, Identifier id) throws Exception;
	public IdentifiableParsingRule() {}
}
