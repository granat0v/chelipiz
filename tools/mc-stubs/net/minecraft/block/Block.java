package net.minecraft.block;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap;
import net.fabricmc.fabric.api.block.v1.FabricBlock;
import net.minecraft.SharedConstants;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.PiglinBrain;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.collection.IdList;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Block extends AbstractBlock implements ItemConvertible, FabricBlock {
	public static MapCodec<Block> CODEC;
	private static Logger LOGGER;
	private RegistryEntry.Reference<Block> registryEntry;
	public static IdList<BlockState> STATE_IDS;
	private static LoadingCache<VoxelShape, Boolean> FULL_CUBE_SHAPE_CACHE;
	public static int NOTIFY_NEIGHBORS;
	public static int NOTIFY_LISTENERS;
	public static int NO_REDRAW;
	public static int REDRAW_ON_MAIN_THREAD;
	public static int FORCE_STATE;
	public static int SKIP_DROPS;
	public static int MOVED;
	public static int SKIP_REDSTONE_WIRE_STATE_REPLACEMENT;
	public static int SKIP_BLOCK_ENTITY_REPLACED_CALLBACK;
	public static int SKIP_BLOCK_ADDED_CALLBACK;
	public static int SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK;
	public static int NOTIFY_ALL;
	public static int NOTIFY_ALL_AND_REDRAW;
	public static int FORCE_STATE_AND_SKIP_CALLBACKS_AND_DROPS;
	public static float INDESTRUCTIBLE_HARDNESS;
	public static float INSTANT_BREAK_HARDNESS;
	protected StateManager<Block, BlockState> stateManager;
	private BlockState defaultState;
	private Item cachedItem;
	private static int FACE_CULL_MAP_SIZE;
	private static ThreadLocal<Object2ByteLinkedOpenHashMap<Block.VoxelShapePair>> FACE_CULL_MAP;
	protected MapCodec<? extends Block> getCodec() { throw new UnsupportedOperationException(); }
	public static int getRawIdFromState(BlockState state) { throw new UnsupportedOperationException(); }
	public static BlockState getStateFromRawId(int stateId) { throw new UnsupportedOperationException(); }
	public static Block getBlockFromItem(Item item) { throw new UnsupportedOperationException(); }
	public static BlockState pushEntitiesUpBeforeBlockChange(BlockState from, BlockState to, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static VoxelShape createCuboidShape(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) { throw new UnsupportedOperationException(); }
	public static VoxelShape[] createShapeArray(int size, IntFunction<VoxelShape> indexToShape) { throw new UnsupportedOperationException(); }
	public static VoxelShape createCubeShape(double size) { throw new UnsupportedOperationException(); }
	public static VoxelShape createCuboidShape(double sizeX, double sizeY, double sizeZ) { throw new UnsupportedOperationException(); }
	public static VoxelShape createColumnShape(double sizeXz, double minY, double maxY) { throw new UnsupportedOperationException(); }
	public static VoxelShape createColumnShape(double sizeX, double sizeZ, double minY, double maxY) { throw new UnsupportedOperationException(); }
	public static VoxelShape createCuboidZShape(double sizeXy, double minZ, double maxZ) { throw new UnsupportedOperationException(); }
	public static VoxelShape createCuboidZShape(double sizeX, double sizeY, double minZ, double maxZ) { throw new UnsupportedOperationException(); }
	public static VoxelShape createCuboidZShape(double sizeX, double minY, double maxY, double minZ, double maxZ) { throw new UnsupportedOperationException(); }
	public static BlockState postProcessState(BlockState state, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void replace(BlockState state, BlockState newState, WorldAccess world, BlockPos pos, int flags) { throw new UnsupportedOperationException(); }
	public static void replace(BlockState state, BlockState newState, WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public Block(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public static boolean cannotConnect(BlockState state) { throw new UnsupportedOperationException(); }
	protected static boolean generateBlockInteractLoot(ServerWorld world, RegistryKey<LootTable> lootTable, BlockState state, BlockEntity blockEntity, ItemStack tool, Entity interactingEntity, BiConsumer<ServerWorld, ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	protected static boolean generateLoot(ServerWorld world, RegistryKey<LootTable> lootTable, Function<LootWorldContext.Builder, LootWorldContext> contextFactory, BiConsumer<ServerWorld, ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public static boolean shouldDrawSide(BlockState state, BlockState otherState, Direction side) { throw new UnsupportedOperationException(); }
	public static boolean hasTopRim(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean sideCoversSmallSquare(WorldView world, BlockPos pos, Direction side) { throw new UnsupportedOperationException(); }
	public static boolean isFaceFullSquare(VoxelShape shape, Direction side) { throw new UnsupportedOperationException(); }
	public static boolean isShapeFullCube(VoxelShape shape) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public void onBroken(WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static List<ItemStack> getDroppedStacks(BlockState state, ServerWorld world, BlockPos pos, BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static List<ItemStack> getDroppedStacks(BlockState state, ServerWorld world, BlockPos pos, BlockEntity blockEntity, Entity entity, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static void dropStacks(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void dropStacks(BlockState state, WorldAccess world, BlockPos pos, BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static void dropStacks(BlockState state, World world, BlockPos pos, BlockEntity blockEntity, Entity entity, ItemStack tool) { throw new UnsupportedOperationException(); }
	public static void dropStack(World world, BlockPos pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static void dropStack(World world, BlockPos pos, Direction direction, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static void dropStack(World world, Supplier<ItemEntity> itemEntitySupplier, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void dropExperience(ServerWorld world, BlockPos pos, int size) { throw new UnsupportedOperationException(); }
	public float getBlastResistance() { throw new UnsupportedOperationException(); }
	public void onDestroyedByExplosion(ServerWorld world, BlockPos pos, Explosion explosion) { throw new UnsupportedOperationException(); }
	public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, BlockEntity blockEntity, ItemStack tool) { throw new UnsupportedOperationException(); }
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public boolean canMobSpawnInside(BlockState state) { throw new UnsupportedOperationException(); }
	public MutableText getName() { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	public void onEntityLand(BlockView world, Entity entity) { throw new UnsupportedOperationException(); }
	public float getSlipperiness() { throw new UnsupportedOperationException(); }
	public float getVelocityMultiplier() { throw new UnsupportedOperationException(); }
	public float getJumpVelocityMultiplier() { throw new UnsupportedOperationException(); }
	protected void spawnBreakParticles(World world, PlayerEntity player, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void precipitationTick(BlockState state, World world, BlockPos pos, Biome.Precipitation precipitation) { throw new UnsupportedOperationException(); }
	public boolean shouldDropItemsOnExplosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public StateManager<Block, BlockState> getStateManager() { throw new UnsupportedOperationException(); }
	protected final void setDefaultState(BlockState state) { throw new UnsupportedOperationException(); }
	public final BlockState getDefaultState() { throw new UnsupportedOperationException(); }
	public final BlockState getStateWithProperties(BlockState state) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>BlockState copyProperty(BlockState source, BlockState target, Property<T> property) { throw new UnsupportedOperationException(); }
	public Item asItem() { throw new UnsupportedOperationException(); }
	public boolean hasDynamicBounds() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	protected Block asBlock() { throw new UnsupportedOperationException(); }
	protected Function<BlockState, VoxelShape> createShapeFunction(Function<BlockState, VoxelShape> stateToShape) { throw new UnsupportedOperationException(); }
	protected Function<BlockState, VoxelShape> createShapeFunction(Function<BlockState, VoxelShape> stateToShape, Property<?>... properties) { throw new UnsupportedOperationException(); }
	private static <S extends State<?, S>, T extends Comparable<T>>S applyValueToState(S state, Property<T> property, Object value) { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<Block> getRegistryEntry() { throw new UnsupportedOperationException(); }
	protected void dropExperienceWhenMined(ServerWorld world, BlockPos pos, ItemStack tool, IntProvider experience) { throw new UnsupportedOperationException(); }
	public @interface SetBlockStateFlag {
	}
	record VoxelShapePair(VoxelShape first, VoxelShape second) {
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
	}
	public Block() {}
}
