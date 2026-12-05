package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.MinecartEntityModel;
import net.minecraft.client.render.entity.state.MinecartEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.DefaultMinecartController;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import java.util.Objects;

public abstract class AbstractMinecartEntityRenderer<T, S> extends EntityRenderer<T, S> {
	private static Identifier TEXTURE;
	private static float CART_SCALE;
	private static float WOBBLE_DIVISOR;
	protected MinecartEntityModel model;
	public AbstractMinecartEntityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer layer) { throw new UnsupportedOperationException(); }
	public void render(S minecartEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private static <S extends MinecartEntityRenderState>void transformExperimentalControllerMinecart(S state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	private static <S extends MinecartEntityRenderState>void transformDefaultControllerMinecart(S state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T abstractMinecartEntity, S minecartEntityRenderState, float tickProgress) { throw new UnsupportedOperationException(); }
	private static <T extends AbstractMinecartEntity, S extends MinecartEntityRenderState>void updateFromExperimentalController(T minecart, ExperimentalMinecartController controller, S state, float tickProgress) { throw new UnsupportedOperationException(); }
	private static <T extends AbstractMinecartEntity, S extends MinecartEntityRenderState>void updateFromDefaultController(T minecart, DefaultMinecartController controller, S state, float tickProgress) { throw new UnsupportedOperationException(); }
	protected void renderBlock(S state, BlockState blockState, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light) { throw new UnsupportedOperationException(); }
	protected Box getBoundingBox(T abstractMinecartEntity) { throw new UnsupportedOperationException(); }
	public Vec3d getPositionOffset(S minecartEntityRenderState) { throw new UnsupportedOperationException(); }
	public AbstractMinecartEntityRenderer() {}
}
