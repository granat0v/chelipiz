package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class EndSpikeFeatureConfig implements FeatureConfig {
	public static Codec<EndSpikeFeatureConfig> CODEC;
	private boolean crystalInvulnerable;
	private List<EndSpikeFeature.Spike> spikes;
	private BlockPos crystalBeamTarget;
	public EndSpikeFeatureConfig(boolean crystalInvulnerable, List<EndSpikeFeature.Spike> spikes, BlockPos crystalBeamTarget) { throw new UnsupportedOperationException(); }
	public EndSpikeFeatureConfig(boolean crystalInvulnerable, List<EndSpikeFeature.Spike> spikes, Optional<BlockPos> crystalBeamTarget) { throw new UnsupportedOperationException(); }
	public boolean isCrystalInvulnerable() { throw new UnsupportedOperationException(); }
	public List<EndSpikeFeature.Spike> getSpikes() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public EndSpikeFeatureConfig() {}
}
