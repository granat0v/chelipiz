package net.minecraft.command.permission;

import java.util.function.Predicate;

public record PermissionSourcePredicate<T>(PermissionCheck test) implements Predicate<T> {
	public boolean test(T permissionSource) { throw new UnsupportedOperationException(); }
}
