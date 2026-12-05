package net.minecraft.client.render.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.*;
import net.minecraft.world.Heightmap;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import org.joml.Vector3f;
import java.util.Map.Entry;

public class HeightmapDebugRenderer implements DebugRenderer.Renderer {
	private MinecraftClient client;
	private static int CHUNK_RANGE;
	private static float BOX_HEIGHT;
	public HeightmapDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private Vector3f getColorForHeightmapType(Heightmap.Type type) { throw new UnsupportedOperationException(); }
	public HeightmapDebugRenderer() {}
}
