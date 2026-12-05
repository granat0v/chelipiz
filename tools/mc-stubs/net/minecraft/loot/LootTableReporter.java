package net.minecraft.loot;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import net.minecraft.loot.context.LootContextAware;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.context.ContextType;
import java.util.Optional;
import java.util.Set;

public class LootTableReporter {
	private ErrorReporter errorReporter;
	private ContextType contextType;
	private Optional<RegistryEntryLookup.RegistryLookup> dataLookup;
	private Set<RegistryKey<?>> referenceStack;
	public LootTableReporter(ErrorReporter errorReporter, ContextType contextType, RegistryEntryLookup.RegistryLookup dataLookup) { throw new UnsupportedOperationException(); }
	public LootTableReporter(ErrorReporter errorReporter, ContextType contextType) { throw new UnsupportedOperationException(); }
	public LootTableReporter(ErrorReporter errorReporter, ContextType contextType, Optional<RegistryEntryLookup.RegistryLookup> dataLookup, Set<RegistryKey<?>> referenceStack) { throw new UnsupportedOperationException(); }
	public LootTableReporter makeChild(ErrorReporter.Context context) { throw new UnsupportedOperationException(); }
	public LootTableReporter makeChild(ErrorReporter.Context context, RegistryKey<?> key) { throw new UnsupportedOperationException(); }
	public boolean isInStack(RegistryKey<?> key) { throw new UnsupportedOperationException(); }
	public void report(ErrorReporter.Error error) { throw new UnsupportedOperationException(); }
	public void validateContext(LootContextAware contextAware) { throw new UnsupportedOperationException(); }
	public RegistryEntryLookup.RegistryLookup getDataLookup() { throw new UnsupportedOperationException(); }
	public boolean canUseReferences() { throw new UnsupportedOperationException(); }
	public LootTableReporter withContextType(ContextType contextType) { throw new UnsupportedOperationException(); }
	public ErrorReporter getErrorReporter() { throw new UnsupportedOperationException(); }
	public record MissingElementError(RegistryKey<?> referenced) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record ParametersNotProvidedError(Set<ContextParameter<?>> notProvided) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record RecursionError(RegistryKey<?> referenced) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record ReferenceNotAllowedError(RegistryKey<?> referenced) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public LootTableReporter() {}
}
