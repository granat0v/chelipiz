package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.ExperienceOrbEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class ExperienceOrbEntityRenderer extends EntityRenderer<ExperienceOrbEntity, ExperienceOrbEntityRenderState> {
	private static Identifier TEXTURE;
	private static RenderLayer LAYER;
	public ExperienceOrbEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(ExperienceOrbEntity experienceOrbEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public void render(ExperienceOrbEntityRenderState experienceOrbEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private static void vertex(VertexConsumer vertexConsumer, MatrixStack.Entry matrix, float x, float y, int red, int green, int blue, float u, float v, int light) { throw new UnsupportedOperationException(); }
	public ExperienceOrbEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ExperienceOrbEntity experienceOrbEntity, ExperienceOrbEntityRenderState experienceOrbEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public ExperienceOrbEntityRenderer() {}
}
