package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.cauldron.CauldronBehavior;
import net.minecraft.entity.CollisionEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class LavaCauldronBlock extends AbstractCauldronBlock {
	public static MapCodec<LavaCauldronBlock> CODEC;
	private static double FLUID_HEIGHT;
	private static int COMPARATOR_OUTPUT;
	private static VoxelShape LAVA_SHAPE;
	private static VoxelShape INSIDE_COLLISION_SHAPE;
	public MapCodec<LavaCauldronBlock> getCodec() { throw new UnsupportedOperationException(); }
	public LavaCauldronBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected double getFluidHeight(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isFull(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public LavaCauldronBlock() {}
}
