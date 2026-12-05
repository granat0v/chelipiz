package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BrushableBlockEntity;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.entity.state.BrushableBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class BrushableBlockEntityRenderer implements BlockEntityRenderer<BrushableBlockEntity, BrushableBlockEntityRenderState> {
	private ItemModelManager itemModelManager;
	public BrushableBlockEntityRenderer(BlockEntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public BrushableBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(BrushableBlockEntity brushableBlockEntity, BrushableBlockEntityRenderState brushableBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(BrushableBlockEntityRenderState brushableBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private float[] getTranslation(Direction direction, int dustedLevel) { throw new UnsupportedOperationException(); }
	public BrushableBlockEntityRenderer() {}
}
