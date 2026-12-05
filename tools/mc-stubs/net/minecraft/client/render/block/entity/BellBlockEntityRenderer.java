package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BellBlockEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.model.BellBlockModel;
import net.minecraft.client.render.block.entity.state.BellBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class BellBlockEntityRenderer implements BlockEntityRenderer<BellBlockEntity, BellBlockEntityRenderState> {
	public static SpriteIdentifier BELL_BODY_TEXTURE;
	private SpriteHolder materials;
	private BellBlockModel bellBody;
	public BellBlockEntityRenderer(BlockEntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public BellBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(BellBlockEntity bellBlockEntity, BellBlockEntityRenderState bellBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(BellBlockEntityRenderState bellBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public BellBlockEntityRenderer() {}
}
