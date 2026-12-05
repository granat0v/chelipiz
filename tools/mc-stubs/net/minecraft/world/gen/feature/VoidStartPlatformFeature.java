package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class VoidStartPlatformFeature extends Feature<DefaultFeatureConfig> {
	private static BlockPos START_BLOCK;
	private static ChunkPos START_CHUNK;
	private static int CHUNK_RADIUS;
	private static int PLATFORM_RADIUS;
	public VoidStartPlatformFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	private static int getChebyshevDistance(int x1, int z1, int x2, int z2) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public VoidStartPlatformFeature() {}
}
