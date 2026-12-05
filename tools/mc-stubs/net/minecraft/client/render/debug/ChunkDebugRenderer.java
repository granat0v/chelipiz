package net.minecraft.client.render.debug;

import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.render.ChunkRenderingDataPreparer;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.chunk.ChunkBuilder;
import net.minecraft.util.math.*;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import org.joml.Vector4f;

public class ChunkDebugRenderer implements DebugRenderer.Renderer {
	public static Direction[] DIRECTIONS;
	private MinecraftClient client;
	public ChunkDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private void addFrustumEdge(Vec3d origin, Vector4f startOffset, Vector4f endOffset) { throw new UnsupportedOperationException(); }
	private void addFace(Vec3d origin, Vector4f[] vertexOffsets, int i1, int i2, int i3, int i4, int red, int green, int blue) { throw new UnsupportedOperationException(); }
	public ChunkDebugRenderer() {}
}
