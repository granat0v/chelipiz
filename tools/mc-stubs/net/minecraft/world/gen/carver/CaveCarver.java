package net.minecraft.world.gen.carver;

import com.mojang.serialization.Codec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.chunk.AquiferSampler;
import java.util.function.Function;

public class CaveCarver extends Carver<CaveCarverConfig> {
	public CaveCarver(Codec<CaveCarverConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean shouldCarve(CaveCarverConfig config, Random random) { throw new UnsupportedOperationException(); }
	public boolean carve(CarverContext context, CaveCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Random random, AquiferSampler aquiferSampler, ChunkPos chunkPos, CarvingMask mask) { throw new UnsupportedOperationException(); }
	protected int getMaxCaveCount() { throw new UnsupportedOperationException(); }
	protected float getTunnelSystemWidth(Random random) { throw new UnsupportedOperationException(); }
	protected double getTunnelSystemHeightWidthRatio() { throw new UnsupportedOperationException(); }
	protected void carveCave(CarverContext context, CaveCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, AquiferSampler aquiferSampler, double x, double y, double z, float radius, double yScale, CarvingMask mask, Carver.SkipPredicate skipPredicate) { throw new UnsupportedOperationException(); }
	protected void carveTunnels(CarverContext context, CaveCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, long seed, AquiferSampler aquiferSampler, double x, double y, double z, double horizontalScale, double verticalScale, float width, float yaw, float pitch, int branchStartIndex, int branchCount, double yawPitchRatio, CarvingMask mask, Carver.SkipPredicate skipPredicate) { throw new UnsupportedOperationException(); }
	private static boolean isPositionExcluded(double scaledRelativeX, double scaledRelativeY, double scaledRelativeZ, double floorY) { throw new UnsupportedOperationException(); }
	public CaveCarver() {}
}
