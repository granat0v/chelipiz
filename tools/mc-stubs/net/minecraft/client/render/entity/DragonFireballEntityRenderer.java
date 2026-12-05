package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.projectile.DragonFireballEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class DragonFireballEntityRenderer extends EntityRenderer<DragonFireballEntity, EntityRenderState> {
	private static Identifier TEXTURE;
	private static RenderLayer LAYER;
	public DragonFireballEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(DragonFireballEntity dragonFireballEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public void render(EntityRenderState renderState, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraState) { throw new UnsupportedOperationException(); }
	private static void produceVertex(VertexConsumer vertexConsumer, MatrixStack.Entry matrix, int light, float x, int z, int textureU, int textureV) { throw new UnsupportedOperationException(); }
	public EntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public DragonFireballEntityRenderer() {}
}
