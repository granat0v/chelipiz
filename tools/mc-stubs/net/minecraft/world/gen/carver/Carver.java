package net.minecraft.world.gen.carver;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.chunk.AquiferSampler;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import java.util.Set;
import java.util.function.Function;

public abstract class Carver<C> {
	public static Carver<CaveCarverConfig> CAVE;
	public static Carver<CaveCarverConfig> NETHER_CAVE;
	public static Carver<RavineCarverConfig> RAVINE;
	protected static BlockState AIR;
	protected static BlockState CAVE_AIR;
	protected static FluidState WATER;
	protected static FluidState LAVA;
	protected Set<Fluid> carvableFluids;
	private MapCodec<ConfiguredCarver<C>> codec;
	public Carver(Codec<C> configCodec) { throw new UnsupportedOperationException(); }
	public ConfiguredCarver<C> configure(C config) { throw new UnsupportedOperationException(); }
	public MapCodec<ConfiguredCarver<C>> getCodec() { throw new UnsupportedOperationException(); }
	public int getBranchFactor() { throw new UnsupportedOperationException(); }
	protected boolean carveRegion(CarverContext context, C config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, AquiferSampler aquiferSampler, double x, double y, double z, double width, double height, CarvingMask mask, Carver.SkipPredicate skipPredicate) { throw new UnsupportedOperationException(); }
	protected boolean carveAtPoint(CarverContext context, C config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, CarvingMask mask, BlockPos.Mutable pos, BlockPos.Mutable tmp, AquiferSampler aquiferSampler, MutableBoolean replacedGrassy) { throw new UnsupportedOperationException(); }
	private BlockState getState(CarverContext context, C config, BlockPos pos, AquiferSampler sampler) { throw new UnsupportedOperationException(); }
	private static BlockState getDebugState(CarverConfig config, BlockState state) { throw new UnsupportedOperationException(); }
	public abstract boolean carve(CarverContext context, C config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Random random, AquiferSampler aquiferSampler, ChunkPos pos, CarvingMask mask);
	public abstract boolean shouldCarve(C config, Random random);
	protected boolean canAlwaysCarveBlock(C config, BlockState state) { throw new UnsupportedOperationException(); }
	protected static boolean canCarveBranch(ChunkPos pos, double x, double z, int branchIndex, int branchCount, float baseWidth) { throw new UnsupportedOperationException(); }
	private static boolean isDebug(CarverConfig config) { throw new UnsupportedOperationException(); }
	private static <C extends CarverConfig, F extends Carver<C>>F register(String name, F carver) { throw new UnsupportedOperationException(); }
	public interface SkipPredicate {
		boolean shouldSkip(CarverContext context, double scaledRelativeX, double scaledRelativeY, double scaledRelativeZ, int y);
	}
	public Carver() {}
}
