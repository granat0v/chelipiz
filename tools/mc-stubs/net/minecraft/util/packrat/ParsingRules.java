package net.minecraft.util.packrat;

import org.jspecify.annotations.Nullable;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.function.Supplier;

public class ParsingRules<S> {
	private Map<Symbol<?>, RuleEntryImpl<S, ?>> rules;
	public <T>ParsingRuleEntry<S, T> set(Symbol<T> symbol, ParsingRule<S, T> rule) { throw new UnsupportedOperationException(); }
	public <T>ParsingRuleEntry<S, T> set(Symbol<T> symbol, Term<S> term, ParsingRule.RuleAction<S, T> action) { throw new UnsupportedOperationException(); }
	public <T>ParsingRuleEntry<S, T> set(Symbol<T> symbol, Term<S> term, ParsingRule.StatelessAction<S, T> action) { throw new UnsupportedOperationException(); }
	public void ensureBound() { throw new UnsupportedOperationException(); }
	public <T>ParsingRuleEntry<S, T> get(Symbol<T> symbol) { throw new UnsupportedOperationException(); }
	public <T>ParsingRuleEntry<S, T> getOrCreate(Symbol<T> symbol) { throw new UnsupportedOperationException(); }
	private <T>RuleEntryImpl<S, T> getOrCreateInternal(Symbol<T> symbol) { throw new UnsupportedOperationException(); }
	public <T>Term<S> term(Symbol<T> symbol) { throw new UnsupportedOperationException(); }
	public <T>Term<S> term(Symbol<T> symbol, Symbol<T> nameToStore) { throw new UnsupportedOperationException(); }
	static class RuleEntryImpl<S, T> implements ParsingRuleEntry<S, T>, Supplier<String> {
		private Symbol<T> symbol;
		public ParsingRule<S, T> rule;
		public RuleEntryImpl(Symbol<T> symbol) { throw new UnsupportedOperationException(); }
		public Symbol<T> getSymbol() { throw new UnsupportedOperationException(); }
		public ParsingRule<S, T> getRule() { throw new UnsupportedOperationException(); }
		public String get() { throw new UnsupportedOperationException(); }
		public RuleEntryImpl() {}
	}
	record RuleTerm<S, T>(RuleEntryImpl<S, T> ruleToParse, Symbol<T> nameToStore) implements Term<S> {
		public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { throw new UnsupportedOperationException(); }
	}
}
