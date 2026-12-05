package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.WitchHeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.WitchEntityModel;
import net.minecraft.client.render.entity.state.ItemHolderEntityRenderState;
import net.minecraft.client.render.entity.state.WitchEntityRenderState;
import net.minecraft.entity.mob.WitchEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

public class WitchEntityRenderer extends MobEntityRenderer<WitchEntity, WitchEntityRenderState, WitchEntityModel> {
	private static Identifier TEXTURE;
	public WitchEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(WitchEntityRenderState witchEntityRenderState) { throw new UnsupportedOperationException(); }
	public WitchEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(WitchEntity witchEntity, WitchEntityRenderState witchEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public WitchEntityRenderer() {}
}
