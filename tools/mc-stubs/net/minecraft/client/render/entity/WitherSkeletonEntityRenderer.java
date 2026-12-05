package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.SkeletonEntityRenderState;
import net.minecraft.entity.mob.WitherSkeletonEntity;
import net.minecraft.util.Identifier;

public class WitherSkeletonEntityRenderer extends AbstractSkeletonEntityRenderer<WitherSkeletonEntity, SkeletonEntityRenderState> {
	private static Identifier TEXTURE;
	public WitherSkeletonEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SkeletonEntityRenderState skeletonEntityRenderState) { throw new UnsupportedOperationException(); }
	public SkeletonEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public WitherSkeletonEntityRenderer() {}
}
