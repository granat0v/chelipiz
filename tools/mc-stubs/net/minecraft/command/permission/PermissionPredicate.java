package net.minecraft.command.permission;

public interface PermissionPredicate {
	public static final PermissionPredicate NONE = null;
	public static final PermissionPredicate ALL = null;
	boolean hasPermission(Permission perm);
	default PermissionPredicate or(PermissionPredicate other) { throw new UnsupportedOperationException(); }
}
