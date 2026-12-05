package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.OcelotEntityModel;
import net.minecraft.client.render.entity.state.FelineEntityRenderState;
import net.minecraft.entity.passive.OcelotEntity;
import net.minecraft.util.Identifier;

public class OcelotEntityRenderer extends AgeableMobEntityRenderer<OcelotEntity, FelineEntityRenderState, OcelotEntityModel> {
	private static Identifier TEXTURE;
	public OcelotEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(FelineEntityRenderState felineEntityRenderState) { throw new UnsupportedOperationException(); }
	public FelineEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(OcelotEntity ocelotEntity, FelineEntityRenderState felineEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public OcelotEntityRenderer() {}
}
