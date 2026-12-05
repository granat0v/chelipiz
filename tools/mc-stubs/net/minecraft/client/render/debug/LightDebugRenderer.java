package net.minecraft.client.render.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.BitSetVoxelSet;
import net.minecraft.util.shape.VoxelSet;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.light.LightStorage;
import net.minecraft.world.chunk.light.LightingProvider;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.time.Instant;

public class LightDebugRenderer implements DebugRenderer.Renderer {
	private static Duration UPDATE_INTERVAL;
	private static int RADIUS;
	private static int SECTION_SIZE;
	private static int READY_SHAPE_COLOR;
	private static int DEFAULT_SHAPE_COLOR;
	private MinecraftClient client;
	private LightType lightType;
	private Instant lastUpdateTime;
	private LightDebugRenderer.Data data;
	public LightDebugRenderer(MinecraftClient client, LightType lightType) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private static void drawFaces(VoxelSet voxelSet, ChunkSectionPos sectionPos, int color) { throw new UnsupportedOperationException(); }
	private static void drawEdges(VoxelSet voxelSet, ChunkSectionPos sectionPos, int color) { throw new UnsupportedOperationException(); }
	private static void drawFace(Direction direction, int sectionX, int sectionY, int sectionZ, int color) { throw new UnsupportedOperationException(); }
	private static void drawEdge(int x1, int y1, int z1, int x2, int y2, int z2, int color) { throw new UnsupportedOperationException(); }
	static final class Data {
		public VoxelSet readyShape;
		public VoxelSet shape;
		public ChunkSectionPos minSectionPos;
		public Data(LightingProvider lightingProvider, ChunkSectionPos sectionPos, int radius, LightType lightType) { throw new UnsupportedOperationException(); }
		public Data() {}
	}
	public LightDebugRenderer() {}
}
