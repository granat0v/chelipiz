package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SalmonEntityModel;
import net.minecraft.client.render.entity.state.SalmonEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.SalmonEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class SalmonEntityRenderer extends MobEntityRenderer<SalmonEntity, SalmonEntityRenderState, SalmonEntityModel> {
	private static Identifier TEXTURE;
	private SalmonEntityModel smallModel;
	private SalmonEntityModel mediumModel;
	private SalmonEntityModel largeModel;
	public SalmonEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void updateRenderState(SalmonEntity salmonEntity, SalmonEntityRenderState salmonEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SalmonEntityRenderState salmonEntityRenderState) { throw new UnsupportedOperationException(); }
	public SalmonEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	protected void setupTransforms(SalmonEntityRenderState salmonEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public void render(SalmonEntityRenderState salmonEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public SalmonEntityRenderer() {}
}
