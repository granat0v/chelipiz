package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BedBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.BedPart;
import net.minecraft.entity.Dismounting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.tick.ScheduledTickView;
import org.apache.commons.lang3.ArrayUtils;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BedBlock extends HorizontalFacingBlock implements BlockEntityProvider {
	public static MapCodec<BedBlock> CODEC;
	public static EnumProperty<BedPart> PART;
	public static BooleanProperty OCCUPIED;
	private static float BOUNCE_MULTIPLIER;
	private static double LIVING_BOUNCE_FACTOR;
	private static double NONLIVING_BOUNCE_FACTOR;
	private static int BREAK_UPDATE_FLAGS;
	private static float BED_EXPLOSION_POWER;
	private static Map<Direction, VoxelShape> SHAPES_BY_DIRECTION;
	private DyeColor color;
	public MapCodec<BedBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BedBlock(DyeColor color, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public static Direction getDirection(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	private boolean wakeVillager(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	public void onEntityLand(BlockView world, Entity entity) { throw new UnsupportedOperationException(); }
	private void bounceEntity(Entity entity) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	private static Direction getDirectionTowardsOtherPart(BedPart part, Direction direction) { throw new UnsupportedOperationException(); }
	public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public static Direction getOppositePartDirection(BlockState state) { throw new UnsupportedOperationException(); }
	public static DoubleBlockProperties.Type getBedPart(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isBedBelow(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static Optional<Vec3d> findWakeUpPosition(EntityType<?> type, CollisionView world, BlockPos pos, Direction bedDirection, float spawnAngle) { throw new UnsupportedOperationException(); }
	private static Optional<Vec3d> findWakeUpPosition(EntityType<?> type, CollisionView world, BlockPos pos, Direction bedDirection, Direction respawnDirection) { throw new UnsupportedOperationException(); }
	private static Optional<Vec3d> findWakeUpPosition(EntityType<?> type, CollisionView world, BlockPos pos, int[][] possibleOffsets, boolean ignoreInvalidPos) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	protected long getRenderingSeed(BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	private static int[][] getAroundAndOnBedOffsets(Direction bedDirection, Direction respawnDirection) { throw new UnsupportedOperationException(); }
	private static int[][] getAroundBedOffsets(Direction bedDirection, Direction respawnDirection) { throw new UnsupportedOperationException(); }
	private static int[][] getOnBedOffsets(Direction bedDirection) { throw new UnsupportedOperationException(); }
	public BedBlock() {}
}
