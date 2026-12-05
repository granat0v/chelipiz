package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.VexEntityModel;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.entity.state.VexEntityRenderState;
import net.minecraft.entity.mob.VexEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class VexEntityRenderer extends MobEntityRenderer<VexEntity, VexEntityRenderState, VexEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier CHARGING_TEXTURE;
	public VexEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(VexEntity vexEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(VexEntityRenderState vexEntityRenderState) { throw new UnsupportedOperationException(); }
	public VexEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(VexEntity vexEntity, VexEntityRenderState vexEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public VexEntityRenderer() {}
}
