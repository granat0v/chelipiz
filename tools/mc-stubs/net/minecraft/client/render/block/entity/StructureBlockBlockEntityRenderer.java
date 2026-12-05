package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.StructureBoxRendering;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.block.entity.state.StructureBlockBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.BitSetVoxelSet;
import net.minecraft.util.shape.VoxelSet;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import org.jspecify.annotations.Nullable;

public class StructureBlockBlockEntityRenderer<T> implements BlockEntityRenderer<T, StructureBlockBlockEntityRenderState> {
	public static int STRUCTURE_VOID_FACE_COLOR;
	public StructureBlockBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T blockEntity, StructureBlockBlockEntityRenderState structureBlockBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public static <T extends BlockEntity & StructureBoxRendering>void updateStructureBoxRenderState(T blockEntity, StructureBlockBlockEntityRenderState state) { throw new UnsupportedOperationException(); }
	public void render(StructureBlockBlockEntityRenderState structureBlockBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private void renderInvisibleBlocks(StructureBlockBlockEntityRenderState state, BlockPos pos, Vec3i size) { throw new UnsupportedOperationException(); }
	private void renderStructureVoids(StructureBlockBlockEntityRenderState state, BlockPos pos, Vec3i size) { throw new UnsupportedOperationException(); }
	public boolean rendersOutsideBoundingBox() { throw new UnsupportedOperationException(); }
	public int getRenderDistance() { throw new UnsupportedOperationException(); }
}
