package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.FishingBobberEntityState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.item.FishingRodItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class FishingBobberEntityRenderer extends EntityRenderer<FishingBobberEntity, FishingBobberEntityState> {
	private static Identifier TEXTURE;
	private static RenderLayer LAYER;
	private static double MAX_RENDER_DISTANCE_SQ;
	public FishingBobberEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(FishingBobberEntity fishingBobberEntity, Frustum frustum, double d, double e, double f) { throw new UnsupportedOperationException(); }
	public void render(FishingBobberEntityState fishingBobberEntityState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public static Arm getArmHoldingRod(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private Vec3d getHandPos(PlayerEntity player, float handRotation, float tickProgress) { throw new UnsupportedOperationException(); }
	private static float percentage(int value, int denominator) { throw new UnsupportedOperationException(); }
	private static void vertex(VertexConsumer buffer, MatrixStack.Entry matrix, int light, float x, int y, int u, int v) { throw new UnsupportedOperationException(); }
	private static void renderFishingLine(float x, float y, float z, VertexConsumer buffer, MatrixStack.Entry matrices, float segmentStart, float segmentEnd, float getMinimumLineWidth) { throw new UnsupportedOperationException(); }
	public FishingBobberEntityState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(FishingBobberEntity fishingBobberEntity, FishingBobberEntityState fishingBobberEntityState, float f) { throw new UnsupportedOperationException(); }
	protected boolean canBeCulled(FishingBobberEntity fishingBobberEntity) { throw new UnsupportedOperationException(); }
	public FishingBobberEntityRenderer() {}
}
