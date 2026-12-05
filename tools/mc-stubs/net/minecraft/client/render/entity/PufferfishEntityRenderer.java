package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PufferfishEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.PufferfishEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class PufferfishEntityRenderer extends MobEntityRenderer<PufferfishEntity, PufferfishEntityRenderState, EntityModel<EntityRenderState>> {
	private static Identifier TEXTURE;
	private EntityModel<EntityRenderState> smallModel;
	private EntityModel<EntityRenderState> mediumModel;
	private EntityModel<EntityRenderState> largeModel;
	public PufferfishEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(PufferfishEntityRenderState pufferfishEntityRenderState) { throw new UnsupportedOperationException(); }
	public PufferfishEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(PufferfishEntityRenderState pufferfishEntityRenderState) { throw new UnsupportedOperationException(); }
	public void render(PufferfishEntityRenderState pufferfishEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public void updateRenderState(PufferfishEntity pufferfishEntity, PufferfishEntityRenderState pufferfishEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(PufferfishEntityRenderState pufferfishEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public PufferfishEntityRenderer() {}
}
