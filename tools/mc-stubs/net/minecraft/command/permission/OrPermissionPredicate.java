package net.minecraft.command.permission;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
import it.unimi.dsi.fastutil.objects.ReferenceSet;

public class OrPermissionPredicate implements PermissionPredicate {
	private ReferenceSet<PermissionPredicate> predicates;
	public OrPermissionPredicate(PermissionPredicate first, PermissionPredicate second) { throw new UnsupportedOperationException(); }
	public OrPermissionPredicate(ReferenceSet<PermissionPredicate> existing, PermissionPredicate additional) { throw new UnsupportedOperationException(); }
	public OrPermissionPredicate(ReferenceSet<PermissionPredicate> first, ReferenceSet<PermissionPredicate> second) { throw new UnsupportedOperationException(); }
	public boolean hasPermission(Permission permission) { throw new UnsupportedOperationException(); }
	public PermissionPredicate or(PermissionPredicate other) { throw new UnsupportedOperationException(); }
	public ReferenceSet<PermissionPredicate> getPredicates() { throw new UnsupportedOperationException(); }
	private void validate() { throw new UnsupportedOperationException(); }
	public OrPermissionPredicate() {}
}
