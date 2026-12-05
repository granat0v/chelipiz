package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerLikeEntity;
import net.minecraft.client.network.ClientPlayerLikeState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.*;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.SwingAnimationComponent;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.SwingAnimationType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public class PlayerEntityRenderer<AvatarlikeEntity> extends LivingEntityRenderer<AvatarlikeEntity, PlayerEntityRenderState, PlayerEntityModel> {
	public PlayerEntityRenderer(EntityRendererFactory.Context ctx, boolean slim) { throw new UnsupportedOperationException(); }
	protected boolean shouldRenderFeatures(PlayerEntityRenderState playerEntityRenderState) { throw new UnsupportedOperationException(); }
	public Vec3d getPositionOffset(PlayerEntityRenderState playerEntityRenderState) { throw new UnsupportedOperationException(); }
	private static BipedEntityModel.ArmPose getArmPose(PlayerLikeEntity player, Arm arm) { throw new UnsupportedOperationException(); }
	private static BipedEntityModel.ArmPose getArmPose(PlayerLikeEntity player, ItemStack stack, Hand hand) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(PlayerEntityRenderState playerEntityRenderState) { throw new UnsupportedOperationException(); }
	protected void scale(PlayerEntityRenderState playerEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	protected void renderLabelIfPresent(PlayerEntityRenderState playerEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public PlayerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(AvatarlikeEntity playerLikeEntity, PlayerEntityRenderState playerEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected boolean hasLabel(AvatarlikeEntity playerLikeEntity, double d) { throw new UnsupportedOperationException(); }
	private void updateGliding(AvatarlikeEntity player, PlayerEntityRenderState state, float tickProgress) { throw new UnsupportedOperationException(); }
	private void updateCape(AvatarlikeEntity player, PlayerEntityRenderState state, float tickProgress) { throw new UnsupportedOperationException(); }
	public void renderRightArm(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, Identifier skinTexture, boolean sleeveVisible) { throw new UnsupportedOperationException(); }
	public void renderLeftArm(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, Identifier skinTexture, boolean sleeveVisible) { throw new UnsupportedOperationException(); }
	private void renderArm(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, Identifier skinTexture, ModelPart arm, boolean sleeveVisible) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(PlayerEntityRenderState playerEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public boolean shouldFlipUpsideDown(AvatarlikeEntity playerLikeEntity) { throw new UnsupportedOperationException(); }
	public static boolean shouldFlipUpsideDown(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public PlayerEntityRenderer() {}
}
