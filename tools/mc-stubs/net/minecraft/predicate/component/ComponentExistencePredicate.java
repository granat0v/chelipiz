package net.minecraft.predicate.component;

import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;

public record ComponentExistencePredicate(ComponentType<?> type) implements ComponentPredicate {
	public boolean test(ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
