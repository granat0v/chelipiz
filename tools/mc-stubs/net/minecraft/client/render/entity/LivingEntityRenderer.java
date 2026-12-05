package net.minecraft.client.render.entity;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.AbstractSkullBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import org.jspecify.annotations.Nullable;
import java.util.List;

public abstract class LivingEntityRenderer<T, S, M> extends EntityRenderer<T, S> implements FeatureRendererContext<S, M> {
	private static float OVERLAY_ALPHA;
	private static float DRAGON_HEAD_EXPAND;
	private static float DEATH_ROTATION_SCALE;
	private static float DEATH_ROTATION_MAX;
	private static float RIPTIDE_PITCH_OFFSET;
	private static float RIPTIDE_YAW_MULTIPLIER;
	private static float SNEAKY_LABEL_MAX_DISTANCE;
	private static int TRANSLUCENT_COLOR;
	protected M model;
	protected ItemModelManager itemModelResolver;
	protected List<FeatureRenderer<S, M>> features;
	public LivingEntityRenderer(EntityRendererFactory.Context ctx, M model, float shadowRadius) { throw new UnsupportedOperationException(); }
	protected final boolean addFeature(FeatureRenderer<S, M> feature) { throw new UnsupportedOperationException(); }
	public M getModel() { throw new UnsupportedOperationException(); }
	protected Box getBoundingBox(T livingEntity) { throw new UnsupportedOperationException(); }
	public void render(S livingEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	protected boolean shouldRenderFeatures(S state) { throw new UnsupportedOperationException(); }
	protected int getMixColor(S state) { throw new UnsupportedOperationException(); }
	public abstract Identifier getTexture(S state);
	protected RenderLayer getRenderLayer(S state, boolean showBody, boolean translucent, boolean showOutline) { throw new UnsupportedOperationException(); }
	public static int getOverlay(LivingEntityRenderState state, float whiteOverlayProgress) { throw new UnsupportedOperationException(); }
	protected boolean isVisible(S state) { throw new UnsupportedOperationException(); }
	private static float getYaw(Direction direction) { throw new UnsupportedOperationException(); }
	protected boolean isShaking(S state) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(S state, MatrixStack matrices, float bodyYaw, float baseHeight) { throw new UnsupportedOperationException(); }
	protected float getLyingPositionRotationDegrees() { throw new UnsupportedOperationException(); }
	protected float getAnimationCounter(S state) { throw new UnsupportedOperationException(); }
	protected void scale(S state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	protected boolean hasLabel(T livingEntity, double distance) { throw new UnsupportedOperationException(); }
	public boolean shouldFlipUpsideDown(T entity) { throw new UnsupportedOperationException(); }
	protected static boolean shouldFlipUpsideDown(String name) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(S livingEntityRenderState) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T livingEntity, S livingEntityRenderState, float tickProgress) { throw new UnsupportedOperationException(); }
	private static float clampBodyYaw(LivingEntity entity, float headYawDegrees, float tickProgress) { throw new UnsupportedOperationException(); }
	public LivingEntityRenderer() {}
}
