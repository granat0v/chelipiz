package net.minecraft.client.render.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.chunk.Octree;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.debug.gizmo.TextGizmo;
import org.apache.commons.lang3.mutable.MutableInt;

public class OctreeDebugRenderer implements DebugRenderer.Renderer {
	private MinecraftClient client;
	public OctreeDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private void renderNode(Octree.Node node, int i, boolean bl, MutableInt mutableInt, boolean bl2) { throw new UnsupportedOperationException(); }
	private static float getColorComponent(long size, float gradient) { throw new UnsupportedOperationException(); }
	public OctreeDebugRenderer() {}
}
