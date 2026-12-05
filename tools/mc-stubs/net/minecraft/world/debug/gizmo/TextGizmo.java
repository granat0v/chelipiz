package net.minecraft.world.debug.gizmo;

import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import java.util.OptionalDouble;

public record TextGizmo(Vec3d pos, String text, TextGizmo.Style style) implements Gizmo {
	public void draw(GizmoDrawer consumer, float opacity) { throw new UnsupportedOperationException(); }
	public record Style(int color, float scale, OptionalDouble adjustLeft) {
		public static float DEFAULT_SCALE;
		public static Style left() { throw new UnsupportedOperationException(); }
		public static Style left(int color) { throw new UnsupportedOperationException(); }
		public static Style centered(int color) { throw new UnsupportedOperationException(); }
		public Style scaled(float scale) { throw new UnsupportedOperationException(); }
		public Style adjusted(float adjustLeftValue) { throw new UnsupportedOperationException(); }
	}
}
