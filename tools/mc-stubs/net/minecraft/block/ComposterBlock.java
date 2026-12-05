package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Util;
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
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class ComposterBlock extends Block implements InventoryProvider {
	public static MapCodec<ComposterBlock> CODEC;
	public static int NUM_LEVELS;
	public static int MIN_LEVEL;
	public static int MAX_LEVEL;
	public static int FULL_LEVEL;
	public static int READY_TICK_DELAY;
	public static IntProperty LEVEL;
	public static Object2FloatMap<ItemConvertible> ITEM_TO_LEVEL_INCREASE_CHANCE;
	private static int INNER_DIAMETER;
	private static VoxelShape[] COLLISION_SHAPES_BY_LEVEL;
	public MapCodec<ComposterBlock> getCodec() { throw new UnsupportedOperationException(); }
	public static void registerDefaultCompostableItems() { throw new UnsupportedOperationException(); }
	private static void registerCompostableItem(float levelIncreaseChance, ItemConvertible item) { throw new UnsupportedOperationException(); }
	public ComposterBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public static void playEffects(World world, BlockPos pos, boolean fill) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	public static BlockState compost(Entity user, BlockState state, ServerWorld world, ItemStack stack, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static BlockState emptyFullComposter(Entity user, BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	static BlockState emptyComposter(Entity user, BlockState state, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	static BlockState addToComposter(Entity user, BlockState state, WorldAccess world, BlockPos pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public SidedInventory getInventory(BlockState state, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	static class ComposterInventory extends SimpleInventory implements SidedInventory {
		private BlockState state;
		private WorldAccess world;
		private BlockPos pos;
		private boolean dirty;
		public ComposterInventory(BlockState state, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public int getMaxCountPerStack() { throw new UnsupportedOperationException(); }
		public int[] getAvailableSlots(Direction side) { throw new UnsupportedOperationException(); }
		public boolean canInsert(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
		public boolean canExtract(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
		public void markDirty() { throw new UnsupportedOperationException(); }
		public ComposterInventory() {}
	}
	static class DummyInventory extends SimpleInventory implements SidedInventory {
		public DummyInventory() { throw new UnsupportedOperationException(); }
		public int[] getAvailableSlots(Direction side) { throw new UnsupportedOperationException(); }
		public boolean canInsert(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
		public boolean canExtract(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
	}
	static class FullComposterInventory extends SimpleInventory implements SidedInventory {
		private BlockState state;
		private WorldAccess world;
		private BlockPos pos;
		private boolean dirty;
		public FullComposterInventory(BlockState state, WorldAccess world, BlockPos pos, ItemStack outputItem) { throw new UnsupportedOperationException(); }
		public int getMaxCountPerStack() { throw new UnsupportedOperationException(); }
		public int[] getAvailableSlots(Direction side) { throw new UnsupportedOperationException(); }
		public boolean canInsert(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
		public boolean canExtract(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
		public void markDirty() { throw new UnsupportedOperationException(); }
		public FullComposterInventory() {}
	}
	public ComposterBlock() {}
}
