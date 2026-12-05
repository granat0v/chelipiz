package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.BeeEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.BeeEntityRenderState;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.util.Identifier;

public class BeeEntityRenderer extends AgeableMobEntityRenderer<BeeEntity, BeeEntityRenderState, BeeEntityModel> {
	private static Identifier ANGRY_TEXTURE;
	private static Identifier ANGRY_NECTAR_TEXTURE;
	private static Identifier PASSIVE_TEXTURE;
	private static Identifier NECTAR_TEXTURE;
	public BeeEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(BeeEntityRenderState beeEntityRenderState) { throw new UnsupportedOperationException(); }
	public BeeEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(BeeEntity beeEntity, BeeEntityRenderState beeEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public BeeEntityRenderer() {}
}
