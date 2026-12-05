package net.minecraft.command.permission;

import net.minecraft.command.DefaultPermissions;

public interface LeveledPermissionPredicate extends PermissionPredicate {
	public static final LeveledPermissionPredicate ALL = null;
	public static final LeveledPermissionPredicate MODERATORS = null;
	public static final LeveledPermissionPredicate GAMEMASTERS = null;
	public static final LeveledPermissionPredicate ADMINS = null;
	public static final LeveledPermissionPredicate OWNERS = null;
	PermissionLevel getLevel();
	default boolean hasPermission(Permission permission) { throw new UnsupportedOperationException(); }
	default PermissionPredicate or(PermissionPredicate other) { throw new UnsupportedOperationException(); }
	static LeveledPermissionPredicate fromLevel(PermissionLevel level) { throw new UnsupportedOperationException(); }
	private static LeveledPermissionPredicate create(PermissionLevel level) { throw new UnsupportedOperationException(); }
}
