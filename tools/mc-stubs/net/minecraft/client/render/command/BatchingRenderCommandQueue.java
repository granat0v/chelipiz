package net.minecraft.client.render.command;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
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
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class BatchingRenderCommandQueue implements RenderCommandQueue {
	private List<OrderedRenderCommandQueueImpl.ShadowPiecesCommand> shadowPiecesCommands;
	private List<OrderedRenderCommandQueueImpl.FireCommand> fireCommands;
	private LabelCommandRenderer.Commands labelCommands;
	private List<OrderedRenderCommandQueueImpl.TextCommand> textCommands;
	private List<OrderedRenderCommandQueueImpl.LeashCommand> leashCommands;
	private List<OrderedRenderCommandQueueImpl.BlockCommand> blockCommands;
	private List<OrderedRenderCommandQueueImpl.MovingBlockCommand> movingBlockCommands;
	private List<OrderedRenderCommandQueueImpl.BlockStateModelCommand> blockStateModelCommands;
	private List<OrderedRenderCommandQueueImpl.ItemCommand> itemCommands;
	private List<OrderedRenderCommandQueue.LayeredCustom> layeredCustomCommands;
	private ModelCommandRenderer.Commands modelCommands;
	private ModelPartCommandRenderer.Commands modelPartCommands;
	private CustomCommandRenderer.Commands customCommands;
	private OrderedRenderCommandQueueImpl orderedQueueImpl;
	private boolean hasCommands;
	public BatchingRenderCommandQueue(OrderedRenderCommandQueueImpl orderedQueueImpl) { throw new UnsupportedOperationException(); }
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
	public List<OrderedRenderCommandQueueImpl.ShadowPiecesCommand> getShadowPiecesCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueueImpl.FireCommand> getFireCommands() { throw new UnsupportedOperationException(); }
	public LabelCommandRenderer.Commands getLabelCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueueImpl.TextCommand> getTextCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueueImpl.LeashCommand> getLeashCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueueImpl.BlockCommand> getBlockCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueueImpl.MovingBlockCommand> getMovingBlockCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueueImpl.BlockStateModelCommand> getBlockStateModelCommands() { throw new UnsupportedOperationException(); }
	public ModelPartCommandRenderer.Commands getModelPartCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueueImpl.ItemCommand> getItemCommands() { throw new UnsupportedOperationException(); }
	public List<OrderedRenderCommandQueue.LayeredCustom> getLayeredCustomCommands() { throw new UnsupportedOperationException(); }
	public ModelCommandRenderer.Commands getModelCommands() { throw new UnsupportedOperationException(); }
	public CustomCommandRenderer.Commands getCustomCommands() { throw new UnsupportedOperationException(); }
	public boolean hasCommands() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void onNextFrame() { throw new UnsupportedOperationException(); }
	public BatchingRenderCommandQueue() {}
}
