package net.minecraft.client.render.debug;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.debug.gizmo.TextGizmo;

public class SkyLightDebugRenderer implements DebugRenderer.Renderer {
	private MinecraftClient client;
	private boolean visualizeBlockLightLevels;
	private boolean visualizeSkyLightLevels;
	private static int RANGE;
	public SkyLightDebugRenderer(MinecraftClient client, boolean visualizeBlockLightLevels, boolean visualizeSkyLightLevels) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	public SkyLightDebugRenderer() {}
}
