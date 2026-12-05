package net.minecraft.client.render.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.util.math.*;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.debug.gizmo.TextGizmo;
import java.util.Locale;

public class PathfindingDebugRenderer implements DebugRenderer.Renderer {
	private static float RANGE;
	private static int MAX_RENDER_DISTANCE;
	private static boolean SHOW_OPEN_NODES;
	private static boolean SHOW_CLOSED_NODES;
	private static boolean SHOW_PATH;
	private static boolean SHOW_TARGET;
	private static boolean SHOW_LABELS;
	private static boolean SHOW_LINES;
	private static float DRAWN_STRING_SIZE;
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private static void render(double cameraX, double cameraY, double cameraZ, Path path, float maxNodeDistance) { throw new UnsupportedOperationException(); }
	public static void drawPath(Path path, float maxNodeDistance, boolean bl, boolean bl2, double cameraX, double cameraY, double cameraZ) { throw new UnsupportedOperationException(); }
	public static void drawPathLines(Path path, double cameraX, double cameraY, double cameraZ) { throw new UnsupportedOperationException(); }
	private static float getManhattanDistance(BlockPos pos, double x, double y, double z) { throw new UnsupportedOperationException(); }
}
