package net.minecraft.world.debug.gizmo;

import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;

public record BoxGizmo(Box aabb, DrawStyle style, boolean coloredCornerStroke) implements Gizmo {
	private static int AXIS_X_TINT;
	private static int AXIS_Y_TINT;
	private static int AXIS_Z_TINT;
	public void draw(GizmoDrawer consumer, float opacity) { throw new UnsupportedOperationException(); }
}
