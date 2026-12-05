package net.minecraft.world.debug.gizmo;

import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.math.Vec3d;

public record CircleGizmo(Vec3d pos, float radius, DrawStyle style) implements Gizmo {
	private static int SEGMENT_COUNT;
	private static float ANGLE_STEP;
	public void draw(GizmoDrawer consumer, float opacity) { throw new UnsupportedOperationException(); }
}
