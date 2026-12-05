package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.feature.EmissiveFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.WardenEntityModel;
import net.minecraft.client.render.entity.state.WardenEntityRenderState;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class WardenEntityRenderer extends MobEntityRenderer<WardenEntity, WardenEntityRenderState, WardenEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier BIOLUMINESCENT_LAYER_TEXTURE;
	private static Identifier HEART_TEXTURE;
	private static Identifier PULSATING_SPOTS_1_TEXTURE;
	private static Identifier PULSATING_SPOTS_2_TEXTURE;
	public WardenEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(WardenEntityRenderState wardenEntityRenderState) { throw new UnsupportedOperationException(); }
	public WardenEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(WardenEntity wardenEntity, WardenEntityRenderState wardenEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public WardenEntityRenderer() {}
}
