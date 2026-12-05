package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;

public class TurtleEggBlock extends Block {
	public static MapCodec<TurtleEggBlock> CODEC;
	public static IntProperty HATCH;
	public static IntProperty EGGS;
	public static int MAX_HATCH_STAGE;
	public static int MIN_EGG_COUNT;
	public static int MAX_EGG_COUNT;
	private static VoxelShape SINGLE_SHAPE;
	private static VoxelShape MULTIPLE_SHAPE;
	public MapCodec<TurtleEggBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TurtleEggBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	private void tryBreakEgg(World world, BlockState state, BlockPos pos, Entity entity, int inverseChance) { throw new UnsupportedOperationException(); }
	private void breakEgg(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static boolean isSandBelow(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isSand(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	private boolean shouldHatchProgress(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, BlockEntity blockEntity, ItemStack tool) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	private boolean breaksEgg(ServerWorld world, Entity entity) { throw new UnsupportedOperationException(); }
	public TurtleEggBlock() {}
}
