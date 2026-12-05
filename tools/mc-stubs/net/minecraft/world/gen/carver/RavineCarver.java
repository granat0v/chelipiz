package net.minecraft.world.gen.carver;

import com.mojang.serialization.Codec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.chunk.AquiferSampler;
import java.util.function.Function;

public class RavineCarver extends Carver<RavineCarverConfig> {
	public RavineCarver(Codec<RavineCarverConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean shouldCarve(RavineCarverConfig config, Random random) { throw new UnsupportedOperationException(); }
	public boolean carve(CarverContext context, RavineCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Random random, AquiferSampler aquiferSampler, ChunkPos chunkPos, CarvingMask mask) { throw new UnsupportedOperationException(); }
	private void carveRavine(CarverContext context, RavineCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, long seed, AquiferSampler aquiferSampler, double x, double y, double z, float width, float yaw, float pitch, int branchStartIndex, int branchCount, double yawPitchRatio, CarvingMask mask) { throw new UnsupportedOperationException(); }
	private float[] createHorizontalStretchFactors(CarverContext context, RavineCarverConfig config, Random random) { throw new UnsupportedOperationException(); }
	private double getVerticalScale(RavineCarverConfig config, Random random, double pitch, float branchCount, float branchIndex) { throw new UnsupportedOperationException(); }
	private boolean isPositionExcluded(CarverContext context, float[] stretchFactors, double scaledRelativeX, double scaledRelativeY, double scaledRelativeZ, int y) { throw new UnsupportedOperationException(); }
	public RavineCarver() {}
}
