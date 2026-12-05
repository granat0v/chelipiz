package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.IllagerEntityModel;
import net.minecraft.client.render.entity.state.IllusionerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.IllusionerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.Arrays;

public class IllusionerEntityRenderer extends IllagerEntityRenderer<IllusionerEntity, IllusionerEntityRenderState> {
	private static Identifier TEXTURE;
	public IllusionerEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(IllusionerEntityRenderState illusionerEntityRenderState) { throw new UnsupportedOperationException(); }
	public IllusionerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(IllusionerEntity illusionerEntity, IllusionerEntityRenderState illusionerEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public void render(IllusionerEntityRenderState illusionerEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	protected boolean isVisible(IllusionerEntityRenderState illusionerEntityRenderState) { throw new UnsupportedOperationException(); }
	protected Box getBoundingBox(IllusionerEntity illusionerEntity) { throw new UnsupportedOperationException(); }
	public IllusionerEntityRenderer() {}
}
