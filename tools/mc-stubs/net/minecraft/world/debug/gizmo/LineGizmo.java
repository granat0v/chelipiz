package net.minecraft.world.debug.gizmo;

import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;

public record LineGizmo(Vec3d start, Vec3d end, int color, float width) implements Gizmo {
	public static float LINE_WIDTH;
	public void draw(GizmoDrawer consumer, float opacity) { throw new UnsupportedOperationException(); }
}
