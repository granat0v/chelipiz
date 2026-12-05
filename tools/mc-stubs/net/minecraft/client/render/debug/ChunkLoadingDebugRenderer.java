package net.minecraft.client.render.debug;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.world.ServerChunkManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.debug.gizmo.TextGizmo;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;

public class ChunkLoadingDebugRenderer implements DebugRenderer.Renderer {
	public MinecraftClient client;
	private double lastUpdateTime;
	private int LOADING_DATA_CHUNK_RANGE;
	private ChunkLoadingDebugRenderer.ChunkLoadingStatus loadingData;
	public ChunkLoadingDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	final class ChunkLoadingStatus {
		public Map<ChunkPos, String> clientStates;
		public CompletableFuture<Map<ChunkPos, String>> serverStates;
		public ChunkLoadingStatus(IntegratedServer server, double x, double z) { throw new UnsupportedOperationException(); }
		public ChunkLoadingStatus() {}
	}
	public ChunkLoadingDebugRenderer() {}
}
