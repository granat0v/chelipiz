package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.RaftEntityModel;
import net.minecraft.client.render.entity.state.BoatEntityRenderState;
import net.minecraft.util.Identifier;

public class RaftEntityRenderer extends AbstractBoatEntityRenderer {
	private EntityModel<BoatEntityRenderState> model;
	private Identifier texture;
	public RaftEntityRenderer(EntityRendererFactory.Context context, EntityModelLayer layer) { throw new UnsupportedOperationException(); }
	protected EntityModel<BoatEntityRenderState> getModel() { throw new UnsupportedOperationException(); }
	protected RenderLayer getRenderLayer() { throw new UnsupportedOperationException(); }
	public RaftEntityRenderer() {}
}
