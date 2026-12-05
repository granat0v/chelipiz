package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.TropicalFishColorFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LargeTropicalFishEntityModel;
import net.minecraft.client.render.entity.model.SmallTropicalFishEntityModel;
import net.minecraft.client.render.entity.state.TropicalFishEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.TropicalFishEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class TropicalFishEntityRenderer extends MobEntityRenderer<TropicalFishEntity, TropicalFishEntityRenderState, EntityModel<TropicalFishEntityRenderState>> {
	private EntityModel<TropicalFishEntityRenderState> smallModel;
	private EntityModel<TropicalFishEntityRenderState> largeModel;
	private static Identifier A_TEXTURE;
	private static Identifier B_TEXTURE;
	public TropicalFishEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(TropicalFishEntityRenderState tropicalFishEntityRenderState) { throw new UnsupportedOperationException(); }
	public TropicalFishEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(TropicalFishEntity tropicalFishEntity, TropicalFishEntityRenderState tropicalFishEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public void render(TropicalFishEntityRenderState tropicalFishEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	protected int getMixColor(TropicalFishEntityRenderState tropicalFishEntityRenderState) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(TropicalFishEntityRenderState tropicalFishEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public TropicalFishEntityRenderer() {}
}
