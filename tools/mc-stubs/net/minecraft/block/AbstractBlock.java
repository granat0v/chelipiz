package net.minecraft.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeyedValue;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureFlag;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.state.State;
import net.minecraft.state.property.Property;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.*;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Stream;

public abstract class AbstractBlock implements ToggleableFeature {
	private static int OPACITY_FULL;
	private static int OPACITY_TRANSPARENT;
	private static int OPACITY_PARTIAL;
	private static int BREAK_SPEED_DIVISOR_WITH_TOOL;
	private static int BREAK_SPEED_DIVISOR_WITHOUT_TOOL;
	private static int BLOCK_UPDATE_FLAGS;
	protected static Direction[] DIRECTIONS;
	protected boolean collidable;
	protected float resistance;
	protected boolean randomTicks;
	protected BlockSoundGroup soundGroup;
	protected float slipperiness;
	protected float velocityMultiplier;
	protected float jumpVelocityMultiplier;
	protected boolean dynamicBounds;
	protected FeatureSet requiredFeatures;
	protected AbstractBlock.Settings settings;
	protected Optional<RegistryKey<LootTable>> lootTableKey;
	protected String translationKey;
	public AbstractBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public AbstractBlock.Settings getSettings() { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends Block> getCodec();
	protected static <B extends Block>RecordCodecBuilder<B, AbstractBlock.Settings> createSettingsCodec() { throw new UnsupportedOperationException(); }
	public static <B extends Block>MapCodec<B> createCodec(Function<AbstractBlock.Settings, B> blockFromSettings) { throw new UnsupportedOperationException(); }
	protected void prepare(BlockState state, WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) { throw new UnsupportedOperationException(); }
	protected BlockRenderType getRenderType(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean hasSidedTransparency(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected float getMaxHorizontalModelOffset() { throw new UnsupportedOperationException(); }
	protected float getVerticalModelOffsetMultiplier() { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	protected boolean keepBlockEntityWhenReplacedWith(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	protected boolean canBucketPlace(BlockState state, Fluid fluid) { throw new UnsupportedOperationException(); }
	protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) { throw new UnsupportedOperationException(); }
	protected long getRenderingSeed(BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCullingShape(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getOpacity(BlockState state) { throw new UnsupportedOperationException(); }
	protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	protected boolean isShapeFullCube(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected float calcBlockBreakingDelta(BlockState state, PlayerEntity player, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) { throw new UnsupportedOperationException(); }
	protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public final Optional<RegistryKey<LootTable>> getLootTableKey() { throw new UnsupportedOperationException(); }
	public final String getTranslationKey() { throw new UnsupportedOperationException(); }
	protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockSoundGroup getSoundGroup(BlockState state) { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	public abstract Item asItem();
	protected abstract Block asBlock();
	public MapColor getDefaultMapColor() { throw new UnsupportedOperationException(); }
	public float getHardness() { throw new UnsupportedOperationException(); }
	public abstract static class AbstractBlockState extends State<Block, BlockState> {
		private static Direction[] DIRECTIONS;
		private static VoxelShape[] EMPTY_CULLING_FACES;
		private static VoxelShape[] FULL_CULLING_FACES;
		private int luminance;
		private boolean hasSidedTransparency;
		private boolean isAir;
		private boolean burnable;
		private boolean liquid;
		private boolean solid;
		private PistonBehavior pistonBehavior;
		private MapColor mapColor;
		private float hardness;
		private boolean toolRequired;
		private boolean opaque;
		private AbstractBlock.ContextPredicate solidBlockPredicate;
		private AbstractBlock.ContextPredicate suffocationPredicate;
		private AbstractBlock.ContextPredicate blockVisionPredicate;
		private AbstractBlock.ContextPredicate postProcessPredicate;
		private AbstractBlock.ContextPredicate emissiveLightingPredicate;
		private AbstractBlock.Offsetter offsetter;
		private boolean blockBreakParticles;
		private NoteBlockInstrument instrument;
		private boolean replaceable;
		private AbstractBlock.AbstractBlockState.ShapeCache shapeCache;
		private FluidState fluidState;
		private boolean ticksRandomly;
		private boolean opaqueFullCube;
		private VoxelShape cullingShape;
		private VoxelShape[] cullingFaces;
		private boolean transparent;
		private int opacity;
		public AbstractBlockState(Block block, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<BlockState> codec) { throw new UnsupportedOperationException(); }
		private boolean shouldBeSolid() { throw new UnsupportedOperationException(); }
		public void initShapeCache() { throw new UnsupportedOperationException(); }
		public Block getBlock() { throw new UnsupportedOperationException(); }
		public RegistryEntry<Block> getRegistryEntry() { throw new UnsupportedOperationException(); }
		public boolean blocksMovement() { throw new UnsupportedOperationException(); }
		public boolean isSolid() { throw new UnsupportedOperationException(); }
		public boolean allowsSpawning(BlockView world, BlockPos pos, EntityType<?> type) { throw new UnsupportedOperationException(); }
		public boolean isTransparent() { throw new UnsupportedOperationException(); }
		public int getOpacity() { throw new UnsupportedOperationException(); }
		public VoxelShape getCullingFace(Direction direction) { throw new UnsupportedOperationException(); }
		public VoxelShape getCullingShape() { throw new UnsupportedOperationException(); }
		public boolean exceedsCube() { throw new UnsupportedOperationException(); }
		public boolean hasSidedTransparency() { throw new UnsupportedOperationException(); }
		public int getLuminance() { throw new UnsupportedOperationException(); }
		public boolean isAir() { throw new UnsupportedOperationException(); }
		public boolean isBurnable() { throw new UnsupportedOperationException(); }
		public boolean isLiquid() { throw new UnsupportedOperationException(); }
		public MapColor getMapColor(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public BlockState rotate(BlockRotation rotation) { throw new UnsupportedOperationException(); }
		public BlockState mirror(BlockMirror mirror) { throw new UnsupportedOperationException(); }
		public BlockRenderType getRenderType() { throw new UnsupportedOperationException(); }
		public boolean hasEmissiveLighting(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public float getAmbientOcclusionLightLevel(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean isSolidBlock(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean emitsRedstonePower() { throw new UnsupportedOperationException(); }
		public int getWeakRedstonePower(BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
		public boolean hasComparatorOutput() { throw new UnsupportedOperationException(); }
		public int getComparatorOutput(World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
		public float getHardness(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public float calcBlockBreakingDelta(PlayerEntity player, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public int getStrongRedstonePower(BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
		public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
		public boolean isOpaqueFullCube() { throw new UnsupportedOperationException(); }
		public boolean isOpaque() { throw new UnsupportedOperationException(); }
		public boolean isSideInvisible(BlockState state, Direction direction) { throw new UnsupportedOperationException(); }
		public VoxelShape getOutlineShape(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public VoxelShape getOutlineShape(BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
		public VoxelShape getCollisionShape(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public VoxelShape getCollisionShape(BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
		public VoxelShape getInsideCollisionShape(BlockView blockView, BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
		public VoxelShape getSidesShape(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public VoxelShape getCameraCollisionShape(BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
		public VoxelShape getRaycastShape(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public final boolean hasSolidTopSurface(BlockView world, BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
		public final boolean isSolidSurface(BlockView world, BlockPos pos, Entity entity, Direction direction) { throw new UnsupportedOperationException(); }
		public Vec3d getModelOffset(BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean hasModelOffset() { throw new UnsupportedOperationException(); }
		public boolean onSyncedBlockEvent(World world, BlockPos pos, int type, int data) { throw new UnsupportedOperationException(); }
		public void neighborUpdate(World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
		public final void updateNeighbors(WorldAccess world, BlockPos pos, int flags) { throw new UnsupportedOperationException(); }
		public final void updateNeighbors(WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
		public final void prepare(WorldAccess world, BlockPos pos, int flags) { throw new UnsupportedOperationException(); }
		public void prepare(WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
		public void onBlockAdded(World world, BlockPos pos, BlockState state, boolean notify) { throw new UnsupportedOperationException(); }
		public void onStateReplaced(ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
		public void onExploded(ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) { throw new UnsupportedOperationException(); }
		public void scheduledTick(ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
		public void randomTick(ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
		public void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler entityCollisionHandler, boolean bl) { throw new UnsupportedOperationException(); }
		public void onStacksDropped(ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) { throw new UnsupportedOperationException(); }
		public List<ItemStack> getDroppedStacks(LootWorldContext.Builder builder) { throw new UnsupportedOperationException(); }
		public ActionResult onUseWithItem(ItemStack stack, World world, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
		public ActionResult onUse(World world, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
		public void onBlockBreakStart(World world, BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
		public boolean shouldSuffocate(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean shouldBlockVision(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public BlockState getStateForNeighborUpdate(WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
		public boolean canPathfindThrough(NavigationType type) { throw new UnsupportedOperationException(); }
		public boolean canReplace(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
		public boolean canBucketPlace(Fluid fluid) { throw new UnsupportedOperationException(); }
		public boolean isReplaceable() { throw new UnsupportedOperationException(); }
		public boolean canPlaceAt(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean shouldPostProcess(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public NamedScreenHandlerFactory createScreenHandlerFactory(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean isIn(TagKey<Block> tag) { throw new UnsupportedOperationException(); }
		public boolean isIn(TagKey<Block> tag, Predicate<AbstractBlock.AbstractBlockState> predicate) { throw new UnsupportedOperationException(); }
		public boolean isIn(RegistryEntryList<Block> blocks) { throw new UnsupportedOperationException(); }
		public boolean isOf(RegistryEntry<Block> blockEntry) { throw new UnsupportedOperationException(); }
		public Stream<TagKey<Block>> streamTags() { throw new UnsupportedOperationException(); }
		public boolean hasBlockEntity() { throw new UnsupportedOperationException(); }
		public boolean keepBlockEntityWhenReplacedWith(BlockState state) { throw new UnsupportedOperationException(); }
		public <T extends BlockEntity>BlockEntityTicker<T> getBlockEntityTicker(World world, BlockEntityType<T> blockEntityType) { throw new UnsupportedOperationException(); }
		public boolean isOf(Block block) { throw new UnsupportedOperationException(); }
		public boolean matchesKey(RegistryKey<Block> key) { throw new UnsupportedOperationException(); }
		public FluidState getFluidState() { throw new UnsupportedOperationException(); }
		public boolean hasRandomTicks() { throw new UnsupportedOperationException(); }
		public long getRenderingSeed(BlockPos pos) { throw new UnsupportedOperationException(); }
		public BlockSoundGroup getSoundGroup() { throw new UnsupportedOperationException(); }
		public void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
		public boolean isSideSolidFullSquare(BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
		public boolean isSideSolid(BlockView world, BlockPos pos, Direction direction, SideShapeType shapeType) { throw new UnsupportedOperationException(); }
		public boolean isFullCube(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
		public ItemStack getPickStack(WorldView world, BlockPos pos, boolean includeData) { throw new UnsupportedOperationException(); }
		protected abstract BlockState asBlockState();
		public boolean isToolRequired() { throw new UnsupportedOperationException(); }
		public boolean hasBlockBreakParticles() { throw new UnsupportedOperationException(); }
		public NoteBlockInstrument getInstrument() { throw new UnsupportedOperationException(); }
		static final class ShapeCache {
			private static Direction[] DIRECTIONS;
			private static int SHAPE_TYPE_LENGTH;
			protected VoxelShape collisionShape;
			protected boolean exceedsCube;
			private boolean[] solidSides;
			protected boolean isFullCube;
			public ShapeCache(BlockState state) { throw new UnsupportedOperationException(); }
			public boolean isSideSolid(Direction direction, SideShapeType shapeType) { throw new UnsupportedOperationException(); }
			private static int indexSolidSide(Direction direction, SideShapeType shapeType) { throw new UnsupportedOperationException(); }
			public ShapeCache() {}
		}
		public AbstractBlockState() {}
	}
	public interface ContextPredicate {
		boolean test(BlockState state, BlockView world, BlockPos pos);
	}
	public static enum OffsetType {
		NONE, XZ, XYZ;
	}
	public interface Offsetter {
		Vec3d evaluate(BlockState state, BlockPos pos);
	}
	public static class Settings {
		public static Codec<AbstractBlock.Settings> CODEC;
		public Function<BlockState, MapColor> mapColorProvider;
		public boolean collidable;
		public BlockSoundGroup soundGroup;
		public ToIntFunction<BlockState> luminance;
		public float resistance;
		public float hardness;
		public boolean toolRequired;
		public boolean randomTicks;
		public float slipperiness;
		public float velocityMultiplier;
		public float jumpVelocityMultiplier;
		private RegistryKey<Block> registryKey;
		private RegistryKeyedValue<Block, Optional<RegistryKey<LootTable>>> lootTable;
		private RegistryKeyedValue<Block, String> translationKey;
		public boolean opaque;
		public boolean isAir;
		public boolean burnable;
		public boolean liquid;
		public boolean forceNotSolid;
		public boolean forceSolid;
		public PistonBehavior pistonBehavior;
		public boolean blockBreakParticles;
		public NoteBlockInstrument instrument;
		public boolean replaceable;
		public AbstractBlock.TypedContextPredicate<EntityType<?>> allowsSpawningPredicate;
		public AbstractBlock.ContextPredicate solidBlockPredicate;
		public AbstractBlock.ContextPredicate suffocationPredicate;
		public AbstractBlock.ContextPredicate blockVisionPredicate;
		public AbstractBlock.ContextPredicate postProcessPredicate;
		public AbstractBlock.ContextPredicate emissiveLightingPredicate;
		public boolean dynamicBounds;
		public FeatureSet requiredFeatures;
		public AbstractBlock.Offsetter offsetter;
		public Settings() { throw new UnsupportedOperationException(); }
		public static AbstractBlock.Settings create() { throw new UnsupportedOperationException(); }
		public static AbstractBlock.Settings copy(AbstractBlock block) { throw new UnsupportedOperationException(); }
		public static AbstractBlock.Settings copyShallow(AbstractBlock block) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings mapColor(DyeColor color) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings mapColor(MapColor color) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings mapColor(Function<BlockState, MapColor> mapColorProvider) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings noCollision() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings nonOpaque() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings slipperiness(float slipperiness) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings velocityMultiplier(float velocityMultiplier) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings jumpVelocityMultiplier(float jumpVelocityMultiplier) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings sounds(BlockSoundGroup soundGroup) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings luminance(ToIntFunction<BlockState> luminance) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings strength(float hardness, float resistance) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings breakInstantly() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings strength(float strength) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings ticksRandomly() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings dynamicBounds() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings dropsNothing() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings lootTable(Optional<RegistryKey<LootTable>> lootTableKey) { throw new UnsupportedOperationException(); }
		protected Optional<RegistryKey<LootTable>> getLootTableKey() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings burnable() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings liquid() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings solid() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings notSolid() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings pistonBehavior(PistonBehavior pistonBehavior) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings air() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings allowsSpawning(AbstractBlock.TypedContextPredicate<EntityType<?>> predicate) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings solidBlock(AbstractBlock.ContextPredicate predicate) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings suffocates(AbstractBlock.ContextPredicate predicate) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings blockVision(AbstractBlock.ContextPredicate predicate) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings postProcess(AbstractBlock.ContextPredicate predicate) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings emissiveLighting(AbstractBlock.ContextPredicate predicate) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings requiresTool() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings hardness(float hardness) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings resistance(float resistance) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings offset(AbstractBlock.OffsetType offsetType) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings noBlockBreakParticles() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings requires(FeatureFlag... features) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings instrument(NoteBlockInstrument instrument) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings replaceable() { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings registryKey(RegistryKey<Block> registryKey) { throw new UnsupportedOperationException(); }
		public AbstractBlock.Settings overrideTranslationKey(String translationKey) { throw new UnsupportedOperationException(); }
		protected String getTranslationKey() { throw new UnsupportedOperationException(); }
	}
	public interface TypedContextPredicate<A> {
		boolean test(BlockState state, BlockView world, BlockPos pos, A type);
	}
	public AbstractBlock() {}
}
