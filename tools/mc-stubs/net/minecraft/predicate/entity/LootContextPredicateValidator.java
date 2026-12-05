package net.minecraft.predicate.entity;

import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.context.ContextType;
import java.util.List;
import java.util.Optional;

public class LootContextPredicateValidator {
	private ErrorReporter errorReporter;
	private RegistryEntryLookup.RegistryLookup conditionsLookup;
	public LootContextPredicateValidator(ErrorReporter errorReporter, RegistryEntryLookup.RegistryLookup conditionsLookup) { throw new UnsupportedOperationException(); }
	public void validateEntityPredicate(Optional<LootContextPredicate> predicate, String path) { throw new UnsupportedOperationException(); }
	public void validateEntityPredicates(List<LootContextPredicate> predicates, String path) { throw new UnsupportedOperationException(); }
	public void validateEntityPredicate(LootContextPredicate predicate, String path) { throw new UnsupportedOperationException(); }
	public void validate(LootContextPredicate predicate, ContextType type, String path) { throw new UnsupportedOperationException(); }
	public void validate(List<LootContextPredicate> predicates, ContextType type, String path) { throw new UnsupportedOperationException(); }
	public LootContextPredicateValidator() {}
}
