package net.minecraft.client.render.entity;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientMannequinEntity;
import net.minecraft.client.network.ClientPlayerLikeEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentModelLoader;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.AtlasManager;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Supplier;

public class EntityRenderManager implements SynchronousResourceReloader {
	private Map<EntityType<?>, EntityRenderer<?, ?>> renderers;
	private Map<PlayerSkinType, PlayerEntityRenderer<AbstractClientPlayerEntity>> playerRenderers;
	private Map<PlayerSkinType, PlayerEntityRenderer<ClientMannequinEntity>> mannequinRenderers;
	public TextureManager textureManager;
	public Camera camera;
	public Entity targetedEntity;
	private ItemModelManager itemModelManager;
	private MapRenderer mapRenderer;
	private BlockRenderManager blockRenderManager;
	private HeldItemRenderer heldItemRenderer;
	private AtlasManager atlasManager;
	private TextRenderer textRenderer;
	public GameOptions gameOptions;
	private Supplier<LoadedEntityModels> entityModelsGetter;
	private EquipmentModelLoader equipmentModelLoader;
	private PlayerSkinCache skinCache;
	public <E extends Entity>int getLight(E entity, float tickProgress) { throw new UnsupportedOperationException(); }
	public EntityRenderManager(MinecraftClient client, TextureManager textureManager, ItemModelManager itemModelManager, MapRenderer mapRenderer, BlockRenderManager blockRenderManager, AtlasManager atlasManager, TextRenderer textRenderer, GameOptions gameOptions, Supplier<LoadedEntityModels> supplier, EquipmentModelLoader equipmentModelLoader, PlayerSkinCache playerSkinCache) { throw new UnsupportedOperationException(); }
	public <T extends Entity>EntityRenderer<? super T, ?> getRenderer(T entity) { throw new UnsupportedOperationException(); }
	public PlayerEntityRenderer<AbstractClientPlayerEntity> getPlayerRenderer(AbstractClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	private <T extends PlayerLikeEntity & ClientPlayerLikeEntity>PlayerEntityRenderer<T> getPlayerRenderer(Map<PlayerSkinType, PlayerEntityRenderer<T>> skinTypeToRenderer, T player) { throw new UnsupportedOperationException(); }
	public <S extends EntityRenderState>EntityRenderer<?, ? super S> getRenderer(S state) { throw new UnsupportedOperationException(); }
	public void configure(Camera camera, Entity targetedEntity) { throw new UnsupportedOperationException(); }
	public <E extends Entity>boolean shouldRender(E entity, Frustum frustum, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public <E extends Entity>EntityRenderState getAndUpdateRenderState(E entity, float tickProgress) { throw new UnsupportedOperationException(); }
	public <S extends EntityRenderState>void render(S renderState, CameraRenderState cameraRenderState, double d, double e, double f, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue) { throw new UnsupportedOperationException(); }
	private <S extends EntityRenderState>CrashReportSection addRendererDetails(EntityRenderer<?, S> renderer, CrashReport crashReport) { throw new UnsupportedOperationException(); }
	public void clearCamera() { throw new UnsupportedOperationException(); }
	public double getSquaredDistanceToCamera(Entity entity) { throw new UnsupportedOperationException(); }
	public HeldItemRenderer getHeldItemRenderer() { throw new UnsupportedOperationException(); }
	public void reload(ResourceManager manager) { throw new UnsupportedOperationException(); }
	public EntityRenderManager() {}
}
