package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.TadpoleEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.passive.TadpoleEntity;
import net.minecraft.util.Identifier;

public class TadpoleEntityRenderer extends MobEntityRenderer<TadpoleEntity, LivingEntityRenderState, TadpoleEntityModel> {
	private static Identifier TEXTURE;
	public TadpoleEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(LivingEntityRenderState state) { throw new UnsupportedOperationException(); }
	public LivingEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public TadpoleEntityRenderer() {}
}
