package net.minecraft.world.debug.gizmo;

import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public record ArrowGizmo(Vec3d start, Vec3d end, int color, float width) implements Gizmo {
	public static float ARROW_SIZE;
	private static float HEAD_SCALE_FACTOR;
	private static float HEAD_MIN_SIZE;
	private static float HEAD_MAX_SIZE;
	public void draw(GizmoDrawer consumer, float opacity) { throw new UnsupportedOperationException(); }
}
