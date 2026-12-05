package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.PaintingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

public class PaintingEntityRenderer extends EntityRenderer<PaintingEntity, PaintingEntityRenderState> {
	private static Identifier BACK_TEXTURE_ID;
	private SpriteAtlasTexture paintingAtlas;
	public PaintingEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(PaintingEntityRenderState paintingEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public PaintingEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(PaintingEntity paintingEntity, PaintingEntityRenderState paintingEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	private void renderPainting(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, RenderLayer renderLayer, int[] is, int i, int j, Sprite sprite, Sprite sprite2) { throw new UnsupportedOperationException(); }
	private void vertex(MatrixStack.Entry matrix, VertexConsumer vertexConsumer, float x, float y, float u, float v, float z, int normalX, int normalY, int normalZ, int light) { throw new UnsupportedOperationException(); }
	public PaintingEntityRenderer() {}
}
