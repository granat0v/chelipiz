package net.minecraft.client.data;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.*;
import net.minecraft.block.enums.*;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.model.special.*;
import net.minecraft.client.render.item.tint.GrassTintSource;
import net.minecraft.client.render.item.tint.TintSource;
import net.minecraft.client.render.model.json.*;
import net.minecraft.data.family.BlockFamilies;
import net.minecraft.data.family.BlockFamily;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.state.State;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.math.AxisRotation;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class BlockStateModelGenerator {
	public Consumer<BlockModelDefinitionCreator> blockStateCollector;
	public ItemModelOutput itemModelOutput;
	public BiConsumer<Identifier, ModelSupplier> modelCollector;
	static List<Block> UNORIENTABLE_TRAPDOORS;
	public static ModelVariantOperator NO_OP;
	public static ModelVariantOperator UV_LOCK;
	public static ModelVariantOperator ROTATE_X_90;
	public static ModelVariantOperator ROTATE_X_180;
	public static ModelVariantOperator ROTATE_X_270;
	public static ModelVariantOperator ROTATE_Y_90;
	public static ModelVariantOperator ROTATE_Y_180;
	public static ModelVariantOperator ROTATE_Y_270;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> FLOWERBED_MODEL_1_CONDITION_FUNCTION;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> FLOWERBED_MODEL_2_CONDITION_FUNCTION;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> FLOWERBED_MODEL_3_CONDITION_FUNCTION;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> FLOWERBED_MODEL_4_CONDITION_FUNCTION;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> LEAF_LITTER_MODEL_1_CONDITION_FUNCTION;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> LEAF_LITTER_MODEL_2_CONDITION_FUNCTION;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> LEAF_LITTER_MODEL_3_CONDITION_FUNCTION;
	private static Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> LEAF_LITTER_MODEL_4_CONDITION_FUNCTION;
	static Map<Block, BlockStateModelGenerator.StateFactory> BASE_WITH_CUSTOM_GENERATOR;
	private static BlockStateVariantMap<ModelVariantOperator> NORTH_DEFAULT_ROTATION_OPERATIONS;
	private static BlockStateVariantMap<ModelVariantOperator> UP_DEFAULT_ROTATION_OPERATIONS;
	private static BlockStateVariantMap<ModelVariantOperator> EAST_DEFAULT_HORIZONTAL_ROTATION_OPERATIONS;
	private static BlockStateVariantMap<ModelVariantOperator> SOUTH_DEFAULT_HORIZONTAL_ROTATION_OPERATIONS;
	private static BlockStateVariantMap<ModelVariantOperator> NORTH_DEFAULT_HORIZONTAL_ROTATION_OPERATIONS;
	static Map<Block, TexturedModel> TEXTURED_MODELS;
	static Map<BlockFamily.Variant, BiConsumer<BlockStateModelGenerator.BlockTexturePool, Block>> VARIANT_POOL_FUNCTIONS;
	private static Map<Direction, ModelVariantOperator> CONNECTION_VARIANT_FUNCTIONS;
	private static Map<BlockStateModelGenerator.ChiseledBookshelfModelCacheKey, Identifier> CHISELED_BOOKSHELF_MODEL_CACHE;
	public static ModelVariant createModelVariant(Identifier id) { throw new UnsupportedOperationException(); }
	public static WeightedVariant createWeightedVariant(ModelVariant variant) { throw new UnsupportedOperationException(); }
	public static WeightedVariant createWeightedVariant(ModelVariant... variants) { throw new UnsupportedOperationException(); }
	public static WeightedVariant createWeightedVariant(Identifier id) { throw new UnsupportedOperationException(); }
	public static MultipartModelConditionBuilder createMultipartConditionBuilder() { throw new UnsupportedOperationException(); }
	public static <T extends Enum<T> & StringIdentifiable>MultipartModelConditionBuilder createMultipartConditionBuilderWith(EnumProperty<T> property, T value, T... values) { throw new UnsupportedOperationException(); }
	public static MultipartModelConditionBuilder createMultipartConditionBuilderWith(BooleanProperty property, boolean value) { throw new UnsupportedOperationException(); }
	public static MultipartModelCondition or(MultipartModelConditionBuilder... conditionBuilders) { throw new UnsupportedOperationException(); }
	public static MultipartModelCondition and(MultipartModelConditionBuilder... conditionBuilders) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createStoneState(Block block, ModelVariant variant, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createMudBrickState(Block block, ModelVariant variant, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createDeepslateState(Block block, ModelVariant variant, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public BlockStateModelGenerator(Consumer<BlockModelDefinitionCreator> blockStateCollector, ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public final void registerItemModel(Item item, Identifier modelId) { throw new UnsupportedOperationException(); }
	public void registerParentedItemModel(Block block, Identifier parentModelId) { throw new UnsupportedOperationException(); }
	public final void registerTintedItemModel(Block block, Identifier modelId, TintSource tint) { throw new UnsupportedOperationException(); }
	public final Identifier uploadItemModel(Item item) { throw new UnsupportedOperationException(); }
	public Identifier uploadBlockItemModel(Item item, Block block) { throw new UnsupportedOperationException(); }
	public final Identifier uploadBlockItemModel(Item item, Block block, String textureSuffix) { throw new UnsupportedOperationException(); }
	public Identifier uploadTwoLayerBlockItemModel(Item item, Block block, String layer1Suffix) { throw new UnsupportedOperationException(); }
	public void registerItemModel(Item item) { throw new UnsupportedOperationException(); }
	public final void registerItemModel(Block block) { throw new UnsupportedOperationException(); }
	public final void registerItemModel(Block block, String textureSuffix) { throw new UnsupportedOperationException(); }
	public final void registerTwoLayerItemModel(Block block, String layer1Suffix) { throw new UnsupportedOperationException(); }
	public static WeightedVariant modelWithYRotation(ModelVariant variant) { throw new UnsupportedOperationException(); }
	public static WeightedVariant modelWithMirroring(ModelVariant variant, ModelVariant mirroredVariant) { throw new UnsupportedOperationException(); }
	public static BlockStateVariantMap<WeightedVariant> createBooleanModelMap(BooleanProperty property, WeightedVariant trueModel, WeightedVariant falseModel) { throw new UnsupportedOperationException(); }
	public final void registerMirrorable(Block block) { throw new UnsupportedOperationException(); }
	public final void registerRotatable(Block block) { throw new UnsupportedOperationException(); }
	public final void registerBrushableBlock(Block block) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createButtonBlockState(Block buttonBlock, WeightedVariant unpressedModel, WeightedVariant pressedModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createDoorBlockState(Block doorBlock, WeightedVariant bottomLeftClosedModel, WeightedVariant bottomLeftOpenModel, WeightedVariant bottomRightClosedModel, WeightedVariant bottomRightOpenModel, WeightedVariant topLeftClosedModel, WeightedVariant topLeftOpenModel, WeightedVariant topRightClosedModel, WeightedVariant topRightOpenModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createCustomFenceBlockState(Block customFenceBlock, WeightedVariant postModel, WeightedVariant northSideModel, WeightedVariant eastSideModel, WeightedVariant southSideModel, WeightedVariant westSideModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createFenceBlockState(Block fenceBlock, WeightedVariant postModel, WeightedVariant sideModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createWallBlockState(Block wallBlock, WeightedVariant postModel, WeightedVariant lowSideModel, WeightedVariant tallSideModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createFenceGateBlockState(Block fenceGateBlock, WeightedVariant openModel, WeightedVariant closedModel, WeightedVariant openWallModel, WeightedVariant closedWallModel, boolean uvlock) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createStairsBlockState(Block stairsBlock, WeightedVariant innerModel, WeightedVariant straightModel, WeightedVariant outerModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createOrientableTrapdoorBlockState(Block trapdoorBlock, WeightedVariant topModel, WeightedVariant bottomModel, WeightedVariant openModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createTrapdoorBlockState(Block trapdoorBlock, WeightedVariant topModel, WeightedVariant bottomModel, WeightedVariant openModel) { throw new UnsupportedOperationException(); }
	public static VariantsBlockModelDefinitionCreator createSingletonBlockState(Block block, WeightedVariant model) { throw new UnsupportedOperationException(); }
	public static BlockStateVariantMap<ModelVariantOperator> createAxisRotatedVariantMap() { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createUvLockedColumnBlockState(Block block, TextureMap textureMap, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createAxisRotatedBlockState(Block block, WeightedVariant model) { throw new UnsupportedOperationException(); }
	public final void registerAxisRotated(Block block, WeightedVariant model) { throw new UnsupportedOperationException(); }
	public void registerAxisRotated(Block block, TexturedModel.Factory modelFactory) { throw new UnsupportedOperationException(); }
	public final void registerNorthDefaultHorizontalRotatable(Block block, TexturedModel.Factory modelFactory) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createAxisRotatedBlockState(Block block, WeightedVariant verticalModel, WeightedVariant horizontalModel) { throw new UnsupportedOperationException(); }
	public final void registerAxisRotated(Block block, TexturedModel.Factory verticalModelFactory, TexturedModel.Factory horizontalModelFactory) { throw new UnsupportedOperationException(); }
	public final void registerCreakingHeart(Block block) { throw new UnsupportedOperationException(); }
	public final Identifier createCreakingHeartModel(TexturedModel.Factory texturedModelFactory, Block block, String suffix) { throw new UnsupportedOperationException(); }
	public final Identifier createSubModel(Block block, String suffix, Model model, Function<Identifier, TextureMap> texturesFactory) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createPressurePlateBlockState(Block pressurePlateBlock, WeightedVariant upModel, WeightedVariant downModel) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createSlabBlockState(Block slabBlock, WeightedVariant bottomModel, WeightedVariant topModel, WeightedVariant doubleModel) { throw new UnsupportedOperationException(); }
	public void registerSimpleCubeAll(Block block) { throw new UnsupportedOperationException(); }
	public void registerSingleton(Block block, TexturedModel.Factory modelFactory) { throw new UnsupportedOperationException(); }
	public void registerTintedBlockAndItem(Block block, TexturedModel.Factory texturedModelFactory, int tintColor) { throw new UnsupportedOperationException(); }
	private void registerVine() { throw new UnsupportedOperationException(); }
	public final void registerGrassTinted(Block block) { throw new UnsupportedOperationException(); }
	public final BlockStateModelGenerator.BlockTexturePool registerCubeAllModelTexturePool(Block block) { throw new UnsupportedOperationException(); }
	public void registerHangingSign(Block base, Block hangingSign, Block wallHangingSign) { throw new UnsupportedOperationException(); }
	public void registerDoor(Block doorBlock) { throw new UnsupportedOperationException(); }
	public final void registerParentedDoor(Block parent, Block doorBlock) { throw new UnsupportedOperationException(); }
	public void registerOrientableTrapdoor(Block trapdoorBlock) { throw new UnsupportedOperationException(); }
	public void registerTrapdoor(Block trapdoorBlock) { throw new UnsupportedOperationException(); }
	public final void registerParentedTrapdoor(Block parent, Block trapdoorBlock) { throw new UnsupportedOperationException(); }
	private void registerBigDripleaf() { throw new UnsupportedOperationException(); }
	public final BlockStateModelGenerator.LogTexturePool createLogTexturePool(Block logBlock) { throw new UnsupportedOperationException(); }
	public final void registerSimpleState(Block block) { throw new UnsupportedOperationException(); }
	public final void registerStateWithModelReference(Block block, Block modelReference) { throw new UnsupportedOperationException(); }
	public final void registerTintableCross(Block block, BlockStateModelGenerator.CrossType crossType) { throw new UnsupportedOperationException(); }
	public final void registerTintableCross(Block block, BlockStateModelGenerator.CrossType tintType, TextureMap texture) { throw new UnsupportedOperationException(); }
	public final void registerTintableCrossBlockState(Block block, BlockStateModelGenerator.CrossType tintType) { throw new UnsupportedOperationException(); }
	public final void registerTintableCrossBlockState(Block block, BlockStateModelGenerator.CrossType tintType, TextureMap crossTexture) { throw new UnsupportedOperationException(); }
	public final void registerTintableCrossBlockStateWithStages(Block block, BlockStateModelGenerator.CrossType tintType, Property<Integer> stageProperty, int... stages) { throw new UnsupportedOperationException(); }
	public final void registerFlowerPotPlantAndItem(Block block, Block flowerPotBlock, BlockStateModelGenerator.CrossType crossType) { throw new UnsupportedOperationException(); }
	public final void registerFlowerPotPlant(Block plantBlock, Block flowerPotBlock, BlockStateModelGenerator.CrossType tintType) { throw new UnsupportedOperationException(); }
	public final void registerCoralFan(Block coralFanBlock, Block coralWallFanBlock) { throw new UnsupportedOperationException(); }
	public final void registerGourd(Block stemBlock, Block attachedStemBlock) { throw new UnsupportedOperationException(); }
	private void registerPitcherPlant() { throw new UnsupportedOperationException(); }
	private void registerPitcherCrop() { throw new UnsupportedOperationException(); }
	public final void registerCoral(Block coral, Block deadCoral, Block coralBlock, Block deadCoralBlock, Block coralFan, Block deadCoralFan, Block coralWallFan, Block deadCoralWallFan) { throw new UnsupportedOperationException(); }
	public final void registerDoubleBlock(Block doubleBlock, BlockStateModelGenerator.CrossType tintType) { throw new UnsupportedOperationException(); }
	public final void registerDoubleBlockAndItem(Block block, BlockStateModelGenerator.CrossType crossType) { throw new UnsupportedOperationException(); }
	public final void registerGrassTintedDoubleBlockAndItem(Block block) { throw new UnsupportedOperationException(); }
	private void registerSunflower() { throw new UnsupportedOperationException(); }
	private void registerTallSeagrass() { throw new UnsupportedOperationException(); }
	private void registerSmallDripleaf() { throw new UnsupportedOperationException(); }
	public final void registerDoubleBlock(Block block, WeightedVariant upperModel, WeightedVariant lowerModel) { throw new UnsupportedOperationException(); }
	public final void registerTurnableRail(Block rail) { throw new UnsupportedOperationException(); }
	public final void registerStraightRail(Block rail) { throw new UnsupportedOperationException(); }
	public final void registerBuiltinWithParticle(Block block, Item particleSource) { throw new UnsupportedOperationException(); }
	public final void registerBuiltinWithParticle(Block block, Identifier particleSource) { throw new UnsupportedOperationException(); }
	public final WeightedVariant uploadParticleModel(Block block, Block particleSource) { throw new UnsupportedOperationException(); }
	public void registerBuiltinWithParticle(Block block, Block particleSource) { throw new UnsupportedOperationException(); }
	public final void registerBuiltin(Block block) { throw new UnsupportedOperationException(); }
	public final void registerWoolAndCarpet(Block wool, Block carpet) { throw new UnsupportedOperationException(); }
	public final void registerLeafLitter(Block leafLitter) { throw new UnsupportedOperationException(); }
	public final void registerFlowerbed(Block flowerbed) { throw new UnsupportedOperationException(); }
	public final void registerSegmentedBlock(Block block, WeightedVariant model1, Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> model1ConditionFunction, WeightedVariant model2, Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> model2ConditionFunction, WeightedVariant model3, Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> model3ConditionFunction, WeightedVariant model4, Function<MultipartModelConditionBuilder, MultipartModelConditionBuilder> model4ConditionFunction) { throw new UnsupportedOperationException(); }
	public final void registerRandomHorizontalRotations(TexturedModel.Factory modelFactory, Block... blocks) { throw new UnsupportedOperationException(); }
	public final void registerSouthDefaultHorizontalFacing(TexturedModel.Factory modelFactory, Block... blocks) { throw new UnsupportedOperationException(); }
	public final void registerGlassAndPane(Block glassBlock, Block glassPane) { throw new UnsupportedOperationException(); }
	public final void registerCommandBlock(Block commandBlock) { throw new UnsupportedOperationException(); }
	public final void registerAnvil(Block anvil) { throw new UnsupportedOperationException(); }
	public static WeightedVariant getBambooBlockStateVariants(int age) { throw new UnsupportedOperationException(); }
	private void registerBamboo() { throw new UnsupportedOperationException(); }
	private void registerBarrel() { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>BlockStateVariantMap<WeightedVariant> createValueFencedModelMap(Property<T> property, T fence, WeightedVariant aboveFenceModel, WeightedVariant belowFenceModel) { throw new UnsupportedOperationException(); }
	public final void registerBeehive(Block beehive, Function<Block, TextureMap> texturesFactory) { throw new UnsupportedOperationException(); }
	public final void registerCrop(Block crop, Property<Integer> ageProperty, int... ageTextureIndices) { throw new UnsupportedOperationException(); }
	private void registerBell() { throw new UnsupportedOperationException(); }
	private void registerGrindstone() { throw new UnsupportedOperationException(); }
	public final void registerCooker(Block cooker, TexturedModel.Factory modelFactory) { throw new UnsupportedOperationException(); }
	public final void registerCampfire(Block... blocks) { throw new UnsupportedOperationException(); }
	public final void registerAzalea(Block block) { throw new UnsupportedOperationException(); }
	public final void registerPottedAzaleaBush(Block block) { throw new UnsupportedOperationException(); }
	private void registerBookshelf() { throw new UnsupportedOperationException(); }
	private void registerRedstone() { throw new UnsupportedOperationException(); }
	private void registerComparator() { throw new UnsupportedOperationException(); }
	private void registerSmoothStone() { throw new UnsupportedOperationException(); }
	private void registerBrewingStand() { throw new UnsupportedOperationException(); }
	public final void registerMushroomBlock(Block mushroomBlock) { throw new UnsupportedOperationException(); }
	private void registerCake() { throw new UnsupportedOperationException(); }
	private void registerCartographyTable() { throw new UnsupportedOperationException(); }
	private void registerSmithingTable() { throw new UnsupportedOperationException(); }
	public final void registerCubeWithCustomTextures(Block block, Block otherTextureSource, BiFunction<Block, Block, TextureMap> texturesFactory) { throw new UnsupportedOperationException(); }
	public void registerGeneric(Block block) { throw new UnsupportedOperationException(); }
	private void registerPumpkins() { throw new UnsupportedOperationException(); }
	public final void registerNorthDefaultHorizontalRotatable(Block block, TextureMap texture) { throw new UnsupportedOperationException(); }
	private void registerCauldrons() { throw new UnsupportedOperationException(); }
	private void registerChorusFlower() { throw new UnsupportedOperationException(); }
	private void registerCrafter() { throw new UnsupportedOperationException(); }
	public final void registerDispenserLikeOrientable(Block block) { throw new UnsupportedOperationException(); }
	private void registerEndPortalFrame() { throw new UnsupportedOperationException(); }
	private void registerChorusPlant() { throw new UnsupportedOperationException(); }
	private void registerComposter() { throw new UnsupportedOperationException(); }
	public final void registerCopperBulb(Block copperBulbBlock) { throw new UnsupportedOperationException(); }
	public static BlockModelDefinitionCreator createCopperBulbBlockState(Block block, WeightedVariant unlitUnpoweredModel, WeightedVariant litUnpoweredModel, WeightedVariant unlitPoweredModel, WeightedVariant litPoweredModel) { throw new UnsupportedOperationException(); }
	public final void registerWaxedCopperBulb(Block unwaxedCopperBulbBlock, Block waxedCopperBulbBlock) { throw new UnsupportedOperationException(); }
	public final void registerAmethyst(Block block) { throw new UnsupportedOperationException(); }
	private void registerAmethysts() { throw new UnsupportedOperationException(); }
	private void registerPointedDripstone() { throw new UnsupportedOperationException(); }
	public final WeightedVariant getDripstoneVariant(Direction direction, Thickness thickness) { throw new UnsupportedOperationException(); }
	public final void registerNetherrackBottomCustomTop(Block block) { throw new UnsupportedOperationException(); }
	private void registerDaylightDetector() { throw new UnsupportedOperationException(); }
	public final void registerRod(Block block) { throw new UnsupportedOperationException(); }
	public final void registerLightningRod(Block unwaxed, Block waxed) { throw new UnsupportedOperationException(); }
	private void registerFarmland() { throw new UnsupportedOperationException(); }
	public final WeightedVariant getFireFloorModels(Block texture) { throw new UnsupportedOperationException(); }
	public final WeightedVariant getFireSideModels(Block texture) { throw new UnsupportedOperationException(); }
	public final WeightedVariant getFireUpModels(Block texture) { throw new UnsupportedOperationException(); }
	private void registerFire() { throw new UnsupportedOperationException(); }
	private void registerSoulFire() { throw new UnsupportedOperationException(); }
	public final void registerLantern(Block lantern) { throw new UnsupportedOperationException(); }
	public final void registerCopperLantern(Block unwaxed, Block waxed) { throw new UnsupportedOperationException(); }
	public final void registerCopperChain(Block unwaxed, Block waxed) { throw new UnsupportedOperationException(); }
	private void registerMuddyMangroveRoots() { throw new UnsupportedOperationException(); }
	private void registerMangrovePropagule() { throw new UnsupportedOperationException(); }
	private void registerFrostedIce() { throw new UnsupportedOperationException(); }
	private void registerTopSoils() { throw new UnsupportedOperationException(); }
	public final void registerTopSoil(Block topSoil, WeightedVariant regularVariant, WeightedVariant snowyVariant) { throw new UnsupportedOperationException(); }
	private void registerCocoa() { throw new UnsupportedOperationException(); }
	private void registerDirtPath() { throw new UnsupportedOperationException(); }
	public final void registerWeightedPressurePlate(Block weightedPressurePlate, Block textureSource) { throw new UnsupportedOperationException(); }
	private void registerHopper() { throw new UnsupportedOperationException(); }
	public final void registerParented(Block modelSource, Block child) { throw new UnsupportedOperationException(); }
	public final void registerBars(Block block) { throw new UnsupportedOperationException(); }
	public final void registerCopperBars(Block unwaxedBlock, Block waxedBlock) { throw new UnsupportedOperationException(); }
	public final void registerBars(Block block, Identifier postEndsModelId, Identifier postModelId, Identifier capModelId, Identifier capAltModelId, Identifier sideModelId, Identifier sideAltModelId) { throw new UnsupportedOperationException(); }
	public final void registerNorthDefaultHorizontalRotatable(Block block) { throw new UnsupportedOperationException(); }
	private void registerLever() { throw new UnsupportedOperationException(); }
	private void registerLilyPad() { throw new UnsupportedOperationException(); }
	private void registerFrogspawn() { throw new UnsupportedOperationException(); }
	private void registerNetherPortal() { throw new UnsupportedOperationException(); }
	private void registerNetherrack() { throw new UnsupportedOperationException(); }
	private void registerObserver() { throw new UnsupportedOperationException(); }
	private void registerPistons() { throw new UnsupportedOperationException(); }
	public final void registerPiston(Block piston, WeightedVariant weightedVariant, TextureMap textures) { throw new UnsupportedOperationException(); }
	private void registerPistonHead() { throw new UnsupportedOperationException(); }
	private void registerTrialSpawner() { throw new UnsupportedOperationException(); }
	private void registerVault() { throw new UnsupportedOperationException(); }
	private void registerSculkSensor() { throw new UnsupportedOperationException(); }
	private void registerCalibratedSculkSensor() { throw new UnsupportedOperationException(); }
	private void registerSculkShrieker() { throw new UnsupportedOperationException(); }
	private void registerScaffolding() { throw new UnsupportedOperationException(); }
	private void registerCaveVines() { throw new UnsupportedOperationException(); }
	private void registerRedstoneLamp() { throw new UnsupportedOperationException(); }
	public final void registerTorch(Block torch, Block wallTorch) { throw new UnsupportedOperationException(); }
	private void registerRedstoneTorch() { throw new UnsupportedOperationException(); }
	private void registerRepeater() { throw new UnsupportedOperationException(); }
	private void registerSeaPickle() { throw new UnsupportedOperationException(); }
	private void registerSnows() { throw new UnsupportedOperationException(); }
	private void registerStonecutter() { throw new UnsupportedOperationException(); }
	private void registerStructureBlock() { throw new UnsupportedOperationException(); }
	private void registerTestBlock() { throw new UnsupportedOperationException(); }
	private void registerSweetBerryBush() { throw new UnsupportedOperationException(); }
	private void registerTripwire() { throw new UnsupportedOperationException(); }
	private void registerTripwireHook() { throw new UnsupportedOperationException(); }
	public final ModelVariant getTurtleEggModel(int eggs, String prefix, TextureMap textures) { throw new UnsupportedOperationException(); }
	public final ModelVariant getTurtleEggModel(int eggs, int cracks) { throw new UnsupportedOperationException(); }
	private void registerTurtleEgg() { throw new UnsupportedOperationException(); }
	private void registerDriedGhast() { throw new UnsupportedOperationException(); }
	private void registerSnifferEgg() { throw new UnsupportedOperationException(); }
	public final void registerMultifaceBlock(Block block) { throw new UnsupportedOperationException(); }
	public final void registerMultifaceBlock(Block block, Item item) { throw new UnsupportedOperationException(); }
	public static <T extends Property<?>>Map<T, ModelVariantOperator> collectMultifaceOperators(State<?, ?> state, Function<Direction, T> propertyGetter) { throw new UnsupportedOperationException(); }
	public final void registerMultifaceBlockModel(Block block) { throw new UnsupportedOperationException(); }
	public final void registerPaleMossCarpet(Block block) { throw new UnsupportedOperationException(); }
	public final void registerHangingMoss(Block block) { throw new UnsupportedOperationException(); }
	private void registerSculkCatalyst() { throw new UnsupportedOperationException(); }
	public final void registerShelf(Block block, Block block2) { throw new UnsupportedOperationException(); }
	public final void registerShelf(Block block, TextureMap textureMap, MultipartBlockModelDefinitionCreator definitionCreator, Model model, Boolean powered, SideChainPart sideChain) { throw new UnsupportedOperationException(); }
	public static void forEachHorizontalDirection(BiConsumer<Direction, ModelVariantOperator> biConsumer) { throw new UnsupportedOperationException(); }
	public static MultipartModelCondition createSideChainModelCondition(Direction facing, Boolean powered, SideChainPart sideChain) { throw new UnsupportedOperationException(); }
	private void registerChiseledBookshelf() { throw new UnsupportedOperationException(); }
	public final void supplyChiseledBookshelfModels(MultipartBlockModelDefinitionCreator blockStateSupplier, MultipartModelCondition facingCondition, ModelVariantOperator rotation) { throw new UnsupportedOperationException(); }
	public final void supplyChiseledBookshelfModel(MultipartBlockModelDefinitionCreator blockStateSupplier, MultipartModelCondition facingCondition, ModelVariantOperator rotation, BooleanProperty property, Model model, boolean occupied) { throw new UnsupportedOperationException(); }
	private void registerMagmaBlock() { throw new UnsupportedOperationException(); }
	public final void registerShulkerBox(Block shulkerBox, DyeColor color) { throw new UnsupportedOperationException(); }
	public final void registerPlantPart(Block plant, Block plantStem, BlockStateModelGenerator.CrossType tintType) { throw new UnsupportedOperationException(); }
	private void registerInfestedStone() { throw new UnsupportedOperationException(); }
	private void registerInfestedDeepslate() { throw new UnsupportedOperationException(); }
	public final void registerRoots(Block root, Block pottedRoot) { throw new UnsupportedOperationException(); }
	private void registerRespawnAnchor() { throw new UnsupportedOperationException(); }
	public static ModelVariantOperator addJigsawOrientationToVariant(Orientation orientation) { throw new UnsupportedOperationException(); }
	private void registerJigsaw() { throw new UnsupportedOperationException(); }
	private void registerPetrifiedOakSlab() { throw new UnsupportedOperationException(); }
	public final void registerSkull(Block block, Block wallBlock, SkullBlock.SkullType type, Identifier baseModelId) { throw new UnsupportedOperationException(); }
	private void registerSkulls() { throw new UnsupportedOperationException(); }
	private void registerCopperGolemStatues() { throw new UnsupportedOperationException(); }
	public final void registerCopperGolemStatue(Block block, Block particleBlock, Oxidizable.OxidationLevel oxidationLevel) { throw new UnsupportedOperationException(); }
	public final void registerBanner(Block block, Block wallBlock, DyeColor color) { throw new UnsupportedOperationException(); }
	private void registerBanners() { throw new UnsupportedOperationException(); }
	public final void registerChest(Block block, Block particleSource, Identifier texture, boolean christmas) { throw new UnsupportedOperationException(); }
	private void registerChests() { throw new UnsupportedOperationException(); }
	private void registerCopperChests() { throw new UnsupportedOperationException(); }
	public final void registerBed(Block block, Block particleSource, DyeColor color) { throw new UnsupportedOperationException(); }
	private void registerBeds() { throw new UnsupportedOperationException(); }
	public final void registerSpecialItemModel(Block block, SpecialModelRenderer.Unbaked specialModel) { throw new UnsupportedOperationException(); }
	public void register() { throw new UnsupportedOperationException(); }
	private void registerLightBlock() { throw new UnsupportedOperationException(); }
	public final void registerWaxable(Item unwaxed, Item waxed) { throw new UnsupportedOperationException(); }
	public final void registerCandle(Block candle, Block cake) { throw new UnsupportedOperationException(); }
	public class BlockTexturePool {
		private TextureMap textures;
		private Map<Model, Identifier> knownModels;
		private BlockFamily family;
		private ModelVariant baseModelId;
		private Set<Block> children;
		public BlockTexturePool(TextureMap textures) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool base(Block block, Model model) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool parented(Block parent, Block child) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool button(Block buttonBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool wall(Block wallBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool customFence(Block customFenceBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool fence(Block fenceBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool customFenceGate(Block customFenceGateBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool fenceGate(Block fenceGateBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool pressurePlate(Block pressurePlateBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool sign(Block signBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool slab(Block block) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool stairs(Block block) { throw new UnsupportedOperationException(); }
		private BlockStateModelGenerator.BlockTexturePool block(Block block) { throw new UnsupportedOperationException(); }
		private BlockStateModelGenerator.BlockTexturePool door(Block block) { throw new UnsupportedOperationException(); }
		private void registerTrapdoor(Block block) { throw new UnsupportedOperationException(); }
		private Identifier ensureModel(Model model, Block block) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.BlockTexturePool family(BlockFamily family) { throw new UnsupportedOperationException(); }
		public BlockTexturePool() {}
	}
	record ChiseledBookshelfModelCacheKey(Model template, String modelSuffix) {
	}
	public static enum CrossType {
		TINTED, NOT_TINTED, EMISSIVE_NOT_TINTED;
		CrossType() {}
		private Model model;
		private Model flowerPotModel;
		private boolean emissive;
		CrossType(Model model, Model flowerPotModel, boolean emissive) { throw new UnsupportedOperationException(); }
		public Model getCrossModel() { throw new UnsupportedOperationException(); }
		public Model getFlowerPotCrossModel() { throw new UnsupportedOperationException(); }
		public Identifier registerItemModel(BlockStateModelGenerator modelGenerator, Block block) { throw new UnsupportedOperationException(); }
		public TextureMap getTextureMap(Block block) { throw new UnsupportedOperationException(); }
		public TextureMap getFlowerPotTextureMap(Block block) { throw new UnsupportedOperationException(); }
	}
	public class LogTexturePool {
		private TextureMap textures;
		public LogTexturePool(TextureMap textures) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.LogTexturePool wood(Block woodBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.LogTexturePool stem(Block stemBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.LogTexturePool log(Block logBlock) { throw new UnsupportedOperationException(); }
		public BlockStateModelGenerator.LogTexturePool uvLockedLog(Block logBlock) { throw new UnsupportedOperationException(); }
		public LogTexturePool() {}
	}
	interface StateFactory {
		BlockModelDefinitionCreator create(Block block, ModelVariant variant, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector);
	}
	public BlockStateModelGenerator() {}
}
