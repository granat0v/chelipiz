package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.ArmadilloEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.ArmadilloEntityRenderState;
import net.minecraft.entity.passive.ArmadilloEntity;
import net.minecraft.util.Identifier;

public class ArmadilloEntityRenderer extends AgeableMobEntityRenderer<ArmadilloEntity, ArmadilloEntityRenderState, ArmadilloEntityModel> {
	private static Identifier TEXTURE;
	public ArmadilloEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(ArmadilloEntityRenderState armadilloEntityRenderState) { throw new UnsupportedOperationException(); }
	public ArmadilloEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ArmadilloEntity armadilloEntity, ArmadilloEntityRenderState armadilloEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public ArmadilloEntityRenderer() {}
}
