package net.minecraft.world.debug.gizmo;

import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record QuadGizmo(Vec3d a, Vec3d b, Vec3d c, Vec3d d, DrawStyle style) implements Gizmo {
	public static QuadGizmo ofFace(Vec3d nwd, Vec3d seu, Direction direction, DrawStyle style) { throw new UnsupportedOperationException(); }
	public void draw(GizmoDrawer consumer, float opacity) { throw new UnsupportedOperationException(); }
}
