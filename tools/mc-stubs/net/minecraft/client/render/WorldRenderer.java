package net.minecraft.client.render;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.*;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.TextureFilteringMode;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.chunk.*;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.debug.DebugRenderer;
import net.minecraft.client.render.debug.GameTestDebugRenderer;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.gizmo.GizmoDrawerImpl;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.render.state.*;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.Handle;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.Brightness;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.BlockBreakingInfo;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockRenderView;
import net.minecraft.world.BlockView;
import net.minecraft.world.LightType;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.debug.gizmo.GizmoCollectorImpl;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.tick.TickManager;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class WorldRenderer implements SynchronousResourceReloader, AutoCloseable {
	private static Identifier TRANSPARENCY;
	private static Identifier ENTITY_OUTLINE;
	public static int SECTION_SIZE;
	public static int HALF_SECTION_SIZE;
	public static int NEARBY_SECTION_DISTANCE;
	private static int MIN_TRANSPARENT_SORT_COUNT;
	private static float CLOUD_ALPHA;
	private MinecraftClient client;
	private EntityRenderManager entityRenderManager;
	private BlockEntityRenderManager blockEntityRenderManager;
	private BufferBuilderStorage bufferBuilders;
	private SkyRendering skyRendering;
	private CloudRenderer cloudRenderer;
	private WorldBorderRendering worldBorderRendering;
	private WeatherRendering weatherRendering;
	private SubmittableBatch particleBatch;
	public DebugRenderer debugRenderer;
	public GameTestDebugRenderer gameTestDebugRenderer;
	private ClientWorld world;
	private ChunkRenderingDataPreparer chunkRenderingDataPreparer;
	private ObjectArrayList<ChunkBuilder.BuiltChunk> builtChunks;
	private ObjectArrayList<ChunkBuilder.BuiltChunk> nearbyChunks;
	private BuiltChunkStorage chunks;
	private int ticks;
	private Int2ObjectMap<BlockBreakingInfo> blockBreakingInfos;
	private Long2ObjectMap<SortedSet<BlockBreakingInfo>> blockBreakingProgressions;
	private Framebuffer entityOutlineFramebuffer;
	private DefaultFramebufferSet framebufferSet;
	private int cameraChunkX;
	private int cameraChunkY;
	private int cameraChunkZ;
	private double lastCameraX;
	private double lastCameraY;
	private double lastCameraZ;
	private double lastCameraPitch;
	private double lastCameraYaw;
	private ChunkBuilder chunkBuilder;
	private int viewDistance;
	private boolean captureFrustum;
	private Frustum capturedFrustum;
	private BlockPos lastTranslucencySortCameraPos;
	private int chunkIndex;
	private WorldRenderState worldRenderState;
	private OrderedRenderCommandQueueImpl entityRenderCommandQueue;
	private RenderDispatcher entityRenderDispatcher;
	private GpuSampler terrainSampler;
	private GizmoCollectorImpl gizmoCollector;
	private WorldRenderer.Gizmos gizmos;
	public WorldRenderer(MinecraftClient client, EntityRenderManager entityRenderManager, BlockEntityRenderManager blockEntityRenderManager, BufferBuilderStorage bufferBuilders, WorldRenderState worldRenderState, RenderDispatcher entityRenderDispatcher) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void reload(ResourceManager manager) { throw new UnsupportedOperationException(); }
	public void loadEntityOutlinePostProcessor() { throw new UnsupportedOperationException(); }
	private PostEffectProcessor getTransparencyPostEffectProcessor() { throw new UnsupportedOperationException(); }
	public void drawEntityOutlinesFramebuffer() { throw new UnsupportedOperationException(); }
	protected boolean canDrawEntityOutlines() { throw new UnsupportedOperationException(); }
	public void setWorld(ClientWorld world) { throw new UnsupportedOperationException(); }
	private void clear() { throw new UnsupportedOperationException(); }
	public void reload() { throw new UnsupportedOperationException(); }
	public void onResized(int width, int height) { throw new UnsupportedOperationException(); }
	public String getChunksDebugString() { throw new UnsupportedOperationException(); }
	public ChunkBuilder getChunkBuilder() { throw new UnsupportedOperationException(); }
	public double getChunkCount() { throw new UnsupportedOperationException(); }
	public double getViewDistance() { throw new UnsupportedOperationException(); }
	public int getCompletedChunkCount() { throw new UnsupportedOperationException(); }
	public void refreshTerrainSampler() { throw new UnsupportedOperationException(); }
	public String getEntitiesDebugString() { throw new UnsupportedOperationException(); }
	private void updateCamera(Camera camera, Frustum frustum, boolean spectator) { throw new UnsupportedOperationException(); }
	public static Frustum offsetFrustum(Frustum frustum) { throw new UnsupportedOperationException(); }
	private void applyFrustum(Frustum frustum) { throw new UnsupportedOperationException(); }
	public void addBuiltChunk(ChunkBuilder.BuiltChunk chunk) { throw new UnsupportedOperationException(); }
	private Frustum setupFrustum(Matrix4f posMatrix, Matrix4f projMatrix, Vec3d pos) { throw new UnsupportedOperationException(); }
	public void render(ObjectAllocator allocator, RenderTickCounter tickCounter, boolean renderBlockOutline, Camera camera, Matrix4f positionMatrix, Matrix4f basicProjectionMatrix, Matrix4f projectionMatrix, GpuBufferSlice fogBuffer, Vector4f fogColor, boolean renderSky) { throw new UnsupportedOperationException(); }
	private void renderMain(FrameGraphBuilder frameGraphBuilder, Frustum frustum, Matrix4f posMatrix, GpuBufferSlice fogBuffer, boolean renderBlockOutline, WorldRenderState state, RenderTickCounter tickCounter, Profiler profiler) { throw new UnsupportedOperationException(); }
	private void renderParticles(FrameGraphBuilder frameGraphBuilder, GpuBufferSlice fogBuffer) { throw new UnsupportedOperationException(); }
	private void renderClouds(FrameGraphBuilder frameGraphBuilder, CloudRenderMode mode, Vec3d cameraPos, long l, float f, int i, float g) { throw new UnsupportedOperationException(); }
	private void renderWeather(FrameGraphBuilder frameGraphBuilder, GpuBufferSlice gpuBufferSlice) { throw new UnsupportedOperationException(); }
	private void renderLateDebug(FrameGraphBuilder frameGraphBuilder, CameraRenderState cameraRenderState, GpuBufferSlice fogBuffer, Matrix4f matrix4f) { throw new UnsupportedOperationException(); }
	private void fillEntityRenderStates(Camera camera, Frustum frustum, RenderTickCounter tickCounter, WorldRenderState renderStates) { throw new UnsupportedOperationException(); }
	private void pushEntityRenders(MatrixStack matrices, WorldRenderState renderStates, OrderedRenderCommandQueue queue) { throw new UnsupportedOperationException(); }
	private void fillBlockEntityRenderStates(Camera camera, float tickProgress, WorldRenderState renderStates) { throw new UnsupportedOperationException(); }
	private void renderBlockEntities(MatrixStack matrices, WorldRenderState renderStates, OrderedRenderCommandQueueImpl queue) { throw new UnsupportedOperationException(); }
	private void fillBlockBreakingProgressRenderState(Camera camera, WorldRenderState renderStates) { throw new UnsupportedOperationException(); }
	private void renderBlockDamage(MatrixStack matrices, VertexConsumerProvider.Immediate immediate, WorldRenderState renderStates) { throw new UnsupportedOperationException(); }
	private void fillEntityOutlineRenderStates(Camera camera, WorldRenderState renderStates) { throw new UnsupportedOperationException(); }
	private void renderTargetBlockOutline(VertexConsumerProvider.Immediate immediate, MatrixStack matrices, boolean renderBlockOutline, WorldRenderState renderStates) { throw new UnsupportedOperationException(); }
	private void checkEmpty(MatrixStack matrices) { throw new UnsupportedOperationException(); }
	private EntityRenderState getAndUpdateRenderState(Entity entity, float tickProgress) { throw new UnsupportedOperationException(); }
	private void translucencySort(Vec3d cameraPos) { throw new UnsupportedOperationException(); }
	private void scheduleChunkTranslucencySort(ChunkBuilder.BuiltChunk chunk, NormalizedRelativePos relativePos, Vec3d cameraPos, boolean needsUpdate, boolean ignoreCameraAlignment) { throw new UnsupportedOperationException(); }
	private SectionRenderState renderBlockLayers(Matrix4fc matrix, double cameraX, double cameraY, double cameraZ) { throw new UnsupportedOperationException(); }
	public void rotate() { throw new UnsupportedOperationException(); }
	public void captureFrustum() { throw new UnsupportedOperationException(); }
	public void killFrustum() { throw new UnsupportedOperationException(); }
	public void tick(Camera camera) { throw new UnsupportedOperationException(); }
	private void updateBlockBreakingProgress() { throw new UnsupportedOperationException(); }
	private void removeBlockBreakingInfo(BlockBreakingInfo info) { throw new UnsupportedOperationException(); }
	private void renderSky(FrameGraphBuilder frameGraphBuilder, Camera camera, GpuBufferSlice fogBuffer) { throw new UnsupportedOperationException(); }
	private boolean hasBlindnessOrDarkness(Camera camera) { throw new UnsupportedOperationException(); }
	private void updateChunks(Camera camera) { throw new UnsupportedOperationException(); }
	private void drawBlockOutline(MatrixStack matrices, VertexConsumer vertexConsumer, double x, double y, double z, OutlineRenderState state, int color, float lineWidth) { throw new UnsupportedOperationException(); }
	public void updateBlock(BlockView world, BlockPos pos, BlockState oldState, BlockState newState, int flags) { throw new UnsupportedOperationException(); }
	private void scheduleSectionRender(BlockPos pos, boolean important) { throw new UnsupportedOperationException(); }
	public void scheduleBlockRenders(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public void scheduleBlockRerenderIfNeeded(BlockPos pos, BlockState old, BlockState updated) { throw new UnsupportedOperationException(); }
	public void scheduleChunkRenders3x3x3(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void scheduleChunkRenders(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public void scheduleChunkRender(int chunkX, int chunkY, int chunkZ) { throw new UnsupportedOperationException(); }
	private void scheduleChunkRender(int x, int y, int z, boolean important) { throw new UnsupportedOperationException(); }
	public void onChunkUnload(long sectionPos) { throw new UnsupportedOperationException(); }
	public void setBlockBreakingInfo(int entityId, BlockPos pos, int stage) { throw new UnsupportedOperationException(); }
	public boolean isTerrainRenderComplete() { throw new UnsupportedOperationException(); }
	public void scheduleNeighborUpdates(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void scheduleTerrainUpdate() { throw new UnsupportedOperationException(); }
	public static int getLightmapCoordinates(BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static int getLightmapCoordinates(WorldRenderer.BrightnessGetter brightnessGetter, BlockRenderView world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isRenderingReady(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Framebuffer getEntityOutlinesFramebuffer() { throw new UnsupportedOperationException(); }
	public Framebuffer getTranslucentFramebuffer() { throw new UnsupportedOperationException(); }
	public Framebuffer getEntityFramebuffer() { throw new UnsupportedOperationException(); }
	public Framebuffer getParticlesFramebuffer() { throw new UnsupportedOperationException(); }
	public Framebuffer getWeatherFramebuffer() { throw new UnsupportedOperationException(); }
	public Framebuffer getCloudsFramebuffer() { throw new UnsupportedOperationException(); }
	public ObjectArrayList<ChunkBuilder.BuiltChunk> getBuiltChunks() { throw new UnsupportedOperationException(); }
	public ChunkRenderingDataPreparer getChunkRenderingDataPreparer() { throw new UnsupportedOperationException(); }
	public Frustum getCapturedFrustum() { throw new UnsupportedOperationException(); }
	public CloudRenderer getCloudRenderer() { throw new UnsupportedOperationException(); }
	public GizmoDrawing.CollectorScope startDrawingGizmos() { throw new UnsupportedOperationException(); }
	private void collectGizmos() { throw new UnsupportedOperationException(); }
	public interface BrightnessGetter {
		public static final WorldRenderer.BrightnessGetter DEFAULT = null;
		int packedBrightness(BlockRenderView world, BlockPos pos);
	}
	record Gizmos(GizmoDrawerImpl standardPrimitives, GizmoDrawerImpl alwaysOnTopPrimitives) {
	}
	public WorldRenderer() {}
}
