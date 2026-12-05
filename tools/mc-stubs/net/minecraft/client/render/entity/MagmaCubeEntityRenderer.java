package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.MagmaCubeEntityModel;
import net.minecraft.client.render.entity.state.SlimeEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MagmaCubeEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class MagmaCubeEntityRenderer extends MobEntityRenderer<MagmaCubeEntity, SlimeEntityRenderState, MagmaCubeEntityModel> {
	private static Identifier TEXTURE;
	public MagmaCubeEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(MagmaCubeEntity magmaCubeEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SlimeEntityRenderState slimeEntityRenderState) { throw new UnsupportedOperationException(); }
	public SlimeEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(MagmaCubeEntity magmaCubeEntity, SlimeEntityRenderState slimeEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(SlimeEntityRenderState slimeEntityRenderState) { throw new UnsupportedOperationException(); }
	protected void scale(SlimeEntityRenderState slimeEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public MagmaCubeEntityRenderer() {}
}
