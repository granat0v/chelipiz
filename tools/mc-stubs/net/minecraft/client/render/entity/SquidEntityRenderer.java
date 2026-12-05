package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.SquidEntityModel;
import net.minecraft.client.render.entity.state.SquidEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class SquidEntityRenderer<T> extends AgeableMobEntityRenderer<T, SquidEntityRenderState, SquidEntityModel> {
	private static Identifier TEXTURE;
	public SquidEntityRenderer(EntityRendererFactory.Context context, SquidEntityModel model, SquidEntityModel babyModel) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SquidEntityRenderState squidEntityRenderState) { throw new UnsupportedOperationException(); }
	public SquidEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T squidEntity, SquidEntityRenderState squidEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(SquidEntityRenderState squidEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public SquidEntityRenderer() {}
}
