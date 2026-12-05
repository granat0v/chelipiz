package net.minecraft.world.chunk;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.BiomeSupplier;
import java.util.BitSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.LongStream;

public final class BelowZeroRetrogen {
	private static int BELOW_ZERO_HEIGHT;
	private static int BELOW_ZERO_BOTTOM_Y;
	private static int BEDROCK_SCAN_TOP_Y;
	private static int CHUNK_SIDE;
	private static BitSet EMPTY_MISSING_BEDROCK_BIT_SET;
	private static Set<RegistryKey<Biome>> CAVE_BIOMES;
	private static Codec<BitSet> MISSING_BEDROCK_CODEC;
	private static Codec<ChunkStatus> STATUS_CODEC;
	public static Codec<BelowZeroRetrogen> CODEC;
	public static HeightLimitView BELOW_ZERO_VIEW;
	private ChunkStatus targetStatus;
	private BitSet missingBedrock;
	public BelowZeroRetrogen(ChunkStatus targetStatus, Optional<BitSet> missingBedrock) { throw new UnsupportedOperationException(); }
	public static void replaceOldBedrock(ProtoChunk chunk) { throw new UnsupportedOperationException(); }
	public void fillColumnsWithAirIfMissingBedrock(ProtoChunk chunk) { throw new UnsupportedOperationException(); }
	public ChunkStatus getTargetStatus() { throw new UnsupportedOperationException(); }
	public boolean hasMissingBedrock() { throw new UnsupportedOperationException(); }
	public boolean isColumnMissingBedrock(int x, int z) { throw new UnsupportedOperationException(); }
	public static BiomeSupplier getBiomeSupplier(BiomeSupplier biomeSupplier, Chunk chunk) { throw new UnsupportedOperationException(); }
	public BelowZeroRetrogen() {}
}
