package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.EndermanBlockFeatureRenderer;
import net.minecraft.client.render.entity.feature.EndermanEyesFeatureRenderer;
import net.minecraft.client.render.entity.model.EndermanEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.EndermanEntityRenderState;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;

public class EndermanEntityRenderer extends MobEntityRenderer<EndermanEntity, EndermanEntityRenderState, EndermanEntityModel<EndermanEntityRenderState>> {
	private static Identifier TEXTURE;
	private Random random;
	public EndermanEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Vec3d getPositionOffset(EndermanEntityRenderState endermanEntityRenderState) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(EndermanEntityRenderState endermanEntityRenderState) { throw new UnsupportedOperationException(); }
	public EndermanEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(EndermanEntity endermanEntity, EndermanEntityRenderState endermanEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public EndermanEntityRenderer() {}
}
