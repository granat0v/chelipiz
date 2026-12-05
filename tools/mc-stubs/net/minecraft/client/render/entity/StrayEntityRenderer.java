package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.SkeletonOverlayFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.SkeletonEntityRenderState;
import net.minecraft.entity.mob.StrayEntity;
import net.minecraft.util.Identifier;

public class StrayEntityRenderer extends AbstractSkeletonEntityRenderer<StrayEntity, SkeletonEntityRenderState> {
	private static Identifier TEXTURE;
	private static Identifier OVERLAY_TEXTURE;
	public StrayEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SkeletonEntityRenderState skeletonEntityRenderState) { throw new UnsupportedOperationException(); }
	public SkeletonEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public StrayEntityRenderer() {}
}
