package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.BoatEntityModel;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.BoatEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;

public class BoatEntityRenderer extends AbstractBoatEntityRenderer {
	private Model.SinglePartModel waterMaskModel;
	private Identifier texture;
	private EntityModel<BoatEntityRenderState> model;
	public BoatEntityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer layer) { throw new UnsupportedOperationException(); }
	protected EntityModel<BoatEntityRenderState> getModel() { throw new UnsupportedOperationException(); }
	protected RenderLayer getRenderLayer() { throw new UnsupportedOperationException(); }
	protected void renderWaterMask(BoatEntityRenderState state, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light) { throw new UnsupportedOperationException(); }
	public BoatEntityRenderer() {}
}
