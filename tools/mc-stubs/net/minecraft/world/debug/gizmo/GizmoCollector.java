package net.minecraft.world.debug.gizmo;

public interface GizmoCollector {
	public static final VisibilityConfigurable NOOP_CONFIGURABLE = null;
	public static final GizmoCollector EMPTY = null;
	VisibilityConfigurable collect(Gizmo gizmo);
}
