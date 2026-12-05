package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class AzaleaBlock extends PlantBlock implements Fertilizable {
	public static MapCodec<AzaleaBlock> CODEC;
	private static float GROWTH_CHANCE;
	private static VoxelShape SHAPE;
	public MapCodec<AzaleaBlock> getCodec() { throw new UnsupportedOperationException(); }
	public AzaleaBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public AzaleaBlock() {}
}
