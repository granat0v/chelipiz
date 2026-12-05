package net.minecraft.loot.context;

import net.minecraft.loot.LootTableReporter;
import net.minecraft.util.context.ContextParameter;
import java.util.Set;

public interface LootContextAware {
	default Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	default void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
}
