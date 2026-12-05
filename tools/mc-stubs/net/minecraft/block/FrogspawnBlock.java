package net.minecraft.block;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.TadpoleEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class FrogspawnBlock extends Block {
	public static MapCodec<FrogspawnBlock> CODEC;
	private static int MIN_TADPOLES;
	private static int MAX_TADPOLES;
	private static int MIN_HATCH_TIME;
	private static int MAX_HATCH_TIME;
	private static VoxelShape SHAPE;
	private static int minHatchTime;
	private static int maxHatchTime;
	public MapCodec<FrogspawnBlock> getCodec() { throw new UnsupportedOperationException(); }
	public FrogspawnBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	private static int getHatchTime(Random random) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	private static boolean canLayAt(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void hatch(ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private void breakWithoutDrop(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void spawnTadpoles(ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private double getSpawnOffset(Random random) { throw new UnsupportedOperationException(); }
	public static void setHatchTimeRange(int min, int max) { throw new UnsupportedOperationException(); }
	public static void resetHatchTimeRange() { throw new UnsupportedOperationException(); }
	public FrogspawnBlock() {}
}
