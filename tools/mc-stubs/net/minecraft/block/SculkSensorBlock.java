package net.minecraft.block;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.SculkSensorBlockEntity;
import net.minecraft.block.enums.SculkSensorPhase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.DustColorTransitionParticleEffect;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.Vibrations;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;

public class SculkSensorBlock extends BlockWithEntity implements Waterloggable {
	public static MapCodec<SculkSensorBlock> CODEC;
	public static int ACTIVE_TICKS;
	public static int COOLDOWN_TICKS;
	public static EnumProperty<SculkSensorPhase> SCULK_SENSOR_PHASE;
	public static IntProperty POWER;
	public static BooleanProperty WATERLOGGED;
	private static VoxelShape OUTLINE_SHAPE;
	private static float[] RESONATION_NOTE_PITCHES;
	public MapCodec<? extends SculkSensorBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SculkSensorBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	private static void updateNeighbors(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public <T extends BlockEntity>BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public static SculkSensorPhase getPhase(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean isInactive(BlockState state) { throw new UnsupportedOperationException(); }
	public static void setCooldown(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int getCooldownTime() { throw new UnsupportedOperationException(); }
	public void setActive(Entity sourceEntity, World world, BlockPos pos, BlockState state, int power, int frequency) { throw new UnsupportedOperationException(); }
	public static void tryResonate(Entity sourceEntity, World world, BlockPos pos, int frequency) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	protected boolean hasSidedTransparency(BlockState state) { throw new UnsupportedOperationException(); }
	protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) { throw new UnsupportedOperationException(); }
	public SculkSensorBlock() {}
}
