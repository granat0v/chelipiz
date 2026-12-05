package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.state.ShulkerBoxBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public class ShulkerBoxBlockEntityRenderer implements BlockEntityRenderer<ShulkerBoxBlockEntity, ShulkerBoxBlockEntityRenderState> {
	private SpriteHolder materials;
	private ShulkerBoxBlockEntityRenderer.ShulkerBoxBlockModel model;
	public ShulkerBoxBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) { throw new UnsupportedOperationException(); }
	public ShulkerBoxBlockEntityRenderer(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	public ShulkerBoxBlockEntityRenderer(LoadedEntityModels models, SpriteHolder materials) { throw new UnsupportedOperationException(); }
	public ShulkerBoxBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ShulkerBoxBlockEntity shulkerBoxBlockEntity, ShulkerBoxBlockEntityRenderState shulkerBoxBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(ShulkerBoxBlockEntityRenderState shulkerBoxBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, Direction facing, float openness, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay, SpriteIdentifier spriteId, int i) { throw new UnsupportedOperationException(); }
	private void setTransforms(MatrixStack matrices, Direction facing, float openness) { throw new UnsupportedOperationException(); }
	public void collectVertices(Direction facing, float openness, Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	static class ShulkerBoxBlockModel extends Model<Float> {
		private ModelPart lid;
		public ShulkerBoxBlockModel(ModelPart root) { throw new UnsupportedOperationException(); }
		public void setAngles(Float float_) { throw new UnsupportedOperationException(); }
		public ShulkerBoxBlockModel() {}
	}
	public ShulkerBoxBlockEntityRenderer() {}
}
