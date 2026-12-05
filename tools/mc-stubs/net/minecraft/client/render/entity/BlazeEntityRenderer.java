package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.BlazeEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class BlazeEntityRenderer extends MobEntityRenderer<BlazeEntity, LivingEntityRenderState, BlazeEntityModel> {
	private static Identifier TEXTURE;
	public BlazeEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(BlazeEntity blazeEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(LivingEntityRenderState state) { throw new UnsupportedOperationException(); }
	public LivingEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public BlazeEntityRenderer() {}
}
