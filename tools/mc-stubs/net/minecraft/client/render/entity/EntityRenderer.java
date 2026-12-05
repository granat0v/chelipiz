package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAttachmentType;
import net.minecraft.entity.Leashable;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;

public abstract class EntityRenderer<T, S> {
	private static float SHADOW_RADIUS_MIN;
	private static float SHADOW_DISTANCE_MAX;
	public static float NAME_TAG_SCALE;
	protected EntityRenderManager dispatcher;
	private TextRenderer textRenderer;
	protected float shadowRadius;
	protected float shadowOpacity;
	public EntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public final int getLight(T entity, float tickProgress) { throw new UnsupportedOperationException(); }
	protected int getSkyLight(T entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(T entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(T entity, Frustum frustum, double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected Box getBoundingBox(T entity) { throw new UnsupportedOperationException(); }
	protected boolean canBeCulled(T entity) { throw new UnsupportedOperationException(); }
	public Vec3d getPositionOffset(S state) { throw new UnsupportedOperationException(); }
	public void render(S renderState, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraState) { throw new UnsupportedOperationException(); }
	protected boolean hasLabel(T entity, double squaredDistanceToCamera) { throw new UnsupportedOperationException(); }
	public TextRenderer getTextRenderer() { throw new UnsupportedOperationException(); }
	protected void renderLabelIfPresent(S state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	protected Text getDisplayName(T entity) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(S state) { throw new UnsupportedOperationException(); }
	protected float getShadowOpacity(S state) { throw new UnsupportedOperationException(); }
	public abstract S createRenderState();
	public final S getAndUpdateRenderState(T entity, float tickProgress) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T entity, S state, float tickProgress) { throw new UnsupportedOperationException(); }
	protected void updateShadow(T entity, S renderState) { throw new UnsupportedOperationException(); }
	private void updateShadow(S renderState, MinecraftClient client, World world) { throw new UnsupportedOperationException(); }
	private void addShadowPiece(S renderState, World world, float shadowOpacity, BlockPos.Mutable pos, Chunk chunk) { throw new UnsupportedOperationException(); }
	private static Entity getServerEntity(Entity clientEntity) { throw new UnsupportedOperationException(); }
	public EntityRenderer() {}
}
