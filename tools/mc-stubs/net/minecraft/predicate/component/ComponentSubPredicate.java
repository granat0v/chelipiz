package net.minecraft.predicate.component;

import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;

public interface ComponentSubPredicate<T> extends ComponentPredicate {
	default boolean test(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	ComponentType<T> getComponentType();
	boolean test(T component);
}
