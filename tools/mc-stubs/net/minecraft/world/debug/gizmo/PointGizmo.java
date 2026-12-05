package net.minecraft.world.debug.gizmo;

import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;

public record PointGizmo(Vec3d pos, int color, float size) implements Gizmo {
	public void draw(GizmoDrawer consumer, float opacity) { throw new UnsupportedOperationException(); }
}
