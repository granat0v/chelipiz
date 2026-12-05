package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class BubbleColumnBlock extends Block implements FluidDrainable {
	public static MapCodec<BubbleColumnBlock> CODEC;
	public static BooleanProperty DRAG;
	private static int SCHEDULED_TICK_DELAY;
	public MapCodec<BubbleColumnBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BubbleColumnBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean isAboveSurface) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	public static void update(WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static void update(WorldAccess world, BlockPos pos, BlockState water, BlockState bubbleSource) { throw new UnsupportedOperationException(); }
	private static boolean isStillWater(BlockState state) { throw new UnsupportedOperationException(); }
	private static BlockState getBubbleState(BlockState state) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected BlockRenderType getRenderType(BlockState state) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public ItemStack tryDrainFluid(LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Optional<SoundEvent> getBucketFillSound() { throw new UnsupportedOperationException(); }
	public BubbleColumnBlock() {}
}
