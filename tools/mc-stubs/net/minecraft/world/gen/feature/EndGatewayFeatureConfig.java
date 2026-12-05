package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import java.util.Optional;

public class EndGatewayFeatureConfig implements FeatureConfig {
	public static Codec<EndGatewayFeatureConfig> CODEC;
	private Optional<BlockPos> exitPos;
	private boolean exact;
	public EndGatewayFeatureConfig(Optional<BlockPos> exitPos, boolean exact) { throw new UnsupportedOperationException(); }
	public static EndGatewayFeatureConfig createConfig(BlockPos exitPortalPosition, boolean exitsAtSpawn) { throw new UnsupportedOperationException(); }
	public static EndGatewayFeatureConfig createConfig() { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getExitPos() { throw new UnsupportedOperationException(); }
	public boolean isExact() { throw new UnsupportedOperationException(); }
	public EndGatewayFeatureConfig() {}
}
