package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ModifiableWorld;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.CountConfig;
import net.minecraft.world.gen.ProbabilityConfig;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class Feature<FC> {
	public static Feature<DefaultFeatureConfig> NO_OP;
	public static Feature<TreeFeatureConfig> TREE;
	public static Feature<FallenTreeFeatureConfig> FALLEN_TREE;
	public static Feature<RandomPatchFeatureConfig> FLOWER;
	public static Feature<RandomPatchFeatureConfig> NO_BONEMEAL_FLOWER;
	public static Feature<RandomPatchFeatureConfig> RANDOM_PATCH;
	public static Feature<BlockPileFeatureConfig> BLOCK_PILE;
	public static Feature<SpringFeatureConfig> SPRING_FEATURE;
	public static Feature<DefaultFeatureConfig> CHORUS_PLANT;
	public static Feature<EmeraldOreFeatureConfig> REPLACE_SINGLE_BLOCK;
	public static Feature<DefaultFeatureConfig> VOID_START_PLATFORM;
	public static Feature<DefaultFeatureConfig> DESERT_WELL;
	public static Feature<FossilFeatureConfig> FOSSIL;
	public static Feature<HugeMushroomFeatureConfig> HUGE_RED_MUSHROOM;
	public static Feature<HugeMushroomFeatureConfig> HUGE_BROWN_MUSHROOM;
	public static Feature<DefaultFeatureConfig> ICE_SPIKE;
	public static Feature<DefaultFeatureConfig> GLOWSTONE_BLOB;
	public static Feature<DefaultFeatureConfig> FREEZE_TOP_LAYER;
	public static Feature<DefaultFeatureConfig> VINES;
	public static Feature<BlockColumnFeatureConfig> BLOCK_COLUMN;
	public static Feature<VegetationPatchFeatureConfig> VEGETATION_PATCH;
	public static Feature<VegetationPatchFeatureConfig> WATERLOGGED_VEGETATION_PATCH;
	public static Feature<RootSystemFeatureConfig> ROOT_SYSTEM;
	public static Feature<MultifaceGrowthFeatureConfig> MULTIFACE_GROWTH;
	public static Feature<UnderwaterMagmaFeatureConfig> UNDERWATER_MAGMA;
	public static Feature<DefaultFeatureConfig> MONSTER_ROOM;
	public static Feature<DefaultFeatureConfig> BLUE_ICE;
	public static Feature<SingleStateFeatureConfig> ICEBERG;
	public static Feature<SingleStateFeatureConfig> FOREST_ROCK;
	public static Feature<DiskFeatureConfig> DISK;
	public static Feature<LakeFeature.Config> LAKE;
	public static Feature<OreFeatureConfig> ORE;
	public static Feature<DefaultFeatureConfig> END_PLATFORM;
	public static Feature<EndSpikeFeatureConfig> END_SPIKE;
	public static Feature<DefaultFeatureConfig> END_ISLAND;
	public static Feature<EndGatewayFeatureConfig> END_GATEWAY;
	public static SeagrassFeature SEAGRASS;
	public static Feature<DefaultFeatureConfig> KELP;
	public static Feature<DefaultFeatureConfig> CORAL_TREE;
	public static Feature<DefaultFeatureConfig> CORAL_MUSHROOM;
	public static Feature<DefaultFeatureConfig> CORAL_CLAW;
	public static Feature<CountConfig> SEA_PICKLE;
	public static Feature<SimpleBlockFeatureConfig> SIMPLE_BLOCK;
	public static Feature<ProbabilityConfig> BAMBOO;
	public static Feature<HugeFungusFeatureConfig> HUGE_FUNGUS;
	public static Feature<NetherForestVegetationFeatureConfig> NETHER_FOREST_VEGETATION;
	public static Feature<DefaultFeatureConfig> WEEPING_VINES;
	public static Feature<TwistingVinesFeatureConfig> TWISTING_VINES;
	public static Feature<BasaltColumnsFeatureConfig> BASALT_COLUMNS;
	public static Feature<DeltaFeatureConfig> DELTA_FEATURE;
	public static Feature<ReplaceBlobsFeatureConfig> NETHERRACK_REPLACE_BLOBS;
	public static Feature<FillLayerFeatureConfig> FILL_LAYER;
	public static BonusChestFeature BONUS_CHEST;
	public static Feature<DefaultFeatureConfig> BASALT_PILLAR;
	public static Feature<OreFeatureConfig> SCATTERED_ORE;
	public static Feature<RandomFeatureConfig> RANDOM_SELECTOR;
	public static Feature<SimpleRandomFeatureConfig> SIMPLE_RANDOM_SELECTOR;
	public static Feature<RandomBooleanFeatureConfig> RANDOM_BOOLEAN_SELECTOR;
	public static Feature<GeodeFeatureConfig> GEODE;
	public static Feature<DripstoneClusterFeatureConfig> DRIPSTONE_CLUSTER;
	public static Feature<LargeDripstoneFeatureConfig> LARGE_DRIPSTONE;
	public static Feature<SmallDripstoneFeatureConfig> POINTED_DRIPSTONE;
	public static Feature<SculkPatchFeatureConfig> SCULK_PATCH;
	private MapCodec<ConfiguredFeature<FC, Feature<FC>>> codec;
	private static <C extends FeatureConfig, F extends Feature<C>>F register(String name, F feature) { throw new UnsupportedOperationException(); }
	public Feature(Codec<FC> configCodec) { throw new UnsupportedOperationException(); }
	public MapCodec<ConfiguredFeature<FC, Feature<FC>>> getCodec() { throw new UnsupportedOperationException(); }
	protected void setBlockState(ModifiableWorld world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static Predicate<BlockState> notInBlockTagPredicate(TagKey<Block> tag) { throw new UnsupportedOperationException(); }
	protected void setBlockStateIf(StructureWorldAccess world, BlockPos pos, BlockState state, Predicate<BlockState> predicate) { throw new UnsupportedOperationException(); }
	public abstract boolean generate(FeatureContext<FC> context);
	public boolean generateIfValid(FC config, StructureWorldAccess world, ChunkGenerator chunkGenerator, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected static boolean isStone(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean isSoil(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean isSoil(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean testAdjacentStates(Function<BlockPos, BlockState> posToState, BlockPos pos, Predicate<BlockState> predicate) { throw new UnsupportedOperationException(); }
	public static boolean isExposedToAir(Function<BlockPos, BlockState> posToState, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void markBlocksAboveForPostProcessing(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Feature() {}
}
