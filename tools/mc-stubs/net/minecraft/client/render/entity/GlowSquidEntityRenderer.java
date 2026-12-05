package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.SquidEntityModel;
import net.minecraft.client.render.entity.state.SquidEntityRenderState;
import net.minecraft.entity.passive.GlowSquidEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class GlowSquidEntityRenderer extends SquidEntityRenderer<GlowSquidEntity> {
	private static Identifier TEXTURE;
	public GlowSquidEntityRenderer(EntityRendererFactory.Context context, SquidEntityModel squidEntityModel, SquidEntityModel squidEntityModel2) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SquidEntityRenderState squidEntityRenderState) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(GlowSquidEntity glowSquidEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public GlowSquidEntityRenderer() {}
}
