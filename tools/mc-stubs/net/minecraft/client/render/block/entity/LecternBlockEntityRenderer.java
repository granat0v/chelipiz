package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.LecternBlock;
import net.minecraft.block.entity.LecternBlockEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.entity.state.LecternBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.BookModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class LecternBlockEntityRenderer implements BlockEntityRenderer<LecternBlockEntity, LecternBlockEntityRenderState> {
	private SpriteHolder spriteHolder;
	private BookModel book;
	private BookModel.BookModelState bookModelState;
	public LecternBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) { throw new UnsupportedOperationException(); }
	public LecternBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(LecternBlockEntity lecternBlockEntity, LecternBlockEntityRenderState lecternBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(LecternBlockEntityRenderState lecternBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public LecternBlockEntityRenderer() {}
}
