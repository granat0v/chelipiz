package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.AllayEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.AllayEntityRenderState;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class AllayEntityRenderer extends MobEntityRenderer<AllayEntity, AllayEntityRenderState, AllayEntityModel> {
	private static Identifier TEXTURE;
	public AllayEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(AllayEntityRenderState allayEntityRenderState) { throw new UnsupportedOperationException(); }
	public AllayEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(AllayEntity allayEntity, AllayEntityRenderState allayEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(AllayEntity allayEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public AllayEntityRenderer() {}
}
