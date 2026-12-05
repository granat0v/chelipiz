package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.WoodType;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.entity.SignText;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.model.Model;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.state.SignBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.text.OrderedText;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Unit;
import net.minecraft.util.math.*;
import org.jspecify.annotations.Nullable;
import java.util.List;

public abstract class AbstractSignBlockEntityRenderer implements BlockEntityRenderer<SignBlockEntity, SignBlockEntityRenderState> {
	private static int GLOWING_BLACK_TEXT_COLOR;
	private static int MAX_COLORED_TEXT_OUTLINE_RENDER_DISTANCE;
	private TextRenderer textRenderer;
	private SpriteHolder spriteHolder;
	public AbstractSignBlockEntityRenderer(BlockEntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected abstract Model.SinglePartModel getModel(BlockState state, WoodType woodType);
	protected abstract SpriteIdentifier getTextureId(WoodType woodType);
	protected abstract float getSignScale();
	protected abstract float getTextScale();
	protected abstract Vec3d getTextOffset();
	protected abstract void applyTransforms(MatrixStack matrices, float blockRotationDegrees, BlockState state);
	public void render(SignBlockEntityRenderState signBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private void render(SignBlockEntityRenderState renderState, MatrixStack matrices, BlockState blockState, AbstractSignBlock block, WoodType woodType, Model.SinglePartModel model, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay, OrderedRenderCommandQueue queue) { throw new UnsupportedOperationException(); }
	protected void renderSign(MatrixStack matrices, int lightmapCoords, WoodType woodType, Model.SinglePartModel model, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay, OrderedRenderCommandQueue queue) { throw new UnsupportedOperationException(); }
	private void renderText(SignBlockEntityRenderState renderState, MatrixStack matrices, OrderedRenderCommandQueue queue, boolean front) { throw new UnsupportedOperationException(); }
	private void applyTextTransforms(MatrixStack matrices, boolean front, Vec3d textOffset) { throw new UnsupportedOperationException(); }
	private static boolean shouldRenderTextOutline(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static int getTextColor(SignText text) { throw new UnsupportedOperationException(); }
	public SignBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(SignBlockEntity signBlockEntity, SignBlockEntityRenderState signBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public AbstractSignBlockEntityRenderer() {}
}
