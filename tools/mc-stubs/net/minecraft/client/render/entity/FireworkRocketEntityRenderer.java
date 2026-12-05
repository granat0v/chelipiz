package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.FireworkRocketEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.math.RotationAxis;

public class FireworkRocketEntityRenderer extends EntityRenderer<FireworkRocketEntity, FireworkRocketEntityRenderState> {
	private ItemModelManager itemModelManager;
	public FireworkRocketEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(FireworkRocketEntityRenderState fireworkRocketEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(FireworkRocketEntity fireworkRocketEntity, FireworkRocketEntityRenderState fireworkRocketEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntityRenderer() {}
}
