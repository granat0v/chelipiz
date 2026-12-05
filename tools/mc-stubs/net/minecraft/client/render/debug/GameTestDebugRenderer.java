package net.minecraft.client.render.debug;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.debug.gizmo.TextGizmo;
import java.util.Map;

public class GameTestDebugRenderer {
	private static int MARKER_LIFESPAN_MS;
	private static float MARKER_BOX_SIZE;
	private static int MARKER_COLOR;
	private static double MARKER_TEXT_Y_OFFSET;
	private static float MARKER_TEXT_SCALE;
	private Map<BlockPos, GameTestDebugRenderer.Marker> markers;
	public void addMarker(BlockPos absolutePos, BlockPos relativePos) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void render() { throw new UnsupportedOperationException(); }
	private void render(BlockPos blockPos, GameTestDebugRenderer.Marker marker) { throw new UnsupportedOperationException(); }
	record Marker(int color, String message, long removalTime) {
	}
}
