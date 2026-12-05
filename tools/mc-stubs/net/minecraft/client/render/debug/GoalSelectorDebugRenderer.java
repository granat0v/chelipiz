package net.minecraft.client.render.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.data.GoalSelectorDebugData;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.debug.gizmo.TextGizmo;

public class GoalSelectorDebugRenderer implements DebugRenderer.Renderer {
	private static int RANGE;
	private MinecraftClient client;
	public GoalSelectorDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	public GoalSelectorDebugRenderer() {}
}
