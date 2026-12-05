package net.minecraft.client.render.command;

import it.unimi.dsi.fastutil.ints.Int2ObjectAVLTreeMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.MovingBlockRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class OrderedRenderCommandQueueImpl implements OrderedRenderCommandQueue {
	private Int2ObjectAVLTreeMap<BatchingRenderCommandQueue> batchingQueues;
	public BatchingRenderCommandQueue getBatchingQueue(int i) { throw new UnsupportedOperationException(); }
	public void submitShadowPieces(MatrixStack matrices, float shadowRadius, List<EntityRenderState.ShadowPiece> shadowPieces) { throw new UnsupportedOperationException(); }
	public void submitLabel(MatrixStack matrices, Vec3d nameLabelPos, int y, Text label, boolean notSneaking, int light, double squaredDistanceToCamera, CameraRenderState cameraState) { throw new UnsupportedOperationException(); }
	public void submitText(MatrixStack matrices, float x, float y, OrderedText text, boolean dropShadow, TextRenderer.TextLayerType layerType, int light, int color, int backgroundColor, int outlineColor) { throw new UnsupportedOperationException(); }
	public void submitFire(MatrixStack matrices, EntityRenderState renderState, Quaternionf rotation) { throw new UnsupportedOperationException(); }
	public void submitLeash(MatrixStack matrices, EntityRenderState.LeashData leashData) { throw new UnsupportedOperationException(); }
	public <S>void submitModel(Model<? super S> model, S state, MatrixStack matrices, RenderLayer renderLayer, int light, int overlay, int tintedColor, Sprite sprite, int outlineColor, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay) { throw new UnsupportedOperationException(); }
	public void submitModelPart(ModelPart part, MatrixStack matrices, RenderLayer renderLayer, int light, int overlay, Sprite sprite, boolean sheeted, boolean hasGlint, int tintedColor, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay, int i) { throw new UnsupportedOperationException(); }
	public void submitBlock(MatrixStack matrices, BlockState state, int light, int overlay, int outlineColor) { throw new UnsupportedOperationException(); }
	public void submitMovingBlock(MatrixStack matrices, MovingBlockRenderState state) { throw new UnsupportedOperationException(); }
	public void submitBlockStateModel(MatrixStack matrices, RenderLayer renderLayer, BlockStateModel model, float r, float g, float b, int light, int overlay, int outlineColor) { throw new UnsupportedOperationException(); }
	public void submitItem(MatrixStack matrices, ItemDisplayContext displayContext, int light, int overlay, int outlineColors, int[] tintLayers, List<BakedQuad> quads, RenderLayer renderLayer, ItemRenderState.Glint glintType) { throw new UnsupportedOperationException(); }
	public void submitCustom(MatrixStack matrices, RenderLayer renderLayer, OrderedRenderCommandQueue.Custom customRenderer) { throw new UnsupportedOperationException(); }
	public void submitCustom(OrderedRenderCommandQueue.LayeredCustom customRenderer) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void onNextFrame() { throw new UnsupportedOperationException(); }
	public Int2ObjectAVLTreeMap<BatchingRenderCommandQueue> getBatchingQueues() { throw new UnsupportedOperationException(); }
	public record BlendedModelCommand<S>(OrderedRenderCommandQueueImpl.ModelCommand<S> model, RenderLayer renderType, Vector3f position) {
	}
	public record BlockCommand(MatrixStack.Entry matricesEntry, BlockState state, int lightCoords, int overlayCoords, int outlineColor) {
	}
	public record BlockStateModelCommand(MatrixStack.Entry matricesEntry, RenderLayer renderLayer, BlockStateModel model, float r, float g, float b, int lightCoords, int overlayCoords, int outlineColor) {
	}
	public record CustomCommand(MatrixStack.Entry matricesEntry, OrderedRenderCommandQueue.Custom customRenderer) {
	}
	public record FireCommand(MatrixStack.Entry matricesEntry, EntityRenderState renderState, Quaternionf rotation) {
	}
	public record ItemCommand(MatrixStack.Entry positionMatrix, ItemDisplayContext displayContext, int lightCoords, int overlayCoords, int outlineColor, int tintLayers, List<BakedQuad> quads, RenderLayer renderLayer, ItemRenderState.Glint glintType) {
	}
	public record LabelCommand(Matrix4f matricesEntry, float x, float y, Text text, int lightCoords, int color, int backgroundColor, double distanceToCameraSq) {
	}
	public record LeashCommand(Matrix4f matricesEntry, EntityRenderState.LeashData leashState) {
	}
	public record ModelCommand<S>(MatrixStack.Entry matricesEntry, Model<? super S> model, S state, int lightCoords, int overlayCoords, int tintedColor, Sprite sprite, int outlineColor, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay) {
	}
	public record ModelPartCommand(MatrixStack.Entry matricesEntry, ModelPart modelPart, int lightCoords, int overlayCoords, Sprite sprite, boolean sheeted, boolean hasGlint, int tintedColor, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay, int outlineColor) {
	}
	public record MovingBlockCommand(Matrix4f matricesEntry, MovingBlockRenderState movingBlockRenderState) {
	}
	public record ShadowPiecesCommand(Matrix4f matricesEntry, float radius, List<EntityRenderState.ShadowPiece> pieces) {
	}
	public record TextCommand(Matrix4f matricesEntry, float x, float y, OrderedText text, boolean dropShadow, TextRenderer.TextLayerType layerType, int lightCoords, int color, int backgroundColor, int outlineColor) {
	}
}
