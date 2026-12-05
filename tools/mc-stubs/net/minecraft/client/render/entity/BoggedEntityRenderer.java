package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.SkeletonOverlayFeatureRenderer;
import net.minecraft.client.render.entity.model.BoggedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.BoggedEntityRenderState;
import net.minecraft.entity.mob.BoggedEntity;
import net.minecraft.util.Identifier;

public class BoggedEntityRenderer extends AbstractSkeletonEntityRenderer<BoggedEntity, BoggedEntityRenderState> {
	private static Identifier TEXTURE;
	private static Identifier OVERLAY_TEXTURE;
	public BoggedEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(BoggedEntityRenderState boggedEntityRenderState) { throw new UnsupportedOperationException(); }
	public BoggedEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(BoggedEntity boggedEntity, BoggedEntityRenderState boggedEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public BoggedEntityRenderer() {}
}
