package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.TntEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.TntEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class TntEntityRenderer extends EntityRenderer<TntEntity, TntEntityRenderState> {
	public TntEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(TntEntityRenderState tntEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public TntEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(TntEntity tntEntity, TntEntityRenderState tntEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public TntEntityRenderer() {}
}
