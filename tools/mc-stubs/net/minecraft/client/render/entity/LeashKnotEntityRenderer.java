package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LeashKnotEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.LeashKnotEntity;
import net.minecraft.util.Identifier;

public class LeashKnotEntityRenderer extends EntityRenderer<LeashKnotEntity, EntityRenderState> {
	private static Identifier TEXTURE;
	private LeashKnotEntityModel model;
	public LeashKnotEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(EntityRenderState renderState, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraState) { throw new UnsupportedOperationException(); }
	public EntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public LeashKnotEntityRenderer() {}
}
