package net.minecraft.world.gen.surfacebuilder;

import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.CodecHolder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.VerticalSurfaceType;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.noise.NoiseConfig;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class MaterialRules {
	public static MaterialRules.MaterialCondition STONE_DEPTH_FLOOR;
	public static MaterialRules.MaterialCondition STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH;
	public static MaterialRules.MaterialCondition STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH_RANGE_6;
	public static MaterialRules.MaterialCondition STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH_RANGE_30;
	public static MaterialRules.MaterialCondition STONE_DEPTH_CEILING;
	public static MaterialRules.MaterialCondition STONE_DEPTH_CEILING_WITH_SURFACE_DEPTH;
	public static MaterialRules.MaterialCondition stoneDepth(int offset, boolean addSurfaceDepth, VerticalSurfaceType verticalSurfaceType) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition stoneDepth(int offset, boolean addSurfaceDepth, int secondaryDepthRange, VerticalSurfaceType verticalSurfaceType) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition not(MaterialRules.MaterialCondition target) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition aboveY(YOffset anchor, int runDepthMultiplier) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition aboveYWithStoneDepth(YOffset anchor, int runDepthMultiplier) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition water(int offset, int runDepthMultiplier) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition waterWithStoneDepth(int offset, int runDepthMultiplier) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition biome(RegistryKey<Biome>... biomes) { throw new UnsupportedOperationException(); }
	private static MaterialRules.BiomeMaterialCondition biome(List<RegistryKey<Biome>> biomes) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition noiseThreshold(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noise, double min) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition noiseThreshold(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noise, double min, double max) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition verticalGradient(String id, YOffset trueAtAndBelow, YOffset falseAtAndAbove) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition steepSlope() { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition hole() { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition surface() { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialCondition temperature() { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule condition(MaterialRules.MaterialCondition condition, MaterialRules.MaterialRule rule) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule sequence(MaterialRules.MaterialRule... rules) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule block(BlockState state) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule terracottaBands() { throw new UnsupportedOperationException(); }
	static <A>MapCodec<? extends A> register(Registry<MapCodec<? extends A>> registry, String id, CodecHolder<? extends A> codecHolder) { throw new UnsupportedOperationException(); }
	record AboveYMaterialCondition(YOffset anchor, int surfaceDepthMultiplier, boolean addStoneDepth) implements MaterialRules.MaterialCondition {
		static CodecHolder<MaterialRules.AboveYMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	static final class BiomeMaterialCondition implements MaterialRules.MaterialCondition {
		static CodecHolder<MaterialRules.BiomeMaterialCondition> CODEC;
		private List<RegistryKey<Biome>> biomes;
		public Predicate<RegistryKey<Biome>> predicate;
		public BiomeMaterialCondition(List<RegistryKey<Biome>> biomes) { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public BiomeMaterialCondition() {}
	}
	record BlockMaterialRule(BlockState resultState, MaterialRules.SimpleBlockStateRule rule) implements MaterialRules.MaterialRule {
		static CodecHolder<MaterialRules.BlockMaterialRule> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialRule> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	protected interface BlockStateRule {
		BlockState tryApply(int x, int y, int z);
	}
	interface BooleanSupplier {
		boolean get();
	}
	record ConditionMaterialRule(MaterialRules.MaterialCondition ifTrue, MaterialRules.MaterialRule thenRun) implements MaterialRules.MaterialRule {
		static CodecHolder<MaterialRules.ConditionMaterialRule> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialRule> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	record ConditionalBlockStateRule(MaterialRules.BooleanSupplier condition, MaterialRules.BlockStateRule followup) implements MaterialRules.BlockStateRule {
		public BlockState tryApply(int x, int y, int z) { throw new UnsupportedOperationException(); }
	}
	abstract static class FullLazyAbstractPredicate extends MaterialRules.LazyAbstractPredicate {
		public FullLazyAbstractPredicate(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
		protected long getCurrentUniqueValue() { throw new UnsupportedOperationException(); }
		public FullLazyAbstractPredicate() {}
	}
	enum HoleMaterialCondition implements MaterialRules.MaterialCondition {
		INSTANCE;
		static CodecHolder<MaterialRules.HoleMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	abstract static class HorizontalLazyAbstractPredicate extends MaterialRules.LazyAbstractPredicate {
		public HorizontalLazyAbstractPredicate(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
		protected long getCurrentUniqueValue() { throw new UnsupportedOperationException(); }
		public HorizontalLazyAbstractPredicate() {}
	}
	record InvertedBooleanSupplier(MaterialRules.BooleanSupplier target) implements MaterialRules.BooleanSupplier {
		public boolean get() { throw new UnsupportedOperationException(); }
	}
	abstract static class LazyAbstractPredicate implements MaterialRules.BooleanSupplier {
		protected MaterialRules.MaterialRuleContext context;
		private long uniqueValue;
		public Boolean result;
		public LazyAbstractPredicate(MaterialRules.MaterialRuleContext context) { throw new UnsupportedOperationException(); }
		public boolean get() { throw new UnsupportedOperationException(); }
		protected abstract long getCurrentUniqueValue();
		protected abstract boolean test();
		public LazyAbstractPredicate() {}
	}
	public interface MaterialCondition extends Function<MaterialRules.MaterialRuleContext, MaterialRules.BooleanSupplier> {
		public static final Codec<MaterialRules.MaterialCondition> CODEC = null;
		static MapCodec<? extends MaterialRules.MaterialCondition> registerAndGetDefault(Registry<MapCodec<? extends MaterialRules.MaterialCondition>> registry) { throw new UnsupportedOperationException(); }
		CodecHolder<? extends MaterialRules.MaterialCondition> codec();
	}
	public interface MaterialRule extends Function<MaterialRules.MaterialRuleContext, MaterialRules.BlockStateRule> {
		public static final Codec<MaterialRules.MaterialRule> CODEC = null;
		static MapCodec<? extends MaterialRules.MaterialRule> registerAndGetDefault(Registry<MapCodec<? extends MaterialRules.MaterialRule>> registry) { throw new UnsupportedOperationException(); }
		CodecHolder<? extends MaterialRules.MaterialRule> codec();
	}
	protected static final class MaterialRuleContext {
		private static int CHUNK_COORD_BITS;
		private static int BIOME_CELL_SIZE;
		private static int CHUNK_SIZE_BLOCKS;
		private static int CHUNK_COORD_MASK;
		public SurfaceBuilder surfaceBuilder;
		public MaterialRules.BooleanSupplier biomeTemperaturePredicate;
		public MaterialRules.BooleanSupplier steepSlopePredicate;
		public MaterialRules.BooleanSupplier negativeRunDepthPredicate;
		public MaterialRules.BooleanSupplier surfacePredicate;
		public NoiseConfig noiseConfig;
		public Chunk chunk;
		private ChunkNoiseSampler chunkNoiseSampler;
		private Function<BlockPos, RegistryEntry<Biome>> posToBiome;
		public HeightContext heightContext;
		private long packedChunkPos;
		private int[] estimatedSurfaceHeights;
		public long uniqueHorizontalPosValue;
		public int blockX;
		public int blockZ;
		public int runDepth;
		private long cachedSecondaryDepthKey;
		private double secondaryDepth;
		private long cachedSurfaceHeightKey;
		private int surfaceMinY;
		public long uniquePosValue;
		public BlockPos.Mutable pos;
		public Supplier<RegistryEntry<Biome>> biomeSupplier;
		public int blockY;
		public int fluidHeight;
		public int stoneDepthBelow;
		public int stoneDepthAbove;
		public MaterialRuleContext(SurfaceBuilder surfaceBuilder, NoiseConfig noiseConfig, Chunk chunk, ChunkNoiseSampler chunkNoiseSampler, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Registry<Biome> biomeRegistry, HeightContext heightContext) { throw new UnsupportedOperationException(); }
		protected void initHorizontalContext(int blockX, int blockZ) { throw new UnsupportedOperationException(); }
		protected void initVerticalContext(int stoneDepthAbove, int stoneDepthBelow, int fluidHeight, int blockX, int blockY, int blockZ) { throw new UnsupportedOperationException(); }
		protected double getSecondaryDepth() { throw new UnsupportedOperationException(); }
		public int getSeaLevel() { throw new UnsupportedOperationException(); }
		private static int blockToChunkCoord(int blockCoord) { throw new UnsupportedOperationException(); }
		private static int chunkToBlockCoord(int chunkCoord) { throw new UnsupportedOperationException(); }
		protected int estimateSurfaceHeight() { throw new UnsupportedOperationException(); }
		static class BiomeTemperaturePredicate extends MaterialRules.FullLazyAbstractPredicate {
			public BiomeTemperaturePredicate(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
			protected boolean test() { throw new UnsupportedOperationException(); }
			public BiomeTemperaturePredicate() {}
		}
		static final class NegativeRunDepthPredicate extends MaterialRules.HorizontalLazyAbstractPredicate {
			public NegativeRunDepthPredicate(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
			protected boolean test() { throw new UnsupportedOperationException(); }
			public NegativeRunDepthPredicate() {}
		}
		static class SteepSlopePredicate extends MaterialRules.HorizontalLazyAbstractPredicate {
			public SteepSlopePredicate(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
			private static int STEEP_SLOPE_THRESHOLD;
			protected boolean test() { throw new UnsupportedOperationException(); }
			public SteepSlopePredicate() {}
		}
		final class SurfacePredicate implements MaterialRules.BooleanSupplier {
			public boolean get() { throw new UnsupportedOperationException(); }
		}
		public MaterialRuleContext() {}
	}
	record NoiseThresholdMaterialCondition(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noise, double minThreshold, double maxThreshold) implements MaterialRules.MaterialCondition {
		static CodecHolder<MaterialRules.NoiseThresholdMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	record NotMaterialCondition(MaterialRules.MaterialCondition target) implements MaterialRules.MaterialCondition {
		static CodecHolder<MaterialRules.NotMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	record SequenceBlockStateRule(List<MaterialRules.BlockStateRule> rules) implements MaterialRules.BlockStateRule {
		public BlockState tryApply(int x, int y, int z) { throw new UnsupportedOperationException(); }
	}
	record SequenceMaterialRule(List<MaterialRules.MaterialRule> sequence) implements MaterialRules.MaterialRule {
		static CodecHolder<MaterialRules.SequenceMaterialRule> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialRule> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	record SimpleBlockStateRule(BlockState state) implements MaterialRules.BlockStateRule {
		public BlockState tryApply(int x, int y, int z) { throw new UnsupportedOperationException(); }
	}
	enum SteepMaterialCondition implements MaterialRules.MaterialCondition {
		INSTANCE;
		static CodecHolder<MaterialRules.SteepMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	record StoneDepthMaterialCondition(int offset, boolean addSurfaceDepth, int secondaryDepthRange, VerticalSurfaceType surfaceType) implements MaterialRules.MaterialCondition {
		static CodecHolder<MaterialRules.StoneDepthMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	enum SurfaceMaterialCondition implements MaterialRules.MaterialCondition {
		INSTANCE;
		static CodecHolder<MaterialRules.SurfaceMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	enum TemperatureMaterialCondition implements MaterialRules.MaterialCondition {
		INSTANCE;
		static CodecHolder<MaterialRules.TemperatureMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	enum TerracottaBandsMaterialRule implements MaterialRules.MaterialRule {
		INSTANCE;
		static CodecHolder<MaterialRules.TerracottaBandsMaterialRule> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialRule> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	record VerticalGradientMaterialCondition(Identifier randomName, YOffset trueAtAndBelow, YOffset falseAtAndAbove) implements MaterialRules.MaterialCondition {
		static CodecHolder<MaterialRules.VerticalGradientMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
	record WaterMaterialCondition(int offset, int surfaceDepthMultiplier, boolean addStoneDepth) implements MaterialRules.MaterialCondition {
		static CodecHolder<MaterialRules.WaterMaterialCondition> CODEC;
		public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { throw new UnsupportedOperationException(); }
		public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { throw new UnsupportedOperationException(); }
	}
}
