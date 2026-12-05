package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.SkeletonEntityRenderState;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.util.Identifier;

public class SkeletonEntityRenderer extends AbstractSkeletonEntityRenderer<SkeletonEntity, SkeletonEntityRenderState> {
	private static Identifier TEXTURE;
	public SkeletonEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SkeletonEntityRenderState skeletonEntityRenderState) { throw new UnsupportedOperationException(); }
	public SkeletonEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public SkeletonEntityRenderer() {}
}
