package net.minecraft.world.debug.gizmo;

import net.minecraft.client.render.DrawStyle;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class GizmoDrawing {
	private static double BLOCK_LABEL_Y_OFFSET;
	private static double BLOCK_LABEL_LINE_STEP;
	private static double BLOCK_LABEL_CENTER_OFFSET;
	private static double ENTITY_LABEL_Y_BASE;
	private static double ENTITY_LABEL_LINE_STEP;
	private static float ENTITY_LABEL_ADJUST;
	static ThreadLocal< GizmoCollector> CURRENT_GIZMO_COLLECTOR;
	public GizmoDrawing() { throw new UnsupportedOperationException(); }
	public static CollectorScope using(GizmoCollector gizmoCollector) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable collect(Gizmo gizmo) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable box(Box box, DrawStyle style) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable box(Box box, DrawStyle style, boolean coloredCornerStroke) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable box(BlockPos blockPos, DrawStyle style) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable box(BlockPos blockPos, float expansion, DrawStyle style) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable circle(Vec3d pos, float radius, DrawStyle style) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable line(Vec3d start, Vec3d end, int color) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable line(Vec3d start, Vec3d end, int color, float width) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable arrow(Vec3d start, Vec3d end, int color) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable arrow(Vec3d start, Vec3d end, int color, float width) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable face(Vec3d nwd, Vec3d seu, Direction direction, DrawStyle style) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable quad(Vec3d a, Vec3d b, Vec3d c, Vec3d d, DrawStyle style) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable point(Vec3d pos, int color, float size) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable blockLabel(String text, BlockPos blockPos, int yOffset, int color, float scale) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable entityLabel(Entity entity, int yOffset, String text, int color, float scale) { throw new UnsupportedOperationException(); }
	public static VisibilityConfigurable text(String text, Vec3d pos, TextGizmo.Style style) { throw new UnsupportedOperationException(); }
	public static class CollectorScope implements AutoCloseable {
		private GizmoCollector prevCollector;
		private boolean closed;
		public CollectorScope() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
	}
}
