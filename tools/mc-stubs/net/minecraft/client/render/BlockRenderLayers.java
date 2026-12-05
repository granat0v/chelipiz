package net.minecraft.client.render;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.Util;
import java.util.Map;

public class BlockRenderLayers {
	private static Map<Block, BlockRenderLayer> BLOCKS;
	private static Map<Fluid, BlockRenderLayer> FLUIDS;
	private static boolean cutoutLeaves;
	public static BlockRenderLayer getBlockLayer(BlockState state) { throw new UnsupportedOperationException(); }
	public static RenderLayer getMovingBlockLayer(BlockState state) { throw new UnsupportedOperationException(); }
	public static RenderLayer getEntityBlockLayer(BlockState state) { throw new UnsupportedOperationException(); }
	public static BlockRenderLayer getFluidLayer(FluidState state) { throw new UnsupportedOperationException(); }
	public static void setCutoutLeaves(boolean cutoutLeaves) { throw new UnsupportedOperationException(); }
}
