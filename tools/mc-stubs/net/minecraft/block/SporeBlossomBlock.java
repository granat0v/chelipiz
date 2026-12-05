package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class SporeBlossomBlock extends Block {
	public static MapCodec<SporeBlossomBlock> CODEC;
	private static VoxelShape SHAPE;
	private static int PARTICLE_SPAWN_COUNT;
	private static int PARTICLE_SPREAD_HORIZONTAL;
	private static int PARTICLE_SPREAD_VERTICAL;
	public MapCodec<SporeBlossomBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SporeBlossomBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public SporeBlossomBlock() {}
}
