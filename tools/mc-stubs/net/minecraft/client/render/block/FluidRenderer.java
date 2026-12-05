package net.minecraft.client.render.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.TranslucentBlock;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockRenderView;

public class FluidRenderer {
	private static float FLUID_HEIGHT;
	private Sprite lavaStillSprite;
	private Sprite lavaFlowSprite;
	private Sprite waterStillSprite;
	private Sprite waterFlowSprite;
	private Sprite waterOverlaySprite;
	public FluidRenderer(SpriteHolder spriteHolder) { throw new UnsupportedOperationException(); }
	private static boolean isSameFluid(FluidState a, FluidState b) { throw new UnsupportedOperationException(); }
	private static boolean isSideCovered(Direction side, float height, BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean shouldSkipRendering(Direction side, float height, BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isOppositeSideCovered(BlockState state, Direction side) { throw new UnsupportedOperationException(); }
	public static boolean shouldRenderSide(FluidState fluid, BlockState state, Direction side, FluidState fluidFromSide) { throw new UnsupportedOperationException(); }
	public void render(BlockRenderView world, BlockPos pos, VertexConsumer vertexConsumer, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	private float calculateFluidHeight(BlockRenderView world, Fluid fluid, float originHeight, float northSouthHeight, float eastWestHeight, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void addHeight(float[] weightedAverageHeight, float height) { throw new UnsupportedOperationException(); }
	private float getFluidHeight(BlockRenderView world, Fluid fluid, BlockPos pos) { throw new UnsupportedOperationException(); }
	private float getFluidHeight(BlockRenderView world, Fluid fluid, BlockPos pos, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	private void vertex(VertexConsumer vertexConsumer, float x, float y, float z, float red, float green, float blue, float u, float v, int light) { throw new UnsupportedOperationException(); }
	private int getLight(BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidRenderer() {}
}
