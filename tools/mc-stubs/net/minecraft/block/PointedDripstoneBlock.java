package net.minecraft.block;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.Thickness;
import net.minecraft.entity.Entity;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class PointedDripstoneBlock extends Block implements Falling, Waterloggable {
	public static MapCodec<PointedDripstoneBlock> CODEC;
	public static EnumProperty<Direction> VERTICAL_DIRECTION;
	public static EnumProperty<Thickness> THICKNESS;
	public static BooleanProperty WATERLOGGED;
	private static int TIP_SEARCH_RANGE;
	private static int STALACTITE_DRIP_SEARCH_RANGE;
	private static float MIN_DRIP_FLUID_LEVEL;
	private static float MAX_DRIP_FLUID_LEVEL;
	private static int SUPPORT_SEARCH_RANGE;
	private static float WATER_DRIP_CHANCE;
	private static float LAVA_DRIP_CHANCE;
	private static double MIN_PROJECTILE_SPEED;
	private static float FALLING_STALACTITE_DAMAGE_PER_BLOCK;
	private static int FALLING_STALACTITE_MAX_DAMAGE;
	private static int FALLING_STALACTITE_MIN_HEIGHT;
	private static float STALAGMITE_FALL_DAMAGE_BONUS;
	private static int STALAGMITE_FALL_DAMAGE_MULTIPLIER;
	private static float MAX_STALACTITE_GROWTH_SPEED;
	private static float STALACTITE_GROW_CHANCE;
	private static int MAX_STALACTITE_GROWTH;
	private static int STALACTITE_FLOOR_SEARCH_RANGE;
	private static VoxelShape TIP_MERGE_SHAPE;
	private static VoxelShape UP_TIP_SHAPE;
	private static VoxelShape DOWN_TIP_SHAPE;
	private static VoxelShape FRUSTUM_SHAPE;
	private static VoxelShape MIDDLE_SHAPE;
	private static VoxelShape BASE_SHAPE;
	private static double DOWN_TIP_Y;
	private static float MAX_HORIZONTAL_MODEL_OFFSET;
	private static VoxelShape DRIP_COLLISION_SHAPE;
	public MapCodec<PointedDripstoneBlock> getCodec() { throw new UnsupportedOperationException(); }
	public PointedDripstoneBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static void dripTick(BlockState state, ServerWorld world, BlockPos pos, float dripChance) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean isShapeFullCube(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected float getMaxHorizontalModelOffset() { throw new UnsupportedOperationException(); }
	public void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity fallingBlockEntity) { throw new UnsupportedOperationException(); }
	public DamageSource getDamageSource(Entity attacker) { throw new UnsupportedOperationException(); }
	private static void spawnFallingBlock(BlockState state, ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void tryGrow(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static void tryGrowStalagmite(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static void tryGrow(ServerWorld world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private static void place(WorldAccess world, BlockPos pos, Direction direction, Thickness thickness) { throw new UnsupportedOperationException(); }
	private static void growMerged(BlockState state, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void createParticle(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static void createParticle(World world, BlockPos pos, BlockState state, Fluid fluid, BlockPos fluidPos) { throw new UnsupportedOperationException(); }
	private static BlockPos getTipPos(BlockState state, WorldAccess world, BlockPos pos, int range, boolean allowMerged) { throw new UnsupportedOperationException(); }
	private static Direction getDirectionToPlaceAt(WorldView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private static Thickness getThickness(WorldView world, BlockPos pos, Direction direction, boolean tryMerge) { throw new UnsupportedOperationException(); }
	public static boolean canDrip(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean canGrow(BlockState state, ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Optional<BlockPos> getSupportingPos(World world, BlockPos pos, BlockState state, int range) { throw new UnsupportedOperationException(); }
	private static boolean canPlaceAtWithDirection(WorldView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private static boolean isTip(BlockState state, boolean allowMerged) { throw new UnsupportedOperationException(); }
	private static boolean isTip(BlockState state, Direction direction) { throw new UnsupportedOperationException(); }
	private static boolean isPointingDown(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isPointingUp(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isHeldByPointedDripstone(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	private static boolean isPointedDripstoneFacingDirection(BlockState state, Direction direction) { throw new UnsupportedOperationException(); }
	private static BlockPos getCauldronPos(World world, BlockPos pos, Fluid fluid) { throw new UnsupportedOperationException(); }
	public static BlockPos getDripPos(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static Fluid getDripFluid(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Optional<PointedDripstoneBlock.DrippingFluid> getFluid(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isFluidLiquid(Fluid fluid) { throw new UnsupportedOperationException(); }
	private static boolean canGrow(BlockState dripstoneBlockState, BlockState waterState) { throw new UnsupportedOperationException(); }
	private static ParticleEffect getParticleEffect(World world, Fluid fluid, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Optional<BlockPos> searchInDirection(WorldAccess world, BlockPos pos, Direction.AxisDirection direction, BiPredicate<BlockPos, BlockState> continuePredicate, Predicate<BlockState> stopPredicate, int range) { throw new UnsupportedOperationException(); }
	private static boolean canDripThrough(BlockView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	record DrippingFluid(BlockPos pos, Fluid fluid, BlockState sourceState) {
	}
	public PointedDripstoneBlock() {}
}
