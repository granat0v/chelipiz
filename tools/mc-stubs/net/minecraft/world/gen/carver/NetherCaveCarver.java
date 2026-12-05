package net.minecraft.world.gen.carver;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.chunk.AquiferSampler;
import org.apache.commons.lang3.mutable.MutableBoolean;
import java.util.function.Function;

public class NetherCaveCarver extends CaveCarver {
	public NetherCaveCarver(Codec<CaveCarverConfig> codec) { throw new UnsupportedOperationException(); }
	protected int getMaxCaveCount() { throw new UnsupportedOperationException(); }
	protected float getTunnelSystemWidth(Random random) { throw new UnsupportedOperationException(); }
	protected double getTunnelSystemHeightWidthRatio() { throw new UnsupportedOperationException(); }
	protected boolean carveAtPoint(CarverContext context, CaveCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, CarvingMask mask, BlockPos.Mutable pos, BlockPos.Mutable tmp, AquiferSampler aquiferSampler, MutableBoolean replacedGrassy) { throw new UnsupportedOperationException(); }
	public NetherCaveCarver() {}
}
