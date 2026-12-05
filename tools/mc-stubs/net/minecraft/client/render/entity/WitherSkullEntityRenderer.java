package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SkullEntityModel;
import net.minecraft.client.render.entity.state.WitherSkullEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class WitherSkullEntityRenderer extends EntityRenderer<WitherSkullEntity, WitherSkullEntityRenderState> {
	private static Identifier INVULNERABLE_TEXTURE;
	private static Identifier TEXTURE;
	private SkullEntityModel model;
	public WitherSkullEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	protected int getBlockLight(WitherSkullEntity witherSkullEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public void render(WitherSkullEntityRenderState witherSkullEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private Identifier getTexture(WitherSkullEntityRenderState state) { throw new UnsupportedOperationException(); }
	public WitherSkullEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(WitherSkullEntity witherSkullEntity, WitherSkullEntityRenderState witherSkullEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public WitherSkullEntityRenderer() {}
}
