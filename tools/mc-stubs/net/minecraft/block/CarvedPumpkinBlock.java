package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.pattern.BlockPattern;
import net.minecraft.block.pattern.BlockPatternBuilder;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.CopperGolemEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.SnowGolemEntity;
import net.minecraft.item.HoneycombItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.predicate.block.BlockStatePredicate;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.Predicate;

public class CarvedPumpkinBlock extends HorizontalFacingBlock {
	public static MapCodec<CarvedPumpkinBlock> CODEC;
	public static EnumProperty<Direction> FACING;
	private BlockPattern snowGolemDispenserPattern;
	private BlockPattern snowGolemPattern;
	private BlockPattern ironGolemDispenserPattern;
	private BlockPattern ironGolemPattern;
	private BlockPattern copperGolemDispenserPattern;
	private BlockPattern copperGolemPattern;
	private static Predicate<BlockState> IS_GOLEM_HEAD_PREDICATE;
	public MapCodec<? extends CarvedPumpkinBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CarvedPumpkinBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	public boolean canDispense(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void trySpawnEntity(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private Oxidizable.OxidationLevel getOxidationLevel(BlockPattern.Result patternResult) { throw new UnsupportedOperationException(); }
	private static void spawnEntity(World world, BlockPattern.Result patternResult, Entity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void breakPatternBlocks(World world, BlockPattern.Result patternResult) { throw new UnsupportedOperationException(); }
	public static void updatePatternBlocks(World world, BlockPattern.Result patternResult) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	private BlockPattern getSnowGolemDispenserPattern() { throw new UnsupportedOperationException(); }
	private BlockPattern getSnowGolemPattern() { throw new UnsupportedOperationException(); }
	private BlockPattern getIronGolemDispenserPattern() { throw new UnsupportedOperationException(); }
	private BlockPattern getIronGolemPattern() { throw new UnsupportedOperationException(); }
	private BlockPattern getCopperGolemDispenserPattern() { throw new UnsupportedOperationException(); }
	private BlockPattern getCopperGolemPattern() { throw new UnsupportedOperationException(); }
	public void replaceCopperBlockWithChest(World world, BlockPattern.Result patternResult) { throw new UnsupportedOperationException(); }
	public CarvedPumpkinBlock() {}
}
