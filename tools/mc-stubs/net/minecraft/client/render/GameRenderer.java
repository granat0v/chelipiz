package net.minecraft.client.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.EmptyGlyphRect;
import net.minecraft.client.font.GlyphRect;
import net.minecraft.client.font.TextDrawable;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.*;
import net.minecraft.client.gui.CubeMapRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.RotatingCubeMapRenderer;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.gui.render.*;
import net.minecraft.client.gui.render.state.ColoredQuadGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.screen.DebugOptionsScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerLikeState;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.TextureFilteringMode;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.texture.AtlasManager;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.Pool;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.text.Style;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiler.ScopedProfiler;
import net.minecraft.world.GameMode;
import net.minecraft.world.waypoint.TrackedWaypoint;
import org.apache.commons.io.IOUtils;
import org.joml.*;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.lang.Math;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GameRenderer implements TrackedWaypoint.PitchProvider, AutoCloseable {
	private static Identifier BLUR_ID;
	public static int WINDOW_FOCUS_DELAY_TICKS;
	private static Logger LOGGER;
	public static float CAMERA_DEPTH;
	public static float HUD_FAR_PLANE;
	private static float NAUSEA_EFFECT_DURATION;
	private static float NAUSEA_EFFECT_SPEED;
	private MinecraftClient client;
	private Random random;
	private float viewDistanceBlocks;
	public HeldItemRenderer firstPersonRenderer;
	private InGameOverlayRenderer overlayRenderer;
	private BufferBuilderStorage buffers;
	private float nauseaEffectTime;
	private float nauseaEffectSpeed;
	private float fovMultiplier;
	private float lastFovMultiplier;
	private float skyDarkness;
	private float lastSkyDarkness;
	private boolean blockOutlineEnabled;
	private long lastWorldIconUpdate;
	private boolean hasWorldIcon;
	private long lastWindowFocusedTime;
	private LightmapTextureManager lightmapTextureManager;
	private OverlayTexture overlayTexture;
	private CameraOverride cameraOverride;
	protected CubeMapRenderer panoramaRenderer;
	protected RotatingCubeMapRenderer rotatingPanoramaRenderer;
	private Pool pool;
	private FogRenderer fogRenderer;
	private GuiRenderer guiRenderer;
	public GuiRenderState guiState;
	private WorldRenderState worldRenderState;
	private OrderedRenderCommandQueueImpl orderedRenderCommandQueue;
	private RenderDispatcher entityRenderDispatcher;
	private Identifier postProcessorId;
	private boolean postProcessorEnabled;
	private Camera camera;
	private DiffuseLighting diffuseLighting;
	private GlobalSettings globalSettings;
	private RawProjectionMatrix worldProjectionMatrix;
	private ProjectionMatrix3 hudProjectionMatrix;
	public GameRenderer(MinecraftClient client, HeldItemRenderer firstPersonHeldItemRenderer, BufferBuilderStorage buffers, BlockRenderManager blockRenderManager) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public OrderedRenderCommandQueueImpl getEntityRenderCommandQueue() { throw new UnsupportedOperationException(); }
	public RenderDispatcher getEntityRenderDispatcher() { throw new UnsupportedOperationException(); }
	public WorldRenderState getEntityRenderStates() { throw new UnsupportedOperationException(); }
	public void setBlockOutlineEnabled(boolean blockOutlineEnabled) { throw new UnsupportedOperationException(); }
	public void setCameraOverride(CameraOverride cameraOverride) { throw new UnsupportedOperationException(); }
	public CameraOverride getCameraOverride() { throw new UnsupportedOperationException(); }
	public boolean isRenderingPanorama() { throw new UnsupportedOperationException(); }
	public void clearPostProcessor() { throw new UnsupportedOperationException(); }
	public void togglePostProcessorEnabled() { throw new UnsupportedOperationException(); }
	public void onCameraEntitySet(Entity entity) { throw new UnsupportedOperationException(); }
	private void setPostProcessor(Identifier id) { throw new UnsupportedOperationException(); }
	public void renderBlur() { throw new UnsupportedOperationException(); }
	public void preloadPrograms(ResourceFactory factory) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public Identifier getPostProcessorId() { throw new UnsupportedOperationException(); }
	public void onResized(int width, int height) { throw new UnsupportedOperationException(); }
	public void updateCrosshairTarget(float tickProgress) { throw new UnsupportedOperationException(); }
	private void updateFovMultiplier() { throw new UnsupportedOperationException(); }
	private float getFov(Camera camera, float tickProgress, boolean changingFov) { throw new UnsupportedOperationException(); }
	private void tiltViewWhenHurt(MatrixStack matrices, float tickProgress) { throw new UnsupportedOperationException(); }
	private void bobView(MatrixStack matrices, float tickProgress) { throw new UnsupportedOperationException(); }
	private void renderHand(float tickProgress, boolean sleeping, Matrix4f positionMatrix) { throw new UnsupportedOperationException(); }
	public Matrix4f getBasicProjectionMatrix(float fovDegrees) { throw new UnsupportedOperationException(); }
	public float getFarPlaneDistance() { throw new UnsupportedOperationException(); }
	public static float getNightVisionStrength(LivingEntity entity, float tickProgress) { throw new UnsupportedOperationException(); }
	public void render(RenderTickCounter tickCounter, boolean tick) { throw new UnsupportedOperationException(); }
	private void renderActiveTextAreas() { throw new UnsupportedOperationException(); }
	private void updateWorldIcon() { throw new UnsupportedOperationException(); }
	private void updateWorldIcon(Path path) { throw new UnsupportedOperationException(); }
	private boolean shouldRenderBlockOutline() { throw new UnsupportedOperationException(); }
	public void updateCamera(RenderTickCounter renderTickCounter) { throw new UnsupportedOperationException(); }
	public void renderWorld(RenderTickCounter renderTickCounter) { throw new UnsupportedOperationException(); }
	private void updateCameraState(float f) { throw new UnsupportedOperationException(); }
	private Matrix4f getProjectionMatrix(float f) { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public void showFloatingItem(ItemStack floatingItem) { throw new UnsupportedOperationException(); }
	public MinecraftClient getClient() { throw new UnsupportedOperationException(); }
	public float getSkyDarkness(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getViewDistanceBlocks() { throw new UnsupportedOperationException(); }
	public Camera getCamera() { throw new UnsupportedOperationException(); }
	public LightmapTextureManager getLightmapTextureManager() { throw new UnsupportedOperationException(); }
	public OverlayTexture getOverlayTexture() { throw new UnsupportedOperationException(); }
	public Vec3d project(Vec3d sourcePos) { throw new UnsupportedOperationException(); }
	public double getPitch() { throw new UnsupportedOperationException(); }
	public GlobalSettings getGlobalSettings() { throw new UnsupportedOperationException(); }
	public DiffuseLighting getDiffuseLighting() { throw new UnsupportedOperationException(); }
	public void setWorld(ClientWorld world) { throw new UnsupportedOperationException(); }
	public RotatingCubeMapRenderer getRotatingPanoramaRenderer() { throw new UnsupportedOperationException(); }
	public GameRenderer() {}
}
